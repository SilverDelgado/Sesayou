package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class tu1 {
    public final o01 a;
    public final boolean b;
    public final dr0 c;
    public final pu1 d;
    public tu1 e;
    public final int f;

    public tu1(o01 o01Var, boolean z, dr0 dr0Var, pu1 pu1Var) {
        this.a = o01Var;
        this.b = z;
        this.c = dr0Var;
        this.d = pu1Var;
        this.f = dr0Var.g;
    }

    public static /* synthetic */ List j(int i, tu1 tu1Var) {
        return tu1Var.i((i & 1) != 0 ? !tu1Var.b : false, (i & 2) == 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10, types: [o01] */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12, types: [o01] */
    /* JADX WARN: Type inference failed for: r1v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [f31] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [f31] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v7 */
    public final rl1 a(s61 s61Var) {
        ?? M;
        tu1 tu1VarL = l();
        if (tu1VarL == null) {
            return rl1.e;
        }
        o01 o01Var = (o01) tu1VarL.c.J.g;
        if ((o01Var.i & 8) == 0) {
            M = 0;
            break;
        }
        loop0: while (true) {
            if (o01Var != null) {
                if ((o01Var.h & 8) != 0) {
                    M = o01Var;
                    ?? f31Var = 0;
                    while (M != 0) {
                        if (M instanceof ru1) {
                            if (((ru1) M).i()) {
                                break loop0;
                            }
                        } else if ((M.h & 8) != 0 && (M instanceof oz)) {
                            o01 o01Var2 = ((oz) M).u;
                            int i = 0;
                            while (o01Var2 != null) {
                                if ((o01Var2.h & 8) != 0) {
                                    i++;
                                    if (i == 1) {
                                        M = M;
                                        f31Var = f31Var;
                                        f31Var = f31Var;
                                        M = o01Var2;
                                    } else {
                                        if (f31Var == 0) {
                                            f31Var = new f31(new o01[16]);
                                        }
                                        if (M != 0) {
                                            f31Var.b(M);
                                            M = 0;
                                        }
                                        f31Var.b(o01Var2);
                                    }
                                } else {
                                    M = M;
                                    f31Var = f31Var;
                                }
                                o01Var2 = o01Var2.k;
                                M = M;
                                f31Var = f31Var;
                            }
                            if (i == 1) {
                                M = M;
                                f31Var = f31Var;
                            } else {
                                M = M;
                                f31Var = f31Var;
                            }
                        }
                        M = to1.M(f31Var);
                    }
                }
                if ((o01Var.i & 8) != 0) {
                    o01Var = o01Var.k;
                }
            }
            M = 0;
            break;
        }
        ru1 ru1Var = (ru1) M;
        s61 s61VarO = ru1Var != null ? to1.O(ru1Var, 8) : null;
        return s61VarO == null ? tu1VarL.a(s61Var) : s61VarO.M(s61Var, true);
    }

    public final tu1 b(oo1 oo1Var, kd0 kd0Var) {
        pu1 pu1Var = new pu1();
        pu1Var.h = false;
        pu1Var.i = false;
        kd0Var.k(pu1Var);
        tu1 tu1Var = new tu1(new su1(kd0Var), false, new dr0(this.f + (oo1Var != null ? 1000000000 : 2000000000), true), pu1Var);
        tu1Var.e = this;
        return tu1Var;
    }

    public final void c(dr0 dr0Var, ArrayList arrayList) {
        f31 f31VarX = dr0Var.x();
        Object[] objArr = f31VarX.f;
        int i = f31VarX.h;
        for (int i2 = 0; i2 < i; i2++) {
            dr0 dr0Var2 = (dr0) objArr[i2];
            if (dr0Var2.H() && !dr0Var2.S) {
                if (dr0Var2.J.d(8)) {
                    arrayList.add(ab1.a(dr0Var2, this.b));
                } else {
                    c(dr0Var2, arrayList);
                }
            }
        }
    }

    public final s61 d() {
        if (!n()) {
            ru1 ru1VarF = f();
            return ru1VarF != null ? to1.O(ru1VarF, 8) : (qk0) this.c.J.d;
        }
        tu1 tu1VarL = l();
        if (tu1VarL != null) {
            return tu1VarL.d();
        }
        return null;
    }

    public final void e(ArrayList arrayList, ArrayList arrayList2) {
        q(arrayList, false);
        int size = arrayList.size();
        for (int size2 = arrayList.size(); size2 < size; size2++) {
            tu1 tu1Var = (tu1) arrayList.get(size2);
            if (tu1Var.o()) {
                arrayList2.add(tu1Var);
            } else if (!tu1Var.d.i) {
                tu1Var.e(arrayList, arrayList2);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11, types: [o01] */
    /* JADX WARN: Type inference failed for: r0v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v21 */
    /* JADX WARN: Type inference failed for: r0v22 */
    /* JADX WARN: Type inference failed for: r0v23 */
    /* JADX WARN: Type inference failed for: r0v24 */
    /* JADX WARN: Type inference failed for: r0v25 */
    /* JADX WARN: Type inference failed for: r0v26 */
    /* JADX WARN: Type inference failed for: r0v27 */
    /* JADX WARN: Type inference failed for: r0v28 */
    /* JADX WARN: Type inference failed for: r0v29 */
    /* JADX WARN: Type inference failed for: r0v30 */
    /* JADX WARN: Type inference failed for: r0v31 */
    /* JADX WARN: Type inference failed for: r0v32 */
    /* JADX WARN: Type inference failed for: r0v33 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9, types: [o01] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v21 */
    /* JADX WARN: Type inference failed for: r5v22 */
    /* JADX WARN: Type inference failed for: r5v23 */
    /* JADX WARN: Type inference failed for: r5v24 */
    /* JADX WARN: Type inference failed for: r5v3, types: [f31] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [f31] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v7 */
    public final ru1 f() {
        ?? M;
        boolean z;
        ?? r0;
        boolean z2 = this.d.h;
        ?? r4 = 0;
        r4 = 0;
        r4 = 0;
        r4 = 0;
        dr0 dr0Var = this.c;
        if (!z2) {
            o01 o01Var = (o01) dr0Var.J.g;
            if ((o01Var.i & 8) != 0) {
                loop3: while (o01Var != null) {
                    if ((o01Var.h & 8) != 0) {
                        M = o01Var;
                        ?? f31Var = 0;
                        while (true) {
                            if (M != 0) {
                                if (M instanceof ru1) {
                                    if (((ru1) M).i()) {
                                        r4 = M;
                                    }
                                } else if ((M.h & 8) != 0 && (M instanceof oz)) {
                                    o01 o01Var2 = ((oz) M).u;
                                    int i = 0;
                                    while (o01Var2 != null) {
                                        if ((o01Var2.h & 8) != 0) {
                                            i++;
                                            if (i == 1) {
                                                M = M;
                                                f31Var = f31Var;
                                                f31Var = f31Var;
                                                M = o01Var2;
                                            } else {
                                                if (f31Var == 0) {
                                                    f31Var = new f31(new o01[16]);
                                                }
                                                if (M != 0) {
                                                    f31Var.b(M);
                                                    M = 0;
                                                }
                                                f31Var.b(o01Var2);
                                            }
                                        } else {
                                            M = M;
                                            f31Var = f31Var;
                                        }
                                        o01Var2 = o01Var2.k;
                                        M = M;
                                        f31Var = f31Var;
                                    }
                                    if (i == 1) {
                                        M = M;
                                        f31Var = f31Var;
                                    } else {
                                        M = M;
                                        f31Var = f31Var;
                                    }
                                }
                                M = to1.M(f31Var);
                            }
                        }
                    }
                    if ((o01Var.i & 8) == 0) {
                        break;
                    }
                    o01Var = o01Var.k;
                }
            }
        } else {
            o01 o01Var3 = (o01) dr0Var.J.g;
            if ((o01Var3.i & 8) != 0) {
                M = 0;
                while (o01Var3 != null) {
                    if ((o01Var3.h & 8) != 0) {
                        o01 o01VarM = o01Var3;
                        f31 f31Var2 = null;
                        while (o01VarM != null) {
                            if (o01VarM instanceof ru1) {
                                ru1 ru1Var = (ru1) o01VarM;
                                if (ru1Var.i()) {
                                    if (ru1Var.h0()) {
                                        r0 = M;
                                        r0 = M;
                                        return ru1Var;
                                    }
                                    if (M == 0) {
                                        r0 = ru1Var;
                                    }
                                }
                                r0 = M;
                                z = false;
                                M = r0;
                            } else {
                                z = true;
                            }
                            if (z) {
                                M = M;
                                if ((o01VarM.h & 8) != 0 && (o01VarM instanceof oz)) {
                                    int i2 = 0;
                                    for (o01 o01Var4 = ((oz) o01VarM).u; o01Var4 != null; o01Var4 = o01Var4.k) {
                                        if ((o01Var4.h & 8) != 0) {
                                            i2++;
                                            if (i2 == 1) {
                                                o01VarM = o01Var4;
                                            } else {
                                                if (f31Var2 == null) {
                                                    f31Var2 = new f31(new o01[16]);
                                                }
                                                if (o01VarM != null) {
                                                    f31Var2.b(o01VarM);
                                                    o01VarM = null;
                                                }
                                                f31Var2.b(o01Var4);
                                            }
                                        }
                                    }
                                    if (i2 == 1) {
                                    }
                                }
                            } else {
                                M = M;
                            }
                            o01VarM = to1.M(f31Var2);
                        }
                    }
                    if ((o01Var3.i & 8) == 0) {
                        break;
                    }
                    o01Var3 = o01Var3.k;
                    M = M;
                }
                r4 = M;
            }
        }
        return (ru1) r4;
    }

    public final rl1 g() {
        s61 s61VarD = d();
        if (s61VarD != null) {
            if (!s61VarD.R0().s) {
                s61VarD = null;
            }
            if (s61VarD != null) {
                return qk.A(s61VarD).M(s61VarD, true);
            }
        }
        return rl1.e;
    }

    public final rl1 h() {
        s61 s61VarD = d();
        if (s61VarD != null) {
            if (!s61VarD.R0().s) {
                s61VarD = null;
            }
            if (s61VarD != null) {
                return qk.m(s61VarD, true);
            }
        }
        return rl1.e;
    }

    public final List i(boolean z, boolean z2) {
        if (!z && this.d.i) {
            return t50.f;
        }
        ArrayList arrayList = new ArrayList();
        if (!o()) {
            return q(arrayList, z2);
        }
        ArrayList arrayList2 = new ArrayList();
        e(arrayList, arrayList2);
        return arrayList2;
    }

    public final pu1 k() {
        boolean zO = o();
        pu1 pu1Var = this.d;
        if (!zO) {
            return pu1Var;
        }
        pu1 pu1Var2 = new pu1();
        pu1Var2.h = pu1Var.h;
        pu1Var2.i = pu1Var.i;
        pu1Var2.f.k(pu1Var.f);
        p(new ArrayList(), pu1Var2);
        return pu1Var2;
    }

    public final tu1 l() {
        dr0 dr0VarU;
        tu1 tu1Var = this.e;
        if (tu1Var != null) {
            return tu1Var;
        }
        dr0 dr0Var = this.c;
        boolean z = this.b;
        if (!z) {
            dr0VarU = null;
            break;
        }
        dr0VarU = dr0Var.u();
        while (true) {
            if (dr0VarU == null) {
                dr0VarU = null;
                break;
            }
            pu1 pu1VarW = dr0VarU.w();
            if (pu1VarW != null && pu1VarW.h) {
                break;
            }
            dr0VarU = dr0VarU.u();
        }
        if (dr0VarU == null) {
            for (dr0 dr0VarU2 = dr0Var.u(); dr0VarU2 != null; dr0VarU2 = dr0VarU2.u()) {
                if (dr0VarU2.J.d(8)) {
                    dr0VarU = dr0VarU2;
                }
            }
            dr0VarU = null;
        }
        if (dr0VarU == null) {
            return null;
        }
        return ab1.a(dr0VarU, z);
    }

    public final rl1 m() {
        Object objF = f();
        if (objF == null) {
            return ((qk0) this.c.J.d).n1();
        }
        o01 o01Var = ((o01) objF).f;
        Object objG = this.d.f.g(ou1.b);
        if (objG == null) {
            objG = null;
        }
        return za1.r(o01Var, objG != null, true);
    }

    public final boolean n() {
        return this.e != null;
    }

    public final boolean o() {
        return this.b && this.d.h;
    }

    public final void p(ArrayList arrayList, pu1 pu1Var) {
        if (this.d.i) {
            return;
        }
        q(arrayList, false);
        int size = arrayList.size();
        for (int size2 = arrayList.size(); size2 < size; size2++) {
            tu1 tu1Var = (tu1) arrayList.get(size2);
            if (!tu1Var.o()) {
                pu1Var.c(tu1Var.d);
                tu1Var.p(arrayList, pu1Var);
            }
        }
    }

    public final List q(ArrayList arrayList, boolean z) {
        if (n()) {
            return t50.f;
        }
        c(this.c, arrayList);
        if (z) {
            pu1 pu1Var = this.d;
            x21 x21Var = pu1Var.f;
            Object objG = x21Var.g(xu1.z);
            if (objG == null) {
                objG = null;
            }
            oo1 oo1Var = (oo1) objG;
            if (oo1Var != null && pu1Var.h && !arrayList.isEmpty()) {
                arrayList.add(b(oo1Var, new rb1((Object) oo1Var, (byte) 15)));
            }
            av1 av1Var = xu1.a;
            if (x21Var.c(av1Var) && !arrayList.isEmpty() && pu1Var.h) {
                Object objG2 = x21Var.g(av1Var);
                if (objG2 == null) {
                    objG2 = null;
                }
                List list = (List) objG2;
                String str = list != null ? (String) oo.h0(list) : null;
                if (str != null) {
                    arrayList.add(0, b(null, new u3(str, (byte) 17)));
                }
            }
        }
        return arrayList;
    }
}
