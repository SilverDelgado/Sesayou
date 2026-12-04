package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class p51 {
    public final d91 a;
    public final List b;
    public final List c;
    public final int d;
    public sv0 e;

    public p51(d91 d91Var, List list, List list2, int i) {
        this.a = d91Var;
        this.b = list;
        this.c = list2;
        this.d = i;
    }

    public final List a() {
        sv0 sv0VarM = this.e;
        if (sv0VarM == null) {
            sv0 sv0VarQ = d91.q();
            sv0VarQ.addAll(this.b);
            d91 d91Var = this.a;
            if (d91Var != null) {
                sv0VarQ.add(d91Var);
            }
            sv0VarQ.addAll(this.c);
            sv0VarM = d91.m(sv0VarQ);
            this.e = sv0VarM;
        }
        sv0VarM.getClass();
        return sv0VarM;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || p51.class != obj.getClass()) {
            return false;
        }
        p51 p51Var = (p51) obj;
        return this.d == p51Var.d && a().equals(p51Var.a());
    }

    public final int hashCode() {
        return a().hashCode() + (this.d * 31);
    }

    public final String toString() {
        return "NavigationEventHistory(currentIndex=" + this.d + ", mergedHistory=" + a() + ')';
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public p51() {
        t50 t50Var = t50.f;
        this(null, t50Var, t50Var, -1);
    }
}
