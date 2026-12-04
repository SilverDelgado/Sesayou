package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class td2 extends fc1 {
    public final jd1 e = u71.m(new hx1(0));
    public final jd1 f = u71.m(Boolean.FALSE);
    public final nd2 g;
    public final jd1 h;
    public float i;
    public ii j;

    public td2(lf0 lf0Var) {
        nd2 nd2Var = new nd2(lf0Var);
        nd2Var.e = new g8(this, (byte) 17);
        this.g = nd2Var;
        this.h = new jd1(nc2.a, v01.i);
        this.i = 1.0f;
    }

    @Override // defpackage.fc1
    public final void a(float f) {
        this.i = f;
    }

    @Override // defpackage.fc1
    public final void b(ii iiVar) {
        this.j = iiVar;
    }

    @Override // defpackage.fc1
    public final long d() {
        return ((hx1) this.e.getValue()).a;
    }

    @Override // defpackage.fc1
    public final void e(w30 w30Var) {
        ii iiVar = this.j;
        nd2 nd2Var = this.g;
        if (iiVar == null) {
            iiVar = (ii) nd2Var.f.getValue();
        }
        if (((Boolean) this.f.getValue()).booleanValue() && w30Var.getLayoutDirection() == mq0.g) {
            long jV = w30Var.V();
            ke keVarC = w30Var.C();
            long jQ = keVarC.q();
            keVarC.h().l();
            try {
                ((p1) keVarC.g).z(-1.0f, 1.0f, jV);
                nd2Var.e(w30Var, this.i, iiVar);
                hz1.u(keVarC, jQ);
            } catch (Throwable th) {
                hz1.u(keVarC, jQ);
                throw th;
            }
        } else {
            nd2Var.e(w30Var, this.i, iiVar);
        }
        this.h.getValue();
    }
}
