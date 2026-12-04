package defpackage;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import java.util.Arrays;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class w31 implements pu0, lf2, bg0, nq1 {
    public final g50 f;
    public k41 g;
    public final Bundle h;
    public iu0 i;
    public final p1 j;
    public final String k;
    public final Bundle l;
    public boolean n;
    public iu0 r;
    public final c81 m = new c81(new mq1(this, new v8((Object) this, (byte) 28)), (byte) 7);
    public final u22 o = new u22(new z2(29));
    public final su0 p = new su0(this, true);
    public final u22 q = new u22(new v31((byte) 0));

    public w31(g50 g50Var, k41 k41Var, Bundle bundle, iu0 iu0Var, p1 p1Var, String str, Bundle bundle2) {
        this.f = g50Var;
        this.g = k41Var;
        this.h = bundle;
        this.i = iu0Var;
        this.j = p1Var;
        this.k = str;
        this.l = bundle2;
        new u22(new v8((Object) this, (byte) 17));
        this.r = iu0.g;
    }

    public final Bundle a() {
        Bundle bundle = this.h;
        if (bundle == null) {
            return null;
        }
        Bundle bundleM = p5.m((ic1[]) Arrays.copyOf(new ic1[0], 0));
        bundleM.putAll(bundle);
        return bundleM;
    }

    @Override // defpackage.nq1
    public final c81 b() {
        return (c81) this.m.h;
    }

    public final void c() {
        if (!this.n) {
            c81 c81Var = this.m;
            c81Var.o();
            this.n = true;
            if (this.j != null) {
                vy0.p(this);
            }
            c81Var.p(this.l);
        }
        int iOrdinal = this.i.ordinal();
        int iOrdinal2 = this.r.ordinal();
        su0 su0Var = this.p;
        if (iOrdinal < iOrdinal2) {
            su0Var.g(this.i);
        } else {
            su0Var.g(this.r);
        }
    }

    @Override // defpackage.bg0
    public final if2 d() {
        return (pq1) this.o.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0033  */
    @Override // defpackage.bg0
    public final a21 e() {
        Application application;
        a21 a21Var = new a21(0);
        sw0 sw0Var = vy0.o;
        LinkedHashMap linkedHashMap = a21Var.a;
        linkedHashMap.put(sw0Var, this);
        linkedHashMap.put(vy0.p, this);
        Bundle bundleA = a();
        if (bundleA != null) {
            linkedHashMap.put(vy0.q, bundleA);
        }
        g50 g50Var = this.f;
        if (g50Var == null) {
            application = null;
        } else {
            Context context = g50Var.a;
            Context applicationContext = context != null ? context.getApplicationContext() : null;
            if (applicationContext instanceof Application) {
                application = (Application) applicationContext;
            } else {
                application = null;
            }
        }
        Application application2 = application != null ? application : null;
        if (application2 != null) {
            linkedHashMap.put(hf2.d, application2);
        }
        return a21Var;
    }

    public final boolean equals(Object obj) {
        boolean zF;
        if (obj != null && (obj instanceof w31)) {
            w31 w31Var = (w31) obj;
            Bundle bundle = w31Var.h;
            Bundle bundle2 = this.h;
            if (sm.d(bundle2, bundle)) {
                zF = true;
            } else {
                zF = (bundle2 == null || bundle == null) ? false : qa1.f(bundle2, bundle);
            }
            if (this.k.equals(w31Var.k) && sm.d(this.g, w31Var.g) && sm.d(this.p, w31Var.p) && ((c81) this.m.h) == ((c81) w31Var.m.h) && zF) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.lf2
    public final kf2 f() {
        if (!this.n) {
            dk.t("You cannot access the NavBackStackEntry's ViewModels until it is added to the NavController's back stack (i.e., the Lifecycle of the NavBackStackEntry reaches the CREATED state).");
            return null;
        }
        if (this.p.h == iu0.f) {
            dk.t("You cannot access the NavBackStackEntry's ViewModels after the NavBackStackEntry is destroyed.");
            return null;
        }
        p1 p1Var = this.j;
        if (p1Var == null) {
            dk.t("You must call setViewModelStore() on your NavHostController before accessing the ViewModelStore of a navigation graph.");
            return null;
        }
        x21 x21Var = ((nf2) ((u22) ((ke) p1Var.g).i).getValue()).b;
        String str = this.k;
        Object objG = x21Var.g(str);
        if (objG == null) {
            objG = new mf2(str);
            x21Var.n(str, objG);
        }
        return ((mf2) objG).b;
    }

    @Override // defpackage.pu0
    public final su0 g() {
        return this.p;
    }

    public final int hashCode() {
        int iHashCode = this.g.hashCode() + (this.k.hashCode() * 31);
        Bundle bundle = this.h;
        if (bundle != null) {
            iHashCode = (iHashCode * 31) + qa1.g(bundle);
        }
        int iHashCode2 = this.p.hashCode();
        return ((c81) this.m.h).hashCode() + ((iHashCode2 + (iHashCode * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(bm1.a(sb.getClass()).c());
        sb.append("(" + this.k + ")");
        sb.append(" destination=");
        sb.append(this.g);
        return sb.toString();
    }
}
