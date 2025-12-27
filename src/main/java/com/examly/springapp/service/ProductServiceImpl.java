package com.examly.springapp.service;

import java.util.List;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Product;
import com.examly.springapp.repository.ProductRepo;

@Service
public class ProductServiceImpl implements ProductService {

    private final ProductRepo repo;

    public ProductServiceImpl(ProductRepo repo) {
        this.repo = repo;
    }

    @Override
    public Product addProduct(Product product) {
        return repo.save(product);
    }

   @Override
   public List<Product> getAllProducts() {
    return repo.findAll();  // return list even if empty
   }


   @Override
public Product getProductById(Long id) {
    return repo.findById(id).orElse(null);
}

    @Override
    public Product updateProduct(Long id, Product updatedProduct) {
        Product product = repo.findById(id).orElse(null);
        if(product != null){
            product.setProductName(updatedProduct.getProductName());
            product.setDescription(updatedProduct.getDescription());
            product.setPrice(updatedProduct.getPrice());
            product.setStockQuantity(updatedProduct.getStockQuantity());
            return repo.save(product);
        }
        return null;
    }

    @Override
    public void deleteProduct(Long id) {
         repo.deleteById(id);
    }
}
