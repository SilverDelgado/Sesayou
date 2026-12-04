package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class e22 implements mp1 {
    public final qc0 f;
    public final String g;
    public boolean h;

    public e22(qc0 qc0Var, String str) {
        this.f = qc0Var;
        this.g = str;
    }

    public final void b() {
        if (this.h) {
            rc1.o("statement is closed", 21);
            throw null;
        }
    }

    @Override // defpackage.mp1
    public void c() {
        b();
    }

    @Override // defpackage.mp1
    public void reset() {
        b();
    }
}
