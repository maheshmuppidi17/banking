package com.example.banking.kafka;

import com.example.banking.service.TransferService;
import com.example.banking.dto.FundTransferDTO;
import com.example.banking.kafka.PaymentRequestEvent;
import com.example.banking.kafka.PaymentResponseEvent;
import com.example.banking.model.TransactionHistory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class BankingConsumer {

    private final TransferService transferService;
    private final KafkaTemplate<String, Object> kafkaTemplate;

    public BankingConsumer(TransferService transferService,
                           KafkaTemplate<String, Object> kafkaTemplate) {
        this.transferService = transferService;
        this.kafkaTemplate = kafkaTemplate;
    }

    @KafkaListener(topics = "payment-requests", groupId = "banking-service-group")
    public void consumePaymentRequest(PaymentRequestEvent request) {
        System.out.println("Payment request received: " + request.getCorrelationId());

        FundTransferDTO transferDTO = new FundTransferDTO();
        transferDTO.setFromAccount(request.getFromAccount());
        transferDTO.setToAccount(request.getToAccount());
        transferDTO.setAmount(request.getAmount());

        try {
           
            TransactionHistory transaction = transferService.transact(transferDTO);

            PaymentResponseEvent response = new PaymentResponseEvent(
                    request.getOrderId(),
                    "SUCCESS",
                    "Transfer successful",
                    request.getCorrelationId(),
                    request.getAmount(),
                    transaction.getId().toString() 
            );

            kafkaTemplate.send("payment-responses", response);
            System.out.println("Payment response sent: " + response.getCorrelationId());

        } catch (Exception e) {
        
            PaymentResponseEvent response = new PaymentResponseEvent(
                    request.getOrderId(),
                    "FAILED",
                    e.getMessage(),
                    request.getCorrelationId(),
                    request.getAmount(),
                    null
            );

            kafkaTemplate.send("payment-responses", response);
            System.out.println("Payment failed response sent: " + response.getCorrelationId());
        }
    }
}
