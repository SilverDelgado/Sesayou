package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class f70 implements if2 {
    public final ke a;

    public f70(ke keVar) {
        this.a = keVar;
    }

    @Override // defpackage.if2
    public final ef2 a(Class cls) {
        return new bg2(this.a);
    }

    @Override // defpackage.if2
    public final ef2 b(Class cls, a21 a21Var) {
        return a(cls);
    }

    @Override // defpackage.if2
    public final ef2 c(tn tnVar, a21 a21Var) {
        Class cls = tnVar.a;
        cls.getClass();
        return b(cls, a21Var);
    }
}
