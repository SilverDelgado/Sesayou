package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class cz1 implements tb {
    public final k62 a;
    public final long b;
    public final ya0 c;
    public final wa0 d;
    public final xa0 e;
    public final w22 f;
    public final String g;
    public final long h;
    public final yg i;
    public final l62 j;
    public final ow0 k;
    public final long l;
    public final r42 m;
    public final gw1 n;
    public final og1 o;
    public final x30 p;

    public cz1(long j, long j2, ya0 ya0Var, wa0 wa0Var, xa0 xa0Var, w22 w22Var, String str, long j3, yg ygVar, l62 l62Var, ow0 ow0Var, long j4, r42 r42Var, gw1 gw1Var, int i) {
        this((i & 1) != 0 ? vo.g : j, (i & 2) != 0 ? n72.c : j2, (i & 4) != 0 ? null : ya0Var, (i & 8) != 0 ? null : wa0Var, (i & 16) != 0 ? null : xa0Var, (i & 32) != 0 ? null : w22Var, (i & 64) != 0 ? null : str, (i & 128) != 0 ? n72.c : j3, (i & 256) != 0 ? null : ygVar, (i & 512) != 0 ? null : l62Var, (i & 1024) != 0 ? null : ow0Var, (i & 2048) != 0 ? vo.g : j4, (i & 4096) != 0 ? null : r42Var, (i & 8192) != 0 ? null : gw1Var, (og1) null);
    }

    public final boolean a(cz1 cz1Var) {
        if (this == cz1Var) {
            return true;
        }
        if (!n72.a(this.b, cz1Var.b) || !sm.d(this.c, cz1Var.c) || !sm.d(this.d, cz1Var.d) || !sm.d(this.e, cz1Var.e) || !sm.d(this.f, cz1Var.f) || !sm.d(this.g, cz1Var.g) || !n72.a(this.h, cz1Var.h) || !sm.d(this.i, cz1Var.i) || !sm.d(this.j, cz1Var.j) || !sm.d(this.k, cz1Var.k)) {
            return false;
        }
        long j = cz1Var.l;
        int i = vo.h;
        return yb2.a(this.l, j) && sm.d(this.o, cz1Var.o);
    }

    public final boolean b(cz1 cz1Var) {
        return sm.d(this.a, cz1Var.a) && sm.d(this.m, cz1Var.m) && sm.d(this.n, cz1Var.n) && sm.d(this.p, cz1Var.p);
    }

    public final cz1 c(cz1 cz1Var) {
        if (cz1Var == null) {
            return this;
        }
        k62 k62Var = cz1Var.a;
        return dz1.a(this, k62Var.b(), k62Var.c(), k62Var.a(), cz1Var.b, cz1Var.c, cz1Var.d, cz1Var.e, cz1Var.f, cz1Var.g, cz1Var.h, cz1Var.i, cz1Var.j, cz1Var.k, cz1Var.l, cz1Var.m, cz1Var.n, cz1Var.o, cz1Var.p);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cz1)) {
            return false;
        }
        cz1 cz1Var = (cz1) obj;
        return a(cz1Var) && b(cz1Var);
    }

    public final int hashCode() {
        k62 k62Var = this.a;
        long jB = k62Var.b();
        int i = vo.h;
        int iHashCode = Long.hashCode(jB) * 31;
        ak akVarC = k62Var.c();
        int iHashCode2 = (Float.hashCode(k62Var.a()) + ((iHashCode + (akVarC != null ? akVarC.hashCode() : 0)) * 31)) * 31;
        o72[] o72VarArr = n72.b;
        int iD = hz1.d(iHashCode2, 31, this.b);
        ya0 ya0Var = this.c;
        int i2 = (iD + (ya0Var != null ? ya0Var.f : 0)) * 31;
        wa0 wa0Var = this.d;
        int iHashCode3 = (i2 + (wa0Var != null ? Integer.hashCode(wa0Var.a) : 0)) * 31;
        xa0 xa0Var = this.e;
        int iHashCode4 = (iHashCode3 + (xa0Var != null ? Integer.hashCode(xa0Var.a) : 0)) * 31;
        w22 w22Var = this.f;
        int iHashCode5 = (iHashCode4 + (w22Var != null ? w22Var.hashCode() : 0)) * 31;
        String str = this.g;
        int iD2 = hz1.d((iHashCode5 + (str != null ? str.hashCode() : 0)) * 31, 31, this.h);
        yg ygVar = this.i;
        int iHashCode6 = (iD2 + (ygVar != null ? Float.hashCode(ygVar.a) : 0)) * 31;
        l62 l62Var = this.j;
        int iHashCode7 = (iHashCode6 + (l62Var != null ? l62Var.hashCode() : 0)) * 31;
        ow0 ow0Var = this.k;
        int iD3 = hz1.d((iHashCode7 + (ow0Var != null ? ow0Var.f.hashCode() : 0)) * 31, 31, this.l);
        r42 r42Var = this.m;
        int i3 = (iD3 + (r42Var != null ? r42Var.a : 0)) * 31;
        gw1 gw1Var = this.n;
        int iHashCode8 = (i3 + (gw1Var != null ? gw1Var.hashCode() : 0)) * 31;
        og1 og1Var = this.o;
        int iHashCode9 = (iHashCode8 + (og1Var != null ? og1Var.hashCode() : 0)) * 31;
        x30 x30Var = this.p;
        return iHashCode9 + (x30Var != null ? x30Var.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SpanStyle(color=");
        k62 k62Var = this.a;
        sb.append((Object) vo.h(k62Var.b()));
        sb.append(", brush=");
        sb.append(k62Var.c());
        sb.append(", alpha=");
        sb.append(k62Var.a());
        sb.append(", fontSize=");
        sb.append((Object) n72.d(this.b));
        sb.append(", fontWeight=");
        sb.append(this.c);
        sb.append(", fontStyle=");
        sb.append(this.d);
        sb.append(", fontSynthesis=");
        sb.append(this.e);
        sb.append(", fontFamily=");
        sb.append(this.f);
        sb.append(", fontFeatureSettings=");
        sb.append(this.g);
        sb.append(", letterSpacing=");
        sb.append((Object) n72.d(this.h));
        sb.append(", baselineShift=");
        sb.append(this.i);
        sb.append(", textGeometricTransform=");
        sb.append(this.j);
        sb.append(", localeList=");
        sb.append(this.k);
        sb.append(", background=");
        hz1.t(this.l, sb, ", textDecoration=");
        sb.append(this.m);
        sb.append(", shadow=");
        sb.append(this.n);
        sb.append(", platformStyle=");
        sb.append(this.o);
        sb.append(", drawStyle=");
        sb.append(this.p);
        sb.append(')');
        return sb.toString();
    }

    public cz1(k62 k62Var, long j, ya0 ya0Var, wa0 wa0Var, xa0 xa0Var, w22 w22Var, String str, long j2, yg ygVar, l62 l62Var, ow0 ow0Var, long j3, r42 r42Var, gw1 gw1Var, og1 og1Var, x30 x30Var) {
        this.a = k62Var;
        this.b = j;
        this.c = ya0Var;
        this.d = wa0Var;
        this.e = xa0Var;
        this.f = w22Var;
        this.g = str;
        this.h = j2;
        this.i = ygVar;
        this.j = l62Var;
        this.k = ow0Var;
        this.l = j3;
        this.m = r42Var;
        this.n = gw1Var;
        this.o = og1Var;
        this.p = x30Var;
    }

    public cz1(long j, long j2, ya0 ya0Var, wa0 wa0Var, xa0 xa0Var, w22 w22Var, String str, long j3, yg ygVar, l62 l62Var, ow0 ow0Var, long j4, r42 r42Var, gw1 gw1Var, og1 og1Var) {
        k62 hpVar;
        if (j != 16) {
            hpVar = new hp(j);
        } else {
            hpVar = j62.a;
        }
        this(hpVar, j2, ya0Var, wa0Var, xa0Var, w22Var, str, j3, ygVar, l62Var, ow0Var, j4, r42Var, gw1Var, og1Var, null);
    }
}
