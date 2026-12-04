package defpackage;

import android.view.textclassifier.TextClassifier;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class kg1 extends m22 implements od0 {
    public final /* synthetic */ byte j = 0;
    public boolean k;
    public /* synthetic */ Object l;
    public final /* synthetic */ long m;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kg1(long j, gv gvVar, mg1 mg1Var, CharSequence charSequence) {
        super(2, gvVar);
        this.n = mg1Var;
        this.o = charSequence;
        this.m = j;
    }

    @Override // defpackage.od0
    public final Object g(Object obj, Object obj2) {
        byte b = this.j;
        nc2 nc2Var = nc2.a;
        switch (b) {
            case 0:
                return ((kg1) p((gv) obj2, (TextClassifier) obj)).s(nc2Var);
            default:
                return ((kg1) p((gv) obj2, (ss1) obj)).s(nc2Var);
        }
    }

    @Override // defpackage.vg
    public final gv p(gv gvVar, Object obj) {
        byte b = this.j;
        Object obj2 = this.o;
        Object obj3 = this.n;
        switch (b) {
            case 0:
                kg1 kg1Var = new kg1(this.m, gvVar, (mg1) obj3, (CharSequence) obj2);
                kg1Var.l = obj;
                return kg1Var;
            default:
                kg1 kg1Var2 = new kg1((us1) obj3, this.m, (vl1) obj2, gvVar);
                kg1Var2.l = obj;
                return kg1Var2;
        }
    }

    @Override // defpackage.vg
    public final Object s(Object obj) {
        byte b = this.j;
        nc2 nc2Var = nc2.a;
        Object obj2 = this.o;
        sw swVar = sw.f;
        Object obj3 = this.n;
        switch (b) {
            case 0:
                boolean z = this.k;
                if (!z) {
                    oa1.s(obj);
                    TextClassifier textClassifier = (TextClassifier) this.l;
                    this.k = true;
                    return ((mg1) obj3).a((CharSequence) obj2, this.m, textClassifier, this) == swVar ? swVar : nc2Var;
                }
                if (z) {
                    oa1.s(obj);
                    return nc2Var;
                }
                dk.t("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                us1 us1Var = (us1) obj3;
                boolean z2 = this.k;
                if (z2) {
                    if (z2) {
                        oa1.s(obj);
                        return nc2Var;
                    }
                    dk.t("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                oa1.s(obj);
                ss1 ss1Var = (ss1) this.l;
                float fG = us1Var.g(this.m);
                t9 t9Var = new t9((vl1) obj2, us1Var, ss1Var, (byte) 5);
                this.k = true;
                return dw1.d(0.0f, fG, null, t9Var, this, 12) == swVar ? swVar : nc2Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kg1(us1 us1Var, long j, vl1 vl1Var, gv gvVar) {
        super(2, gvVar);
        this.n = us1Var;
        this.m = j;
        this.o = vl1Var;
    }
}
