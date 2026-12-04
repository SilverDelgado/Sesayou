package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class sr extends m22 implements od0 {
    public boolean j;
    public /* synthetic */ float k;
    public final /* synthetic */ tr l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sr(tr trVar, gv gvVar) {
        super(2, gvVar);
        this.l = trVar;
    }

    @Override // defpackage.od0
    public final Object g(Object obj, Object obj2) {
        return ((sr) p((gv) obj2, Float.valueOf(((Number) obj).floatValue()))).s(nc2.a);
    }

    @Override // defpackage.vg
    public final gv p(gv gvVar, Object obj) {
        sr srVar = new sr(this.l, gvVar);
        srVar.k = ((Number) obj).floatValue();
        return srVar;
    }

    @Override // defpackage.vg
    public final Object s(Object obj) {
        boolean z = this.j;
        if (!z) {
            oa1.s(obj);
            float f = this.k;
            tr trVar = this.l;
            Object objG = trVar.a.d.f.g(ou1.e);
            od0 od0Var = (od0) (objG != null ? objG : null);
            if (od0Var == null) {
                throw hz1.h("Required value was null.");
            }
            x71 x71Var = new x71((((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(f)) & 4294967295L));
            this.j = true;
            obj = od0Var.g(x71Var, this);
            sw swVar = sw.f;
            if (obj == swVar) {
                return swVar;
            }
        } else {
            if (!z) {
                dk.t("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            oa1.s(obj);
        }
        return new Float(Float.intBitsToFloat((int) (((x71) obj).a & 4294967295L)));
    }
}
