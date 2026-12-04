package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class t72 implements od0 {
    public final /* synthetic */ byte f;

    public /* synthetic */ t72(int i) {
        this.f = (byte) 3;
    }

    @Override // defpackage.od0
    public final Object g(Object obj, Object obj2) {
        switch (this.f) {
            case 0:
                gw gwVar = (gw) obj2;
                if (!(gwVar instanceof u72)) {
                    return obj;
                }
                Integer num = obj instanceof Integer ? (Integer) obj : null;
                int iIntValue = num != null ? num.intValue() : 1;
                return iIntValue == 0 ? gwVar : Integer.valueOf(iIntValue + 1);
            case 1:
                u72 u72Var = (u72) obj;
                gw gwVar2 = (gw) obj2;
                if (u72Var != null) {
                    return u72Var;
                }
                if (gwVar2 instanceof u72) {
                    return (u72) gwVar2;
                }
                return null;
            case 2:
                z72 z72Var = (z72) obj;
                gw gwVar3 = (gw) obj2;
                if (gwVar3 instanceof u72) {
                    u72 u72Var2 = (u72) gwVar3;
                    iw iwVar = z72Var.a;
                    Object objC = u72Var2.c();
                    Object[] objArr = z72Var.b;
                    int i = z72Var.d;
                    objArr[i] = objC;
                    u72[] u72VarArr = z72Var.c;
                    z72Var.d = i + 1;
                    u72VarArr[i] = u72Var2;
                }
                return z72Var;
            default:
                ((Integer) obj2).getClass();
                ib1.c((he0) obj, ib1.v(1));
                return nc2.a;
        }
    }

    public /* synthetic */ t72(byte b) {
        this.f = b;
    }
}
