package defpackage;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class pa2 implements Serializable {
    public final Object f;
    public final Object g;
    public final Object h;

    public pa2(Object obj, Object obj2, Object obj3) {
        this.f = obj;
        this.g = obj2;
        this.h = obj3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pa2)) {
            return false;
        }
        pa2 pa2Var = (pa2) obj;
        return sm.d(this.f, pa2Var.f) && sm.d(this.g, pa2Var.g) && sm.d(this.h, pa2Var.h);
    }

    public final int hashCode() {
        Object obj = this.f;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        Object obj2 = this.g;
        int iHashCode2 = (iHashCode + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Object obj3 = this.h;
        return iHashCode2 + (obj3 != null ? obj3.hashCode() : 0);
    }

    public final String toString() {
        return "(" + this.f + ", " + this.g + ", " + this.h + ')';
    }
}
