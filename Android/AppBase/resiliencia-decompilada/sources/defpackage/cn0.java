package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class cn0 {
    public static final cn0 f;
    public static final cn0 g;
    public static final cn0 h;
    public static final cn0 i;
    public static final /* synthetic */ cn0[] j;

    static {
        cn0 cn0Var = new cn0("IGNORED", 0);
        f = cn0Var;
        cn0 cn0Var2 = new cn0("SCHEDULED", 1);
        g = cn0Var2;
        cn0 cn0Var3 = new cn0("DEFERRED", 2);
        h = cn0Var3;
        cn0 cn0Var4 = new cn0("IMMINENT", 3);
        i = cn0Var4;
        j = new cn0[]{cn0Var, cn0Var2, cn0Var3, cn0Var4};
    }

    public static cn0 valueOf(String str) {
        return (cn0) Enum.valueOf(cn0.class, str);
    }

    public static cn0[] values() {
        return (cn0[]) j.clone();
    }
}
