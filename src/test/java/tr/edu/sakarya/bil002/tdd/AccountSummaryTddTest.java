package tr.edu.sakarya.bil002.tdd;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;

import tr.edu.sakarya.bil002.service.AccountService;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;

@SpringBootTest
@AutoConfigureMockMvc
class AccountSummaryTddTest {

    @Autowired
    private AccountService accountService;

    @Autowired
    private MockMvc mockMvc;

    // TDD-01 - Islem yapilmis hesabin ozeti
    @Test
    void hesapOzeti_islemToplamlari_dogruOlmali() throws Exception {
        var hesap = accountService.createAccount(
                "TDD Ozet Hesap", "STANDARD", 1000.0);

        var hedef = accountService.createAccount(
                "TDD Hedef Hesap", "STANDARD", 500.0);

        String no = hesap.getAccountNumber();

        accountService.deposit(no, 500.0);
        accountService.deposit(no, 250.0);
        accountService.withdraw(no, 200.0);

        accountService.transfer(
                no, hedef.getAccountNumber(), 100.0);

        accountService.deposit(
                hedef.getAccountNumber(), 50.0);

        mockMvc.perform(get("/api/accounts/{no}/summary", no))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.totalDeposited").value(750.0))
                .andExpect(jsonPath("$.totalWithdrawn").value(200.0))
                .andExpect(jsonPath("$.transactionCount").value(4));
    }

    // TDD-02 - Islem gecmisi bos olan hesabin ozeti
    @Test
    void hesapOzeti_islemYoksa_sifirOlmali() throws Exception {
        var hesap = accountService.createAccount(
                "TDD Bos Ozet", "STANDARD", 1000.0);

        String no = hesap.getAccountNumber();

        mockMvc.perform(get("/api/accounts/{no}/summary", no))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.totalDeposited").value(0.0))
                .andExpect(jsonPath("$.totalWithdrawn").value(0.0))
                .andExpect(jsonPath("$.transactionCount").value(0));
    }
}