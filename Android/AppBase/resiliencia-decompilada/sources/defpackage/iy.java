package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class iy extends m22 implements od0 {
    public vl1 j;
    public nb k;
    public boolean l;
    public final /* synthetic */ float m;
    public final /* synthetic */ jy n;
    public final /* synthetic */ qs1 o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iy(float f, jy jyVar, qs1 qs1Var, gv gvVar) {
        super(2, gvVar);
        this.m = f;
        this.n = jyVar;
        this.o = qs1Var;
    }

    @Override // defpackage.od0
    public final Object g(Object obj, Object obj2) {
        return ((iy) p((gv) obj2, (rw) obj)).s(nc2.a);
    }

    @Override // defpackage.vg
    public final gv p(gv gvVar, Object obj) {
        return new iy(this.m, this.n, this.o, gvVar);
    }

    @Override // defpackage.vg
    public final Object s(Object obj) {
        float f;
        nb nbVar;
        vl1 vl1Var;
        nb nbVar2;
        boolean z = this.l;
        if (!z) {
            oa1.s(obj);
            f = this.m;
            if (Math.abs(f) > 1.0f) {
                vl1 vl1Var2 = new vl1();
                vl1Var2.f = f;
                vl1 vl1Var3 = new vl1();
                nb nbVarD = tx.D(28, f);
                try {
                    jy jyVar = this.n;
                    vx vxVar = jyVar.a;
                    qv qvVar = new qv(vl1Var3, this.o, vl1Var2, jyVar, (byte) 1);
                    this.j = vl1Var2;
                    this.k = nbVarD;
                    this.l = true;
                    nbVar = nbVarD;
                    try {
                        Object objC = dw1.c(nbVar, new ux(vxVar, d91.s, nbVarD.g.getValue(), nbVarD.h), Long.MIN_VALUE, qvVar, this);
                        Object obj2 = sw.f;
                        if (objC != obj2) {
                            objC = nc2.a;
                        }
                        if (objC == obj2) {
                            return obj2;
                        }
                        vl1Var = vl1Var2;
                        f = vl1Var.f;
                    } catch (CancellationException unused) {
                        vl1Var = vl1Var2;
                        nbVar2 = nbVar;
                        vl1Var.f = ((Number) nbVar2.f.b.k(nbVar2.h)).floatValue();
                    }
                } catch (CancellationException unused2) {
                    nbVar = nbVarD;
                }
            }
        } else {
            if (!z) {
                dk.t("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            nbVar2 = this.k;
            vl1Var = this.j;
            try {
                oa1.s(obj);
            } catch (CancellationException unused3) {
                vl1Var.f = ((Number) nbVar2.f.b.k(nbVar2.h)).floatValue();
            }
            f = vl1Var.f;
        }
        return new Float(f);
    }
}
