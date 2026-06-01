package org.example.java_web_service_session15_bai5.controller;

import lombok.RequiredArgsConstructor;
import org.example.java_web_service_session15_bai5.dto.AuthRequest;
import org.example.java_web_service_session15_bai5.dto.AuthResponse;
import org.example.java_web_service_session15_bai5.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/auth")
public class AuthController {

    private final UserService userService;
    private final PasswordEncoder passwordEncoder;

    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(@RequestBody AuthRequest request) {

        if (userService.existsByUsername(request.getUsername())) {
            return ResponseEntity
                    .status(HttpStatus.CONFLICT)
                    .body(new AuthResponse("Username đã tồn tại"));
        }

        String encodedPassword = passwordEncoder.encode(request.getPassword());

        userService.save(request.getUsername(), encodedPassword);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(new AuthResponse("Đăng kí thành công"));
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody AuthRequest request) {

        String encodedPassword = userService.findPasswordByUsername(request.getUsername());

        if (encodedPassword == null) {
            return ResponseEntity
                    .status(HttpStatus.UNAUTHORIZED)
                    .body(new AuthResponse("Username hoặc mật khẩu không tồn tại"));
        }

        boolean matched = passwordEncoder.matches(request.getPassword(), encodedPassword);

        if (!matched) {
            return ResponseEntity
                    .status(HttpStatus.UNAUTHORIZED)
                    .body(new AuthResponse("Username hoặc mật khẩu không tồn tại"));
        }

        return ResponseEntity.ok(new AuthResponse("Đăng nhập thành công"));
    }
}