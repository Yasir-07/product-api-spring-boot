package com.example.puma;

import java.util.List;

import org.springframework.stereotype.Service;


@Service
public class ProductService {
    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<Product> getAllProducts(){
        return productRepository.findAll();

    }

    public Product getProductById(Long id){
        return productRepository.findById(id)
                .orElseThrow(()-> new ProductNotFoundException("Product not found with the id "+id));
    }

    public Product createProduct(Product product){
        return productRepository.save(product);
    }

    public Product updateProduct(Long id, Product updatedProduct){
        Product prod = getProductById(id);
        prod.setName(updatedProduct.getName());
        prod.setPrice(updatedProduct.getPrice());
        return productRepository.save(prod);
    }

    public void deleteProduct(Long id){
        if (!productRepository.existsById(id)){
            throw new ProductNotFoundException("Product not found with id "+ id + " to delete.");
        }
        productRepository.deleteById(id);
    }

    public List<Product> searchProduct(String name){
        if (name == null || name.isBlank()){
            return this.getAllProducts();
        }
        return productRepository.findByNameContainingIgnoreCase(name);

    }
}
