package com.codercampus.Assignment11.service;

import com.codercampus.Assignment11.domain.Transaction;
import com.codercampus.Assignment11.repository.TransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;

@Service
public class TransactionService {

    @Autowired
    private TransactionRepository transactionRepo;

    public List<Transaction> findAll() {
        List<Transaction> transactions = transactionRepo.findAll();
        // Okay... Sort by date in ascending order Hmmm....
        transactions.sort(Comparator.comparing(Transaction::getDate));
        return transactions;
    }

    public Transaction findById(Long transactionId) {
        Optional<Transaction> transactionOpt = transactionRepo.findAll().stream()
                                                              .filter(transaction -> transaction.getId().equals(transactionId))
                                                              .findFirst();

        return transactionOpt.orElse(null);
    }
}


