package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class gh0 implements gx1 {
    public final kb0 f;
    public boolean g;
    public final /* synthetic */ ih0 h;

    public gh0(ih0 ih0Var) {
        this.h = ih0Var;
        this.f = new kb0(ih0Var.d.a());
    }

    @Override // defpackage.gx1
    public final e82 a() {
        return this.f;
    }

    @Override // defpackage.gx1, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.g) {
            return;
        }
        this.g = true;
        kb0 kb0Var = this.f;
        e82 e82Var = kb0Var.e;
        kb0Var.e = e82.d;
        e82Var.a();
        e82Var.b();
        this.h.e = (byte) 3;
    }

    @Override // defpackage.gx1
    public final void e(ek ekVar, long j) {
        if (this.g) {
            dk.t("closed");
        } else {
            cd2.b(ekVar.g, 0L, j);
            this.h.d.e(ekVar, j);
        }
    }

    @Override // defpackage.gx1, java.io.Flushable
    public final void flush() {
        if (this.g) {
            return;
        }
        this.h.d.flush();
    }
}
