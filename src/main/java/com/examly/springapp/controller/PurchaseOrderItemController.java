package com.examly.springapp.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.Product;
import com.examly.springapp.model.PurchaseOrder;
import com.examly.springapp.model.PurchaseOrderItem;

import com.examly.springapp.service.PurchaseOrderItemService;
import com.examly.springapp.repository.ProductRepo;
import com.examly.springapp.repository.PurchaseOrderRepo;

@RestController
@RequestMapping("/api/purchase-order-items")
public class PurchaseOrderItemController {

    private final PurchaseOrderItemService service;
    private final PurchaseOrderRepo orderRepo;
    private final ProductRepo productRepo;

    public PurchaseOrderItemController(PurchaseOrderItemService service, 
                                       PurchaseOrderRepo orderRepo,
                                       ProductRepo productRepo) {
        this.service = service;
        this.orderRepo = orderRepo;
        this.productRepo = productRepo;
    }


    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public PurchaseOrderItem addItem(@RequestBody PurchaseOrderItem item) {

        Long orderId = item.getPurchaseOrder().getPurchaseOrderId();
        Long productId = item.getProduct().getProductId();

        PurchaseOrder order = orderRepo.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        Product product = productRepo.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        item.setPurchaseOrder(order);
        item.setProduct(product);

        return service.addOrderItem(item);
    }

    @GetMapping("/order/{id}")
    public List<PurchaseOrderItem> getItems(@PathVariable Long id) {
        return service.getItemsByOrderId(id);
    }
}
