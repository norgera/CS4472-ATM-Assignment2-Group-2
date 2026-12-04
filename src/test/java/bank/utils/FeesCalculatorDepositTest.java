package bank.utils;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class FeesCalculatorDepositTest {

	private static final double DELTA = 1e-9;

	FeesCalculator calculator = new FeesCalculator();

	@BeforeEach
	void setUp() throws Exception {
		calculator = new FeesCalculator();
	}

	// DU-path (42, 70): student, amount > 100, balance > 1000 -> 1%
	@Test
	void depositDuPath42To70() {
		assertEquals(200 * 0.01,
				calculator.calculateDepositInterest(200, 2000, true), DELTA);
	}

	// DU-path (44, 70): student, amount > 100, balance <= 1000 -> 0.5%
	@Test
	void depositDuPath44To70() {
		assertEquals(200 * 0.005,
				calculator.calculateDepositInterest(200, 500, true), DELTA);
	}

	// DU-path (48, 70): student, amount <= 100, balance > 5000 -> 0.5%
	@Test
	void depositDuPath48To70() {
		assertEquals(50 * 0.005,
				calculator.calculateDepositInterest(50, 6000, true), DELTA);
	}

	// DU-path (50, 70): student, amount <= 100, balance <= 5000 -> no fee
	@Test
	void depositDuPath50To70() {
		assertEquals(0,
				calculator.calculateDepositInterest(50, 2000, true), DELTA);
	}

	// DU-path (56, 70): non-student, amount > 500, balance > 5000 -> 1%
	@Test
	void depositDuPath56To70() {
		assertEquals(1000 * 0.01,
				calculator.calculateDepositInterest(1000, 6000, false), DELTA);
	}

	// DU- path (58, 70): non-student, amount > 500, balance <= 5000 -> 0.5%
	@Test
	void depositDuPath58To70() {
		assertEquals(1000 * 0.005,
				calculator.calculateDepositInterest(1000, 2000, false), DELTA);
	}

	// DU-path (62, 70): non-student, amount <= 500, balance > 10000 -> 0.5%
	@Test
	void depositDuPath62To70() {
		assertEquals(100 * 0.005,
				calculator.calculateDepositInterest(100, 20000, false), DELTA);
	}

	// DU-path (64, 70): non-student, amount <= 500, balance <= 10000 -> no fee
	@Test
	void depositDuPath64To70() {
		assertEquals(0, calculator.calculateDepositInterest(100, 2000, false), DELTA);
	}

}
