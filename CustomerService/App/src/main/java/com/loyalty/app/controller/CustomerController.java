package com.loyalty.app.controller;

import com.loyalty.app.model.Customer;
import com.loyalty.app.service.impl.CustomerServiceImpl;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;


@RestController
@RequestMapping("/api/customers")
public class CustomerController {

 private final CustomerServiceImpl customerService;
 public CustomerController(CustomerServiceImpl customerService) {
  this.customerService = customerService;
 }

 // 🔹 Create customer
 @PostMapping
 public ResponseEntity<Customer> createCustomer(@Valid @RequestBody Customer customer) {
  Customer savedCustomer = customerService.saveCustomer(customer);
  return ResponseEntity.status(HttpStatus.CREATED).body(savedCustomer);
 }

 // 🔹 Get customer by customerId OR get all customers
 @GetMapping
 public ResponseEntity<?> getCustomers(@RequestParam(required = false) UUID customerId) {
  if (customerId != null) {
   Customer customer = customerService.getCustomerByCustomerId(customerId);
   return ResponseEntity.ok(customer);
  } else {
   List<Customer> customers = customerService.getAllCustomers();
   return ResponseEntity.ok(customers);
  }
 }

 // 🔹 Update customer by customerId
 @PutMapping("/{customerId}")
 public ResponseEntity<Customer> updateCustomer(
         @PathVariable UUID customerId,
         @Valid @RequestBody Customer customerDetails) {

  Customer updatedCustomer = customerService.updateCustomer(customerId, customerDetails);
  return ResponseEntity.ok(updatedCustomer);
 }

 // 🔹 Delete customer by customerId
 @DeleteMapping("/{customerId}")
 public ResponseEntity<Void> deleteCustomer(@PathVariable UUID customerId) {
  customerService.deleteCustomer(customerId);
  return ResponseEntity.noContent().build();
 }


 @GetMapping("/{customerId}")
 public ResponseEntity<UUID> getMerchantId(@PathVariable UUID customerId) {
   UUID merchantId = customerService.getMerchantByCustomerId(customerId);
   return ResponseEntity.ok(merchantId);
 }
}
