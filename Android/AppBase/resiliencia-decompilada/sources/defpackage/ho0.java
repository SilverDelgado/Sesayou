package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ho0 {
    public static final gk0 a = sm.c("kotlinx.serialization.json.JsonUnquotedLiteral", o02.a);

    public static final xo0 a(go0 go0Var) {
        xo0 xo0Var = go0Var instanceof xo0 ? (xo0) go0Var : null;
        if (xo0Var != null) {
            return xo0Var;
        }
        throw new IllegalArgumentException("Element " + bm1.a(go0Var.getClass()) + " is not a JsonPrimitive");
    }
}
