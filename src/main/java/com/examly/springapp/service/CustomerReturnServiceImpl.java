package com.examly.springapp.service;

import java.util.List;
import org.springframework.stereotype.Service;
import com.examly.springapp.model.CustomerReturn;
import com.examly.springapp.repository.CustomerReturnRepo;

@Service
public class CustomerReturnServiceImpl implements CustomerReturnService {

    private final CustomerReturnRepo repo;

    public CustomerReturnServiceImpl(CustomerReturnRepo repo) {
        this.repo = repo;
    }

    @Override
    public CustomerReturn addCustomerReturn(CustomerReturn customerReturn) {
        return repo.save(customerReturn);
    }

    @Override
    public List<CustomerReturn> getAllCustomerReturns() {
        return repo.findAll();
    }

    @Override
    public CustomerReturn getCustomerReturnById(Long id) {
        return repo.findById(id).orElse(null);
    }
}
