package com.collegites.TransactionService.model;

public class TransactionMapper {

    public static Response toResponse(Transactions transaction) {
        Response response = new Response();
        response.setTransactionId(transaction.getTransactionId());
        response.setTransactionTime(transaction.getTransactionTime());
        response.setAmount(transaction.getAmount());
        response.setPoints(transaction.getPoints());
        response.setCustomerId(transaction.getCustomerId());
        response.setMerchantId(transaction.getMerchantId());
        response.setStatus(transaction.getStatus());
        return response;
    }

}
