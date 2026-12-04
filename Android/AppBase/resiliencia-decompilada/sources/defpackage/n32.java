package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class n32 implements jb {
    public final vd2 a;
    public final va2 b;
    public Object c;
    public Object d;
    public sb e;
    public sb f;
    public final sb g;
    public long h;
    public sb i;

    public n32(mb mbVar, va2 va2Var, Object obj, Object obj2, sb sbVar) {
        this.a = mbVar.a(va2Var);
        this.b = va2Var;
        this.c = obj2;
        this.d = obj;
        this.e = (sb) va2Var.a.k(obj);
        kd0 kd0Var = va2Var.a;
        this.f = (sb) kd0Var.k(obj2);
        this.g = sbVar != null ? tm0.o(sbVar) : ((sb) kd0Var.k(obj)).c();
        this.h = -1L;
    }

    @Override // defpackage.jb
    public final boolean a() {
        return this.a.a();
    }

    @Override // defpackage.jb
    public final Object b(long j) {
        if (g(j)) {
            return this.c;
        }
        sb sbVarP = this.a.p(j, this.e, this.f, this.g);
        int iB = sbVarP.b();
        for (int i = 0; i < iB; i++) {
            if (Float.isNaN(sbVarP.a(i))) {
                ni1.b("AnimationVector cannot contain a NaN. " + sbVarP + ". Animation: " + this + ", playTimeNanos: " + j);
            }
        }
        return this.b.b.k(sbVarP);
    }

    @Override // defpackage.jb
    public final long c() {
        long j = this.h;
        if (j >= 0) {
            return j;
        }
        long jB = this.a.b(this.e, this.f, this.g);
        this.h = jB;
        return jB;
    }

    @Override // defpackage.jb
    public final va2 d() {
        return this.b;
    }

    @Override // defpackage.jb
    public final Object e() {
        return this.c;
    }

    @Override // defpackage.jb
    public final sb f(long j) {
        if (!g(j)) {
            return this.a.l(j, this.e, this.f, this.g);
        }
        sb sbVar = this.i;
        if (sbVar != null) {
            return sbVar;
        }
        sb sbVarQ = this.a.q(this.e, this.f, this.g);
        this.i = sbVarQ;
        return sbVarQ;
    }

    public final void h(Object obj) {
        if (sm.d(obj, this.d)) {
            return;
        }
        this.d = obj;
        this.e = (sb) this.b.a.k(obj);
        this.i = null;
        this.h = -1L;
    }

    public final void i(Object obj) {
        if (sm.d(this.c, obj)) {
            return;
        }
        this.c = obj;
        this.f = (sb) this.b.a.k(obj);
        this.i = null;
        this.h = -1L;
    }

    public final String toString() {
        return "TargetBasedAnimation: " + this.d + " -> " + this.c + ",initial velocity: " + this.g + ", duration: " + (c() / 1000000) + " ms,animationSpec: " + this.a;
    }
}
