package defpackage;

import android.os.Trace;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class se1 {
    public final ss a;
    public final ns b;
    public final he0 c;
    public final od0 d;
    public final boolean e;
    public final ic2 f;
    public final Object g;
    public final AtomicReference h = new AtomicReference(ue1.h);
    public long i = ec1.e();
    public y21 j;
    public final im1 k;
    public final ml1 l;

    public se1(ss ssVar, ns nsVar, he0 he0Var, a31 a31Var, od0 od0Var, boolean z, ic2 ic2Var, Object obj) {
        this.a = ssVar;
        this.b = nsVar;
        this.c = he0Var;
        this.d = od0Var;
        this.e = z;
        this.f = ic2Var;
        this.g = obj;
        y21 y21Var = jr1.a;
        y21Var.getClass();
        this.j = y21Var;
        im1 im1Var = new im1();
        im1Var.g(a31Var, he0Var.z());
        this.k = im1Var;
        this.l = new ml1(ic2Var.h);
    }

    public final void a() throws Exception {
        AtomicReference atomicReference = this.h;
        try {
            switch (((ue1) atomicReference.get()).ordinal()) {
                case 0:
                    throw new IllegalStateException("The paused composition is invalid because of a previous exception");
                case 1:
                    throw new IllegalStateException("The paused composition has been cancelled");
                case 2:
                case 3:
                case 4:
                    throw new IllegalStateException("The paused composition has not completed yet");
                case 5:
                    b();
                    ue1 ue1Var = ue1.k;
                    ue1 ue1Var2 = ue1.l;
                    while (!atomicReference.compareAndSet(ue1Var, ue1Var2)) {
                        if (atomicReference.get() != ue1Var) {
                            li1.b("Unexpected state change from: " + ue1Var + " to: " + ue1Var2 + '.');
                            return;
                        }
                    }
                    return;
                case 6:
                    throw new IllegalStateException("The paused composition has already been applied");
                default:
                    throw new aq();
            }
        } catch (Exception e) {
            atomicReference.set(ue1.f);
            throw e;
        }
    }

    public final void b() {
        Trace.beginSection("PausedComposition:applyChanges");
        try {
            synchronized (this.g) {
                try {
                    this.l.a(this.f, this.k);
                    this.k.c();
                    this.k.d();
                    this.k.b();
                    this.a.v = null;
                } catch (Throwable th) {
                    this.k.b();
                    this.a.v = null;
                    throw th;
                }
            }
            Trace.endSection();
        } catch (Throwable th2) {
            Trace.endSection();
            throw th2;
        }
    }

    public final boolean c() {
        return ((ue1) this.h.get()).compareTo(ue1.k) >= 0;
    }

    public final void d() {
        AtomicReference atomicReference;
        ue1 ue1Var;
        ue1 ue1Var2;
        do {
            atomicReference = this.h;
            ue1Var = ue1.i;
            ue1Var2 = ue1.k;
            if (atomicReference.compareAndSet(ue1Var, ue1Var2)) {
                return;
            }
        } while (atomicReference.get() == ue1Var);
        li1.b("Unexpected state change from: " + ue1Var + " to: " + ue1Var2 + '.');
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:28:0x0082 A[Catch: Exception -> 0x0023, TryCatch #1 {Exception -> 0x0023, blocks: (B:3:0x0004, B:6:0x001d, B:7:0x0022, B:10:0x0026, B:11:0x002d, B:12:0x002e, B:13:0x0035, B:14:0x0036, B:15:0x0040, B:16:0x0041, B:22:0x0069, B:24:0x0079, B:25:0x007b, B:31:0x00a3, B:33:0x00ab, B:28:0x0082, B:30:0x0088, B:35:0x00b1, B:36:0x00b3, B:38:0x00b9, B:41:0x00c0, B:42:0x00db, B:19:0x0048, B:21:0x004e, B:46:0x00e3, B:49:0x00f2, B:50:0x00f5, B:51:0x00f7, B:57:0x011f, B:59:0x0127, B:54:0x00fe, B:56:0x0104, B:64:0x0132, B:65:0x0135, B:66:0x0136, B:67:0x013d, B:68:0x013e, B:69:0x0145, B:23:0x006b, B:47:0x00e8), top: B:74:0x0004, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x00ab A[Catch: Exception -> 0x0023, TryCatch #1 {Exception -> 0x0023, blocks: (B:3:0x0004, B:6:0x001d, B:7:0x0022, B:10:0x0026, B:11:0x002d, B:12:0x002e, B:13:0x0035, B:14:0x0036, B:15:0x0040, B:16:0x0041, B:22:0x0069, B:24:0x0079, B:25:0x007b, B:31:0x00a3, B:33:0x00ab, B:28:0x0082, B:30:0x0088, B:35:0x00b1, B:36:0x00b3, B:38:0x00b9, B:41:0x00c0, B:42:0x00db, B:19:0x0048, B:21:0x004e, B:46:0x00e3, B:49:0x00f2, B:50:0x00f5, B:51:0x00f7, B:57:0x011f, B:59:0x0127, B:54:0x00fe, B:56:0x0104, B:64:0x0132, B:65:0x0135, B:66:0x0136, B:67:0x013d, B:68:0x013e, B:69:0x0145, B:23:0x006b, B:47:0x00e8), top: B:74:0x0004, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x0127 A[Catch: Exception -> 0x0023, TRY_LEAVE, TryCatch #1 {Exception -> 0x0023, blocks: (B:3:0x0004, B:6:0x001d, B:7:0x0022, B:10:0x0026, B:11:0x002d, B:12:0x002e, B:13:0x0035, B:14:0x0036, B:15:0x0040, B:16:0x0041, B:22:0x0069, B:24:0x0079, B:25:0x007b, B:31:0x00a3, B:33:0x00ab, B:28:0x0082, B:30:0x0088, B:35:0x00b1, B:36:0x00b3, B:38:0x00b9, B:41:0x00c0, B:42:0x00db, B:19:0x0048, B:21:0x004e, B:46:0x00e3, B:49:0x00f2, B:50:0x00f5, B:51:0x00f7, B:57:0x011f, B:59:0x0127, B:54:0x00fe, B:56:0x0104, B:64:0x0132, B:65:0x0135, B:66:0x0136, B:67:0x013d, B:68:0x013e, B:69:0x0145, B:23:0x006b, B:47:0x00e8), top: B:74:0x0004, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:81:0x0088 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:82:? A[LOOP:1: B:25:0x007b->B:82:?, LOOP_END, SYNTHETIC] */
    public final boolean e(yw1 yw1Var) throws Exception {
        long j;
        ue1 ue1Var = ue1.j;
        AtomicReference atomicReference = this.h;
        try {
            int iOrdinal = ((ue1) atomicReference.get()).ordinal();
            ue1 ue1Var2 = ue1.i;
            ss ssVar = this.a;
            ns nsVar = this.b;
            switch (iOrdinal) {
                case 0:
                    throw new IllegalStateException("The paused composition is invalid because of a previous exception");
                case 1:
                    throw new IllegalStateException("The paused composition has been cancelled");
                case 2:
                    he0 he0Var = this.c;
                    boolean z = this.e;
                    if (z) {
                        he0Var.z = 0;
                        he0Var.y = true;
                    }
                    try {
                        this.j = nsVar.b(ssVar, yw1Var, this.d);
                        if (z) {
                            he0Var.s();
                        }
                        ue1 ue1Var3 = ue1.h;
                        while (!atomicReference.compareAndSet(ue1Var3, ue1Var2)) {
                            if (atomicReference.get() != ue1Var3) {
                                li1.b("Unexpected state change from: " + ue1Var3 + " to: " + ue1Var2 + '.');
                                if (this.j.g()) {
                                    d();
                                }
                                return c();
                            }
                        }
                        if (this.j.g()) {
                            d();
                        }
                        return c();
                    } catch (Throwable th) {
                        if (z) {
                            he0Var.s();
                        }
                        throw th;
                    }
                case 3:
                    try {
                        while (!atomicReference.compareAndSet(ue1Var2, ue1Var)) {
                            if (atomicReference.get() != ue1Var2) {
                                li1.b("Unexpected state change from: " + ue1Var2 + " to: " + ue1Var + '.');
                                j = this.i;
                                this.i = ec1.e();
                                this.j = nsVar.n(ssVar, yw1Var, this.j);
                                this.i = j;
                                while (!atomicReference.compareAndSet(ue1Var, ue1Var2)) {
                                    if (atomicReference.get() != ue1Var) {
                                        li1.b("Unexpected state change from: " + ue1Var + " to: " + ue1Var2 + '.');
                                        if (this.j.g()) {
                                            d();
                                        }
                                        return c();
                                    }
                                }
                                if (this.j.g()) {
                                    d();
                                }
                                return c();
                            }
                        }
                        this.i = ec1.e();
                        this.j = nsVar.n(ssVar, yw1Var, this.j);
                        this.i = j;
                        while (!atomicReference.compareAndSet(ue1Var, ue1Var2)) {
                            if (atomicReference.get() != ue1Var) {
                                li1.b("Unexpected state change from: " + ue1Var + " to: " + ue1Var2 + '.');
                                if (this.j.g()) {
                                    d();
                                }
                                return c();
                            }
                        }
                        if (this.j.g()) {
                            d();
                        }
                        return c();
                    } catch (Throwable th2) {
                        this.i = j;
                        while (!atomicReference.compareAndSet(ue1Var, ue1Var2)) {
                            if (atomicReference.get() != ue1Var) {
                                li1.b("Unexpected state change from: " + ue1Var + " to: " + ue1Var2 + '.');
                                throw th2;
                            }
                        }
                        throw th2;
                    }
                    j = this.i;
                case 4:
                    ks.b("Recursive call to resume()");
                    throw new aq();
                case 5:
                    throw new IllegalStateException("Pausable composition is complete and apply() should be applied");
                case 6:
                    throw new IllegalStateException("The paused composition has been applied");
                default:
                    throw new aq();
            }
        } catch (Exception e) {
            atomicReference.set(ue1.f);
            throw e;
        }
    }
}
