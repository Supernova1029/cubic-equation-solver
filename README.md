# Cubic Equation Solver

A small Java console program that finds all three roots of a cubic equation, real or complex:

```
ax^3 + bx^2 + cx + d = 0
```

## How it works

The program uses the general cubic formula with `p = -b / 3a`, `q = p^3 + (bc - 3ad) / 6a^2` and `r = c / 3a`.
The sign of `D = q^2 + (r - p^2)^3` decides which roots it looks for:

| D | Roots |
|---|---|
| `D > 0` | one real root and two complex roots |
| `D = 0` | real roots, at least two of them equal (marked as a double or triple root) |
| `D < 0` | three different real roots, found with cosines |

Results are rounded to 4 decimal places.

## Run it

You need a JDK (17 or newer) and [Maven](https://maven.apache.org).

```
mvn compile exec:java
```

Enter the four coefficients `a`, `b`, `c` and `d`. Decimals can use a dot or a comma (`2.5` or `2,5`). `a` cannot be 0.
If something is not a number, the program asks for it again.

You can also give the coefficients straight away:

```
mvn compile exec:java -Dexec.args="1 -6 11 -6"
```

To run the tests:

```
mvn test
```

## Example

```
=== PROGRAM PENCARI AKAR KUBIK BERDASARKAN VANDERBILT ===
Masukan Koefisien ke-1= 1
Masukan Koefisien ke-2= -2.5
Masukan Koefisien ke-3= 1
Masukan Koefisien ke-4= 0

=== FUNGSI KUBIK ===
x^3 - 2.5x^2 + x

=== HASIL AKAR ===
Akar ke-1: 2
Akar ke-2: 0
Akar ke-3: 0.5
```

## License

MIT, see [LICENSE](LICENSE).
