package defpackage;

import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class bn extends tt1 {
    public final ik g;
    public final /* synthetic */ AtomicReferenceArray h;

    public bn(long j, bn bnVar, ik ikVar, int i) {
        super(j, bnVar, i);
        this.g = ikVar;
        this.h = new AtomicReferenceArray(kk.b * 2);
    }

    @Override // defpackage.tt1
    public final int f() {
        return kk.b;
    }

    @Override // defpackage.tt1
    public final void g(int i, iw iwVar) {
        ik ikVar;
        int i2 = kk.b;
        boolean z = i >= i2;
        if (z) {
            i -= i2;
        }
        this.h.get(i * 2);
        while (true) {
            Object objK = k(i);
            boolean z2 = objK instanceof dg2;
            ikVar = this.g;
            if (z2 || (objK instanceof eg2)) {
                if (j(i, objK, z ? kk.j : kk.k)) {
                    m(i, null);
                    l(i, !z);
                    if (z) {
                        ikVar.getClass();
                        return;
                    }
                    return;
                }
            } else {
                if (objK == kk.j || objK == kk.k) {
                    break;
                }
                if (objK != kk.g && objK != kk.f) {
                    if (objK == kk.i || objK == kk.d || objK == kk.l) {
                        return;
                    }
                    dk.h(objK, "unexpected state: ");
                    return;
                }
            }
        }
        m(i, null);
        if (z) {
            ikVar.getClass();
        }
    }

    public final boolean j(int i, Object obj, Object obj2) {
        AtomicReferenceArray atomicReferenceArray;
        int i2 = (i * 2) + 1;
        do {
            atomicReferenceArray = this.h;
            if (atomicReferenceArray.compareAndSet(i2, obj, obj2)) {
                return true;
            }
        } while (atomicReferenceArray.get(i2) == obj);
        return false;
    }

    public final Object k(int i) {
        return this.h.get((i * 2) + 1);
    }

    public final void l(int i, boolean z) {
        if (z) {
            ik ikVar = this.g;
            ikVar.getClass();
            ikVar.I((this.d * ((long) kk.b)) + ((long) i));
        }
        h();
    }

    public final void m(int i, Object obj) {
        this.h.set(i * 2, obj);
    }

    public final void n(int i, Object obj) {
        this.h.set((i * 2) + 1, obj);
    }
}
