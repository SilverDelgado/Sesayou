package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class zp1 implements yp1 {
    public static final c81 j = new c81(new re(20), new au0((byte) 25), 8);
    public final Map f;
    public final x21 g;
    public aq1 h;
    public final q i;

    public zp1(Map map) {
        this.f = map;
        long[] jArr = ir1.a;
        this.g = new x21();
        this.i = new q(this, (byte) 26);
    }

    @Override // defpackage.yp1
    public final void b(Object obj, uq uqVar, he0 he0Var, int i) {
        int i2;
        he0Var.X(533563200);
        if ((i & 6) == 0) {
            i2 = (he0Var.h(obj) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= he0Var.h(uqVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= he0Var.h(this) ? 256 : 128;
        }
        if (he0Var.O(i2 & 1, (i2 & 147) != 146)) {
            he0Var.Y(obj);
            Object objL = he0Var.L();
            wg wgVar = fs.a;
            if (objL == wgVar) {
                q qVar = this.i;
                if (!((Boolean) qVar.k(obj)).booleanValue()) {
                    h81.f(obj, " is not supported. On Android you can only use types which can be stored inside the Bundle.", "Type of the key ");
                    return;
                }
                Map map = (Map) this.f.get(obj);
                k40 k40Var = cq1.a;
                dq1 dq1Var = new dq1(new bq1(map, qVar));
                he0Var.g0(dq1Var);
                objL = dq1Var;
            }
            dq1 dq1Var2 = (dq1) objL;
            wi2.d(new sc[]{cq1.a.a(dq1Var2), lw0.a.a(dq1Var2)}, uqVar, he0Var, (i2 & 112) | 8);
            boolean zH = he0Var.h(this) | he0Var.h(obj) | he0Var.h(dq1Var2);
            Object objL2 = he0Var.L();
            if (zH || objL2 == wgVar) {
                objL2 = new ia((Object) this, obj, (Object) dq1Var2, (byte) 9);
                he0Var.g0(objL2);
            }
            qk.c(nc2.a, (kd0) objL2, he0Var);
            if (he0Var.y && he0Var.G.i == he0Var.z) {
                he0Var.z = -1;
                he0Var.y = false;
            }
            he0Var.p(false);
        } else {
            he0Var.R();
        }
        el1 el1VarR = he0Var.r();
        if (el1VarR != null) {
            el1VarR.d = new x8((Object) this, obj, (wd0) uqVar, i, (byte) 8);
        }
    }

    @Override // defpackage.yp1
    public final void f(Object obj) {
        if (this.g.l(obj) == null) {
            this.f.remove(obj);
        }
    }
}
