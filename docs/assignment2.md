# Assignment 2 - White Box Testing (Group 2)

## 1. Process and assumptions

### 1.1 Withdrawal - slice on FinalUse(fee)

The tests are in src/test/java/bank/utils/FeesCalculatorWithdrawalTest.java. The numbers next to the code are its line numbers in FeesCalculator.java, with comments and blank lines skipped.

```java
 6  public double calculateWithdrawalFee(double amount, double accountBalance, boolean student, int dayOfWeek) {
 8      double feePercentage;
10      if (student) {
12          if ((dayOfWeek == Calendar.SATURDAY) || (dayOfWeek == Calendar.SUNDAY)) {
13              feePercentage = 0.0;
14          } else {
15              feePercentage = 0.001;
16          }
17      } else {
18          if (accountBalance < 1000.00) {
19              feePercentage = 0.002;
20          } else if (accountBalance < 10000.00) {
21              feePercentage = 0.001;
22          } else {
23              feePercentage = 0.0;
24          }
25      }
28      double fee = amount * feePercentage;
30      return fee;
```

S(fee, 30) = {6, 10, 12, 13, 15, 18, 19, 20, 21, 23, 28}

This comes from starting at the return on line 30 and working backwards. fee comes from line 28, which uses amount and feePercentage. feePercentage can be set on lines 13, 15, 19, 21 or 23, and the ifs on 10, 12, 18 and 20 pick which one. The inputs all come from line 6. Line 8 is left out since it only declares feePercentage, and so is line 30, since that's the line the slice starts from.

Each place feePercentage gets set is on a different branch, so running every line in the slice takes at least 5 tests. There are 2 more on top of that: one so both Saturday and Sunday get tried, and one to try both ends of the 0.1% range (\$1,000 and \$9,999.99).

Assumptions:
- Each expected fee comes from the rules in the Assignment 2 spec, not from the code.
- Days are numbered the way Java's Calendar does it: 1 is Sunday, 2 is Monday and 7 is Saturday.
- The spec doesn't say what happens at exactly \$10,000, so the no-fee case uses \$10,000.01 instead.
- Every test withdraws \$1,000, which keeps the fees easy to check by hand.

### 1.2 Deposit - DU-paths for `interestPercentage`

The deposit tests are in `src/test/java/bank/utils/FeesCalculatorDepositTest.java`. 

The node numbers used for the path are from the line numbers of `FeesCalculator.java`, where calculateDepositInterest() is written from line 33-73. 

We found every defining node and usage node of `interestPercentage`, and paired each definition with the use to compute the DU-paths.
Each pair (DEF(interestPercentage, m), USE(interestPercentage, 70)) is a DU-path as m and 70 are initial and final nodes of a path in the CFG. Since
there are no loops, each path is simple. Then a test case was created from each path.

The DU nodes for `interestPercentage` are the following:

| Variable | Defined at Node | Used at Node |
|---|---|-------------|
| interestPercentage | 42, 44, 48, 50, 56, 58, 62, 64 | 70 |

The computed DU-paths are the following:

| Variable | Path (Beginning, End) Nodes | Feasible? | Definition Clear? |
|---|---|---|---|
| interestPercentage | 42, 70 | Yes | Yes |
| interestPercentage | 44, 70 | Yes | Yes |
| interestPercentage | 48, 70 | Yes | Yes |
| interestPercentage | 50, 70 | Yes | Yes |
| interestPercentage | 56, 70 | Yes | Yes |
| interestPercentage | 58, 70 | Yes | Yes |
| interestPercentage | 62, 70 | Yes | Yes |
| interestPercentage | 64, 70 | Yes | Yes |

Node 70 (`double interest = amount * interestPercentage;`) is a c-use and `interestPercentage` has no p-uses.
The defining nodes are in mutually exclusive branches, meaning there is no path from a defining node to node 70 that contains another defining node, so every DU-path is definition-clear.

Assumptions:
- Each expected fee comes from the rules in the Assignment 2 spec, not from the code.
- Test inputs are chosen inside each condition's range, away from the thresholds so boundary faults are not targeted.
- CFG nodes are source line numbers and closing braces were not made into separate join nodes.
- Doubles are compared with a tolerance of 1e-9.

### 1.3 FeesCalculator Transfer - Basis Path Testing

The number of basis path tests that we need to create is determined by the cyclomatic complexity; in other words, how many final paths exist in the function.

First, the function checks that the client is a student, which is one decision statement, then it checks if the value transferred is less than $100, which contains two decision statements. Then, the function checks if the client's account balance is less than $1,000, which contains 4 decision statements. Finally, to determine the final transfer interest, it checks if the recipient's account balance is less than $1,000, which contains 8 decision statements.

