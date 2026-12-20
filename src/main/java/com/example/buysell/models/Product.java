package com.example.buysell.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Generated;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "products")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Product {
    @Id @GeneratedValue(strategy = GenerationType.AUTO) @Column(name = "id") private Long id;
    @Column(name = "title") private String title;
    @Column(name = "description", columnDefinition = "text") private String description;
    @Column(name = "price") private int price;
    @Column(name = "city") private String city;
    @Column(name = "author") private String author;

    // * CascadeType.ALL -> при удалении товара из бд, удаляются все связанные с ним фотки
    // * lazy -> подгружая товар, подгружаем не все связанные с ним фотки
    // * OneToMany со стороны товара (у одного товара много фоток)
    // * mappedBy -> все эти свойства принадлежат продукту (короче связь с товаром)
    @OneToMany(cascade = CascadeType.ALL, fetch = FetchType.LAZY, mappedBy = "product")
    private List<Image> images = new ArrayList<>();
    private Long previewImageId;
    private LocalDateTime dateOdCreated;

    @PrePersist
    private void init() {
        dateOdCreated = LocalDateTime.now();
    }

    public void addImageToProduct(Image image) {
        image.setProduct(this);
        images.add(image);
    }
}
