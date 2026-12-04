package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g52 implements l80, xd0 {
    public final /* synthetic */ ct0 a;

    public g52(ct0 ct0Var) {
        this.a = ct0Var;
    }

    @Override // defpackage.l80
    public final float a() {
        return ((Number) this.a.get()).floatValue();
    }

    @Override // defpackage.xd0
    public final wd0 b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof l80) || !(obj instanceof xd0)) {
            return false;
        }
        return this.a.equals(((xd0) obj).b());
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
