package com.examly.springapp.controller;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import com.examly.springapp.model.CustomerReturn;
import com.examly.springapp.model.Product;
import com.examly.springapp.repository.ProductRepo;
import com.examly.springapp.service.CustomerReturnService;



@RestController
@RequestMapping("/api/customer-returns")
public class CustomerReturnController {

    private final CustomerReturnService service;
    private final ProductRepo productRepo;

    public CustomerReturnController(CustomerReturnService service, ProductRepo productRepo) {
        this.service = service;
        this.productRepo = productRepo;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CustomerReturn addReturn(@RequestBody CustomerReturn customerReturn) {

        Long productId = customerReturn.getProduct().getProductId();
        Product product = productRepo.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        customerReturn.setProduct(product);

        return service.addCustomerReturn(customerReturn);
    }

    @GetMapping
    public List<CustomerReturn> getAllReturns() {
        return service.getAllCustomerReturns();
    }

    @GetMapping("/{id}")
    public CustomerReturn getReturnById(@PathVariable Long id) {
        return service.getCustomerReturnById(id);
    }
}

