package defpackage;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewParent;
import es.uma.seguridad.appbase.R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class ds {
    public final View a;
    public final ns b;
    public final pu0 c;
    public final nq1 d;
    public final lf2 e;
    public final ui0 f;
    public final hn1 g;
    public final Configuration h;
    public final d31 i;
    public final z3 j;
    public final v01 k;
    public final j4 l;
    public final i4 m;
    public final z90 n;
    public final d31 o;
    public final ag0 p;
    public final ea q;
    public final fr0 r;
    public final tt0 s;
    public final im t;
    public int u;
    public final cs v;

    public ds(ds dsVar, View view, ns nsVar, pu0 pu0Var, nq1 nq1Var, lf2 lf2Var) {
        ui0 ui0Var;
        Configuration configuration;
        d31 d31VarM;
        z3 z3Var;
        v01 v01Var;
        j4 j4Var;
        i4 i4Var;
        z90 v01Var2;
        d31 jd1Var;
        ea eaVar;
        boolean zD = sm.d(dsVar != null ? dsVar.a.getContext() : null, view.getContext());
        this.a = view;
        this.b = nsVar;
        this.c = pu0Var;
        this.d = nq1Var;
        this.e = lf2Var;
        if (zD) {
            dsVar.getClass();
            ui0Var = dsVar.f;
        } else {
            ui0Var = new ui0();
        }
        this.f = ui0Var;
        this.g = dsVar != null ? dsVar.g : new hn1();
        if (zD) {
            dsVar.getClass();
            configuration = dsVar.h;
        } else {
            configuration = new Configuration(view.getContext().getResources().getConfiguration());
        }
        this.h = configuration;
        if (zD) {
            dsVar.getClass();
            d31VarM = dsVar.i;
        } else {
            d31VarM = u71.m(new Configuration(configuration));
        }
        this.i = d31VarM;
        if (zD) {
            dsVar.getClass();
            z3Var = dsVar.j;
        } else {
            Context context = view.getContext();
            z3Var = new z3();
            Object systemService = context.getSystemService("accessibility");
            systemService.getClass();
        }
        this.j = z3Var;
        if (zD) {
            dsVar.getClass();
            v01Var = dsVar.k;
        } else {
            view.getContext();
            v01Var = new v01((byte) 27);
        }
        this.k = v01Var;
        if (zD) {
            dsVar.getClass();
            j4Var = dsVar.l;
        } else {
            j4Var = new j4(view.getContext());
        }
        this.l = j4Var;
        if (zD) {
            dsVar.getClass();
            i4Var = dsVar.m;
        } else {
            i4Var = new i4(j4Var);
        }
        this.m = i4Var;
        if (zD) {
            dsVar.getClass();
            v01Var2 = dsVar.n;
        } else {
            view.getContext();
            v01Var2 = new v01((byte) 25);
        }
        this.n = v01Var2;
        if (zD) {
            dsVar.getClass();
            jd1Var = dsVar.o;
        } else {
            jd1Var = new jd1(tm0.p(view.getContext()), v01.o);
        }
        this.o = jd1Var;
        this.p = view == (dsVar != null ? dsVar.a : null) ? dsVar.p : new vf1(view);
        if (zD) {
            dsVar.getClass();
            eaVar = dsVar.q;
        } else {
            eaVar = new ea(ViewConfiguration.get(view.getContext()));
        }
        this.q = eaVar;
        this.r = dsVar != null ? dsVar.r : new fr0();
        this.s = new tt0();
        this.t = dsVar != null ? dsVar.t : new im();
        new g8(this, (byte) 3);
        this.v = new cs(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(b5 b5Var, uq uqVar, he0 he0Var, int i) {
        he0Var.X(123858079);
        int i2 = (he0Var.h(b5Var) ? 4 : 2) | i | (he0Var.h(uqVar) ? 32 : 16) | (he0Var.h(this) ? 256 : 128);
        boolean z = false;
        z = false;
        if (he0Var.O(i2 & 1, (i2 & 147) != 146)) {
            Object tag = b5Var.getTag(R.id.inspection_slot_table_set);
            LinkedHashMap linkedHashMap = null;
            Set set = (!(tag instanceof Set) || ((tag instanceof cp0) && !(tag instanceof ep0))) ? null : (Set) tag;
            if (set == null) {
                ViewParent parent = b5Var.getParent();
                View view = parent instanceof View ? (View) parent : null;
                Object tag2 = view != null ? view.getTag(R.id.inspection_slot_table_set) : null;
                set = (!(tag2 instanceof Set) || ((tag2 instanceof cp0) && !(tag2 instanceof ep0))) ? null : (Set) tag2;
            }
            if (set != null) {
                set.add(he0Var.w());
                he0Var.q = true;
                he0Var.C = true;
                he0Var.c.b();
                he0Var.H.b();
                sx1 sx1Var = he0Var.I;
                px1 px1Var = sx1Var.a;
                sx1Var.e = px1Var.o;
                sx1Var.f = px1Var.p;
            }
            Object objL = he0Var.L();
            nq1 nq1Var = this.d;
            wg wgVar = fs.a;
            if (objL == wgVar) {
                ViewParent parent2 = b5Var.getParent();
                parent2.getClass();
                View view2 = (View) parent2;
                Object tag3 = view2.getTag(R.id.compose_view_saveable_id_tag);
                String strValueOf = tag3 instanceof String ? (String) tag3 : null;
                if (strValueOf == null) {
                    strValueOf = String.valueOf(view2.getId());
                }
                String str = "SaveableStateRegistry:" + strValueOf;
                c81 c81VarB = nq1Var.b();
                Bundle bundleJ = c81VarB.j(str);
                if (bundleJ != null) {
                    linkedHashMap = new LinkedHashMap();
                    for (String str2 : bundleJ.keySet()) {
                        ArrayList parcelableArrayList = bundleJ.getParcelableArrayList(str2);
                        parcelableArrayList.getClass();
                        linkedHashMap.put(str2, parcelableArrayList);
                    }
                }
                u4 u4Var = u4.w;
                k40 k40Var = cq1.a;
                bq1 bq1Var = new bq1(linkedHashMap, u4Var);
                if (c81VarB.m(str) == null) {
                    try {
                        c81VarB.r(str, new v10(bq1Var, z ? (byte) 1 : (byte) 0));
                        z = true;
                    } catch (IllegalArgumentException unused) {
                    }
                }
                u10 u10Var = new u10(bq1Var, new w10(z, c81VarB, str));
                he0Var.g0(u10Var);
                objL = u10Var;
            }
            u10 u10Var2 = (u10) objL;
            boolean zH = he0Var.h(u10Var2);
            Object objL2 = he0Var.L();
            if (zH || objL2 == wgVar) {
                objL2 = new u3(u10Var2, (byte) 9);
                he0Var.g0(objL2);
            }
            qk.c(nc2.a, (kd0) objL2, he0Var);
            k40 k40Var2 = xs.w;
            boolean zBooleanValue = ((Boolean) he0Var.j(k40Var2)).booleanValue() | b5Var.getScrollCaptureInProgress$ui();
            boolean zF = he0Var.f(b5Var.getView());
            Object objL3 = he0Var.L();
            if (zF || objL3 == wgVar) {
                objL3 = new uf2(b5Var.getView());
                he0Var.g0(objL3);
            }
            wi2.d(new sc[]{iw0.a.a(this.c), lw0.a.a(nq1Var), r5.d.a(this.f), r5.e.a(this.g), r5.b.a(b5Var.getContext()), kl0.a.a(set), r5.a.a(b5Var.getConfiguration()), cq1.a.a(u10Var2), r5.f.a(b5Var.getView()), k40Var2.a(Boolean.valueOf(zBooleanValue)), xs.t.a(b5Var.getViewConfiguration()), vg0.a.a((uf2) objL3)}, tm0.R(1317454175, new bs(b5Var, this, uqVar), he0Var), he0Var, 56);
        } else {
            he0Var.R();
        }
        el1 el1VarR = he0Var.r();
        if (el1VarR != null) {
            el1VarR.d = new bs(this, b5Var, uqVar, i);
        }
    }

    public final void b() {
        int i = this.u - 1;
        this.u = i;
        if (i < 0) {
            Log.e("ComposeViewContext", "View count has dropped below 0");
            i = 0;
            this.u = 0;
        }
        if (i == 0) {
            View view = this.a;
            Context context = view.getContext();
            cs csVar = this.v;
            context.unregisterComponentCallbacks(csVar);
            view.getViewTreeObserver().removeOnWindowFocusChangeListener(csVar);
        }
    }

    public final void c() {
        int i = this.u + 1;
        this.u = i;
        if (i == 1) {
            View view = this.a;
            Context context = view.getContext();
            cs csVar = this.v;
            context.registerComponentCallbacks(csVar);
            d(view.getResources().getConfiguration());
            this.s.a.setValue(Boolean.valueOf(view.hasWindowFocus()));
            view.getViewTreeObserver().addOnWindowFocusChangeListener(csVar);
        }
    }

    public final void d(Configuration configuration) {
        int iUpdateFrom = this.h.updateFrom(configuration);
        if (iUpdateFrom != 0) {
            Iterator it = this.f.a.entrySet().iterator();
            while (it.hasNext()) {
                si0 si0Var = (si0) ((WeakReference) ((Map.Entry) it.next()).getValue()).get();
                if (si0Var == null || Configuration.needNewResources(iUpdateFrom, si0Var.b)) {
                    it.remove();
                }
            }
            this.i.setValue(new Configuration(configuration));
            hn1 hn1Var = this.g;
            synchronized (hn1Var) {
                hn1Var.a.c();
            }
            if ((268435456 & iUpdateFrom) != 0) {
                this.o.setValue(tm0.p(this.a.getContext()));
            }
        }
    }
}
