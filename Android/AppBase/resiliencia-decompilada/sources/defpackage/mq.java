package defpackage;

import android.app.Application;
import android.app.PictureInPictureUiState;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.Trace;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import es.uma.seguridad.appbase.MainActivity;
import es.uma.seguridad.appbase.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class mq extends lq implements lf2, bg0, nq1, n51 {
    public final uu g;
    public final ke h;
    public final c81 i;
    public kf2 j;
    public final iq k;
    public final u22 l;
    public final kq m;
    public final CopyOnWriteArrayList n;
    public final CopyOnWriteArrayList o;
    public final CopyOnWriteArrayList p;
    public final CopyOnWriteArrayList q;
    public final CopyOnWriteArrayList r;
    public final CopyOnWriteArrayList s;
    public final CopyOnWriteArrayList t;
    public boolean u;
    public boolean v;
    public final u22 w;
    public final u22 x;
    public final u22 y;

    public mq() {
        uu uuVar = new uu();
        this.g = uuVar;
        final MainActivity mainActivity = (MainActivity) this;
        final byte b = 1;
        this.h = new ke(new bq(mainActivity, b));
        c81 c81Var = new c81(new mq1(this, new v8((Object) this, (byte) 28)), (byte) 7);
        this.i = c81Var;
        this.k = new iq(mainActivity);
        this.l = new u22(new cq(mainActivity, b));
        new AtomicInteger();
        this.m = new kq(mainActivity);
        this.n = new CopyOnWriteArrayList();
        this.o = new CopyOnWriteArrayList();
        this.p = new CopyOnWriteArrayList();
        this.q = new CopyOnWriteArrayList();
        this.r = new CopyOnWriteArrayList();
        this.s = new CopyOnWriteArrayList();
        this.t = new CopyOnWriteArrayList();
        this.w = new u22(new cq(mainActivity, (byte) 2));
        su0 su0Var = this.f;
        if (su0Var == null) {
            dk.t("getLifecycle() returned null in ComponentActivity's constructor. Please make sure you are lazily constructing your Lifecycle in the first call to getLifecycle() rather than relying on field initialization.");
            throw null;
        }
        final byte b2 = 0;
        su0Var.a(new nu0() { // from class: eq
            @Override // defpackage.nu0
            public final void p(pu0 pu0Var, hu0 hu0Var) {
                Window window;
                View viewPeekDecorView;
                byte b3 = b2;
                MainActivity mainActivity2 = mainActivity;
                switch (b3) {
                    case 0:
                        if (hu0Var == hu0.ON_STOP && (window = mainActivity2.getWindow()) != null && (viewPeekDecorView = window.peekDecorView()) != null) {
                            viewPeekDecorView.cancelPendingInputEvents();
                            break;
                        }
                        break;
                    default:
                        if (hu0Var == hu0.ON_DESTROY) {
                            mainActivity2.g.b = null;
                            if (!mainActivity2.isChangingConfigurations()) {
                                mainActivity2.f().a();
                            }
                            iq iqVar = mainActivity2.k;
                            MainActivity mainActivity3 = iqVar.i;
                            mainActivity3.getWindow().getDecorView().removeCallbacks(iqVar);
                            mainActivity3.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(iqVar);
                        }
                        break;
                }
            }
        });
        this.f.a(new nu0() { // from class: eq
            @Override // defpackage.nu0
            public final void p(pu0 pu0Var, hu0 hu0Var) {
                Window window;
                View viewPeekDecorView;
                byte b3 = b;
                MainActivity mainActivity2 = mainActivity;
                switch (b3) {
                    case 0:
                        if (hu0Var == hu0.ON_STOP && (window = mainActivity2.getWindow()) != null && (viewPeekDecorView = window.peekDecorView()) != null) {
                            viewPeekDecorView.cancelPendingInputEvents();
                            break;
                        }
                        break;
                    default:
                        if (hu0Var == hu0.ON_DESTROY) {
                            mainActivity2.g.b = null;
                            if (!mainActivity2.isChangingConfigurations()) {
                                mainActivity2.f().a();
                            }
                            iq iqVar = mainActivity2.k;
                            MainActivity mainActivity3 = iqVar.i;
                            mainActivity3.getWindow().getDecorView().removeCallbacks(iqVar);
                            mainActivity3.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(iqVar);
                        }
                        break;
                }
            }
        });
        this.f.a(new ql1(mainActivity, b));
        c81Var.o();
        vy0.p(this);
        ((c81) c81Var.h).r("android:support:activity-result", new fq(mainActivity, b2));
        gq gqVar = new gq(mainActivity, b2);
        mq mqVar = uuVar.b;
        if (mqVar != null) {
            gqVar.a(mqVar);
        }
        uuVar.a.add(gqVar);
        this.x = new u22(new cq(mainActivity, (byte) 3));
        this.y = new u22(new cq(mainActivity, (byte) 4));
    }

    public static final void j(MainActivity mainActivity) {
        try {
            super.onBackPressed();
        } catch (IllegalStateException e) {
            if (!sm.d(e.getMessage(), "Can not perform this action after onSaveInstanceState")) {
                throw e;
            }
        } catch (NullPointerException e2) {
            if (!sm.d(e2.getMessage(), "Attempt to invoke virtual method 'android.os.Handler android.app.FragmentHostCallback.getHandler()' on a null object reference")) {
                throw e2;
            }
        }
    }

    @Override // defpackage.n51
    public final a4 a() {
        return h().b().c;
    }

    @Override // android.app.Activity
    public final void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        i();
        View decorView = getWindow().getDecorView();
        decorView.getClass();
        this.k.a(decorView);
        super.addContentView(view, layoutParams);
    }

    @Override // defpackage.nq1
    public final c81 b() {
        return (c81) this.i.h;
    }

    @Override // defpackage.bg0
    public final if2 d() {
        return (if2) this.x.getValue();
    }

    @Override // defpackage.bg0
    public final a21 e() {
        a21 a21Var = new a21(0);
        Application application = getApplication();
        LinkedHashMap linkedHashMap = a21Var.a;
        if (application != null) {
            linkedHashMap.put(hf2.d, getApplication());
        }
        linkedHashMap.put(vy0.o, this);
        linkedHashMap.put(vy0.p, this);
        Intent intent = getIntent();
        Bundle extras = intent != null ? intent.getExtras() : null;
        if (extras != null) {
            linkedHashMap.put(vy0.q, extras);
        }
        return a21Var;
    }

    @Override // defpackage.lf2
    public final kf2 f() {
        if (getApplication() == null) {
            dk.t("Your activity is not yet attached to the Application instance. You can't request ViewModel before onCreate call.");
            return null;
        }
        kf2 kf2Var = this.j;
        if (kf2Var == null) {
            hq hqVar = (hq) getLastNonConfigurationInstance();
            if (hqVar != null) {
                this.j = hqVar.a;
            }
            kf2Var = this.j;
            if (kf2Var == null) {
                kf2Var = new kf2();
                this.j = kf2Var;
            }
        }
        kf2Var.getClass();
        return kf2Var;
    }

    @Override // defpackage.pu0
    public final su0 g() {
        return this.f;
    }

    public final u81 h() {
        return (u81) this.y.getValue();
    }

    public final void i() {
        View decorView = getWindow().getDecorView();
        decorView.getClass();
        decorView.setTag(R.id.view_tree_lifecycle_owner, this);
        View decorView2 = getWindow().getDecorView();
        decorView2.getClass();
        decorView2.setTag(R.id.view_tree_view_model_store_owner, this);
        View decorView3 = getWindow().getDecorView();
        decorView3.getClass();
        decorView3.setTag(R.id.view_tree_saved_state_registry_owner, this);
        View decorView4 = getWindow().getDecorView();
        decorView4.getClass();
        decorView4.setTag(R.id.view_tree_on_back_pressed_dispatcher_owner, this);
        View decorView5 = getWindow().getDecorView();
        decorView5.getClass();
        decorView5.setTag(R.id.report_drawn, this);
        View decorView6 = getWindow().getDecorView();
        decorView6.getClass();
        decorView6.setTag(R.id.view_tree_navigation_event_dispatcher_owner, this);
    }

    @Override // android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        if (this.m.a(i, i2, intent)) {
            return;
        }
        super.onActivityResult(i, i2, intent);
    }

    @Override // android.app.Activity
    public final void onBackPressed() {
        ((d10) this.w.getValue()).a();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        configuration.getClass();
        super.onConfigurationChanged(configuration);
        Iterator it = this.n.iterator();
        it.getClass();
        while (it.hasNext()) {
            ((hu) it.next()).accept(configuration);
        }
    }

    @Override // defpackage.lq, android.app.Activity
    public void onCreate(Bundle bundle) {
        this.i.p(bundle);
        uu uuVar = this.g;
        uuVar.getClass();
        uuVar.b = this;
        Iterator it = uuVar.a.iterator();
        while (it.hasNext()) {
            ((gq) it.next()).a(this);
        }
        super.onCreate(bundle);
        int i = tm1.g;
        rm1.b(this);
        getPackageManager().hasSystemFeature("android.software.picture_in_picture");
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean onCreatePanelMenu(int i, Menu menu) {
        menu.getClass();
        if (i != 0) {
            return true;
        }
        super.onCreatePanelMenu(i, menu);
        getMenuInflater();
        Iterator it = ((CopyOnWriteArrayList) this.h.i).iterator();
        while (it.hasNext()) {
            ((wb0) it.next()).a.k();
        }
        return true;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i, MenuItem menuItem) {
        menuItem.getClass();
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        if (i != 0) {
            return false;
        }
        Iterator it = ((CopyOnWriteArrayList) this.h.i).iterator();
        while (it.hasNext()) {
            if (((wb0) it.next()).a.p()) {
                return true;
            }
        }
        return false;
    }

    @Override // android.app.Activity
    public final void onMultiWindowModeChanged(boolean z, Configuration configuration) {
        configuration.getClass();
        this.u = true;
        try {
            super.onMultiWindowModeChanged(z, configuration);
            this.u = false;
            Iterator it = this.q.iterator();
            it.getClass();
            while (it.hasNext()) {
                ((hu) it.next()).accept(new w11(z));
            }
        } catch (Throwable th) {
            this.u = false;
            throw th;
        }
    }

    @Override // android.app.Activity
    public final void onNewIntent(Intent intent) {
        intent.getClass();
        super.onNewIntent(intent);
        Iterator it = this.p.iterator();
        it.getClass();
        while (it.hasNext()) {
            ((hu) it.next()).accept(intent);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final void onPanelClosed(int i, Menu menu) {
        menu.getClass();
        Iterator it = ((CopyOnWriteArrayList) this.h.i).iterator();
        while (it.hasNext()) {
            ((wb0) it.next()).a.q();
        }
        super.onPanelClosed(i, menu);
    }

    @Override // android.app.Activity
    public final void onPictureInPictureModeChanged(boolean z, Configuration configuration) {
        configuration.getClass();
        this.v = true;
        try {
            super.onPictureInPictureModeChanged(z, configuration);
            this.v = false;
            Iterator it = this.r.iterator();
            it.getClass();
            while (it.hasNext()) {
                ((hu) it.next()).accept(new lf1(z));
            }
        } catch (Throwable th) {
            this.v = false;
            throw th;
        }
    }

    @Override // android.app.Activity
    public final void onPictureInPictureUiStateChanged(PictureInPictureUiState pictureInPictureUiState) {
        sw0 sw0Var;
        pictureInPictureUiState.getClass();
        super.onPictureInPictureUiStateChanged(pictureInPictureUiState);
        int i = Build.VERSION.SDK_INT;
        byte b = 6;
        if (i >= 35) {
            pictureInPictureUiState.isStashed();
            pictureInPictureUiState.isTransitioningToPip();
            sw0Var = new sw0(b);
        } else if (i >= 31) {
            pictureInPictureUiState.isStashed();
            sw0Var = new sw0(b);
        } else {
            sw0Var = new sw0(b);
        }
        Iterator it = this.s.iterator();
        it.getClass();
        while (it.hasNext()) {
            ((hu) it.next()).accept(sw0Var);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean onPreparePanel(int i, View view, Menu menu) {
        menu.getClass();
        if (i != 0) {
            return true;
        }
        super.onPreparePanel(i, view, menu);
        Iterator it = ((CopyOnWriteArrayList) this.h.i).iterator();
        while (it.hasNext()) {
            ((wb0) it.next()).a.t();
        }
        return true;
    }

    @Override // android.app.Activity
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        strArr.getClass();
        iArr.getClass();
        if (this.m.a(i, -1, new Intent().putExtra("androidx.activity.result.contract.extra.PERMISSIONS", strArr).putExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS", iArr))) {
            return;
        }
        super.onRequestPermissionsResult(i, strArr, iArr);
    }

    @Override // android.app.Activity
    public final Object onRetainNonConfigurationInstance() {
        hq hqVar;
        kf2 kf2Var = this.j;
        if (kf2Var == null && (hqVar = (hq) getLastNonConfigurationInstance()) != null) {
            kf2Var = hqVar.a;
        }
        if (kf2Var == null) {
            return null;
        }
        hq hqVar2 = new hq();
        hqVar2.a = kf2Var;
        return hqVar2;
    }

    @Override // defpackage.lq, android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        bundle.getClass();
        su0 su0Var = this.f;
        if (su0Var != null) {
            su0Var.g(iu0.h);
        }
        super.onSaveInstanceState(bundle);
        this.i.q(bundle);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks2
    public final void onTrimMemory(int i) {
        super.onTrimMemory(i);
        Iterator it = this.o.iterator();
        it.getClass();
        while (it.hasNext()) {
            ((hu) it.next()).accept(Integer.valueOf(i));
        }
    }

    @Override // android.app.Activity
    public final void onUserLeaveHint() {
        super.onUserLeaveHint();
        Iterator it = this.t.iterator();
        it.getClass();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
    }

    @Override // android.app.Activity
    public final void reportFullyDrawn() {
        try {
            if (na1.l()) {
                na1.d("reportFullyDrawn() for ComponentActivity");
            }
            super.reportFullyDrawn();
            yc0 yc0Var = (yc0) this.l.getValue();
            synchronized (yc0Var.a) {
                try {
                    yc0Var.b = true;
                    ArrayList arrayList = yc0Var.c;
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        ((zc0) obj).a();
                    }
                    yc0Var.c.clear();
                } catch (Throwable th) {
                    throw th;
                }
            }
            Trace.endSection();
        } catch (Throwable th2) {
            Trace.endSection();
            throw th2;
        }
    }

    @Override // android.app.Activity
    public final void setContentView(int i) {
        i();
        View decorView = getWindow().getDecorView();
        decorView.getClass();
        this.k.a(decorView);
        super.setContentView(i);
    }

    @Override // android.app.Activity
    public final void startActivityForResult(Intent intent, int i) {
        intent.getClass();
        super.startActivityForResult(intent, i);
    }

    @Override // android.app.Activity
    public final void startIntentSenderForResult(IntentSender intentSender, int i, Intent intent, int i2, int i3, int i4) throws IntentSender.SendIntentException {
        intentSender.getClass();
        super.startIntentSenderForResult(intentSender, i, intent, i2, i3, i4);
    }

    @Override // android.app.Activity
    public final void startActivityForResult(Intent intent, int i, Bundle bundle) {
        intent.getClass();
        super.startActivityForResult(intent, i, bundle);
    }

    @Override // android.app.Activity
    public final void startIntentSenderForResult(IntentSender intentSender, int i, Intent intent, int i2, int i3, int i4, Bundle bundle) throws IntentSender.SendIntentException {
        intentSender.getClass();
        super.startIntentSenderForResult(intentSender, i, intent, i2, i3, i4, bundle);
    }

    @Override // android.app.Activity
    public void setContentView(View view) {
        i();
        View decorView = getWindow().getDecorView();
        decorView.getClass();
        this.k.a(decorView);
        super.setContentView(view);
    }

    @Override // android.app.Activity
    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        i();
        View decorView = getWindow().getDecorView();
        decorView.getClass();
        this.k.a(decorView);
        super.setContentView(view, layoutParams);
    }

    @Override // android.app.Activity
    public final void onMultiWindowModeChanged(boolean z) {
        if (this.u) {
            return;
        }
        Iterator it = this.q.iterator();
        it.getClass();
        while (it.hasNext()) {
            ((hu) it.next()).accept(new w11(z));
        }
    }

    @Override // android.app.Activity
    public final void onPictureInPictureModeChanged(boolean z) {
        if (this.v) {
            return;
        }
        Iterator it = this.r.iterator();
        it.getClass();
        while (it.hasNext()) {
            ((hu) it.next()).accept(new lf1(z));
        }
    }
}
