package mikhailzubkov.functions;
import mikhailzubkov.interfaces.BoundedRealFunction;

public class SinusoidalFunction implements BoundedRealFunction {
    private final double a;
    private final double b;
    private final double lowerBound;
    private final double upperBound;
    private static final double EPSILON = 1e-9;

    public SinusoidalFunction(double a, double b, double lowerBound, double upperBound) {
        if (Math.abs(a) < EPSILON || Math.abs(b) < EPSILON) {
            throw new IllegalArgumentException("SinusoidalFunction requires not zero parameters");
        }
        if  (lowerBound > upperBound) {
            throw new IllegalArgumentException("SinusoidalFunction requires lowerBound > upperBound");
        }
        this.a = a;
        this.b = b;
        this.lowerBound = lowerBound;
        this.upperBound = upperBound;
    }

    @Override
    public double evaluate(double x) {
        return a * Math.sin(b * x);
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
