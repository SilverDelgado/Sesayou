package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class f60 extends fq0 implements kd0 {
    public final /* synthetic */ byte g;
    public final /* synthetic */ g60 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f60(g60 g60Var, byte b) {
        super(1);
        this.g = b;
        this.h = g60Var;
    }

    @Override // defpackage.kd0
    public final Object k(Object obj) {
        byte b = this.g;
        y50 y50Var = y50.h;
        y50 y50Var2 = y50.g;
        y50 y50Var3 = y50.f;
        g60 g60Var = this.h;
        switch (b) {
            case 0:
                n92 n92Var = (n92) obj;
                boolean zB = n92Var.b(y50Var3, y50Var2);
                lz1 lz1Var = null;
                if (!zB) {
                    if (n92Var.b(y50Var2, y50Var)) {
                        s92 s92Var = g60Var.u.a;
                    } else {
                        lz1Var = d60.d;
                    }
                }
                return lz1Var == null ? d60.d : lz1Var;
            default:
                n92 n92Var2 = (n92) obj;
                if (n92Var2.b(y50Var3, y50Var2)) {
                    return d60.c;
                }
                if (!n92Var2.b(y50Var2, y50Var)) {
                    return d60.c;
                }
                s92 s92Var2 = g60Var.u.a;
                return d60.c;
        }
    }
}
