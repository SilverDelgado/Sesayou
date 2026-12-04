package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class rt0 {
    public static final rt0 f;
    public static final rt0 g;
    public static final /* synthetic */ rt0[] h;

    /* JADX INFO: Fake field, exist only in values array */
    rt0 EF0;

    static {
        rt0 rt0Var = new rt0("SYNCHRONIZED", 0);
        rt0 rt0Var2 = new rt0("PUBLICATION", 1);
        f = rt0Var2;
        rt0 rt0Var3 = new rt0("NONE", 2);
        g = rt0Var3;
        h = new rt0[]{rt0Var, rt0Var2, rt0Var3};
    }

    public static rt0 valueOf(String str) {
        return (rt0) Enum.valueOf(rt0.class, str);
    }

    public static rt0[] values() {
        return (rt0[]) h.clone();
    }
}
