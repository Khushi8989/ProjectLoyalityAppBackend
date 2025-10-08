package com.collegites.TransactionService.controller;

import com.collegites.TransactionService.model.Transactions;
import com.collegites.TransactionService.model.paymentMode.PaymentMethod;
import com.collegites.TransactionService.service.TransactionService;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.Valid;
import jakarta.validation.Validator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;
import java.util.*;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/transaction")
public class TransactionController {

    @Autowired
    TransactionService service;

    @Autowired
    private Validator validator;

    @Autowired
    private RestTemplate restTemplate;

    @GetMapping("/get")
    public List<Transactions> getTransaction(@RequestParam(required = false) UUID transactionId){
        if(transactionId!=null){
            List<Transactions> list =new ArrayList<>();
            list.add(service.getTransactionById(transactionId));
            return list;
        }
        else {
            System.out.println(service.getTransactions()+"");
            return service.getTransactions();
        }
    }

    @GetMapping("/customer/{customerId}")
    public ResponseEntity<List<?>> getTransactionByCustomerId(@PathVariable UUID customerId){
        List<Transactions> transactionsList= service.getTransactionByCustomerId(customerId);
        if(transactionsList.isEmpty()){
            return null;
        }
        return ResponseEntity.ok(transactionsList);
    }

    @GetMapping("/merchant/{merchantId}")
    public ResponseEntity<List<Transactions>> getTransactionByMerchantId(@PathVariable UUID merchantId){
        List<Transactions> transactionsList= service.getTransactionByMerchantId(merchantId);
        return ResponseEntity.ok(transactionsList);
    }

    @PostMapping("/add")
    public ResponseEntity<?> createTransaction(@RequestBody Transactions transaction) {
        Set<ConstraintViolation<PaymentMethod>> violations = validator.validate(transaction.getMethod());
        if (!violations.isEmpty()) {
            List<String> errors = violations.stream()
                    .map(ConstraintViolation::getMessage)
                    .collect(Collectors.toList());
            return ResponseEntity.badRequest().body(errors);
        }

        if(transaction.getMethod() == null) {
            return new ResponseEntity<>("select any mode of Payment Method",HttpStatus.NOT_FOUND);
        }

        try {
            ResponseEntity<Boolean> customerResponse = restTemplate.exchange(
                    "http://localhost:8084/customer/check-id/" + transaction.getCustomerId(),
                    HttpMethod.GET,
                    null,
                    Boolean.class
            );

            ResponseEntity<Boolean> merchantResponse = restTemplate.exchange(
                    "http://localhost:8082/merchant/check-id/" + transaction.getMerchantId(),
                    HttpMethod.GET,
                    null,
                    Boolean.class
            );

            boolean customerValid = Boolean.TRUE.equals(customerResponse.getBody());
            boolean merchantValid = Boolean.TRUE.equals(merchantResponse.getBody());

            if (customerValid && merchantValid) {
                return ResponseEntity.ok(service.createTransaction(transaction));
            } else if (!customerValid && merchantValid) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body("Customer not found with ID: " + transaction.getCustomerId());
            } else if (customerValid && !merchantValid) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body("Merchant not found with ID: " + transaction.getMerchantId());
            } else {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body("Customer and Merchant not found with IDs: " +
                                transaction.getCustomerId() + ", " + transaction.getMerchantId());
            }

        } catch (HttpClientErrorException.NotFound ex) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Customer or Merchant not found.");
        }
    }


    @PutMapping("/update")
    public ResponseEntity<Transactions> updateTransaction(@Valid @RequestBody Transactions transaction) {
        Transactions existing = service.getTransactionById(transaction.getTransactionId());
        if (existing == null) {
            return ResponseEntity.notFound().build();
        }
        Transactions updated = service.updateTransaction(transaction);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/delete/{transactionId}")
    public ResponseEntity<Map<String, String>> deleteTransaction(@PathVariable UUID transactionId) {
        String result = service.deleteTransaction(transactionId);

        Map<String, String> response = new HashMap<>();
        response.put("message", result);

        return ResponseEntity.ok(response);
    }

}
