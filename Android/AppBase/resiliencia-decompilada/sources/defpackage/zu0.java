package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class zu0 extends kw implements lz {
    public static final /* synthetic */ AtomicIntegerFieldUpdater m = AtomicIntegerFieldUpdater.newUpdater(zu0.class, "runningWorkers$volatile");
    public static final /* synthetic */ long n = lf.a.objectFieldOffset(zu0.class.getDeclaredField("runningWorkers$volatile"));
    public final /* synthetic */ lz h;
    public final kw i;
    public final int j;
    public final uw0 k;
    public final Object l;
    private volatile /* synthetic */ int runningWorkers$volatile;

    /* JADX WARN: Multi-variable type inference failed */
    public zu0(kw kwVar, int i) {
        lz lzVar = kwVar instanceof lz ? (lz) kwVar : null;
        this.h = lzVar == null ? hy.a : lzVar;
        this.i = kwVar;
        this.j = i;
        this.k = new uw0();
        this.l = new Object();
    }

    @Override // defpackage.lz
    public final t10 C(long j, Runnable runnable, iw iwVar) {
        return this.h.C(j, runnable, iwVar);
    }

    @Override // defpackage.kw
    public final void V(iw iwVar, Runnable runnable) {
        boolean z;
        Runnable runnableY;
        this.k.a(runnable);
        if (lf.a.getIntVolatile(this, n) < this.j) {
            synchronized (this.l) {
                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = m;
                if (lf.a.getIntVolatile(this, n) >= this.j) {
                    z = false;
                } else {
                    atomicIntegerFieldUpdater.incrementAndGet(this);
                    z = true;
                }
            }
            if (!z || (runnableY = Y()) == null) {
                return;
            }
            this.i.V(this, new i2((Object) this, (Object) runnableY, (byte) 9));
        }
    }

    public final Runnable Y() {
        while (true) {
            Runnable runnable = (Runnable) this.k.d();
            if (runnable != null) {
                return runnable;
            }
            synchronized (this.l) {
                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = m;
                atomicIntegerFieldUpdater.decrementAndGet(this);
                if (this.k.c() == 0) {
                    return null;
                }
                atomicIntegerFieldUpdater.incrementAndGet(this);
            }
        }
    }

    @Override // defpackage.lz
    public final void k(long j, zl zlVar) {
        this.h.k(j, zlVar);
    }

    @Override // defpackage.kw
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.i);
        sb.append(".limitedParallelism(");
        return hz1.o(sb, this.j, ')');
    }
}
