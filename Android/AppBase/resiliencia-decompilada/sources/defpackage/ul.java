package defpackage;

import java.util.concurrent.ScheduledFuture;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class ul implements c71 {
    public final /* synthetic */ byte a;
    public final Object b;

    public /* synthetic */ ul(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public final String toString() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return "CancelFutureOnCancel[" + ((ScheduledFuture) obj) + ']';
            case 1:
                return "CancelHandler.UserSupplied[" + ((kd0) obj).getClass().getSimpleName() + '@' + tx.a0(this) + ']';
            default:
                return "DisposeOnCancel[" + ((t10) obj) + ']';
        }
    }
}
