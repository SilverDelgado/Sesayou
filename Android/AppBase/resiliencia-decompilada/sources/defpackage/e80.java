package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class e80 {
    public final float a;
    public final float b;

    public e80(float f, yz yzVar) {
        this.a = f;
        float fB = yzVar.b();
        float f2 = f80.a;
        this.b = fB * 386.0878f * 160.0f * 0.84f;
    }

    public final d80 a(float f) {
        double dB = b(f);
        double d = f80.a;
        double d2 = d - 1.0d;
        return new d80(f, (float) (Math.exp((d / d2) * dB) * ((double) (this.a * this.b))), (long) (Math.exp(dB / d2) * 1000.0d));
    }

    public final double b(float f) {
        float[] fArr = y6.a;
        return Math.log(((double) (Math.abs(f) * 0.35f)) / ((double) (this.a * this.b)));
    }
}
