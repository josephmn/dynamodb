package com.aws.dynamodb.repository;

import com.aws.dynamodb.entity.Customer;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import software.amazon.awssdk.enhanced.dynamodb.DynamoDbAsyncTable;
import software.amazon.awssdk.enhanced.dynamodb.DynamoDbEnhancedAsyncClient;
import software.amazon.awssdk.enhanced.dynamodb.TableSchema;

import java.util.concurrent.CompletableFuture;

@Repository
@RequiredArgsConstructor
public class CustomerRepository {

    private final DynamoDbEnhancedAsyncClient dynamoDbEnhancedAsyncClient;
    private final String tableName = "Customers";

    private DynamoDbAsyncTable<Customer> getTable() {
        return dynamoDbEnhancedAsyncClient.table(tableName, TableSchema.fromBean(Customer.class));
    }

    public Mono<Void> save(Customer customer) {
        CompletableFuture<Void> future = getTable().putItem(customer);
        return Mono.fromFuture(future);
    }

    public Mono<Customer> findById(String id) {
        return Mono.fromFuture(getTable().getItem(r -> r.key(k -> k.partitionValue(id))));
    }

    public Flux<Customer> findAll() {
        return Flux.from(getTable().scan().items());
    }

    public Mono<Void> delete(String id) {
        return Mono.fromFuture(getTable().deleteItem(r -> r.key(k -> k.partitionValue(id))))
            .then();
    }
}
