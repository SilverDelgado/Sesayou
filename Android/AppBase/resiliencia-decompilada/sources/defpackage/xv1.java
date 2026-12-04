package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class xv1 {
    public static final xv1 f;
    public static final xv1 g;
    public static final xv1 h;
    public static final xv1 i;
    public static final /* synthetic */ xv1[] j;

    static {
        xv1 xv1Var = new xv1("SIN_SESION", 0);
        f = xv1Var;
        xv1 xv1Var2 = new xv1("PENDIENTE_DE_GUARDAR", 1);
        g = xv1Var2;
        xv1 xv1Var3 = new xv1("BLOQUEADA", 2);
        h = xv1Var3;
        xv1 xv1Var4 = new xv1("ABIERTA", 3);
        i = xv1Var4;
        j = new xv1[]{xv1Var, xv1Var2, xv1Var3, xv1Var4};
    }

    public static xv1 valueOf(String str) {
        return (xv1) Enum.valueOf(xv1.class, str);
    }

    public static xv1[] values() {
        return (xv1[]) j.clone();
    }
}
