package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class de2 {
    public static final de2 f;
    public static final de2 g;
    public static final /* synthetic */ de2[] h;

    static {
        de2 de2Var = new de2("Lsq2", 0);
        f = de2Var;
        de2 de2Var2 = new de2("Impulse", 1);
        g = de2Var2;
        h = new de2[]{de2Var, de2Var2};
    }

    public static de2 valueOf(String str) {
        return (de2) Enum.valueOf(de2.class, str);
    }

    public static de2[] values() {
        return (de2[]) h.clone();
    }
}
