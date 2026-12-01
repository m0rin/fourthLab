package mikhailzubkov.quadratic_equation;

import mikhailzubkov.QuadraticEquation;
import mikhailzubkov.exceptions.NoSolutionException;

public class QuadraticEquationMaxer {
    private final QuadraticEquation quadraticEquation;

    public QuadraticEquationMaxer(QuadraticEquation quadraticEquation) {
        this.quadraticEquation = quadraticEquation;
    }

    public double getMaxRoot() {
        double[] roots = quadraticEquation.solve();
        if (roots.length == 0) {
            throw new NoSolutionException("No roots in quadratic equation");
        }
        return roots.length == 1 ? roots[0] : Double.max(roots[0], roots[1]);
    }
}
