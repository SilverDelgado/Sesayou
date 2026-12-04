package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class p61 implements q61 {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3, types: [f31] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6, types: [f31] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r7v0, types: [o01] */
    /* JADX WARN: Type inference failed for: r7v1, types: [o01] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5, types: [o01] */
    /* JADX WARN: Type inference failed for: r7v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    @Override // defpackage.q61
    public final boolean a(o01 o01Var) {
        ?? f31Var = 0;
        while (true) {
            int i = 0;
            if (o01Var == 0) {
                return false;
            }
            if (o01Var instanceof ih1) {
                if (((ih1) o01Var).l0()) {
                    return true;
                }
            } else if ((o01Var.h & 16) != 0 && (o01Var instanceof oz)) {
                o01 o01Var2 = ((oz) o01Var).u;
                while (o01Var2 != null) {
                    if ((o01Var2.h & 16) != 0) {
                        i++;
                        if (i == 1) {
                            f31Var = f31Var;
                            o01Var = o01Var;
                            f31Var = f31Var;
                            o01Var = o01Var2;
                        } else {
                            if (f31Var == 0) {
                                f31Var = new f31(new o01[16]);
                            }
                            if (o01Var != 0) {
                                f31Var.b(o01Var);
                                o01Var = 0;
                            }
                            f31Var.b(o01Var2);
                        }
                    } else {
                        f31Var = f31Var;
                        o01Var = o01Var;
                    }
                    o01Var2 = o01Var2.k;
                    f31Var = f31Var;
                    o01Var = o01Var;
                }
                if (i == 1) {
                    f31Var = f31Var;
                    o01Var = o01Var;
                } else {
                    f31Var = f31Var;
                    o01Var = o01Var;
                }
            }
            o01Var = to1.M(f31Var);
        }
    }

    @Override // defpackage.q61
    public final int b() {
        return 16;
    }

    @Override // defpackage.q61
    public final void d(dr0 dr0Var, long j, og0 og0Var, int i, boolean z) {
        dr0Var.A(j, og0Var, i, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [o01] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5, types: [o01] */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [f31] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6, types: [f31] */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r4v4 */
    @Override // defpackage.q61
    public final boolean g(og0 og0Var, dr0 dr0Var) {
        s61 s61Var = (s61) dr0Var.J.e;
        s61Var.getClass();
        o01 o01VarT0 = s61Var.T0(u61.g(16));
        if (o01VarT0 != null && o01VarT0.s) {
            if (!o01VarT0.f.s) {
                kk0.b("visitLocalDescendants called on an unattached node");
            }
            o01 o01Var = o01VarT0.f;
            if ((o01Var.i & 16) != 0) {
                while (o01Var != null) {
                    if ((o01Var.h & 16) != 0) {
                        ?? M = o01Var;
                        ?? f31Var = 0;
                        while (M != 0) {
                            if (M instanceof ih1) {
                                if (((ih1) M).X()) {
                                    og0Var.h = og0Var.f.b - 1;
                                    return true;
                                }
                            } else if ((M.h & 16) != 0 && (M instanceof oz)) {
                                o01 o01Var2 = ((oz) M).u;
                                int i = 0;
                                while (o01Var2 != null) {
                                    if ((o01Var2.h & 16) != 0) {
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
                    o01Var = o01Var.k;
                }
            }
        }
        return false;
    }

    @Override // defpackage.q61
    public final boolean h(dr0 dr0Var) {
        return true;
    }
}
