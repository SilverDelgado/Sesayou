package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class j0 {
    public static final j0 b;
    public static final j0 c;
    public final Throwable a;

    static {
        if (p0.i) {
            c = null;
            b = null;
        } else {
            c = new j0(null, false);
            b = new j0(null, true);
        }
    }

    public j0(Throwable th, boolean z) {
        this.a = th;
    }
}
