package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class di0 {
    public static final /* synthetic */ int a = 0;

    static {
        el elVar = el.i;
        wg.f("\"\\");
        wg.f("\t ,=");
    }

    public static final boolean a(nn1 nn1Var) {
        if (sm.d((String) nn1Var.f.c, "HEAD")) {
            return false;
        }
        int i = nn1Var.i;
        return (((i >= 100 && i < 200) || i == 204 || i == 304) && cd2.i(nn1Var) == -1 && !"chunked".equalsIgnoreCase(nn1.b(nn1Var, "Transfer-Encoding"))) ? false : true;
    }

    public static final void b(ii0 ii0Var, gg0 gg0Var) {
        ii0Var.getClass();
        gg0Var.getClass();
    }
}
