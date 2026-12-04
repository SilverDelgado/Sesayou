package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class gn1 {
    public static final gn1 f;
    public static final gn1 g;
    public static final /* synthetic */ gn1[] h;

    static {
        gn1 gn1Var = new gn1("Ltr", 0);
        f = gn1Var;
        gn1 gn1Var2 = new gn1("Rtl", 1);
        g = gn1Var2;
        h = new gn1[]{gn1Var, gn1Var2};
    }

    public static gn1 valueOf(String str) {
        return (gn1) Enum.valueOf(gn1.class, str);
    }

    public static gn1[] values() {
        return (gn1[]) h.clone();
    }
}
