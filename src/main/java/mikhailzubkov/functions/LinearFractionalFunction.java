package mikhailzubkov.functions;

import mikhailzubkov.exceptions.OutOfDomainException;
import mikhailzubkov.interfaces.BoundedRealFunction;

public class LinearFractionalFunction implements BoundedRealFunction {
    private final double a;
    private final double b;
    private final double c;
    private final double d;
    private final double lowerBound;
    private final double upperBound;
    private static final double EPSILON = 1e-9;

    public LinearFractionalFunction(double a, double b, double c, double d, double lowerBound, double upperBound) {
        if (Math.abs(c) < EPSILON) {
            throw new IllegalArgumentException("c must be not zero");
        }
        if (lowerBound > upperBound) {
            throw new IllegalArgumentException("lowerBound must be less than upperBound");
        }
        if (lowerBound <= -d / c && -d / c <= upperBound) {
            throw new IllegalArgumentException("function is not define on this segment");
        }
        this.a = a;
        this.b = b;
        this.c = c;
        this.d = d;
        this.lowerBound = lowerBound;
        this.upperBound = upperBound;
    }

    public LinearFractionalFunction(LinearFunction numerator, LinearFunction denominator) {
        double tempLowerBound = Math.max(numerator.getLowerBound(), denominator.getLowerBound());
        double tempUpperBound = Math.min(numerator.getUpperBound(), denominator.getUpperBound());

        if (tempUpperBound < tempLowerBound) {
            throw new IllegalArgumentException("domains of functions are disjoint");
        }

        double tempC = denominator.getA();
        double tempD = denominator.getB();

        if (tempLowerBound <= -tempD / tempC && -tempD / tempC <= tempUpperBound) {
            throw new OutOfDomainException("function is not define on this segment");
        }

        this.a = numerator.getA();
        this.b = numerator.getB();
        this.c = denominator.getA();
        this.d = denominator.getB();
        this.lowerBound = tempLowerBound;
        this.upperBound = tempUpperBound;
    }

    @Override
    public double evaluate(double x) {
        return (a * x + b) / (c * x + d);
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

    public double getC() {
        return c;
    }

    public double getD() {
        return d;
    }
}
