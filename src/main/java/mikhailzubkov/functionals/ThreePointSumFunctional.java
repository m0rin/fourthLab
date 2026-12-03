package mikhailzubkov.functionals;

import mikhailzubkov.interfaces.BoundedRealFunction;
import mikhailzubkov.interfaces.Functional;

public class ThreePointSumFunctional<T extends BoundedRealFunction>
        implements Functional<T> {
    @Override
    public double evaluate(T function) {
        double lowerBound = function.getLowerBound();
        double upperBound = function.getUpperBound();

        return function.evaluate(lowerBound) + function.evaluate(upperBound) + function.evaluate((lowerBound + upperBound) / 2);
    }
}
