package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class o31 {
    public final AtomicReference a = new AtomicReference(null);
    public final s31 b = new s31();

    public final void a(k31 k31Var) {
        while (true) {
            AtomicReference atomicReference = this.a;
            k31 k31Var2 = (k31) atomicReference.get();
            if (k31Var2 != null && k31Var.a.compareTo(k31Var2.a) < 0) {
                throw new CancellationException("Current mutation had a higher priority");
            }
            do {
                if (atomicReference.compareAndSet(k31Var2, k31Var)) {
                    if (k31Var2 != null) {
                        k31Var2.b.d(new g80("Mutation interrupted", (byte) 0));
                        return;
                    }
                    return;
                }
            } while (atomicReference.get() == k31Var2);
        }
    }
}
