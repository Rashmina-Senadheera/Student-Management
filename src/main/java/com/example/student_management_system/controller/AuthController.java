package com.example.student_management_system.controller;

import com.example.student_management_system.dto.ApiResponse;
import com.example.student_management_system.dto.AuthResponseDTO;
import com.example.student_management_system.dto.LoginRequestDTO;
import com.example.student_management_system.dto.PasswordUpdateRequestDTO;
import com.example.student_management_system.service.impl.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/login")
    public ResponseEntity<AuthResponseDTO> login(@Valid @RequestBody LoginRequestDTO loginRequestDTO) {
        return ResponseEntity.ok(authService.login(loginRequestDTO));
    }

    @PutMapping("/update-password")
    public ResponseEntity<ApiResponse> updatePassword(Authentication authentication, @Valid @RequestBody PasswordUpdateRequestDTO request){
        String userEmail = authentication.getName();
        authService.updatePassword(userEmail, request);
        return ResponseEntity.ok(new ApiResponse(true, "Password Updated Successfully"));
    };
}
