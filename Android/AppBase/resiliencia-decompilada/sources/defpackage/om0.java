package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class om0 {
    public static final om0 f;
    public static final om0 g;
    public static final /* synthetic */ om0[] h;

    static {
        om0 om0Var = new om0("Min", 0);
        f = om0Var;
        om0 om0Var2 = new om0("Max", 1);
        g = om0Var2;
        h = new om0[]{om0Var, om0Var2};
    }

    public static om0 valueOf(String str) {
        return (om0) Enum.valueOf(om0.class, str);
    }

    public static om0[] values() {
        return (om0[]) h.clone();
    }
}
