package defpackage;

import android.view.ViewStructure;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class bi1 extends fq0 implements qd0 {
    public final /* synthetic */ ViewStructure g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bi1(ViewStructure viewStructure) {
        super(4);
        this.g = viewStructure;
    }

    @Override // defpackage.qd0
    public final Object o(Object obj, Object obj2, Object obj3, Object obj4) {
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        int iIntValue3 = ((Number) obj3).intValue();
        int iIntValue4 = ((Number) obj4).intValue() - iIntValue2;
        this.g.setDimens(iIntValue, iIntValue2, 0, 0, iIntValue3 - iIntValue, iIntValue4);
        return nc2.a;
    }
}
