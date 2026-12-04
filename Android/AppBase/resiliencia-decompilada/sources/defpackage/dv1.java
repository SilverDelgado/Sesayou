package defpackage;

import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class dv1 implements Comparator {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ Comparator b;

    public dv1(dv1 dv1Var) {
        this.b = dv1Var;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        byte b = this.a;
        Comparator comparator = this.b;
        switch (b) {
            case 0:
                int iCompare = comparator.compare(obj, obj2);
                if (iCompare != 0) {
                    return iCompare;
                }
                return dr0.V.compare(((tu1) obj).c, ((tu1) obj2).c);
            default:
                int iCompare2 = ((dv1) comparator).compare(obj, obj2);
                return iCompare2 != 0 ? iCompare2 : qk.u(Integer.valueOf(((tu1) obj).f), Integer.valueOf(((tu1) obj2).f));
        }
    }

    public dv1(Comparator comparator) {
        this.b = comparator;
    }
}
