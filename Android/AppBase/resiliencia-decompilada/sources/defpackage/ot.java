package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import javax.net.ssl.SSLSocket;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class ot {
    public static final ot e;
    public static final ot f;
    public final boolean a;
    public final boolean b;
    public final String[] c;
    public final String[] d;

    static {
        qn qnVar = qn.r;
        qn qnVar2 = qn.s;
        qn qnVar3 = qn.t;
        qn qnVar4 = qn.l;
        qn qnVar5 = qn.n;
        qn qnVar6 = qn.m;
        qn qnVar7 = qn.o;
        qn qnVar8 = qn.q;
        qn qnVar9 = qn.p;
        qn[] qnVarArr = {qnVar, qnVar2, qnVar3, qnVar4, qnVar5, qnVar6, qnVar7, qnVar8, qnVar9};
        qn[] qnVarArr2 = {qnVar, qnVar2, qnVar3, qnVar4, qnVar5, qnVar6, qnVar7, qnVar8, qnVar9, qn.j, qn.k, qn.h, qn.i, qn.f, qn.g, qn.e};
        nt ntVar = new nt();
        ntVar.b((qn[]) Arrays.copyOf(qnVarArr, 9));
        k82 k82Var = k82.g;
        k82 k82Var2 = k82.h;
        ntVar.d(k82Var, k82Var2);
        ntVar.b = true;
        ntVar.a();
        nt ntVar2 = new nt();
        ntVar2.b((qn[]) Arrays.copyOf(qnVarArr2, 16));
        ntVar2.d(k82Var, k82Var2);
        ntVar2.b = true;
        e = ntVar2.a();
        nt ntVar3 = new nt();
        ntVar3.b((qn[]) Arrays.copyOf(qnVarArr2, 16));
        ntVar3.d(k82Var, k82Var2, k82.i, k82.j);
        ntVar3.b = true;
        ntVar3.a();
        f = new ot(false, false, null, null);
    }

    public ot(boolean z, boolean z2, String[] strArr, String[] strArr2) {
        this.a = z;
        this.b = z2;
        this.c = strArr;
        this.d = strArr2;
    }

    public final List a() {
        String[] strArr = this.c;
        if (strArr == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add(qn.b.g(str));
        }
        return oo.v0(arrayList);
    }

    public final boolean b(SSLSocket sSLSocket) {
        if (!this.a) {
            return false;
        }
        String[] strArr = this.d;
        if (strArr != null && !cd2.h(strArr, sSLSocket.getEnabledProtocols(), u31.b)) {
            return false;
        }
        String[] strArr2 = this.c;
        return strArr2 == null || cd2.h(strArr2, sSLSocket.getEnabledCipherSuites(), qn.c);
    }

    public final List c() {
        String[] strArr = this.d;
        if (strArr == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add(t61.e(str));
        }
        return oo.v0(arrayList);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ot)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        ot otVar = (ot) obj;
        boolean z = otVar.a;
        boolean z2 = this.a;
        if (z2 != z) {
            return false;
        }
        if (z2) {
            return Arrays.equals(this.c, otVar.c) && Arrays.equals(this.d, otVar.d) && this.b == otVar.b;
        }
        return true;
    }

    public final int hashCode() {
        if (!this.a) {
            return 17;
        }
        String[] strArr = this.c;
        int iHashCode = (527 + (strArr != null ? Arrays.hashCode(strArr) : 0)) * 31;
        String[] strArr2 = this.d;
        return ((iHashCode + (strArr2 != null ? Arrays.hashCode(strArr2) : 0)) * 31) + (!this.b ? 1 : 0);
    }

    public final String toString() {
        if (!this.a) {
            return "ConnectionSpec()";
        }
        return "ConnectionSpec(cipherSuites=" + Objects.toString(a(), "[all enabled]") + ", tlsVersions=" + Objects.toString(c(), "[all enabled]") + ", supportsTlsExtensions=" + this.b + ')';
    }
}
