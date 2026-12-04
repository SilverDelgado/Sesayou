package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
final class p42 extends t01 {
    public final c81 a;
    public final t52 b;
    public final u52 c;
    public final lv d;

    public p42(c81 c81Var, t52 t52Var, u52 u52Var, lv lvVar) {
        this.a = c81Var;
        this.b = t52Var;
        this.c = u52Var;
        this.d = lvVar;
    }

    @Override // defpackage.t01
    public final o01 d() {
        return new q42(this.a, this.b, this.c, this.d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p42)) {
            return false;
        }
        p42 p42Var = (p42) obj;
        return this.a == p42Var.a && this.b == p42Var.b && this.c == p42Var.c && this.d == p42Var.d;
    }

    @Override // defpackage.t01
    public final void f(o01 o01Var) {
        q42 q42Var = (q42) o01Var;
        q42Var.v.g = null;
        c81 c81Var = this.a;
        q42Var.v = c81Var;
        c81Var.g = q42Var;
        c81Var.h = q42Var.s ? r82.h : r82.g;
        q42Var.w = this.b;
        q42Var.x = this.c;
        q42Var.y = this.d;
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31);
    }
}
