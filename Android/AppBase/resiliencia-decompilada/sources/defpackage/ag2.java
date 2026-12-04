package defpackage;

import es.uma.seguridad.appbase.modelo.EstadoUi;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class ag2 extends m22 implements od0 {
    public boolean j;
    public final /* synthetic */ bg2 k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ag2(bg2 bg2Var, gv gvVar) {
        super(2, gvVar);
        this.k = bg2Var;
    }

    @Override // defpackage.od0
    public final Object g(Object obj, Object obj2) {
        return ((ag2) p((gv) obj2, (rw) obj)).s(nc2.a);
    }

    @Override // defpackage.vg
    public final gv p(gv gvVar, Object obj) {
        return new ag2(this.k, gvVar);
    }

    @Override // defpackage.vg
    public final Object s(Object obj) {
        boolean z = this.j;
        gv gvVar = null;
        nc2 nc2Var = nc2.a;
        bg2 bg2Var = this.k;
        if (!z) {
            oa1.s(obj);
            ke keVar = bg2Var.b;
            this.j = true;
            uy uyVar = l10.a;
            Object objG = wi2.G(oy.h, new cy((Object) keVar, gvVar, (byte) 6), this);
            sw swVar = sw.f;
            if (objG != swVar) {
                objG = nc2Var;
            }
            if (objG == swVar) {
                return swVar;
            }
        } else {
            if (!z) {
                dk.t("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            oa1.s(obj);
        }
        zz1 zz1Var = bg2Var.c;
        EstadoUi.Reposo reposo = EstadoUi.Reposo.INSTANCE;
        zz1Var.g(reposo);
        bg2Var.e.g(reposo);
        return nc2Var;
    }
}
