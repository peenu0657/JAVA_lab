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

<img width="869" height="460" alt="Screenshot 2026-12-29 150057" src="https://github.com/user-attachments/assets/ecc34b83-4a5f-48c0-852c-bc9527255f30" />



## Result
The balance could not be made negative through any of the tested operations.
