package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class wy implements ns1 {
    public final kd0 a;
    public final vy b = new vy(this);
    public final o31 c = new o31();
    public final jd1 d;
    public final jd1 e;
    public final jd1 f;

    public wy(kd0 kd0Var) {
        this.a = kd0Var;
        Boolean bool = Boolean.FALSE;
        this.d = u71.m(bool);
        this.e = u71.m(bool);
        this.f = u71.m(bool);
    }

    @Override // defpackage.ns1
    public final boolean b() {
        return ((Boolean) this.d.getValue()).booleanValue();
    }

    @Override // defpackage.ns1
    public final Object d(i31 i31Var, od0 od0Var, hv hvVar) {
        Object objR = p5.r(new k(this, i31Var, od0Var, null, (byte) 5), hvVar);
        return objR == sw.f ? objR : nc2.a;
    }

    @Override // defpackage.ns1
    public final float e(float f) {
        return ((Number) this.a.k(Float.valueOf(f))).floatValue();
    }
}
