package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public class n41 extends k41 implements Iterable, cp0 {
    public static final /* synthetic */ int l = 0;
    public final q41 k;

    public n41(s41 s41Var) {
        super(s41Var);
        this.k = new q41(this);
    }

    @Override // defpackage.k41
    public final j41 b(ke keVar) {
        j41 j41VarB = super.b(keVar);
        q41 q41Var = this.k;
        q41Var.getClass();
        return q41Var.d(j41VarB, keVar, false, q41Var.a);
    }

    public final j41 c(ke keVar, k41 k41Var) {
        return this.k.d(super.b(keVar), keVar, true, k41Var);
    }

    public final j41 d(String str, boolean z, k41 k41Var) {
        j41 j41VarD;
        q41 q41Var = this.k;
        q41Var.getClass();
        n41 n41Var = q41Var.a;
        j41 j41VarS = n41Var.g.s(str);
        ArrayList arrayList = new ArrayList();
        Iterator it = n41Var.iterator();
        while (true) {
            p41 p41Var = (p41) it;
            j41VarD = null;
            if (!p41Var.hasNext()) {
                break;
            }
            k41 k41Var2 = (k41) p41Var.next();
            if (!sm.d(k41Var2, k41Var)) {
                if (k41Var2 instanceof n41) {
                    j41VarD = ((n41) k41Var2).d(str, false, n41Var);
                } else {
                    k41Var2.getClass();
                    j41VarD = k41Var2.g.s(str);
                }
            }
            if (j41VarD != null) {
                arrayList.add(j41VarD);
            }
        }
        j41 j41Var = (j41) oo.o0(arrayList);
        n41 n41Var2 = n41Var.h;
        if (n41Var2 != null && z && !n41Var2.equals(k41Var)) {
            j41VarD = n41Var2.d(str, true, n41Var);
        }
        return (j41) oo.o0(kf.j0(new j41[]{j41VarS, j41Var, j41VarD}));
    }

    @Override // defpackage.k41
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof n41) || !super.equals(obj)) {
            return false;
        }
        q41 q41Var = this.k;
        int iF = q41Var.b.f();
        q41 q41Var2 = ((n41) obj).k;
        if (iF != q41Var2.b.f() || q41Var.c != q41Var2.c) {
            return false;
        }
        for (k41 k41Var : (cu) pv1.t(new z(q41Var.b, (byte) 5))) {
            if (!k41Var.equals(np0.m(q41Var2.b, k41Var.g.b))) {
                return false;
            }
        }
        return true;
    }

    @Override // defpackage.k41
    public final int hashCode() {
        q41 q41Var = this.k;
        int iC = q41Var.c;
        ez1 ez1Var = q41Var.b;
        int iF = ez1Var.f();
        for (int i = 0; i < iF; i++) {
            iC = (((iC * 31) + ez1Var.c(i)) * 31) + ((k41) ez1Var.g(i)).hashCode();
        }
        return iC;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        q41 q41Var = this.k;
        q41Var.getClass();
        return new p41(q41Var);
    }

    @Override // defpackage.k41
    public final String toString() {
        StringBuilder sb = new StringBuilder(super.toString());
        q41 q41Var = this.k;
        String str = q41Var.e;
        q41Var.getClass();
        k41 k41VarB = (str == null || p02.O(str)) ? null : q41Var.b(str, true);
        if (k41VarB == null) {
            k41VarB = q41Var.a(q41Var.c);
        }
        sb.append(" startDestination=");
        if (k41VarB == null) {
            String str2 = q41Var.e;
            if (str2 != null) {
                sb.append(str2);
            } else {
                String str3 = q41Var.d;
                if (str3 != null) {
                    sb.append(str3);
                } else {
                    sb.append("0x" + Integer.toHexString(q41Var.c));
                }
            }
        } else {
            sb.append("{");
            sb.append(k41VarB.toString());
            sb.append("}");
        }
        return sb.toString();
    }
}
