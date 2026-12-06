package com.vistula.crudrest.controller;

import com.vistula.crudrest.model.Customer;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {

    private final Map<Long, Customer> storage = new ConcurrentHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    public CustomerController() {
        // Стартовые данные, чтобы GET /api/customers сразу что-то возвращал
        saveInitial(new Customer(null, "John", "Doe", "john.doe@example.com"));
        saveInitial(new Customer(null, "Anna", "Smith", "anna.smith@example.com"));
    }

    private void saveInitial(Customer c) {
        long id = idGenerator.getAndIncrement();
        c.setId(id);
        storage.put(id, c);
    }

    // 1. GET /api/customers и GET /api/customers?name=John
    @GetMapping
    public ResponseEntity<List<Customer>> getAll(@RequestParam(required = false) String name) {
        List<Customer> all = new ArrayList<>(storage.values());
        if (name != null && !name.isBlank()) {
            String query = name.toLowerCase();
            List<Customer> filtered = all.stream()
                    .filter(c -> (c.getFirstName() != null && c.getFirstName().toLowerCase().contains(query))
                            || (c.getLastName() != null && c.getLastName().toLowerCase().contains(query)))
                    .toList();
            return ResponseEntity.ok(filtered);
        }
        return ResponseEntity.ok(all);
    }

    // 2. GET /api/customers/{id}
    @GetMapping("/{id}")
    public ResponseEntity<Customer> getById(@PathVariable Long id) {
        Customer customer = storage.get(id);
        if (customer == null) {
            return ResponseEntity.notFound().build(); // 404 Not Found
        }
        return ResponseEntity.ok(customer); // 200 OK
    }

    // 3. POST /api/customers
    @PostMapping
    public ResponseEntity<Customer> create(@RequestBody Customer customer) {
        if (isInvalid(customer)) {
            return ResponseEntity.badRequest().build(); // 400 Bad Request
        }
        long id = idGenerator.getAndIncrement();
        customer.setId(id);
        storage.put(id, customer);
        return ResponseEntity.status(HttpStatus.CREATED).body(customer); // 201 Created
    }

    // 4. PUT /api/customers/{id}
    @PutMapping("/{id}")
    public ResponseEntity<Customer> update(@PathVariable Long id, @RequestBody Customer updated) {
        if (isInvalid(updated)) {
            return ResponseEntity.badRequest().build(); // 400 Bad Request
        }
        if (!storage.containsKey(id)) {
            return ResponseEntity.notFound().build(); // 404 Not Found
        }
        updated.setId(id);
        storage.put(id, updated);
        return ResponseEntity.ok(updated); // 200 OK
    }

    // 5. DELETE /api/customers/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (storage.remove(id) == null) {
            return ResponseEntity.notFound().build(); // 404 Not Found
        }
        return ResponseEntity.noContent().build(); // 204 No Content
    }

    private boolean isInvalid(Customer c) {
        return c == null
                || c.getFirstName() == null || c.getFirstName().isBlank()
                || c.getLastName() == null || c.getLastName().isBlank()
                || c.getEmail() == null || c.getEmail().isBlank();
    }

    @GetMapping("/statistics")
    public ResponseEntity getStatistics() {
        return ResponseEntity.ok(Map.of(
                "totalCustomers", storage.size(),
                "contributorStudentId", "72997"
        ));
    }
}
