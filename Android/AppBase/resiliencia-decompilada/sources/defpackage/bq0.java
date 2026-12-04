package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class bq0 implements rl {
    public final /* synthetic */ byte f;
    public final /* synthetic */ zl g;

    public /* synthetic */ bq0(zl zlVar, byte b) {
        this.f = b;
        this.g = zlVar;
    }

    @Override // defpackage.rl
    public final void b(ml mlVar, mn1 mn1Var) {
        byte b = this.f;
        zl zlVar = this.g;
        switch (b) {
            case 0:
                if (!mn1Var.a.d()) {
                    zlVar.h(new rn1(new ci0(mn1Var)));
                } else {
                    Object obj = mn1Var.b;
                    if (obj != null) {
                        zlVar.h(obj);
                    } else {
                        ed edVarD = mlVar.d();
                        edVarD.getClass();
                        Object objCast = en0.class.cast(((Map) edVarD.f).get(en0.class));
                        objCast.getClass();
                        zlVar.h(new rn1(new dq0("Response from " + hc.class.getName() + '.' + ((en0) objCast).b.getName() + " was null but response body type was declared as non-null")));
                    }
                }
                break;
            case 1:
                if (!mn1Var.a.d()) {
                    zlVar.h(new rn1(new ci0(mn1Var)));
                } else {
                    zlVar.h(mn1Var.b);
                }
                break;
            default:
                zlVar.h(mn1Var);
                break;
        }
    }

    @Override // defpackage.rl
    public final void e(ml mlVar, Throwable th) {
        byte b = this.f;
        zl zlVar = this.g;
        switch (b) {
            case 0:
                zlVar.h(new rn1(th));
                break;
            case 1:
                zlVar.h(new rn1(th));
                break;
            default:
                zlVar.h(new rn1(th));
                break;
        }
    }
}
