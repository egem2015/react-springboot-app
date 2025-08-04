package com.example.reactspringbootapp.service;/*
 * Adem Yilmaz
 *
 */


import com.example.reactspringbootapp.model.User;
import com.example.reactspringbootapp.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page; // Page importu
import org.springframework.data.domain.Pageable; // Pageable importu
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;


    public Page<User> getAllUsersPaged(Pageable pageable) {
        return userRepository.findAll(pageable); // MongoRepository'nin findAll(Pageable) metodu
    }
    public List<User> getAllUsers() {
        return userRepository.findAll(); // Tüm kullanıcıları çeker
    }


    public User updateUser(String id, User userDetails) {
        Optional<User> userOptional = userRepository.findById(id);

        if (userOptional.isPresent()) {
            User existingUser = userOptional.get();
            // Güncellenecek alanları burada ayarlayın
            // Not: Şifre güncelleme için ayrı bir metot veya daha güvenli bir yöntem kullanın
            // Çünkü bu metot gelen password'u hashlemeden doğrudan yazabilir.
            existingUser.setUsername(userDetails.getUsername());
            existingUser.setEmail(userDetails.getEmail());

            existingUser.setRoles(userDetails.getRoles());

            // Eğer şifre de güncellenecekse ve Plain text olarak geliyorsa burada BCryptPasswordEncoder ile hashlenmeli!
            // Örneğin: if (userDetails.getPassword() != null && !userDetails.getPassword().isEmpty()) {
            //              existingUser.setPassword(passwordEncoder.encode(userDetails.getPassword()));
            //          }

            return userRepository.save(existingUser); // Değişiklikleri kaydet
        } else {
            // Kullanıcı bulunamazsa bir hata fırlatabilirsiniz
            throw new RuntimeException("Kullanıcı bulunamadı: " + id);
        }
    }
    // İhtiyaç duyabileceğiniz diğer CRUD metotları
}