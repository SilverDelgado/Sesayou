package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class gs0 {
    public final yp1 a;
    public final s9 b;
    public final x21 c;

    public gs0(yp1 yp1Var, s9 s9Var) {
        this.a = yp1Var;
        this.b = s9Var;
        long[] jArr = ir1.a;
        this.c = new x21();
    }

    public final od0 a(int i, Object obj, Object obj2) {
        x21 x21Var = this.c;
        fs0 fs0Var = (fs0) x21Var.g(obj);
        byte b = 8;
        if (fs0Var != null && fs0Var.c == i && sm.d(fs0Var.b, obj2)) {
            uq uqVar = fs0Var.d;
            if (uqVar != null) {
                return uqVar;
            }
            uq uqVar2 = new uq(818252804, true, new jm(fs0Var.e, fs0Var, b));
            fs0Var.d = uqVar2;
            return uqVar2;
        }
        fs0 fs0Var2 = new fs0(this, i, obj, obj2);
        x21Var.n(obj, fs0Var2);
        uq uqVar3 = fs0Var2.d;
        if (uqVar3 != null) {
            return uqVar3;
        }
        uq uqVar4 = new uq(818252804, true, new jm(this, fs0Var2, b));
        fs0Var2.d = uqVar4;
        return uqVar4;
    }

    public final Object b(Object obj) {
        if (obj != null) {
            fs0 fs0Var = (fs0) this.c.g(obj);
            if (fs0Var != null) {
                return fs0Var.b;
            }
            bt0 bt0Var = (bt0) this.b.a();
            int iB = bt0Var.d.b(obj);
            if (iB != -1) {
                bt0Var.b(iB);
            }
        }
        return null;
    }
}
