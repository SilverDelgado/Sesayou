package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class bu0 {
    public final jd1 A;
    public final jd1 B;
    public t42 a;
    public final el1 b;
    public final uy1 c;
    public final sk0 d;
    public r62 e;
    public final jd1 f;
    public final jd1 g;
    public lq0 h;
    public final jd1 i;
    public xb j;
    public final jd1 k;
    public final jd1 l;
    public final jd1 m;
    public final jd1 n;
    public final jd1 o;
    public boolean p;
    public final jd1 q;
    public final ke r;
    public final jd1 s;
    public final jd1 t;
    public kd0 u;
    public final rv v;
    public final rv w;
    public final rv x;
    public final s7 y;
    public long z;

    /* JADX WARN: Multi-variable type inference failed */
    public bu0(t42 t42Var, el1 el1Var, uy1 uy1Var) {
        this.a = t42Var;
        this.b = el1Var;
        this.c = uy1Var;
        sk0 sk0Var = new sk0((byte) 15, false);
        xb xbVar = yb.a;
        long j = d72.b;
        i62 i62Var = new i62(xbVar, j, (d72) null);
        sk0Var.g = i62Var;
        sk0Var.h = new s40(xbVar, i62Var.b);
        this.d = sk0Var;
        Boolean bool = Boolean.FALSE;
        this.f = u71.m(bool);
        this.g = u71.m(new h20(0.0f));
        this.i = u71.m(null);
        this.k = u71.m(tf0.f);
        this.l = u71.m(bool);
        this.m = u71.m(bool);
        this.n = u71.m(bool);
        this.o = u71.m(bool);
        this.p = true;
        this.q = u71.m(Boolean.TRUE);
        this.r = new ke(uy1Var);
        this.s = u71.m(bool);
        this.t = u71.m(bool);
        this.u = new au0((byte) (0 == true ? 1 : 0));
        this.v = new rv(this, (byte) 2);
        this.w = new rv(this, (byte) 3);
        this.x = new rv(this, (byte) 4);
        this.y = d91.h();
        this.z = vo.g;
        this.A = u71.m(new d72(j));
        this.B = u71.m(new d72(j));
    }

    public final tf0 a() {
        return (tf0) this.k.getValue();
    }

    public final boolean b() {
        return ((Boolean) this.f.getValue()).booleanValue();
    }

    public final lq0 c() {
        lq0 lq0Var = this.h;
        if (lq0Var == null || !lq0Var.B()) {
            return null;
        }
        return lq0Var;
    }

    public final x62 d() {
        return (x62) this.i.getValue();
    }

    public final void e(long j) {
        this.B.setValue(new d72(j));
    }

    /* JADX WARN: Failed to analyze thrown exceptions
    java.util.ConcurrentModificationException
    	at java.base/java.util.ArrayList$Itr.checkForComodification(Unknown Source)
    	at java.base/java.util.ArrayList$Itr.next(Unknown Source)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:130)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:68)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.checkInsn(MethodThrowsVisitor.java:178)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:131)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:68)
     */
    public final void f(long j) {
        this.A.setValue(new d72(j));
    }
}
