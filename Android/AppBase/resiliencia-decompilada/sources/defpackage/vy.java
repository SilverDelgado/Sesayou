package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class vy implements wr1 {
    public final /* synthetic */ wy a;

    public vy(wy wyVar) {
        this.a = wyVar;
    }

    @Override // defpackage.wr1
    public final float a(float f) {
        if (Float.isNaN(f)) {
            return 0.0f;
        }
        wy wyVar = this.a;
        float fFloatValue = ((Number) wyVar.a.k(Float.valueOf(f))).floatValue();
        wyVar.e.setValue(Boolean.valueOf(fFloatValue > 0.0f));
        wyVar.f.setValue(Boolean.valueOf(fFloatValue < 0.0f));
        return fFloatValue;
    }
}
