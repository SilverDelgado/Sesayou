package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class ur1 extends o01 implements uq0, ru1 {
    public yr1 t;
    public boolean u;

    @Override // defpackage.uq0
    public final int B(ox0 ox0Var, xy0 xy0Var, int i) {
        if (!this.u) {
            i = Integer.MAX_VALUE;
        }
        return xy0Var.e0(i);
    }

    @Override // defpackage.uq0
    public final int Q(ox0 ox0Var, xy0 xy0Var, int i) {
        if (this.u) {
            i = Integer.MAX_VALUE;
        }
        return xy0Var.U(i);
    }

    @Override // defpackage.uq0
    public final dz0 e(ez0 ez0Var, xy0 xy0Var, long j) {
        qk.r(j, this.u ? ua1.f : ua1.g);
        pf1 pf1VarE = xy0Var.e(du.a(j, 0, this.u ? du.h(j) : Integer.MAX_VALUE, 0, this.u ? Integer.MAX_VALUE : du.g(j), 5));
        int i = pf1VarE.f;
        int iH = du.h(j);
        if (i > iH) {
            i = iH;
        }
        int i2 = pf1VarE.g;
        int iG = du.g(j);
        if (i2 > iG) {
            i2 = iG;
        }
        int i3 = pf1VarE.g - i2;
        int i4 = pf1VarE.f - i;
        if (!this.u) {
            i3 = i4;
        }
        yr1 yr1Var = this.t;
        gd1 gd1Var = yr1Var.e;
        gd1 gd1Var2 = yr1Var.a;
        gd1Var.h(i3);
        ux1 ux1VarJ = ib1.j();
        kd0 kd0VarE = ux1VarJ != null ? ux1VarJ.e() : null;
        ux1 ux1VarL = ib1.l(ux1VarJ);
        try {
            if (gd1Var2.g() > i3) {
                gd1Var2.h(i3);
            }
            ib1.s(ux1VarJ, ux1VarL, kd0VarE);
            this.t.b.h(this.u ? i2 : i);
            this.t.c.h(this.u ? pf1VarE.g : pf1VarE.f);
            return ez0Var.d0(i, i2, u50.f, new dl1((byte) 1, i3, this, pf1VarE));
        } catch (Throwable th) {
            ib1.s(ux1VarJ, ux1VarL, kd0VarE);
            throw th;
        }
    }

    @Override // defpackage.ru1
    public final void e0(bv1 bv1Var) {
        zu1.d(bv1Var);
        final byte b = 0;
        final byte b2 = 1;
        mr1 mr1Var = new mr1(new zc0(this) { // from class: tr1
            public final /* synthetic */ ur1 g;

            {
                this.g = this;
            }

            @Override // defpackage.zc0
            public final Object a() {
                int iG;
                byte b3 = b;
                ur1 ur1Var = this.g;
                switch (b3) {
                    case 0:
                        iG = ur1Var.t.a.g();
                        break;
                    default:
                        iG = ur1Var.t.e.g();
                        break;
                }
                return Float.valueOf(iG);
            }
        }, new zc0(this) { // from class: tr1
            public final /* synthetic */ ur1 g;

            {
                this.g = this;
            }

            @Override // defpackage.zc0
            public final Object a() {
                int iG;
                byte b3 = b2;
                ur1 ur1Var = this.g;
                switch (b3) {
                    case 0:
                        iG = ur1Var.t.a.g();
                        break;
                    default:
                        iG = ur1Var.t.e.g();
                        break;
                }
                return Float.valueOf(iG);
            }
        });
        if (this.u) {
            av1 av1Var = xu1.w;
            hp0 hp0Var = zu1.a[13];
            bv1Var.a(av1Var, mr1Var);
        } else {
            av1 av1Var2 = xu1.v;
            hp0 hp0Var2 = zu1.a[12];
            bv1Var.a(av1Var2, mr1Var);
        }
    }

    @Override // defpackage.uq0
    public final int f(ox0 ox0Var, xy0 xy0Var, int i) {
        if (this.u) {
            i = Integer.MAX_VALUE;
        }
        return xy0Var.a0(i);
    }

    @Override // defpackage.uq0
    public final int n(ox0 ox0Var, xy0 xy0Var, int i) {
        if (!this.u) {
            i = Integer.MAX_VALUE;
        }
        return xy0Var.f(i);
    }
}
