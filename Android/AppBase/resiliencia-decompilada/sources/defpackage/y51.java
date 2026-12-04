package defpackage;

import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class y51 extends c31 {
    public final c31 o;
    public boolean p;

    public y51(long j, ay1 ay1Var, kd0 kd0Var, kd0 kd0Var2, c31 c31Var) {
        super(j, ay1Var, kd0Var, kd0Var2);
        this.o = c31Var;
        c31Var.k();
    }

    @Override // defpackage.c31, defpackage.ux1
    public final void c() {
        if (this.c) {
            return;
        }
        super.c();
        if (this.p) {
            return;
        }
        this.p = true;
        this.o.l();
    }

    @Override // defpackage.c31
    public final ec1 w() {
        y51 y51Var;
        c31 c31Var = this.o;
        if (c31Var.m || c31Var.c) {
            return new wx1(this);
        }
        y21 y21Var = this.h;
        long j = this.b;
        HashMap mapM = y21Var != null ? dy1.m(c31Var.g(), this, this.o.d()) : null;
        Object obj = dy1.c;
        synchronized (obj) {
            try {
                dy1.v(this);
                if (y21Var == null || y21Var.d == 0) {
                    y51Var = this;
                    y51Var.a();
                } else {
                    y51Var = this;
                    ec1 ec1VarZ = y51Var.z(this.o.g(), y21Var, mapM, this.o.d());
                    if (!ec1VarZ.equals(xx1.a)) {
                        return ec1VarZ;
                    }
                    y21 y21VarX = y51Var.o.x();
                    if (y21VarX != null) {
                        y21VarX.j(y21Var);
                    } else {
                        y51Var.o.B(y21Var);
                        y51Var.h = null;
                    }
                }
                if (sm.k(y51Var.o.g(), j) < 0) {
                    y51Var.o.v();
                }
                c31 c31Var2 = y51Var.o;
                c31Var2.r(c31Var2.d().b(j).a(y51Var.j));
                y51Var.o.A(j);
                c31 c31Var3 = y51Var.o;
                int i = y51Var.d;
                y51Var.d = -1;
                if (i >= 0) {
                    int[] iArr = c31Var3.k;
                    iArr.getClass();
                    int length = iArr.length;
                    int[] iArrCopyOf = Arrays.copyOf(iArr, length + 1);
                    iArrCopyOf[length] = i;
                    c31Var3.k = iArrCopyOf;
                } else {
                    c31Var3.getClass();
                }
                c31 c31Var4 = y51Var.o;
                ay1 ay1Var = y51Var.j;
                c31Var4.getClass();
                synchronized (obj) {
                    c31Var4.j = c31Var4.j.d(ay1Var);
                    c31 c31Var5 = y51Var.o;
                    int[] iArr2 = y51Var.k;
                    c31Var5.getClass();
                    if (iArr2.length != 0) {
                        int[] iArr3 = c31Var5.k;
                        if (iArr3.length != 0) {
                            int length2 = iArr3.length;
                            int length3 = iArr2.length;
                            int[] iArrCopyOf2 = Arrays.copyOf(iArr3, length2 + length3);
                            System.arraycopy(iArr2, 0, iArrCopyOf2, length2, length3);
                            iArr2 = iArrCopyOf2;
                        }
                        c31Var5.k = iArr2;
                    }
                }
                y51Var.m = true;
                if (!y51Var.p) {
                    y51Var.p = true;
                    y51Var.o.l();
                }
                return xx1.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
