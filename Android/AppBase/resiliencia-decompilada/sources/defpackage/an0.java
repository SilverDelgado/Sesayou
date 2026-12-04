package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class an0 {
    public static final an0 f;
    public static final an0 g;
    public static final an0 h;
    public static final an0 i;
    public static final /* synthetic */ an0[] j;

    static {
        an0 an0Var = new an0("LookaheadMeasurement", 0);
        f = an0Var;
        an0 an0Var2 = new an0("LookaheadPlacement", 1);
        g = an0Var2;
        an0 an0Var3 = new an0("Measurement", 2);
        h = an0Var3;
        an0 an0Var4 = new an0("Placement", 3);
        i = an0Var4;
        j = new an0[]{an0Var, an0Var2, an0Var3, an0Var4};
    }

    public static an0 valueOf(String str) {
        return (an0) Enum.valueOf(an0.class, str);
    }

    public static an0[] values() {
        return (an0[]) j.clone();
    }
}
