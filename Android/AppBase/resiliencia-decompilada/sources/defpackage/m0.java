package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class m0 extends vy0 {
    public final AtomicReferenceFieldUpdater A;
    public final AtomicReferenceFieldUpdater B;
    public final AtomicReferenceFieldUpdater C;
    public final AtomicReferenceFieldUpdater D;
    public final AtomicReferenceFieldUpdater z;

    public m0(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.z = atomicReferenceFieldUpdater;
        this.A = atomicReferenceFieldUpdater2;
        this.B = atomicReferenceFieldUpdater3;
        this.C = atomicReferenceFieldUpdater4;
        this.D = atomicReferenceFieldUpdater5;
    }

    @Override // defpackage.vy0
    public final void M(o0 o0Var, o0 o0Var2) {
        this.A.lazySet(o0Var, o0Var2);
    }

    @Override // defpackage.vy0
    public final void N(o0 o0Var, Thread thread) {
        this.z.lazySet(o0Var, thread);
    }

    @Override // defpackage.vy0
    public final boolean f(p0 p0Var, l0 l0Var) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.C;
            if (atomicReferenceFieldUpdater.compareAndSet(p0Var, l0Var, l0.b)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(p0Var) == l0Var);
        return false;
    }

    @Override // defpackage.vy0
    public final boolean g(p0 p0Var, Object obj, Object obj2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.D;
            if (atomicReferenceFieldUpdater.compareAndSet(p0Var, obj, obj2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(p0Var) == obj);
        return false;
    }

    @Override // defpackage.vy0
    public final boolean h(p0 p0Var, o0 o0Var, o0 o0Var2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.B;
            if (atomicReferenceFieldUpdater.compareAndSet(p0Var, o0Var, o0Var2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(p0Var) == o0Var);
        return false;
    }
}
