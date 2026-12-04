package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class nb implements wz1 {
    public final va2 f;
    public final jd1 g;
    public sb h;
    public long i;
    public long j;
    public boolean k;

    public nb(va2 va2Var, Object obj, sb sbVar, long j, long j2, boolean z) {
        sb sbVarO;
        this.f = va2Var;
        this.g = u71.m(obj);
        if (sbVar != null) {
            sbVarO = tm0.o(sbVar);
        } else {
            sbVarO = (sb) va2Var.a.k(obj);
            sbVarO.d();
        }
        this.h = sbVarO;
        this.i = j;
        this.j = j2;
        this.k = z;
    }

    @Override // defpackage.wz1
    public final Object getValue() {
        return this.g.getValue();
    }

    public final String toString() {
        return "AnimationState(value=" + this.g.getValue() + ", velocity=" + this.f.b.k(this.h) + ", isRunning=" + this.k + ", lastFrameTimeNanos=" + this.i + ", finishedTimeNanos=" + this.j + ')';
    }

    public /* synthetic */ nb(va2 va2Var, Object obj, sb sbVar, int i) {
        this(va2Var, obj, (i & 4) != 0 ? null : sbVar, Long.MIN_VALUE, Long.MIN_VALUE, false);
    }
}
