package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class ug extends o01 implements uq0, v30, ru1, ih1, r01, kd1, jq0, qe0, d90, q90, qb1, pk {
    public n01 t;

    @Override // defpackage.uq0
    public final int B(ox0 ox0Var, xy0 xy0Var, int i) {
        n01 n01Var = this.t;
        n01Var.getClass();
        return ((sq0) n01Var).e(new zm0(ox0Var, ox0Var.getLayoutDirection()), new ny(xy0Var, gz0.f, hz0.g, (byte) 1), eu.b(i, 0, 13)).c();
    }

    public final void E0(boolean z) {
        if (!this.s) {
            kk0.b("initializeModifier called on unattached node");
        }
        n01 n01Var = this.t;
        if ((this.h & 4) != 0 && !z) {
            to1.O(this, 2).Y0();
        }
        if ((this.h & 2) != 0) {
            d32 d32Var = (d32) to1.Q(this).J.f;
            d32Var.getClass();
            if (d32Var.t) {
                s61 s61Var = this.m;
                s61Var.getClass();
                ((wq0) s61Var).t1(this);
                ob1 ob1Var = s61Var.Q;
                if (ob1Var != null) {
                    ((ef0) ob1Var).c();
                }
            }
            if (!z) {
                to1.O(this, 2).Y0();
                to1.Q(this).E();
            }
        }
        if (n01Var instanceof jt0) {
            ((jt0) n01Var).a.k = to1.Q(this);
        }
        if ((this.h & 8) != 0) {
            ((b5) to1.R(this)).A();
        }
    }

    @Override // defpackage.ih1
    public final void H(xg1 xg1Var, yg1 yg1Var, long j) {
        this.t.getClass();
        throw new ClassCastException();
    }

    @Override // defpackage.v30
    public final void M(fr0 fr0Var) {
        n01 n01Var = this.t;
        n01Var.getClass();
        fr0Var.a();
    }

    @Override // defpackage.uq0
    public final int Q(ox0 ox0Var, xy0 xy0Var, int i) {
        n01 n01Var = this.t;
        n01Var.getClass();
        return ((sq0) n01Var).e(new zm0(ox0Var, ox0Var.getLayoutDirection()), new ny(xy0Var, gz0.f, hz0.f, (byte) 1), eu.b(0, i, 7)).e();
    }

    @Override // defpackage.d90
    public final void U(s90 s90Var) {
        n01 n01Var = this.t;
        kk0.b("onFocusEvent called on wrong node");
        n01Var.getClass();
        throw new ClassCastException();
    }

    @Override // defpackage.ih1
    public final boolean X() {
        this.t.getClass();
        throw new ClassCastException();
    }

    @Override // defpackage.pk
    public final yz b() {
        return to1.Q(this).C;
    }

    @Override // defpackage.pk
    public final long d() {
        return wa2.G(to1.O(this, 128).h);
    }

    @Override // defpackage.uq0
    public final dz0 e(ez0 ez0Var, xy0 xy0Var, long j) {
        n01 n01Var = this.t;
        n01Var.getClass();
        return ((sq0) n01Var).e(ez0Var, xy0Var, j);
    }

    @Override // defpackage.ru1
    public final void e0(bv1 bv1Var) {
        n01 n01Var = this.t;
        n01Var.getClass();
        me meVar = (me) n01Var;
        pu1 pu1Var = new pu1();
        pu1Var.h = meVar.a;
        meVar.b.k(pu1Var);
        bv1Var.getClass();
        pu1 pu1Var2 = (pu1) bv1Var;
        x21 x21Var = pu1Var2.f;
        if (pu1Var.h) {
            pu1Var2.h = true;
        }
        if (pu1Var.i) {
            pu1Var2.i = true;
        }
        x21 x21Var2 = pu1Var.f;
        Object[] objArr = x21Var2.b;
        Object[] objArr2 = x21Var2.c;
        long[] jArr = x21Var2.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        int i4 = (i << 3) + i3;
                        Object obj = objArr[i4];
                        Object obj2 = objArr2[i4];
                        av1 av1Var = (av1) obj;
                        if (!x21Var.b(av1Var)) {
                            x21Var.n(av1Var, obj2);
                        } else if (obj2 instanceof t0) {
                            Object objG = x21Var.g(av1Var);
                            objG.getClass();
                            t0 t0Var = (t0) objG;
                            String str = t0Var.a;
                            if (str == null) {
                                str = ((t0) obj2).a;
                            }
                            wd0 wd0Var = t0Var.b;
                            if (wd0Var == null) {
                                wd0Var = ((t0) obj2).b;
                            }
                            x21Var.n(av1Var, new t0(str, wd0Var));
                        }
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return;
                }
            }
            if (i == length) {
                return;
            } else {
                i++;
            }
        }
    }

    @Override // defpackage.uq0
    public final int f(ox0 ox0Var, xy0 xy0Var, int i) {
        n01 n01Var = this.t;
        n01Var.getClass();
        return ((sq0) n01Var).e(new zm0(ox0Var, ox0Var.getLayoutDirection()), new ny(xy0Var, gz0.g, hz0.f, (byte) 1), eu.b(0, i, 7)).e();
    }

    @Override // defpackage.ih1
    public final void f0() {
        this.t.getClass();
        throw new ClassCastException();
    }

    @Override // defpackage.pk
    public final mq0 getLayoutDirection() {
        return to1.Q(this).D;
    }

    @Override // defpackage.r01
    public final o3 j() {
        return o3.P;
    }

    @Override // defpackage.kd1
    public final Object j0(Object obj) {
        n01 n01Var = this.t;
        n01Var.getClass();
        return (ya) n01Var;
    }

    @Override // defpackage.v30
    public final void k0() {
        d91.B(this);
    }

    @Override // defpackage.ih1
    public final boolean l0() {
        this.t.getClass();
        throw new ClassCastException();
    }

    @Override // defpackage.uq0
    public final int n(ox0 ox0Var, xy0 xy0Var, int i) {
        n01 n01Var = this.t;
        n01Var.getClass();
        return ((sq0) n01Var).e(new zm0(ox0Var, ox0Var.getLayoutDirection()), new ny(xy0Var, gz0.g, hz0.g, (byte) 1), eu.b(i, 0, 13)).c();
    }

    public final String toString() {
        return this.t.toString();
    }

    @Override // defpackage.qe0
    public final void u(s61 s61Var) {
        this.t.getClass();
        throw new ClassCastException();
    }

    @Override // defpackage.o01
    public final void w0() {
        E0(true);
    }

    @Override // defpackage.o01
    public final void x0() {
        if (!this.s) {
            kk0.b("unInitializeModifier called on unattached node");
        }
        if ((this.h & 8) != 0) {
            ((b5) to1.R(this)).A();
        }
    }

    @Override // defpackage.qb1
    public final boolean z() {
        return this.s;
    }

    @Override // defpackage.nz
    public final void a() {
    }

    @Override // defpackage.jq0, defpackage.fz0
    public final void c(long j) {
    }

    @Override // defpackage.jq0
    public final void o(lq0 lq0Var) {
    }
}
