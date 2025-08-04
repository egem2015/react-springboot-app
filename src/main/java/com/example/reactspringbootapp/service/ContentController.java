package com.example.reactspringbootapp.service;/*
 * Adem Yilmaz
 *
 */

import com.example.reactspringbootapp.model.Content;
import com.example.reactspringbootapp.service.ContentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.annotation.PostConstruct;
import org.springframework.security.access.prepost.PreAuthorize; // Bu importu ekleyin!

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/content")
@CrossOrigin(origins = "http://localhost:3000")
public class ContentController {

    private final ContentService contentService;

    @Autowired
    public ContentController(ContentService contentService) {
        this.contentService = contentService;
    }


    @PostConstruct
    public void init() {
        // ... (Mevcut içerik ekleme kodunuz aynı kalabilir) ...
        if (contentService.getContentByPageName("home").isEmpty()) {
            contentService.saveContent(new Content(null, "home", "Spring Boot ve MongoDB'den gelen ana sayfa içeriği."));
        }
        if (contentService.getContentByPageName("about").isEmpty()) {
            contentService.saveContent(new Content(null, "about", "Spring Boot ve MongoDB'den gelen hakkımızda içeriği."));
        }
        if (contentService.getContentByPageName("contact").isEmpty()) {
            contentService.saveContent(new Content(null, "contact", "Spring Boot ve MongoDB'den gelen iletişim içeriği."));
        }
    }

   public ResponseEntity<Map<String, String>> getContent(@PathVariable String pageName) {
        Optional<Content> contentOptional = contentService.getContentByPageName(pageName.toLowerCase());


        System.out.println("contenttttttttttttttttttttttttt.......");
        if (contentOptional.isPresent()) {
            Map<String, String> response = new HashMap<>();
            response.put("content", contentOptional.get().getContentText());
            return new ResponseEntity<>(response, HttpStatus.OK);
        } else {
            Map<String, String> response = new HashMap<>();
            response.put("content", "Bu sayfa için içerik bulunamadı.");
            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
        }
    }

    @PostMapping
   public ResponseEntity<Content> createContent(@RequestBody Content content) {
        Content savedContent = contentService.saveContent(content);
        return new ResponseEntity<>(savedContent, HttpStatus.CREATED);
    }

    @GetMapping("/home") // Bu metot /api/content/home'a karşılık gelir
    public String homeContent() {
        System.out.println("homeContent");

        return "This is the Home content!";
    }

    @GetMapping("/about") // Bu metot /api/content/about'a karşılık gelir
    public String aboutContent() {
        System.out.println("aboutContent");
        return "This is the About content!";
    }

    @GetMapping("/contact") // Bu metot /api/content/contact'a karşılık gelir
   public String contactContent() {
        System.out.println("contactContent");
        return "Contact us at example@example.com!";
    }
}