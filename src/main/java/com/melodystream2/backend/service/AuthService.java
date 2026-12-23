package com.melodystream2.backend.service;

import com.melodystream2.backend.dto.UserResponse;
import com.melodystream2.backend.entity.OTP;
import com.melodystream2.backend.entity.User;
import com.melodystream2.backend.repository.OTPRepository;
import com.melodystream2.backend.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.Random;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private OTPRepository otpRepository;

    /**
     * Generate and send OTP to the provided email
     * @param email User's email address
     */
    public void sendOTP(String email) {
        if (email == null || email.trim().isEmpty()) {
            throw new RuntimeException("Email cannot be empty");
        }

        String otpCode = generateOTP();
        long expiresAt = System.currentTimeMillis() + (5 * 60 * 1000);

        Optional<OTP> existingOtp = otpRepository.findByEmail(email);
        if (existingOtp.isPresent()) {
            otpRepository.delete(existingOtp.get());
        }

        OTP otp = new OTP();
        otp.setEmail(email);
        otp.setOtpCode(otpCode);
        otp.setExpiresAt(expiresAt);
        otp.setIsUsed(false);
        otpRepository.save(otp);

        System.out.println("========================================");
        System.out.println("📧 OTP for " + email + " is: " + otpCode);
        System.out.println("Expires in 5 minutes");
        System.out.println("========================================");
    }

    /**
     * Generate random 6-digit OTP
     * @return Generated OTP as String
     */
    private String generateOTP() {
        Random random = new Random();
        int otp = 100000 + random.nextInt(900000);
        return String.valueOf(otp);
    }

    /**
     * Verify OTP and authenticate user
     * @param email User's email
     * @param otpCode OTP code to verify
     * @return UserResponse with user details and authentication token
     */
    public UserResponse verifyOTP(String email, String otpCode) {
        if (email == null || email.trim().isEmpty() || otpCode == null || otpCode.trim().isEmpty()) {
            throw new RuntimeException("Email and OTP code are required");
        }

        Optional<OTP> otpOptional = otpRepository.findByEmailAndOtpCode(email, otpCode);
        if (otpOptional.isEmpty()) {
            throw new RuntimeException("Invalid OTP code");
        }

        OTP otp = otpOptional.get();
        long currentTime = System.currentTimeMillis();

        if (currentTime > otp.getExpiresAt()) {
            throw new RuntimeException("OTP has expired. Please request a new one.");
        }

        Boolean isUsed = otp.getIsUsed();
        if (isUsed != null && isUsed) {
            throw new RuntimeException("OTP has already been used");
        }

        otp.setIsUsed(true);
        otpRepository.save(otp);

        Optional<User> existingUser = userRepository.findByEmail(email);
        User user;

        if (existingUser.isPresent()) {
            user = existingUser.get();
            user.setIsVerified(true);
            user.setUpdatedAt(currentTime);
        } else {
            user = new User();
            user.setEmail(email);
            user.setName(email.split("@")[0]);
            user.setIsVerified(true);
            user.setCreatedAt(currentTime);
            user.setUpdatedAt(currentTime);
        }

        user = userRepository.save(user);

        String token = "token_" + user.getUserId() + "_" + System.currentTimeMillis();

        UserResponse userResponse = new UserResponse();
        userResponse.setUserId(user.getUserId());
        userResponse.setEmail(user.getEmail());
        userResponse.setName(user.getName());
        userResponse.setIsVerified(user.getIsVerified());
        userResponse.setToken(token);

        System.out.println("✅ User " + email + " authenticated successfully!");

        return userResponse;
    }
}
