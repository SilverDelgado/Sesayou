package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class yh2 {
    public static final d21 a;
    public static final wh2[] b;

    static {
        d21 d21Var = new d21(8);
        wh2.a.getClass();
        xh2 xh2Var = vh2.g;
        d21Var.h(1, xh2Var);
        xh2 xh2Var2 = vh2.f;
        d21Var.h(2, xh2Var2);
        xh2 xh2Var3 = vh2.b;
        d21Var.h(4, xh2Var3);
        xh2 xh2Var4 = vh2.d;
        d21Var.h(8, xh2Var4);
        xh2 xh2Var5 = vh2.h;
        d21Var.h(16, xh2Var5);
        xh2 xh2Var6 = vh2.e;
        d21Var.h(32, xh2Var6);
        xh2 xh2Var7 = vh2.i;
        d21Var.h(64, xh2Var7);
        xh2 xh2Var8 = vh2.c;
        d21Var.h(128, xh2Var8);
        a = d21Var;
        b = new wh2[]{xh2Var, xh2Var2, xh2Var3, xh2Var7, xh2Var5, xh2Var6, xh2Var4, vh2.j, xh2Var8};
    }

    public static final void a(lx0 lx0Var, rk0 rk0Var, long j, int i, int i2) {
        if (qa1.h(j, -1L)) {
            return;
        }
        lx0Var.a(rk0Var.b, (int) ((j >>> 48) & 65535));
        lx0Var.a(rk0Var.c, (int) ((j >>> 32) & 65535));
        lx0Var.a(rk0Var.d, i - ((int) ((j >>> 16) & 65535)));
        lx0Var.a(rk0Var.e, i2 - ((int) (j & 65535)));
    }
}
