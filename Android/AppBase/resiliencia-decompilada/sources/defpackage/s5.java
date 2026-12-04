package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class s5 {
    public static final s5 f;
    public static final s5 g;
    public static final /* synthetic */ s5[] h;

    static {
        s5 s5Var = new s5("SHOW_ORIGINAL", 0);
        f = s5Var;
        s5 s5Var2 = new s5("SHOW_TRANSLATED", 1);
        g = s5Var2;
        h = new s5[]{s5Var, s5Var2};
    }

    public static s5 valueOf(String str) {
        return (s5) Enum.valueOf(s5.class, str);
    }

    public static s5[] values() {
        return (s5[]) h.clone();
    }
}
