package defpackage;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class c3 implements yd0, Serializable {
    public final Object f;
    public final Class g;
    public final String h;
    public final String i;
    public final boolean j = false;
    public final byte k;
    public final int l;

    /* JADX WARN: Multi-variable type inference failed */
    public c3(int i, Object obj, Class cls, String str, String str2, int i2) {
        this.f = obj;
        this.g = cls;
        this.h = str;
        this.i = str2;
        this.k = i;
        this.l = i2 >> 1;
    }

    @Override // defpackage.yd0
    public final int c() {
        return this.k;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c3)) {
            return false;
        }
        c3 c3Var = (c3) obj;
        return this.j == c3Var.j && this.k == c3Var.k && this.l == c3Var.l && this.f.equals(c3Var.f) && this.g.equals(c3Var.g) && this.h.equals(c3Var.h) && this.i.equals(c3Var.i);
    }

    public final int hashCode() {
        return ((((hz1.f(hz1.f((this.g.hashCode() + (this.f.hashCode() * 31)) * 31, 31, this.h), 31, this.i) + (this.j ? 1231 : 1237)) * 31) + this.k) * 31) + this.l;
    }

    public final String toString() {
        bm1.a.getClass();
        return cm1.a(this);
    }
}
