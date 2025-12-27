package com.examly.springapp.service;

import java.util.List;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.PurchaseOrder;
import com.examly.springapp.model.Supplier;
import com.examly.springapp.repository.PurchaseOrderRepo;
import com.examly.springapp.repository.SupplierRepo;

@Service
public class PurchaseOrderServiceImpl implements PurchaseOrderService {

    private final PurchaseOrderRepo purchaseOrderRepository;
    private final SupplierRepo supplierRepository;

    public PurchaseOrderServiceImpl(PurchaseOrderRepo purchaseOrderRepository,
                                    SupplierRepo supplierRepository) {
        this.purchaseOrderRepository = purchaseOrderRepository;
        this.supplierRepository = supplierRepository;
    }

    @Override
    public PurchaseOrder createPurchaseOrder(PurchaseOrder order) {
        Supplier supplier = supplierRepository.findById(order.getSupplier().getSupplierId())
                .orElseThrow(() -> new RuntimeException("Supplier not found"));

        order.setSupplier(supplier);
        return purchaseOrderRepository.save(order);
    }

    @Override
    public List<PurchaseOrder> getAllPurchaseOrders() {
        return purchaseOrderRepository.findAll();
    }

    @Override
    public PurchaseOrder getPurchaseOrderById(Long id) {
        return purchaseOrderRepository.findById(id).orElse(null);
    }

    @Override
    public PurchaseOrder updatePurchaseOrder(Long id, PurchaseOrder updatedOrder) {
        PurchaseOrder existing = purchaseOrderRepository.findById(id).orElse(null);

        if(existing != null) {
            existing.setOrderNumber(updatedOrder.getOrderNumber());
            existing.setOrderDate(updatedOrder.getOrderDate());
            existing.setStatus(updatedOrder.getStatus());

            Supplier supplier = supplierRepository.findById(updatedOrder.getSupplier().getSupplierId())
                    .orElseThrow(() -> new RuntimeException("Supplier not found"));

            existing.setSupplier(supplier);
            return purchaseOrderRepository.save(existing);
        }

        return null;
    }
}