Let D equal the number of decision statements. D = 1 + 2 + 4 + 8 = 15
To determine the cyclomatic complexity: C = D + 1 -----> C = 15 + 1 = 16

There are 16 tests required that must cover all unique paths.

A test case can be created for each condition. Additionally, check that the required threshold is exact. For example, if the required value is at least $100, a test case could test with $99 and another could test with $100.

The following represents what each test case is checking for, in addition to the final result:

| Status | Transfer threshold | From account threshold | To account threshold |
|---|---|---|---|
| Student | < 100 | < 1000 | < 1000 |
| Student | < 100 | < 1000 | >= 1000 |
| Student | < 100 | >= 1000 | < 1000|
| Student | < 100 | >= 1000 | >= 1000 |
| Student | >= 100 | < 1000 | < 1000 |
| Student | >= 100 | < 1000 | >= 1000 |
| Student | >= 100 | >= 1000 | < 1000 |
| Student | >= 100 | >= 1000 | >= 1000 |
| Non Student | < 100 | < 1000 | < 1000 |
| Non Student | < 100 | < 1000 | >= 1000 |
| Non Student | < 100 | >= 1000 | < 1000|
| Non Student | < 100 | >= 1000 | >= 1000 |
| Non Student | >= 100 | < 1000 | < 1000 |
| Non Student | >= 100 | < 1000 | >= 1000 |
| Non Student | >= 100 | >= 1000 | < 1000 |
| Non Student | >= 100 | >= 1000 | >= 1000 |

The test assumes that the expected transfer fee is defined from the specifications in the assignment and not from the provided code. Specific thresholds are tested to determine that they fit with the specifications. The test compares the expected value and the actual value of up to 3 decimal places.

## 2. Test cases and results

### 2.1 Withdrawal

All 7 tests passed.

| ID | Amount | Balance | Student | Day | Expected | Actual | Slice lines covered | Result |
|---|---|---|---|---|---|---|---|---|
| WS-1 | 1000 | 500 | true | 7 (Sat) | 0.0 | 0.0 | 6, 10, 12, 13, 28 | Pass |
| WS-2 | 1000 | 500 | true | 1 (Sun) | 0.0 | 0.0 | 6, 10, 12, 13, 28 | Pass |
| WS-3 | 1000 | 500 | true | 2 (Mon) | 1.0 | 1.0 | 6, 10, 12, 15, 28 | Pass |
| WS-4 | 1000 | 999.99 | false | 2 (Mon) | 2.0 | 2.0 | 6, 10, 18, 19, 28 | Pass |
| WS-5 | 1000 | 1000 | false | 2 (Mon) | 1.0 | 1.0 | 6, 10, 18, 20, 21, 28 | Pass |
| WS-6 | 1000 | 9999.99 | false | 2 (Mon) | 1.0 | 1.0 | 6, 10, 18, 20, 21, 28 | Pass |
| WS-7 | 1000 | 10000.01 | false | 2 (Mon) | 0.0 | 0.0 | 6, 10, 18, 20, 23, 28 | Pass |

Together the tests run every line in the slice. JaCoCo shows calculateWithdrawalFee at 100% line coverage (11 of 11) and 100% branch coverage (10 of 10).

# 2.2 Deposit

8 tests - 7 passed, and 1 failed.

| Test ID | DU-Path (beginning, end node) | Student | Amount | Balance | Expected | Actual | Result |
|---|---|---|---|---|---|---|---|
| depositDuPath42To70 | 42, 70 | true | 200 | 2000 | 2.00 | 2.00 | Pass |
| depositDuPath44To70 | 44, 70 | true | 200 | 500 | 1.00 | 1.00 | Pass |
| depositDuPath48To70 | 48, 70 | true | 50 | 6000 | 0.25 | 0.25 | Pass |
| depositDuPath50To70 | 50, 70 | true | 50 | 2000 | 0.00 | 0.10| Fail |
| depositDuPath56To70 | 56, 70 | false | 1000 | 6000 | 10.00 | 10.00 | Pass |
| depositDuPath58To70 | 58, 70 | false | 1000 | 2000 | 5.00 | 5.00 | Pass |
| depositDuPath62To70 | 62, 70 | false | 100 | 20000 | 0.50 | 0.50 | Pass |
| depositDuPath64To70 | 64, 70 | false | 100 | 2000 | 0.00 | 0.00 | Pass |

