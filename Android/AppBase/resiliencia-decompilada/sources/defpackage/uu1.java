package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class uu1 {
    public final pu1 a;
    public final e21 b;

    public uu1(tu1 tu1Var, vl0 vl0Var) {
        this.a = tu1Var.d;
        List listJ = tu1.j(4, tu1Var);
        this.b = new e21(listJ.size());
        int size = listJ.size();
        for (int i = 0; i < size; i++) {
            tu1 tu1Var2 = (tu1) listJ.get(i);
            if (vl0Var.a(tu1Var2.f)) {
                this.b.a(tu1Var2.f);
            }
        }
    }
}
