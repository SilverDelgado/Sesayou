package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class s92 {
    public final h70 a;
    public final gr1 b;
    public final boolean c;
    public final Map d;

    public /* synthetic */ s92(h70 h70Var, gr1 gr1Var, LinkedHashMap linkedHashMap, int i) {
        this((i & 1) != 0 ? null : h70Var, (i & 8) != 0 ? null : gr1Var, (i & 32) == 0, (i & 64) != 0 ? u50.f : linkedHashMap);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s92)) {
            return false;
        }
        s92 s92Var = (s92) obj;
        return sm.d(this.a, s92Var.a) && sm.d(this.b, s92Var.b) && this.c == s92Var.c && sm.d(this.d, s92Var.d);
    }

    public final int hashCode() {
        h70 h70Var = this.a;
        int iHashCode = (h70Var == null ? 0 : h70Var.hashCode()) * 29791;
        gr1 gr1Var = this.b;
        return this.d.hashCode() + hz1.g((iHashCode + (gr1Var != null ? gr1Var.hashCode() : 0)) * 961, 31, this.c);
    }

    public final String toString() {
        return "TransitionData(fade=" + this.a + ", slide=null, changeSize=null, scale=" + this.b + ", veil=null, hold=" + this.c + ", effectsMap=" + this.d + ')';
    }

    public s92(h70 h70Var, gr1 gr1Var, boolean z, Map map) {
        this.a = h70Var;
        this.b = gr1Var;
        this.c = z;
        this.d = map;
    }
}
