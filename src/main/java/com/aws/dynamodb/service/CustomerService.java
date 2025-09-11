package com.aws.dynamodb.service;

import com.aws.dynamodb.entity.Customer;
import com.aws.dynamodb.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class CustomerService {

    private final CustomerRepository customerRepository;

    public Mono<Void> createCustomer(Customer customer) {
        return customerRepository.save(customer);
    }

    public Mono<Customer> getCustomer(String id) {
        return customerRepository.findById(id)
            .switchIfEmpty(Mono.error(new RuntimeException("Customer not found")));
    }

    public Flux<Customer> getAllCustomers() {
        return customerRepository.findAll();
    }

    public Mono<Void> deleteCustomer(String id) {
        return customerRepository.delete(id);
    }
}
