package hu.haladojava.elsoora.services;

import hu.haladojava.elsoora.entities.Product;
import hu.haladojava.elsoora.repositories.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;

@Service
public class ProductService {
    private final ProductRepository productRepository;
    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<Product> findAll() {
        return productRepository.findAll();
    }

    public Product findById(Long id) {
        return productRepository.findById(id).orElseThrow(() -> new IllegalStateException("product not found"));
    }
    public Product save(Product product) {
        return productRepository.save(product);
    }

    public Product update(Long id, Product product) {
        return productRepository.save(product);
    }

    public void delete(Long id) {
        Product product = productRepository.findById(id).orElseThrow(()  -> new IllegalStateException("product not found"));
        productRepository.delete(product);
    }
    public List<Product> findByManufacturer(String manufacturer) {
        return productRepository.findByManufacturer(manufacturer);
    }

    public Product getCheapestProduct(){
        List<Product> products = productRepository.findAll();
        return products.stream().min(Comparator.comparing(Product::getPrice)).orElseThrow(() -> new IllegalStateException("product not found"));
    }
}
