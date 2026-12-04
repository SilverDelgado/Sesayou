package defpackage;

import android.app.Application;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.util.Log;
import android.util.SparseArray;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import es.uma.seguridad.appbase.MainActivity;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ob0 implements ComponentCallbacks, View.OnCreateContextMenuListener, pu0, lf2, bg0, nq1 {
    public static final Object Y = new Object();
    public ob0 B;
    public int C;
    public int D;
    public String E;
    public boolean F;
    public boolean G;
    public boolean H;
    public boolean J;
    public ViewGroup K;
    public boolean L;
    public nb0 N;
    public boolean O;
    public boolean P;
    public String Q;
    public iu0 R;
    public su0 S;
    public final g21 T;
    public pq1 U;
    public c81 V;
    public final ArrayList W;
    public final lb0 X;
    public Bundle g;
    public SparseArray h;
    public Bundle i;
    public Bundle k;
    public ob0 l;
    public int n;
    public boolean p;
    public boolean q;
    public boolean r;
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;
    public boolean w;
    public int x;
    public dc0 y;
    public qb0 z;
    public int f = -1;
    public String j = UUID.randomUUID().toString();
    public String m = null;
    public Boolean o = null;
    public dc0 A = new dc0();
    public final boolean I = true;
    public boolean M = true;

    public ob0() {
        new y4(this, (byte) 6);
        this.R = iu0.j;
        this.T = new g21();
        new AtomicInteger();
        this.W = new ArrayList();
        this.X = new lb0(this);
        n();
    }

    public void A() {
        this.J = true;
    }

    public abstract void C();

    public abstract void D();

    public void E(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.A.Q();
        this.w = true;
        f();
    }

    public final Context F() {
        Context contextJ = j();
        if (contextJ != null) {
            return contextJ;
        }
        dk.g(this, " not attached to a context.", "Fragment ");
        return null;
    }

    public final void G(int i, int i2, int i3, int i4) {
        if (this.N == null && i == 0 && i2 == 0 && i3 == 0 && i4 == 0) {
            return;
        }
        c().b = i;
        c().c = i2;
        c().d = i3;
        c().e = i4;
    }

    public d91 a() {
        return new p00(this);
    }

    @Override // defpackage.nq1
    public final c81 b() {
        return (c81) this.V.h;
    }

    public final nb0 c() {
        nb0 nb0Var = this.N;
        if (nb0Var != null) {
            return nb0Var;
        }
        nb0 nb0Var2 = new nb0();
        Object obj = Y;
        nb0Var2.f = obj;
        nb0Var2.g = obj;
        nb0Var2.h = obj;
        nb0Var2.i = null;
        this.N = nb0Var2;
        return nb0Var2;
    }

    @Override // defpackage.bg0
    public final if2 d() {
        Application application = null;
        if (this.y == null) {
            dk.t("Can't access ViewModels from detached fragment");
            return null;
        }
        pq1 pq1Var = this.U;
        if (pq1Var != null) {
            return pq1Var;
        }
        for (Context applicationContext = F().getApplicationContext(); applicationContext instanceof ContextWrapper; applicationContext = ((ContextWrapper) applicationContext).getBaseContext()) {
            if (applicationContext instanceof Application) {
                application = (Application) applicationContext;
                break;
            }
        }
        if (application == null && dc0.J(3)) {
            Log.d("FragmentManager", "Could not find Application instance from Context " + F().getApplicationContext() + ", you will need CreationExtras to use AndroidViewModel with the default ViewModelProvider.Factory");
        }
        pq1 pq1Var2 = new pq1(application, this, this.k);
        this.U = pq1Var2;
        return pq1Var2;
    }

    @Override // defpackage.bg0
    public final a21 e() {
        Application application;
        Context applicationContext = F().getApplicationContext();
        while (true) {
            if (!(applicationContext instanceof ContextWrapper)) {
                application = null;
                break;
            }
            if (applicationContext instanceof Application) {
                application = (Application) applicationContext;
                break;
            }
            applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
        }
        if (application == null && dc0.J(3)) {
            Log.d("FragmentManager", "Could not find Application instance from Context " + F().getApplicationContext() + ", you will not be able to use AndroidViewModel with the default ViewModelProvider.Factory");
        }
        a21 a21Var = new a21(0);
        LinkedHashMap linkedHashMap = a21Var.a;
        if (application != null) {
            linkedHashMap.put(hf2.d, application);
        }
        linkedHashMap.put(vy0.o, this);
        linkedHashMap.put(vy0.p, this);
        Bundle bundle = this.k;
        if (bundle != null) {
            linkedHashMap.put(vy0.q, bundle);
        }
        return a21Var;
    }

    public final boolean equals(Object obj) {
        return this == obj;
    }

    @Override // defpackage.lf2
    public final kf2 f() {
        if (this.y == null) {
            dk.t("Can't access ViewModels from detached fragment");
            return null;
        }
        if (k() == 1) {
            dk.t("Calling getViewModelStore() before a Fragment reaches onCreate() when using setMaxLifecycle(INITIALIZED) is not supported");
            return null;
        }
        HashMap map = this.y.O.d;
        kf2 kf2Var = (kf2) map.get(this.j);
        if (kf2Var != null) {
            return kf2Var;
        }
        kf2 kf2Var2 = new kf2();
        map.put(this.j, kf2Var2);
        return kf2Var2;
    }

    @Override // defpackage.pu0
    public final su0 g() {
        return this.S;
    }

    public final MainActivity h() {
        qb0 qb0Var = this.z;
        if (qb0Var == null) {
            return null;
        }
        return qb0Var.F;
    }

    public final dc0 i() {
        if (this.z != null) {
            return this.A;
        }
        dk.g(this, " has not been attached yet.", "Fragment ");
        return null;
    }

    public final Context j() {
        qb0 qb0Var = this.z;
        if (qb0Var == null) {
            return null;
        }
        return qb0Var.G;
    }

    public final int k() {
        iu0 iu0Var = this.R;
        return (iu0Var == iu0.g || this.B == null) ? iu0Var.ordinal() : Math.min(iu0Var.ordinal(), this.B.k());
    }

    public final dc0 l() {
        dc0 dc0Var = this.y;
        if (dc0Var != null) {
            return dc0Var;
        }
        dk.g(this, " not associated with a fragment manager.", "Fragment ");
        return null;
    }

    public final String m(int i) {
        return F().getResources().getString(i);
    }

    public final void n() {
        this.S = new su0(this, true);
        this.V = new c81(new mq1(this, new v8((Object) this, (byte) 28)), (byte) 7);
        this.U = null;
        ArrayList arrayList = this.W;
        lb0 lb0Var = this.X;
        if (arrayList.contains(lb0Var)) {
            return;
        }
        if (this.f < 0) {
            arrayList.add(lb0Var);
            return;
        }
        ob0 ob0Var = lb0Var.a;
        ob0Var.V.o();
        vy0.p(ob0Var);
        Bundle bundle = ob0Var.g;
        ob0Var.V.p(bundle != null ? bundle.getBundle("registryState") : null);
    }

    public final void o() {
        n();
        this.Q = this.j;
        this.j = UUID.randomUUID().toString();
        this.p = false;
        this.q = false;
        this.s = false;
        this.t = false;
        this.v = false;
        this.x = 0;
        this.y = null;
        this.A = new dc0();
        this.z = null;
        this.C = 0;
        this.D = 0;
        this.E = null;
        this.F = false;
        this.G = false;
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        this.J = true;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public final void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        MainActivity mainActivityH = h();
        if (mainActivityH != null) {
            mainActivityH.onCreateContextMenu(contextMenu, view, contextMenuInfo);
        } else {
            dk.g(this, " not attached to an activity.", "Fragment ");
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        this.J = true;
    }

    public final boolean p() {
        return this.z != null && this.p;
    }

    public final boolean q() {
        if (this.F) {
            return true;
        }
        dc0 dc0Var = this.y;
        if (dc0Var != null) {
            ob0 ob0Var = this.B;
            dc0Var.getClass();
            if (ob0Var == null ? false : ob0Var.q()) {
                return true;
            }
        }
        return false;
    }

    public final boolean r() {
        return this.x > 0;
    }

    public void s() {
        this.J = true;
    }

    public void t(int i, int i2, Intent intent) {
        if (dc0.J(2)) {
            Log.v("FragmentManager", "Fragment " + this + " received the following in onActivityResult(): requestCode: " + i + " resultCode: " + i2 + " data: " + intent);
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append(getClass().getSimpleName());
        sb.append("{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} (");
        sb.append(this.j);
        if (this.C != 0) {
            sb.append(" id=0x");
            sb.append(Integer.toHexString(this.C));
        }
        if (this.E != null) {
            sb.append(" tag=");
            sb.append(this.E);
        }
        sb.append(")");
        return sb.toString();
    }

    public void u(MainActivity mainActivity) {
        this.J = true;
        qb0 qb0Var = this.z;
        if ((qb0Var == null ? null : qb0Var.F) != null) {
            this.J = true;
        }
    }

    public abstract void v(Bundle bundle);

    public void w() {
        this.J = true;
    }

    public void x() {
        this.J = true;
    }

    public LayoutInflater y(Bundle bundle) {
        qb0 qb0Var = this.z;
        if (qb0Var == null) {
            dk.t("onGetLayoutInflater() cannot be executed until the Fragment is attached to the FragmentManager.");
            return null;
        }
        MainActivity mainActivity = qb0Var.J;
        LayoutInflater layoutInflaterCloneInContext = mainActivity.getLayoutInflater().cloneInContext(mainActivity);
        layoutInflaterCloneInContext.setFactory2(this.A.f);
        return layoutInflaterCloneInContext;
    }

    public void z() {
        this.J = true;
    }

    public void B(Bundle bundle) {
    }
}
