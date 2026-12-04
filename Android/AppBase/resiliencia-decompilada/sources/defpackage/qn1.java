package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class qn1 extends pn1 implements yd0 {
    public final byte g;

    /* JADX WARN: Multi-variable type inference failed */
    public qn1(int i, gv gvVar) {
        super(gvVar);
        this.g = i;
    }

    @Override // defpackage.yd0
    public final int c() {
        return this.g;
    }

    @Override // defpackage.vg
    public final String toString() {
        if (this.f != null) {
            return super.toString();
        }
        bm1.a.getClass();
        return cm1.a(this);
    }
}
