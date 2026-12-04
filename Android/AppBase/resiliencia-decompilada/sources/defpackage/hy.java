package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class hy {
    public static final lz a;

    static {
        String property;
        vf0 vf0Var;
        lz lzVar;
        int i = x22.a;
        try {
            property = System.getProperty("kotlinx.coroutines.main.delay");
        } catch (SecurityException unused) {
            property = null;
        }
        if (property != null ? Boolean.parseBoolean(property) : false) {
            uy uyVar = l10.a;
            vf0Var = cy0.a;
            vf0 vf0Var2 = vf0Var.k;
            if (vf0Var == null) {
                lzVar = vf0Var;
                lzVar = gy.p;
            }
        } else {
            lzVar = gy.p;
        }
        lzVar = vf0Var;
        a = lzVar;
    }
}
