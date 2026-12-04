package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class bb extends fq0 implements kd0 {
    public final /* synthetic */ byte g;
    public final /* synthetic */ cb h;
    public final /* synthetic */ long i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bb(cb cbVar, long j, byte b) {
        super(1);
        this.g = b;
        this.h = cbVar;
        this.i = j;
    }

    @Override // defpackage.kd0
    public final Object k(Object obj) {
        y70 y70Var;
        byte b = this.g;
        long j = 0;
        long j2 = this.i;
        cb cbVar = this.h;
        switch (b) {
            case 0:
                n92 n92Var = (n92) obj;
                if (!sm.d(n92Var.a(), cbVar.v.a())) {
                    wz1 wz1Var = (wz1) cbVar.v.d.g(n92Var.a());
                    j2 = wz1Var != null ? ((fm0) wz1Var.getValue()).a : 0L;
                } else if (!fm0.a(cbVar.w, -9223372034707292160L)) {
                    j2 = cbVar.w;
                }
                wz1 wz1Var2 = (wz1) cbVar.v.d.g(n92Var.c());
                j = wz1Var2 != null ? ((fm0) wz1Var2.getValue()).a : 0L;
                lx1 lx1Var = (lx1) cbVar.u.getValue();
                return (lx1Var == null || (y70Var = (y70) lx1Var.a.g(new fm0(j2), new fm0(j))) == null) ? qk.S(0.0f, 400.0f, null, 5) : y70Var;
            default:
                if (sm.d(obj, cbVar.v.a())) {
                    j = fm0.a(cbVar.w, -9223372034707292160L) ? j2 : cbVar.w;
                } else {
                    wz1 wz1Var3 = (wz1) cbVar.v.d.g(obj);
                    if (wz1Var3 != null) {
                        j = ((fm0) wz1Var3.getValue()).a;
                    }
                }
                return new fm0(j);
        }
    }
}
