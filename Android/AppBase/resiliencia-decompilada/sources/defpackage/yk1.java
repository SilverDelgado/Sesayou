package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class yk1 extends fq0 implements zc0 {
    public final /* synthetic */ byte g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ Object j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yk1(Object obj, Object obj2, Object obj3, byte b) {
        super(0);
        this.g = b;
        this.h = obj;
        this.i = obj2;
        this.j = obj3;
    }

    @Override // defpackage.zc0
    public final Object a() {
        byte b = this.g;
        Object obj = this.j;
        Object obj2 = this.i;
        Object obj3 = this.h;
        switch (b) {
            case 0:
                to1 to1Var = ((rm) obj3).b;
                to1Var.getClass();
                return to1Var.r(((g3) obj).f.d, ((xf0) obj2).a());
            default:
                v vVar = (v) obj3;
                vVar.removeOnAttachStateChangeListener((b7) obj2);
                rc1.k(vVar).a.remove((h81) obj);
                return nc2.a;
        }
    }
}
