package defpackage;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class er0 {
    public final v3 a;
    public boolean c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public v3 h;
    public final /* synthetic */ byte j;
    public boolean b = true;
    public final HashMap i = new HashMap();

    public er0(v3 v3Var, byte b) {
        this.j = b;
        this.a = v3Var;
    }

    public final void a(q3 q3Var, int i, s61 s61Var) {
        float f = i;
        long jFloatToRawIntBits = ((long) Float.floatToRawIntBits(f)) << 32;
        long jFloatToRawIntBits2 = ((long) Float.floatToRawIntBits(f)) & 4294967295L;
        while (true) {
            long jN = jFloatToRawIntBits | jFloatToRawIntBits2;
            do {
                switch (this.j) {
                    case 0:
                        ob1 ob1Var = s61Var.Q;
                        if (ob1Var != null) {
                            ef0 ef0Var = (ef0) ob1Var;
                            float[] fArrB = ef0Var.b();
                            if (!ef0Var.x) {
                                jN = wy0.b(jN, fArrB);
                            }
                        }
                        jN = d91.N(jN, s61Var.E);
                        break;
                    default:
                        qx0 qx0VarP0 = s61Var.P0();
                        qx0VarP0.getClass();
                        long j = qx0VarP0.u;
                        jN = x71.e((((long) Float.floatToRawIntBits((int) (j & 4294967295L))) & 4294967295L) | (((long) Float.floatToRawIntBits((int) (j >> 32))) << 32), jN);
                        break;
                }
                s61Var = s61Var.v;
                s61Var.getClass();
                if (s61Var.equals(this.a.o())) {
                    int iRound = Math.round(q3Var instanceof pg0 ? Float.intBitsToFloat((int) (jN & 4294967295L)) : Float.intBitsToFloat((int) (jN >> 32)));
                    HashMap map = this.i;
                    if (map.containsKey(q3Var)) {
                        int iIntValue = ((Number) qy0.I(q3Var, map)).intValue();
                        pg0 pg0Var = t3.a;
                        iRound = ((Number) q3Var.a.g(Integer.valueOf(iIntValue), Integer.valueOf(iRound))).intValue();
                    }
                    map.put(q3Var, Integer.valueOf(iRound));
                    return;
                }
            } while (!b(s61Var).containsKey(q3Var));
            float fC = c(s61Var, q3Var);
            long jFloatToRawIntBits3 = Float.floatToRawIntBits(fC);
            long jFloatToRawIntBits4 = Float.floatToRawIntBits(fC);
            jFloatToRawIntBits = jFloatToRawIntBits3 << 32;
            jFloatToRawIntBits2 = jFloatToRawIntBits4 & 4294967295L;
        }
    }

    public final Map b(s61 s61Var) {
        switch (this.j) {
            case 0:
                return s61Var.z0().a();
            default:
                qx0 qx0VarP0 = s61Var.P0();
                qx0VarP0.getClass();
                return qx0VarP0.z0().a();
        }
    }

    public final int c(s61 s61Var, q3 q3Var) {
        switch (this.j) {
            case 0:
                return s61Var.f0(q3Var);
            default:
                qx0 qx0VarP0 = s61Var.P0();
                qx0VarP0.getClass();
                return qx0VarP0.f0(q3Var);
        }
    }

    public final boolean d() {
        return this.c || this.e || this.f || this.g;
    }

    public final boolean e() {
        h();
        return this.h != null;
    }

    public final void f() {
        this.b = true;
        v3 v3Var = this.a;
        v3 v3VarP = v3Var.p();
        if (v3VarP == null) {
            return;
        }
        if (this.c) {
            v3VarP.Z();
        } else if (this.e || this.d) {
            v3VarP.requestLayout();
        }
        if (this.f) {
            v3Var.Z();
        }
        if (this.g) {
            v3Var.requestLayout();
        }
        v3VarP.a().f();
    }

    public final void g() {
        HashMap map = this.i;
        map.clear();
        u3 u3Var = new u3(this, (byte) 0);
        v3 v3Var = this.a;
        v3Var.m(u3Var);
        map.putAll(b(v3Var.o()));
        this.b = false;
    }

    public final void h() {
        er0 er0VarA;
        er0 er0VarA2;
        boolean zD = d();
        v3 v3Var = this.a;
        if (!zD) {
            v3 v3VarP = v3Var.p();
            if (v3VarP == null) {
                return;
            }
            v3Var = v3VarP.a().h;
            if (v3Var == null || !v3Var.a().d()) {
                v3 v3Var2 = this.h;
                if (v3Var2 == null || v3Var2.a().d()) {
                    return;
                }
                v3 v3VarP2 = v3Var2.p();
                if (v3VarP2 != null && (er0VarA2 = v3VarP2.a()) != null) {
                    er0VarA2.h();
                }
                v3 v3VarP3 = v3Var2.p();
                v3Var = (v3VarP3 == null || (er0VarA = v3VarP3.a()) == null) ? null : er0VarA.h;
            }
        }
        this.h = v3Var;
    }
}
