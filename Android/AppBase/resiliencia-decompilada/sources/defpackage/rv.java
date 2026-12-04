package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class rv implements kd0 {
    public final /* synthetic */ byte f;
    public final /* synthetic */ bu0 g;

    public /* synthetic */ rv(bu0 bu0Var, byte b) {
        this.f = b;
        this.g = bu0Var;
    }

    @Override // defpackage.kd0
    public final Object k(Object obj) {
        byte b = this.f;
        nc2 nc2Var = nc2.a;
        bu0 bu0Var = this.g;
        switch (b) {
            case 0:
                lq0 lq0Var = (lq0) obj;
                x62 x62VarD = bu0Var.d();
                if (x62VarD != null) {
                    x62VarD.c = lq0Var;
                }
                return nc2Var;
            case 1:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                bu0Var.q.setValue(bool);
                return nc2Var;
            case 2:
                jd1 jd1Var = bu0Var.t;
                i62 i62Var = (i62) obj;
                String str = i62Var.a.g;
                xb xbVar = bu0Var.j;
                if (!sm.d(str, xbVar != null ? xbVar.g : null)) {
                    bu0Var.k.setValue(tf0.f);
                    if (((Boolean) jd1Var.getValue()).booleanValue()) {
                        jd1Var.setValue(Boolean.FALSE);
                    } else {
                        bu0Var.s.setValue(Boolean.FALSE);
                    }
                }
                long j = d72.b;
                bu0Var.f(j);
                bu0Var.e(j);
                bu0Var.u.k(i62Var);
                el1 el1Var = bu0Var.b;
                ss ssVar = el1Var.a;
                if (ssVar != null) {
                    ssVar.s(el1Var, null);
                }
                return nc2Var;
            case 3:
                bu0Var.r.y(((vi0) obj).a);
                return nc2Var;
            default:
                return Boolean.valueOf(bu0Var.r.y(((vi0) obj).a));
        }
    }
}
