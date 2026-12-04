package defpackage;

import android.view.autofill.AutofillManager;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class c4 extends fq0 implements qd0 {
    public final /* synthetic */ d4 g;
    public final /* synthetic */ dr0 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c4(d4 d4Var, dr0 dr0Var) {
        super(4);
        this.g = d4Var;
        this.h = dr0Var;
    }

    @Override // defpackage.qd0
    public final Object o(Object obj, Object obj2, Object obj3, Object obj4) {
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        int iIntValue3 = ((Number) obj3).intValue();
        int iIntValue4 = ((Number) obj4).intValue();
        d4 d4Var = this.g;
        d4Var.k.set(iIntValue, iIntValue2, iIntValue3, iIntValue4);
        p1 p1Var = d4Var.f;
        ((AutofillManager) p1Var.g).requestAutofill(d4Var.h, this.h.g, d4Var.k);
        return nc2.a;
    }
}
