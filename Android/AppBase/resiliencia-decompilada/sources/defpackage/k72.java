package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class k72 {
    public static final k72 d = new k72(0, 0, null, 0, 0, 0, 16777215);
    public final cz1 a;
    public final tc1 b;
    public final tg1 c;

    public k72(long j, long j2, ya0 ya0Var, long j3, int i, long j4, int i2) {
        this(new cz1((i2 & 1) != 0 ? vo.g : j, (i2 & 2) != 0 ? n72.c : j2, (i2 & 4) != 0 ? null : ya0Var, (wa0) null, (xa0) null, (i2 & 32) != 0 ? null : w22.a, (String) null, (i2 & 128) != 0 ? n72.c : j3, (yg) null, (l62) null, (ow0) null, vo.g, (r42) null, (gw1) null, (og1) null), new tc1((32768 & i2) != 0 ? 0 : i, 0, (i2 & 131072) != 0 ? n72.c : j4, null, null, null, 0, 0, null), null);
    }

    public static k72 a(k72 k72Var, long j, long j2, ya0 ya0Var, w22 w22Var, long j3, long j4, fv0 fv0Var, int i) {
        k62 hpVar;
        tg1 tg1Var = d91.m;
        long jB = (i & 1) != 0 ? k72Var.a.a.b() : j;
        long j5 = (i & 2) != 0 ? k72Var.a.b : j2;
        ya0 ya0Var2 = (i & 4) != 0 ? k72Var.a.c : ya0Var;
        cz1 cz1Var = k72Var.a;
        wa0 wa0Var = cz1Var.d;
        xa0 xa0Var = cz1Var.e;
        w22 w22Var2 = (i & 32) != 0 ? cz1Var.f : w22Var;
        String str = cz1Var.g;
        long j6 = (i & 128) != 0 ? cz1Var.h : j3;
        yg ygVar = cz1Var.i;
        l62 l62Var = cz1Var.j;
        ow0 ow0Var = cz1Var.k;
        long j7 = cz1Var.l;
        r42 r42Var = cz1Var.m;
        gw1 gw1Var = cz1Var.n;
        x30 x30Var = cz1Var.p;
        tc1 tc1Var = k72Var.b;
        int i2 = tc1Var.a;
        int i3 = tc1Var.b;
        long j8 = (i & 131072) != 0 ? tc1Var.c : j4;
        m62 m62Var = tc1Var.d;
        tg1 tg1Var2 = (i & 524288) != 0 ? k72Var.c : tg1Var;
        fv0 fv0Var2 = (i & 1048576) != 0 ? tc1Var.f : fv0Var;
        int i4 = tc1Var.g;
        int i5 = tc1Var.h;
        b72 b72Var = tc1Var.i;
        long jB2 = cz1Var.a.b();
        int i6 = vo.h;
        if (yb2.a(jB, jB2)) {
            hpVar = cz1Var.a;
        } else {
            hpVar = jB != 16 ? new hp(jB) : j62.a;
        }
        return new k72(new cz1(hpVar, j5, ya0Var2, wa0Var, xa0Var, w22Var2, str, j6, ygVar, l62Var, ow0Var, j7, r42Var, gw1Var, tg1Var2 != null ? tg1Var2.a : null, x30Var), new tc1(i2, i3, j8, m62Var, tg1Var2 != null ? tg1Var2.b : null, fv0Var2, i4, i5, b72Var), tg1Var2);
    }

    public static k72 e(k72 k72Var, long j, long j2, long j3, int i, long j4, int i2) {
        long j5 = (i2 & 2) != 0 ? n72.c : j2;
        long j6 = (i2 & 128) != 0 ? n72.c : j3;
        long j7 = vo.g;
        int i3 = (32768 & i2) != 0 ? 0 : i;
        long j8 = (i2 & 131072) != 0 ? n72.c : j4;
        cz1 cz1VarA = dz1.a(k72Var.a, j, null, Float.NaN, j5, null, null, null, null, null, j6, null, null, null, j7, null, null, null, null);
        tc1 tc1VarA = uc1.a(k72Var.b, i3, 0, j8, null, null, null, 0, 0, null);
        return (k72Var.a == cz1VarA && k72Var.b == tc1VarA) ? k72Var : new k72(cz1VarA, tc1VarA);
    }

    public final long b() {
        return this.a.a.b();
    }

    public final boolean c(k72 k72Var) {
        if (this != k72Var) {
            return sm.d(this.b, k72Var.b) && this.a.a(k72Var.a);
        }
        return true;
    }

    public final k72 d(k72 k72Var) {
        return (k72Var == null || k72Var.equals(d)) ? this : new k72(this.a.c(k72Var.a), this.b.a(k72Var.b));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k72)) {
            return false;
        }
        k72 k72Var = (k72) obj;
        return sm.d(this.a, k72Var.a) && sm.d(this.b, k72Var.b) && sm.d(this.c, k72Var.c);
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.a.hashCode() * 31)) * 31;
        tg1 tg1Var = this.c;
        return iHashCode + (tg1Var != null ? tg1Var.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TextStyle(color=");
        sb.append((Object) vo.h(b()));
        sb.append(", brush=");
        cz1 cz1Var = this.a;
        sb.append(cz1Var.a.c());
        sb.append(", alpha=");
        sb.append(cz1Var.a.a());
        sb.append(", fontSize=");
        sb.append((Object) n72.d(cz1Var.b));
        sb.append(", fontWeight=");
        sb.append(cz1Var.c);
        sb.append(", fontStyle=");
        sb.append(cz1Var.d);
        sb.append(", fontSynthesis=");
        sb.append(cz1Var.e);
        sb.append(", fontFamily=");
        sb.append(cz1Var.f);
        sb.append(", fontFeatureSettings=");
        sb.append(cz1Var.g);
        sb.append(", letterSpacing=");
        sb.append((Object) n72.d(cz1Var.h));
        sb.append(", baselineShift=");
        sb.append(cz1Var.i);
        sb.append(", textGeometricTransform=");
        sb.append(cz1Var.j);
        sb.append(", localeList=");
        sb.append(cz1Var.k);
        sb.append(", background=");
        hz1.t(cz1Var.l, sb, ", textDecoration=");
        sb.append(cz1Var.m);
        sb.append(", shadow=");
        sb.append(cz1Var.n);
        sb.append(", drawStyle=");
        sb.append(cz1Var.p);
        sb.append(", textAlign=");
        tc1 tc1Var = this.b;
        sb.append((Object) u32.a(tc1Var.a));
        sb.append(", textDirection=");
        sb.append((Object) u42.a(tc1Var.b));
        sb.append(", lineHeight=");
        sb.append((Object) n72.d(tc1Var.c));
        sb.append(", textIndent=");
        sb.append(tc1Var.d);
        sb.append(", platformStyle=");
        sb.append(this.c);
        sb.append(", lineHeightStyle=");
        sb.append(tc1Var.f);
        sb.append(", lineBreak=");
        sb.append((Object) av0.a(tc1Var.g));
        sb.append(", hyphens=");
        sb.append((Object) li0.a(tc1Var.h));
        sb.append(", textMotion=");
        sb.append(tc1Var.i);
        sb.append(')');
        return sb.toString();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public k72(cz1 cz1Var, tc1 tc1Var) {
        og1 og1Var = cz1Var.o;
        fg1 fg1Var = tc1Var.e;
        this(cz1Var, tc1Var, (og1Var == null && fg1Var == null) ? null : new tg1(og1Var, fg1Var));
    }

    public k72(cz1 cz1Var, tc1 tc1Var, tg1 tg1Var) {
        this.a = cz1Var;
        this.b = tc1Var;
        this.c = tg1Var;
    }
}
