
package com.example;

public class Calculatrice {

    public int additionner(int a, int b) {
        return a + b;
    }

    public int soustraire(int a, int b) {
        return a - b;
    }

    public int multiplier(int a, int b) {
        return a * b;
    }

    public double diviser(double a, double b) {
        if (b == 0) {
            throw new IllegalArgumentException(
                "La division par zéro est impossible."
            );
        }

        return a / b;
    }

    public int carre(int nombre) {
        return nombre * nombre;
    }
}
