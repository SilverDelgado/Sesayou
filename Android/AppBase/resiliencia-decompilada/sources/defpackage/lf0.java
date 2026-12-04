package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class lf0 extends id2 {
    public float[] b;
    public final ArrayList c = new ArrayList();
    public boolean d = true;
    public long e = vo.g;
    public List f;
    public boolean g;
    public a8 h;
    public kd0 i;
    public final u3 j;
    public String k;
    public float l;
    public float m;
    public float n;
    public float o;
    public float p;
    public float q;
    public float r;
    public boolean s;

    public lf0() {
        int i = rd2.a;
        this.f = t50.f;
        this.g = true;
        this.j = new u3(this, (byte) 14);
        this.k = "";
        this.o = 1.0f;
        this.p = 1.0f;
        this.s = true;
    }

    @Override // defpackage.id2
    public final void a(w30 w30Var) {
        if (this.s) {
            float[] fArrA = this.b;
            if (fArrA == null) {
                fArrA = wy0.a();
                this.b = fArrA;
            } else {
                wy0.d(fArrA);
            }
            wy0.f(fArrA, this.q + this.m, this.r + this.n);
            float f = this.l;
            if (fArrA.length >= 16) {
                double d = ((double) f) * 0.017453292519943295d;
                float fSin = (float) Math.sin(d);
                float fCos = (float) Math.cos(d);
                float f2 = fArrA[0];
                float f3 = fArrA[4];
                float f4 = (fSin * f3) + (fCos * f2);
                float f5 = -fSin;
                float f6 = (f3 * fCos) + (f2 * f5);
                float f7 = fArrA[1];
                float f8 = fArrA[5];
                float f9 = (fSin * f8) + (fCos * f7);
                float f10 = (f8 * fCos) + (f7 * f5);
                float f11 = fArrA[2];
                float f12 = fArrA[6];
                float f13 = (fSin * f12) + (fCos * f11);
                float f14 = (f12 * fCos) + (f11 * f5);
                float f15 = fArrA[3];
                float f16 = fArrA[7];
                float f17 = (fSin * f16) + (fCos * f15);
                fArrA[0] = f4;
                fArrA[1] = f9;
                fArrA[2] = f13;
                fArrA[3] = f17;
                fArrA[4] = f6;
                fArrA[5] = f10;
                fArrA[6] = f14;
                fArrA[7] = (fCos * f16) + (f5 * f15);
            }
            float f18 = this.o;
            float f19 = this.p;
            if (fArrA.length >= 16) {
                fArrA[0] = fArrA[0] * f18;
                fArrA[1] = fArrA[1] * f18;
                fArrA[2] = fArrA[2] * f18;
                fArrA[3] = fArrA[3] * f18;
                fArrA[4] = fArrA[4] * f19;
                fArrA[5] = fArrA[5] * f19;
                fArrA[6] = fArrA[6] * f19;
                fArrA[7] = fArrA[7] * f19;
                fArrA[8] = fArrA[8] * 1.0f;
                fArrA[9] = fArrA[9] * 1.0f;
                fArrA[10] = fArrA[10] * 1.0f;
                fArrA[11] = fArrA[11] * 1.0f;
            }
            wy0.f(fArrA, -this.m, -this.n);
            this.s = false;
        }
        if (this.g) {
            if (!this.f.isEmpty()) {
                a8 a8VarA = this.h;
                if (a8VarA == null) {
                    a8VarA = c8.a();
                    this.h = a8VarA;
                }
                u71.t(this.f, a8VarA);
            }
            this.g = false;
        }
        ke keVarC = w30Var.C();
        long jQ = keVarC.q();
        keVarC.h().l();
        try {
            ke keVar = (ke) ((p1) keVarC.g).g;
            float[] fArr = this.b;
            if (fArr != null) {
                keVar.h().q(fArr);
            }
            a8 a8Var = this.h;
            if (!this.f.isEmpty() && a8Var != null) {
                keVar.h().s(a8Var);
            }
            ArrayList arrayList = this.c;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ((id2) arrayList.get(i)).a(w30Var);
            }
        } finally {
            hz1.u(keVarC, jQ);
        }
    }

    @Override // defpackage.id2
    public final kd0 b() {
        return this.i;
    }

    @Override // defpackage.id2
    public final void d(u3 u3Var) {
        this.i = u3Var;
    }

    public final void e(int i, id2 id2Var) {
        ArrayList arrayList = this.c;
        if (i < arrayList.size()) {
            arrayList.set(i, id2Var);
        } else {
            arrayList.add(id2Var);
        }
        g(id2Var);
        id2Var.d(this.j);
        c();
    }

    public final void f(long j) {
        if (this.d && j != 16) {
            long j2 = this.e;
            if (j2 == 16) {
                this.e = j;
                return;
            }
            int i = rd2.a;
            if (vo.g(j2) == vo.g(j) && vo.f(j2) == vo.f(j) && vo.d(j2) == vo.d(j)) {
                return;
            }
            this.d = false;
            this.e = vo.g;
        }
    }

    public final void g(id2 id2Var) {
        if (!(id2Var instanceof wd1)) {
            if (id2Var instanceof lf0) {
                lf0 lf0Var = (lf0) id2Var;
                if (lf0Var.d && this.d) {
                    f(lf0Var.e);
                    return;
                } else {
                    this.d = false;
                    this.e = vo.g;
                    return;
                }
            }
            return;
        }
        wd1 wd1Var = (wd1) id2Var;
        ak akVar = wd1Var.b;
        if (this.d && akVar != null) {
            if (akVar instanceof xy1) {
                f(((xy1) akVar).a);
            } else {
                this.d = false;
                this.e = vo.g;
            }
        }
        ak akVar2 = wd1Var.g;
        if (this.d && akVar2 != null) {
            if (akVar2 instanceof xy1) {
                f(((xy1) akVar2).a);
            } else {
                this.d = false;
                this.e = vo.g;
            }
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("VGroup: ");
        sb.append(this.k);
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            id2 id2Var = (id2) arrayList.get(i);
            sb.append("\t");
            sb.append(id2Var.toString());
            sb.append("\n");
        }
        return sb.toString();
    }
}
