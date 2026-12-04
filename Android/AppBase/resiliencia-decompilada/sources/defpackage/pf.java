package defpackage;

import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public class pf extends e82 {
    public static final ReentrantLock h;
    public static final Condition i;
    public static final char j;
    public static final long k;
    public static pf l;
    public boolean e;
    public pf f;
    public long g;

    static {
        ReentrantLock reentrantLock = new ReentrantLock();
        h = reentrantLock;
        Condition conditionNewCondition = reentrantLock.newCondition();
        conditionNewCondition.getClass();
        i = conditionNewCondition;
        j = (char) 60000;
        k = 60000000000L;
    }

    public final void h() {
        long jC;
        pf pfVar;
        long j2 = this.c;
        boolean z = this.a;
        if (j2 != 0 || z) {
            ReentrantLock reentrantLock = h;
            reentrantLock.lock();
            try {
                if (this.e) {
                    throw new IllegalStateException("Unbalanced enter/exit");
                }
                this.e = true;
                if (l == null) {
                    l = new pf();
                    mf mfVar = new mf("Okio Watchdog");
                    mfVar.setDaemon(true);
                    mfVar.start();
                }
                long jNanoTime = System.nanoTime();
                if (j2 != 0 && z) {
                    jC = Math.min(j2, c() - jNanoTime) + jNanoTime;
                    this.g = jC;
                } else if (j2 != 0) {
                    jC = j2 + jNanoTime;
                    this.g = jC;
                } else {
                    if (!z) {
                        throw new AssertionError();
                    }
                    jC = c();
                    this.g = jC;
                }
                long j3 = jC - jNanoTime;
                pf pfVar2 = l;
                pfVar2.getClass();
                while (true) {
                    pfVar = pfVar2.f;
                    if (pfVar == null || j3 < pfVar.g - jNanoTime) {
                        break;
                        break;
                    }
                    pfVar2 = pfVar;
                }
                this.f = pfVar;
                pfVar2.f = this;
                if (pfVar2 == l) {
                    i.signal();
                }
                reentrantLock.unlock();
            } catch (Throwable th) {
                reentrantLock.unlock();
                throw th;
            }
        }
    }

    public final boolean i() {
        ReentrantLock reentrantLock = h;
        reentrantLock.lock();
        try {
            if (!this.e) {
                return false;
            }
            this.e = false;
            pf pfVar = l;
            while (pfVar != null) {
                pf pfVar2 = pfVar.f;
                if (pfVar2 == this) {
                    pfVar.f = this.f;
                    this.f = null;
                    return false;
                }
                pfVar = pfVar2;
            }
            return true;
        } finally {
            reentrantLock.unlock();
        }
    }

    public void j() {
    }
}
