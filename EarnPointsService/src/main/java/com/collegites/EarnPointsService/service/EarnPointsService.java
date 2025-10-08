package com.collegites.EarnPointsService.service;
import com.collegites.EarnPointsService.dto.Response;

import com.collegites.EarnPointsService.dto.Request;
import com.collegites.EarnPointsService.entity.*;
import com.collegites.EarnPointsService.repository.EarnPointRepository;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class EarnPointsService {

    private final EarnPointRepository earnPointRepository;

    public EarnPointsService(EarnPointRepository earnPointRepository) {
        this.earnPointRepository = earnPointRepository;
    }

    public Response processPoints(Request request) {

        if (request.getPaymentMethod() == null ||
                request.getPaymentMethod().getType() == null ||
                request.getPaymentMethod().getType().isEmpty()) {
            return new Response(
                    request.getMerchantId(),
                    request.getCustomerId(),
                    "FAILED",
                    "Payment method not provided"
            );
        }

        String type = request.getPaymentMethod().getType().toUpperCase();
        Map<String, String> details = request.getPaymentMethod().getDetails();
        EarnPoints earnPoints;

        try {
            switch (type) {
                case "UPI":
                    earnPoints = new UPIPayment();
                    if (details != null) {
                        ((UPIPayment) earnPoints).setUpiId(details.get("upiId"));
                        ((UPIPayment) earnPoints).setUsername(details.get("username"));
                        ((UPIPayment) earnPoints).setTransactionDate(details.get("transactionDate"));
                        ((UPIPayment) earnPoints).setTransactionStatus(details.get("transactionStatus"));
                        ((UPIPayment) earnPoints).setTransactionAmount(details.get("transactionAmount"));
                        ((UPIPayment) earnPoints).setTransactionType(details.get("transactionType"));
                        ((UPIPayment) earnPoints).setUpiAppName(details.get("upiAppName"));
                        ((UPIPayment) earnPoints).setUpiTransactionNote(details.get("upiTransactionNote"));
                        ((UPIPayment) earnPoints).setUpiTransactionReferenceId(details.get("upiTransactionReferenceId"));
                        ((UPIPayment) earnPoints).setUpiTransactionTime(details.get("upiTransactionTime"));
                        ((UPIPayment) earnPoints).setUpiTransactionFee(details.get("upiTransactionFee"));
                    }
                    break;

                case "CARD":
                    earnPoints = new CardPayment();
                    if (details != null) {
                        ((CardPayment) earnPoints).setCardNumber(details.get("cardNumber"));
                        ((CardPayment) earnPoints).setCardHolderName(details.get("cardHolderName"));
                        ((CardPayment) earnPoints).setExpiryDate(details.get("expiryDate"));
                        ((CardPayment) earnPoints).setCvv(details.get("cvv"));
                        ((CardPayment) earnPoints).setTransactionDate(details.get("transactionDate"));
                        ((CardPayment) earnPoints).setTransactionStatus(details.get("transactionStatus"));
                        ((CardPayment) earnPoints).setTransactionAmount(details.get("transactionAmount"));
                        ((CardPayment) earnPoints).setTransactionType(details.get("transactionType"));
                        ((CardPayment) earnPoints).setBankName(details.get("bankName"));
                        ((CardPayment) earnPoints).setCardType(details.get("cardType"));
                        ((CardPayment) earnPoints).setCardIssuer(details.get("cardIssuer"));
                        ((CardPayment) earnPoints).setCardCategory(details.get("cardCategory"));
                        ((CardPayment) earnPoints).setCardStatus(details.get("cardStatus"));
                        ((CardPayment) earnPoints).setCardLimit(details.get("cardLimit"));
                        ((CardPayment) earnPoints).setCardBalance(details.get("cardBalance"));
                    }
                    break;

                case "WALLET":
                    earnPoints = new WalletPayment();
                    if (details != null) {
                        ((WalletPayment) earnPoints).setWalletId(details.get("walletId"));
                        ((WalletPayment) earnPoints).setWalletProvider(details.get("walletProvider"));
                        ((WalletPayment) earnPoints).setUsername(details.get("username"));
                        ((WalletPayment) earnPoints).setWalletName(details.get("walletName"));
                        ((WalletPayment) earnPoints).setAccountNumber(details.get("accountNumber"));
                        ((WalletPayment) earnPoints).setTransactionDate(details.get("transactionDate"));
                        ((WalletPayment) earnPoints).setTransactionStatus(details.get("transactionStatus"));
                        ((WalletPayment) earnPoints).setTransactionAmount(details.get("transactionAmount"));
                        ((WalletPayment) earnPoints).setTransactionType(details.get("transactionType"));
                        ((WalletPayment) earnPoints).setWalletBalance(details.get("walletBalance"));
                    }
                    break;

                case "NETBANKING":
                    earnPoints = new NetBankingPayment();
                    if (details != null) {
                        ((NetBankingPayment) earnPoints).setBankName(details.get("bankName"));
                        ((NetBankingPayment) earnPoints).setAccountNumber(details.get("accountNumber"));
                        ((NetBankingPayment) earnPoints).setIfscCode(details.get("ifscCode"));
                        ((NetBankingPayment) earnPoints).setUsername(details.get("username"));
                        ((NetBankingPayment) earnPoints).setTransactionDate(details.get("transactionDate"));
                        ((NetBankingPayment) earnPoints).setTransactionStatus(details.get("transactionStatus"));
                        ((NetBankingPayment) earnPoints).setTransactionAmount(details.get("transactionAmount"));
                    }
                    break;

                case "OTHER":
                    earnPoints = new OtherPayment();
                    if (details != null) {
                        ((OtherPayment) earnPoints).setMethodName(details.get("methodName"));
                        ((OtherPayment) earnPoints).setDescription(details.get("description"));
                    }
                    break;

                default:
                    return new Response(
                            request.getMerchantId(),
                            request.getCustomerId(),
                            "FAILED",
                            "Unsupported payment method"
                    );
            }

            if (request.getMerchantId() == null || request.getCustomerId() == null) {
                return new Response(
                        request.getMerchantId(),
                        request.getCustomerId(),
                        "FAILED",
                        "MerchantId and CustomerId are required"
                );
            }
            if (request.getAmount() == null || request.getAmount().getValue() <= 0) {
                return new Response(
                        request.getMerchantId(),
                        request.getCustomerId(),
                        "FAILED",
                        "Amount must be greater than 0"
                );
            }

            earnPoints.setMerchantId(request.getMerchantId());
            earnPoints.setCustomerId(request.getCustomerId());
            earnPoints.setAmount(request.getAmount().getValue());
            earnPoints.setCurrency(request.getAmount().getCurrency() != null ? request.getAmount().getCurrency() : "N/A");
            earnPoints.setStatus("SUCCESS");

            Double points = earnPoints.getAmount() / 100.0;
            points= Math.round(points*1000.0)/1000.0;
            earnPoints.setPoints(points);

            earnPointRepository.save(earnPoints);

            return new Response(
                    earnPoints.getMerchantId(),
                    earnPoints.getCustomerId(),
                    "SUCCESS",
                    "Points earned: " + points
            );

        } catch (Exception e) {
            return new Response(
                    request.getMerchantId(),
                    request.getCustomerId(),
                    "FAILED",
                    "Payment processing error: " + e.getMessage()
            );
        }
    }
}

