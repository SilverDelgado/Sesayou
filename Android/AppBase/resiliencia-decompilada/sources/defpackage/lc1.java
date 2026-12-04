package defpackage;

import es.uma.seguridad.appbase.modelo.Elemento;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class lc1 implements qd0 {
    public final /* synthetic */ List f;

    public lc1(List list) {
        this.f = list;
    }

    @Override // defpackage.qd0
    public final Object o(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        vr0 vr0Var = (vr0) obj;
        int iIntValue = ((Number) obj2).intValue();
        he0 he0Var = (he0) obj3;
        int iIntValue2 = ((Number) obj4).intValue();
        byte b = 2;
        if ((iIntValue2 & 6) == 0) {
            i = (he0Var.f(vr0Var) ? 4 : 2) | iIntValue2;
        } else {
            i = iIntValue2;
        }
        if ((iIntValue2 & 48) == 0) {
            i |= he0Var.d(iIntValue) ? 32 : 16;
        }
        if (he0Var.O(i & 1, (i & 147) != 146)) {
            Elemento elemento = (Elemento) this.f.get(iIntValue);
            he0Var.W(1023153201);
            d91.c(qk.L(jx1.a, 0.0f, 6.0f, 1), null, null, null, tm0.R(1886568483, new fz(elemento, b), he0Var), he0Var, 196614);
            he0Var.p(false);
        } else {
            he0Var.R();
        }
        return nc2.a;
    }
}
