package com.collegites.PaymentService.controller;

import com.collegites.PaymentService.model.Payment;
import com.collegites.PaymentService.service.PaymentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/payment")
public class PaymentController {

    @Autowired
    private PaymentService service;


    @GetMapping("/get")
    public ResponseEntity<List<Payment>> getPayments(@RequestParam(required = false) UUID merchantId){
        if (merchantId!=null) {
            return new ResponseEntity<>(service.getPaymentByMerchantId(merchantId), HttpStatus.OK);
        }
        else {
            return new ResponseEntity<>(service.getPayment(),HttpStatus.OK);
        }
    }
    @GetMapping("/get/{merchantId}")
    public ResponseEntity<List<Payment>> getPaymentsByMerchantId(@PathVariable UUID merchantId){
        return new ResponseEntity<>(service.getPaymentByMerchantId(merchantId),HttpStatus.OK);
    }

    @PostMapping("/add")
    public ResponseEntity<?> addPayment(@Valid @RequestBody Payment payment){
        if(!payment.getPaymentMethod().equalsIgnoreCase("upi") &&
                !payment.getPaymentMethod().equalsIgnoreCase("credit card") &&
                !payment.getPaymentMethod().equalsIgnoreCase("debit card") &&
                !payment.getPaymentMethod().equalsIgnoreCase("net banking") &&
                !payment.getPaymentMethod().equalsIgnoreCase("wallet")
        ){
            return new ResponseEntity<>("Payment method should be valid!!!", HttpStatus.BAD_REQUEST);
        }
        else {
            return new ResponseEntity<>(service.addPayment(payment),HttpStatus.OK);
        }
    }

    @DeleteMapping("/delete/{merchantId}")
    public ResponseEntity deletePayment(@PathVariable UUID merchantId){
        if(merchantId != null){
            int deleted = service.deletePayment(merchantId);
            return new ResponseEntity<>(deleted + " data from payment  deleted",HttpStatus.OK);
        }
        else return new ResponseEntity<>("something went wrong ", HttpStatus.BAD_REQUEST);

    }
    @PutMapping("/update/{merchantId}")
    public ResponseEntity updatePayment(@PathVariable UUID merchantId,@RequestBody Payment payment){
        int updated= service.updatePayment(merchantId,payment);
        return new ResponseEntity<>(updated +" data updated",HttpStatus.OK);
    }

}
