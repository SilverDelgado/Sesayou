package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class e81 extends on1 {
    public final on1 f;
    public final sk1 g;
    public IOException h;

    public e81(on1 on1Var) {
        this.f = on1Var;
        this.g = new sk1(new d81(this, on1Var.k()));
    }

    @Override // defpackage.on1
    public final long b() {
        return this.f.b();
    }

    @Override // defpackage.on1, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f.close();
    }

    @Override // defpackage.on1
    public final iz0 d() {
        return this.f.d();
    }

    @Override // defpackage.on1
    public final mk k() {
        return this.g;
    }
}
