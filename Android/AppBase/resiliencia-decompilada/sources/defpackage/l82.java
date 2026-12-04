package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class l82 {
    public static final l82 f;
    public static final l82 g;
    public static final /* synthetic */ l82[] h;

    static {
        l82 l82Var = new l82("On", 0);
        f = l82Var;
        l82 l82Var2 = new l82("Off", 1);
        g = l82Var2;
        h = new l82[]{l82Var, l82Var2, new l82("Indeterminate", 2)};
    }

    public static l82 valueOf(String str) {
        return (l82) Enum.valueOf(l82.class, str);
    }

    public static l82[] values() {
        return (l82[]) h.clone();
    }
}
