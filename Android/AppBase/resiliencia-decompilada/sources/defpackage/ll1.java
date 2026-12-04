package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class ll1 extends ns {
    public final ca a;
    public final ke b;
    public final Object c;
    public mn0 d;
    public Throwable e;
    public final ArrayList f;
    public List g;
    public y21 h;
    public final f31 i;
    public final ArrayList j;
    public final ArrayList k;
    public final x21 l;
    public final sk0 m;
    public final x21 n;
    public final x21 o;
    public ArrayList p;
    public y21 q;
    public zl r;
    public final zz1 s;
    public boolean t;
    public final zz1 u;
    public final ke v;
    public final on0 w;
    public final iw x;
    public final sw0 y;
    public static final zz1 z = vy0.a(gf1.i);
    public static final AtomicReference A = new AtomicReference(Boolean.FALSE);

    public ll1(iw iwVar) {
        ca caVar = new ca(new fl1(this, (byte) 0));
        this.a = caVar;
        this.b = new ke(new fl1(this, (byte) 1));
        this.c = new Object();
        this.f = new ArrayList();
        this.h = new y21();
        this.i = new f31(new ss[16]);
        this.j = new ArrayList();
        this.k = new ArrayList();
        this.l = new x21();
        this.m = new sk0((byte) 29);
        this.n = new x21();
        this.o = new x21();
        this.s = vy0.a(null);
        this.u = vy0.a(hl1.h);
        this.v = new ke((byte) 19);
        on0 on0Var = new on0((mn0) iwVar.u(o3.V));
        on0Var.D(new q(this, (byte) 23));
        this.w = on0Var;
        this.x = iwVar.q(caVar).q(on0Var);
        this.y = new sw0((byte) 16);
    }

    public static final void G(ArrayList arrayList, ll1 ll1Var, ss ssVar) {
        arrayList.clear();
        synchronized (ll1Var.c) {
            Iterator it = ll1Var.k.iterator();
            if (it.hasNext()) {
                ((m11) it.next()).getClass();
                throw null;
            }
        }
    }

    public static void w(c31 c31Var) {
        try {
            if (c31Var.w() instanceof wx1) {
                throw new IllegalStateException("Unsupported concurrent change during composition. A state object was modified by composition as well as being modified outside composition.");
            }
            c31Var.c();
        } catch (Throwable th) {
            c31Var.c();
            throw th;
        }
    }

    public final boolean A() {
        return this.i.h != 0 || z() || B() || this.l.j();
    }

    public final boolean B() {
        return !this.t && (((rf) ((mg) this.b.h).c).get() & 134217727) > 0;
    }

    public final boolean C() {
        boolean z2;
        synchronized (this.c) {
            z2 = this.h.h() || this.i.h != 0 || z() || B();
        }
        return z2;
    }

    public final List D() {
        List list = this.g;
        if (list != null) {
            return list;
        }
        ArrayList arrayList = this.f;
        List arrayList2 = arrayList.isEmpty() ? t50.f : new ArrayList(arrayList);
        this.g = arrayList2;
        return arrayList2;
    }

    public final void E() {
        xl xlVarY;
        synchronized (this.c) {
            xlVarY = y();
            if (((hl1) this.u.getValue()).compareTo(hl1.g) <= 0) {
                Throwable th = this.e;
                CancellationException cancellationException = new CancellationException("Recomposer shutdown; frame clock awaiter will never resume");
                cancellationException.initCause(th);
                throw cancellationException;
            }
        }
        if (xlVarY != null) {
            ((zl) xlVarY).h(nc2.a);
        }
    }

    public final void F(ss ssVar) {
        synchronized (this.c) {
            ArrayList arrayList = this.k;
            if (arrayList.size() > 0) {
                ((m11) arrayList.get(0)).getClass();
                throw null;
            }
        }
    }

    public final List H(List list, y21 y21Var) {
        c31 c31VarC;
        ArrayList arrayList;
        HashMap map = new HashMap(list.size());
        int size = list.size();
        for (int i = 0; i < size; i++) {
            Object obj = list.get(i);
            ((m11) obj).getClass();
            Object arrayList2 = map.get(null);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                map.put(null, arrayList2);
            }
            ((ArrayList) arrayList2).add(obj);
        }
        for (Map.Entry entry : map.entrySet()) {
            ss ssVar = (ss) entry.getKey();
            List list2 = (List) entry.getValue();
            if (ssVar.A.F) {
                ks.a("Check failed");
            }
            q qVar = new q(ssVar, (byte) 22);
            h hVar = new h((Object) ssVar, (Object) y21Var, (byte) 19);
            ux1 ux1VarH = dy1.h();
            c31 c31Var = ux1VarH instanceof c31 ? (c31) ux1VarH : null;
            if (c31Var == null || (c31VarC = c31Var.C(qVar, hVar)) == null) {
                dk.t("Cannot create a mutable snapshot of an read-only snapshot");
                return null;
            }
            try {
                ux1 ux1VarJ = c31VarC.j();
                try {
                    synchronized (this.c) {
                        try {
                            arrayList = new ArrayList(list2.size());
                            int size2 = list2.size();
                            for (int i2 = 0; i2 < size2; i2++) {
                                m11 m11Var = (m11) list2.get(i2);
                                x21 x21Var = this.l;
                                m11Var.getClass();
                                Object objA = v11.a(x21Var);
                                arrayList.add(new ic1(m11Var, objA));
                            }
                            int size3 = arrayList.size();
                            for (int i3 = 0; i3 < size3; i3++) {
                                ic1 ic1Var = (ic1) arrayList.get(i3);
                                if (ic1Var.g == null) {
                                    sk0 sk0Var = this.m;
                                    ((m11) ic1Var.f).getClass();
                                    if (((x21) sk0Var.g).b(null)) {
                                        ArrayList arrayList3 = new ArrayList(arrayList.size());
                                        int size4 = arrayList.size();
                                        for (int i4 = 0; i4 < size4; i4++) {
                                            ic1 ic1Var2 = (ic1) arrayList.get(i4);
                                            if (ic1Var2.g == null) {
                                                sk0 sk0Var2 = this.m;
                                                ((m11) ic1Var2.f).getClass();
                                                x21 x21Var2 = (x21) sk0Var2.g;
                                                if (x21Var2.i()) {
                                                    ((x21) sk0Var2.h).a();
                                                }
                                            }
                                            arrayList3.add(ic1Var2);
                                        }
                                        arrayList = arrayList3;
                                        break;
                                    }
                                }
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    int size5 = arrayList.size();
                    for (int i5 = 0; i5 < size5; i5++) {
                        if (((ic1) arrayList.get(i5)).g != null) {
                            int size6 = arrayList.size();
                            for (int i6 = 0; i6 < size6; i6++) {
                                if (((ic1) arrayList.get(i6)).g == null) {
                                    ArrayList arrayList4 = new ArrayList(arrayList.size());
                                    int size7 = arrayList.size();
                                    for (int i7 = 0; i7 < size7; i7++) {
                                        ic1 ic1Var3 = (ic1) arrayList.get(i7);
                                        if (ic1Var3.g == null) {
                                        }
                                    }
                                    synchronized (this.c) {
                                        to.Z(arrayList4, this.k);
                                    }
                                    ArrayList arrayList5 = new ArrayList(arrayList.size());
                                    int size8 = arrayList.size();
                                    for (int i8 = 0; i8 < size8; i8++) {
                                        Object obj2 = arrayList.get(i8);
                                        if (((ic1) obj2).g != null) {
                                            arrayList5.add(obj2);
                                        }
                                    }
                                    arrayList = arrayList5;
                                    break;
                                }
                            }
                            break;
                        }
                    }
                    ssVar.r(arrayList);
                    ux1.q(ux1VarJ);
                    w(c31VarC);
                } catch (Throwable th2) {
                    ux1.q(ux1VarJ);
                    throw th2;
                }
            } catch (Throwable th3) {
                w(c31VarC);
                throw th3;
            }
        }
        return oo.v0(map.keySet());
    }

    public final ss I(ss ssVar, y21 y21Var) {
        c31 c31VarC;
        if (ssVar.A.F || ssVar.B == 3) {
            return null;
        }
        y21 y21Var2 = this.q;
        if (y21Var2 == null || !y21Var2.c(ssVar)) {
            q qVar = new q(ssVar, (byte) 22);
            h hVar = new h((Object) ssVar, (Object) y21Var, (byte) 19);
            ux1 ux1VarH = dy1.h();
            c31 c31Var = ux1VarH instanceof c31 ? (c31) ux1VarH : null;
            if (c31Var == null || (c31VarC = c31Var.C(qVar, hVar)) == null) {
                dk.t("Cannot create a mutable snapshot of an read-only snapshot");
            } else {
                try {
                    ux1 ux1VarJ = c31VarC.j();
                    if (y21Var != null) {
                        try {
                            if (y21Var.h()) {
                                k9 k9Var = new k9((Object) y21Var, (Object) ssVar, (byte) 16);
                                he0 he0Var = ssVar.A;
                                if (he0Var.F) {
                                    ks.a("Preparing a composition while composing is not supported");
                                }
                                he0Var.F = true;
                                try {
                                    k9Var.a();
                                    he0Var.F = false;
                                } catch (Throwable th) {
                                    he0Var.F = false;
                                    throw th;
                                }
                            }
                        } catch (Throwable th2) {
                            ux1.q(ux1VarJ);
                            throw th2;
                        }
                    }
                    boolean zW = ssVar.w();
                    ux1.q(ux1VarJ);
                    w(c31VarC);
                    if (zW) {
                        return ssVar;
                    }
                } catch (Throwable th3) {
                    w(c31VarC);
                    throw th3;
                }
            }
        }
        return null;
    }

    public final void J(Throwable th, ss ssVar) throws Throwable {
        if (!((Boolean) A.get()).booleanValue() || (th instanceof qr)) {
            synchronized (this.c) {
                Log.e("ComposeInternal", "Error was captured in composition.", th);
                gl1 gl1Var = (gl1) this.s.getValue();
                if (gl1Var != null) {
                    throw gl1Var.a;
                }
                zz1 zz1Var = this.s;
                gl1 gl1Var2 = new gl1(th);
                zz1Var.getClass();
                zz1Var.h(null, gl1Var2);
            }
            throw th;
        }
        synchronized (this.c) {
            try {
                Log.e("ComposeInternal", "Error was captured in composition while live edit was enabled.", th);
                this.j.clear();
                this.i.g();
                this.h = new y21();
                this.k.clear();
                this.l.a();
                this.n.a();
                zz1 zz1Var2 = this.s;
                gl1 gl1Var3 = new gl1(th);
                zz1Var2.getClass();
                zz1Var2.h(null, gl1Var3);
                if (ssVar != null) {
                    L(ssVar);
                }
                if (y() != null) {
                    ks.a("expected to go to inactive state due to composition error");
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final boolean K() {
        boolean zA;
        synchronized (this.c) {
            if (this.h.g()) {
                return A();
            }
            List listD = D();
            kr1 kr1Var = new kr1(this.h);
            this.h = new y21();
            try {
                int size = listD.size();
                for (int i = 0; i < size; i++) {
                    ((ss) listD.get(i)).x(kr1Var);
                    if (((hl1) this.u.getValue()).compareTo(hl1.g) <= 0) {
                        break;
                    }
                }
                synchronized (this.c) {
                    if (y() != null) {
                        throw new IllegalStateException("called outside of runRecomposeAndApplyChanges");
                    }
                    zA = A();
                }
                return zA;
            } catch (Throwable th) {
                synchronized (this.c) {
                    y21 y21Var = this.h;
                    int i2 = y21Var.d;
                    Iterator<E> it = kr1Var.iterator();
                    while (it.hasNext()) {
                        y21Var.k(it.next());
                    }
                    throw th;
                }
            }
        }
    }

    public final void L(ss ssVar) {
        ArrayList arrayList = this.p;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.p = arrayList;
        }
        if (!arrayList.contains(ssVar)) {
            arrayList.add(ssVar);
        }
        if (this.f.remove(ssVar)) {
            this.g = null;
        }
    }

    @Override // defpackage.ns
    public final void a(ss ssVar, od0 od0Var) throws Throwable {
        hl1 hl1Var;
        boolean zContains;
        c31 c31VarC;
        boolean z2 = ssVar.A.F;
        synchronized (this.c) {
            hl1 hl1Var2 = (hl1) this.u.getValue();
            hl1Var = hl1.g;
            zContains = hl1Var2.compareTo(hl1Var) > 0 ? true ^ D().contains(ssVar) : true;
        }
        try {
            q qVar = new q(ssVar, (byte) 22);
            h hVar = new h((Object) ssVar, (Object) null, (byte) 19);
            ux1 ux1VarH = dy1.h();
            c31 c31Var = ux1VarH instanceof c31 ? (c31) ux1VarH : null;
            if (c31Var == null || (c31VarC = c31Var.C(qVar, hVar)) == null) {
                throw new IllegalStateException("Cannot create a mutable snapshot of an read-only snapshot");
            }
            try {
                ux1 ux1VarJ = c31VarC.j();
                try {
                    ssVar.j(od0Var);
                    ux1.q(ux1VarJ);
                    w(c31VarC);
                    synchronized (this.c) {
                        if (((hl1) this.u.getValue()).compareTo(hl1Var) > 0 && !D().contains(ssVar)) {
                            this.f.add(ssVar);
                            this.g = null;
                        }
                    }
                    if (!z2) {
                        dy1.h().m();
                    }
                    try {
                        F(ssVar);
                        try {
                            ssVar.d();
                            ssVar.f();
                            if (z2) {
                                return;
                            }
                            dy1.h().m();
                        } catch (Throwable th) {
                            J(th, null);
                        }
                    } catch (Throwable th2) {
                        J(th2, ssVar);
                    }
                } catch (Throwable th3) {
                    ux1.q(ux1VarJ);
                    throw th3;
                }
            } catch (Throwable th4) {
                w(c31VarC);
                throw th4;
            }
        } catch (Throwable th5) {
            if (zContains) {
                synchronized (this.c) {
                }
            }
            J(th5, ssVar);
        }
    }

    @Override // defpackage.ns
    public final y21 b(ss ssVar, yw1 yw1Var, od0 od0Var) {
        ke keVar = this.v;
        try {
            yw1 yw1Var2 = ssVar.u;
            ssVar.u = yw1Var;
            try {
                a(ssVar, od0Var);
                y21 y21Var = (y21) keVar.f();
                if (y21Var == null) {
                    y21Var = jr1.a;
                    y21Var.getClass();
                }
                ssVar.u = yw1Var2;
                keVar.z(null);
                return y21Var;
            } catch (Throwable th) {
                ssVar.u = yw1Var2;
                throw th;
            }
        } catch (Throwable th2) {
            keVar.z(null);
            throw th2;
        }
    }

    @Override // defpackage.ns
    public final iw j() {
        return this.x;
    }

    @Override // defpackage.ns
    public final void l(ss ssVar) {
        xl xlVarY;
        synchronized (this.c) {
            if (this.i.h(ssVar)) {
                xlVarY = null;
            } else {
                this.i.b(ssVar);
                xlVarY = y();
            }
        }
        if (xlVarY != null) {
            ((zl) xlVarY).h(nc2.a);
        }
    }

    @Override // defpackage.ns
    public final l11 m(m11 m11Var) {
        l11 l11Var;
        synchronized (this.c) {
            l11Var = (l11) this.n.l(m11Var);
        }
        return l11Var;
    }

    @Override // defpackage.ns
    public final y21 n(ss ssVar, yw1 yw1Var, y21 y21Var) {
        ke keVar = this.v;
        try {
            K();
            ssVar.x(new kr1(y21Var));
            yw1 yw1Var2 = ssVar.u;
            ssVar.u = yw1Var;
            try {
                ss ssVarI = I(ssVar, null);
                if (ssVarI != null) {
                    F(ssVar);
                    ssVarI.d();
                    ssVarI.f();
                }
                y21 y21Var2 = (y21) keVar.f();
                if (y21Var2 == null) {
                    y21Var2 = jr1.a;
                    y21Var2.getClass();
                }
                ssVar.u = yw1Var2;
                keVar.z(null);
                return y21Var2;
            } catch (Throwable th) {
                ssVar.u = yw1Var2;
                throw th;
            }
        } catch (Throwable th2) {
            keVar.z(null);
            throw th2;
        }
    }

    @Override // defpackage.ns
    public final void q(el1 el1Var) {
        ke keVar = this.v;
        y21 y21Var = (y21) keVar.f();
        if (y21Var == null) {
            y21 y21Var2 = jr1.a;
            y21Var = new y21();
            keVar.z(y21Var);
        }
        y21Var.a(el1Var);
    }

    @Override // defpackage.ns
    public final void r(ss ssVar) {
        synchronized (this.c) {
            try {
                y21 y21Var = this.q;
                if (y21Var == null) {
                    y21 y21Var2 = jr1.a;
                    y21Var = new y21();
                    this.q = y21Var;
                }
                y21Var.a(ssVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.ns
    public final am s(g8 g8Var) {
        ke keVar = this.b;
        mg mgVar = (mg) keVar.h;
        k61 k61Var = new k61();
        k61Var.a = g8Var;
        return mgVar.d(k61Var, (k9) keVar.i);
    }

    @Override // defpackage.ns
    public final void v(ss ssVar) {
        synchronized (this.c) {
            if (this.f.remove(ssVar)) {
                this.g = null;
            }
            this.i.j(ssVar);
            this.j.remove(ssVar);
        }
    }

    public final void x() {
        synchronized (this.c) {
            if (((hl1) this.u.getValue()).compareTo(hl1.j) >= 0) {
                zz1 zz1Var = this.u;
                hl1 hl1Var = hl1.g;
                zz1Var.getClass();
                zz1Var.h(null, hl1Var);
            }
        }
        this.w.d(null);
    }

    public final xl y() {
        zz1 zz1Var = this.u;
        int iCompareTo = ((hl1) zz1Var.getValue()).compareTo(hl1.g);
        zz1 zz1Var2 = this.s;
        ArrayList arrayList = this.k;
        ArrayList arrayList2 = this.j;
        f31 f31Var = this.i;
        if (iCompareTo > 0) {
            Object value = zz1Var2.getValue();
            hl1 hl1Var = hl1.k;
            hl1 hl1Var2 = hl1.h;
            if (value == null) {
                if (this.d == null) {
                    this.h = new y21();
                    f31Var.g();
                    if (z() || B()) {
                        hl1Var2 = hl1.i;
                    }
                } else {
                    hl1Var2 = (f31Var.h != 0 || this.h.h() || !arrayList2.isEmpty() || !arrayList.isEmpty() || z() || B() || this.l.j()) ? hl1Var : hl1.j;
                }
            }
            zz1Var.h(null, hl1Var2);
            if (hl1Var2 != hl1Var) {
                return null;
            }
            zl zlVar = this.r;
            this.r = null;
            return zlVar;
        }
        List listD = D();
        int size = listD.size();
        for (int i = 0; i < size; i++) {
        }
        this.f.clear();
        this.g = t50.f;
        this.h = new y21();
        f31Var.g();
        arrayList2.clear();
        arrayList.clear();
        this.p = null;
        zl zlVar2 = this.r;
        if (zlVar2 != null) {
            zlVar2.m(null);
        }
        this.r = null;
        zz1Var2.g(null);
        return null;
    }

    public final boolean z() {
        return !this.t && (((rf) ((mg) this.a.h).c).get() & 134217727) > 0;
    }
}
