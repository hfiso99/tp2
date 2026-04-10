package com.example.demo.web;

import com.example.demo.entities.Product;
import com.example.demo.repositories.ProductRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductRepository productRepository;

    public ProductController(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    // 📄 1. Afficher tous les produits
    @GetMapping
    public List<Product> getAll(){
        return productRepository.findAll();
    }

    // 🔍 2. Afficher un produit par ID
    @GetMapping("/{id}")
    public Product getOne(@PathVariable Long id){
        return productRepository.findById(id).orElse(null);
    }

    // ➕ 3. Ajouter un produit
    @PostMapping
    public Product create(@RequestBody Product p){
        return productRepository.save(p);
    }

    // ✏️ 4. Modifier un produit
    @PutMapping("/{id}")
    public Product update(@PathVariable Long id, @RequestBody Product p){

        Product existing = productRepository.findById(id).orElse(null);

        if(existing != null){
            existing.setName(p.getName());
            existing.setPrice(p.getPrice());
            existing.setQuantity(p.getQuantity());
            return productRepository.save(existing);
        }

        return null;
    }

    // ❌ 5. Supprimer un produit
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id){
        productRepository.deleteById(id);
    }
}