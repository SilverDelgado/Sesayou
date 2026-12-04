package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class jx1 {
    public static final o70 a = new o70(e10.g);
    public static final o70 b = new o70(e10.h);
    public static final ni2 c;
    public static final ni2 d;

    static {
        oh ohVar = o3.q;
        byte b2 = 22;
        u7 u7Var = new u7(ohVar, b2);
        e10 e10Var = e10.f;
        c = new ni2(e10Var, u7Var, ohVar);
        oh ohVar2 = o3.p;
        d = new ni2(e10Var, new u7(ohVar2, b2), ohVar2);
    }

    public static final p01 a(p01 p01Var, float f, float f2) {
        return p01Var.c(new vc2(f, f2));
    }

    public static final p01 b(p01 p01Var, float f) {
        return p01Var.c(new ix1(f, f));
    }

    public static final p01 c(p01 p01Var, float f, float f2) {
        return p01Var.c(new ix1(f, f2));
    }

    public static p01 d(p01 p01Var, float f, float f2, float f3, float f4, int i) {
        return p01Var.c(new ix1(f, (i & 2) != 0 ? Float.NaN : f2, (i & 4) != 0 ? Float.NaN : f3, (i & 8) != 0 ? Float.NaN : f4, false));
    }

    public static final p01 e(p01 p01Var, float f) {
        return p01Var.c(new ix1(f, f, f, f, true));
    }

    public static final p01 f(p01 p01Var, float f) {
        return p01Var.c(new ix1(f, 25.0f, f, 25.0f, true));
    }

    public static p01 g(p01 p01Var) {
        ni2 ni2Var;
        oh ohVar = o3.q;
        if (sm.d(ohVar, ohVar)) {
            ni2Var = c;
        } else if (sm.d(ohVar, o3.p)) {
            ni2Var = d;
        } else {
            ni2Var = new ni2(e10.f, new u7(ohVar, (byte) 22), ohVar);
        }
        return p01Var.c(ni2Var);
    }
}
