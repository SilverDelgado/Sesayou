package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class ux implements jb {
    public final a4 a;
    public final va2 b;
    public final Object c;
    public final sb d;
    public final sb e;
    public final sb f;
    public final Object g;
    public final long h;

    public ux(vx vxVar, va2 va2Var, Object obj, sb sbVar) {
        a4 a4Var = new a4(vxVar.a);
        this.a = a4Var;
        this.b = va2Var;
        this.c = obj;
        sb sbVar2 = (sb) va2Var.a.k(obj);
        this.d = sbVar2;
        this.e = tm0.o(sbVar);
        kd0 kd0Var = va2Var.b;
        sb sbVarC = (sb) a4Var.i;
        if (sbVarC == null) {
            sbVarC = sbVar2.c();
            a4Var.i = sbVarC;
        }
        int iB = sbVarC.b();
        int i = 0;
        while (true) {
            sb sbVar3 = (sb) a4Var.i;
            if (i >= iB) {
                if (sbVar3 == null) {
                    sm.L("targetVector");
                    throw null;
                }
                this.g = kd0Var.k(sbVar3);
                a4 a4Var2 = this.a;
                sb sbVar4 = this.d;
                sb sbVarC2 = (sb) a4Var2.h;
                if (sbVarC2 == null) {
                    sbVarC2 = sbVar4.c();
                    a4Var2.h = sbVarC2;
                }
                int iB2 = sbVarC2.b();
                long jMax = 0;
                for (int i2 = 0; i2 < iB2; i2++) {
                    gh1 gh1Var = (gh1) a4Var2.f;
                    sbVar4.getClass();
                    jMax = Math.max(jMax, ((long) (Math.exp(((e80) gh1Var.g).b(sbVar.a(i2)) / (((double) f80.a) - 1.0d)) * 1000.0d)) * 1000000);
                }
                this.h = jMax;
                sb sbVarO = tm0.o(this.a.v(jMax, this.d, sbVar));
                this.f = sbVarO;
                int iB3 = sbVarO.b();
                for (int i3 = 0; i3 < iB3; i3++) {
                    sb sbVar5 = this.f;
                    float fA = sbVar5.a(i3);
                    this.a.getClass();
                    this.a.getClass();
                    sbVar5.e(i3, za1.l(fA, -0.0f, 0.0f));
                }
                return;
            }
            if (sbVar3 == null) {
                sm.L("targetVector");
                throw null;
            }
            gh1 gh1Var2 = (gh1) a4Var.f;
            float fA2 = sbVar2.a(i);
            float fA3 = sbVar.a(i);
            e80 e80Var = (e80) gh1Var2.g;
            double dB = e80Var.b(fA3);
            double d = f80.a;
            sbVar3.e(i, (Math.signum(fA3) * ((float) (Math.exp((d / (d - 1.0d)) * dB) * ((double) (e80Var.a * e80Var.b))))) + fA2);
            i++;
            a4Var = a4Var;
            iB = iB;
        }
    }

    @Override // defpackage.jb
    public final boolean a() {
        return false;
    }

    @Override // defpackage.jb
    public final Object b(long j) {
        if (g(j)) {
            return this.g;
        }
        kd0 kd0Var = this.b.b;
        a4 a4Var = this.a;
        sb sbVarC = (sb) a4Var.g;
        sb sbVar = this.d;
        if (sbVarC == null) {
            sbVarC = sbVar.c();
            a4Var.g = sbVarC;
        }
        int iB = sbVarC.b();
        int i = 0;
        while (true) {
            sb sbVar2 = (sb) a4Var.g;
            if (i >= iB) {
                if (sbVar2 != null) {
                    return kd0Var.k(sbVar2);
                }
                sm.L("valueVector");
                throw null;
            }
            if (sbVar2 == null) {
                sm.L("valueVector");
                throw null;
            }
            gh1 gh1Var = (gh1) a4Var.f;
            float fA = sbVar.a(i);
            long j2 = j / 1000000;
            d80 d80VarA = ((e80) gh1Var.g).a(this.e.a(i));
            long j3 = d80VarA.c;
            sbVar2.e(i, (Math.signum(d80VarA.a) * d80VarA.b * y6.a(j3 > 0 ? j2 / j3 : 1.0f).a) + fA);
            i++;
        }
    }

    @Override // defpackage.jb
    public final long c() {
        return this.h;
    }

    @Override // defpackage.jb
    public final va2 d() {
        return this.b;
    }

    @Override // defpackage.jb
    public final Object e() {
        return this.g;
    }

    @Override // defpackage.jb
    public final sb f(long j) {
        if (g(j)) {
            return this.f;
        }
        return this.a.v(j, this.d, this.e);
    }
}
