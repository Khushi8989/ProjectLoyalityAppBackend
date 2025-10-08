package com.example.MerchantService.controller;

import com.example.MerchantService.dto.MerchantDTO;
import com.example.MerchantService.service.MerchantsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/merchant")
public class MerchantsController {

    @Autowired
    private MerchantsService service;

    @Autowired
    private RestTemplate restTemplate;

    @GetMapping("/get")
    public ResponseEntity<?> getMerchant(@RequestParam(required = false) UUID merchantId){
        if(merchantId!=null){
            return ResponseEntity.ok(service.getMerchantById(merchantId));
        }
        else {
            return ResponseEntity.ok(service.getMerchant());
        }
    }

    @GetMapping("/getMerchantId/{email}")
    public UUID getMerchantIdByEmail(@PathVariable String email ){

        return service.getMerchantIdByEmail(email);
    }

    @PostMapping("/add")
    public ResponseEntity<MerchantDTO> addMerchant(@RequestBody MerchantDTO merchantDTO) {
    MerchantDTO savedMerchant = service.addMerchant(merchantDTO);

    Map<String, Object> paymentRequest = new HashMap<>();
    paymentRequest.put("merchantId", savedMerchant.getMerchantId());
    paymentRequest.put("paymentMethod", merchantDTO.getPaymentMethod());
    paymentRequest.put("isActive", true);

    String url = "http://localhost:8092/payment/add";
    restTemplate.postForObject(url, paymentRequest, Void.class);

    return ResponseEntity.ok(savedMerchant);
    }

    @DeleteMapping("/delete/{merchantId}")
    public ResponseEntity<Map<String, String>> deleteMerchant(@PathVariable UUID merchantId) {
        String result = service.deleteMerchant(merchantId);

        Map<String, String> response = new HashMap<>();
        response.put("message", result);

        return ResponseEntity.ok(response);
    }

    @PutMapping("/update/{merchantId}")
    public ResponseEntity<MerchantDTO> updateMerchant(@PathVariable UUID merchantId,@RequestBody MerchantDTO merchantDTO){
        return ResponseEntity.ok(service.updateMerchant(merchantId, merchantDTO));
    }

    @GetMapping("/check-id/{merchantId}")
    public ResponseEntity<Boolean> checkMerchantIdValid(@PathVariable UUID merchantId){
        MerchantDTO merchant=service.getMerchantById(merchantId);
        if(merchant!=null){
            return new ResponseEntity<>(true, HttpStatus.OK);
        }
        else
            return new ResponseEntity<>(false,HttpStatus.OK);
    }

}
