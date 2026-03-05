package sn.isi.l3gl.core.service;

import org.springframework.stereotype.Service;
import sn.isi.l3gl.core.entity.Product;
import sn.isi.l3gl.core.repository.ProductRepository;

import java.util.List;

//version 0.0.1-SNAPSHOT-create-product-
@Service
public class ProductService {
    private final ProductRepository repository;

    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }
    public Product createProduct(Product product) {
        return repository.save(product);
    }
    public List<Product> listProducts() {
        return repository.findAll();
    }
    public Product updateQuantity(Long id, Integer quantity) {
        Product product = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Produit non trouvé : " + id));
        product.setQuantity(quantity);
        return repository.save(product);
    }
    //0.2.0-SNAPSHOT-count-low-stock-products
    public long countLowStockProducts() {
        return repository.countByQuantityLessThanEqual(5);
    }

}
