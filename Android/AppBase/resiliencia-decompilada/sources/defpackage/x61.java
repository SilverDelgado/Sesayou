package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class x61 {
    public static final x61 f;
    public static final x61 g;
    public static final /* synthetic */ x61[] h;

    static {
        x61 x61Var = new x61("Width", 0);
        f = x61Var;
        x61 x61Var2 = new x61("Height", 1);
        g = x61Var2;
        h = new x61[]{x61Var, x61Var2};
    }

    public static x61 valueOf(String str) {
        return (x61) Enum.valueOf(x61.class, str);
    }

    public static x61[] values() {
        return (x61[]) h.clone();
    }
}
