package Z;

import ni.shikatu.kotlin.jvm.functions.Function1;

public final class km implements Function1 {
    public static final km a = new km();

    public final Object invoke(Object obj) {
        return Boolean.valueOf(obj instanceof String);
    }
}
