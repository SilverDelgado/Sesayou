package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public interface n01 extends p01 {
    @Override // defpackage.p01
    default Object a(od0 od0Var, Object obj) {
        return od0Var.g(obj, this);
    }

    @Override // defpackage.p01
    default boolean b(kd0 kd0Var) {
        return ((Boolean) kd0Var.k(this)).booleanValue();
    }
}
