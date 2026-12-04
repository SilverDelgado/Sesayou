package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public interface if2 {
    default ef2 a(Class cls) {
        throw new UnsupportedOperationException("`Factory.create(String, CreationExtras)` is not implemented. You may need to override the method and provide a custom implementation. Note that using `Factory.create(String)` is not supported and considered an error.");
    }

    default ef2 b(Class cls, a21 a21Var) {
        return a(cls);
    }

    default ef2 c(tn tnVar, a21 a21Var) {
        Class cls = tnVar.a;
        cls.getClass();
        return b(cls, a21Var);
    }
}
