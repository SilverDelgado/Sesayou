package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class il1 extends m22 implements od0 {
    public final /* synthetic */ byte j;
    public /* synthetic */ Object k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ il1(int i, gv gvVar, byte b) {
        super(i, gvVar);
        this.j = b;
    }

    @Override // defpackage.od0
    public final Object g(Object obj, Object obj2) {
        byte b = this.j;
        nc2 nc2Var = nc2.a;
        switch (b) {
            case 0:
                return ((il1) p((gv) obj2, (hl1) obj)).s(nc2Var);
            default:
                return ((il1) p((gv) obj2, (tw1) obj)).s(nc2Var);
        }
    }

    @Override // defpackage.vg
    public final gv p(gv gvVar, Object obj) {
        switch (this.j) {
            case 0:
                il1 il1Var = new il1(2, gvVar, (byte) 0);
                il1Var.k = obj;
                return il1Var;
            default:
                il1 il1Var2 = new il1(2, gvVar, (byte) 1);
                il1Var2.k = obj;
                return il1Var2;
        }
    }

    @Override // defpackage.vg
    public final Object s(Object obj) {
        switch (this.j) {
            case 0:
                oa1.s(obj);
                return Boolean.valueOf(((hl1) this.k) == hl1.f);
            default:
                oa1.s(obj);
                return Boolean.valueOf(((tw1) this.k) != tw1.f);
        }
    }
}
