package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class qt implements mp1 {
    public final mp1 f;

    public qt(mp1 mp1Var) {
        this.f = mp1Var;
    }

    @Override // defpackage.mp1
    public final boolean B() {
        return this.f.B();
    }

    @Override // defpackage.mp1
    public final boolean K() {
        return this.f.K();
    }

    @Override // defpackage.mp1
    public final void c() {
        this.f.c();
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        mp1 mp1Var = this.f;
        mp1Var.reset();
        mp1Var.c();
    }

    @Override // defpackage.mp1
    public final void g(String str, int i) {
        str.getClass();
        this.f.g(str, i);
    }

    @Override // defpackage.mp1
    public final int getColumnCount() {
        return this.f.getColumnCount();
    }

    @Override // defpackage.mp1
    public final String getColumnName(int i) {
        return this.f.getColumnName(i);
    }

    @Override // defpackage.mp1
    public final long getLong(int i) {
        return this.f.getLong(i);
    }

    @Override // defpackage.mp1
    public final String h(int i) {
        return this.f.h(i);
    }

    @Override // defpackage.mp1
    public final void i(long j) {
        this.f.i(j);
    }

    @Override // defpackage.mp1
    public final boolean isNull(int i) {
        return this.f.isNull(i);
    }

    @Override // defpackage.mp1
    public final void reset() {
        this.f.reset();
    }
}
