package defpackage;

import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class hv extends vg {
    public final iw g;
    public transient gv h;

    public hv(gv gvVar) {
        this(gvVar, gvVar != null ? gvVar.f() : null);
    }

    @Override // defpackage.gv
    public iw f() {
        iw iwVar = this.g;
        iwVar.getClass();
        return iwVar;
    }

    @Override // defpackage.vg
    public void t() {
        Unsafe unsafe;
        long j;
        gv gvVar = this.h;
        if (gvVar != null && gvVar != this) {
            gw gwVarU = f().u(o3.F);
            gwVarU.getClass();
            g10 g10Var = (g10) gvVar;
            do {
                unsafe = lf.a;
                j = g10.m;
            } while (unsafe.getObjectVolatile(g10Var, j) == wa2.f);
            Object objectVolatile = unsafe.getObjectVolatile(g10Var, j);
            zl zlVar = objectVolatile instanceof zl ? (zl) objectVolatile : null;
            if (zlVar != null) {
                zlVar.q();
            }
        }
        this.h = yp.g;
    }

    public hv(gv gvVar, iw iwVar) {
        super(gvVar);
        this.g = iwVar;
    }
}
