package Z;

import ni.shikatu.kotlin.jvm.internal.PropertyReference1Impl;

/** Kotlin property reference {@code o3::audioOnly}, used by v4 to drop audio-only variants. */
public final class t4 extends PropertyReference1Impl {
    public static final t4 a = new t4();

    public t4() {
        super(o3.class, "audioOnly", "getAudioOnly()Z", 0);
    }

    @Override
    public final Object get(Object obj) {
        return Boolean.valueOf(((o3) obj).b());
    }
}
