package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class wt {
    public static final d21 a;

    static {
        fo1 fo1Var = fp.e;
        int i = fo1Var.c;
        tt ttVar = new tt(fo1Var, fo1Var, 1);
        int i2 = fo1Var.c;
        k81 k81Var = fp.x;
        int i3 = (k81Var.c << 6) | i2;
        vt vtVar = new vt(fo1Var, k81Var, 0);
        int i4 = (i2 << 6) | k81Var.c;
        vt vtVar2 = new vt(k81Var, fo1Var, 0);
        d21 d21Var = wl0.a;
        d21 d21Var2 = new d21();
        d21Var2.h(i | (i << 6), ttVar);
        d21Var2.h(i3, vtVar);
        d21Var2.h(i4, vtVar2);
        a = d21Var2;
    }
}
