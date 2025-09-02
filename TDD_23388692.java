import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TDD_23388692 {
    //setup
    private BankAccountManagementSystem_23388692 bank;
    @BeforeEach
    public void setup() {
    bank = new BankAccountManagementSystem_23388692();
    bank.createAccount(4, 10.0);
    }

    //req 1: account created
    @Test
    public void testCreateAccountSuccessfully() {
        assertTrue(bank.createAccount(1,10.0));
    }

    @Test
    public void testCreateAccountNonPositiveBalance() {
        assertFalse(bank.createAccount(2,-10.0));
    }

    @Test
    public void testCreateAccountZeroBalance() {
        assertFalse(bank.createAccount(3,0.0));
    }

    @Test
    public void testCreateAccountAlreadyExisting() {
        assertFalse(bank.createAccount(4,20.0));
    }


    //req 2: deposit
    @Test
    public void testCreateDepositSuccessfully() {
        double result = bank.deposit(4,10.0);
        assertEquals(result, 20.0);
    }

    @Test
    public void testCreateDepositNonPositiveValue() {
        double result = bank.deposit(4, -10.0);
        assertEquals(result, -1.0);
    }

    @Test
    public void testCreateDepositZeroValue() {
        double result = bank.deposit(4, 0.0);
        assertEquals(result, -1.0);
    }

    //req 3: withdrawal
    @Test
    public void testWithdrawSuccessfully() {
        double result = bank.withdraw(4, 5.0);
        assertEquals(result, 5.0);
    }

    @Test
    public void testWithdrawNonPositiveValue() {
        double result = bank.withdraw(4, -10.0);
        assertEquals(result, -1.0);
    }

    @Test
    public void testWithdrawZeroValue() {
        double result = bank.withdraw(4, 0.0);
        assertEquals(result, -1.0);
    }
    //req 4: overdraft protection
    @Test
    public void testOverdraft() {
        double result = bank.withdraw(4, 999.0);
        assertEquals(result, -1.0);
    }

    //req 5: balance inquiry
    @Test
    public void testBalanceInquiry() {
        double result = bank.balanceInquiry(4);
        assertEquals(result, 10.0);
    }
    
}
