package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class h22 {
    public static final k40 a = new k40(new v31((byte) 11), (byte) 0);

    public static final void a(p01 p01Var, jw1 jw1Var, long j, long j2, float f, uq uqVar, he0 he0Var, int i, int i2) {
        if ((i2 & 2) != 0) {
            jw1Var = sm.j;
        }
        jw1 jw1Var2 = jw1Var;
        float f2 = (i2 & 32) != 0 ? 0.0f : f;
        k40 k40Var = a;
        float f3 = ((h20) he0Var.j(k40Var)).f + 0.0f;
        wi2.d(new sc[]{ku.a.a(new vo(j2)), k40Var.a(new h20(f3))}, tm0.R(421772006, new f22(p01Var, jw1Var2, j, f3, null, f2, uqVar), he0Var), he0Var, 56);
    }

    public static final p01 b(p01 p01Var, jw1 jw1Var, long j, xi xiVar, float f) {
        p01 p01VarC;
        p01 wiVar = m01.a;
        if (f > 0.0f) {
            long j2 = g92.b;
            long j3 = ff0.a;
            p01VarC = yi.C(wiVar, 1.0f, f, j2, jw1Var, false, j3, j3);
        } else {
            p01VarC = wiVar;
        }
        p01 p01VarC2 = p01Var.c(p01VarC);
        if (xiVar != null) {
            wiVar = new wi(xiVar.a, xiVar.b, jw1Var);
        }
        return tm0.l(p5.l(p01VarC2.c(wiVar), j, jw1Var), jw1Var);
    }

    public static final long c(long j, float f, he0 he0Var) {
        ap apVar = (ap) he0Var.j(cp.a);
        boolean zBooleanValue = ((Boolean) he0Var.j(cp.b)).booleanValue();
        long j2 = apVar.p;
        int i = vo.h;
        if (yb2.a(j, j2) && zBooleanValue) {
            return h20.b(f, 0.0f) ? j2 : to1.u(vo.b(((((float) Math.log(f + 1.0f)) * 4.5f) + 2.0f) / 100.0f, apVar.t), j2);
        }
        return j;
    }
}
