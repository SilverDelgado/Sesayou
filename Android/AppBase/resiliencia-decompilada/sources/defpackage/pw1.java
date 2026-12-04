package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class pw1 implements t10 {
    public final rw1 f;
    public final long g;
    public final Object h;
    public final zl i;

    public pw1(rw1 rw1Var, long j, Object obj, zl zlVar) {
        this.f = rw1Var;
        this.g = j;
        this.h = obj;
        this.i = zlVar;
    }

    @Override // defpackage.t10
    public final void a() {
        rw1 rw1Var = this.f;
        synchronized (rw1Var) {
            if (this.g < rw1Var.m()) {
                return;
            }
            Object[] objArr = rw1Var.m;
            objArr.getClass();
            long j = this.g;
            if (objArr[((int) j) & (objArr.length - 1)] != this) {
                return;
            }
            qk.R(objArr, j, qk.w);
            rw1Var.h();
        }
    }
}
