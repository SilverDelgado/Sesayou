package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class zo0 extends qn1 implements pd0 {
    public boolean h;
    public /* synthetic */ yx i;
    public final /* synthetic */ m3 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zo0(m3 m3Var, gv gvVar) {
        super(3, gvVar);
        this.j = m3Var;
    }

    @Override // defpackage.pd0
    public final Object d(Object obj, Object obj2, Object obj3) {
        zo0 zo0Var = new zo0(this.j, (gv) obj3);
        zo0Var.i = (yx) obj;
        return zo0Var.s(nc2.a);
    }

    @Override // defpackage.vg
    public final Object s(Object obj) {
        m3 m3Var = this.j;
        oc ocVar = (oc) m3Var.c;
        yx yxVar = this.i;
        boolean z = this.h;
        if (!z) {
            oa1.s(obj);
            byte bW = ocVar.w();
            if (bW == 1) {
                return m3Var.k(true);
            }
            if (bW == 0) {
                return m3Var.k(false);
            }
            if (bW != 6) {
                if (bW == 8) {
                    return m3Var.i();
                }
                oc.m(ocVar, "Can't begin reading element, unexpected token", 0, null, 6);
                throw null;
            }
            this.i = null;
            this.h = true;
            obj = m3Var.j(yxVar, this);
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
        return (go0) obj;
    }
}
