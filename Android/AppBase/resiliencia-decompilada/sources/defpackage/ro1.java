package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class ro1 {
    public static final ro1 f;
    public static final ro1 g;
    public static final /* synthetic */ ro1[] h;

    /* JADX INFO: Fake field, exist only in values array */
    ro1 EF0;

    static {
        ro1 ro1Var = new ro1("AUTOMATIC", 0);
        ro1 ro1Var2 = new ro1("TRUNCATE", 1);
        f = ro1Var2;
        ro1 ro1Var3 = new ro1("WRITE_AHEAD_LOGGING", 2);
        g = ro1Var3;
        h = new ro1[]{ro1Var, ro1Var2, ro1Var3};
    }

    public static ro1 valueOf(String str) {
        return (ro1) Enum.valueOf(ro1.class, str);
    }

    public static ro1[] values() {
        return (ro1[]) h.clone();
    }
}
