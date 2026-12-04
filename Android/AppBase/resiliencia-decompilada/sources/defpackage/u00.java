package defpackage;

import android.view.View;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class u00 implements q10 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ u00(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // defpackage.q10
    public final void a() {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((w31) obj2).p.f((s00) obj);
                break;
            case 1:
                ((ak0) obj2).a.j((yj0) obj);
                break;
            case 2:
                ((pt0) obj2).h.k(obj);
                break;
            case 3:
                Iterator it = ((List) ((wz1) obj2).getValue()).iterator();
                while (it.hasNext()) {
                    ((lr) obj).b().c((w31) it.next());
                }
                break;
            case 4:
                d31 d31Var = (d31) obj2;
                yi1 yi1Var = (yi1) d31Var.getValue();
                if (yi1Var != null) {
                    xi1 xi1Var = new xi1(yi1Var);
                    f21 f21Var = (f21) obj;
                    if (f21Var != null) {
                        f21Var.b(xi1Var);
                    }
                    d31Var.setValue(null);
                }
                break;
            case 5:
                ((r92) obj2).j.remove((r92) obj);
                break;
            case 6:
                r92 r92Var = (r92) obj2;
                r92Var.getClass();
                l92 l92Var = (l92) ((m92) obj).b.getValue();
                if (l92Var != null) {
                    r92Var.i.remove(l92Var.f);
                }
                break;
            case 7:
                ((r92) obj2).i.remove((p92) obj);
                break;
            default:
                uh2 uh2Var = (uh2) obj2;
                View view = (View) obj;
                int i = uh2Var.t - 1;
                uh2Var.t = i;
                if (i == 0) {
                    WeakHashMap weakHashMap = we2.a;
                    qe2.c(view, null);
                    xg2.a(view, null);
                    view.removeOnAttachStateChangeListener(uh2Var.u);
                }
                break;
        }
    }
}
