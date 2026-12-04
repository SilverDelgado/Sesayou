package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class tr0 extends o01 implements kd1 {
    public float t;
    public boolean u;

    @Override // defpackage.kd1
    public final Object j0(Object obj) {
        fp1 fp1Var = obj instanceof fp1 ? (fp1) obj : null;
        if (fp1Var == null) {
            fp1Var = new fp1();
            fp1Var.a = 0.0f;
            fp1Var.b = true;
        }
        fp1Var.a = this.t;
        fp1Var.b = this.u;
        return fp1Var;
    }
}
