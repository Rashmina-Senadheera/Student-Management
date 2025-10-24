package com.example.student_management_system.service.impl;

import com.example.student_management_system.dto.AuthResponseDTO;
import com.example.student_management_system.dto.LoginRequestDTO;
import com.example.student_management_system.dto.PasswordUpdateRequestDTO;
import com.example.student_management_system.repository.StudentRepository;
import com.example.student_management_system.repository.TeacherRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final StudentRepository studentRepository;
    private final TeacherRepository teacherRepository;
    private final PasswordEncoder  passwordEncoder;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;
    private final UserDetailsService userDetailsService;

    public AuthResponseDTO login(LoginRequestDTO request) {
        // Authenticate user
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getEmail(),
                        request.getPassword()
                )
        );

        // Load user details
        UserDetails userDetails = userDetailsService.loadUserByUsername(request.getEmail());

        // Generate JWT token
        String jwtToken = jwtService.generateToken(userDetails);

        return new AuthResponseDTO(jwtToken);
    }

    public void updatePassword(String userEmail, PasswordUpdateRequestDTO request){
        UserDetails userDetails = userDetailsService.loadUserByUsername(userEmail);

        if(!passwordEncoder.matches(request.getOldPassword(), userDetails.getPassword())){
            throw new IllegalStateException("Wrong Old Password");
        }

        String newEncodedPassword = passwordEncoder.encode(request.getNewPassword());

        studentRepository.findByEmail(userEmail).ifPresent(student -> {
            student.setPassword(newEncodedPassword);
            student.set_password_changed(true);
            studentRepository.save(student);
        });

        teacherRepository.findByEmail(userEmail).ifPresent(teacher -> {
            teacher.setPassword(newEncodedPassword);
            teacher.set_password_changed(true);
            teacherRepository.save(teacher);
        });

    }

}
