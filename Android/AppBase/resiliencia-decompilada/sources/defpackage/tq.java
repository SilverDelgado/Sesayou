package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class tq extends c3 implements od0 {
    public final /* synthetic */ byte m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ tq(int i, Object obj, Class cls, String str, String str2, int i2, byte b) {
        super(i, obj, cls, str, str2, i2);
        this.m = b;
    }

    @Override // defpackage.od0
    public final Object g(Object obj, Object obj2) {
        byte b = this.m;
        nc2 nc2Var = nc2.a;
        Object obj3 = this.f;
        switch (b) {
            case 0:
                ((uq) obj3).f((he0) obj, ((Number) obj2).intValue());
                return nc2Var;
            default:
                long j = ((ce2) obj).a;
                ms1 ms1Var = (ms1) obj3;
                rw rwVar = (rw) ((zc0) ms1Var.P.h).a();
                if (rwVar == null) {
                    dk.t("in order to access nested coroutine scope you need to attach dispatcher to the `Modifier.nestedScroll` first.");
                    return null;
                }
                wi2.v(rwVar, null, new ks1(ms1Var, j, null, (byte) 1), 3);
                return nc2Var;
        }
    }
}
