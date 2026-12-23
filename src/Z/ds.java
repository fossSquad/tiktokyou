package Z;
import com.windukk.stable.RemoteConfig;
import ni.shikatu.kotlin.jvm.functions.Function1;
import ni.shikatu.kotlin.jvm.internal.FunctionReferenceImpl;

public final  class ds extends FunctionReferenceImpl implements Function1 {
    public ds(RemoteConfig remoteConfig) {
        super(1, remoteConfig, RemoteConfig.class, "isFeatureEnabled", "isFeatureEnabled(Ljava/lang/String;)Z", 0);
    }

    public final Object invoke(Object obj) {
        return Boolean.valueOf(RemoteConfig.isFeatureEnabled((String) obj));
    }
}
