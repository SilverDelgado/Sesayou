package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class zj0 extends m22 implements od0 {
    public /* synthetic */ float j;

    @Override // defpackage.od0
    public final Object g(Object obj, Object obj2) {
        return ((zj0) p((gv) obj2, Float.valueOf(((Number) obj).floatValue()))).s(nc2.a);
    }

    @Override // defpackage.vg
    public final gv p(gv gvVar, Object obj) {
        zj0 zj0Var = new zj0(2, gvVar);
        zj0Var.j = ((Number) obj).floatValue();
        return zj0Var;
    }

    @Override // defpackage.vg
    public final Object s(Object obj) {
        oa1.s(obj);
        return Boolean.valueOf(this.j > 0.0f);
    }
}
