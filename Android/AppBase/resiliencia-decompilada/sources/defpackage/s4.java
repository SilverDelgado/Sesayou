package defpackage;

import android.view.KeyEvent;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class s4 extends fq0 implements zc0 {
    public final /* synthetic */ byte g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ s4(Object obj, Object obj2, byte b) {
        super(0);
        this.g = b;
        this.h = obj;
        this.i = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v18, types: [o01] */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v21, types: [o01] */
    /* JADX WARN: Type inference failed for: r0v22, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v23 */
    /* JADX WARN: Type inference failed for: r0v24 */
    /* JADX WARN: Type inference failed for: r0v25 */
    /* JADX WARN: Type inference failed for: r0v26 */
    /* JADX WARN: Type inference failed for: r0v28 */
    /* JADX WARN: Type inference failed for: r0v29 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12, types: [f31] */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15, types: [f31] */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r6v20 */
    /* JADX WARN: Type inference failed for: r6v21 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r7v18 */
    @Override // defpackage.zc0
    public final Object a() {
        tu1 tu1Var;
        dr0 dr0Var;
        rl1 rl1Var;
        byte b = this.g;
        nc2 nc2Var = nc2.a;
        Object obj = this.i;
        Object obj2 = this.h;
        switch (b) {
            case 0:
                return Boolean.valueOf(super/*android.view.ViewGroup*/.dispatchKeyEvent((KeyEvent) obj));
            case 1:
                h5 h5Var = (h5) obj;
                vr1 vr1Var = (vr1) obj2;
                mr1 mr1Var = vr1Var.j;
                mr1 mr1Var2 = vr1Var.k;
                Float f = vr1Var.h;
                Float f2 = vr1Var.i;
                float fFloatValue = (mr1Var == null || f == null) ? 0.0f : ((Number) mr1Var.a.a()).floatValue() - f.floatValue();
                float fFloatValue2 = (mr1Var2 == null || f2 == null) ? 0.0f : ((Number) mr1Var2.a.a()).floatValue() - f2.floatValue();
                if (fFloatValue != 0.0f || fFloatValue2 != 0.0f) {
                    int iV = h5Var.v(vr1Var.f);
                    vu1 vu1Var = (vu1) h5Var.n().b(h5Var.p);
                    if (vu1Var != null) {
                        try {
                            n1 n1Var = h5Var.r;
                            if (n1Var != null) {
                                n1Var.a.setBoundsInScreen(h5Var.f(vu1Var));
                            }
                            break;
                        } catch (IllegalStateException unused) {
                        }
                    }
                    vu1 vu1Var2 = (vu1) h5Var.n().b(h5Var.q);
                    if (vu1Var2 != null) {
                        try {
                            n1 n1Var2 = h5Var.s;
                            if (n1Var2 != null) {
                                n1Var2.a.setBoundsInScreen(h5Var.f(vu1Var2));
                            }
                            break;
                        } catch (IllegalStateException unused2) {
                        }
                    }
                    h5Var.i.invalidate();
                    vu1 vu1Var3 = (vu1) h5Var.n().b(iV);
                    if (vu1Var3 != null && (tu1Var = vu1Var3.a) != null && (dr0Var = tu1Var.c) != null) {
                        if (mr1Var != null) {
                            h5Var.u.h(iV, mr1Var);
                        }
                        if (mr1Var2 != null) {
                            h5Var.v.h(iV, mr1Var2);
                        }
                        h5Var.r(dr0Var);
                    }
                }
                if (mr1Var != null) {
                    vr1Var.h = (Float) mr1Var.a.a();
                }
                if (mr1Var2 != null) {
                    vr1Var.i = (Float) mr1Var2.a.a();
                }
                return nc2Var;
            case 2:
                zc0 zc0Var = (zc0) obj2;
                if (zc0Var != null && (rl1Var = (rl1) zc0Var.a()) != null) {
                    return rl1Var;
                }
                s61 s61Var = (s61) obj;
                if (!s61Var.R0().s) {
                    s61Var = null;
                }
                if (s61Var != null) {
                    return u71.d(0L, wa2.G(s61Var.h));
                }
                return null;
            case 3:
                ((gl) obj2).v.k((hl) obj);
                return nc2Var;
            case 4:
                ((yl1) obj2).f = ((t90) obj).G0();
                return nc2Var;
            case 5:
                ((lg0) obj2).d((o01) obj);
                return nc2Var;
            case 6:
                o61 o61Var = ((dr0) obj2).J;
                yl1 yl1Var = (yl1) obj;
                if ((((o01) o61Var.g).i & 8) != 0) {
                    for (o01 o01Var = (d32) o61Var.f; o01Var != null; o01Var = o01Var.j) {
                        if ((o01Var.h & 8) != 0) {
                            ?? M = o01Var;
                            ?? f31Var = 0;
                            while (M != 0) {
                                if (M instanceof ru1) {
                                    ru1 ru1Var = (ru1) M;
                                    if (ru1Var.g0()) {
                                        pu1 pu1Var = new pu1();
                                        yl1Var.f = pu1Var;
                                        pu1Var.i = true;
                                    }
                                    if (ru1Var.h0()) {
                                        ((pu1) yl1Var.f).h = true;
                                    }
                                    ru1Var.e0((bv1) yl1Var.f);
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
                }
                return nc2Var;
            default:
                yn1 yn1Var = s61.R;
                ((kd0) obj2).k(yn1Var);
                s61 s61Var2 = (s61) obj;
                boolean zD = sm.d(s61Var2.I, yn1Var.o);
                boolean z = s61Var2.J;
                boolean z2 = yn1Var.p;
                boolean z3 = z != z2;
                if (!zD || z3) {
                    s61Var2.I = yn1Var.o;
                    s61Var2.J = z2;
                    if (s61Var2.K && (z3 || (z2 && !zD))) {
                        s61Var2.t.F();
                    }
                }
                s61Var2.K = true;
                yn1Var.u = yn1Var.o.a(yn1Var.q, yn1Var.s, yn1Var.r);
                return nc2Var;
        }
    }
}
