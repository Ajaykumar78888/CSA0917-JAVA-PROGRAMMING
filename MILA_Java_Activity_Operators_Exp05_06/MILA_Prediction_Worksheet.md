# MILA Activity – Game-Based Learning: Predict the Output

**Task:** Predict the output before running the code. Then compile and run it to verify.

| No. | Code snippet | Your prediction |
|---|---|---|
| 1 | `System.out.println(10 + 5 * 2);` | |
| 2 | `System.out.println((10 + 5) * 2);` | |
| 3 | `System.out.println(17 / 5);` | |
| 4 | `System.out.println(17 % 5);` | |
| 5 | `System.out.println(5 / 2.0);` | |
| 6 | `System.out.println((int) 7.9);` | |
| 7 | `System.out.println((int) (7.9 + 2.8));` | |
| 8 | `System.out.println(5 + 2 + "Java");` | |
| 9 | `System.out.println("Java" + 5 + 2);` | |
| 10 | `int x = 5; System.out.println(x++ + ++x);` | |

## Verified answer key

1. `20` – multiplication has higher precedence than addition.
2. `30` – parentheses are evaluated first.
3. `3` – integer division discards the fractional part.
4. `2` – remainder after integer division.
5. `2.5` – division by a double produces a floating-point result.
6. `7` – casting a positive double to int truncates the decimal part.
7. `10` – `7.9 + 2.8` is `10.7`, then casting truncates it to `10`.
8. `7Java` – addition happens before string concatenation.
9. `Java52` – once concatenation starts, the following values are appended as text.
10. `12` – `x++` contributes 5 and then increments x to 6; `++x` increments it to 7 and contributes 7.

## Team scoreboard

| Team | Correct predictions (out of 10) | Explanation bonus (out of 2) | Total (out of 12) |
|---|---:|---:|---:|
| Team 1 | | | |
| Team 2 | | | |
| Team 3 | | | |
| Team 4 | | | |

**Bonus explanation prompts**
- Why does `17 / 5` produce `3`, not `3.4`?
- What is the difference between `(int) 7.9` and `(int) (7.9 + 2.8)`?
