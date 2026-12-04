package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class xk0 {
    public static final xk0 f;
    public static final xk0 g;
    public static final xk0 h;
    public static final /* synthetic */ xk0[] i;

    static {
        xk0 xk0Var = new xk0("Focused", 0);
        f = xk0Var;
        xk0 xk0Var2 = new xk0("UnfocusedEmpty", 1);
        g = xk0Var2;
        xk0 xk0Var3 = new xk0("UnfocusedNotEmpty", 2);
        h = xk0Var3;
        i = new xk0[]{xk0Var, xk0Var2, xk0Var3};
    }

    public static xk0 valueOf(String str) {
        return (xk0) Enum.valueOf(xk0.class, str);
    }

    public static xk0[] values() {
        return (xk0[]) i.clone();
    }
}
