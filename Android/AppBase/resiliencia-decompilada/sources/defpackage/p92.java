package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class p92 implements wz1 {
    public final va2 f;
    public final jd1 g;
    public final jd1 h;
    public final jd1 i;
    public jt1 j;
    public n32 k;
    public final jd1 l;
    public final fd1 m;
    public boolean n;
    public final jd1 o;
    public sb p;
    public final hd1 q;
    public boolean r;
    public final lz1 s;
    public final /* synthetic */ r92 t;

    public p92(r92 r92Var, Object obj, sb sbVar, va2 va2Var) {
        this.t = r92Var;
        this.f = va2Var;
        jd1 jd1VarM = u71.m(obj);
        this.g = jd1VarM;
        Object objK = null;
        jd1 jd1VarM2 = u71.m(qk.S(0.0f, 0.0f, null, 7));
        this.h = jd1VarM2;
        this.i = u71.m(new n32((y70) jd1VarM2.getValue(), va2Var, obj, jd1VarM.getValue(), sbVar));
        this.l = u71.m(Boolean.TRUE);
        this.m = new fd1(-1.0f);
        this.o = u71.m(obj);
        this.p = sbVar;
        this.q = new hd1(a().c());
        Float f = (Float) xf2.a.get(va2Var);
        if (f != null) {
            float fFloatValue = f.floatValue();
            sb sbVar2 = (sb) va2Var.a.k(obj);
            int iB = sbVar2.b();
            for (int i = 0; i < iB; i++) {
                sbVar2.e(i, fFloatValue);
            }
            objK = this.f.b.k(sbVar2);
        }
        this.s = qk.S(0.0f, 0.0f, objK, 3);
    }

    public final n32 a() {
        return (n32) this.i.getValue();
    }

    public final void b(long j) {
        if (this.m.g() == -1.0f) {
            this.r = true;
            if (sm.d(a().c, a().d)) {
                c(a().c);
            } else {
                c(a().b(j));
                this.p = a().f(j);
            }
        }
    }

    public final void c(Object obj) {
        this.o.setValue(obj);
    }

    public final void e(Object obj, boolean z) {
        n32 n32Var = this.k;
        Object obj2 = n32Var != null ? n32Var.c : null;
        jd1 jd1Var = this.g;
        boolean zD = sm.d(obj2, jd1Var.getValue());
        hd1 hd1Var = this.q;
        jd1 jd1Var2 = this.i;
        y70 y70Var = this.s;
        if (zD) {
            jd1Var2.setValue(new n32(y70Var, this.f, obj, obj, this.p.c()));
            this.n = true;
            hd1Var.h(a().c());
            return;
        }
        jd1 jd1Var3 = this.h;
        if (!z || this.r || (((y70) jd1Var3.getValue()) instanceof lz1)) {
            y70Var = (y70) jd1Var3.getValue();
        }
        r92 r92Var = this.t;
        long jE = r92Var.e();
        jd1 jd1Var4 = r92Var.h;
        jd1Var2.setValue(new n32(jE <= 0 ? y70Var : new sz1(y70Var, r92Var.e()), this.f, obj, jd1Var.getValue(), this.p));
        hd1Var.h(a().c());
        this.n = false;
        jd1Var4.setValue(Boolean.TRUE);
        if (r92Var.g()) {
            py1 py1Var = r92Var.i;
            int size = py1Var.size();
            for (int i = 0; i < size; i++) {
                p92 p92Var = (p92) py1Var.get(i);
                p92Var.q.g();
                p92Var.b(0L);
            }
            jd1Var4.setValue(Boolean.FALSE);
        }
    }

    public final void f(Object obj, Object obj2, y70 y70Var) {
        this.g.setValue(obj2);
        this.h.setValue(y70Var);
        if (sm.d(a().d, obj) && sm.d(a().c, obj2)) {
            return;
        }
        e(obj, false);
    }

    public final void g(Object obj, y70 y70Var) {
        if (this.n) {
            n32 n32Var = this.k;
            if (sm.d(obj, n32Var != null ? n32Var.c : null)) {
                return;
            }
        }
        jd1 jd1Var = this.g;
        boolean zD = sm.d(jd1Var.getValue(), obj);
        fd1 fd1Var = this.m;
        if (zD && fd1Var.g() == -1.0f) {
            return;
        }
        jd1Var.setValue(obj);
        this.h.setValue(y70Var);
        Object value = fd1Var.g() == -3.0f ? obj : this.o.getValue();
        jd1 jd1Var2 = this.l;
        e(value, !((Boolean) jd1Var2.getValue()).booleanValue());
        jd1Var2.setValue(Boolean.valueOf(fd1Var.g() == -3.0f));
        if (fd1Var.g() >= 0.0f) {
            c(a().b((long) (fd1Var.g() * a().c())));
        } else if (fd1Var.g() == -3.0f) {
            c(obj);
        }
        this.n = false;
        fd1Var.h(-1.0f);
    }

    @Override // defpackage.wz1
    public final Object getValue() {
        return this.o.getValue();
    }

    public final String toString() {
        return "current value: " + this.o.getValue() + ", target: " + this.g.getValue() + ", spec: " + ((y70) this.h.getValue());
    }
}
