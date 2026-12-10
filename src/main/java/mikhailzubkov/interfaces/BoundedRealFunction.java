package mikhailzubkov.interfaces;

public interface BoundedRealFunction {
    double evaluate(double value);

    double getLowerBound();

    double getUpperBound();
}
