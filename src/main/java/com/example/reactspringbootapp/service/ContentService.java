package com.example.reactspringbootapp.service;/*
 * Adem Yilmaz
 *
 */
import com.example.reactspringbootapp.model.Content;
import com.example.reactspringbootapp.repository.ContentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.List; // Tüm içerikleri almak için ekledik

@Service // Bu sınıfın bir Spring servisi olduğunu belirtir
public class ContentService {

    private final ContentRepository contentRepository; // ContentRepository'yi enjekte edeceğiz

    // Constructor Injection (Bağımlılık Enjeksiyonu için en iyi yöntem)
    @Autowired
    public ContentService(ContentRepository contentRepository) {
        this.contentRepository = contentRepository;
    }

    /**
     * Veritabanından belirli bir sayfa adına göre içerik getirir.
     *
     * @param pageName Sayfanın adı (örn: "home", "about").
     * @return Bulunan Content nesnesini içeren bir Optional, bulunamazsa boş bir Optional.
     */
    public Optional<Content> getContentByPageName(String pageName) {
        // Repository'deki custom metodu çağırıyoruz
        return contentRepository.findByPageName(pageName);
    }

    /**
     * Yeni bir içerik kaydeder veya mevcut bir içeriği günceller.
     * Eğer Content nesnesinin id alanı boşsa (null), yeni bir kayıt oluşturur.
     * Eğer id doluysa, mevcut kaydı günceller.
     *
     * @param content Kaydedilecek veya güncellenecek Content nesnesi.
     * @return Kaydedilen veya güncellenen Content nesnesi.
     */
    public Content saveContent(Content content) {
        return contentRepository.save(content);
    }

    /**
     * Tüm içerikleri veritabanından getirir.
     *
     * @return Tüm Content nesnelerinin listesi.
     */
    public List<Content> getAllContents() {
        return contentRepository.findAll();
    }

    /**
     * Belirli bir ID'ye sahip içeriği siler.
     *
     * @param id Silinecek içeriğin ID'si.
     */
    public void deleteContent(String id) {
        contentRepository.deleteById(id);
    }

    // İhtiyaca göre başka iş mantığı metotları eklenebilir.
    // Örneğin, içeriği ID'ye göre almak, içeriği güncellemek vb.
    // public Optional<Content> getContentById(String id) {
    //     return contentRepository.findById(id);
    // }
}