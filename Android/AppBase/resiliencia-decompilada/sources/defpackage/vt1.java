package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class vt1 {
    public static final st1 a = new st1(new byte[0], 0, 0, false);
    public static final int b;
    public static final AtomicReference[] c;

    static {
        int iHighestOneBit = Integer.highestOneBit((Runtime.getRuntime().availableProcessors() * 2) - 1);
        b = iHighestOneBit;
        AtomicReference[] atomicReferenceArr = new AtomicReference[iHighestOneBit];
        for (int i = 0; i < iHighestOneBit; i++) {
            atomicReferenceArr[i] = new AtomicReference();
        }
        c = atomicReferenceArr;
    }

    public static final void a(st1 st1Var) {
        st1Var.getClass();
        if (st1Var.f != null || st1Var.g != null) {
            dk.i("Failed requirement.");
            return;
        }
        if (st1Var.d) {
            return;
        }
        AtomicReference atomicReference = c[(int) (Thread.currentThread().getId() & (((long) b) - 1))];
        st1 st1Var2 = a;
        st1 st1Var3 = (st1) atomicReference.getAndSet(st1Var2);
        if (st1Var3 == st1Var2) {
            return;
        }
        int i = st1Var3 != null ? st1Var3.c : 0;
        if (i >= 65536) {
            atomicReference.set(st1Var3);
            return;
        }
        st1Var.f = st1Var3;
        st1Var.b = 0;
        st1Var.c = i + 8192;
        atomicReference.set(st1Var);
    }

    public static final st1 b() {
        AtomicReference atomicReference = c[(int) (Thread.currentThread().getId() & (((long) b) - 1))];
        st1 st1Var = a;
        st1 st1Var2 = (st1) atomicReference.getAndSet(st1Var);
        if (st1Var2 == st1Var) {
            return new st1();
        }
        if (st1Var2 == null) {
            atomicReference.set(null);
            return new st1();
        }
        atomicReference.set(st1Var2.f);
        st1Var2.f = null;
        st1Var2.c = 0;
        return st1Var2;
    }
}
