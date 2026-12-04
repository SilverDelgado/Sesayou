package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class hs0 implements od0 {
    public final /* synthetic */ byte f = 0;
    public final /* synthetic */ bt0 g;
    public final /* synthetic */ int h;
    public final /* synthetic */ Object i;

    public /* synthetic */ hs0(int i, bt0 bt0Var, Object obj) {
        this.g = bt0Var;
        this.h = i;
        this.i = obj;
    }

    @Override // defpackage.od0
    public final Object g(Object obj, Object obj2) {
        byte b = this.f;
        nc2 nc2Var = nc2.a;
        Object obj3 = this.i;
        int i = this.h;
        bt0 bt0Var = this.g;
        he0 he0Var = (he0) obj;
        Integer num = (Integer) obj2;
        switch (b) {
            case 0:
                int iIntValue = num.intValue();
                if (!he0Var.O(iIntValue & 1, (iIntValue & 3) != 2)) {
                    he0Var.R();
                } else {
                    bt0Var.a(i, obj3, he0Var, 0);
                }
                break;
            default:
                num.getClass();
                bt0Var.a(i, obj3, he0Var, ib1.v(1));
                break;
        }
        return nc2Var;
    }

    public /* synthetic */ hs0(bt0 bt0Var, int i, Object obj, int i2) {
        this.g = bt0Var;
        this.h = i;
        this.i = obj;
    }
}
