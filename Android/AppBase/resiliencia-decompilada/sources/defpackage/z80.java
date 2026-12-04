package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class z80 extends m22 implements od0 {
    public /* synthetic */ int j;

    @Override // defpackage.od0
    public final Object g(Object obj, Object obj2) {
        return ((z80) p((gv) obj2, Integer.valueOf(((Number) obj).intValue()))).s(nc2.a);
    }

    @Override // defpackage.vg
    public final gv p(gv gvVar, Object obj) {
        z80 z80Var = new z80(2, gvVar);
        z80Var.j = ((Number) obj).intValue();
        return z80Var;
    }

    @Override // defpackage.vg
    public final Object s(Object obj) {
        oa1.s(obj);
        return Boolean.valueOf(this.j > 0);
    }
}
