package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class u21 extends v21 implements gp0, hp0 {
    public u21(String str, String str2) {
        super(pl.f, zu1.class, str, str2, 1);
    }

    @Override // defpackage.ql
    public final bp0 e() {
        bm1.a.getClass();
        return this;
    }

    @Override // defpackage.gp0
    public final Object get(Object obj) {
        throw null;
    }

    public final void i() {
        if (this.l) {
            throw new UnsupportedOperationException("Kotlin reflection is not yet supported for synthetic Java properties. Please follow/upvote https://youtrack.jetbrains.com/issue/KT-55980");
        }
        bp0 bp0VarH = h();
        if (bp0VarH == this) {
            throw new vw("Kotlin reflection implementation is not found at runtime. Make sure you have kotlin-reflect.jar in the classpath");
        }
        ((u21) ((hp0) bp0VarH)).i();
    }

    @Override // defpackage.kd0
    public final Object k(Object obj) {
        i();
        throw null;
    }
}
