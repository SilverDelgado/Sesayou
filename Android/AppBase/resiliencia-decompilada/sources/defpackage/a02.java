package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class a02 extends s0 {
    public final AtomicReference a = new AtomicReference(null);

    @Override // defpackage.s0
    public final boolean a(r0 r0Var) {
        AtomicReference atomicReference = this.a;
        if (atomicReference.get() != null) {
            return false;
        }
        atomicReference.set(vy0.r);
        return true;
    }

    @Override // defpackage.s0
    public final gv[] b(r0 r0Var) {
        this.a.set(null);
        return qk.f;
    }
}
