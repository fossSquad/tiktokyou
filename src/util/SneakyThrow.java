package util;

/**
 * Rethrows a checked exception without declaring it. The payload was compiled from
 * Kotlin, which has no checked exceptions; where a Java override cannot add a throws
 * clause (for example a Kotlin FunctionN.invoke), the body catches and rethrows the
 * same exception object through this helper, so runtime behavior is unchanged.
 */
public final class SneakyThrow {
    private SneakyThrow() {
    }

    public static RuntimeException sneakyThrow(Throwable th) {
        throw SneakyThrow.<RuntimeException>uncheckedThrow(th);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> T uncheckedThrow(Throwable th) throws T {
        throw (T) th;
    }
}
