package com.melodystream2.backend.controller;

import com.melodystream2.backend.dto.ApiResponse;
import com.melodystream2.backend.dto.SendOTPRequest;
import com.melodystream2.backend.dto.UserResponse;
import com.melodystream2.backend.dto.VerifyOTPRequest;
import com.melodystream2.backend.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    @Autowired
    private AuthService authService;

    /**
     * Send OTP to user's email
     * POST: /api/auth/send-otp
     * Body: { "email": "user@example.com" }
     * @param req SendOTPRequest containing email
     * @return ResponseEntity with ApiResponse
     */
    @PostMapping("/send-otp")
    public ResponseEntity<Object> sendOtp(@RequestBody SendOTPRequest req) {
        try {
            if (req == null || req.getEmail() == null || req.getEmail().trim().isEmpty()) {
                ApiResponse errorResponse = new ApiResponse();
                errorResponse.setMessage("Email is required");
                errorResponse.setSuccess(false);
                errorResponse.setData(null);
                return ResponseEntity.badRequest().body(errorResponse);
            }
            
            authService.sendOTP(req.getEmail());
            
            ApiResponse successResponse = new ApiResponse();
            successResponse.setMessage("OTP sent successfully to " + req.getEmail());
            successResponse.setSuccess(true);
            successResponse.setData(null);
            
            return ResponseEntity.ok(successResponse);
        } catch (Exception e) {
            ApiResponse errorResponse = new ApiResponse();
            errorResponse.setMessage("Error sending OTP: " + e.getMessage());
            errorResponse.setSuccess(false);
            errorResponse.setData(null);
            
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
        }
    }

    /**
     * Verify OTP and authenticate user
     * POST: /api/auth/verify-otp
     * Body: { "email": "user@example.com", "otpCode": "123456" }
     * @param req VerifyOTPRequest containing email and OTP code
     * @return ResponseEntity with UserResponse or ApiResponse (error)
     */
    @PostMapping("/verify-otp")
    public ResponseEntity<Object> verifyOtp(@RequestBody VerifyOTPRequest req) {
        try {
            if (req == null || req.getEmail() == null || req.getEmail().trim().isEmpty()) {
                ApiResponse errorResponse = new ApiResponse();
                errorResponse.setMessage("Email is required");
                errorResponse.setSuccess(false);
                errorResponse.setData(null);
                return ResponseEntity.badRequest().body(errorResponse);
            }
            
            if (req.getOtpCode() == null || req.getOtpCode().trim().isEmpty()) {
                ApiResponse errorResponse = new ApiResponse();
                errorResponse.setMessage("OTP code is required");
                errorResponse.setSuccess(false);
                errorResponse.setData(null);
                return ResponseEntity.badRequest().body(errorResponse);
            }
            
            UserResponse userResponse = authService.verifyOTP(req.getEmail(), req.getOtpCode());
            return ResponseEntity.ok(userResponse);
            
        } catch (RuntimeException e) {
            ApiResponse errorResponse = new ApiResponse();
            errorResponse.setMessage(e.getMessage());
            errorResponse.setSuccess(false);
            errorResponse.setData(null);
            
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(errorResponse);
        } catch (Exception e) {
            ApiResponse errorResponse = new ApiResponse();
            errorResponse.setMessage("Internal server error: " + e.getMessage());
            errorResponse.setSuccess(false);
            errorResponse.setData(null);
            
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
        }
    }
}
