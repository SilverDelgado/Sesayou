package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class eo0 extends wv1 {
    public final String f;

    public eo0(String str, String str2) {
        this(str.concat((str2 == null || p02.O(str2)) ? "" : "\n".concat(str2)));
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        return this.f;
    }

    public eo0(String str) {
        super(str);
        this.f = str;
    }
}
