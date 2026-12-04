package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class th1 implements mp1 {
    public final mp1 f;
    public final long g;
    public final /* synthetic */ zh1 h;

    public th1(zh1 zh1Var, mp1 mp1Var) {
        mp1Var.getClass();
        this.h = zh1Var;
        this.f = mp1Var;
        this.g = ib1.i();
    }

    @Override // defpackage.mp1
    public final boolean K() {
        if (this.h.e) {
            rc1.o("Statement is recycled", 21);
            throw null;
        }
        if (this.g == ib1.i()) {
            return this.f.K();
        }
        rc1.o("Attempted to use statement on a different thread", 21);
        throw null;
    }

    @Override // defpackage.mp1
    public final void c() {
        if (this.h.e) {
            rc1.o("Statement is recycled", 21);
            throw null;
        }
        if (this.g == ib1.i()) {
            this.f.c();
        } else {
            rc1.o("Attempted to use statement on a different thread", 21);
            throw null;
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() throws Exception {
        if (this.h.e) {
            rc1.o("Statement is recycled", 21);
            throw null;
        }
        if (this.g == ib1.i()) {
            this.f.close();
        } else {
            rc1.o("Attempted to use statement on a different thread", 21);
            throw null;
        }
    }

    @Override // defpackage.mp1
    public final void g(String str, int i) {
        str.getClass();
        if (this.h.e) {
            rc1.o("Statement is recycled", 21);
            throw null;
        }
        if (this.g == ib1.i()) {
            this.f.g(str, i);
        } else {
            rc1.o("Attempted to use statement on a different thread", 21);
            throw null;
        }
    }

    @Override // defpackage.mp1
    public final int getColumnCount() {
        if (this.h.e) {
            rc1.o("Statement is recycled", 21);
            throw null;
        }
        if (this.g == ib1.i()) {
            return this.f.getColumnCount();
        }
        rc1.o("Attempted to use statement on a different thread", 21);
        throw null;
    }

    @Override // defpackage.mp1
    public final String getColumnName(int i) {
        if (this.h.e) {
            rc1.o("Statement is recycled", 21);
            throw null;
        }
        if (this.g == ib1.i()) {
            return this.f.getColumnName(i);
        }
        rc1.o("Attempted to use statement on a different thread", 21);
        throw null;
    }

    @Override // defpackage.mp1
    public final long getLong(int i) {
        if (this.h.e) {
            rc1.o("Statement is recycled", 21);
            throw null;
        }
        if (this.g == ib1.i()) {
            return this.f.getLong(i);
        }
        rc1.o("Attempted to use statement on a different thread", 21);
        throw null;
    }

    @Override // defpackage.mp1
    public final String h(int i) {
        if (this.h.e) {
            rc1.o("Statement is recycled", 21);
            throw null;
        }
        if (this.g == ib1.i()) {
            return this.f.h(i);
        }
        rc1.o("Attempted to use statement on a different thread", 21);
        throw null;
    }

    @Override // defpackage.mp1
    public final void i(long j) {
        if (this.h.e) {
            rc1.o("Statement is recycled", 21);
            throw null;
        }
        if (this.g == ib1.i()) {
            this.f.i(j);
        } else {
            rc1.o("Attempted to use statement on a different thread", 21);
            throw null;
        }
    }

    @Override // defpackage.mp1
    public final boolean isNull(int i) {
        if (this.h.e) {
            rc1.o("Statement is recycled", 21);
            throw null;
        }
        if (this.g == ib1.i()) {
            return this.f.isNull(i);
        }
        rc1.o("Attempted to use statement on a different thread", 21);
        throw null;
    }

    @Override // defpackage.mp1
    public final void reset() {
        if (this.h.e) {
            rc1.o("Statement is recycled", 21);
            throw null;
        }
        if (this.g == ib1.i()) {
            this.f.reset();
        } else {
            rc1.o("Attempted to use statement on a different thread", 21);
            throw null;
        }
    }
}
