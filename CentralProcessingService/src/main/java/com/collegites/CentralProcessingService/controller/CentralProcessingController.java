package com.collegites.CentralProcessingService.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;
import java.util.*;

@RestController
@RequestMapping("/central")
public class CentralProcessingController {

    @Autowired
    private RestTemplate restTemplate;

    private final String merchantBaseUrl = "http://localhost:8082/merchant";
    private final String transactionBaseUrl = "http://localhost:8083/transaction";
    private final String customerBaseUrl = "http://localhost:8084/customer";
    private final String earnPointsBaseUrl="http://localhost:8085/earnPoints";

    private final String paymentBaseUrl ="http://localhost:8092/payment";

    // ───── MERCHANT APIs ───────────────────────────────────────────────

    @PreAuthorize("hasAnyRole('ADMIN','SUPER_MERCHANT')")
    @GetMapping("/merchant/get")
    public Object getMerchants(@RequestParam(required = false) UUID merchantId) {
        String url = merchantBaseUrl + "/get";
        if (merchantId != null) {
            url += "?merchantId=" + merchantId;
        }
        return restTemplate.getForObject(url, Object.class);
    }

    @PreAuthorize("hasAnyRole('ADMIN','SUPER_MERCHANT')")
    @PostMapping("/merchant/add")
    public Object addMerchant(@RequestBody Object merchant) {
        String url = merchantBaseUrl + "/add";
        return postRequest(url, merchant);
    }

    @PreAuthorize("hasAnyRole('ADMIN','SUPER_MERCHANT')")
    @PutMapping("/merchant/update/{merchantId}")
    public Object updateMerchant(@PathVariable UUID merchantId ,@RequestBody Object merchant) {
        String url = merchantBaseUrl + "/update/" + merchantId;
        return putRequest(url, merchant);
    }


    @PreAuthorize("hasAnyRole('ADMIN','SUPER_MERCHANT')")
    @DeleteMapping("/merchant/delete/{id}")
    public Object deleteMerchant(@PathVariable("id") UUID merchantId) {
        String url = merchantBaseUrl + "/delete/" + merchantId;
        return deleteRequest(url);
    }

    // ───── TRANSACTION APIs ─────────────────────────────────────────────

    @PreAuthorize("hasAnyRole('ADMIN')")
    @GetMapping("/transaction/get")
    public Object getTransactions(@RequestParam(required = false) UUID transactionId) {
        String url = transactionBaseUrl + "/get";
        if (transactionId != null) {
            url += "?transactionId=" + transactionId;
        }
        return restTemplate.getForObject(url, Object.class);
    }


    @PreAuthorize("hasAnyRole('ADMIN','CUSTOMER')")
    @PostMapping("/transaction/add")
    public Object addTransaction(@RequestBody Object transaction) {
        String url = transactionBaseUrl + "/add";
        return postRequest(url, transaction);
    }


    @PreAuthorize("hasAnyRole('ADMIN')")
    @PutMapping("/transaction/update")
    public Object updateTransaction(@RequestBody Object transaction) {
        String url = transactionBaseUrl + "/update";
        return putRequest(url, transaction);
    }


    @PreAuthorize("hasAnyRole('ADMIN')")
    @DeleteMapping("/transaction/delete/{transactionId}")
    public Object deleteTransaction(@PathVariable UUID transactionId) {
        String url = transactionBaseUrl + "/delete/" + transactionId;
        return deleteRequest(url);
    }


    @PreAuthorize("hasAnyRole('ADMIN','CUSTOMER')")
    @GetMapping("/transaction/customer/{customerId}")
    public Object getTransactionsByCustomer(@PathVariable Integer customerId) {
        String url = transactionBaseUrl + "/customer/" + customerId;
        return restTemplate.getForObject(url, Object.class);
    }


    @PreAuthorize("hasAnyRole('ADMIN','SUPER_MERCHANT','MERCHANT')")
    @GetMapping("/transaction/merchant/{merchantId}")
    public Object getTransactionsByMerchant(@PathVariable Integer merchantId) {
        String url = transactionBaseUrl + "/merchant/" + merchantId;
        return restTemplate.getForObject(url, Object.class);
    }

