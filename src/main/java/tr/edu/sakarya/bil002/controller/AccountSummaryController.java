package tr.edu.sakarya.bil002.controller;

import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import tr.edu.sakarya.bil002.model.Transaction;
import tr.edu.sakarya.bil002.model.TransactionStatus;
import tr.edu.sakarya.bil002.model.TransactionType;
import tr.edu.sakarya.bil002.service.AccountService;

@RestController
@RequestMapping("/api/accounts")
public class AccountSummaryController {

    private final AccountService accountService;

    public AccountSummaryController(AccountService accountService) {
        this.accountService = accountService;
    }

    @GetMapping("/{no}/summary")
    public Map<String, Number> getSummary(@PathVariable("no") String no) {
        var transactions = accountService.getTransactionHistory(no);

        double totalDeposited = 0.0;
        double totalWithdrawn = 0.0;

        for (Transaction transaction : transactions) {
            if (transaction.getStatus() == TransactionStatus.SUCCESS) {
                if (transaction.getType() == TransactionType.DEPOSIT) {
                    totalDeposited += transaction.getAmount();
                } else if (transaction.getType() == TransactionType.WITHDRAWAL) {
                    totalWithdrawn += transaction.getAmount();
                }
            }
        }

        return Map.of(
                "totalDeposited", totalDeposited,
                "totalWithdrawn", totalWithdrawn,
                "transactionCount", transactions.size()
        );
    }
}

