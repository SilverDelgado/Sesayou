package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class qe extends qa1 {
    public static volatile qe b;
    public static final pe c = new pe((byte) 0);
    public final dz a = new dz();

    public static qe q() {
        if (b != null) {
            return b;
        }
        synchronized (qe.class) {
            try {
                if (b == null) {
                    b = new qe();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return b;
    }
}
