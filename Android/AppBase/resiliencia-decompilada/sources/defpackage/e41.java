package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class e41 {
    public final t41 a;
    public final a41 b;
    public n41 c;
    public Bundle d;
    public Bundle[] e;
    public final ze f = new ze();
    public final zz1 g;
    public final zz1 h;
    public final qk1 i;
    public final LinkedHashMap j;
    public final LinkedHashMap k;
    public final LinkedHashMap l;
    public final LinkedHashMap m;
    public pu0 n;
    public p1 o;
    public final ArrayList p;
    public iu0 q;
    public final c41 r;
    public final w51 s;
    public final LinkedHashMap t;
    public kd0 u;
    public mv v;
    public final LinkedHashMap w;
    public int x;
    public final ArrayList y;
    public final rw1 z;

    public e41(t41 t41Var, a41 a41Var) {
        this.a = t41Var;
        this.b = a41Var;
        t50 t50Var = t50.f;
        this.g = vy0.a(t50Var);
        zz1 zz1VarA = vy0.a(t50Var);
        this.h = zz1VarA;
        this.i = new qk1(zz1VarA);
        this.j = new LinkedHashMap();
        this.k = new LinkedHashMap();
        this.l = new LinkedHashMap();
        this.m = new LinkedHashMap();
        this.p = new ArrayList();
        this.q = iu0.g;
        this.r = new c41(this, (byte) 0);
        this.s = new w51();
        this.t = new LinkedHashMap();
        this.w = new LinkedHashMap();
        this.y = new ArrayList();
        this.z = qk.i(2, gk.g);
    }

    public static k41 e(int i, k41 k41Var, k41 k41Var2, boolean z) {
        if (k41Var.g.b == i && (k41Var2 == null || (k41Var.equals(k41Var2) && sm.d(k41Var.h, k41Var2.h)))) {
            return k41Var;
        }
        n41 n41Var = k41Var instanceof n41 ? (n41) k41Var : null;
        if (n41Var == null) {
            n41Var = k41Var.h;
            n41Var.getClass();
        }
        return n41Var.k.c(i, n41Var, k41Var2, z);
    }

    public static /* synthetic */ void n(e41 e41Var, w31 w31Var) {
        e41Var.m(w31Var, false, new ze());
    }

    public final void a(k41 k41Var, Bundle bundle, w31 w31Var, List list) {
        Object objPrevious;
        Object objPrevious2;
        g50 g50Var = this.a.c;
        k41 k41Var2 = w31Var.g;
        boolean z = k41Var2 instanceof x00;
        ze zeVar = this.f;
        if (!z) {
            while (!zeVar.isEmpty() && (((w31) zeVar.last()).g instanceof x00) && l(((w31) zeVar.last()).g.g.b, true, false)) {
            }
        }
        ze<w31> zeVar2 = new ze();
        Object obj = null;
        if (k41Var instanceof n41) {
            k41 k41Var3 = k41Var2;
            do {
                k41Var3.getClass();
                k41Var3 = k41Var3.h;
                if (k41Var3 != null) {
                    ListIterator listIterator = list.listIterator(list.size());
                    do {
                        if (!listIterator.hasPrevious()) {
                            objPrevious2 = null;
                            break;
                        }
                        objPrevious2 = listIterator.previous();
                    } while (!sm.d(((w31) objPrevious2).g, k41Var3));
                    w31 w31VarK = (w31) objPrevious2;
                    if (w31VarK == null) {
                        w31VarK = sw0.k(g50Var, k41Var3, bundle, h(), this.o);
                    }
                    zeVar2.addFirst(w31VarK);
                    if (!zeVar.isEmpty() && ((w31) zeVar.last()).g == k41Var3) {
                        n(this, (w31) zeVar.last());
                    }
                }
                if (k41Var3 == null) {
                    break;
                }
            } while (k41Var3 != k41Var);
        }
        k41 k41Var4 = zeVar2.isEmpty() ? k41Var2 : ((w31) zeVar2.first()).g;
        while (k41Var4 != null && d(k41Var4.g.b, k41Var4) != k41Var4) {
            k41Var4 = k41Var4.h;
            if (k41Var4 != null) {
                Bundle bundle2 = (bundle == null || !bundle.isEmpty()) ? bundle : null;
                ListIterator listIterator2 = list.listIterator(list.size());
                do {
                    if (!listIterator2.hasPrevious()) {
                        objPrevious = null;
                        break;
                    }
                    objPrevious = listIterator2.previous();
                } while (!sm.d(((w31) objPrevious).g, k41Var4));
                w31 w31VarK2 = (w31) objPrevious;
                if (w31VarK2 == null) {
                    w31VarK2 = sw0.k(g50Var, k41Var4, k41Var4.a(bundle2), h(), this.o);
                }
                zeVar2.addFirst(w31VarK2);
            }
        }
        if (!zeVar2.isEmpty()) {
            k41Var2 = ((w31) zeVar2.first()).g;
        }
        while (!zeVar.isEmpty() && (((w31) zeVar.last()).g instanceof n41)) {
            k41 k41Var5 = ((w31) zeVar.last()).g;
            k41Var5.getClass();
            if (np0.m(((n41) k41Var5).k.b, k41Var2.g.b) != null) {
                break;
            } else {
                n(this, (w31) zeVar.last());
            }
        }
        w31 w31Var2 = (w31) zeVar.e();
        if (w31Var2 == null) {
            w31Var2 = (w31) zeVar2.e();
        }
        if (!sm.d(w31Var2 != null ? w31Var2.g : null, this.c)) {
            ListIterator listIterator3 = list.listIterator(list.size());
            while (listIterator3.hasPrevious()) {
                Object objPrevious3 = listIterator3.previous();
                k41 k41Var6 = ((w31) objPrevious3).g;
                n41 n41Var = this.c;
                n41Var.getClass();
                if (sm.d(k41Var6, n41Var)) {
                    obj = objPrevious3;
                    break;
                }
            }
            w31 w31VarK3 = (w31) obj;
            if (w31VarK3 == null) {
                n41 n41Var2 = this.c;
                n41Var2.getClass();
                n41 n41Var3 = this.c;
                n41Var3.getClass();
                w31VarK3 = sw0.k(g50Var, n41Var2, n41Var3.a(bundle), h(), this.o);
            }
            zeVar2.addFirst(w31VarK3);
        }
        for (w31 w31Var3 : zeVar2) {
            Object obj2 = this.t.get(this.s.b(w31Var3.g.f));
            if (obj2 == null) {
                h81.e(hz1.m("NavigatorBackStack for ", k41Var.f, " should already be created"));
                return;
            }
            ((b41) obj2).a(w31Var3);
        }
        zeVar.addAll(zeVar2);
        zeVar.addLast(w31Var);
        ArrayList arrayListP0 = oo.p0(zeVar2, w31Var);
        int size = arrayListP0.size();
        int i = 0;
        while (i < size) {
            Object obj3 = arrayListP0.get(i);
            i++;
            w31 w31Var4 = (w31) obj3;
            n41 n41Var4 = w31Var4.g.h;
            if (n41Var4 != null) {
                j(w31Var4, f(n41Var4.g.b));
            }
        }
    }

    public final boolean b() {
        ze zeVar;
        while (true) {
            zeVar = this.f;
            if (zeVar.isEmpty() || !(((w31) zeVar.last()).g instanceof n41)) {
                break;
            }
            n(this, (w31) zeVar.last());
        }
        w31 w31Var = (w31) zeVar.g();
        ArrayList arrayList = this.y;
        if (w31Var != null) {
            arrayList.add(w31Var);
        }
        this.x++;
        r();
        int i = this.x - 1;
        this.x = i;
        if (i == 0) {
            ArrayList arrayListW0 = oo.w0(arrayList);
            arrayList.clear();
            int size = arrayListW0.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayListW0.get(i2);
                i2++;
                w31 w31Var2 = (w31) obj;
                Iterator it = oo.v0(this.p).iterator();
                if (it.hasNext()) {
                    if (it.next() != null) {
                        h81.m();
                        return false;
                    }
                    k41 k41Var = w31Var2.g;
                    w31Var2.a();
                    throw null;
                }
                this.z.p(w31Var2);
            }
            ArrayList arrayList2 = new ArrayList(zeVar);
            zz1 zz1Var = this.g;
            zz1Var.getClass();
            zz1Var.h(null, arrayList2);
            ArrayList arrayListO = o();
            zz1 zz1Var2 = this.h;
            zz1Var2.getClass();
            zz1Var2.h(null, arrayListO);
        }
        return w31Var != null;
    }

    public final boolean c(ArrayList arrayList, k41 k41Var, boolean z, boolean z2) {
        boolean z3;
        ul1 ul1Var = new ul1();
        ze zeVar = new ze();
        int size = arrayList.size();
        final byte b = 0;
        int i = 0;
        while (true) {
            if (i >= size) {
                z3 = z2;
                break;
            }
            int i2 = i + 1;
            v51 v51Var = (v51) arrayList.get(i);
            ul1 ul1Var2 = new ul1();
            w31 w31Var = (w31) this.f.last();
            z3 = z2;
            mv mvVar = new mv(ul1Var2, ul1Var, this, z3, zeVar, (byte) 1);
            v51Var.getClass();
            w31Var.getClass();
            this.v = mvVar;
            v51Var.e(w31Var, z3);
            this.v = null;
            if (!ul1Var2.f) {
                break;
            }
            i = i2;
        }
        if (z3) {
            LinkedHashMap linkedHashMap = this.l;
            if (!z) {
                r70 r70Var = new r70(new e32(pv1.u(k41Var, new au0((byte) 9)), new kd0(this) { // from class: d41
                    public final /* synthetic */ e41 g;

                    {
                        this.g = this;
                    }

                    @Override // defpackage.kd0
                    public final Object k(Object obj) {
                        boolean zContainsKey;
                        byte b2 = b;
                        e41 e41Var = this.g;
                        k41 k41Var2 = (k41) obj;
                        switch (b2) {
                            case 0:
                                k41Var2.getClass();
                                zContainsKey = e41Var.l.containsKey(Integer.valueOf(k41Var2.g.b));
                                break;
                            default:
                                k41Var2.getClass();
                                zContainsKey = e41Var.l.containsKey(Integer.valueOf(k41Var2.g.b));
                                break;
                        }
                        return Boolean.valueOf(!zContainsKey);
                    }
                }, (byte) 0));
                while (r70Var.hasNext()) {
                    Integer numValueOf = Integer.valueOf(((k41) r70Var.next()).g.b);
                    z31 z31Var = (z31) zeVar.e();
                    linkedHashMap.put(numValueOf, z31Var != null ? (String) z31Var.a.c : null);
                }
            }
            if (!zeVar.isEmpty()) {
                s7 s7Var = ((z31) zeVar.first()).a;
                String str = (String) s7Var.c;
                final byte b2 = 1;
                r70 r70Var2 = new r70(new e32(pv1.u(d(s7Var.b, null), new au0((byte) 10)), new kd0(this) { // from class: d41
                    public final /* synthetic */ e41 g;

                    {
                        this.g = this;
                    }

                    @Override // defpackage.kd0
                    public final Object k(Object obj) {
                        boolean zContainsKey;
                        byte b3 = b2;
                        e41 e41Var = this.g;
                        k41 k41Var2 = (k41) obj;
                        switch (b3) {
                            case 0:
                                k41Var2.getClass();
                                zContainsKey = e41Var.l.containsKey(Integer.valueOf(k41Var2.g.b));
                                break;
                            default:
                                k41Var2.getClass();
                                zContainsKey = e41Var.l.containsKey(Integer.valueOf(k41Var2.g.b));
                                break;
                        }
                        return Boolean.valueOf(!zContainsKey);
                    }
                }, (byte) 0));
                while (r70Var2.hasNext()) {
                    linkedHashMap.put(Integer.valueOf(((k41) r70Var2.next()).g.b), str);
                }
                if (linkedHashMap.values().contains(str)) {
                    this.m.put(str, zeVar);
                }
            }
        }
        this.b.a();
        return ul1Var.f;
    }

    public final k41 d(int i, k41 k41Var) {
        k41 k41Var2;
        n41 n41Var = this.c;
        if (n41Var == null) {
            return null;
        }
        if (n41Var.g.b == i) {
            if (k41Var == null) {
                return n41Var;
            }
            if (sm.d(n41Var, k41Var) && k41Var.h == null) {
                return this.c;
            }
        }
        w31 w31Var = (w31) this.f.g();
        if (w31Var == null || (k41Var2 = w31Var.g) == null) {
            k41Var2 = this.c;
            k41Var2.getClass();
        }
        return e(i, k41Var2, k41Var, false);
    }

    public final w31 f(int i) {
        Object objPrevious;
        ze zeVar = this.f;
        ListIterator<E> listIterator = zeVar.listIterator(zeVar.size());
        do {
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            }
            objPrevious = listIterator.previous();
        } while (((w31) objPrevious).g.g.b != i);
        w31 w31Var = (w31) objPrevious;
        if (w31Var != null) {
            return w31Var;
        }
        throw new IllegalArgumentException(("No destination with ID " + i + " is on the NavController's back stack. The current destination is " + g()).toString());
    }

    public final k41 g() {
        w31 w31Var = (w31) this.f.g();
        if (w31Var != null) {
            return w31Var.g;
        }
        return null;
    }

    public final iu0 h() {
        return this.n == null ? iu0.h : this.q;
    }

    public final n41 i() {
        k41 k41Var;
        w31 w31Var = (w31) this.f.g();
        if (w31Var == null || (k41Var = w31Var.g) == null) {
            k41Var = this.c;
            k41Var.getClass();
        }
        n41 n41Var = k41Var instanceof n41 ? (n41) k41Var : null;
        if (n41Var != null) {
            return n41Var;
        }
        n41 n41Var2 = k41Var.h;
        n41Var2.getClass();
        return n41Var2;
    }

    public final void j(w31 w31Var, w31 w31Var2) {
        this.j.put(w31Var, w31Var2);
        LinkedHashMap linkedHashMap = this.k;
        if (linkedHashMap.get(w31Var2) == null) {
            linkedHashMap.put(w31Var2, new qf());
        }
        Object obj = linkedHashMap.get(w31Var2);
        obj.getClass();
        ((qf) obj).a.incrementAndGet();
    }

    /* JADX WARN: Code duplicated, block: B:102:0x020b A[LOOP:4: B:100:0x0203->B:102:0x020b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:106:0x025e  */
    /* JADX WARN: Code duplicated, block: B:108:0x026a  */
    /* JADX WARN: Code duplicated, block: B:113:0x0285  */
    /* JADX WARN: Code duplicated, block: B:116:0x029a  */
    /* JADX WARN: Code duplicated, block: B:124:0x02c4 A[Catch: all -> 0x02d9, TryCatch #0 {all -> 0x02d9, blocks: (B:121:0x02a8, B:122:0x02be, B:124:0x02c4, B:126:0x02d4, B:130:0x02dc), top: B:152:0x02a8 }] */
    /* JADX WARN: Code duplicated, block: B:136:0x02ec  */
    /* JADX WARN: Code duplicated, block: B:152:0x02a8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:163:0x0275 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:165:0x029e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:167:0x027f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:169:0x02db A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:170:0x02d4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:171:? A[LOOP:7: B:122:0x02be->B:171:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:174:0x00eb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:0x00d5 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:44:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:47:0x00e7 A[LOOP:8: B:14:0x004f->B:47:0x00e7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:60:0x0123  */
    /* JADX WARN: Code duplicated, block: B:99:0x01fe  */
    public final void k(k41 k41Var, Bundle bundle, i51 i51Var) {
        boolean z;
        boolean z2;
        int iNextIndex;
        k41 k41Var2;
        ze<w31> zeVar;
        v51 v51VarB;
        k41 k41Var3;
        b41 b41VarB;
        ListIterator listIterator;
        int iNextIndex2;
        n41 n41Var;
        boolean zL;
        Object objPrevious;
        boolean z3;
        k41Var.getClass();
        Iterator it = this.t.values().iterator();
        while (it.hasNext()) {
            ((b41) it.next()).d = true;
        }
        ul1 ul1Var = new ul1();
        if (i51Var == null) {
            z = false;
        } else {
            String str = i51Var.h;
            if (str != null) {
                boolean z4 = i51Var.d;
                boolean z5 = i51Var.e;
                str.getClass();
                ze zeVar2 = this.f;
                if (zeVar2.isEmpty()) {
                    zL = false;
                } else {
                    ArrayList arrayList = new ArrayList();
                    ListIterator listIterator2 = zeVar2.listIterator(zeVar2.a());
                    while (true) {
                        if (listIterator2.hasPrevious()) {
                            objPrevious = listIterator2.previous();
                            w31 w31Var = (w31) objPrevious;
                            k41 k41Var4 = w31Var.g;
                            Bundle bundleA = w31Var.a();
                            k41Var4.getClass();
                            oc ocVar = k41Var4.g;
                            ocVar.getClass();
                            if (sm.d((String) ocVar.f, str)) {
                                z3 = true;
                                if (z4 || !z3) {
                                    arrayList.add(this.s.b(w31Var.g.f));
                                }
                                if (z3) {
                                }
                            } else {
                                j41 j41VarS = ocVar.s(str);
                                if (((k41) ocVar.c).equals(j41VarS != null ? j41VarS.f : null)) {
                                    if (bundleA != null) {
                                        Bundle bundle2 = j41VarS.g;
                                        if (bundle2 != null) {
                                            Set<String> setKeySet = bundle2.keySet();
                                            setKeySet.getClass();
                                            Iterator<T> it2 = setKeySet.iterator();
                                            while (true) {
                                                if (it2.hasNext()) {
                                                    String str2 = (String) it2.next();
                                                    str2.getClass();
                                                    if (bundleA.containsKey(str2)) {
                                                        if (qy0.L((LinkedHashMap) j41VarS.f.g.e).get(str2) != null) {
                                                            h81.m();
                                                        }
                                                    }
                                                } else {
                                                    z3 = true;
                                                    if (z4) {
                                                        arrayList.add(this.s.b(w31Var.g.f));
                                                    } else {
                                                        arrayList.add(this.s.b(w31Var.g.f));
                                                    }
                                                    if (z3) {
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        j41VarS.getClass();
                                    }
                                }
                                z3 = false;
                                if (z4) {
                                    arrayList.add(this.s.b(w31Var.g.f));
                                } else {
                                    arrayList.add(this.s.b(w31Var.g.f));
                                }
                                if (z3) {
                                }
                            }
                            zL = false;
                        } else {
                            objPrevious = null;
                        }
                        w31 w31Var2 = (w31) objPrevious;
                        k41 k41Var5 = w31Var2 != null ? w31Var2.g : null;
                        if (k41Var5 == null) {
                            Log.i("NavController", "Ignoring popBackStack to route " + str + " as it was not found on the current back stack");
                            zL = false;
                        } else {
                            zL = c(arrayList, k41Var5, z4, z5);
                        }
                    }
                }
            } else {
                int i = i51Var.c;
                if (i != -1) {
                    zL = l(i, i51Var.d, i51Var.e);
                } else {
                    z = false;
                }
            }
            z = zL;
        }
        Bundle bundleA2 = k41Var.a(bundle);
        if (i51Var != null && i51Var.b && this.l.containsKey(Integer.valueOf(k41Var.g.b))) {
            ul1Var.f = p(k41Var.g.b, bundleA2, i51Var);
            z2 = false;
        } else {
            if (i51Var == null || !i51Var.a) {
                z2 = false;
            } else {
                w31 w31Var3 = (w31) this.f.g();
                ze zeVar3 = this.f;
                ListIterator listIterator3 = zeVar3.listIterator(zeVar3.a());
                while (true) {
                    if (listIterator3.hasPrevious()) {
                        if (((w31) listIterator3.previous()).g == k41Var) {
                            iNextIndex = listIterator3.nextIndex();
                            break;
                        }
                    } else {
                        iNextIndex = -1;
                        break;
                    }
                }
                if (iNextIndex == -1) {
                    z2 = false;
                } else if (k41Var instanceof n41) {
                    int i2 = n41.l;
                    List listV = pv1.v(new e32(pv1.u((n41) k41Var, new au0((byte) 13)), new au0((byte) 11), (byte) 1));
                    if (this.f.h - iNextIndex == listV.size()) {
                        ze zeVar4 = this.f;
                        List listSubList = zeVar4.subList(iNextIndex, zeVar4.h);
                        ArrayList arrayList2 = new ArrayList(po.X(listSubList, 10));
                        Iterator it3 = listSubList.iterator();
                        while (it3.hasNext()) {
                            arrayList2.add(Integer.valueOf(((w31) it3.next()).g.g.b));
                        }
                        if (arrayList2.equals(listV)) {
                            zeVar = new ze();
                            while (d91.z(this.f) >= iNextIndex) {
                                w31 w31Var4 = (w31) to.b0(this.f);
                                q(w31Var4);
                                w31 w31Var5 = new w31(w31Var4.f, w31Var4.g, w31Var4.g.a(bundle), w31Var4.i, w31Var4.j, w31Var4.k, w31Var4.l);
                                iu0 iu0Var = w31Var4.i;
                                iu0Var.getClass();
                                w31Var5.i = iu0Var;
                                iu0 iu0Var2 = w31Var4.r;
                                iu0Var2.getClass();
                                w31Var5.r = iu0Var2;
                                w31Var5.c();
                                zeVar.addFirst(w31Var5);
                            }
                            for (w31 w31Var6 : zeVar) {
                                n41Var = w31Var6.g.h;
                                if (n41Var != null) {
                                    j(w31Var6, f(n41Var.g.b));
                                }
                                this.f.addLast(w31Var6);
                            }
                            for (w31 w31Var7 : zeVar) {
                                v51VarB = this.s.b(w31Var7.g.f);
                                k41Var3 = w31Var7.g;
                                if (k41Var3 == null) {
                                    k41Var3 = null;
                                }
                                if (k41Var3 == null) {
                                    v51VarB.c(k41Var3);
                                    b41VarB = v51VarB.b();
                                    synchronized (b41VarB.a) {
                                        try {
                                            ArrayList arrayListW0 = oo.w0((Collection) b41VarB.e.f.getValue());
                                            listIterator = arrayListW0.listIterator(arrayListW0.size());
                                            while (true) {
                                                if (listIterator.hasPrevious()) {
                                                    if (((w31) listIterator.previous()).k.equals(w31Var7.k)) {
                                                        iNextIndex2 = listIterator.nextIndex();
                                                        break;
                                                    }
                                                } else {
                                                    iNextIndex2 = -1;
                                                    break;
                                                }
                                            }
                                            arrayListW0.set(iNextIndex2, w31Var7);
                                            b41VarB.b.h(null, arrayListW0);
                                        } catch (Throwable th) {
                                            throw th;
                                        }
                                    }
                                }
                            }
                            z2 = true;
                        }
                    }
                    z2 = false;
                } else if (w31Var3 == null || (k41Var2 = w31Var3.g) == null || k41Var.g.b != k41Var2.g.b) {
                    z2 = false;
                } else {
                    zeVar = new ze();
                    while (d91.z(this.f) >= iNextIndex) {
                        w31 w31Var8 = (w31) to.b0(this.f);
                        q(w31Var8);
                        w31 w31Var9 = new w31(w31Var8.f, w31Var8.g, w31Var8.g.a(bundle), w31Var8.i, w31Var8.j, w31Var8.k, w31Var8.l);
                        iu0 iu0Var3 = w31Var8.i;
                        iu0Var3.getClass();
                        w31Var9.i = iu0Var3;
                        iu0 iu0Var4 = w31Var8.r;
                        iu0Var4.getClass();
                        w31Var9.r = iu0Var4;
                        w31Var9.c();
                        zeVar.addFirst(w31Var9);
                    }
                    while (r5.hasNext()) {
                        n41Var = w31Var6.g.h;
                        if (n41Var != null) {
                            j(w31Var6, f(n41Var.g.b));
                        }
                        this.f.addLast(w31Var6);
                    }
                    while (r0.hasNext()) {
                        v51VarB = this.s.b(w31Var7.g.f);
                        k41Var3 = w31Var7.g;
                        if (k41Var3 == null) {
                            k41Var3 = null;
                        }
                        if (k41Var3 == null) {
                            v51VarB.c(k41Var3);
                            b41VarB = v51VarB.b();
                            synchronized (b41VarB.a) {
                                ArrayList arrayListW1 = oo.w0((Collection) b41VarB.e.f.getValue());
                                listIterator = arrayListW1.listIterator(arrayListW1.size());
                                while (true) {
                                    if (listIterator.hasPrevious()) {
                                        if (((w31) listIterator.previous()).k.equals(w31Var7.k)) {
                                            iNextIndex2 = listIterator.nextIndex();
                                            break;
                                        }
                                    } else {
                                        iNextIndex2 = -1;
                                        break;
                                    }
                                }
                                arrayListW1.set(iNextIndex2, w31Var7);
                                b41VarB.b.h(null, arrayListW1);
                            }
                        }
                    }
                    z2 = true;
                }
            }
            if (!z2) {
                w31 w31VarK = sw0.k(this.a.c, k41Var, bundleA2, h(), this.o);
                v51 v51VarB2 = this.s.b(k41Var.f);
                List listC = d91.C(w31VarK);
                this.u = new qv(ul1Var, this, k41Var, bundleA2, (byte) 5);
                v51VarB2.d(listC, i51Var);
                this.u = null;
            }
        }
        this.b.a();
        Iterator it4 = this.t.values().iterator();
        while (it4.hasNext()) {
            ((b41) it4.next()).d = false;
        }
        if (z || ul1Var.f || z2) {
            b();
        } else {
            r();
        }
    }

    public final boolean l(int i, boolean z, boolean z2) {
        k41 k41Var;
        oc ocVar;
        ze zeVar = this.f;
        if (zeVar.isEmpty()) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = oo.r0(zeVar).iterator();
        do {
            if (!it.hasNext()) {
                k41Var = null;
                break;
            }
            k41Var = ((w31) it.next()).g;
            String str = k41Var.f;
            ocVar = k41Var.g;
            v51 v51VarB = this.s.b(str);
            if (z || ocVar.b != i) {
                arrayList.add(v51VarB);
            }
        } while (ocVar.b != i);
        if (k41Var != null) {
            return c(arrayList, k41Var, z, z2);
        }
        int i2 = k41.j;
        Log.i("NavController", "Ignoring popBackStack to destination " + yi.t(this.a.c, i) + " as it was not found on the current back stack");
        return false;
    }

    public final void m(w31 w31Var, boolean z, ze zeVar) {
        p1 p1Var;
        Set set;
        w31Var.getClass();
        ze zeVar2 = this.f;
        w31 w31Var2 = (w31) zeVar2.last();
        if (!sm.d(w31Var2, w31Var)) {
            dk.s("Attempted to pop ", w31Var.g, ", which is not the top of the back stack (", w31Var2.g, ")");
            return;
        }
        to.b0(zeVar2);
        b41 b41Var = (b41) this.t.get(this.s.b(w31Var2.g.f));
        boolean z2 = true;
        if ((b41Var == null || (set = (Set) b41Var.f.f.getValue()) == null || !set.contains(w31Var2)) && !this.k.containsKey(w31Var2)) {
            z2 = false;
        }
        iu0 iu0Var = w31Var2.p.h;
        iu0 iu0Var2 = iu0.h;
        if (iu0Var.compareTo(iu0Var2) >= 0) {
            if (z) {
                w31Var2.r = iu0Var2;
                w31Var2.c();
                zeVar.addFirst(new z31(w31Var2));
            }
            if (z2) {
                w31Var2.r = iu0Var2;
                w31Var2.c();
            } else {
                w31Var2.r = iu0.f;
                w31Var2.c();
                q(w31Var2);
            }
        }
        if (z || z2 || (p1Var = this.o) == null) {
            return;
        }
        p1Var.n(w31Var2.k);
    }

    public final ArrayList o() {
        iu0 iu0Var;
        ArrayList arrayList = new ArrayList();
        Iterator it = this.t.values().iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            iu0Var = iu0.i;
            if (!zHasNext) {
                break;
            }
            Iterable iterable = (Iterable) ((b41) it.next()).f.f.getValue();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : iterable) {
                w31 w31Var = (w31) obj;
                if (!arrayList.contains(w31Var) && w31Var.r.compareTo(iu0Var) < 0) {
                    arrayList2.add(obj);
                }
            }
            to.Z(arrayList2, arrayList);
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : this.f) {
            w31 w31Var2 = (w31) obj2;
            if (!arrayList.contains(w31Var2) && w31Var2.r.compareTo(iu0Var) >= 0) {
                arrayList3.add(obj2);
            }
        }
        to.Z(arrayList3, arrayList);
        ArrayList arrayList4 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj3 = arrayList.get(i);
            i++;
            if (!(((w31) obj3).g instanceof n41)) {
                arrayList4.add(obj3);
            }
        }
        return arrayList4;
    }

    public final boolean p(int i, Bundle bundle, i51 i51Var) {
        k41 k41Var;
        w31 w31Var;
        k41 k41Var2;
        Bundle bundle2;
        Integer numValueOf = Integer.valueOf(i);
        LinkedHashMap linkedHashMap = this.l;
        int i2 = 0;
        if (!linkedHashMap.containsKey(numValueOf)) {
            return false;
        }
        String str = (String) linkedHashMap.get(Integer.valueOf(i));
        Collection collectionValues = linkedHashMap.values();
        collectionValues.getClass();
        Iterator it = collectionValues.iterator();
        while (it.hasNext()) {
            if (sm.d((String) it.next(), str)) {
                it.remove();
            }
        }
        ze<z31> zeVar = (ze) wa2.e(this.m).remove(str);
        g50 g50Var = this.a.c;
        ArrayList arrayList = new ArrayList();
        w31 w31Var2 = (w31) this.f.g();
        if ((w31Var2 == null || (k41Var = w31Var2.g) == null) && (k41Var = this.c) == null) {
            dk.t("You must call setGraph() before calling getGraph()");
            return false;
        }
        if (zeVar != null) {
            for (z31 z31Var : zeVar) {
                s7 s7Var = z31Var.a;
                s7 s7Var2 = z31Var.a;
                k41 k41VarE = e(s7Var.b, k41Var, null, true);
                if (k41VarE == null) {
                    int i3 = k41.j;
                    dk.r("Restore State failed: destination ", yi.t(g50Var, s7Var2.b), " cannot be found from the current destination ", k41Var);
                    return false;
                }
                iu0 iu0VarH = h();
                p1 p1Var = this.o;
                g50Var.getClass();
                iu0VarH.getClass();
                Bundle bundle3 = (Bundle) s7Var2.d;
                if (bundle3 != null) {
                    Context context = g50Var.a;
                    bundle3.setClassLoader(context != null ? context.getClassLoader() : null);
                    bundle2 = bundle3;
                } else {
                    bundle2 = null;
                }
                arrayList.add(new w31(g50Var, k41VarE, bundle2, iu0VarH, p1Var, (String) s7Var2.c, (Bundle) s7Var2.e));
                k41Var = k41VarE;
            }
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        int size = arrayList.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            if (!(((w31) obj).g instanceof n41)) {
                arrayList3.add(obj);
            }
        }
        int size2 = arrayList3.size();
        int i5 = 0;
        while (i5 < size2) {
            Object obj2 = arrayList3.get(i5);
            i5++;
            w31 w31Var3 = (w31) obj2;
            List list = (List) oo.n0(arrayList2);
            if (sm.d((list == null || (w31Var = (w31) oo.m0(list)) == null || (k41Var2 = w31Var.g) == null) ? null : k41Var2.f, w31Var3.g.f)) {
                list.add(w31Var3);
            } else {
                arrayList2.add(d91.F(w31Var3));
            }
        }
        ul1 ul1Var = new ul1();
        int size3 = arrayList2.size();
        while (i2 < size3) {
            Object obj3 = arrayList2.get(i2);
            i2++;
            List list2 = (List) obj3;
            v51 v51VarB = this.s.b(((w31) oo.g0(list2)).g.f);
            ArrayList arrayList4 = arrayList;
            this.u = new h7(ul1Var, arrayList4, new wl1(), this, bundle, (byte) 2);
            v51VarB.d(list2, i51Var);
            this.u = null;
            arrayList = arrayList4;
        }
        return ul1Var.f;
    }

    public final void q(w31 w31Var) {
        w31Var.getClass();
        w31 w31Var2 = (w31) this.j.remove(w31Var);
        if (w31Var2 == null) {
            return;
        }
        LinkedHashMap linkedHashMap = this.k;
        qf qfVar = (qf) linkedHashMap.get(w31Var2);
        Integer numValueOf = qfVar != null ? Integer.valueOf(qfVar.a.decrementAndGet()) : null;
        if (numValueOf != null && numValueOf.intValue() == 0) {
            b41 b41Var = (b41) this.t.get(this.s.b(w31Var2.g.f));
            if (b41Var != null) {
                b41Var.c(w31Var2);
            }
            linkedHashMap.remove(w31Var2);
        }
    }

    public final void r() {
        qf qfVar;
        Set set;
        ArrayList arrayListW0 = oo.w0(this.f);
        if (arrayListW0.isEmpty()) {
            return;
        }
        ArrayList arrayListF = d91.F(((w31) oo.m0(arrayListW0)).g);
        ArrayList arrayList = new ArrayList();
        if (oo.m0(arrayListF) instanceof x00) {
            Iterator it = oo.r0(arrayListW0).iterator();
            while (it.hasNext()) {
                k41 k41Var = ((w31) it.next()).g;
                arrayList.add(k41Var);
                if (!(k41Var instanceof x00) && !(k41Var instanceof n41)) {
                    break;
                }
            }
        }
        HashMap map = new HashMap();
        for (w31 w31Var : oo.r0(arrayListW0)) {
            iu0 iu0Var = w31Var.r;
            k41 k41Var2 = w31Var.g;
            k41 k41Var3 = (k41) oo.h0(arrayListF);
            iu0 iu0Var2 = iu0.j;
            iu0 iu0Var3 = iu0.i;
            if (k41Var3 != null && k41Var3.g.b == k41Var2.g.b) {
                if (iu0Var != iu0Var2) {
                    b41 b41Var = (b41) this.t.get(this.s.b(w31Var.g.f));
                    if (sm.d((b41Var == null || (set = (Set) b41Var.f.f.getValue()) == null) ? null : Boolean.valueOf(set.contains(w31Var)), Boolean.TRUE) || ((qfVar = (qf) this.k.get(w31Var)) != null && qfVar.a.get() == 0)) {
                        map.put(w31Var, iu0Var3);
                    } else {
                        map.put(w31Var, iu0Var2);
                    }
                }
                k41 k41Var4 = (k41) oo.h0(arrayList);
                if (k41Var4 != null && k41Var4.g.b == k41Var2.g.b) {
                    to.a0(arrayList);
                }
                to.a0(arrayListF);
                n41 n41Var = k41Var2.h;
                if (n41Var != null) {
                    arrayListF.add(n41Var);
                }
            } else if (arrayList.isEmpty() || k41Var2.g.b != ((k41) oo.g0(arrayList)).g.b) {
                w31Var.r = iu0.h;
                w31Var.c();
            } else {
                k41 k41Var5 = (k41) to.a0(arrayList);
                if (iu0Var == iu0Var2) {
                    w31Var.r = iu0Var3;
                    w31Var.c();
                } else if (iu0Var != iu0Var3) {
                    map.put(w31Var, iu0Var3);
                }
                n41 n41Var2 = k41Var5.h;
                if (n41Var2 != null && !arrayList.contains(n41Var2)) {
                    arrayList.add(n41Var2);
                }
            }
        }
        int size = arrayListW0.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListW0.get(i);
            i++;
            w31 w31Var2 = (w31) obj;
            iu0 iu0Var4 = (iu0) map.get(w31Var2);
            if (iu0Var4 != null) {
                w31Var2.getClass();
                w31Var2.r = iu0Var4;
                w31Var2.c();
            } else {
                w31Var2.c();
            }
        }
    }
}
