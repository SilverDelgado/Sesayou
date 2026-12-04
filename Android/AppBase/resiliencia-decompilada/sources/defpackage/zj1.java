package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public enum zj1 {
    g("http/1.0"),
    h("http/1.1"),
    i("spdy/3.1"),
    j("h2"),
    k("h2_prior_knowledge"),
    l("quic");

    public final String f;

    zj1(String str) {
        this.f = str;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.f;
    }
}
