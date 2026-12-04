package defpackage;

import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class ds0 implements Comparator {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e7 b;

    public /* synthetic */ ds0(e7 e7Var, byte b) {
        this.a = b;
        this.b = e7Var;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        byte b = this.a;
        e7 e7Var = this.b;
        switch (b) {
            case 0:
                return qk.u(Integer.valueOf(e7Var.b(((ht0) obj).g)), Integer.valueOf(e7Var.b(((ht0) obj2).g)));
            case 1:
                return qk.u(Integer.valueOf(e7Var.b(((ht0) obj).g)), Integer.valueOf(e7Var.b(((ht0) obj2).g)));
            case 2:
                return qk.u(Integer.valueOf(e7Var.b(((ht0) obj2).g)), Integer.valueOf(e7Var.b(((ht0) obj).g)));
            default:
                return qk.u(Integer.valueOf(e7Var.b(((ht0) obj2).g)), Integer.valueOf(e7Var.b(((ht0) obj).g)));
        }
    }
}