JaCoCo reports 100% instruction coverage, 0 missed, 100% branch coverage, 0 missed - all 17/17 executable lines, 
55/55 instructions, and 14/14 branches were covered for calculateDepositInterest (cyclomatic complexity 8).

# 2.3 Transfer

16 tests - 16 failed.

| Test # | amount | fromAccountBalnce | toAccountBalance | student | Expected Value | Actual value | Result |
|---|---|---|---|---|---|---|---|
| 1 | 99 | 999 | 999 | true | 0.099 | 0.99 | fail |
| 2 | 99 | 999 | 1000 | true | 0.0495 | 0.495 | fail |
| 3 | 99 | 1000 | 999 | true | 0.495 | 4.95 | fail |
| 4 | 99 | 1000 | 1000 | true | 0.2475 | 2.475 | fail |
| 5 | 100 | 999 | 999 | true | 0.05 | 0.5 | fail |
| 6 | 100 | 999 | 1000 | true | 0.025 | 0.25 | fail |
| 7 | 100 | 1000 | 999 | true | 0.25 | 2.5 | fail |
| 8 | 100 | 1000 | 1000 | true | 0.125 | 1.25 | fail |
| 9 | 99 | 999 | 999 | false | 0.198 | 1.98 | fail |
| 10 | 99 | 999 | 1000 | false | 0.099 | 0.99 | fail |
| 11 | 99 | 1000 | 999 | false | 0.99 | 9.9 | fail |
| 12 | 99 | 1000 | 1000 | false | 0.495 | 4.95 | fail |
| 13 | 100 | 999 | 999 | false | 0.1 | 1.0 | fail |
| 14 | 100 | 999 | 1000 | false | 0.05 | 0.5 | fail |
| 15 | 100 | 1000 | 999 | false | 0.5 | 5.0 | fail |
| 16 | 100 | 1000 | 1000 | false | 0.25 | 5.5 | fail |

JaCoCo reports 100% instruction and 100% branch coverage: 33/33 lines, 111/111 instructions, and 30/30 branches were covered for calculateTransferFee, 
with cyclomatic complexity 16, matching the computed V(G).

## 3. Fault Localization

### 3.1 Withdrawal

None of the withdrawal tests failed, so no faults were found in calculateWithdrawalFee.

### 3.2 Deposit

| Failing test | Suspected fault (file, method, line) | One-line justification |
|---|---|---|
| depositDuPath50To70 | FeesCalculator, calculateDepositInterest, line 50 | The spec rule for a student depositing $100 or less with a balance of $5000 or less returns no fee. But line 50 defines a 0.2% rate for this condition. |

### 3.3 Transfer

| Failing Test | Suspected fault | One line justification |
|---|---|---|
| 1 | line 83: feePercentage = 0.01; | feePercentage must be 0.1, it was defined incorrectly |
| 2 | line 85: feePercentage = 0.005; | feePercentage must be 0.05, it was defined incorrectly |
| 3 | line 89: feePercentage = 0.05; | feePercentage must be 0.5, it was defined incorrectly |
| 4 | line 91: feePercentage = 0.025; | feePercentage must be 0.25, it was defined incorrectly |
| 5 | line 97: feePercentage = 0.005; | feePercentage must be 0.05, it was defined incorrectly |
| 6 | line 99: feePercentage = 0.0025; | feePercentage must be 0.025, it was defined incorrectly |
| 7 | line 103: feePercentage = 0.025; | feePercentage must be 0.25, it was defined incorrectly |
| 8 | line 105: feePercentage = 0.0125; | feePercentage must be 0.125, it was defined incorrectly |
| 9 | line 113: feePercentage = 0.02; | feePercentage must be 0.2, it was defined incorrectly |
| 10 | line 115: feePercentage = 0.01; | feePercentage must be 0.1, it was defined incorrectly |
| 11 | line 119: feePercentage = 0.1; | feePercentage must be 1, it was defined incorrectly |
| 12 | line 121: feePercentage = 0.05; | feePercentage must be 0.5, it was defined incorrectly |
| 13 | line 127: feePercentage = 0.01; | feePercentage must be 0.1, it was defined incorrectly |
| 14 | line 129: feePercentage = 0.005; | feePercentage must be 0.05, it was defined incorrectly |
| 15 | line 133: feePercentage = 0.05; | feePercentage must be 0.5, it was defined incorrectly |
| 16 | line 135: feePercentage = 0.055; | feePercentage must be 0.25, it was defined incorrectly |

With the exception of line 16, all other definitions of feePercentage divide the correct fee percentage by 10, producing incorrect definitions. For line 15, it divides the correct fee percentage by 10 and then adds 0.03 to generate an incorrect definition.
