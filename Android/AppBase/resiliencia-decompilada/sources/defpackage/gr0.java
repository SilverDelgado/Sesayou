package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class gr0 {
    public static final b00 a = wi2.e();

    public static final pb1 a(dr0 dr0Var) {
        pb1 pb1Var = dr0Var.s;
        if (pb1Var != null) {
            return pb1Var;
        }
        throw hz1.h("LayoutNode should be attached to an owner");
    }
}
