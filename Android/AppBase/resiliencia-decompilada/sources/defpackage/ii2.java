package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class ii2 implements nu0 {
    public final /* synthetic */ ev f;
    public final /* synthetic */ ca g;
    public final /* synthetic */ ll1 h;
    public final /* synthetic */ yl1 i;

    public ii2(ev evVar, ca caVar, ll1 ll1Var, yl1 yl1Var) {
        this.f = evVar;
        this.g = caVar;
        this.h = ll1Var;
        this.i = yl1Var;
    }

    @Override // defpackage.nu0
    public final void p(pu0 pu0Var, hu0 hu0Var) {
        boolean z;
        xl xlVarY = null;
        switch (hi2.a[hu0Var.ordinal()]) {
            case 1:
                wi2.v(this.f, null, new m7(this.i, this.h, pu0Var, this, null, (byte) 7), 1);
                return;
            case 2:
                ca caVar = this.g;
                if (caVar != null) {
                    gq0 gq0Var = (gq0) caVar.h;
                    synchronized (gq0Var.b) {
                        try {
                            synchronized (gq0Var.b) {
                                z = gq0Var.a;
                            }
                            if (!z) {
                                ArrayList arrayList = (ArrayList) gq0Var.c;
                                gq0Var.c = (ArrayList) gq0Var.d;
                                gq0Var.d = arrayList;
                                gq0Var.a = true;
                                int size = arrayList.size();
                                for (int i = 0; i < size; i++) {
                                    ((gv) arrayList.get(i)).h(nc2.a);
                                }
                                arrayList.clear();
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
                ll1 ll1Var = this.h;
                synchronized (ll1Var.c) {
                    if (ll1Var.t) {
                        ll1Var.t = false;
                        xlVarY = ll1Var.y();
                    }
                    break;
                }
                if (xlVarY != null) {
                    ((zl) xlVarY).h(nc2.a);
                    return;
                }
                return;
            case 3:
                ll1 ll1Var2 = this.h;
                synchronized (ll1Var2.c) {
                    ll1Var2.t = true;
                }
                return;
            case 4:
                this.h.x();
                return;
            case 5:
            case 6:
            case 7:
                return;
            default:
                dk.n();
                return;
        }
    }
}
