# Experiment 3: BankAccount Encapsulation

## Aim
To keep a bank balance non-negative using a private field with accessors and mutators, and to test that invalid operations are rejected.

## How It Works
- `balance` is private, so other classes cannot change it directly.
- `getBalance()` reads it and `setBalance()` rejects invalid values.
- `deposit()` and `withdrawn()` validate the amount first.
- `SavingsAccount` extends `Bank` and adds 5% interest.

## How to Run
```
javac BankDemo.java
java BankDemo
```

## Output
```
Current Balance: 10000.0
Deposited: 100
Current Balance: 10100.0
Withdrawn: 100
Current Balance: 10000.0
Before interest added:
Current Balance: 10000.0
After interest added:
Current Balance: 10500.0

--- Test Cases ---
Withdrawal not possible
PASS: Overdraw rejected
Withdrawal not possible
PASS: Negative withdrawal rejected
Invalid Amount
PASS: Negative deposit rejected
Invalid Balance
PASS: Negative balance rejected
Invalid Balance
PASS: NaN balance rejected
```

## Result
The balance could not be made negative through any of the tested operations.
