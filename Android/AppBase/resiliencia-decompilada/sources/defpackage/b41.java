package defpackage;

import android.os.Bundle;
import android.util.Log;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class b41 {
    public final sw0 a;
    public final zz1 b;
    public final zz1 c;
    public boolean d;
    public final qk1 e;
    public final qk1 f;
    public final v51 g;
    public final /* synthetic */ t41 h;

    public b41(t41 t41Var, v51 v51Var) {
        v51Var.getClass();
        this.h = t41Var;
        this.a = new sw0((byte) 29);
        zz1 zz1VarA = vy0.a(t50.f);
        this.b = zz1VarA;
        zz1 zz1VarA2 = vy0.a(x50.f);
        this.c = zz1VarA2;
        this.e = new qk1(zz1VarA);
        this.f = new qk1(zz1VarA2);
        this.g = v51Var;
    }

    public final void a(w31 w31Var) {
        w31Var.getClass();
        synchronized (this.a) {
            zz1 zz1Var = this.b;
            zz1Var.h(null, oo.p0((Collection) zz1Var.getValue(), w31Var));
        }
    }

    public final w31 b(k41 k41Var, Bundle bundle) {
        e41 e41Var = this.h.b;
        e41Var.getClass();
        return sw0.k(e41Var.a.c, k41Var, bundle, e41Var.h(), e41Var.o);
    }

    public final void c(w31 w31Var) {
        p1 p1Var;
        w31Var.getClass();
        e41 e41Var = this.h.b;
        zz1 zz1Var = e41Var.h;
        String str = w31Var.k;
        LinkedHashMap linkedHashMap = e41Var.w;
        boolean zD = sm.d(linkedHashMap.get(w31Var), Boolean.TRUE);
        zz1 zz1Var2 = this.c;
        Set set = (Set) zz1Var2.getValue();
        set.getClass();
        LinkedHashSet linkedHashSet = new LinkedHashSet(qy0.J(set.size()));
        boolean z = false;
        for (Object obj : set) {
            boolean z2 = true;
            if (!z && sm.d(obj, w31Var)) {
                z = true;
                z2 = false;
            }
            if (z2) {
                linkedHashSet.add(obj);
            }
        }
        zz1Var2.h(null, linkedHashSet);
        linkedHashMap.remove(w31Var);
        ze zeVar = e41Var.f;
        if (zeVar.contains(w31Var)) {
            if (this.d) {
                return;
            }
            e41Var.r();
            zz1 zz1Var3 = e41Var.g;
            ArrayList arrayList = new ArrayList(zeVar);
            zz1Var3.getClass();
            zz1Var3.h(null, arrayList);
            ArrayList arrayListO = e41Var.o();
            zz1Var.getClass();
            zz1Var.h(null, arrayListO);
            return;
        }
        e41Var.q(w31Var);
        if (w31Var.p.h.compareTo(iu0.h) >= 0) {
            w31Var.r = iu0.f;
            w31Var.c();
        }
        if (!zeVar.isEmpty()) {
            Iterator it = zeVar.iterator();
            while (it.hasNext()) {
                if (((w31) it.next()).k.equals(str)) {
                }
            }
            if (!zD) {
                p1Var.n(str);
            }
        } else if (!zD && (p1Var = e41Var.o) != null) {
            p1Var.n(str);
        }
        e41Var.r();
        ArrayList arrayListO2 = e41Var.o();
        zz1Var.getClass();
        zz1Var.h(null, arrayListO2);
    }

    public final void d(w31 w31Var, boolean z) {
        w31Var.getClass();
        e41 e41Var = this.h.b;
        k9 k9Var = new k9(this, w31Var, z);
        e41Var.getClass();
        v51 v51VarB = e41Var.s.b(w31Var.g.f);
        e41Var.w.put(w31Var, Boolean.valueOf(z));
        if (!v51VarB.equals(this.g)) {
            Object obj = e41Var.t.get(v51VarB);
            obj.getClass();
            ((b41) obj).d(w31Var, z);
            return;
        }
        mv mvVar = e41Var.v;
        if (mvVar != null) {
            mvVar.k(w31Var);
            k9Var.a();
            return;
        }
        ze zeVar = e41Var.f;
        int iIndexOf = zeVar.indexOf(w31Var);
        if (iIndexOf < 0) {
            Log.i("NavController", "Ignoring pop of " + w31Var + " as it was not found on the current back stack");
            return;
        }
        int i = iIndexOf + 1;
        if (i != zeVar.h) {
            e41Var.l(((w31) zeVar.get(i)).g.g.b, true, false);
        }
        e41.n(e41Var, w31Var);
        k9Var.a();
        e41Var.b.a();
        e41Var.b();
    }

    public final void e(w31 w31Var, boolean z) {
        Object objPrevious;
        w31Var.getClass();
        zz1 zz1Var = this.e.f;
        zz1 zz1Var2 = this.c;
        Iterable iterable = (Iterable) zz1Var2.getValue();
        if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                if (((w31) it.next()) == w31Var) {
                    Iterable iterable2 = (Iterable) zz1Var.getValue();
                    if ((iterable2 instanceof Collection) && ((Collection) iterable2).isEmpty()) {
                        return;
                    }
                    Iterator it2 = iterable2.iterator();
                    while (it2.hasNext()) {
                        if (((w31) it2.next()) == w31Var) {
                            break;
                        }
                    }
                    return;
                }
            }
        }
        zz1Var2.h(null, dw1.v((Set) zz1Var2.getValue(), w31Var));
        List list = (List) zz1Var.getValue();
        ListIterator listIterator = list.listIterator(list.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            }
            objPrevious = listIterator.previous();
            w31 w31Var2 = (w31) objPrevious;
            if (!sm.d(w31Var2, w31Var) && ((List) zz1Var.getValue()).lastIndexOf(w31Var2) < ((List) zz1Var.getValue()).lastIndexOf(w31Var)) {
                break;
            }
        }
        w31 w31Var3 = (w31) objPrevious;
        if (w31Var3 != null) {
            zz1Var2.h(null, dw1.v((Set) zz1Var2.getValue(), w31Var3));
        }
        d(w31Var, z);
    }

    public final void f(w31 w31Var) {
        w31Var.getClass();
        e41 e41Var = this.h.b;
        e41Var.getClass();
        v51 v51VarB = e41Var.s.b(w31Var.g.f);
        if (!v51VarB.equals(this.g)) {
            Object obj = e41Var.t.get(v51VarB);
            if (obj != null) {
                ((b41) obj).f(w31Var);
                return;
            } else {
                h81.e(hz1.m("NavigatorBackStack for ", w31Var.g.f, " should already be created"));
                return;
            }
        }
        kd0 kd0Var = e41Var.u;
        if (kd0Var != null) {
            kd0Var.k(w31Var);
            a(w31Var);
            return;
        }
        Log.i("NavController", "Ignoring add of destination " + w31Var.g + " outside of the call to navigate(). ");
    }
}
