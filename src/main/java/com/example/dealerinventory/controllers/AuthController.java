package com.example.dealerinventory.controllers;

import com.example.dealerinventory.config.JwtConfig;
import com.example.dealerinventory.dtos.DealerDto;
import com.example.dealerinventory.dtos.JwtResponce;
import com.example.dealerinventory.dtos.LoginDto;
import com.example.dealerinventory.entities.Dealer;
import com.example.dealerinventory.mappers.DealerMapper;
import com.example.dealerinventory.repositories.DealerRepository;
import com.example.dealerinventory.services.AuthService;
import com.example.dealerinventory.services.JwtService;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@AllArgsConstructor
public class AuthController {
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final JwtConfig jwtConfig;
    private final AuthService authService;
    private final PasswordEncoder passwordEncoder;
    private final DealerRepository dealerRepository;
    private final DealerMapper dealerMapper;

    @PostMapping("/login")
    public ResponseEntity<JwtResponce> login(@Valid @RequestBody LoginDto loginDto, HttpServletResponse response) {

        authenticationManager.authenticate(new UsernamePasswordAuthenticationToken
                (loginDto.getEmail(), loginDto.getPassword()));
        var user=dealerRepository.findByEmail(loginDto.getEmail()).orElseThrow();
        var accessToken = jwtService.generateAccessToken(user);
        var refreshToken = jwtService.generateFreshToken(user);
        var cookie=new Cookie("refreshToken", refreshToken);
        cookie.setPath("/auth/refresh");
        cookie.setHttpOnly(true);
        cookie.setSecure(false);
        cookie.setMaxAge(jwtConfig.getRefreshTokenExpiration());
        response.addCookie(cookie);
        System.out.println("Password matches? " +
                passwordEncoder.matches(loginDto.getPassword(),
                        dealerRepository.findByEmail(loginDto.getEmail()).get().getPassword()));

        return ResponseEntity.ok(new JwtResponce(accessToken));

    }
    @PostMapping("/refresh")
    public ResponseEntity<JwtResponce> refresh(@CookieValue(value = "refreshToken") String refreshToken
    ) {

        if (!jwtService.validateToken(refreshToken)) {
            return  ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
        var dealerId=jwtService.getDealerIdFromToken(refreshToken);
        var dealer=dealerRepository.findById(dealerId).orElse(null);
        var accessToken = jwtService.generateAccessToken(dealer);
        return ResponseEntity.ok(new JwtResponce(accessToken));
    }
    @GetMapping("/me")
    public ResponseEntity<DealerDto> me(){
        var dealer= authService.getCurrentDealer();
        if(dealer==null)
            return ResponseEntity.notFound().build();

        var dealerDto=dealerMapper.toDto(dealer);
        return ResponseEntity.ok(dealerDto);

    }

}


