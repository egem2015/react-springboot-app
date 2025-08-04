package com.example.reactspringbootapp.service;/*
 * Adem Yilmaz
 *
 */
import com.example.reactspringbootapp.model.User;
import com.example.reactspringbootapp.repository.UserRepository;
import com.example.reactspringbootapp.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize; // Yetkilendirme için
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@CrossOrigin(origins = "http://localhost:3000",
        maxAge = 3600,
        allowCredentials = "true",
        methods = {RequestMethod.GET, RequestMethod.POST, RequestMethod.PUT, RequestMethod.DELETE, RequestMethod.OPTIONS})
@RestController
@RequestMapping("/api/admin") // Admin işlemleri için ayrı bir endpoint
public class UserController {

    @Autowired
    private UserService userService;


    @Autowired
    private UserRepository userRepository;

    @GetMapping("/users")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Map<String, Object>> getAllUsersPaged(
            @RequestParam(defaultValue = "0") int page, // Varsayılan sayfa 0 (ilk sayfa)
            @RequestParam(defaultValue = "5") int size) { // Varsayılan sayfa başına 5 kayıt

        try {
            Pageable paging = PageRequest.of(page, size);
            // UserService'i kullanarak sayfalama işlemini gerçekleştirin
            Page<User> pageUsers = userService.getAllUsersPaged(paging);

            List<User> users = pageUsers.getContent(); // Mevcut sayfadaki kullanıcılar

            Map<String, Object> response = new HashMap<>();
            response.put("users", users); // Kullanıcı listesi
            response.put("currentPage", pageUsers.getNumber()); // Mevcut sayfa numarası
            response.put("totalItems", pageUsers.getTotalElements()); // Toplam kayıt sayısı
            response.put("totalPages", pageUsers.getTotalPages()); // Toplam sayfa sayısı

            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.status(500).body(null); // Hata durumunda boş yanıt dönebiliriz
        }
    }

    @GetMapping("/users2") // /api/admin/users endpoint'i
    @PreAuthorize("hasRole('ADMIN')") // Sadece ADMIN rolüne sahip kullanıcılar erişebilir
    public ResponseEntity<List<User>> getAllUsers() {
        List<User> users = userService.getAllUsers();
        // Güvenlik için, şifre gibi hassas bilgileri döndürmemeye dikkat edin
        // İsterseniz burada bir DTO (Data Transfer Object) kullanabilirsiniz
        // Örneğin: user.stream().map(u -> new UserDTO(u.getId(), u.getUsername(), u.getEmail())).collect(Collectors.toList());

        return ResponseEntity.ok(users);
    }
    @PutMapping("/users/{id}") // /api/admin/users/{id} adresine PUT isteği
    public ResponseEntity<User> updateUser(@PathVariable String id, @RequestBody User userDetails) {
        try {
            User updatedUser = userService.updateUser(id, userDetails);
            return ResponseEntity.ok(updatedUser);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build(); // Kullanıcı bulunamazsa 404 döndür
        }
    }


}