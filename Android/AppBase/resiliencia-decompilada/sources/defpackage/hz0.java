package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class hz0 {
    public static final hz0 f;
    public static final hz0 g;
    public static final /* synthetic */ hz0[] h;

    static {
        hz0 hz0Var = new hz0("Width", 0);
        f = hz0Var;
        hz0 hz0Var2 = new hz0("Height", 1);
        g = hz0Var2;
        h = new hz0[]{hz0Var, hz0Var2};
    }

    public static hz0 valueOf(String str) {
        return (hz0) Enum.valueOf(hz0.class, str);
    }

    public static hz0[] values() {
        return (hz0[]) h.clone();
    }
}
