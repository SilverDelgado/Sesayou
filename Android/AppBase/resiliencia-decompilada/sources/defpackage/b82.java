package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class b82 {
    public final int a;
    public final ig b;
    public final h c;
    public b82 d;
    public long e;
    public long f;
    public long g = Long.MIN_VALUE;
    public final /* synthetic */ c82 h;

    public b82(c82 c82Var, int i, ig igVar, h hVar) {
        this.h = c82Var;
        this.a = i;
        this.b = igVar;
        this.c = hVar;
    }

    public final void a(long j, long j2, long j3, long j4, float[] fArr) {
        gm1 gm1Var;
        gm1 gm1Var2;
        long j5 = this.h.f;
        ig igVar = this.b;
        s61 s61VarO = to1.O(igVar, 2);
        dr0 dr0VarQ = to1.Q(igVar);
        boolean zI = dr0VarQ.I();
        o61 o61Var = dr0VarQ.J;
        if (zI) {
            if (((s61) o61Var.e) != s61VarO) {
                long jFloatToRawIntBits = (((long) Float.floatToRawIntBits((int) (j & 4294967295L))) & 4294967295L) | (Float.floatToRawIntBits((int) (j >> 32)) << 32);
                long j6 = s61VarO.h;
                s61 s61Var = (s61) o61Var.e;
                s61Var.getClass();
                long jP = d91.P(s61Var.H(s61VarO, jFloatToRawIntBits));
                gm1Var = new gm1(jP, (4294967295L & ((long) (((int) (jP & 4294967295L)) + ((int) (j6 & 4294967295L))))) | (((long) (((int) (jP >> 32)) + ((int) (j6 >> 32)))) << 32), j3, j4, j5, fArr, igVar);
            } else {
                gm1Var = new gm1(j, j2, j3, j4, j5, fArr, igVar);
            }
            gm1Var2 = gm1Var;
        } else {
            gm1Var2 = null;
        }
        if (gm1Var2 == null) {
            return;
        }
        this.c.k(gm1Var2);
    }

    public final void b() {
        c82 c82Var = this.h;
        d21 d21Var = c82Var.a;
        int i = this.a;
        b82 b82Var = (b82) d21Var.g(i);
        if (b82Var != null) {
            if (b82Var == this) {
                b82 b82Var2 = this.d;
                this.d = null;
                if (b82Var2 == null) {
                    dr0 dr0VarQ = to1.Q(this.b.f);
                    if (dr0VarQ.l) {
                        ((b5) gr0.a(dr0VarQ)).getRectManager().b.e(dr0VarQ.g, false);
                        return;
                    }
                    return;
                }
                int iD = d21Var.d(i);
                Object[] objArr = d21Var.c;
                Object obj = objArr[iD];
                d21Var.b[iD] = i;
                objArr[iD] = b82Var2;
                return;
            }
            int iD2 = d21Var.d(i);
            Object[] objArr2 = d21Var.c;
            Object obj2 = objArr2[iD2];
            d21Var.b[iD2] = i;
            objArr2[iD2] = b82Var;
            while (true) {
                b82 b82Var3 = b82Var.d;
                if (b82Var3 == null) {
                    break;
                }
                if (b82Var3 == this) {
                    b82Var.d = this.d;
                    this.d = null;
                    return;
                }
                b82Var = b82Var3;
            }
        }
        b82 b82Var4 = c82Var.b;
        if (b82Var4 == this) {
            c82Var.b = b82Var4.d;
            this.d = null;
            return;
        }
        b82 b82Var5 = b82Var4 != null ? b82Var4.d : null;
        while (true) {
            b82 b82Var6 = b82Var4;
            b82Var4 = b82Var5;
            if (b82Var4 == null) {
                return;
            }
            if (b82Var4 == this) {
                if (b82Var6 != null) {
                    b82Var6.d = b82Var4.d;
                }
                this.d = null;
                return;
            }
            b82Var5 = b82Var4.d;
        }
    }
}
