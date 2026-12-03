package mikhailzubkov.interfaces;

public interface Functional<T extends BoundedRealFunction> {
    double evaluate(T function);
}
