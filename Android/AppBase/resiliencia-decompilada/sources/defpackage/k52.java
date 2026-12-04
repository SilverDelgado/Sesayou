package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class k52 {
    public final xb a;
    public final long b;
    public final w62 c;
    public final z71 d;
    public final c72 e;
    public long f;
    public final xb g;
    public final i62 h;
    public final x62 i;

    public k52(i62 i62Var, z71 z71Var, x62 x62Var, c72 c72Var) {
        xb xbVar = i62Var.a;
        long j = i62Var.b;
        w62 w62Var = x62Var != null ? x62Var.a : null;
        this.a = xbVar;
        this.b = j;
        this.c = w62Var;
        this.d = z71Var;
        this.e = c72Var;
        this.f = j;
        this.g = xbVar;
        this.h = i62Var;
        this.i = x62Var;
    }

    public final List a(kd0 kd0Var) {
        if (!d72.c(this.f)) {
            return d91.D(new pp("", 0), new cw1(d72.f(this.f), d72.f(this.f)));
        }
        r40 r40Var = (r40) kd0Var.k(this);
        if (r40Var != null) {
            return d91.C(r40Var);
        }
        return null;
    }

    public final Integer b() {
        w62 w62Var = this.c;
        if (w62Var == null) {
            return null;
        }
        p11 p11Var = w62Var.b;
        int iE = d72.e(this.f);
        z71 z71Var = this.d;
        return Integer.valueOf(z71Var.n(p11Var.c(p11Var.d(z71Var.r(iE)), true)));
    }

    public final Integer c() {
        w62 w62Var = this.c;
        if (w62Var == null) {
            return null;
        }
        int iF = d72.f(this.f);
        z71 z71Var = this.d;
        return Integer.valueOf(z71Var.n(w62Var.f(w62Var.b.d(z71Var.r(iF)))));
    }

    public final Integer d() {
        int length;
        w62 w62Var = this.c;
        if (w62Var == null) {
            return null;
        }
        int iR = r();
        while (true) {
            xb xbVar = this.a;
            if (iR < xbVar.g.length()) {
                int length2 = this.g.g.length() - 1;
                if (iR <= length2) {
                    length2 = iR;
                }
                long jI = w62Var.i(length2);
                int i = d72.c;
                int i2 = (int) (jI & 4294967295L);
                if (i2 > iR) {
                    length = this.d.n(i2);
                    break;
                }
                iR++;
            } else {
                length = xbVar.g.length();
                break;
            }
        }
        return Integer.valueOf(length);
    }

    public final Integer e() {
        int iN;
        w62 w62Var = this.c;
        if (w62Var == null) {
            return null;
        }
        for (int iR = r(); iR > 0; iR--) {
            int length = this.g.g.length() - 1;
            if (iR <= length) {
                length = iR;
            }
            long jI = w62Var.i(length);
            int i = d72.c;
            int i2 = (int) (jI >> 32);
            if (i2 < iR) {
                iN = this.d.n(i2);
                return Integer.valueOf(iN);
            }
        }
        iN = 0;
        return Integer.valueOf(iN);
    }

    public final boolean f() {
        w62 w62Var = this.c;
        return (w62Var != null ? w62Var.g(r()) : null) != gn1.g;
    }

    public final int g(w62 w62Var, int i) {
        int iR = r();
        c72 c72Var = this.e;
        if (c72Var.a == null) {
            c72Var.a = Float.valueOf(w62Var.c(iR).a);
        }
        p11 p11Var = w62Var.b;
        int iD = p11Var.d(iR) + i;
        if (iD < 0) {
            return 0;
        }
        if (iD >= p11Var.f) {
            return this.g.g.length();
        }
        float fB = p11Var.b(iD) - 1.0f;
        Float f = c72Var.a;
        f.getClass();
        float fFloatValue = f.floatValue();
        if ((f() && fFloatValue >= w62Var.e(iD)) || (!f() && fFloatValue <= w62Var.d(iD))) {
            return p11Var.c(iD, true);
        }
        return this.d.n(p11Var.g((((long) Float.floatToRawIntBits(fB)) & 4294967295L) | (Float.floatToRawIntBits(f.floatValue()) << 32)));
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0013  */
    public final int h(x62 x62Var, int i) {
        rl1 rl1VarM;
        lq0 lq0Var = x62Var.b;
        w62 w62Var = x62Var.a;
        if (lq0Var == null) {
            rl1VarM = rl1.e;
        } else {
            lq0 lq0Var2 = x62Var.c;
            rl1VarM = lq0Var2 != null ? lq0Var2.M(lq0Var, true) : null;
            if (rl1VarM == null) {
                rl1VarM = rl1.e;
            }
        }
        long j = this.h.b;
        int i2 = d72.c;
        z71 z71Var = this.d;
        rl1 rl1VarC = w62Var.c(z71Var.r((int) (j & 4294967295L)));
        float f = rl1VarC.a;
        return z71Var.n(w62Var.b.g((((long) Float.floatToRawIntBits((Float.intBitsToFloat((int) (rl1VarM.c() & 4294967295L)) * i) + rl1VarC.b)) & 4294967295L) | (Float.floatToRawIntBits(f) << 32)));
    }

    public final void i() {
        c72 c72Var = this.e;
        c72Var.a = null;
        xb xbVar = this.g;
        if (xbVar.g.length() > 0) {
            if (f()) {
                k();
                return;
            }
            c72Var.a = null;
            if (xbVar.g.length() > 0) {
                String str = xbVar.g;
                long j = this.f;
                int i = d72.c;
                int iH = rc1.h(str, (int) (j & 4294967295L));
                if (iH != -1) {
                    q(iH, iH);
                }
            }
        }
    }

    public final void j() {
        this.e.a = null;
        xb xbVar = this.g;
        String str = xbVar.g;
        String str2 = xbVar.g;
        if (str.length() > 0) {
            int iF = ec1.f(d72.e(this.f), str2);
            if (iF == d72.e(this.f) && iF != str2.length()) {
                iF = ec1.f(iF + 1, str2);
            }
            q(iF, iF);
        }
    }

    public final void k() {
        this.e.a = null;
        xb xbVar = this.g;
        if (xbVar.g.length() > 0) {
            String str = xbVar.g;
            long j = this.f;
            int i = d72.c;
            int i2 = rc1.i(str, (int) (j & 4294967295L));
            if (i2 != -1) {
                q(i2, i2);
            }
        }
    }

    public final void l() {
        this.e.a = null;
        xb xbVar = this.g;
        String str = xbVar.g;
        String str2 = xbVar.g;
        if (str.length() > 0) {
            int iG = ec1.g(d72.f(this.f), str2);
            if (iG == d72.f(this.f) && iG != 0) {
                iG = ec1.g(iG - 1, str2);
            }
            q(iG, iG);
        }
    }

    public final void m() {
        c72 c72Var = this.e;
        c72Var.a = null;
        xb xbVar = this.g;
        if (xbVar.g.length() > 0) {
            if (!f()) {
                k();
                return;
            }
            c72Var.a = null;
            if (xbVar.g.length() > 0) {
                String str = xbVar.g;
                long j = this.f;
                int i = d72.c;
                int iH = rc1.h(str, (int) (j & 4294967295L));
                if (iH != -1) {
                    q(iH, iH);
                }
            }
        }
    }

    public final void n() {
        Integer numB;
        this.e.a = null;
        if (this.g.g.length() <= 0 || (numB = b()) == null) {
            return;
        }
        int iIntValue = numB.intValue();
        q(iIntValue, iIntValue);
    }

    public final void o() {
        Integer numC;
        this.e.a = null;
        if (this.g.g.length() <= 0 || (numC = c()) == null) {
            return;
        }
        int iIntValue = numC.intValue();
        q(iIntValue, iIntValue);
    }

    public final void p() {
        if (this.g.g.length() > 0) {
            int i = d72.c;
            this.f = qa1.c((int) (this.b >> 32), (int) (this.f & 4294967295L));
        }
    }

    public final void q(int i, int i2) {
        this.f = qa1.c(i, i2);
    }

    public final int r() {
        long j = this.f;
        int i = d72.c;
        return this.d.r((int) (j & 4294967295L));
    }
}
