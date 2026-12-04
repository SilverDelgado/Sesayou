package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class e31 extends wr {
    public final jd1 b;

    public e31(Enum r2) {
        super((byte) 2);
        this.b = u71.m(r2);
        u71.m(r2);
    }

    @Override // defpackage.wr
    public final Object f() {
        return this.b.getValue();
    }

    @Override // defpackage.wr
    public final void j(Object obj) {
        this.b.setValue(obj);
    }
}
