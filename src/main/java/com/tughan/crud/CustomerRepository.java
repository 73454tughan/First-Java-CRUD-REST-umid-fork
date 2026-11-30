package com.tughan.crud;

import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class CustomerRepository {

    private final Map<Long, Customer> store = new ConcurrentHashMap<>();
    private final AtomicLong idCounter = new AtomicLong(1);

    public CustomerRepository() {
        // Add a couple of sample customers so the app is not empty on start
        save(new Customer(null, "Alice", "Smith", "alice@example.com"));
        save(new Customer(null, "Bob", "Jones", "bob@example.com"));
    }

    public List<Customer> findAll() {
        return new ArrayList<>(store.values());
    }

    public Optional<Customer> findById(Long id) {
        return Optional.ofNullable(store.get(id));
    }

    public Customer save(Customer customer) {
        if (customer.getId() == null) {
            customer.setId(idCounter.getAndIncrement());
        }
        store.put(customer.getId(), customer);
        return customer;
    }

    public boolean deleteById(Long id) {
        return store.remove(id) != null;
    }

    public long count() {
        return store.size();
    }
}
