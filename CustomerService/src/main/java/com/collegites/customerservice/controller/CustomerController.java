package com.collegites.customerservice.controller;

import com.collegites.customerservice.dto.CustomerDTO;
import com.collegites.customerservice.service.CustomerService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;


@RestController
@RequestMapping("/customer")
public class CustomerController {

 private final CustomerService customerService;
 private RestTemplate restTemplate;

 public CustomerController(CustomerService customerService, RestTemplate restTemplate) {
  this.customerService = customerService;
  this.restTemplate=restTemplate;
 }

 // Create customer
 @PostMapping("/add")
 public ResponseEntity<CustomerDTO> createCustomer(@Valid @RequestBody CustomerDTO customerDTO) {

  Boolean merchantValid = restTemplate.getForObject(
          "http://localhost:8082/merchant/check-id/" + customerDTO.getMerchantId(),
          Boolean.class);

  if (Boolean.TRUE.equals(merchantValid) ) {
     CustomerDTO savedCustomer = customerService.saveCustomer(customerDTO);
   return ResponseEntity.status(HttpStatus.CREATED).body(savedCustomer);
  } else {
   return new ResponseEntity<>(null, HttpStatus.NOT_FOUND);
  }
 }

 //  Get customer by customerId OR get all customers
 @GetMapping("/get")
 public ResponseEntity<?> getCustomers(@RequestParam(required = false) UUID customerId) {
  if (customerId != null) {
   CustomerDTO customerDTO = customerService.getCustomerByCustomerId(customerId);
   return ResponseEntity.ok(customerDTO);
  } else {
   List<CustomerDTO> customers = customerService.getAllCustomers();
   return ResponseEntity.ok(customers);
  }
 }

 //  Update customer by customerId
 @PutMapping("/update/{customerId}")
 public ResponseEntity<CustomerDTO> updateCustomer(
         @PathVariable UUID customerId,
         @Valid @RequestBody CustomerDTO customerDetails) {

  CustomerDTO updatedCustomer = customerService.updateCustomer(customerId, customerDetails);
  return ResponseEntity.ok(updatedCustomer);
 }

 //  Delete customer by customerId
 @DeleteMapping("/delete/{customerId}")
 public ResponseEntity<Map<String, String>> deleteCustomer(@PathVariable UUID customerId) {
  Map<String, String> response = new HashMap<>();
  String result=customerService.deleteCustomer(customerId);
  response.put("message", result);
  return ResponseEntity.ok(response);
 }

 // Check if customerId is valid
 @GetMapping("/check-id/{customerId}")
 public ResponseEntity<?> checkCustomerIdValid(@PathVariable UUID customerId){
  CustomerDTO customer=customerService.getCustomerByCustomerId(customerId);
  if(customer!=null){
   return new ResponseEntity<>(true, HttpStatus.OK);
  }
  else{
   return new ResponseEntity<>(false,HttpStatus.OK);
 }
 }

}
