package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class bw extends t01 {
    public final h92 a;
    public final i62 b;
    public final bu0 c;
    public final boolean d;
    public final boolean e;
    public final z71 f;
    public final a62 g;
    public final wi0 h;
    public final o90 i;

    public bw(h92 h92Var, i62 i62Var, bu0 bu0Var, boolean z, boolean z2, z71 z71Var, a62 a62Var, wi0 wi0Var, o90 o90Var) {
        this.a = h92Var;
        this.b = i62Var;
        this.c = bu0Var;
        this.d = z;
        this.e = z2;
        this.f = z71Var;
        this.g = a62Var;
        this.h = wi0Var;
        this.i = o90Var;
    }

    @Override // defpackage.t01
    public final o01 d() {
        ew ewVar = new ew();
        ewVar.v = this.a;
        ewVar.w = this.b;
        ewVar.x = this.c;
        ewVar.y = this.d;
        ewVar.z = this.e;
        ewVar.A = this.f;
        a62 a62Var = this.g;
        ewVar.B = a62Var;
        ewVar.C = this.h;
        ewVar.D = this.i;
        a62Var.g = new cw(ewVar, (byte) 4);
        return ewVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof bw) {
            bw bwVar = (bw) obj;
            if (this.a.equals(bwVar.a) && this.b.equals(bwVar.b) && this.c == bwVar.c && this.d == bwVar.d && this.e == bwVar.e && this.f.equals(bwVar.f) && this.g == bwVar.g && sm.d(this.h, bwVar.h) && sm.d(this.i, bwVar.i)) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.t01
    public final void f(o01 o01Var) {
        ew ewVar = (ew) o01Var;
        boolean z = ewVar.y;
        boolean z2 = ewVar.z;
        wi0 wi0Var = ewVar.C;
        a62 a62Var = ewVar.B;
        ewVar.v = this.a;
        i62 i62Var = this.b;
        ewVar.w = i62Var;
        ewVar.x = this.c;
        boolean z3 = this.d;
        ewVar.y = z3;
        ewVar.A = this.f;
        a62 a62Var2 = this.g;
        ewVar.B = a62Var2;
        wi0 wi0Var2 = this.h;
        ewVar.C = wi0Var2;
        ewVar.D = this.i;
        if (z3 != z || z3 != z || !sm.d(wi0Var2, wi0Var) || this.e != z2 || !d72.c(i62Var.b)) {
            za1.z(ewVar);
        }
        if (a62Var2 != a62Var) {
            a62Var2.g = new cw(ewVar, (byte) 0);
        }
    }

    public final int hashCode() {
        return this.i.hashCode() + ((this.h.hashCode() + ((this.g.hashCode() + ((this.f.hashCode() + hz1.g(hz1.g(hz1.g((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31, 31, false), 31, this.d), 31, this.e)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "CoreTextFieldSemanticsModifier(transformedText=" + this.a + ", value=" + this.b + ", state=" + this.c + ", readOnly=false, enabled=" + this.d + ", isPassword=" + this.e + ", offsetMapping=" + this.f + ", manager=" + this.g + ", imeOptions=" + this.h + ", focusRequester=" + this.i + ')';
    }
}
