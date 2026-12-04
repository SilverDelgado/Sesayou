package defpackage;

import java.util.ArrayList;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class rm {
    public static final rm c = new rm(oo.y0(new ArrayList()), null);
    public final Set a;
    public final to1 b;

    public rm(Set set, to1 to1Var) {
        this.a = set;
        this.b = to1Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof rm)) {
            return false;
        }
        rm rmVar = (rm) obj;
        return rmVar.a.equals(this.a) && sm.d(rmVar.b, this.b);
    }

    public final int hashCode() {
        int iHashCode = (this.a.hashCode() + 1517) * 41;
        to1 to1Var = this.b;
        return iHashCode + (to1Var != null ? to1Var.hashCode() : 0);
    }
}
