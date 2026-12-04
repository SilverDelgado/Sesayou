package defpackage;

import es.uma.seguridad.appbase.modelo.EstadoUi;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class ml1 implements ne {
    public final c21 f = new c21();
    public final q21 g = new q21();
    public final Object h;

    public ml1(Object obj) {
        this.h = obj;
    }

    public final void a(ic2 ic2Var, im1 im1Var) {
        Exception exc;
        c21 c21Var = this.f;
        int i = c21Var.b;
        q21 q21Var = new q21();
        int i2 = 0;
        int i3 = 0;
        while (true) {
            q21 q21Var2 = this.g;
            if (i2 >= i) {
                if (i3 != q21Var2.b) {
                    ks.a("Applier operation size mismatch");
                }
                q21Var2.d();
                c21Var.b = 0;
                ic2Var.g();
                return;
            }
            int i4 = i2 + 1;
            try {
                try {
                    switch (c21Var.c(i2)) {
                        case 0:
                            ic2Var.s();
                            i2 = i4;
                            break;
                        case 1:
                            int i5 = i3 + 1;
                            ic2Var.d(q21Var2.f(i3));
                            i3 = i5;
                            i2 = i4;
                            break;
                        case 2:
                            int i6 = i2 + 2;
                            i2 += 3;
                            ic2Var.j(c21Var.c(i4), c21Var.c(i6));
                            break;
                        case 3:
                            int i7 = i2 + 2;
                            try {
                                int i8 = i2 + 3;
                                try {
                                    i2 += 4;
                                    ic2Var.h(c21Var.c(i4), c21Var.c(i7), c21Var.c(i8));
                                } catch (Exception e) {
                                    exc = e;
                                    i2 = i8;
                                }
                            } catch (Exception e2) {
                                exc = e2;
                                i2 = i7;
                            }
                            break;
                        case 4:
                            ic2Var.a();
                            i2 = i4;
                            break;
                        case 5:
                            i2 += 2;
                            int i9 = i3 + 1;
                            ic2Var.c(c21Var.c(i4), q21Var2.f(i3));
                            i3 = i9;
                            break;
                        case 6:
                            i2 += 2;
                            try {
                                c21Var.c(i4);
                                int i10 = i3 + 1;
                                i3 = i10;
                            } catch (Exception e3) {
                                exc = e3;
                            }
                            break;
                        case 7:
                            int i11 = i3 + 1;
                            Object objF = q21Var2.f(i3);
                            objF.getClass();
                            wa2.f(2, objF);
                            i3 += 2;
                            ic2Var.m((od0) objF, q21Var2.f(i11));
                            i2 = i4;
                            break;
                        case EstadoUi.Error.$stable /* 8 */:
                            Object obj = ic2Var.h;
                            if (obj instanceof nr) {
                                nr nrVar = (nr) obj;
                                if (im1Var.f.j(nrVar)) {
                                    nrVar.b();
                                }
                            }
                            q21Var.a(obj);
                            ic2Var.e();
                            i2 = i4;
                            break;
                        default:
                            i2 = i4;
                            break;
                    }
                } catch (Throwable th) {
                    ic2Var.g();
                    throw th;
                }
            } catch (Exception e4) {
                exc = e4;
                i2 = i4;
            }
            exc = e3;
            throw new pr(q21Var2, q21Var, c21Var, i2 - 1, exc);
        }
    }

    @Override // defpackage.ne
    public final void c(int i, Object obj) {
        c21 c21Var = this.f;
        c21Var.a(5);
        c21Var.a(i);
        this.g.a(obj);
    }

    @Override // defpackage.ne
    public final void d(Object obj) {
        this.f.a(1);
        this.g.a(obj);
    }

    @Override // defpackage.ne
    public final void e() {
        this.f.a(8);
    }

    @Override // defpackage.ne
    public final void f(int i, Object obj) {
        c21 c21Var = this.f;
        c21Var.a(6);
        c21Var.a(i);
        this.g.a(obj);
    }

    @Override // defpackage.ne
    public final void h(int i, int i2, int i3) {
        c21 c21Var = this.f;
        c21Var.a(3);
        c21Var.a(i);
        c21Var.a(i2);
        c21Var.a(i3);
    }

    @Override // defpackage.ne
    public final Object i() {
        return this.h;
    }

    @Override // defpackage.ne
    public final void j(int i, int i2) {
        c21 c21Var = this.f;
        c21Var.a(2);
        c21Var.a(i);
        c21Var.a(i2);
    }

    @Override // defpackage.ne
    public final void m(od0 od0Var, Object obj) {
        this.f.a(7);
        q21 q21Var = this.g;
        q21Var.a(od0Var);
        q21Var.a(obj);
    }

    @Override // defpackage.ne
    public final void s() {
        this.f.a(0);
    }
}
