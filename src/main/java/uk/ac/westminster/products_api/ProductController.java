package uk.ac.westminster.products_api;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

// HTTP handling only - no data stored here, every call goes to the service.
@RestController
public class ProductController {

    // Spring creates the ProductService and hands it over. We never call new.
    @Autowired
    private ProductService productService;

    // Activity 2
    @GetMapping("/products")
    public List<Product> getAllProducts() {
        return productService.getAllProducts();
    }

    // Tutorial 5, Activity 5 - one endpoint, many voices
    @GetMapping("/products/summaries")
    public List<String> getSummaries() {
        return productService.getAllSummaries();
    }

    // Activity 5 - literal path, declared so it can't clash with /products/{id}
    @GetMapping("/products/search")
    public List<Product> search(@RequestParam String name) {
        return productService.findByName(name);
    }

    // Activity 3 - returns 200 with empty body when not found (fixed in Lecture 6)
    @GetMapping("/products/{id}")
    public Product getProductById(@PathVariable Long id) {
        return productService.getProductById(id).orElse(null);
    }

    // Activity 3
    // Tutorial 5: Product is now abstract, so Jackson cannot build one from JSON.
    // Temporary fix - accept a concrete DigitalProduct (proper fix in Lectures 6/7).
    @PostMapping("/products")
    public Product addProduct(@RequestBody DigitalProduct product) {
        return productService.addProduct(product);
    }

    // Activity 4
    @DeleteMapping("/products/{id}")
    public void deleteProduct(@PathVariable Long id) {
        productService.deleteProduct(id);
    }
}