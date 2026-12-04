package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class fx1 {
    static {
        qk.S(0.0f, 0.0f, null, 7);
    }

    public static final wz1 a(long j, lz1 lz1Var, he0 he0Var) {
        boolean zF = he0Var.f(vo.e(j));
        Object objL = he0Var.L();
        if (zF || objL == fs.a) {
            va2 va2Var = new va2(u4.q, new u3(vo.e(j), (byte) 7));
            he0Var.g0(va2Var);
            objL = va2Var;
        }
        return na.a(new vo(j), (va2) objL, lz1Var, "ColorAnimation", he0Var, 0);
    }
}
