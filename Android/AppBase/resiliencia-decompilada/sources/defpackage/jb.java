package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public interface jb {
    boolean a();

    Object b(long j);

    long c();

    va2 d();

    Object e();

    sb f(long j);

    default boolean g(long j) {
        return j >= c();
    }
}
