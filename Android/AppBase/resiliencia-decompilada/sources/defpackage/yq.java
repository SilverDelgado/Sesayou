package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class yq implements od0 {
    public static final yq g = new yq(0);
    public static final yq h = new yq(1);
    public static final yq i = new yq(2);
    public static final yq j = new yq(3);
    public static final yq k = new yq(4);
    public static final yq l = new yq(5);
    public final /* synthetic */ byte f;

    public /* synthetic */ yq(byte b) {
        this.f = b;
    }

    @Override // defpackage.od0
    public final Object g(Object obj, Object obj2) {
        byte b = this.f;
        nc2 nc2Var = nc2.a;
        switch (b) {
            case 0:
                he0 he0Var = (he0) obj;
                int iIntValue = ((Number) obj2).intValue();
                if (!he0Var.O(iIntValue & 1, (iIntValue & 3) != 2)) {
                    he0Var.R();
                }
                return nc2Var;
            case 1:
                he0 he0Var2 = (he0) obj;
                int iIntValue2 = ((Number) obj2).intValue();
                if (!he0Var2.O(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    he0Var2.R();
                }
                return nc2Var;
            case 2:
                he0 he0Var3 = (he0) obj;
                int iIntValue3 = ((Number) obj2).intValue();
                if (!he0Var3.O(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    he0Var3.R();
                }
                return nc2Var;
            case 3:
                he0 he0Var4 = (he0) obj;
                int iIntValue4 = ((Number) obj2).intValue();
                if (!he0Var4.O(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    he0Var4.R();
                }
                return nc2Var;
            case 4:
                he0 he0Var5 = (he0) obj;
                int iIntValue5 = ((Number) obj2).intValue();
                if (!he0Var5.O(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    he0Var5.R();
                }
                return nc2Var;
            default:
                long j2 = ((vo) obj2).a;
                return j2 == 16 ? Boolean.FALSE : Integer.valueOf(to1.T(j2));
        }
    }
}
