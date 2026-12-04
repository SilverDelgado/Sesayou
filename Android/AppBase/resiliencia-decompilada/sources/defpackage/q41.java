package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class q41 {
    public final n41 a;
    public final ez1 b = new ez1(0);
    public int c;
    public String d;
    public String e;

    public q41(n41 n41Var) {
        this.a = n41Var;
    }

    public final k41 a(int i) {
        return c(i, this.a, null, false);
    }

    public final k41 b(String str, boolean z) {
        Object next;
        n41 n41Var;
        k41 k41Var;
        str.getClass();
        Iterator it = ((cu) pv1.t(new z(this.b, (byte) 5))).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            k41Var = (k41) next;
            if (w02.A((String) k41Var.g.f, str, false)) {
                break;
            }
        } while (k41Var.g.s(str) == null);
        k41 k41Var2 = (k41) next;
        if (k41Var2 != null) {
            return k41Var2;
        }
        if (!z || (n41Var = this.a.h) == null) {
            return null;
        }
        q41 q41Var = n41Var.k;
        q41Var.getClass();
        if (p02.O(str)) {
            return null;
        }
        return q41Var.b(str, true);
    }

    public final k41 c(int i, k41 k41Var, k41 k41Var2, boolean z) {
        ez1 ez1Var = this.b;
        k41 k41VarC = (k41) np0.m(ez1Var, i);
        if (k41Var2 != null) {
            if (sm.d(k41VarC, k41Var2) && sm.d(k41VarC.h, k41Var2.h)) {
                return k41VarC;
            }
            k41VarC = null;
        } else if (k41VarC != null) {
            return k41VarC;
        }
        n41 n41Var = this.a;
        if (z) {
            Iterator it = ((cu) pv1.t(new z(ez1Var, (byte) 5))).iterator();
            do {
                if (!it.hasNext()) {
                    k41VarC = null;
                    break;
                }
                k41 k41Var3 = (k41) it.next();
                k41VarC = (!(k41Var3 instanceof n41) || k41Var3.equals(k41Var)) ? null : ((n41) k41Var3).k.c(i, n41Var, k41Var2, true);
            } while (k41VarC == null);
        }
        if (k41VarC != null) {
            return k41VarC;
        }
        n41 n41Var2 = n41Var.h;
        if (n41Var2 == null || n41Var2.equals(k41Var)) {
            return null;
        }
        n41 n41Var3 = n41Var.h;
        n41Var3.getClass();
        return n41Var3.k.c(i, n41Var, k41Var2, z);
    }

    public final j41 d(j41 j41Var, ke keVar, boolean z, k41 k41Var) {
        j41 j41VarC;
        ArrayList arrayList = new ArrayList();
        n41 n41Var = this.a;
        Iterator it = n41Var.iterator();
        while (true) {
            p41 p41Var = (p41) it;
            j41VarC = null;
            if (!p41Var.hasNext()) {
                break;
            }
            k41 k41Var2 = (k41) p41Var.next();
            j41VarC = sm.d(k41Var2, k41Var) ? null : k41Var2.b(keVar);
            if (j41VarC != null) {
                arrayList.add(j41VarC);
            }
        }
        j41 j41Var2 = (j41) oo.o0(arrayList);
        n41 n41Var2 = n41Var.h;
        if (n41Var2 != null && z && !n41Var2.equals(k41Var)) {
            j41VarC = n41Var2.c(keVar, n41Var);
        }
        return (j41) oo.o0(kf.j0(new j41[]{j41Var, j41Var2, j41VarC}));
    }
}
