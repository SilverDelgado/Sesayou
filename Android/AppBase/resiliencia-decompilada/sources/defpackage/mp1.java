package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public interface mp1 extends AutoCloseable {
    default boolean B() {
        return getLong(0) != 0;
    }

    boolean K();

    void c();

    void g(String str, int i);

    int getColumnCount();

    String getColumnName(int i);

    long getLong(int i);

    String h(int i);

    void i(long j);

    boolean isNull(int i);

    void reset();
}
