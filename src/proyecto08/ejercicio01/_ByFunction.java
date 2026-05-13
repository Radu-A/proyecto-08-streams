package proyecto08.ejercicio01;

@FunctionalInterface
public interface _ByFunction<T, U, R> {
	R apply(T t, U u);
}
