package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class pa implements q10 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public pa(y00 y00Var, w31 w31Var, py1 py1Var) {
        this.a = (byte) 1;
        this.c = y00Var;
        this.d = w31Var;
        this.b = py1Var;
    }

    @Override // defpackage.q10
    public final void a() {
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                ((py1) obj3).remove(obj2);
                ((db) obj).d.l(obj2);
                break;
            case 1:
                w31 w31Var = (w31) obj;
                ((y00) obj2).b().c(w31Var);
                ((py1) obj3).remove(w31Var);
                break;
            case 2:
                ((pu0) obj3).g().f((lu0) obj2);
                x41 x41Var = (x41) ((yl1) obj).f;
                if (x41Var != null) {
                    x41Var.a.f(false);
                }
                break;
            default:
                zp1 zp1Var = (zp1) obj3;
                dq1 dq1Var = (dq1) obj;
                if (zp1Var.g.l(obj2) == dq1Var) {
                    Map map = zp1Var.f;
                    Map mapD = dq1Var.d();
                    if (!mapD.isEmpty()) {
                        map.put(obj2, mapD);
                    } else {
                        map.remove(obj2);
                    }
                }
                break;
        }
    }

    public /* synthetic */ pa(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
