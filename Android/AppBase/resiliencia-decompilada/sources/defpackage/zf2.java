package defpackage;

import es.uma.seguridad.appbase.modelo.EstadoUi;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class zf2 extends m22 implements od0 {
    public zz1 j;
    public boolean k;
    public final /* synthetic */ bg2 l;
    public final /* synthetic */ String m;
    public final /* synthetic */ String n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zf2(bg2 bg2Var, String str, String str2, gv gvVar) {
        super(2, gvVar);
        this.l = bg2Var;
        this.m = str;
        this.n = str2;
    }

    @Override // defpackage.od0
    public final Object g(Object obj, Object obj2) {
        return ((zf2) p((gv) obj2, (rw) obj)).s(nc2.a);
    }

    @Override // defpackage.vg
    public final gv p(gv gvVar, Object obj) {
        return new zf2(this.l, this.m, this.n, gvVar);
    }

    @Override // defpackage.vg
    public final Object s(Object obj) {
        zz1 zz1Var;
        boolean z = this.k;
        if (!z) {
            oa1.s(obj);
            bg2 bg2Var = this.l;
            bg2Var.c.g(EstadoUi.Cargando.INSTANCE);
            zz1 zz1Var2 = bg2Var.c;
            ke keVar = bg2Var.b;
            this.j = zz1Var2;
            this.k = true;
            uy uyVar = l10.a;
            obj = wi2.G(oy.h, new um1(keVar, this.m, this.n, null), this);
            sw swVar = sw.f;
            if (obj == swVar) {
                return swVar;
            }
            zz1Var = zz1Var2;
        } else {
            if (!z) {
                dk.t("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            zz1Var = this.j;
            oa1.s(obj);
        }
        zz1Var.g(obj);
        return nc2.a;
    }
}
