package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class gt1 {
    public static final gt1 f;
    public static final gt1 g;
    public static final /* synthetic */ gt1[] h;

    static {
        gt1 gt1Var = new gt1("Inherit", 0);
        f = gt1Var;
        gt1 gt1Var2 = new gt1("SecureOn", 1);
        g = gt1Var2;
        h = new gt1[]{gt1Var, gt1Var2, new gt1("SecureOff", 2)};
    }

    public static gt1 valueOf(String str) {
        return (gt1) Enum.valueOf(gt1.class, str);
    }

    public static gt1[] values() {
        return (gt1[]) h.clone();
    }
}
