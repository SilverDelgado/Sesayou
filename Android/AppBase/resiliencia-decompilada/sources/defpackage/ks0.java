package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class ks0 implements wz1 {
    public final jd1 f;
    public int g;

    public ks0(int i) {
        int i2 = (i / 30) * 30;
        this.f = new jd1(za1.L(Math.max(i2 - 100, 0), i2 + 130), v01.w);
        this.g = i;
    }

    @Override // defpackage.wz1
    public final Object getValue() {
        return (am0) this.f.getValue();
    }
}
