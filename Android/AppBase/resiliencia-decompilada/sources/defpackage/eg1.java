package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class eg1 extends CancellationException {
    public final /* synthetic */ byte f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ eg1(String str, byte b) {
        super(str);
        this.f = b;
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        switch (this.f) {
            case 0:
                setStackTrace(sm.i);
                break;
            case 1:
                setStackTrace(np0.r);
                break;
            default:
                setStackTrace(tm0.u);
                break;
        }
        return this;
    }
}
