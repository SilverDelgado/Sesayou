package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class t91 extends la1 {
    public static final t91 d;
    public static final t91 e;
    public static final t91 f;
    public static final t91 g;
    public final /* synthetic */ byte c;

    static {
        int i = 1;
        d = new t91(i, 2, (byte) 0);
        int i2 = 1;
        e = new t91(i2, i2, (byte) 1);
        f = new t91(i, 2, (byte) 2);
        int i3 = 1;
        g = new t91(i3, i3, (byte) 3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ t91(int i, int i2, byte b) {
        super(i, i2);
        this.c = b;
    }

    @Override // defpackage.la1
    public final void a(ce0 ce0Var, ne neVar, sx1 sx1Var, im1 im1Var, ma1 ma1Var) {
        switch (this.c) {
            case 0:
                Object objA = ((zc0) ce0Var.d(0)).a();
                be0 be0Var = (be0) ce0Var.d(1);
                int iC = ce0Var.c(0);
                be0Var.getClass();
                sx1Var.T(sx1Var.c(be0Var), objA);
                neVar.f(iC, objA);
                neVar.d(objA);
                break;
            case 1:
                be0 be0Var2 = (be0) ce0Var.d(0);
                int iC2 = ce0Var.c(0);
                neVar.s();
                be0Var2.getClass();
                neVar.c(iC2, sx1Var.C(sx1Var.c(be0Var2)));
                break;
            case 2:
                Object objD = ce0Var.d(0);
                be0 be0Var3 = (be0) ce0Var.d(1);
                int iC3 = ce0Var.c(0);
                if (objD instanceof le0) {
                    le0 le0Var = (le0) objD;
                    im1Var.e.b(le0Var);
                    im1Var.d.a(le0Var);
                }
                Object objJ = sx1Var.J(sx1Var.c(be0Var3), iC3, objD);
                if (objJ instanceof le0) {
                    im1Var.e((le0) objJ);
                } else if (objJ instanceof el1) {
                    ((el1) objJ).c();
                }
                break;
            default:
                Object objD2 = ce0Var.d(0);
                int iC4 = ce0Var.c(0);
                if (objD2 instanceof le0) {
                    le0 le0Var2 = (le0) objD2;
                    im1Var.e.b(le0Var2);
                    im1Var.d.a(le0Var2);
                }
                Object objJ2 = sx1Var.J(sx1Var.t, iC4, objD2);
                if (objJ2 instanceof le0) {
                    im1Var.e((le0) objJ2);
                } else if (objJ2 instanceof el1) {
                    ((el1) objJ2).c();
                }
                break;
        }
    }

    @Override // defpackage.la1
    public be0 b(ce0 ce0Var) {
        switch (this.c) {
            case 0:
                return (be0) ce0Var.d(1);
            case 1:
                return (be0) ce0Var.d(0);
            default:
                return super.b(ce0Var);
        }
    }
}
