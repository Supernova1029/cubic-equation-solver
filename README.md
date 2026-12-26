# Cubic Equation Solver

[![Build](https://github.com/Supernova1029/cubic-equation-solver/actions/workflows/build.yml/badge.svg)](https://github.com/Supernova1029/cubic-equation-solver/actions/workflows/build.yml)
[![MIT license](https://img.shields.io/github/license/Supernova1029/cubic-equation-solver)](LICENSE)

A small Java console program that finds all three roots of a cubic equation, real or complex:

```
ax^3 + bx^2 + cx + d = 0
```

You type the four numbers `a`, `b`, `c` and `d`, and it shows the equation and its roots. The program itself speaks Indonesian; the [example](#example) explains what each line means.

## How it works

The program uses the [general cubic formula](https://math.vanderbilt.edu/schectex/courses/cubic/) from a page at Vanderbilt University, with `p = -b / 3a`, `q = p^3 + (bc - 3ad) / 6a^2` and `r = c / 3a`.
The sign of `D = q^2 + (r - p^2)^3` decides which roots it looks for:

| D | Roots |
|---|---|
| `D > 0` | one real root and two complex roots |
| `D = 0` | real roots, at least two of them equal (marked as a double or triple root) |
| `D < 0` | three different real roots, found with cosines |

Results are rounded to 4 decimal places.

## Run it

You need a JDK, version 17 or newer ([Adoptium](https://adoptium.net) has a free one), and [Maven](https://maven.apache.org/install.html). Check that both work with `java -version` and `mvn -version`.

```
git clone https://github.com/Supernova1029/cubic-equation-solver.git
cd cubic-equation-solver
mvn compile exec:java
```

Enter the four coefficients `a`, `b`, `c` and `d`. Decimals can use a dot or a comma (`2.5` or `2,5`). `a` cannot be 0.
If something is not a number, the program asks for it again.

You can also give the coefficients straight away, here for `x^3 - 6x^2 + 11x - 6 = 0`:

```
mvn compile exec:java "-Dexec.args=1 -6 11 -6"
```

To run the tests:

```
mvn test
```

## Example

Solving `x^3 - 2.5x^2 + x = 0`:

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

| Indonesian | English |
|---|---|
| Masukan Koefisien ke-1 | Enter coefficient 1 (`a`), and so on up to 4 (`d`) |
| Fungsi kubik | The cubic function |
| Hasil akar | The roots found |
| Akar ke-1 | Root 1 |

## License

MIT, see [LICENSE](LICENSE).
