package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class mx0 extends fq0 implements zc0 {
    public final /* synthetic */ ox0 g;
    public final /* synthetic */ long h;
    public final /* synthetic */ long i;
    public final /* synthetic */ rf1 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mx0(ox0 ox0Var, long j, long j2, rf1 rf1Var) {
        super(0);
        this.g = ox0Var;
        this.h = j;
        this.i = j2;
        this.j = rf1Var;
    }

    @Override // defpackage.zc0
    public final Object a() {
        ox0 ox0Var = this.g;
        ox0Var.C0().f = false;
        ox0Var.C0().g = this.h;
        ox0Var.C0().h = this.i;
        kd0 kd0VarD = this.j.f.d();
        if (kd0VarD != null) {
            kd0VarD.k(ox0Var.C0());
        }
        return nc2.a;
    }
}
