package defpackage;

import android.app.Dialog;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.window.OnBackInvokedDispatcher;
import es.uma.seguridad.appbase.R;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public class pq extends Dialog implements pu0, n51, nq1 {
    public su0 f;
    public final c81 g;
    public final u22 h;
    public final u22 i;

    public pq(Context context, int i) {
        super(context, i);
        this.g = new c81(new mq1(this, new v8((Object) this, (byte) 28)), (byte) 7);
        final byte b = 0;
        this.h = new u22(new zc0(this) { // from class: oq
            public final /* synthetic */ pq g;

            {
                this.g = this;
            }

            @Override // defpackage.zc0
            public final Object a() {
                byte b2 = b;
                pq pqVar = this.g;
                switch (b2) {
                    case 0:
                        d10 d10Var = new d10();
                        pqVar.a().e(d10Var);
                        return d10Var;
                    default:
                        return new u81(new t(pqVar, (byte) 6));
                }
            }
        });
        final byte b2 = 1;
        this.i = new u22(new zc0(this) { // from class: oq
            public final /* synthetic */ pq g;

            {
                this.g = this;
            }

            @Override // defpackage.zc0
            public final Object a() {
                byte b3 = b2;
                pq pqVar = this.g;
                switch (b3) {
                    case 0:
                        d10 d10Var = new d10();
                        pqVar.a().e(d10Var);
                        return d10Var;
                    default:
                        return new u81(new t(pqVar, (byte) 6));
                }
            }
        });
    }

    public static final void f(pq pqVar) {
        super.onBackPressed();
    }

    @Override // defpackage.n51
    public final a4 a() {
        return d().b().c;
    }

    @Override // android.app.Dialog
    public final void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        view.getClass();
        e();
        super.addContentView(view, layoutParams);
    }

    @Override // defpackage.nq1
    public final c81 b() {
        return (c81) this.g.h;
    }

    public final su0 c() {
        su0 su0Var = this.f;
        if (su0Var != null) {
            return su0Var;
        }
        su0 su0Var2 = new su0(this, true);
        this.f = su0Var2;
        return su0Var2;
    }

    public final u81 d() {
        return (u81) this.i.getValue();
    }

    public final void e() {
        Window window = getWindow();
        window.getClass();
        View decorView = window.getDecorView();
        decorView.getClass();
        decorView.setTag(R.id.view_tree_lifecycle_owner, this);
        Window window2 = getWindow();
        window2.getClass();
        View decorView2 = window2.getDecorView();
        decorView2.getClass();
        decorView2.setTag(R.id.view_tree_on_back_pressed_dispatcher_owner, this);
        Window window3 = getWindow();
        window3.getClass();
        View decorView3 = window3.getDecorView();
        decorView3.getClass();
        decorView3.setTag(R.id.view_tree_saved_state_registry_owner, this);
        Window window4 = getWindow();
        window4.getClass();
        View decorView4 = window4.getDecorView();
        decorView4.getClass();
        decorView4.setTag(R.id.view_tree_navigation_event_dispatcher_owner, this);
    }

    @Override // defpackage.pu0
    public final su0 g() {
        return c();
    }

    @Override // android.app.Dialog
    public final void onBackPressed() {
        ((d10) this.h.getValue()).a();
    }

    @Override // android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (Build.VERSION.SDK_INT >= 33) {
            u81 u81VarD = d();
            OnBackInvokedDispatcher onBackInvokedDispatcher = getOnBackInvokedDispatcher();
            onBackInvokedDispatcher.getClass();
            u81VarD.c(onBackInvokedDispatcher);
        }
        this.g.p(bundle);
        c().d(hu0.ON_CREATE);
    }

    @Override // android.app.Dialog
    public final Bundle onSaveInstanceState() {
        Bundle bundleOnSaveInstanceState = super.onSaveInstanceState();
        bundleOnSaveInstanceState.getClass();
        this.g.q(bundleOnSaveInstanceState);
        return bundleOnSaveInstanceState;
    }

    @Override // android.app.Dialog
    public final void onStart() {
        super.onStart();
        c().d(hu0.ON_RESUME);
    }

    @Override // android.app.Dialog
    public final void onStop() {
        c().d(hu0.ON_DESTROY);
        this.f = null;
        super.onStop();
    }

    @Override // android.app.Dialog
    public final void setContentView(View view) {
        view.getClass();
        e();
        super.setContentView(view);
    }

    @Override // android.app.Dialog
    public final void setContentView(int i) {
        e();
        super.setContentView(i);
    }

    @Override // android.app.Dialog
    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        view.getClass();
        e();
        super.setContentView(view, layoutParams);
    }
}