    // ───── CUSTOMER APIs ─────────────────────────────


    @PreAuthorize("hasAnyRole('ADMIN','SUPER_MERCHANT','MERCHANT')")
    @PostMapping("/customer/add")
    public Object addCustomer(@RequestBody Object customer) {
        return postRequest(customerBaseUrl + "/add", customer);
    }


    @PreAuthorize("hasAnyRole('ADMIN','SUPER_MERCHANT','MERCHANT')")
    @GetMapping("/customer/get")
    public Object getCustomers(@RequestParam(required = false) UUID customerId) {
        String url = customerBaseUrl + "/get";
        if (customerId != null) {
            url += "?customerId=" + customerId;
        }
        return restTemplate.getForObject(url, Object.class);
    }


    @PreAuthorize("hasAnyRole('ADMIN','SUPER_MERCHANT')")
    @PutMapping("/customer/update/{customerId}")
    public Object updateCustomer(@PathVariable UUID customerId, @RequestBody Object customerDetails) {
        return putRequest(customerBaseUrl + "/update/" + customerId, customerDetails);
    }


    @PreAuthorize("hasAnyRole('ADMIN','SUPER_MERCHANT')")
    @DeleteMapping("/customer/delete/{customerId}")
    public Object deleteCustomer(@PathVariable UUID customerId) {
        return deleteRequest(customerBaseUrl + "/delete/" + customerId);

    }
    // ───── EarnPoints API ─────────────────────────────
    @PreAuthorize("hasAnyRole('ADMIN','SUPER_MERCHANT','MERCHANT')")
    @PostMapping("/points/process")
    public Object addPoints(@RequestBody Object earnPoints) {
        return postRequest(earnPointsBaseUrl + "/process", earnPoints);
    }
    // ───── Payment APIs ─────────────────────────────
    @PreAuthorize("hasAnyRole('ADMIN')")
    @GetMapping("/payment/get")
    public Object getPayments(@RequestParam(required = false) UUID merchantId) {
        String url = paymentBaseUrl + "/get";
        if (merchantId != null) {
            url += "?merchantId=" + merchantId;
        }
        return restTemplate.getForObject(url, Object.class);
    }


    @PreAuthorize("hasAnyRole('ADMIN','CUSTOMER')")
    @PostMapping("/payment/add")
    public Object addPayment(@RequestBody Object payment) {
        String url = paymentBaseUrl + "/add";
        return postRequest(url, payment);
    }


    @PreAuthorize("hasAnyRole('ADMIN')")
    @PutMapping("/payment/update/{merchantId}")
    public Object updatePayment(@PathVariable UUID merchantId ,@RequestBody Object payment) {
        String url = paymentBaseUrl + "/update/" + merchantId;
        return putRequest(url, payment);
    }


    @PreAuthorize("hasAnyRole('ADMIN')")
    @DeleteMapping("/payment/delete/{merchantId}")
    public Object deletePayment(@PathVariable UUID merchantId) {
        String url = paymentBaseUrl + "/delete/" + merchantId;
        return deleteRequest(url);
    }

    // ───── COMMON UTIL METHODS ─────────────────────────────────────────

    private Object postRequest(String url, Object body) {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        HttpEntity<Object> request = new HttpEntity<>(body, headers);
        return restTemplate.postForEntity(url, request, Object.class).getBody();
    }

    @ExceptionHandler(HttpClientErrorException.BadRequest.class)
    public ResponseEntity<String> wrongRequest(){
        return new ResponseEntity<>("",HttpStatus.BAD_REQUEST);
    }

    private Object putRequest(String url, Object body) {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        HttpEntity<Object> request = new HttpEntity<>(body, headers);
        return restTemplate.exchange(url, HttpMethod.PUT, request, Object.class).getBody();
    }

    private Object deleteRequest(String url) {
        ResponseEntity<Object> response = restTemplate.exchange(url, HttpMethod.DELETE, null, Object.class);
        if (response.getStatusCode() == HttpStatus.NO_CONTENT) {
            return "Deleted successfully.";
        } else if (response.getStatusCode() == HttpStatus.NOT_FOUND) {
            return "Not found.";
        }
        return response.getBody();
    }

}
