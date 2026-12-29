package pl.kurs.api.order;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;

public class TimingInvocationHandler implements InvocationHandler {

    private final Object target;

    public TimingInvocationHandler(Object target) {
        this.target = target;
    }


    @Override
    public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
        long start = System.nanoTime();

        Object result = method.invoke(target, args);
        System.out.printf("[TIME] %s.%s -> %.3f ms%n",
                target.getClass().getSimpleName(),
                method.getName(),
                System.nanoTime() - start / 1_000_000.0);
        return result;
    }
}
