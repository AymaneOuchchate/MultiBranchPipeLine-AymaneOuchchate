package fr.tp.jenkins;

/** Petite logique métier pour démontrer les tests automatisés de la pipeline. */
public final class Calculator {
    public double average(int... values) {
        if (values.length == 0) {
            throw new IllegalArgumentException("La moyenne nécessite au moins une valeur.");
        }
        long sum = 0;
        for (int value : values) {
            sum += value;
        }
        return (double) sum / values.length;
    }

    public int add(int left, int right) {
        return Math.addExact(left, right);
    }

    public int subtract(int left, int right) {
        return Math.subtractExact(left, right);
    }

    public int multiply(int left, int right) {
        return Math.multiplyExact(left, right);
    }

    public double divide(int dividend, int divisor) {
        if (divisor == 0) {
            throw new IllegalArgumentException("Le diviseur doit être différent de zéro.");
        }
        return (double) dividend / divisor;
    }
}
