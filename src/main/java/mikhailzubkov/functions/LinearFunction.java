package mikhailzubkov.functions;

import mikhailzubkov.interfaces.BoundedRealFunction;

public class LinearFunction implements BoundedRealFunction {
    private final double a;
    private final double b;
    private final double lowerBound;
    private final double upperBound;
    private static final double EPSILON = 1e-9;

    public LinearFunction(double a, double b,  double lowerBound, double upperBound) {
        if (Math.abs(a) < EPSILON) {
            throw new IllegalArgumentException("a must not be zero");
        }
        if  (lowerBound > upperBound) {
            throw new IllegalArgumentException("lowerBound must be greater than or equal to upperBound");
        }
        this.a = a;
        this.b = b;
        this.lowerBound = lowerBound;
        this.upperBound = upperBound;
    }

    @Override
    public double evaluate(double x) {
        return a * x + b;
    }

    @Override
    public double getLowerBound() {
        return lowerBound;
    }

    @Override
    public double getUpperBound() {
        return upperBound;
    }

    public double getA() {
        return a;
    }

    public double getB() {
        return b;
    }
}
