package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class fr0 implements w30 {
    public final hm f = new hm();
    public v30 g;

    @Override // defpackage.w30
    public final ke C() {
        return this.f.g;
    }

    @Override // defpackage.yz
    public final float I(long j) {
        return this.f.I(j);
    }

    @Override // defpackage.w30
    public final void L(long j, long j2, long j3, int i) {
        this.f.L(j, j2, j3, i);
    }

    @Override // defpackage.w30
    public final void N(d7 d7Var, long j, long j2, long j3, float f, ii iiVar, int i) {
        this.f.N(d7Var, j, j2, j3, f, iiVar, i);
    }

    @Override // defpackage.yz
    public final int P(float f) {
        return this.f.P(f);
    }

    @Override // defpackage.w30
    public final long V() {
        return this.f.V();
    }

    @Override // defpackage.w30
    public final void W(a8 a8Var, long j, x30 x30Var) {
        this.f.W(a8Var, j, x30Var);
    }

    @Override // defpackage.yz
    public final long Y(long j) {
        return this.f.Y(j);
    }

    public final void a() {
        hm hmVar = this.f;
        ke keVar = hmVar.g;
        fm fmVarH = hmVar.g.h();
        nz nzVar = this.g;
        if (nzVar == null) {
            throw hz1.h("Attempting to drawContent for a `null` node. This usually means that a call to ContentDrawScope#drawContent() has been captured inside a lambda, and is being invoked outside of the draw pass. Capturing the scope this way is unsupported - if you are trying to record drawContent with graphicsLayer.record(), make sure you are using the GraphicsLayer#record function within DrawScope, instead of the member function on GraphicsLayer.");
        }
        o01 o01Var = (o01) nzVar;
        o01 o01VarM = o01Var.f.k;
        if (o01VarM != null && (o01VarM.i & 4) != 0) {
            while (true) {
                if (o01VarM != null) {
                    int i = o01VarM.h;
                    if ((i & 2) == 0) {
                        if ((i & 4) != 0) {
                            break;
                        } else {
                            o01VarM = o01VarM.k;
                        }
                    }
                }
                o01VarM = null;
                break;
            }
        } else {
            o01VarM = null;
            break;
        }
        if (o01VarM == null) {
            s61 s61VarO = to1.O(nzVar, 4);
            if (s61VarO.R0() == o01Var.f) {
                s61VarO = s61VarO.u;
                s61VarO.getClass();
            }
            s61VarO.g1(fmVarH, (bf0) keVar.h);
            return;
        }
        f31 f31Var = null;
        while (o01VarM != null) {
            if (o01VarM instanceof v30) {
                v30 v30Var = (v30) o01VarM;
                bf0 bf0Var = (bf0) keVar.h;
                s61 s61VarO2 = to1.O(v30Var, 4);
                long jG = wa2.G(s61VarO2.h);
                dr0 dr0Var = s61VarO2.t;
                dr0Var.getClass();
                ((b5) gr0.a(dr0Var)).getSharedDrawScope().c(fmVarH, jG, s61VarO2, v30Var, bf0Var);
            } else if ((o01VarM.h & 4) != 0 && (o01VarM instanceof oz)) {
                int i2 = 0;
                for (o01 o01Var2 = ((oz) o01VarM).u; o01Var2 != null; o01Var2 = o01Var2.k) {
                    if ((o01Var2.h & 4) != 0) {
                        i2++;
                        if (i2 == 1) {
                            o01VarM = o01Var2;
                        } else {
                            if (f31Var == null) {
                                f31Var = new f31(new o01[16]);
                            }
                            if (o01VarM != null) {
                                f31Var.b(o01VarM);
                                o01VarM = null;
                            }
                            f31Var.b(o01Var2);
                        }
                    }
                }
                if (i2 == 1) {
                }
            }
            o01VarM = to1.M(f31Var);
        }
    }

    @Override // defpackage.yz
    public final float b() {
        return this.f.b();
    }

    public final void c(fm fmVar, long j, s61 s61Var, v30 v30Var, bf0 bf0Var) {
        v30 v30Var2 = this.g;
        this.g = v30Var;
        mq0 mq0Var = s61Var.t.D;
        ke keVar = this.f.g;
        gm gmVar = ((hm) keVar.i).f;
        yz yzVar = gmVar.a;
        mq0 mq0Var2 = gmVar.b;
        fm fmVarH = keVar.h();
        long jQ = keVar.q();
        bf0 bf0Var2 = (bf0) keVar.h;
        keVar.B(s61Var);
        keVar.C(mq0Var);
        keVar.A(fmVar);
        keVar.D(j);
        keVar.h = bf0Var;
        fmVar.l();
        try {
            v30Var.M(this);
            fmVar.i();
            keVar.B(yzVar);
            keVar.C(mq0Var2);
            keVar.A(fmVarH);
            keVar.D(jQ);
            keVar.h = bf0Var2;
            this.g = v30Var2;
        } catch (Throwable th) {
            fmVar.i();
            keVar.B(yzVar);
            keVar.C(mq0Var2);
            keVar.A(fmVarH);
            keVar.D(jQ);
            keVar.h = bf0Var2;
            throw th;
        }
    }

    @Override // defpackage.yz
    public final float c0(long j) {
        return this.f.c0(j);
    }

    @Override // defpackage.w30
    public final long d() {
        return this.f.d();
    }

    @Override // defpackage.w30
    public final void g(a8 a8Var, ak akVar, float f, x30 x30Var, int i) {
        this.f.g(a8Var, akVar, f, x30Var, i);
    }

    @Override // defpackage.w30
    public final mq0 getLayoutDirection() {
        return this.f.f.b;
    }

    @Override // defpackage.yz
    public final long i0(float f) {
        return this.f.i0(f);
    }

    @Override // defpackage.yz
    public final float l() {
        return this.f.l();
    }

    @Override // defpackage.yz
    public final float m0(int i) {
        return this.f.m0(i);
    }

    @Override // defpackage.yz
    public final float p0(float f) {
        return f / this.f.b();
    }

    @Override // defpackage.w30
    public final void q(float f, long j, long j2) {
        this.f.q(f, j, j2);
    }

    @Override // defpackage.w30
    public final void q0(long j, float f, float f2, long j2, long j3, x30 x30Var) {
        this.f.q0(j, f, f2, j2, j3, x30Var);
    }

    @Override // defpackage.w30
    public final void v(long j, long j2, long j3, long j4) {
        this.f.v(j, j2, j3, j4);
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
