package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class wi extends t01 {
    public final float a;
    public final xy1 b;
    public final jw1 c;

    public wi(float f, xy1 xy1Var, jw1 jw1Var) {
        this.a = f;
        this.b = xy1Var;
        this.c = jw1Var;
    }

    @Override // defpackage.t01
    public final o01 d() {
        return new vi(this.a, this.b, this.c);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wi)) {
            return false;
        }
        wi wiVar = (wi) obj;
        return h20.b(this.a, wiVar.a) && this.b.equals(wiVar.b) && sm.d(this.c, wiVar.c);
    }

    @Override // defpackage.t01
    public final void f(o01 o01Var) {
        vi viVar = (vi) o01Var;
        float f = viVar.w;
        gl glVar = viVar.z;
        float f2 = this.a;
        if (!h20.b(f, f2)) {
            viVar.w = f2;
            glVar.E0();
        }
        xy1 xy1Var = viVar.x;
        xy1 xy1Var2 = this.b;
        if (!sm.d(xy1Var, xy1Var2)) {
            viVar.x = xy1Var2;
            glVar.E0();
        }
        jw1 jw1Var = viVar.y;
        jw1 jw1Var2 = this.c;
        if (sm.d(jw1Var, jw1Var2)) {
            return;
        }
        viVar.y = jw1Var2;
        glVar.E0();
        za1.z(viVar);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (Float.hashCode(this.a) * 31)) * 31);
    }

    public final String toString() {
        return "BorderModifierNodeElement(width=" + ((Object) h20.c(this.a)) + ", brush=" + this.b + ", shape=" + this.c + ')';
    }
}
