package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class d11 {
    public static final d11 f;
    public static final d11 g;
    public static final d11 h;
    public static final d11 i;
    public static final /* synthetic */ d11[] j;

    /* JADX INFO: Fake field, exist only in values array */
    d11 EF0;

    static {
        d11 d11Var = new d11("DefaultSpatial", 0);
        d11 d11Var2 = new d11("FastSpatial", 1);
        f = d11Var2;
        d11 d11Var3 = new d11("SlowSpatial", 2);
        d11 d11Var4 = new d11("DefaultEffects", 3);
        g = d11Var4;
        d11 d11Var5 = new d11("FastEffects", 4);
        h = d11Var5;
        d11 d11Var6 = new d11("SlowEffects", 5);
        i = d11Var6;
        j = new d11[]{d11Var, d11Var2, d11Var3, d11Var4, d11Var5, d11Var6};
    }

    public static d11 valueOf(String str) {
        return (d11) Enum.valueOf(d11.class, str);
    }

    public static d11[] values() {
        return (d11[]) j.clone();
    }
}
