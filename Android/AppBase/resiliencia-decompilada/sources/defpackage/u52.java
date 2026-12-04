package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class u52 extends m22 implements kd0 {
    public final /* synthetic */ byte j;
    public final /* synthetic */ a62 k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ u52(a62 a62Var, gv gvVar, byte b) {
        super(1, gvVar);
        this.j = b;
        this.k = a62Var;
    }

    @Override // defpackage.kd0
    public final Object k(Object obj) {
        byte b = this.j;
        nc2 nc2Var = nc2.a;
        a62 a62Var = this.k;
        gv gvVar = (gv) obj;
        switch (b) {
            case 0:
                new u52(a62Var, gvVar, (byte) 0).s(nc2Var);
                break;
            case 1:
                new u52(a62Var, gvVar, (byte) 1).s(nc2Var);
                break;
            case 2:
                new u52(a62Var, gvVar, (byte) 2).s(nc2Var);
                break;
            default:
                new u52(a62Var, gvVar, (byte) 3).s(nc2Var);
                break;
        }
        return nc2Var;
    }

    @Override // defpackage.vg
    public final Object s(Object obj) {
        byte b = this.j;
        nc2 nc2Var = nc2.a;
        a62 a62Var = this.k;
        switch (b) {
            case 0:
                oa1.s(obj);
                a62Var.B = false;
                break;
            case 1:
                oa1.s(obj);
                a62Var.c();
                break;
            case 2:
                oa1.s(obj);
                a62Var.a(a62Var.B);
                break;
            default:
                oa1.s(obj);
                a62Var.o();
                break;
        }
        return nc2Var;
    }
}
