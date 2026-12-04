package defpackage;

import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class ir0 implements k12, ez0 {
    public final /* synthetic */ lr0 f;
    public final /* synthetic */ rr0 g;

    public ir0(rr0 rr0Var) {
        this.g = rr0Var;
        this.f = rr0Var.m;
    }

    @Override // defpackage.k12
    public final List G(od0 od0Var, Object obj) {
        rr0 rr0Var = this.g;
        dr0 dr0Var = rr0Var.f;
        x21 x21Var = rr0Var.l;
        dr0 dr0Var2 = (dr0) x21Var.g(obj);
        if (dr0Var2 != null && ((f31) ((o21) dr0Var.o()).g).i(dr0Var2) < rr0Var.i) {
            return dr0Var2.m();
        }
        x21 x21Var2 = rr0Var.q;
        x21 x21Var3 = rr0Var.o;
        f31 f31Var = rr0Var.r;
        if (f31Var.h < rr0Var.j) {
            kk0.a("Error: currentApproachIndex cannot be greater than the size of theapproachComposedSlotIds list.");
        }
        dr0 dr0Var3 = (dr0) x21Var.g(obj);
        int i = f31Var.h;
        int i2 = rr0Var.j;
        if (i == i2) {
            f31Var.b(obj);
        } else {
            Object[] objArr = f31Var.f;
            Object obj2 = objArr[i2];
            objArr[i2] = obj;
        }
        rr0Var.j++;
        boolean zB = x21Var3.b(obj);
        if (zB || dr0Var3 != null) {
            if (!zB && dr0Var3 != null) {
                rr0Var.j(((f31) ((o21) dr0Var.o()).g).i(dr0Var3), ((f31) ((o21) dr0Var.o()).g).h);
                rr0Var.t++;
                x21Var.l(obj);
                x21Var3.n(obj, dr0Var3);
                x21Var2.n(obj, rr0Var.e(obj));
                if (dr0Var.H()) {
                    rr0Var.h();
                }
            }
            dr0 dr0Var4 = (dr0) x21Var3.g(obj);
            jr0 jr0Var = dr0Var4 != null ? (jr0) rr0Var.k.g(dr0Var4) : null;
            if (jr0Var != null && jr0Var.d) {
                rr0Var.m(dr0Var4, obj, false, od0Var);
            }
            if ((jr0Var != null ? jr0Var.f : null) != null) {
                rr0Var.c(jr0Var, true);
            }
        } else {
            rr0Var.k(obj, od0Var, false);
            x21Var2.n(obj, rr0Var.e(obj));
        }
        dr0 dr0Var5 = (dr0) x21Var3.g(obj);
        if (dr0Var5 == null) {
            return t50.f;
        }
        List listO0 = dr0Var5.K.p.o0();
        o21 o21Var = (o21) listO0;
        int i3 = ((f31) o21Var.g).h;
        for (int i4 = 0; i4 < i3; i4++) {
            ((bz0) o21Var.get(i4)).k.b = true;
        }
        return listO0;
    }

    @Override // defpackage.yz
    public final float I(long j) {
        return this.f.I(j);
    }

    @Override // defpackage.ez0
    public final dz0 O(int i, int i2, Map map, kd0 kd0Var, kd0 kd0Var2) {
        return this.f.O(i, i2, map, kd0Var, kd0Var2);
    }

    @Override // defpackage.yz
    public final int P(float f) {
        return this.f.P(f);
    }

    @Override // defpackage.yz
    public final long Y(long j) {
        return this.f.Y(j);
    }

    @Override // defpackage.yz
    public final float b() {
        return this.f.g;
    }

    @Override // defpackage.yz
    public final float c0(long j) {
        return this.f.c0(j);
    }

    @Override // defpackage.ez0
    public final dz0 d0(int i, int i2, Map map, kd0 kd0Var) {
        return this.f.O(i, i2, map, null, kd0Var);
    }

    @Override // defpackage.nm0
    public final mq0 getLayoutDirection() {
        return this.f.f;
    }

    @Override // defpackage.yz
    public final long i0(float f) {
        return this.f.i0(f);
    }

    @Override // defpackage.yz
    public final float l() {
        return this.f.h;
    }

    @Override // defpackage.yz
    public final float m0(int i) {
        return this.f.m0(i);
    }

    @Override // defpackage.yz
    public final float p0(float f) {
        return f / this.f.b();
    }

    @Override // defpackage.nm0
    public final boolean s() {
        return this.f.s();
    }

    @Override // defpackage.yz
    public final long w(float f) {
        return this.f.w(f);
    }

    @Override // defpackage.yz
    public final long x(long j) {
        return this.f.x(j);
    }

    @Override // defpackage.yz
    public final float y(float f) {
        return this.f.b() * f;
    }
}
