package defpackage;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
@u51("dialog")
public final class y00 extends v51 {
    @Override // defpackage.v51
    public final k41 a() {
        return new x00(this);
    }

    @Override // defpackage.v51
    public final void d(List list, i51 i51Var) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            b().f((w31) it.next());
        }
    }

    @Override // defpackage.v51
    public final void e(w31 w31Var, boolean z) {
        b().e(w31Var, z);
        int iI0 = oo.i0((Iterable) b().f.f.getValue(), w31Var);
        int i = 0;
        for (Object obj : (Iterable) b().f.f.getValue()) {
            int i2 = i + 1;
            if (i < 0) {
                d91.T();
                throw null;
            }
            w31 w31Var2 = (w31) obj;
            if (i > iI0) {
                b().c(w31Var2);
            }
            i = i2;
        }
    }
}
