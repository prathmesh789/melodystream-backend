package com.melodystream2.backend.repository;

import com.melodystream2.backend.entity.OTP;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface OTPRepository extends JpaRepository<OTP, Long> {

    @Query("SELECT o FROM OTP o WHERE o.email = :email")
    Optional<OTP> findByEmail(@Param("email") String email);

    @Query("SELECT o FROM OTP o WHERE o.email = :email AND o.otpCode = :otpCode")
    Optional<OTP> findByEmailAndOtpCode(@Param("email") String email, @Param("otpCode") String otpCode);
}
