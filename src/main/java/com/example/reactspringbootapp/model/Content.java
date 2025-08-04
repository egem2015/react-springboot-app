package com.example.reactspringbootapp.model;/*
 * Adem Yilmaz
 *
 */

import lombok.Data;          // Lombok: Otomatik getter, setter, toString, equals, hashCode sağlar
import lombok.NoArgsConstructor; // Lombok: Parametresiz yapıcı metot (constructor) oluşturur
import lombok.AllArgsConstructor; // Lombok: Tüm alanları içeren yapıcı metot oluşturur
import org.springframework.data.annotation.Id; // Spring Data: Doküman ID'sini belirtir
import org.springframework.data.mongodb.core.mapping.Document; // Spring Data MongoDB: MongoDB koleksiyonunu eşler

/**
 * MongoDB'deki "contents" koleksiyonundaki her bir dokümanı temsil eden model sınıfı.
 * Bir web sayfasının içeriğini (başlığını, ana metnini vb.) saklamak için kullanılır.
 */
@Data // Lombok anotasyonu: Aşağıdaki tüm boilerplate kodunu otomatik olarak üretir:
// - Her alan için getter metotları
// - Her alan için setter metotları
// - toString() metodu
// - equals() ve hashCode() metotları
@NoArgsConstructor // Lombok anotasyonu: Public parametresiz bir yapıcı metot oluşturur (Örn: `public Content() {}`)
@AllArgsConstructor // Lombok anotasyonu: Tüm argümanları alan bir yapıcı metot oluşturur (Örn: `public Content(String id, String pageName, String contentText) {}`)
@Document(collection = "contents") // Spring Data MongoDB anotasyonu: Bu sınıfın MongoDB'deki hangi koleksiyona eşleneceğini belirtir.
// Eğer belirtmezseniz, sınıf adının küçük harfle başlayan hali (content) kullanılır.
public class Content {

    /**
     * Dokümanın benzersiz tanımlayıcısı (ID).
     * MongoDB'de "_id" alanı olarak saklanır.
     * Spring Data, bu alanı otomatik olarak yönetir (oluşturma ve eşleme).
     */
    @Id
    private String id;

    /**
     * Sayfanın benzersiz adını veya tanımlayıcısını temsil eder (örn: "home", "about", "contact").
     * Bu alan, frontend'den gelen istekleri ilgili içeriğe eşlemek için kullanılır.
     */
    private String pageName;

    /**
     * Sayfanın ana metin içeriğini saklar.
     * Bu, frontend'de görüntülenecek olan dinamik kısımdır.
     */
    private String contentText;

    // Eğer Lombok kullanmıyorsanız, bu alanlar için yukarıdaki @Data, @NoArgsConstructor, @AllArgsConstructor
    // anotasyonlarının sağladığı getter, setter ve constructor metotlarını manuel olarak eklemeniz gerekir.
    // Örnek:

    /*
    // Parametresiz Constructor (NoArgsConstructor yerine)
    public Content() {
    }

    // Tüm Alanları Alan Constructor (AllArgsConstructor yerine)
    public Content(String id, String pageName, String contentText) {
        this.id = id;
        this.pageName = pageName;
        this.contentText = contentText;
    }*/

    // Getter Metotları (@Data yerine)
    public String getId() {
        return id;
    }

    public String getPageName() {
        return pageName;
    }

    public String getContentText() {
        return contentText;
    }

    // Setter Metotları (@Data yerine)
    public void setId(String id) {
        this.id = id;
    }

    public void setPageName(String pageName) {
        this.pageName = pageName;
    }

    public void setContentText(String contentText) {
        this.contentText = contentText;
    }

    // toString() Metodu (@Data yerine)
    @Override
    public String toString() {
        return "Content{" +
               "id='" + id + '\'' +
               ", pageName='" + pageName + '\'' +
               ", contentText='" + contentText + '\'' +
               '}';
    }
    
}