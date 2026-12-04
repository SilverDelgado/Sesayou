package defpackage;

import android.view.autofill.AutofillValue;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class ew extends oz implements ru1 {
    public z71 A;
    public a62 B;
    public wi0 C;
    public o90 D;
    public h92 v;
    public i62 w;
    public bu0 x;
    public boolean y;
    public boolean z;

    public static void H0(bu0 bu0Var, String str, boolean z) {
        if (z) {
            r62 r62Var = bu0Var.e;
            rv rvVar = bu0Var.v;
            if (r62Var == null) {
                int length = str.length();
                rvVar.k(new i62(str, qa1.c(length, length), 4));
            } else {
                i62 i62VarN = bu0Var.d.n(d91.D(new uz(), new pp(str, 1)));
                r62Var.a(null, i62VarN);
                rvVar.k(i62VarN);
            }
        }
    }

    @Override // defpackage.ru1
    public final void e0(bv1 bv1Var) {
        boolean z = this.z;
        xb xbVar = this.w.a;
        hp0[] hp0VarArr = zu1.a;
        av1 av1Var = xu1.F;
        hp0[] hp0VarArr2 = zu1.a;
        hp0 hp0Var = hp0VarArr2[18];
        bv1Var.a(av1Var, xbVar);
        xb xbVar2 = this.v.a;
        av1 av1Var2 = xu1.G;
        hp0 hp0Var2 = hp0VarArr2[19];
        bv1Var.a(av1Var2, xbVar2);
        long j = this.w.b;
        av1 av1Var3 = xu1.H;
        hp0 hp0Var3 = hp0VarArr2[20];
        bv1Var.a(av1Var3, new d72(j));
        y5 y5Var = o3.D;
        av1 av1Var4 = xu1.s;
        hp0 hp0Var4 = hp0VarArr2[9];
        bv1Var.a(av1Var4, y5Var);
        w6 w6Var = new w6(AutofillValue.forText(this.w.a));
        av1 av1Var5 = xu1.t;
        hp0 hp0Var5 = hp0VarArr2[10];
        bv1Var.a(av1Var5, w6Var);
        bv1Var.a(ou1.h, new t0(null, new dw(this, (byte) 0)));
        int i = this.C.d;
        if (i == 6) {
            tu.a.getClass();
            z5 z5Var = su.c;
            av1 av1Var6 = xu1.r;
            hp0 hp0Var6 = hp0VarArr2[8];
            bv1Var.a(av1Var6, z5Var);
        } else if (i == 7 || i == 8) {
            tu.a.getClass();
            z5 z5Var2 = su.b;
            av1 av1Var7 = xu1.r;
            hp0 hp0Var7 = hp0VarArr2[8];
            bv1Var.a(av1Var7, z5Var2);
        } else if (i == 4) {
            tu.a.getClass();
            z5 z5Var3 = su.d;
            av1 av1Var8 = xu1.r;
            hp0 hp0Var8 = hp0VarArr2[8];
            bv1Var.a(av1Var8, z5Var3);
        }
        boolean z2 = this.y;
        nc2 nc2Var = nc2.a;
        if (!z2) {
            bv1Var.a(xu1.j, nc2Var);
        }
        if (z) {
            bv1Var.a(xu1.L, nc2Var);
        }
        boolean z3 = this.y;
        av1 av1Var9 = xu1.O;
        hp0 hp0Var9 = hp0VarArr2[28];
        bv1Var.a(av1Var9, Boolean.valueOf(z3));
        zu1.a(bv1Var, new dw(this, (byte) 1));
        if (z3) {
            bv1Var.a(ou1.k, new t0(null, new dw(this, (byte) 2)));
            bv1Var.a(ou1.o, new t0(null, new dw(this, bv1Var)));
        }
        bv1Var.a(ou1.j, new t0(null, new yl(this, (byte) 1)));
        int i2 = this.C.e;
        cw cwVar = new cw(this, (byte) 6);
        bv1Var.a(xu1.I, new vi0(i2));
        bv1Var.a(ou1.p, new t0(null, cwVar));
        bv1Var.a(ou1.b, new t0(null, new cw(this, (byte) 7)));
        bv1Var.a(ou1.c, new t0(null, new cw(this, (byte) 1)));
        if (!d72.c(this.w.b) && !z) {
            bv1Var.a(ou1.q, new t0(null, new cw(this, (byte) 2)));
            if (this.y) {
                bv1Var.a(ou1.r, new t0(null, new cw(this, (byte) 3)));
            }
        }
        if (this.y) {
            bv1Var.a(ou1.s, new t0(null, new cw(this, (byte) 5)));
        }
    }

    @Override // defpackage.ru1
    public final boolean h0() {
        return true;
    }
}
