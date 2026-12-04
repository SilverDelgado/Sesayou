package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class rz implements zc0 {
    public final /* synthetic */ byte f;
    public final /* synthetic */ tz g;

    public /* synthetic */ rz(tz tzVar, byte b) {
        this.f = b;
        this.g = tzVar;
    }

    @Override // defpackage.zc0
    public final Object a() {
        byte b = this.f;
        tz tzVar = this.g;
        switch (b) {
            case 0:
                io1 io1Var = (io1) wa2.i(tzVar, lo1.a);
                w8 w8Var = tzVar.z;
                if (io1Var == null) {
                    if (w8Var != null) {
                        tzVar.F0(w8Var);
                    }
                    tzVar.z = null;
                } else if (w8Var == null) {
                    sz szVar = new sz(tzVar);
                    rz rzVar = new rz(tzVar, (byte) 1);
                    f21 f21Var = tzVar.v;
                    boolean z = tzVar.w;
                    float f = tzVar.x;
                    sa2 sa2Var = mo1.a;
                    w8 w8Var2 = new w8(f21Var, z, f, szVar, rzVar);
                    tzVar.E0(w8Var2);
                    tzVar.z = w8Var2;
                }
                return nc2.a;
            default:
                return np0.s;
        }
    }
}
