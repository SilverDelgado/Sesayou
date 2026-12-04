package defpackage;

import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class qx0 extends ox0 implements xy0 {
    public final s61 t;
    public LinkedHashMap v;
    public dz0 x;
    public final m21 y;
    public long u = 0;
    public final rx0 w = new rx0(this);

    public qx0(s61 s61Var) {
        this.t = s61Var;
        m21 m21Var = m71.a;
        this.y = new m21();
    }

    @Override // defpackage.ox0
    public final ox0 A0() {
        s61 s61Var = this.t.v;
        if (s61Var != null) {
            return s61Var.P0();
        }
        return null;
    }

    @Override // defpackage.ox0
    public final long B0() {
        return this.u;
    }

    @Override // defpackage.ox0
    public final void F0() {
        k0(this.u, 0.0f, null);
    }

    public void G0() {
        z0().b();
    }

    public final void H0(long j) {
        if (!xl0.a(this.u, j)) {
            this.u = j;
            s61 s61Var = this.t;
            ux0 ux0Var = s61Var.t.K.q;
            if (ux0Var != null) {
                ux0Var.u0();
            }
            ox0.D0(s61Var);
        }
        if (this.p) {
            return;
        }
        u0(z0());
    }

    public final long I0(qx0 qx0Var, boolean z) {
        long jC = 0;
        while (!this.equals(qx0Var)) {
            if (!this.n || !z) {
                jC = xl0.c(jC, this.u);
            }
            s61 s61Var = this.t.v;
            s61Var.getClass();
            this = s61Var.P0();
            this.getClass();
        }
        return jC;
    }

    public final void J0(dz0 dz0Var) {
        LinkedHashMap linkedHashMap;
        if (dz0Var != null) {
            l0((((long) dz0Var.c()) & 4294967295L) | (((long) dz0Var.e()) << 32));
        } else {
            l0(0L);
        }
        if (!sm.d(this.x, dz0Var) && dz0Var != null && ((((linkedHashMap = this.v) != null && !linkedHashMap.isEmpty()) || !dz0Var.a().isEmpty()) && !sm.d(dz0Var.a(), this.v))) {
            ux0 ux0Var = this.t.t.K.q;
            ux0Var.getClass();
            ux0Var.w.f();
            LinkedHashMap linkedHashMap2 = this.v;
            if (linkedHashMap2 == null) {
                linkedHashMap2 = new LinkedHashMap();
                this.v = linkedHashMap2;
            }
            linkedHashMap2.clear();
            linkedHashMap2.putAll(dz0Var.a());
        }
        this.x = dz0Var;
    }

    @Override // defpackage.yz
    public final float b() {
        return this.t.b();
    }

    @Override // defpackage.nm0
    public final mq0 getLayoutDirection() {
        return this.t.t.D;
    }

    @Override // defpackage.pf1, defpackage.xy0
    public final Object j() {
        return this.t.j();
    }

    @Override // defpackage.pf1
    public final void k0(long j, float f, kd0 kd0Var) {
        H0(j);
        if (this.o) {
            return;
        }
        G0();
    }

    @Override // defpackage.yz
    public final float l() {
        return this.t.l();
    }

    @Override // defpackage.ox0, defpackage.nm0
    public final boolean s() {
        return true;
    }

    @Override // defpackage.ox0
    public final ox0 v0() {
        s61 s61Var = this.t.u;
        if (s61Var != null) {
            return s61Var.P0();
        }
        return null;
    }

    @Override // defpackage.ox0
    public final lq0 w0() {
        return this.w;
    }

    @Override // defpackage.ox0
    public final boolean x0() {
        return this.x != null;
    }

    @Override // defpackage.ox0
    public final dr0 y0() {
        return this.t.t;
    }

    @Override // defpackage.ox0
    public final dz0 z0() {
        dz0 dz0Var = this.x;
        if (dz0Var != null) {
            return dz0Var;
        }
        throw hz1.h("LookaheadDelegate has not been measured yet when measureResult is requested.");
    }
}
