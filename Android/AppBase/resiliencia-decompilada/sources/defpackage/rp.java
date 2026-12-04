package defpackage;

import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class rp implements Comparator {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ rp(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                for (kd0 kd0Var : (kd0[]) obj3) {
                    int iU = qk.u((Comparable) kd0Var.k(obj), (Comparable) kd0Var.k(obj2));
                    if (iU != 0) {
                        return iU;
                    }
                }
                return 0;
            default:
                return ((Number) ((od0) obj3).g(obj, obj2)).intValue();
        }
    }
}
