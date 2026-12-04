package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public interface p01 {
    Object a(od0 od0Var, Object obj);

    boolean b(kd0 kd0Var);

    default p01 c(p01 p01Var) {
        return p01Var == m01.a ? this : new op(this, p01Var);
    }
}
