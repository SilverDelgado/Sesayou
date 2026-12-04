package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class sx0 {
    public static final sx0 f;
    public static final sx0 g;
    public static final sx0 h;
    public static final /* synthetic */ sx0[] i;

    static {
        sx0 sx0Var = new sx0("IsPlacedInLookahead", 0);
        f = sx0Var;
        sx0 sx0Var2 = new sx0("IsPlacedInApproach", 1);
        g = sx0Var2;
        sx0 sx0Var3 = new sx0("IsNotPlaced", 2);
        h = sx0Var3;
        i = new sx0[]{sx0Var, sx0Var2, sx0Var3};
    }

    public static sx0 valueOf(String str) {
        return (sx0) Enum.valueOf(sx0.class, str);
    }

    public static sx0[] values() {
        return (sx0[]) i.clone();
    }
}
