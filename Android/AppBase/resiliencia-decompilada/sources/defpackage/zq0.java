package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class zq0 {
    public static final zq0 f;
    public static final zq0 g;
    public static final zq0 h;
    public static final zq0 i;
    public static final zq0 j;
    public static final /* synthetic */ zq0[] k;

    static {
        zq0 zq0Var = new zq0("Measuring", 0);
        f = zq0Var;
        zq0 zq0Var2 = new zq0("LookaheadMeasuring", 1);
        g = zq0Var2;
        zq0 zq0Var3 = new zq0("LayingOut", 2);
        h = zq0Var3;
        zq0 zq0Var4 = new zq0("LookaheadLayingOut", 3);
        i = zq0Var4;
        zq0 zq0Var5 = new zq0("Idle", 4);
        j = zq0Var5;
        k = new zq0[]{zq0Var, zq0Var2, zq0Var3, zq0Var4, zq0Var5};
    }

    public static zq0 valueOf(String str) {
        return (zq0) Enum.valueOf(zq0.class, str);
    }

    public static zq0[] values() {
        return (zq0[]) k.clone();
    }
}
