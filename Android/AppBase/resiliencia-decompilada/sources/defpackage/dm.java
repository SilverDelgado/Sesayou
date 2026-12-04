package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class dm extends zp {
    public static final /* synthetic */ long c = lf.a.objectFieldOffset(dm.class.getDeclaredField("_resumed$volatile"));
    private volatile /* synthetic */ int _resumed$volatile;

    public dm(zl zlVar, Throwable th, boolean z) {
        if (th == null) {
            th = new CancellationException("Continuation " + zlVar + " was cancelled normally");
        }
        super(th, z);
        this._resumed$volatile = 0;
    }
}
