package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
@u51("composable")
public final class lr extends v51 {
    public final jd1 c = u71.m(Boolean.FALSE);

    @Override // defpackage.v51
    public final k41 a() {
        return new kr(this, to1.b);
    }

    @Override // defpackage.v51
    public final void d(List list, i51 i51Var) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            w31 w31Var = (w31) it.next();
            b41 b41VarB = b();
            zz1 zz1Var = b41VarB.e.f;
            w31Var.getClass();
            zz1 zz1Var2 = b41VarB.c;
            Iterable iterable = (Iterable) zz1Var2.getValue();
            if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                Iterator it2 = iterable.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        if (((w31) it2.next()) == w31Var) {
                            Iterable iterable2 = (Iterable) zz1Var.getValue();
                            if (!(iterable2 instanceof Collection) || !((Collection) iterable2).isEmpty()) {
                                Iterator it3 = iterable2.iterator();
                                while (true) {
                                    if (it3.hasNext()) {
                                        if (((w31) it3.next()) == w31Var) {
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            w31 w31Var2 = (w31) oo.n0((List) zz1Var.getValue());
            if (w31Var2 != null) {
                zz1Var2.h(null, dw1.v((Set) zz1Var2.getValue(), w31Var2));
            }
            zz1Var2.h(null, dw1.v((Set) zz1Var2.getValue(), w31Var));
            b41VarB.f(w31Var);
        }
        this.c.setValue(Boolean.FALSE);
    }

    @Override // defpackage.v51
    public final void e(w31 w31Var, boolean z) {
        b().e(w31Var, z);
        this.c.setValue(Boolean.TRUE);
    }

    public final void g(w31 w31Var) {
        b41 b41VarB = b();
        w31Var.getClass();
        zz1 zz1Var = b41VarB.c;
        zz1Var.h(null, dw1.v((Set) zz1Var.getValue(), w31Var));
        e41 e41Var = b41VarB.h.b;
        e41Var.getClass();
        if (!e41Var.f.contains(w31Var)) {
            dk.t("Cannot transition entry that is not in the back stack");
        } else {
            w31Var.r = iu0.i;
            w31Var.c();
        }
    }
}
