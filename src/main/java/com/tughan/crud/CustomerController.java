package com.tughan.crud;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api")
public class CustomerController {

    private final CustomerRepository repository;

    public CustomerController(CustomerRepository repository) {
        this.repository = repository;
    }

    // GET /api/customers  or  GET /api/customers?name=John
    @GetMapping("/customers")
    public List<Customer> getAll(@RequestParam(required = false) String name) {
        List<Customer> all = repository.findAll();
        if (name == null || name.isBlank()) {
            return all;
        }
        String lower = name.toLowerCase();
        return all.stream()
                .filter(c -> c.getFirstName().toLowerCase().contains(lower)
                          || c.getLastName().toLowerCase().contains(lower))
                .collect(Collectors.toList());
    }

    // GET /api/customers/{id}
    @GetMapping("/customers/{id}")
    public ResponseEntity<Customer> getById(@PathVariable Long id) {
        Optional<Customer> customer = repository.findById(id);
        return customer.map(ResponseEntity::ok)
                       .orElse(ResponseEntity.notFound().build());
    }

    // POST /api/customers
    @PostMapping("/customers")
    public ResponseEntity<Customer> create(@RequestBody Customer customer) {
        if (!isValid(customer)) {
            return ResponseEntity.badRequest().build();
        }
        customer.setId(null); // force new ID
        Customer saved = repository.save(customer);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    // PUT /api/customers/{id}
    @PutMapping("/customers/{id}")
    public ResponseEntity<Customer> update(@PathVariable Long id, @RequestBody Customer customer) {
        if (repository.findById(id).isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        if (!isValid(customer)) return ResponseEntity.badRequest().build();
        customer.setId(id);
        return ResponseEntity.ok(repository.save(customer));
    }

    // DELETE /api/customers/{id}
    @DeleteMapping("/customers/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!repository.deleteById(id)) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }

    private boolean isValid(Customer customer) {
        return customer.getFirstName() != null && !customer.getFirstName().isBlank()
            && customer.getLastName() != null && !customer.getLastName().isBlank()
            && customer.getEmail() != null && customer.getEmail().contains("@");
    }

    // GET /api/info
    @GetMapping("/info")
    public Map<String, String> info() {
        return Map.of(
            "studentId", "72995",
            "applicationName", "First Java CRUD REST",
            "version", "1.0.0"
        );
    }
}
