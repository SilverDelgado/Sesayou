package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewTreeObserver;
import es.uma.seguridad.appbase.R;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class b7 implements View.OnAttachStateChangeListener {
    public final /* synthetic */ byte f;
    public final /* synthetic */ Object g;

    public /* synthetic */ b7(Object obj, byte b) {
        this.f = b;
        this.g = obj;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        switch (this.f) {
            case 0:
                c7 c7Var = (c7) this.g;
                Context context = view.getContext();
                if (!c7Var.d) {
                    context.getApplicationContext().registerComponentCallbacks(c7Var.e);
                    c7Var.d = true;
                }
                break;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        byte b = this.f;
        Object obj = this.g;
        switch (b) {
            case 0:
                c7 c7Var = (c7) obj;
                Context context = view.getContext();
                if (c7Var.d) {
                    context.getApplicationContext().unregisterComponentCallbacks(c7Var.e);
                    c7Var.d = false;
                }
                break;
            case 1:
                qm qmVar = (qm) obj;
                ViewTreeObserver viewTreeObserver = qmVar.C;
                if (viewTreeObserver != null) {
                    if (!viewTreeObserver.isAlive()) {
                        qmVar.C = view.getViewTreeObserver();
                    }
                    qmVar.C.removeGlobalOnLayoutListener(qmVar.n);
                }
                view.removeOnAttachStateChangeListener(this);
                break;
            case 2:
                rz1 rz1Var = (rz1) obj;
                ViewTreeObserver viewTreeObserver2 = rz1Var.t;
                if (viewTreeObserver2 != null) {
                    if (!viewTreeObserver2.isAlive()) {
                        rz1Var.t = view.getViewTreeObserver();
                    }
                    rz1Var.t.removeGlobalOnLayoutListener(rz1Var.n);
                }
                view.removeOnAttachStateChangeListener(this);
                break;
            case 3:
                v vVar = (v) obj;
                for (Object obj2 : pv1.u(vVar.getParent(), af2.m)) {
                    if (obj2 instanceof View) {
                        View view2 = (View) obj2;
                        view2.getClass();
                        Object tag = view2.getTag(R.id.is_pooling_container_tag);
                        Boolean bool = tag instanceof Boolean ? (Boolean) tag : null;
                        if (bool != null ? bool.booleanValue() : false) {
                            break;
                        }
                    }
                }
                vVar.f();
                break;
            default:
                view.removeOnAttachStateChangeListener(this);
                ((pz1) obj).d(null);
                break;
        }
    }

    private final void a(View view) {
    }

    private final void b(View view) {
    }

    private final void c(View view) {
    }

    private final void d(View view) {
    }
}
