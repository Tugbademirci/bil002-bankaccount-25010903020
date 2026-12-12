package tr.edu.sakarya.bil002.controller;

import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import tr.edu.sakarya.bil002.service.AccountService;
import tr.edu.sakarya.bil002.service.TransactionService;

@RestController
@RequestMapping("/api/accounts")
public class AccountSummaryController {

    private final AccountService accountService;
    private final TransactionService transactionService;

    public AccountSummaryController(AccountService accountService,
            TransactionService transactionService) {
        this.accountService = accountService;
        this.transactionService = transactionService;
    }

    @GetMapping("/{no}/summary")
    public Map<String, Number> getSummary(@PathVariable("no") String no) {
        var transactions = accountService.getTransactionHistory(no);
        return transactionService.summarize(transactions);
    }
}

