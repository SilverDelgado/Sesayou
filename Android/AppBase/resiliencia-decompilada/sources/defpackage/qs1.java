package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class qs1 implements wr1 {
    public final /* synthetic */ us1 a;
    public final /* synthetic */ ss1 b;

    public qs1(us1 us1Var, ss1 ss1Var) {
        this.a = us1Var;
        this.b = ss1Var;
    }

    @Override // defpackage.wr1
    public final float a(float f) {
        float fAbs = Math.abs(f);
        us1 us1Var = this.a;
        if (fAbs != 0.0f && !((Boolean) us1Var.h.a()).booleanValue()) {
            throw new g80("The fling animation was cancelled", (byte) 0);
        }
        return us1Var.d(us1Var.g(this.b.a(2, us1Var.e(us1Var.h(f)))));
    }
}
