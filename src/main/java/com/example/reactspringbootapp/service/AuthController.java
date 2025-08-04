package com.example.reactspringbootapp.service;/*
 * Adem Yilmaz
 *
 */
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.reactspringbootapp.model.User;
import com.example.reactspringbootapp.repository.UserRepository;

import jakarta.annotation.PostConstruct; // Spring Boot 3+ için jakarta.annotation

@CrossOrigin(origins = "http://localhost:3000", maxAge = 3600) // React uygulaması için CORS
@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    AuthenticationManager authenticationManager;

    @Autowired
    UserRepository userRepository;

    @Autowired
    PasswordEncoder encoder;

    @Autowired
    JwtUtils jwtUtils;

    // Uygulama başladığında varsayılan bir admin kullanıcısı oluşturalım (sadece geliştirme amaçlı)
    @PostConstruct
    public void init() {

        System.out.println("inittttt....");

       /* if (!userRepository.existsByUsername("admin")) {
            User adminUser = new User("admin", "admin@example.com", encoder.encode("adminpass"));
            Set<String> roles = new HashSet<>();
            roles.add("ROLE_ADMIN");
            roles.add("ROLE_USER");
            adminUser.setRoles(roles);
            userRepository.save(adminUser);
            System.out.println("Default admin user created: admin/adminpass");
        }
        if (!userRepository.existsByUsername("user")) {
            User normalUser = new User("user", "user@example.com", encoder.encode("userpass"));
            Set<String> roles = new HashSet<>();
            roles.add("ROLE_USER");
            normalUser.setRoles(roles);
            userRepository.save(normalUser);
            System.out.println("Default user created: user/userpass");
        }*/
    }


    @PostMapping("/signin")
    public ResponseEntity<?> authenticateUser(@RequestBody LoginRequest loginRequest) {

        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginRequest.getUsername(), loginRequest.getPassword()));

        System.out.println("kullanici : "+authentication.getName());

        SecurityContextHolder.getContext().setAuthentication(authentication);
        String jwt = jwtUtils.generateJwtToken(authentication);

        UserDetails userDetails = (UserDetails) authentication.getPrincipal();
        List<String> roles = userDetails.getAuthorities().stream()
                .map(item -> item.getAuthority())
                .collect(Collectors.toList());

        JwtResponse jr=new JwtResponse(jwt,
                userDetails.getUsername(),
                userDetails.getAuthorities().stream()
                        .map(GrantedAuthority::getAuthority)
                        .collect(Collectors.toList()));

        System.out.println("JwtResponse : "+jr.toString());

        return ResponseEntity.ok(jr);
    }

    @GetMapping("/deneme")
    public String yap(){

return "iceride";
    }

    @PostMapping("/signup")
    public ResponseEntity<?> registerUser(@RequestBody SignupRequest signUpRequest) {
        if (userRepository.existsByUsername(signUpRequest.getUsername())) {
            return ResponseEntity
                    .badRequest()
                    .body(new MessageResponse("Hata: Kullanıcı adı zaten kullanımda!"));  
        } 
 
        if (userRepository.existsByEmail(signUpRequest.getEmail())) {
            return ResponseEntity
                    .badRequest()
                    .body(new MessageResponse("Hata: E-posta zaten kullanımda!"));
        }

        // Yeni kullanıcı hesabı oluştur
        User user = new User(signUpRequest.getUsername(),
                signUpRequest.getEmail(),
                encoder.encode(signUpRequest.getPassword()));

        Set<String> strRoles = signUpRequest.getRoles();
        Set<String> roles = new HashSet<>();

        if (strRoles == null || strRoles.isEmpty()) {
            roles.add("ROLE_USER"); // Varsayılan rol
        } else {
            strRoles.forEach(role -> {
                if (role.equals("admin")) {
                    roles.add("ROLE_ADMIN");
                } else {
                    roles.add("ROLE_USER");
                }
            });
        }
        user.setRoles(roles);
        userRepository.save(user);

        return ResponseEntity.ok(new MessageResponse("Kullanıcı başarıyla kaydedildi!"));
    }

    @PostMapping("/admin/users/add") // Admin kullanıcı ekleme URL'i
    @PreAuthorize("hasRole('ADMIN')") // Sadece ADMIN rolüne sahip kullanıcılar erişebilir
    public ResponseEntity<?> registerUserByAdmin(@Valid @RequestBody UserCreationRequest userCreationRequest) {
        if (userRepository.existsByUsername(userCreationRequest.getUsername())) {
            return ResponseEntity.badRequest().body(new MessageResponse("Error: Username is already taken!"));
        }

        if (userRepository.existsByEmail(userCreationRequest.getEmail())) {
            return ResponseEntity.badRequest().body(new MessageResponse("Error: Email is already in use!"));
        }

        User user = new User(userCreationRequest.getUsername(),
                userCreationRequest.getEmail(),
                encoder.encode(userCreationRequest.getPassword()));

        Set<String> strRoles = userCreationRequest.getRoles();
        Set<String> roles = new HashSet<>(); // Roller doğrudan string olarak set ediliyor

        if (strRoles == null || strRoles.isEmpty()) {
            roles.add("ROLE_USER"); // Varsayılan rolü direkt string olarak ekle
        } else {
            strRoles.forEach(roleName -> {
                // Burada da doğrudan string değeri ekliyoruz.
                // Geçerli rollerin (ROLE_USER, ROLE_ADMIN) dışına çıkılmadığından emin olmak için bir kontrol eklenebilir.
                if (roleName.equals("ROLE_ADMIN") || roleName.equals("ROLE_USER") || roleName.equals("ROLE_MODERATOR")) {
                    roles.add(roleName);
                } else {
                    roles.add("ROLE_USER"); // Varsayılan olarak USER rolü ver
                }
            });
        }

        user.setRoles(roles);
        userRepository.save(user);

        return ResponseEntity.ok(new MessageResponse("User created successfully by Admin!"));
    }
}