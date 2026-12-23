package Z;

public abstract class m8 {
    public static final w7 a;
    public static final v9 b;
    public static final v9 c;
    public static final v9 d;
    public static final v9 e;

    static {
        w7 w7Var = new w7("CONTACT_LOOKUP", "X.0LDY");
        a = w7Var;
        b = new v9(w7Var, "CONTACT_LOOKUP_BY_UID", new String[]{"LIZ"});
        c = new v9(new w7("IM_CONTACT_PROVIDER", "X.09pb"), "API", new String[]{"LIZ"});
        d = new v9(new w7("IM_CONTACT_API", "com.ss.android.ugc.aweme.im.contacts.api.IMContactApi"), "REPOSITORY", new String[]{"LIZIZ"});
        e = new v9(new w7("IM_CONTACT_REPOSITORY", "X.0D4N"), "FROM_DB", new String[]{"LJIIIIZZ"});
    }
}
