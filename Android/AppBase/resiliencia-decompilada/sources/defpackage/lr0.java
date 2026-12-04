package defpackage;

import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class lr0 implements k12 {
    public mq0 f = mq0.g;
    public float g;
    public float h;
    public final /* synthetic */ rr0 i;

    public lr0(rr0 rr0Var) {
        this.i = rr0Var;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0080  */
    @Override // defpackage.k12
    public final List G(od0 od0Var, Object obj) {
        Object obj2;
        rr0 rr0Var = this.i;
        rr0Var.h();
        dr0 dr0Var = rr0Var.f;
        zq0 zq0Var = dr0Var.K.d;
        zq0 zq0Var2 = zq0.h;
        zq0 zq0Var3 = zq0.f;
        if (zq0Var != zq0Var3 && zq0Var != zq0Var2 && zq0Var != zq0.g && zq0Var != zq0.i) {
            kk0.b("subcompose can only be used inside the measure or layout blocks");
        }
        x21 x21Var = rr0Var.l;
        Object objG = x21Var.g(obj);
        if (objG == null) {
            objG = (dr0) rr0Var.o.l(obj);
            if (objG != null) {
                if (rr0Var.t <= 0) {
                    kk0.b("Check failed.");
                }
                rr0Var.t--;
            } else {
                objG = rr0Var.n(obj);
                if (objG == null) {
                    int i = rr0Var.i;
                    dr0 dr0Var2 = new dr0(2);
                    dr0Var.u = true;
                    dr0Var.B(i, dr0Var2);
                    dr0Var.u = false;
                    objG = dr0Var2;
                }
            }
            x21Var.n(obj, objG);
        }
        dr0 dr0Var3 = (dr0) objG;
        List listO = dr0Var.o();
        int i2 = rr0Var.i;
        if (i2 >= 0) {
            o21 o21Var = (o21) listO;
            if (i2 < ((f31) o21Var.g).h) {
                obj2 = o21Var.get(i2);
            } else {
                obj2 = null;
            }
        } else {
            obj2 = null;
        }
        if (obj2 != dr0Var3) {
            int i3 = ((f31) ((o21) dr0Var.o()).g).i(dr0Var3);
            if (i3 < rr0Var.i) {
                kk0.a("Key \"" + obj + "\" was already used. If you are using LazyColumn/Row please make sure you provide a unique key for each item.");
            }
            int i4 = rr0Var.i;
            if (i4 != i3) {
                rr0Var.j(i3, i4);
            }
        }
        rr0Var.i++;
        rr0Var.m(dr0Var3, obj, false, od0Var);
        return (zq0Var == zq0Var3 || zq0Var == zq0Var2) ? dr0Var3.m() : dr0Var3.l();
    }

    @Override // defpackage.ez0
    public final dz0 O(int i, int i2, Map map, kd0 kd0Var, kd0 kd0Var2) {
        if ((i & (-16777216)) != 0 || ((-16777216) & i2) != 0) {
            kk0.b("Size(" + i + " x " + i2 + ") is out of range. Each dimension must be between 0 and 16777215.");
        }
        return new kr0(i, i2, map, kd0Var, this, this.i, kd0Var2);
    }

    @Override // defpackage.yz
    public final float b() {
        return this.g;
    }

    @Override // defpackage.nm0
    public final mq0 getLayoutDirection() {
        return this.f;
    }

    @Override // defpackage.yz
    public final float l() {
        return this.h;
    }

    @Override // defpackage.nm0
    public final boolean s() {
        zq0 zq0Var = this.i.f.K.d;
        return zq0Var == zq0.i || zq0Var == zq0.g;
    }
}
