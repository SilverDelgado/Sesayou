package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class tc0 {
    public static final tc0 f;
    public static final tc0 g;
    public static final tc0 h;
    public static final tc0 i;
    public static final tc0 j;
    public static final /* synthetic */ tc0[] k;

    static {
        tc0 tc0Var = new tc0("ON_CONFIGURE", 0);
        f = tc0Var;
        tc0 tc0Var2 = new tc0("ON_CREATE", 1);
        g = tc0Var2;
        tc0 tc0Var3 = new tc0("ON_UPGRADE", 2);
        h = tc0Var3;
        tc0 tc0Var4 = new tc0("ON_DOWNGRADE", 3);
        i = tc0Var4;
        tc0 tc0Var5 = new tc0("ON_OPEN", 4);
        j = tc0Var5;
        k = new tc0[]{tc0Var, tc0Var2, tc0Var3, tc0Var4, tc0Var5};
    }

    public static tc0 valueOf(String str) {
        return (tc0) Enum.valueOf(tc0.class, str);
    }

    public static tc0[] values() {
        return (tc0[]) k.clone();
    }
}
