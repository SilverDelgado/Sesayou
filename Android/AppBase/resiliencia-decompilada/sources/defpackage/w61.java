package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class w61 {
    public static final w61 f;
    public static final w61 g;
    public static final /* synthetic */ w61[] h;

    static {
        w61 w61Var = new w61("Min", 0);
        f = w61Var;
        w61 w61Var2 = new w61("Max", 1);
        g = w61Var2;
        h = new w61[]{w61Var, w61Var2};
    }

    public static w61 valueOf(String str) {
        return (w61) Enum.valueOf(w61.class, str);
    }

    public static w61[] values() {
        return (w61[]) h.clone();
    }
}
