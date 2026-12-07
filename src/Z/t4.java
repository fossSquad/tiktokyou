package Z;

import ni.shikatu.kotlin.jvm.internal.PropertyReference1Impl;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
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
