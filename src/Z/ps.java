package Z;
import com.windukk.stable.RemoteConfig;
import ni.shikatu.kotlin.jvm.functions.Function0;
import ni.shikatu.kotlin.jvm.internal.FunctionReferenceImpl;

public final  class ps extends FunctionReferenceImpl implements Function0 {
    public ps(RemoteConfig remoteConfig) {
        super(0, remoteConfig, RemoteConfig.class, "payload", "payload()Ljava/lang/String;", 0);
    }

    public final Object invoke() {
        return RemoteConfig.payload();
    }
}
