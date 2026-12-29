# Experiment 2: Stack and Heap Memory

## Aim
To compile a Java program with javac, run it on the JVM, and trace the stack and heap memory used by multiple objects.

## Memory Trace
| Item | Stored in |
|---|---|
| `count`, `args` | Stack (main frame) |
| `s1`, `s2`, `s3` (references) | Stack (main frame) |
| `Student` objects and their fields | Heap |

- `s1` and `s3` refer to the same object.
- `s2 = null` makes the second object eligible for garbage collection.

## How to Run
```
javac MemoryDemo.java
java MemoryDemo
```

## Output
<img width="878" height="356" alt="Screenshot 2026-12-29 145427" src="https://github.com/user-attachments/assets/435cce10-2d80-4a36-a3ae-428eb4cd1d70" />


## Result
The program was compiled and run, and its stack and heap usage was traced.
