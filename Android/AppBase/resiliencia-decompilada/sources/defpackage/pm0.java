package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class pm0 {
    public static final pm0 f;
    public static final pm0 g;
    public static final /* synthetic */ pm0[] h;

    static {
        pm0 pm0Var = new pm0("Min", 0);
        f = pm0Var;
        pm0 pm0Var2 = new pm0("Max", 1);
        g = pm0Var2;
        h = new pm0[]{pm0Var, pm0Var2};
    }

    public static pm0 valueOf(String str) {
        return (pm0) Enum.valueOf(pm0.class, str);
    }

    public static pm0[] values() {
        return (pm0[]) h.clone();
    }
}
