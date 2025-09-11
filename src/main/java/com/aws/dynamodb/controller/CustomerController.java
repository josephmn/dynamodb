package com.aws.dynamodb.controller;

import com.aws.dynamodb.entity.Customer;
import com.aws.dynamodb.service.CustomerService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/v1/customers")
@RequiredArgsConstructor
public class CustomerController {

    private final CustomerService service;

    @GetMapping
    public Flux<Customer> getAll() {
        return service.getAllCustomers();
    }

    @GetMapping("/{id}")
    public Mono<Customer> get(@PathVariable String id) {
        return service.getCustomer(id);
    }

    @PostMapping
    public Mono<String> create(@RequestBody Customer customer) {
        return service.createCustomer(customer)
            .thenReturn("Customer created!");
    }

    @DeleteMapping("/{id}")
    public Mono<String> delete(@PathVariable String id) {
        return service.deleteCustomer(id).thenReturn("Customer deleted!");
    }
}
