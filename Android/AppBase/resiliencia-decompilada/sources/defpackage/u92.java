package defpackage;

import android.view.View;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class u92 implements kd0 {
    public final /* synthetic */ byte f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ u92(Object obj, Object obj2, byte b) {
        this.f = b;
        this.g = obj;
        this.h = obj2;
    }

    @Override // defpackage.kd0
    public final Object k(Object obj) {
        byte b = this.f;
        Object obj2 = this.h;
        Object obj3 = this.g;
        switch (b) {
            case 0:
                r92 r92Var = (r92) obj3;
                r92 r92Var2 = (r92) obj2;
                r92Var.j.add(r92Var2);
                return new u00(r92Var, r92Var2, (byte) 5);
            case 1:
                return new u00((r92) obj3, (m92) obj2, (byte) 6);
            case 2:
                yc2 yc2Var = (yc2) obj3;
                ((Long) obj).getClass();
                float f = yc2Var.e;
                yc2Var.e = 0.0f;
                ((kd0) obj2).k(Float.valueOf(f));
                return nc2.a;
            default:
                uh2 uh2Var = (uh2) obj3;
                View view = (View) obj2;
                dl0 dl0Var = uh2Var.u;
                if (uh2Var.t == 0) {
                    WeakHashMap weakHashMap = we2.a;
                    qe2.c(view, dl0Var);
                    if (view.isAttachedToWindow()) {
                        view.requestApplyInsets();
                    }
                    view.addOnAttachStateChangeListener(dl0Var);
                    xg2.a(view, dl0Var);
                }
                uh2Var.t++;
                return new u00(uh2Var, view, (byte) 8);
        }
    }
}
