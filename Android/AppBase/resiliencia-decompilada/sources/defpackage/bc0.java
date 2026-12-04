package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class bc0 implements ac0 {
    public final int a;
    public final /* synthetic */ dc0 b;

    public bc0(dc0 dc0Var, int i) {
        this.b = dc0Var;
        this.a = i;
    }

    @Override // defpackage.ac0
    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        dc0 dc0Var = this.b;
        ob0 ob0Var = dc0Var.z;
        int i = this.a;
        if (ob0Var == null || i >= 0 || !ob0Var.i().S(-1, 0)) {
            return dc0Var.T(arrayList, arrayList2, i, 1);
        }
        return false;
    }
}
