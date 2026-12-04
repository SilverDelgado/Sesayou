package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class nw1 {
    public final ap1 a;
    public final ap1 b;
    public final ap1 c;
    public final ap1 d;
    public final ap1 e;
    public final ap1 f;
    public final ap1 g;
    public final ap1 h;

    public nw1() {
        ap1 ap1Var = kw1.a;
        ap1 ap1Var2 = kw1.b;
        ap1 ap1Var3 = kw1.c;
        ap1 ap1Var4 = kw1.d;
        ap1 ap1Var5 = kw1.f;
        ap1 ap1Var6 = kw1.e;
        ap1 ap1Var7 = kw1.g;
        ap1 ap1Var8 = kw1.h;
        this.a = ap1Var;
        this.b = ap1Var2;
        this.c = ap1Var3;
        this.d = ap1Var4;
        this.e = ap1Var5;
        this.f = ap1Var6;
        this.g = ap1Var7;
        this.h = ap1Var8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nw1)) {
            return false;
        }
        nw1 nw1Var = (nw1) obj;
        return sm.d(this.a, nw1Var.a) && sm.d(this.b, nw1Var.b) && sm.d(this.c, nw1Var.c) && sm.d(this.d, nw1Var.d) && sm.d(this.e, nw1Var.e) && sm.d(this.f, nw1Var.f) && sm.d(this.g, nw1Var.g) && sm.d(this.h, nw1Var.h);
    }

    public final int hashCode() {
        return this.h.hashCode() + ((this.g.hashCode() + ((this.f.hashCode() + ((this.e.hashCode() + ((this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "Shapes(extraSmall=" + this.a + ", small=" + this.b + ", medium=" + this.c + ", large=" + this.d + ", largeIncreased=" + this.f + ", extraLarge=" + this.e + ", extralargeIncreased=" + this.g + ", extraExtraLarge=" + this.h + ')';
    }
}
