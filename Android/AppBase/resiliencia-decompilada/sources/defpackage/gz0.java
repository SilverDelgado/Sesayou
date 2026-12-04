package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class gz0 {
    public static final gz0 f;
    public static final gz0 g;
    public static final /* synthetic */ gz0[] h;

    static {
        gz0 gz0Var = new gz0("Min", 0);
        f = gz0Var;
        gz0 gz0Var2 = new gz0("Max", 1);
        g = gz0Var2;
        h = new gz0[]{gz0Var, gz0Var2};
    }

    public static gz0 valueOf(String str) {
        return (gz0) Enum.valueOf(gz0.class, str);
    }

    public static gz0[] values() {
        return (gz0[]) h.clone();
    }
}
