package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class r92 {
    public final wr a;
    public final r92 b;
    public final String c;
    public final jd1 d;
    public final jd1 e;
    public final hd1 f = new hd1(0);
    public final hd1 g = new hd1(Long.MIN_VALUE);
    public final jd1 h;
    public final py1 i;
    public final py1 j;
    public final jd1 k;
    public final h00 l;

    public r92(wr wrVar, r92 r92Var, String str) {
        this.a = wrVar;
        this.b = r92Var;
        this.c = str;
        this.d = u71.m(wrVar.f());
        this.e = u71.m(new o92(wrVar.f(), wrVar.f()));
        Boolean bool = Boolean.FALSE;
        this.h = u71.m(bool);
        this.i = new py1();
        this.j = new py1();
        this.k = u71.m(bool);
        this.l = jy1.b(new j92(this, (byte) 1));
        wrVar.k(this);
    }

    public final void a(final Object obj, he0 he0Var, final int i) {
        he0Var.X(-1493585151);
        int i2 = (he0Var.f(obj) ? 4 : 2) | i;
        if ((i & 48) == 0) {
            i2 |= he0Var.f(this) ? 32 : 16;
        }
        byte b = 0;
        if (he0Var.O(i2 & 1, (i2 & 19) != 18)) {
            if (g()) {
                he0Var.W(416369985);
            } else {
                he0Var.W(466062241);
                p(obj);
                int i3 = i2 & 112;
                boolean z = i3 == 32;
                Object objL = he0Var.L();
                wg wgVar = fs.a;
                if (z || objL == wgVar) {
                    objL = jy1.b(new j92(this, b));
                    he0Var.g0(objL);
                }
                if (((Boolean) ((wz1) objL).getValue()).booleanValue()) {
                    he0Var.W(466470356);
                    Object objL2 = he0Var.L();
                    if (objL2 == wgVar) {
                        objL2 = qk.y(he0Var);
                        he0Var.g0(objL2);
                    }
                    rw rwVar = (rw) objL2;
                    boolean zH = he0Var.h(rwVar) | (i3 == 32);
                    Object objL3 = he0Var.L();
                    if (zH || objL3 == wgVar) {
                        objL3 = new h((Object) rwVar, (Object) this, (byte) 28);
                        he0Var.g0(objL3);
                    }
                    qk.d(rwVar, this, (kd0) objL3, he0Var);
                } else {
                    he0Var.W(416369985);
                }
                he0Var.p(false);
            }
            he0Var.p(false);
        } else {
            he0Var.R();
        }
        el1 el1VarR = he0Var.r();
        if (el1VarR != null) {
            el1VarR.d = new od0() { // from class: k92
                @Override // defpackage.od0
                public final Object g(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int iV = ib1.v(i | 1);
                    this.f.a(obj, (he0) obj2, iV);
                    return nc2.a;
                }
            };
        }
    }

    public final long b() {
        py1 py1Var = this.i;
        int size = py1Var.size();
        long jMax = 0;
        for (int i = 0; i < size; i++) {
            jMax = Math.max(jMax, ((p92) py1Var.get(i)).q.g());
        }
        py1 py1Var2 = this.j;
        int size2 = py1Var2.size();
        for (int i2 = 0; i2 < size2; i2++) {
            jMax = Math.max(jMax, ((r92) py1Var2.get(i2)).b());
        }
        return jMax;
    }

    public final void c() {
        py1 py1Var = this.i;
        int size = py1Var.size();
        for (int i = 0; i < size; i++) {
            p92 p92Var = (p92) py1Var.get(i);
            p92Var.k = null;
            p92Var.j = null;
            p92Var.n = false;
        }
        py1 py1Var2 = this.j;
        int size2 = py1Var2.size();
        for (int i2 = 0; i2 < size2; i2++) {
            ((r92) py1Var2.get(i2)).c();
        }
    }

    public final boolean d() {
        py1 py1Var = this.i;
        int size = py1Var.size();
        for (int i = 0; i < size; i++) {
            if (((p92) py1Var.get(i)).j != null) {
                return true;
            }
        }
        py1 py1Var2 = this.j;
        int size2 = py1Var2.size();
        for (int i2 = 0; i2 < size2; i2++) {
            if (((r92) py1Var2.get(i2)).d()) {
                return true;
            }
        }
        return false;
    }

    public final long e() {
        r92 r92Var = this.b;
        return r92Var != null ? r92Var.e() : this.f.g();
    }

    public final n92 f() {
        return (n92) this.e.getValue();
    }

    public final boolean g() {
        return ((Boolean) this.k.getValue()).booleanValue();
    }

    public final void h(long j, boolean z) {
        hd1 hd1Var = this.g;
        long jG = hd1Var.g();
        wr wrVar = this.a;
        if (jG == Long.MIN_VALUE) {
            hd1Var.h(j);
            ((jd1) wrVar.a).setValue(Boolean.TRUE);
        } else if (!((Boolean) ((jd1) wrVar.a).getValue()).booleanValue()) {
            ((jd1) wrVar.a).setValue(Boolean.TRUE);
        }
        this.h.setValue(Boolean.FALSE);
        py1 py1Var = this.i;
        int size = py1Var.size();
        boolean z2 = true;
        for (int i = 0; i < size; i++) {
            p92 p92Var = (p92) py1Var.get(i);
            jd1 jd1Var = p92Var.l;
            jd1 jd1Var2 = p92Var.l;
            if (!((Boolean) jd1Var.getValue()).booleanValue()) {
                long jC = z ? p92Var.a().c() : j;
                p92Var.c(p92Var.a().b(jC));
                p92Var.p = p92Var.a().f(jC);
                if (p92Var.a().g(jC)) {
                    jd1Var2.setValue(Boolean.TRUE);
                }
            }
            if (!((Boolean) jd1Var2.getValue()).booleanValue()) {
                z2 = false;
            }
        }
        py1 py1Var2 = this.j;
        int size2 = py1Var2.size();
        for (int i2 = 0; i2 < size2; i2++) {
            r92 r92Var = (r92) py1Var2.get(i2);
            jd1 jd1Var3 = r92Var.d;
            wr wrVar2 = r92Var.a;
            if (!sm.d(jd1Var3.getValue(), wrVar2.f())) {
                r92Var.h(j, z);
            }
            if (!sm.d(r92Var.d.getValue(), wrVar2.f())) {
                z2 = false;
            }
        }
        if (z2) {
            i();
        }
    }

    public final void i() {
        this.g.h(Long.MIN_VALUE);
        wr wrVar = this.a;
        if (wrVar instanceof e31) {
            ((e31) wrVar).j(this.d.getValue());
        }
        n(0L);
        ((jd1) wrVar.a).setValue(Boolean.FALSE);
        py1 py1Var = this.j;
        int size = py1Var.size();
        for (int i = 0; i < size; i++) {
            ((r92) py1Var.get(i)).i();
        }
    }

    public final void j(float f) {
        py1 py1Var = this.i;
        int size = py1Var.size();
        for (int i = 0; i < size; i++) {
            p92 p92Var = (p92) py1Var.get(i);
            p92Var.getClass();
            if (f == -4.0f || f == -5.0f) {
                n32 n32Var = p92Var.k;
                if (n32Var != null) {
                    p92Var.a().h(n32Var.c);
                    p92Var.j = null;
                    p92Var.k = null;
                }
                Object obj = f == -4.0f ? p92Var.a().d : p92Var.a().c;
                p92Var.a().h(obj);
                p92Var.a().i(obj);
                p92Var.c(obj);
                p92Var.q.h(p92Var.a().c());
            } else {
                p92Var.m.h(f);
            }
        }
        py1 py1Var2 = this.j;
        int size2 = py1Var2.size();
        for (int i2 = 0; i2 < size2; i2++) {
            ((r92) py1Var2.get(i2)).j(f);
        }
    }

    public final void k(Object obj, Object obj2) {
        this.g.h(Long.MIN_VALUE);
        wr wrVar = this.a;
        ((jd1) wrVar.a).setValue(Boolean.FALSE);
        boolean zG = g();
        jd1 jd1Var = this.d;
        if (!zG || !sm.d(wrVar.f(), obj) || !sm.d(jd1Var.getValue(), obj2)) {
            if (!sm.d(wrVar.f(), obj) && (wrVar instanceof e31)) {
                ((e31) wrVar).j(obj);
            }
            jd1Var.setValue(obj2);
            this.k.setValue(Boolean.TRUE);
            this.e.setValue(new o92(obj, obj2));
        }
        py1 py1Var = this.j;
        int size = py1Var.size();
        for (int i = 0; i < size; i++) {
            r92 r92Var = (r92) py1Var.get(i);
            r92Var.getClass();
            if (r92Var.g()) {
                r92Var.k(r92Var.a.f(), r92Var.d.getValue());
            }
        }
        py1 py1Var2 = this.i;
        int size2 = py1Var2.size();
        for (int i2 = 0; i2 < size2; i2++) {
            ((p92) py1Var2.get(i2)).b(0L);
        }
    }

    public final void l(long j) {
        hd1 hd1Var = this.g;
        if (hd1Var.g() == Long.MIN_VALUE) {
            hd1Var.h(j);
        }
        n(j);
        this.h.setValue(Boolean.FALSE);
        py1 py1Var = this.i;
        int size = py1Var.size();
        for (int i = 0; i < size; i++) {
            ((p92) py1Var.get(i)).b(j);
        }
        py1 py1Var2 = this.j;
        int size2 = py1Var2.size();
        for (int i2 = 0; i2 < size2; i2++) {
            r92 r92Var = (r92) py1Var2.get(i2);
            if (!sm.d(r92Var.d.getValue(), r92Var.a.f())) {
                r92Var.l(j);
            }
        }
    }

    public final void m(jt1 jt1Var) {
        py1 py1Var = this.i;
        int size = py1Var.size();
        for (int i = 0; i < size; i++) {
            p92 p92Var = (p92) py1Var.get(i);
            jd1 jd1Var = p92Var.o;
            if (!sm.d(p92Var.a().c, p92Var.a().d)) {
                p92Var.k = p92Var.a();
                p92Var.j = jt1Var;
            }
            p92Var.i.setValue(new n32(p92Var.s, p92Var.f, jd1Var.getValue(), jd1Var.getValue(), p92Var.p.c()));
            p92Var.q.h(p92Var.a().c());
            p92Var.n = true;
        }
        py1 py1Var2 = this.j;
        int size2 = py1Var2.size();
        for (int i2 = 0; i2 < size2; i2++) {
            ((r92) py1Var2.get(i2)).m(jt1Var);
        }
    }

    public final void n(long j) {
        if (this.b == null) {
            this.f.h(j);
        }
    }

    public final void o() {
        n32 n32Var;
        py1 py1Var = this.i;
        int size = py1Var.size();
        for (int i = 0; i < size; i++) {
            p92 p92Var = (p92) py1Var.get(i);
            jt1 jt1Var = p92Var.j;
            if (jt1Var != null && (n32Var = p92Var.k) != null) {
                long jQ = vy0.Q(jt1Var.g * ((double) jt1Var.d));
                Object objB = n32Var.b(jQ);
                if (p92Var.n) {
                    p92Var.a().i(objB);
                }
                p92Var.a().h(objB);
                p92Var.q.h(p92Var.a().c());
                if (p92Var.m.g() == -2.0f || p92Var.n) {
                    p92Var.c(objB);
                } else {
                    p92Var.b(p92Var.t.e());
                }
                if (jQ >= jt1Var.g) {
                    p92Var.j = null;
                    p92Var.k = null;
                } else {
                    jt1Var.c = false;
                }
            }
        }
        py1 py1Var2 = this.j;
        int size2 = py1Var2.size();
        for (int i2 = 0; i2 < size2; i2++) {
            ((r92) py1Var2.get(i2)).o();
        }
    }

    public final void p(Object obj) {
        jd1 jd1Var = this.d;
        if (sm.d(jd1Var.getValue(), obj)) {
            return;
        }
        this.e.setValue(new o92(jd1Var.getValue(), obj));
        wr wrVar = this.a;
        if (!sm.d(wrVar.f(), jd1Var.getValue())) {
            wrVar.j(jd1Var.getValue());
        }
        jd1Var.setValue(obj);
        if (this.g.g() == Long.MIN_VALUE) {
            this.h.setValue(Boolean.TRUE);
        }
        py1 py1Var = this.i;
        int size = py1Var.size();
        for (int i = 0; i < size; i++) {
            ((p92) py1Var.get(i)).m.h(-2.0f);
        }
    }

    public final String toString() {
        py1 py1Var = this.i;
        int size = py1Var.size();
        String str = "Transition animation values: ";
        for (int i = 0; i < size; i++) {
            str = str + ((p92) py1Var.get(i)) + ", ";
        }
        return str;
    }
}
