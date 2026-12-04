package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class o81 extends o51 {
    public final vb0 f;
    public boolean g;

    public o81(vb0 vb0Var, p81 p81Var) {
        super(p81Var, vb0Var.b);
        this.f = vb0Var;
        this.g = true;
    }

    @Override // defpackage.o51
    public final void a() {
        vb0 vb0Var = this.f;
        switch (vb0Var.d) {
            case 0:
                dc0 dc0Var = (dc0) vb0Var.e;
                if (dc0.J(3)) {
                    Log.d("FragmentManager", "handleOnBackCancelled. PREDICTIVE_BACK = true fragment manager " + dc0Var);
                }
                if (dc0.J(3)) {
                    Log.d("FragmentManager", "cancelBackStackTransition for transition " + dc0Var.h);
                }
                pg pgVar = dc0Var.h;
                if (pgVar != null) {
                    pgVar.r = false;
                    pgVar.d();
                    pg pgVar2 = dc0Var.h;
                    t tVar = new t(dc0Var, (byte) 8);
                    ArrayList arrayList = pgVar2.p;
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                        pgVar2.p = arrayList;
                    }
                    arrayList.add(tVar);
                    dc0Var.h.e(false, true);
                    dc0Var.i = true;
                    dc0Var.z(true);
                    dc0Var.D();
                    dc0Var.i = false;
                    dc0Var.h = null;
                }
                break;
        }
    }

    @Override // defpackage.o51
    public final void b() {
        vb0 vb0Var = this.f;
        int i = 0;
        switch (vb0Var.d) {
            case 0:
                dc0 dc0Var = (dc0) vb0Var.e;
                if (dc0.J(3)) {
                    Log.d("FragmentManager", "handleOnBackPressed. PREDICTIVE_BACK = true fragment manager " + dc0Var);
                }
                vb0 vb0Var2 = dc0Var.j;
                ArrayList arrayList = dc0Var.n;
                dc0Var.i = true;
                dc0Var.z(true);
                dc0Var.i = false;
                if (dc0Var.h == null) {
                    if (vb0Var2.b) {
                        if (dc0.J(3)) {
                            Log.d("FragmentManager", "Calling popBackStackImmediate via onBackPressed callback");
                        }
                        dc0Var.R();
                        return;
                    } else {
                        if (dc0.J(3)) {
                            Log.d("FragmentManager", "Calling onBackPressed via onBackPressed callback");
                        }
                        dc0Var.g.b().a();
                        return;
                    }
                }
                if (!arrayList.isEmpty()) {
                    LinkedHashSet linkedHashSet = new LinkedHashSet(dc0.E(dc0Var.h));
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        if (obj != null) {
                            h81.m();
                            return;
                        }
                        Iterator it = linkedHashSet.iterator();
                        if (it.hasNext()) {
                            throw null;
                        }
                    }
                }
                ArrayList arrayList2 = dc0Var.h.a;
                int size2 = arrayList2.size();
                int i3 = 0;
                while (i3 < size2) {
                    Object obj2 = arrayList2.get(i3);
                    i3++;
                    ob0 ob0Var = ((mc0) obj2).b;
                    if (ob0Var != null) {
                        ob0Var.r = false;
                    }
                }
                for (bz bzVar : dc0Var.f(new ArrayList(Collections.singletonList(dc0Var.h)), 0, 1)) {
                    ArrayList arrayList3 = bzVar.c;
                    if (dc0.J(3)) {
                        Log.d("FragmentManager", "SpecialEffectsController: Completing Back ");
                    }
                    bzVar.d(arrayList3);
                    ArrayList arrayList4 = new ArrayList();
                    int size3 = arrayList3.size();
                    int i4 = 0;
                    while (i4 < size3) {
                        Object obj3 = arrayList3.get(i4);
                        i4++;
                        ((iz1) obj3).getClass();
                        to.Z(null, arrayList4);
                    }
                    List listV0 = oo.v0(oo.y0(arrayList4));
                    int size4 = listV0.size();
                    for (int i5 = 0; i5 < size4; i5++) {
                        ((gz1) listV0.get(i5)).a(bzVar.a);
                    }
                    int size5 = arrayList3.size();
                    for (int i6 = 0; i6 < size5; i6++) {
                        ((iz1) arrayList3.get(i6)).getClass();
                    }
                    List listV1 = oo.v0(arrayList3);
                    if (listV1.size() > 0) {
                        ((iz1) listV1.get(0)).getClass();
                        throw null;
                    }
                }
                ArrayList arrayList5 = dc0Var.h.a;
                int size6 = arrayList5.size();
                while (i < size6) {
                    Object obj4 = arrayList5.get(i);
                    i++;
                    ob0 ob0Var2 = ((mc0) obj4).b;
                    if (ob0Var2 != null && ob0Var2.K == null) {
                        dc0Var.g(ob0Var2).j();
                    }
                }
                dc0Var.h = null;
                dc0Var.g0();
                if (dc0.J(3)) {
                    Log.d("FragmentManager", "Op is being set to null");
                    Log.d("FragmentManager", "OnBackPressedCallback enabled=" + vb0Var2.b + " for  FragmentManager " + dc0Var);
                    return;
                }
                return;
            case 1:
                e41 e41Var = ((t41) vb0Var.e).b;
                if (e41Var.f.isEmpty()) {
                    return;
                }
                k41 k41VarG = e41Var.g();
                k41VarG.getClass();
                if (e41Var.l(k41VarG.g.b, true, false)) {
                    e41Var.b();
                    return;
                }
                return;
            default:
                ((h6) vb0Var.e).k(vb0Var);
                return;
        }
    }

    @Override // defpackage.o51
    public final void c(m51 m51Var) {
        ng ngVar = new ng(m51Var);
        vb0 vb0Var = this.f;
        switch (vb0Var.d) {
            case 0:
                dc0 dc0Var = (dc0) vb0Var.e;
                if (dc0.J(2)) {
                    Log.v("FragmentManager", "handleOnBackProgressed. PREDICTIVE_BACK = true fragment manager " + dc0Var);
                }
                if (dc0Var.h != null) {
                    for (bz bzVar : dc0Var.f(new ArrayList(Collections.singletonList(dc0Var.h)), 0, 1)) {
                        bzVar.getClass();
                        if (dc0.J(2)) {
                            Log.v("FragmentManager", "SpecialEffectsController: Processing Progress " + ngVar.c);
                        }
                        ArrayList arrayList = bzVar.c;
                        ArrayList arrayList2 = new ArrayList();
                        int size = arrayList.size();
                        int i = 0;
                        while (i < size) {
                            Object obj = arrayList.get(i);
                            i++;
                            ((iz1) obj).getClass();
                            to.Z(null, arrayList2);
                        }
                        List listV0 = oo.v0(oo.y0(arrayList2));
                        int size2 = listV0.size();
                        for (int i2 = 0; i2 < size2; i2++) {
                            ((gz1) listV0.get(i2)).b(ngVar, bzVar.a);
                        }
                    }
                    Iterator it = dc0Var.n.iterator();
                    if (it.hasNext()) {
                        it.next().getClass();
                        h81.m();
                        break;
                    }
                }
                break;
        }
    }

    @Override // defpackage.o51
    public final void d(m51 m51Var) {
        m51Var.getClass();
        new ng(m51Var);
        vb0 vb0Var = this.f;
        switch (vb0Var.d) {
            case 0:
                dc0 dc0Var = (dc0) vb0Var.e;
                if (dc0.J(3)) {
                    Log.d("FragmentManager", "handleOnBackStarted. PREDICTIVE_BACK = true fragment manager " + dc0Var);
                }
                dc0Var.w();
                dc0Var.x(new cc0(dc0Var), false);
                break;
        }
    }

    public final void g(boolean z) {
        this.g = z;
        f(z && this.f.b);
    }
}
