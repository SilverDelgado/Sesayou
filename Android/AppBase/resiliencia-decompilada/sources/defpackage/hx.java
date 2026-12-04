package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class hx extends m22 implements od0 {
    public final /* synthetic */ byte j = 1;
    public /* synthetic */ Object k;
    public final /* synthetic */ Object l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hx(gv gvVar, kd0 kd0Var) {
        super(2, gvVar);
        this.l = kd0Var;
    }

    @Override // defpackage.od0
    public final Object g(Object obj, Object obj2) {
        byte b = this.j;
        nc2 nc2Var = nc2.a;
        switch (b) {
            case 0:
                return ((hx) p((gv) obj2, (rw) obj)).s(nc2Var);
            default:
                return ((hx) p((gv) obj2, (nd1) obj)).s(nc2Var);
        }
    }

    @Override // defpackage.vg
    public final gv p(gv gvVar, Object obj) {
        switch (this.j) {
            case 0:
                hx hxVar = new hx((ix) this.l, gvVar);
                hxVar.k = obj;
                return hxVar;
            default:
                hx hxVar2 = new hx(gvVar, (kd0) this.l);
                hxVar2.k = obj;
                return hxVar2;
        }
    }

    @Override // defpackage.vg
    public final Object s(Object obj) {
        byte b = this.j;
        Object obj2 = this.l;
        switch (b) {
            case 0:
                oa1.s(obj);
                rw rwVar = (rw) this.k;
                ix ixVar = (ix) obj2;
                mn0 mn0Var = (mn0) ixVar.b.getAndSet(null);
                AtomicReference atomicReference = ixVar.b;
                boolean z = true;
                pz1 pz1VarV = wi2.v(rwVar, null, new j7(mn0Var, ixVar, null, 1 == true ? 1 : 0), 3);
                while (!atomicReference.compareAndSet(null, pz1VarV)) {
                    if (atomicReference.get() != null) {
                        z = false;
                        return Boolean.valueOf(z);
                    }
                }
                return Boolean.valueOf(z);
            default:
                oa1.s(obj);
                nd1 nd1Var = (nd1) this.k;
                nd1Var.getClass();
                return ((kd0) obj2).k(nd1Var.b());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hx(ix ixVar, gv gvVar) {
        super(2, gvVar);
        this.l = ixVar;
    }
}
