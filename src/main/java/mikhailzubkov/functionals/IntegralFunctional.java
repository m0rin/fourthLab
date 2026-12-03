package mikhailzubkov.functionals;

import mikhailzubkov.exceptions.OutOfDomainException;
import mikhailzubkov.interfaces.BoundedRealFunction;
import mikhailzubkov.interfaces.Functional;

public class IntegralFunctional<T extends BoundedRealFunction>
        implements Functional<T> {
    private final double lowerIntegrationLimit;
    private final double upperIntegrationLimit;
    private static final int NUMBER_OF_INTERVALS = 10000;

    public IntegralFunctional(double lowerIntegrationLimit, double upperIntegrationLimit) {
        this.lowerIntegrationLimit = lowerIntegrationLimit;
        this.upperIntegrationLimit = upperIntegrationLimit;
    }

    @Override
    public double evaluate(T function) {
        double lowerBound = function.getLowerBound();
        double upperBound = function.getUpperBound();
        double minIntegralLim = Math.min(lowerIntegrationLimit, upperIntegrationLimit);
        double maxIntegralLim = Math.max(lowerIntegrationLimit, upperIntegrationLimit);
        final double DELTA = (maxIntegralLim - minIntegralLim) / NUMBER_OF_INTERVALS;

        if (minIntegralLim < lowerBound || maxIntegralLim > upperBound) {
            throw new OutOfDomainException("Function domain does not contain integration interval");
        }

        double result = 0.0;
        double value = minIntegralLim;
        double step = 2 * DELTA;

        while (value < maxIntegralLim) {
            result += function.evaluate(value) * step;
            value += step;
        }

        if (lowerIntegrationLimit > upperIntegrationLimit) {
            return -result;
        }
        return result;
    }
}
