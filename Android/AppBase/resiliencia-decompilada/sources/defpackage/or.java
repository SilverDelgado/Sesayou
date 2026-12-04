package defpackage;

import es.uma.seguridad.appbase.modelo.EstadoUi;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class or extends qn1 implements od0 {
    public int h;
    public int i;
    public int j;
    public boolean k;
    public /* synthetic */ Object l;
    public final /* synthetic */ pr m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public or(pr prVar, gv gvVar) {
        super(2, gvVar);
        this.m = prVar;
    }

    @Override // defpackage.od0
    public final Object g(Object obj, Object obj2) {
        return ((or) p((gv) obj2, (ov1) obj)).s(nc2.a);
    }

    @Override // defpackage.vg
    public final gv p(gv gvVar, Object obj) {
        or orVar = new or(this.m, gvVar);
        orVar.l = obj;
        return orVar;
    }

    @Override // defpackage.vg
    public final Object s(Object obj) {
        ov1 ov1Var;
        int i;
        int i2;
        int i3;
        String strK;
        int i4;
        int i5;
        String str;
        pr prVar = this.m;
        q21 q21Var = prVar.f;
        c21 c21Var = prVar.h;
        boolean z = this.k;
        if (!z) {
            oa1.s(obj);
            ov1Var = (ov1) this.l;
            i = 0;
            i2 = 0;
            i3 = 0;
        } else {
            if (!z) {
                dk.t("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i = this.j;
            i2 = this.i;
            i3 = this.h;
            ov1Var = (ov1) this.l;
            oa1.s(obj);
        }
        if (i3 >= Math.min(prVar.i + 10, c21Var.b)) {
            return nc2.a;
        }
        int i6 = i3 + 1;
        int iC = c21Var.c(i3);
        switch (iC) {
            case 0:
                strK = "up";
                break;
            case 1:
                Object objF = q21Var.f(i2);
                i2++;
                strK = "down " + objF;
                break;
            case 2:
                strK = "remove " + c21Var.c(i6) + ' ' + c21Var.c(i3 + 2);
                i6 = i3 + 3;
                break;
            case 3:
                strK = "move " + c21Var.c(i6) + ' ' + c21Var.c(i3 + 2) + ' ' + c21Var.c(i3 + 3);
                i6 = i3 + 4;
                break;
            case 4:
                strK = "clear";
                break;
            case 5:
                i4 = i3 + 2;
                int iC2 = c21Var.c(i6);
                i5 = i2 + 1;
                str = "insertBottomUp " + iC2 + ' ' + q21Var.f(i2);
                int i7 = i4;
                strK = str;
                i6 = i7;
                i2 = i5;
                break;
            case 6:
                i4 = i3 + 2;
                int iC3 = c21Var.c(i6);
                i5 = i2 + 1;
                str = "insertTopDown " + iC3 + ' ' + q21Var.f(i2);
                int i8 = i4;
                strK = str;
                i6 = i8;
                i2 = i5;
                break;
            case 7:
                Object objF2 = q21Var.f(i2);
                objF2.getClass();
                wa2.f(2, objF2);
                i2 += 2;
                strK = "apply " + ((od0) objF2);
                break;
            case EstadoUi.Error.$stable /* 8 */:
                strK = "reuse " + prVar.g.f(i);
                i++;
                break;
            case 9:
                strK = "recompose pending";
                break;
            default:
                strK = hz1.k("unknown op: ", iC);
                break;
        }
        this.l = ov1Var;
        this.h = i6;
        this.i = i2;
        this.j = i;
        this.k = true;
        ov1Var.b(i3 + ": " + strK, this);
        return sw.f;
    }
}
