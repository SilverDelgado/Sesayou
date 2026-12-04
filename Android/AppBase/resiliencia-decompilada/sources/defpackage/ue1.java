package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class ue1 {
    public static final ue1 f;
    public static final ue1 g;
    public static final ue1 h;
    public static final ue1 i;
    public static final ue1 j;
    public static final ue1 k;
    public static final ue1 l;
    public static final /* synthetic */ ue1[] m;

    static {
        ue1 ue1Var = new ue1("Invalid", 0);
        f = ue1Var;
        ue1 ue1Var2 = new ue1("Cancelled", 1);
        g = ue1Var2;
        ue1 ue1Var3 = new ue1("InitialPending", 2);
        h = ue1Var3;
        ue1 ue1Var4 = new ue1("RecomposePending", 3);
        i = ue1Var4;
        ue1 ue1Var5 = new ue1("Recomposing", 4);
        j = ue1Var5;
        ue1 ue1Var6 = new ue1("ApplyPending", 5);
        k = ue1Var6;
        ue1 ue1Var7 = new ue1("Applied", 6);
        l = ue1Var7;
        m = new ue1[]{ue1Var, ue1Var2, ue1Var3, ue1Var4, ue1Var5, ue1Var6, ue1Var7};
    }

    public static ue1 valueOf(String str) {
        return (ue1) Enum.valueOf(ue1.class, str);
    }

    public static ue1[] values() {
        return (ue1[]) m.clone();
    }
}
