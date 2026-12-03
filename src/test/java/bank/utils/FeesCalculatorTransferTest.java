// FeesCalculatorTransferTest.java

// use basis path testing for transfer interest rates

// package declaration for bank.utils
package bank.utils;

// import statements for JUnit
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class FeesCalculatorTransferTest {

    // create a new FeesCalculator instance
    FeesCalculator calculator = new FeesCalculator();

    // Test #1: Student transferring low amount from a low balance account to a low balance account
    // expected interest: 0.1% of 99 = 0.099
    @Test
    public void testStudentLowAmountLowBalanceToLowBalance() {
        assertEquals(0.099, calculator.calculateTransferFee(99, 999, 999, true), 0.001);
    }

    // Test #2: Student transferring low amount from a low balance account to a high balance account
    // expected interest: 0.05% of 99 = 0.0495
    @Test
    public void testStudentLowAmountLowBalanceToHighBalance() {
        assertEquals(0.0495, calculator.calculateTransferFee(99, 999, 1000, true), 0.001);
    }

    // Test #3: Student transferring low amount from a high balance account to a low balance account
    // expected interest: 0.5% of 99 = 0.495
    @Test
    public void testStudentLowAmountHighBalanceToLowBalance() {
        assertEquals(0.495, calculator.calculateTransferFee(99, 1000, 999, true), 0.001);
    }

    // Test #4: Student transferring low amount from a high balance account to a high balance account
    // expected interest: 0.25% of 99 = 0.2475
    @Test
    public void testStudentLowAmountHighBalanceToHighBalance() {
        assertEquals(0.2475, calculator.calculateTransferFee(99, 1000, 1000, true), 0.001);
    }

    // Test #5: Student transferring high amount from a low balance account to a low balance account
    // expected interest: 0.05% of 100 = 0.05
    @Test
    public void testStudentHighAmountLowBalanceToLowBalance() {
        assertEquals(0.05, calculator.calculateTransferFee(100, 999, 999, true), 0.001);
    }

    // Test #6: Student transferring high amount from a low balance account to a high balance account
    // expected interest: 0.025% of 100 = 0.025
    @Test
    public void testStudentHighAmountLowBalanceToHighBalance() {
        assertEquals(0.025, calculator.calculateTransferFee(100, 999, 1000, true), 0.001);
    }

    // Test #7: Student transferring high amount from a high balance account to a low balance account
    // expected interest: 0.25% of 100 = 0.25
    @Test
    public void testStudentHighAmountHighBalanceToLowBalance() {
        assertEquals(0.25, calculator.calculateTransferFee(100, 1000, 999, true), 0.001);
    }

    // Test #8: Student transferring high amount from a high balance account to a high balance account
    // expected interest: 0.125% of 100 = 0.125
    @Test
    public void testStudentHighAmountHighBalanceToHighBalance() {
        assertEquals(0.125, calculator.calculateTransferFee(100, 1000, 1000, true), 0.001);
    }

    // Test #9: Non-student transferring low amount from a low balance account to a low balance account
    // expected interest: 0.2% of 99 = 0.198
    @Test
    public void testNonStudentLowAmountLowBalanceToLowBalance() {
        assertEquals(0.198, calculator.calculateTransferFee(99, 999, 999, false), 0.001);
    }

    // Test #10: Non-student transferring low amount from a low balance account to a high balance account
    // expected interest: 0.1% of 99 = 0.099
    @Test
    public void testNonStudentLowAmountLowBalanceToHighBalance() {
        assertEquals(0.099, calculator.calculateTransferFee(99, 999, 1000, false), 0.001);
    }

    // Test #11: Non-student transferring low amount from a high balance account to a low balance account
    // expected interest: 1% of 99 = 0.99
    @Test
    public void testNonStudentLowAmountHighBalanceToLowBalance() {
        assertEquals(0.99, calculator.calculateTransferFee(99, 1000, 999, false), 0.001);
    }

    // Test #12: Non-student transferring low amount from a high balance account to a high balance account
    // expected interest: 0.5% of 99 = 0.495
    @Test
    public void testNonStudentLowAmountHighBalanceToHighBalance() {
        assertEquals(0.495, calculator.calculateTransferFee(99, 1000, 1000, false), 0.001);
    }

    // Test #13: Non-student transferring high amount from a low balance account to a low balance account
    // expected interest: 0.1% of 100 = 0.10
    @Test
    public void testNonStudentHighAmountLowBalanceToLowBalance() {
        assertEquals(0.10, calculator.calculateTransferFee(100, 999, 999, false), 0.001);
    }

    // Test #14: Non-student transferring high amount from a low balance account to a high balance account
    // expected interest: 0.05% of 100 = 0.05
    @Test
    public void testNonStudentHighAmountLowBalanceToHighBalance() {
        assertEquals(0.05, calculator.calculateTransferFee(100, 999, 1000, false), 0.001);
    }

    // Test #15: Non-student transferring high amount from a high balance account to a low balance account
    // expected interest: 0.5% of 100 = 0.50
    @Test
    public void testNonStudentHighAmountHighBalanceToLowBalance() {
        assertEquals(0.50, calculator.calculateTransferFee(100, 1000, 999, false), 0.001);
    }

    // Test #16: Non-student transferring high amount from a high balance account to a high balance account
    // expected interest: 0.25% of 100 = 0.25
    @Test
    public void testNonStudentHighAmountHighBalanceToHighBalance() {
        assertEquals(0.25, calculator.calculateTransferFee(100, 1000, 1000, false), 0.001);
    }
}
