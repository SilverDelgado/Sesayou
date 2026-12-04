package defpackage;

import android.content.res.Resources;
import android.os.BadParcelableException;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import es.uma.seguridad.appbase.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class jc0 {
    public final sk0 a;
    public final a4 b;
    public final ob0 c;
    public boolean d = false;
    public int e = -1;

    public jc0(sk0 sk0Var, a4 a4Var, ClassLoader classLoader, xb0 xb0Var, Bundle bundle) {
        this.a = sk0Var;
        this.b = a4Var;
        ic0 ic0Var = (ic0) bundle.getParcelable("state");
        ob0 ob0VarA = xb0Var.a(ic0Var.f);
        ob0VarA.j = ic0Var.g;
        ob0VarA.s = ic0Var.h;
        ob0VarA.u = ic0Var.i;
        ob0VarA.v = true;
        ob0VarA.C = ic0Var.j;
        ob0VarA.D = ic0Var.k;
        ob0VarA.E = ic0Var.l;
        ob0VarA.H = ic0Var.m;
        ob0VarA.q = ic0Var.n;
        ob0VarA.G = ic0Var.o;
        ob0VarA.F = ic0Var.p;
        ob0VarA.R = iu0.values()[ic0Var.q];
        ob0VarA.m = ic0Var.r;
        ob0VarA.n = ic0Var.s;
        ob0VarA.M = ic0Var.t;
        this.c = ob0VarA;
        ob0VarA.g = bundle;
        Bundle bundle2 = bundle.getBundle("arguments");
        if (bundle2 != null) {
            bundle2.setClassLoader(classLoader);
        }
        dc0 dc0Var = ob0VarA.y;
        if (dc0Var != null && dc0Var.O()) {
            dk.t("Fragment already added and state has been saved");
            throw null;
        }
        ob0VarA.k = bundle2;
        if (dc0.J(2)) {
            Log.v("FragmentManager", "Instantiated fragment " + ob0VarA);
        }
    }

    public final void a() {
        boolean zJ = dc0.J(3);
        ob0 ob0Var = this.c;
        if (zJ) {
            Log.d("FragmentManager", "moveto ACTIVITY_CREATED: " + ob0Var);
        }
        Bundle bundle = ob0Var.g;
        if (bundle != null) {
            bundle.getBundle("savedInstanceState");
        }
        ob0Var.A.Q();
        ob0Var.f = 3;
        ob0Var.J = false;
        ob0Var.s();
        if (!ob0Var.J) {
            dk.f(ob0Var, " did not call through to super.onActivityCreated()");
            return;
        }
        if (dc0.J(3)) {
            Log.d("FragmentManager", "moveto RESTORE_VIEW_STATE: " + ob0Var);
        }
        ob0Var.g = null;
        dc0 dc0Var = ob0Var.A;
        dc0Var.H = false;
        dc0Var.I = false;
        dc0Var.O.g = false;
        dc0Var.u(4);
        this.a.p(ob0Var, false);
    }

    public final void b() {
        jc0 jc0Var;
        boolean zJ = dc0.J(3);
        ob0 ob0Var = this.c;
        if (zJ) {
            Log.d("FragmentManager", "moveto ATTACHED: " + ob0Var);
        }
        ob0 ob0Var2 = ob0Var.l;
        a4 a4Var = this.b;
        if (ob0Var2 != null) {
            jc0Var = (jc0) ((HashMap) a4Var.g).get(ob0Var2.j);
            if (jc0Var == null) {
                StringBuilder sb = new StringBuilder("Fragment ");
                sb.append(ob0Var);
                ob0 ob0Var3 = ob0Var.l;
                sb.append(" declared target fragment ");
                sb.append(ob0Var3);
                sb.append(" that does not belong to this FragmentManager!");
                throw new IllegalStateException(sb.toString());
            }
            ob0Var.m = ob0Var.l.j;
            ob0Var.l = null;
        } else {
            String str = ob0Var.m;
            if (str != null) {
                jc0Var = (jc0) ((HashMap) a4Var.g).get(str);
                if (jc0Var == null) {
                    StringBuilder sb2 = new StringBuilder("Fragment ");
                    sb2.append(ob0Var);
                    sb2.append(" declared target fragment ");
                    dk.t(hz1.p(sb2, ob0Var.m, " that does not belong to this FragmentManager!"));
                    return;
                }
            } else {
                jc0Var = null;
            }
        }
        if (jc0Var != null) {
            jc0Var.j();
        }
        dc0 dc0Var = ob0Var.y;
        ob0Var.z = dc0Var.w;
        ob0Var.B = dc0Var.y;
        sk0 sk0Var = this.a;
        sk0Var.v(ob0Var, false);
        ArrayList arrayList = ob0Var.W;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ob0 ob0Var4 = ((lb0) obj).a;
            ob0Var4.V.o();
            vy0.p(ob0Var4);
            Bundle bundle = ob0Var4.g;
            ob0Var4.V.p(bundle != null ? bundle.getBundle("registryState") : null);
        }
        arrayList.clear();
        ob0Var.A.b(ob0Var.z, ob0Var.a(), ob0Var);
        ob0Var.f = 0;
        ob0Var.J = false;
        ob0Var.u(ob0Var.z.G);
        if (!ob0Var.J) {
            dk.f(ob0Var, " did not call through to super.onAttach()");
            return;
        }
        Iterator it = ob0Var.y.p.iterator();
        while (it.hasNext()) {
            ((gc0) it.next()).a();
        }
        dc0 dc0Var2 = ob0Var.A;
        dc0Var2.H = false;
        dc0Var2.I = false;
        dc0Var2.O.g = false;
        dc0Var2.u(0);
        sk0Var.q(ob0Var, false);
    }

    public final int c() {
        bz bzVar;
        ob0 ob0Var = this.c;
        if (ob0Var.y == null) {
            return ob0Var.f;
        }
        int iMin = this.e;
        int iOrdinal = ob0Var.R.ordinal();
        if (iOrdinal == 1) {
            iMin = Math.min(iMin, 0);
        } else if (iOrdinal == 2) {
            iMin = Math.min(iMin, 1);
        } else if (iOrdinal == 3) {
            iMin = Math.min(iMin, 5);
        } else if (iOrdinal != 4) {
            iMin = Math.min(iMin, -1);
        }
        if (ob0Var.s) {
            boolean z = ob0Var.t;
            int i = this.e;
            if (z) {
                iMin = Math.max(i, 2);
            } else {
                iMin = i < 4 ? Math.min(iMin, ob0Var.f) : Math.min(iMin, 1);
            }
        }
        if (ob0Var.u && ob0Var.K == null) {
            iMin = Math.min(iMin, 4);
        }
        if (!ob0Var.p) {
            iMin = Math.min(iMin, 1);
        }
        ViewGroup viewGroup = ob0Var.K;
        if (viewGroup != null) {
            ob0Var.l().H().getClass();
            Object tag = viewGroup.getTag(R.id.special_effects_controller_view_tag);
            if (tag instanceof bz) {
                bzVar = (bz) tag;
            } else {
                bzVar = new bz(viewGroup);
                viewGroup.setTag(R.id.special_effects_controller_view_tag, bzVar);
            }
            Iterator it = bzVar.b.iterator();
            if (it.hasNext()) {
                throw null;
            }
            Iterator it2 = bzVar.c.iterator();
            if (it2.hasNext()) {
                throw null;
            }
        }
        if (ob0Var.q) {
            iMin = ob0Var.r() ? Math.min(iMin, 1) : Math.min(iMin, -1);
        }
        if (ob0Var.L && ob0Var.f < 5) {
            iMin = Math.min(iMin, 4);
        }
        if (ob0Var.r) {
            iMin = Math.max(iMin, 3);
        }
        if (dc0.J(2)) {
            Log.v("FragmentManager", "computeExpectedState() of " + iMin + " for " + ob0Var);
        }
        return iMin;
    }

    public final void d() {
        Bundle bundle;
        boolean zJ = dc0.J(3);
        ob0 ob0Var = this.c;
        if (zJ) {
            Log.d("FragmentManager", "moveto CREATED: " + ob0Var);
        }
        Bundle bundle2 = ob0Var.g;
        Bundle bundle3 = bundle2 != null ? bundle2.getBundle("savedInstanceState") : null;
        if (ob0Var.P) {
            ob0Var.f = 1;
            Bundle bundle4 = ob0Var.g;
            if (bundle4 == null || (bundle = bundle4.getBundle("childFragmentManager")) == null) {
                return;
            }
            ob0Var.A.W(bundle);
            dc0 dc0Var = ob0Var.A;
            dc0Var.H = false;
            dc0Var.I = false;
            dc0Var.O.g = false;
            dc0Var.u(1);
            return;
        }
        sk0 sk0Var = this.a;
        sk0Var.w(ob0Var, false);
        ob0Var.A.Q();
        ob0Var.f = 1;
        ob0Var.J = false;
        ob0Var.S.a(new mb0());
        ob0Var.v(bundle3);
        ob0Var.P = true;
        if (!ob0Var.J) {
            dk.f(ob0Var, " did not call through to super.onCreate()");
        } else {
            ob0Var.S.d(hu0.ON_CREATE);
            sk0Var.r(ob0Var, false);
        }
    }

    public final void e() {
        String resourceName;
        ob0 ob0Var = this.c;
        if (ob0Var.s) {
            return;
        }
        if (dc0.J(3)) {
            Log.d("FragmentManager", "moveto CREATE_VIEW: " + ob0Var);
        }
        Bundle bundle = ob0Var.g;
        ViewGroup viewGroup = null;
        Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
        LayoutInflater layoutInflaterY = ob0Var.y(bundle2);
        ViewGroup viewGroup2 = ob0Var.K;
        if (viewGroup2 != null) {
            viewGroup = viewGroup2;
        } else {
            int i = ob0Var.D;
            if (i != 0) {
                if (i == -1) {
                    throw new IllegalArgumentException("Cannot create fragment " + ob0Var + " for a container view with no id");
                }
                viewGroup = (ViewGroup) ob0Var.y.x.H(i);
                if (viewGroup == null) {
                    if (!ob0Var.v && !ob0Var.u) {
                        try {
                            resourceName = ob0Var.F().getResources().getResourceName(ob0Var.D);
                        } catch (Resources.NotFoundException unused) {
                            resourceName = "unknown";
                        }
                        throw new IllegalArgumentException("No view found for id 0x" + Integer.toHexString(ob0Var.D) + " (" + resourceName + ") for fragment " + ob0Var);
                    }
                } else if (!(viewGroup instanceof rb0)) {
                    kc0 kc0Var = lc0.a;
                    lc0.b(new hc0(ob0Var, "Attempting to add fragment " + ob0Var + " to container " + viewGroup + " which is not a FragmentContainerView"));
                    lc0.a(ob0Var).getClass();
                }
            }
        }
        ob0Var.K = viewGroup;
        ob0Var.E(layoutInflaterY, viewGroup, bundle2);
        ob0Var.f = 2;
    }

    public final void f() {
        ob0 ob0VarJ;
        boolean zJ = dc0.J(3);
        ob0 ob0Var = this.c;
        if (zJ) {
            Log.d("FragmentManager", "movefrom CREATED: " + ob0Var);
        }
        int i = 0;
        boolean z = ob0Var.q && !ob0Var.r();
        a4 a4Var = this.b;
        if (z) {
            a4Var.C(ob0Var.j, null);
        }
        if (!z) {
            fc0 fc0Var = (fc0) a4Var.i;
            if (!((fc0Var.b.containsKey(ob0Var.j) && fc0Var.e) ? fc0Var.f : true)) {
                String str = ob0Var.m;
                if (str != null && (ob0VarJ = a4Var.j(str)) != null && ob0VarJ.H) {
                    ob0Var.l = ob0VarJ;
                }
                ob0Var.f = 0;
                return;
            }
        }
        qb0 qb0Var = ob0Var.z;
        boolean z2 = qb0Var != null ? ((fc0) a4Var.i).f : !qb0Var.G.isChangingConfigurations();
        if (z || z2) {
            ((fc0) a4Var.i).e(ob0Var, false);
        }
        ob0Var.A.l();
        ob0Var.S.d(hu0.ON_DESTROY);
        ob0Var.f = 0;
        ob0Var.P = false;
        ob0Var.J = true;
        this.a.s(ob0Var, false);
        ArrayList arrayListS = a4Var.s();
        int size = arrayListS.size();
        while (i < size) {
            Object obj = arrayListS.get(i);
            i++;
            jc0 jc0Var = (jc0) obj;
            if (jc0Var != null) {
                ob0 ob0Var2 = jc0Var.c;
                if (ob0Var.j.equals(ob0Var2.m)) {
                    ob0Var2.l = ob0Var;
                    ob0Var2.m = null;
                }
            }
        }
        String str2 = ob0Var.m;
        if (str2 != null) {
            ob0Var.l = a4Var.j(str2);
        }
        a4Var.y(this);
    }

    public final void g() {
        boolean zJ = dc0.J(3);
        ob0 ob0Var = this.c;
        if (zJ) {
            Log.d("FragmentManager", "movefrom CREATE_VIEW: " + ob0Var);
        }
        ob0Var.A.u(1);
        ob0Var.f = 1;
        ob0Var.J = false;
        ob0Var.w();
        if (!ob0Var.J) {
            dk.f(ob0Var, " did not call through to super.onDestroyView()");
            return;
        }
        ez1 ez1Var = ((hw0) sk0.E(ob0Var).h).b;
        if (ez1Var.f() > 0) {
            ez1Var.g(0).getClass();
            h81.m();
            return;
        }
        ob0Var.w = false;
        this.a.B(ob0Var, false);
        ob0Var.K = null;
        ob0Var.T.f(null);
        ob0Var.t = false;
    }

    public final void h() {
        boolean zJ = dc0.J(3);
        ob0 ob0Var = this.c;
        if (zJ) {
            Log.d("FragmentManager", "movefrom ATTACHED: " + ob0Var);
        }
        ob0Var.f = -1;
        ob0Var.J = false;
        ob0Var.x();
        if (!ob0Var.J) {
            dk.f(ob0Var, " did not call through to super.onDetach()");
            return;
        }
        dc0 dc0Var = ob0Var.A;
        if (!dc0Var.J) {
            dc0Var.l();
            ob0Var.A = new dc0();
        }
        this.a.t(ob0Var, false);
        ob0Var.f = -1;
        ob0Var.z = null;
        ob0Var.B = null;
        ob0Var.y = null;
        if (!ob0Var.q || ob0Var.r()) {
            fc0 fc0Var = (fc0) this.b.i;
            if (!((fc0Var.b.containsKey(ob0Var.j) && fc0Var.e) ? fc0Var.f : true)) {
                return;
            }
        }
        if (dc0.J(3)) {
            Log.d("FragmentManager", "initState called for fragment: " + ob0Var);
        }
        ob0Var.o();
    }

    public final void i() {
        ob0 ob0Var = this.c;
        if (ob0Var.s && ob0Var.t && !ob0Var.w) {
            if (dc0.J(3)) {
                Log.d("FragmentManager", "moveto CREATE_VIEW: " + ob0Var);
            }
            Bundle bundle = ob0Var.g;
            Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
            ob0Var.E(ob0Var.y(bundle2), null, bundle2);
        }
    }

    public final void j() {
        a4 a4Var = this.b;
        boolean z = this.d;
        ob0 ob0Var = this.c;
        if (z) {
            if (dc0.J(2)) {
                Log.v("FragmentManager", "Ignoring re-entrant call to moveToExpectedState() for " + ob0Var);
                return;
            }
            return;
        }
        try {
            this.d = true;
            boolean z2 = false;
            while (true) {
                int iC = c();
                int i = ob0Var.f;
                if (iC == i) {
                    if (!z2 && i == -1 && ob0Var.q && !ob0Var.r()) {
                        if (dc0.J(3)) {
                            Log.d("FragmentManager", "Cleaning up state of never attached fragment: " + ob0Var);
                        }
                        ((fc0) a4Var.i).e(ob0Var, true);
                        a4Var.y(this);
                        if (dc0.J(3)) {
                            Log.d("FragmentManager", "initState called for fragment: " + ob0Var);
                        }
                        ob0Var.o();
                    }
                    if (ob0Var.O) {
                        dc0 dc0Var = ob0Var.y;
                        if (dc0Var != null && ob0Var.p && dc0.K(ob0Var)) {
                            dc0Var.G = true;
                        }
                        ob0Var.O = false;
                        ob0Var.A.o();
                    }
                    return;
                }
                if (iC <= i) {
                    switch (i - 1) {
                        case -1:
                            h();
                            break;
                        case 0:
                            f();
                            break;
                        case 1:
                            g();
                            ob0Var.f = 1;
                            break;
                        case 2:
                            ob0Var.t = false;
                            ob0Var.f = 2;
                            break;
                        case 3:
                            if (dc0.J(3)) {
                                Log.d("FragmentManager", "movefrom ACTIVITY_CREATED: " + ob0Var);
                            }
                            ob0Var.f = 3;
                            break;
                        case 4:
                            o();
                            break;
                        case 5:
                            ob0Var.f = 5;
                            break;
                        case 6:
                            k();
                            break;
                    }
                } else {
                    switch (i + 1) {
                        case 0:
                            b();
                            break;
                        case 1:
                            d();
                            break;
                        case 2:
                            i();
                            e();
                            break;
                        case 3:
                            a();
                            break;
                        case 4:
                            ob0Var.f = 4;
                            break;
                        case 5:
                            n();
                            break;
                        case 6:
                            ob0Var.f = 6;
                            break;
                        case 7:
                            m();
                            break;
                    }
                }
                z2 = true;
            }
        } finally {
            this.d = false;
        }
    }

    public final void k() {
        boolean zJ = dc0.J(3);
        ob0 ob0Var = this.c;
        if (zJ) {
            Log.d("FragmentManager", "movefrom RESUMED: " + ob0Var);
        }
        ob0Var.A.u(5);
        ob0Var.S.d(hu0.ON_PAUSE);
        ob0Var.f = 6;
        ob0Var.J = false;
        ob0Var.z();
        if (ob0Var.J) {
            this.a.u(ob0Var, false);
        } else {
            dk.f(ob0Var, " did not call through to super.onPause()");
        }
    }

    public final void l(ClassLoader classLoader) {
        ob0 ob0Var = this.c;
        Bundle bundle = ob0Var.g;
        if (bundle == null) {
            return;
        }
        bundle.setClassLoader(classLoader);
        if (ob0Var.g.getBundle("savedInstanceState") == null) {
            ob0Var.g.putBundle("savedInstanceState", new Bundle());
        }
        try {
            ob0Var.h = ob0Var.g.getSparseParcelableArray("viewState");
            ob0Var.i = ob0Var.g.getBundle("viewRegistryState");
            ic0 ic0Var = (ic0) ob0Var.g.getParcelable("state");
            if (ic0Var != null) {
                ob0Var.m = ic0Var.r;
                ob0Var.n = ic0Var.s;
                ob0Var.M = ic0Var.t;
            }
            if (ob0Var.M) {
                return;
            }
            ob0Var.L = true;
        } catch (BadParcelableException e) {
            throw new IllegalStateException("Failed to restore view hierarchy state for fragment " + ob0Var, e);
        }
    }

    public final void m() {
        boolean zJ = dc0.J(3);
        ob0 ob0Var = this.c;
        if (zJ) {
            Log.d("FragmentManager", "moveto RESUMED: " + ob0Var);
        }
        nb0 nb0Var = ob0Var.N;
        View view = nb0Var == null ? null : nb0Var.i;
        if (view != null) {
            for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
            }
        }
        ob0Var.c().i = null;
        ob0Var.A.Q();
        ob0Var.A.z(true);
        ob0Var.f = 7;
        ob0Var.J = false;
        ob0Var.A();
        if (!ob0Var.J) {
            dk.f(ob0Var, " did not call through to super.onResume()");
            return;
        }
        ob0Var.S.d(hu0.ON_RESUME);
        dc0 dc0Var = ob0Var.A;
        dc0Var.H = false;
        dc0Var.I = false;
        dc0Var.O.g = false;
        dc0Var.u(7);
        this.a.x(ob0Var, false);
        this.b.C(ob0Var.j, null);
        ob0Var.g = null;
        ob0Var.h = null;
        ob0Var.i = null;
    }

    public final void n() {
        boolean zJ = dc0.J(3);
        ob0 ob0Var = this.c;
        if (zJ) {
            Log.d("FragmentManager", "moveto STARTED: " + ob0Var);
        }
        ob0Var.A.Q();
        ob0Var.A.z(true);
        ob0Var.f = 5;
        ob0Var.J = false;
        ob0Var.C();
        if (!ob0Var.J) {
            dk.f(ob0Var, " did not call through to super.onStart()");
            return;
        }
        ob0Var.S.d(hu0.ON_START);
        dc0 dc0Var = ob0Var.A;
        dc0Var.H = false;
        dc0Var.I = false;
        dc0Var.O.g = false;
        dc0Var.u(5);
        this.a.z(ob0Var, false);
    }

    public final void o() {
        boolean zJ = dc0.J(3);
        ob0 ob0Var = this.c;
        if (zJ) {
            Log.d("FragmentManager", "movefrom STARTED: " + ob0Var);
        }
        dc0 dc0Var = ob0Var.A;
        dc0Var.I = true;
        dc0Var.O.g = true;
        dc0Var.u(4);
        ob0Var.S.d(hu0.ON_STOP);
        ob0Var.f = 4;
        ob0Var.J = false;
        ob0Var.D();
        if (ob0Var.J) {
            this.a.A(ob0Var, false);
        } else {
            dk.f(ob0Var, " did not call through to super.onStop()");
        }
    }

    public jc0(sk0 sk0Var, a4 a4Var, ob0 ob0Var) {
        this.a = sk0Var;
        this.b = a4Var;
        this.c = ob0Var;
    }

    public jc0(sk0 sk0Var, a4 a4Var, ob0 ob0Var, Bundle bundle) {
        this.a = sk0Var;
        this.b = a4Var;
        this.c = ob0Var;
        ob0Var.h = null;
        ob0Var.i = null;
        ob0Var.x = 0;
        ob0Var.t = false;
        ob0Var.p = false;
        ob0 ob0Var2 = ob0Var.l;
        ob0Var.m = ob0Var2 != null ? ob0Var2.j : null;
        ob0Var.l = null;
        ob0Var.g = bundle;
        ob0Var.k = bundle.getBundle("arguments");
    }
}
