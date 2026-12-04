package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class k6 extends fq0 implements kd0 {
    public final /* synthetic */ byte g;
    public final /* synthetic */ ArrayList h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k6(ArrayList arrayList, byte b) {
        super(1);
        this.g = b;
        this.h = arrayList;
    }

    @Override // defpackage.kd0
    public final Object k(Object obj) {
        byte b = this.g;
        nc2 nc2Var = nc2.a;
        ArrayList arrayList = this.h;
        switch (b) {
            case 0:
                of1 of1Var = (of1) obj;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    of1.j(of1Var, (pf1) arrayList.get(i), 0, 0);
                }
                break;
            case 1:
                of1 of1Var2 = (of1) obj;
                int size2 = arrayList.size() - 1;
                if (size2 >= 0) {
                    int i2 = 0;
                    while (true) {
                        of1.j(of1Var2, (pf1) arrayList.get(i2), 0, 0);
                        if (i2 != size2) {
                            i2++;
                        }
                    }
                }
                break;
            case 2:
                of1 of1Var3 = (of1) obj;
                int size3 = arrayList.size();
                for (int i3 = 0; i3 < size3; i3++) {
                    of1.h(of1Var3, (pf1) arrayList.get(i3), 0, 0);
                }
                break;
            default:
                of1 of1Var4 = (of1) obj;
                int size4 = arrayList.size();
                for (int i4 = 0; i4 < size4; i4++) {
                    of1.k(of1Var4, (pf1) arrayList.get(i4), 0, 0);
                }
                break;
        }
        return nc2Var;
    }
}
