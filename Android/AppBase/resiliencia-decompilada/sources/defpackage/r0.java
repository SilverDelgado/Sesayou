package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class r0 {
    public s0[] f;
    public int g;
    public int h;
    public n12 i;

    public final s0 a() {
        s0 s0VarB;
        n12 n12Var;
        synchronized (this) {
            try {
                s0[] s0VarArrD = this.f;
                if (s0VarArrD == null) {
                    s0VarArrD = d();
                    this.f = s0VarArrD;
                } else if (this.g >= s0VarArrD.length) {
                    Object[] objArrCopyOf = Arrays.copyOf(s0VarArrD, s0VarArrD.length * 2);
                    this.f = (s0[]) objArrCopyOf;
                    s0VarArrD = (s0[]) objArrCopyOf;
                }
                int i = this.h;
                do {
                    s0VarB = s0VarArrD[i];
                    if (s0VarB == null) {
                        s0VarB = b();
                        s0VarArrD[i] = s0VarB;
                    }
                    i++;
                    if (i >= s0VarArrD.length) {
                        i = 0;
                    }
                } while (!s0VarB.a(this));
                this.h = i;
                this.g++;
                n12Var = this.i;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (n12Var != null) {
            n12Var.v(1);
        }
        return s0VarB;
    }

    public s0 b() {
        sw1 sw1Var = new sw1();
        sw1Var.a = -1L;
        return sw1Var;
    }

    public s0[] d() {
        return new sw1[2];
    }

    public final void e(s0 s0Var) {
        n12 n12Var;
        int i;
        gv[] gvVarArrB;
        synchronized (this) {
            try {
                int i2 = this.g - 1;
                this.g = i2;
                n12Var = this.i;
                if (i2 == 0) {
                    this.h = 0;
                }
                s0Var.getClass();
                gvVarArrB = s0Var.b(this);
            } catch (Throwable th) {
                throw th;
            }
        }
        for (gv gvVar : gvVarArrB) {
            if (gvVar != null) {
                gvVar.h(nc2.a);
            }
        }
        if (n12Var != null) {
            n12Var.v(-1);
        }
    }

    public final n12 f() {
        n12 n12Var;
        synchronized (this) {
            n12Var = this.i;
            if (n12Var == null) {
                int i = this.g;
                n12Var = new n12(1, Integer.MAX_VALUE, gk.g);
                n12Var.p(Integer.valueOf(i));
                this.i = n12Var;
            }
        }
        return n12Var;
    }
}
