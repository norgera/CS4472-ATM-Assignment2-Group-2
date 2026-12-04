package bank.utils;
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

// Covers every line in the slice S(fee, 30) = {6, 10, 12, 13, 15, 18, 19, 20, 21, 23, 28}
class FeesCalculatorWithdrawalTest {
    private final FeesCalculator calculator = new FeesCalculator();

    // id, amount, balance, student, day (1 = Sun, 2 = Mon, 7 = Sat), expected fee, lines covered
    @ParameterizedTest(name = "{0}: amount={1}, balance={2}, student={3}, day={4} -> {5}")
    @CsvSource({
        "WS-1, 1000, 500, true, 7, 0.0, 6 10 12 13 28",
        "WS-2, 1000, 500, true, 1, 0.0, 6 10 12 13 28",
        "WS-3, 1000, 500, true, 2, 1.0, 6 10 12 15 28",
        "WS-4, 1000, 999.99, false, 2, 2.0, 6 10 18 19 28",
        "WS-5, 1000, 1000, false, 2, 1.0, 6 10 18 20 21 28",
        "WS-6, 1000, 9999.99, false, 2, 1.0, 6 10 18 20 21 28",
        "WS-7, 1000, 10000.01, false, 2, 0.0, 6 10 18 20 23 28",
    })
    void withdrawalSlice(String id, double amount, double balance, boolean student, int day, double expected,
            String covers) {
        assertEquals(expected, calculator.calculateWithdrawalFee(amount, balance, student, day), 1e-9, id);
    }
}
