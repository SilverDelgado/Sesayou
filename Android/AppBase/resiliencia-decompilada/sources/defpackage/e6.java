package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e6 implements kd0 {
    public final /* synthetic */ byte f = 0;
    public final /* synthetic */ float g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;

    public /* synthetic */ e6(float f, d7 d7Var, ii iiVar) {
        this.g = f;
        this.h = d7Var;
        this.i = iiVar;
    }

    @Override // defpackage.kd0
    public final Object k(Object obj) {
        byte b = this.f;
        nc2 nc2Var = nc2.a;
        Object obj2 = this.i;
        float f = this.g;
        Object obj3 = this.h;
        switch (b) {
            case 0:
                d7 d7Var = (d7) obj3;
                ii iiVar = (ii) obj2;
                fr0 fr0Var = (fr0) obj;
                fr0Var.a();
                ke keVar = fr0Var.f.g;
                long jQ = keVar.q();
                keVar.h().l();
                try {
                    p1 p1Var = (p1) keVar.g;
                    p1Var.B(f, 0.0f);
                    p1Var.y(45.0f, 0L);
                    w30.K(fr0Var, d7Var, iiVar);
                    return nc2Var;
                } finally {
                    hz1.u(keVar, jQ);
                }
            default:
                yc2 yc2Var = (yc2) obj3;
                kd0 kd0Var = (kd0) obj2;
                long jLongValue = ((Long) obj).longValue();
                long j = yc2Var.b;
                if (j == Long.MIN_VALUE) {
                    yc2Var.b = jLongValue;
                    j = jLongValue;
                }
                float f2 = yc2Var.e;
                ob obVar = new ob(f2);
                ob obVar2 = yc2.f;
                long jB = f == 0.0f ? yc2Var.a.b(new ob(f2), obVar2, yc2Var.c) : vy0.Q((jLongValue - j) / f);
                float f3 = ((ob) yc2Var.a.p(jB, obVar, obVar2, yc2Var.c)).a;
                yc2Var.c = (ob) yc2Var.a.l(jB, obVar, obVar2, yc2Var.c);
                yc2Var.b = jLongValue;
                float f4 = yc2Var.e - f3;
                yc2Var.e = f3;
                kd0Var.k(Float.valueOf(f4));
                return nc2Var;
        }
    }

    public /* synthetic */ e6(yc2 yc2Var, float f, kd0 kd0Var) {
        this.h = yc2Var;
        this.g = f;
        this.i = kd0Var;
    }
}
