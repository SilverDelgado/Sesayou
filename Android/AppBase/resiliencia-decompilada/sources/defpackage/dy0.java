package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class dy0 implements gi1 {
    public final p1 f;
    public fm0 g;
    public mq0 h;
    public fm0 i;
    public xl0 j;

    public dy0(p1 p1Var) {
        this.f = p1Var;
    }

    @Override // defpackage.gi1
    public final long a(bm0 bm0Var, long j, mq0 mq0Var, long j2) {
        xl0 xl0Var = this.j;
        if (xl0Var != null) {
            fm0 fm0Var = this.g;
            if ((fm0Var == null ? false : fm0.a(fm0Var.a, j)) && this.h == mq0Var) {
                fm0 fm0Var2 = this.i;
                if (fm0Var2 != null ? fm0.a(fm0Var2.a, j2) : false) {
                    return xl0Var.a;
                }
            }
        }
        long jA = this.f.a(bm0Var, j, mq0Var, j2);
        this.g = new fm0(j);
        this.h = mq0Var;
        this.i = new fm0(j2);
        this.j = new xl0(jA);
        return jA;
    }
}
