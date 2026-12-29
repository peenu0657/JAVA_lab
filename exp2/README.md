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
```
Hello Developers
1 Meena
2 Ravi
1 Meena
s1 == s3 : true
s1 == s2 : false
s2 = null
Objects created: 2
```

## Result
The program was compiled and run, and its stack and heap usage was traced.
