package com.example.reactspringbootapp.repository;/*
 * Adem Yilmaz
 *
 */
import com.example.reactspringbootapp.model.Content;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.Optional;
import java.util.List; // findByPageName dışında tümünü listelemek için eklenebilir.

/**
 * Content dokümanları için Spring Data MongoDB Repository arayüzü.
 * Bu arayüz, MongoDB'deki "contents" koleksiyonu ile etkileşim kurmak için
 * temel CRUD (Create, Read, Update, Delete) operasyonlarını sağlar.
 *
 * extends MongoRepository<Content, String>:
 * - Content: Bu Repository'nin yöneteceği Model sınıfı (MongoDB doküman tipi).
 * - String: Content modelindeki @Id alanının veri tipi (MongoDB'de _id genellikle String'dir).
 */
public interface ContentRepository extends MongoRepository<Content, String> {

    /**
     * Belirli bir 'pageName' alanına sahip Content dokümanını bulur.
     * Spring Data, metod adlandırma kuralına göre bu metodu otomatik olarak uygular.
     * Örneğin, `findBy<FieldName>` şeklinde metod tanımlayarak sorgu oluşturabilirsiniz.
     *
     * @param pageName Aranacak sayfa adı (örn: "home", "about").
     * @return Bulunan Content nesnesini içeren bir Optional, bulunamazsa boş bir Optional.
     */
    Optional<Content> findByPageName(String pageName);

    // İhtiyaca göre başka özel sorgu metotları ekleyebilirsiniz.
    // Örneğin:
    // List<Content> findByContentTextContaining(String keyword); // İçerik metninde anahtar kelime arama
    // List<Content> findByPageNameOrderByContentTextAsc(String pageName); // Sayfa adına göre sıralama
}