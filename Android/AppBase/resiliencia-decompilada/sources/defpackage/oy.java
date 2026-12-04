package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class oy extends b70 implements Executor {
    public static final oy h = new oy();
    public static final kw i;

    static {
        qc2 qc2Var = qc2.h;
        int i2 = x22.a;
        if (64 >= i2) {
            i2 = 64;
        }
        i = qc2Var.X(na1.s(i2, 12, "kotlinx.coroutines.io.parallelism"));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO");
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        V(r50.f, runnable);
    }

    @Override // defpackage.kw
    public final String toString() {
        return "Dispatchers.IO";
    }
}
