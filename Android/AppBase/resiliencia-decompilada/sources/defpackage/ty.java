package defpackage;

import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class ty implements nu0 {
    public final /* synthetic */ byte f;
    public final Object g;
    public final Object h;

    public ty(ou0 ou0Var) {
        this.f = (byte) 3;
        this.g = ou0Var;
        xn xnVar = xn.c;
        Class<?> cls = ou0Var.getClass();
        vn vnVar = (vn) xnVar.a.get(cls);
        this.h = vnVar == null ? xnVar.a(cls, null) : vnVar;
    }

    @Override // defpackage.nu0
    public final void p(pu0 pu0Var, hu0 hu0Var) {
        byte b = this.f;
        Object obj = this.g;
        Object obj2 = this.h;
        switch (b) {
            case 0:
                ry ryVar = (ry) obj;
                switch (sy.a[hu0Var.ordinal()]) {
                    case 1:
                    case 4:
                    case 6:
                        break;
                    case 2:
                        ryVar.d(pu0Var);
                        break;
                    case 3:
                        ryVar.k(pu0Var);
                        break;
                    case 5:
                        ryVar.b(pu0Var);
                        break;
                    case 7:
                        dk.i("ON_ANY must not been send by anybody");
                        break;
                    default:
                        dk.n();
                        break;
                }
                nu0 nu0Var = (nu0) obj2;
                if (nu0Var != null) {
                    nu0Var.p(pu0Var, hu0Var);
                }
                break;
            case 1:
                if (hu0Var == hu0.ON_START) {
                    ((su0) obj).f(this);
                    ((c81) obj2).s();
                }
                break;
            case 2:
                o81 o81Var = (o81) obj;
                int i = t81.a[hu0Var.ordinal()];
                if (i == 1) {
                    o81Var.g(true);
                    break;
                } else if (i == 2) {
                    o81Var.g(false);
                    break;
                } else if (i == 3) {
                    o81Var.e();
                    ((su0) obj2).f(this);
                    break;
                }
                break;
            default:
                ou0 ou0Var = (ou0) obj;
                HashMap map = ((vn) obj2).a;
                vn.a((List) map.get(hu0Var), pu0Var, hu0Var, ou0Var);
                vn.a((List) map.get(hu0.ON_ANY), pu0Var, hu0Var, ou0Var);
                break;
        }
    }

    public /* synthetic */ ty(Object obj, Object obj2, byte b) {
        this.f = b;
        this.g = obj;
        this.h = obj2;
    }

    public ty(o81 o81Var, u81 u81Var, su0 su0Var) {
        this.f = (byte) 2;
        this.g = o81Var;
        this.h = su0Var;
    }
}
