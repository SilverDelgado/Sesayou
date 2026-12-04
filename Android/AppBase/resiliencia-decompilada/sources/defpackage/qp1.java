package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class qp1 implements gv, tw {
    public static final AtomicReferenceFieldUpdater g = AtomicReferenceFieldUpdater.newUpdater(qp1.class, Object.class, "result");
    public final gv f;
    private volatile Object result;

    public qp1(gv gvVar) {
        sw swVar = sw.f;
        this.f = gvVar;
        this.result = swVar;
    }

    @Override // defpackage.tw
    public final tw e() {
        gv gvVar = this.f;
        if (gvVar instanceof tw) {
            return (tw) gvVar;
        }
        return null;
    }

    @Override // defpackage.gv
    public final iw f() {
        return this.f.f();
    }

    @Override // defpackage.gv
    public final void h(Object obj) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = g;
        while (true) {
            Object obj2 = this.result;
            sw swVar = sw.g;
            if (obj2 == swVar) {
                while (!atomicReferenceFieldUpdater.compareAndSet(this, swVar, obj)) {
                    if (atomicReferenceFieldUpdater.get(this) != swVar) {
                    }
                }
                return;
            }
            sw swVar2 = sw.f;
            if (obj2 != swVar2) {
                dk.t("Already resumed");
                return;
            }
            sw swVar3 = sw.h;
            do {
                if (atomicReferenceFieldUpdater.compareAndSet(this, swVar2, swVar3)) {
                    this.f.h(obj);
                    return;
                }
            } while (atomicReferenceFieldUpdater.get(this) == swVar2);
        }
    }

    public final String toString() {
        return "SafeContinuation for " + this.f;
    }
}
