package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class xo1 extends ar0 {
    public static final xo1 c = new xo1("Undefined intrinsics block and it is required", 0);
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xo1(String str, byte b) {
        super(str);
        this.b = b;
    }

    @Override // defpackage.cz0
    public final dz0 g(ez0 ez0Var, List list, long j) {
        switch (this.b) {
            case 0:
                int size = list.size();
                u50 u50Var = u50.f;
                if (size == 0) {
                    return ez0Var.d0(du.j(j), du.i(j), u50Var, rb1.n);
                }
                if (size == 1) {
                    pf1 pf1VarE = ((xy0) list.get(0)).e(j);
                    return ez0Var.d0(eu.g(pf1VarE.f, j), eu.f(pf1VarE.g, j), u50Var, new n4(pf1VarE, (byte) 5));
                }
                ArrayList arrayList = new ArrayList(list.size());
                int size2 = list.size();
                int iMax = 0;
                int iMax2 = 0;
                for (int i = 0; i < size2; i++) {
                    pf1 pf1VarE2 = ((xy0) list.get(i)).e(j);
                    iMax = Math.max(pf1VarE2.f, iMax);
                    iMax2 = Math.max(pf1VarE2.g, iMax2);
                    arrayList.add(pf1VarE2);
                }
                return ez0Var.d0(eu.g(iMax, j), eu.f(iMax2, j), u50Var, new k6(arrayList, (byte) 3));
            default:
                throw new IllegalStateException("Undefined measure and it is required");
        }
    }
}
