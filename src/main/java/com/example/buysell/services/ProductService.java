package com.example.buysell.services;

import com.example.buysell.models.Image;
import com.example.buysell.models.Product;
import com.example.buysell.repositories.ProductRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RequiredArgsConstructor
@Slf4j
@Service
public class ProductService {
    private final ProductRepository productsRepository;

    public List<Product> listProducts(String title) {
        if (title != null) return productsRepository.findByTitle(title);
        else return productsRepository.findAll();
    }

    // * MultipartFile -> в форме будет запрашивать выбрать фотографию
    public void saveProduct(Product product, MultipartFile file1, MultipartFile file2, MultipartFile file3) throws IOException {
        Image image1 = new Image();
        Image image2;
        Image image3;

        zalupa(file1, product);
        zalupa(file2, product);
        zalupa(file3, product);

        image1.setPreviewImage(true); // * устанавливаем первую фотографию в качестве превьюшной

        log.info("Saving new product. Title: {}; description: {}", product.getTitle(), product.getDescription());

        Product productFromDb = productsRepository.save(product);
        // * берём id первой фотки продукта из бд и устанавливаем его id в поле setPreviewImageId
        productFromDb.setPreviewImageId(productFromDb.getImages().getFirst().getId());
        productsRepository.save(product);

        productsRepository.save(product);
    }

    private Image toImageEntity(MultipartFile file) throws IOException {
        Image image = new Image();
        image.setName(file.getName());
        image.setOriginalFileName(file.getOriginalFilename());
        image.setContentType(file.getContentType());
        image.setSize(file.getSize());
        image.setBytes(file.getBytes());

        return image;
    }

    private void zalupa(MultipartFile file, Product product) throws IOException {
        if (file.getSize() != 0) {
            Image image = toImageEntity(file);
            product.addImageToProduct(image);
        }
    }

    public Product getProductById(Long id) {
        return productsRepository.findById(id).orElse(null);
    }

    public void deleteProduct(Long id) {
        productsRepository.deleteById(id);
    }
}
