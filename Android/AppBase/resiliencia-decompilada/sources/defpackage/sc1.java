package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class sc1 {
    public String a;
    public k72 b;
    public aa0 c;
    public int d;
    public boolean e;
    public int f;
    public int g;
    public yz i;
    public v7 j;
    public boolean k;
    public h01 m;
    public qc1 n;
    public mq0 o;
    public long s;
    public long h = ok0.a;
    public long l = 0;
    public long p = eu.h(0, 0, 0, 0);
    public int q = -1;
    public int r = -1;

    public sc1(String str, k72 k72Var, aa0 aa0Var, int i, boolean z, int i2, int i3) {
        this.a = str;
        this.b = k72Var;
        this.c = aa0Var;
        this.d = i;
        this.e = z;
        this.f = i2;
        this.g = i3;
    }

    public static long f(sc1 sc1Var, long j, mq0 mq0Var) {
        int i;
        k72 k72Var = sc1Var.b;
        h01 h01Var = sc1Var.m;
        yz yzVar = sc1Var.i;
        yzVar.getClass();
        h01 h01VarN = sm.n(h01Var, mq0Var, k72Var, yzVar, sc1Var.c);
        sc1Var.m = h01VarN;
        int i2 = sc1Var.g;
        b00 b00Var = h01VarN.c;
        k72 k72Var2 = h01VarN.e;
        float f = h01VarN.g;
        float fB = h01VarN.f;
        if (Float.isNaN(f) || Float.isNaN(fB)) {
            float fB2 = rc1.a(i01.a, k72Var2, eu.b(0, 0, 15), b00Var, h01VarN.d, 1, 96).b();
            fB = rc1.a(i01.b, k72Var2, eu.b(0, 0, 15), b00Var, h01VarN.d, 2, 96).b() - fB2;
            h01VarN.g = fB2;
            h01VarN.f = fB;
            f = fB2;
        }
        if (i2 != 1) {
            int iRound = Math.round((fB * (i2 - 1)) + f);
            i = iRound >= 0 ? iRound : 0;
            int iG = du.g(j);
            if (i > iG) {
                i = iG;
            }
        } else {
            i = du.i(j);
        }
        return eu.a(du.j(j), du.h(j), i, du.g(j));
    }

    public final int a(int i, mq0 mq0Var) {
        int i2 = this.q;
        int i3 = this.r;
        if (i == i2 && i2 != -1) {
            return i3;
        }
        long jA = eu.a(0, i, 0, Integer.MAX_VALUE);
        if (this.g > 1) {
            jA = f(this, jA, mq0Var);
        }
        qc1 qc1VarE = e(mq0Var);
        long jT = vy0.t(jA, this.e, this.d, qc1VarE.c());
        boolean z = this.e;
        int i4 = this.d;
        int i5 = this.f;
        int iD = ab1.d(new v7((z7) qc1VarE, ((z || !(i4 == 2 || i4 == 4 || i4 == 5)) && i5 >= 1) ? i5 : 1, i4, jT).b());
        int i6 = du.i(jA);
        if (iD < i6) {
            iD = i6;
        }
        this.q = i;
        this.r = iD;
        return iD;
    }

    public final boolean b(long j, mq0 mq0Var) {
        qc1 qc1Var;
        this.s = (this.s << 2) | 3;
        boolean z = true;
        long jF = this.g > 1 ? f(this, j, mq0Var) : j;
        v7 v7Var = this.j;
        boolean z2 = false;
        if (v7Var != null && (qc1Var = this.n) != null && !qc1Var.b() && mq0Var == this.o && (du.b(jF, this.p) || (du.h(jF) == du.h(this.p) && du.j(jF) == du.j(this.p) && du.g(jF) >= v7Var.b() && !v7Var.d.d))) {
            if (!du.b(jF, this.p)) {
                v7 v7Var2 = this.j;
                v7Var2.getClass();
                long jD = eu.d(jF, (((long) ab1.d(Math.min(v7Var2.a.i.c(), v7Var2.d()))) << 32) | (((long) ab1.d(v7Var2.b())) & 4294967295L));
                this.l = jD;
                if (this.d == 3 || (((int) (jD >> 32)) >= v7Var2.d() && ((int) (4294967295L & jD)) >= v7Var2.b())) {
                    z = false;
                }
                this.k = z;
                this.p = jF;
            }
            return false;
        }
        qc1 qc1VarE = e(mq0Var);
        long jT = vy0.t(jF, this.e, this.d, qc1VarE.c());
        boolean z3 = this.e;
        int i = this.d;
        int i2 = this.f;
        v7 v7Var3 = new v7((z7) qc1VarE, ((z3 || !(i == 2 || i == 4 || i == 5)) && i2 >= 1) ? i2 : 1, i, jT);
        this.p = jF;
        long jD2 = eu.d(jF, (((long) ab1.d(v7Var3.b())) & 4294967295L) | (((long) ab1.d(v7Var3.d())) << 32));
        this.l = jD2;
        if (this.d != 3 && (((int) (jD2 >> 32)) < v7Var3.d() || ((int) (jD2 & 4294967295L)) < v7Var3.b())) {
            z2 = true;
        }
        this.k = z2;
        this.j = v7Var3;
        return true;
    }

    public final void c() {
        this.j = null;
        this.n = null;
        this.o = null;
        this.q = -1;
        this.r = -1;
        this.p = eu.h(0, 0, 0, 0);
        this.l = 0L;
        this.k = false;
    }

    public final void d(yz yzVar) {
        long jA;
        yz yzVar2 = this.i;
        if (yzVar != null) {
            int i = ok0.b;
            jA = ok0.a(yzVar.b(), yzVar.l());
        } else {
            jA = ok0.a;
        }
        if (yzVar2 == null) {
            this.i = yzVar;
            this.h = jA;
        } else if (yzVar == null || this.h != jA) {
            this.i = yzVar;
            this.h = jA;
            this.s = (this.s << 2) | 1;
            c();
        }
    }

    public final qc1 e(mq0 mq0Var) {
        qc1 z7Var = this.n;
        if (z7Var == null || mq0Var != this.o || z7Var.b()) {
            this.o = mq0Var;
            String str = this.a;
            k72 k72VarP = ra1.p(this.b, mq0Var);
            yz yzVar = this.i;
            yzVar.getClass();
            aa0 aa0Var = this.c;
            t50 t50Var = t50.f;
            z7Var = new z7(str, k72VarP, t50Var, t50Var, aa0Var, yzVar);
        }
        this.n = z7Var;
        return z7Var;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ParagraphLayoutCache(paragraph=");
        sb.append(this.j != null ? "<paragraph>" : "null");
        sb.append(", lastDensity=");
        sb.append((Object) ok0.b(this.h));
        sb.append(", history=");
        sb.append(this.s);
        sb.append(", constraints=$)");
        return sb.toString();
    }
}
