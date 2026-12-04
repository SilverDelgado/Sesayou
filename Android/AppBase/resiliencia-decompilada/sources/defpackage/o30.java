package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class o30 extends m22 implements pd0 {
    public final /* synthetic */ byte j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o30(int i, gv gvVar, byte b) {
        super(i, gvVar);
        this.j = b;
    }

    @Override // defpackage.pd0
    public final Object d(Object obj, Object obj2, Object obj3) {
        byte b = this.j;
        nc2 nc2Var = nc2.a;
        int i = 3;
        switch (b) {
            case 0:
                long j = ((x71) obj2).a;
                new o30(i, (gv) obj3, (byte) 0).s(nc2Var);
                break;
            case 1:
                ((Number) obj2).floatValue();
                new o30(i, (gv) obj3, (byte) 1).s(nc2Var);
                break;
            default:
                long j2 = ((x71) obj2).a;
                new o30(i, (gv) obj3, (byte) 2).s(nc2Var);
                break;
        }
        return nc2Var;
    }

    @Override // defpackage.vg
    public final Object s(Object obj) {
        byte b = this.j;
        nc2 nc2Var = nc2.a;
        switch (b) {
            case 0:
                oa1.s(obj);
                break;
            case 1:
                oa1.s(obj);
                break;
            default:
                oa1.s(obj);
                break;
        }
        return nc2Var;
    }
}
