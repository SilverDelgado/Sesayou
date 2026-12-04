package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class e61 extends o01 implements aa2 {
    public final gs t;
    public final a4 u;
    public e61 v;
    public final String w = "androidx.compose.ui.input.nestedscroll.NestedScrollNode";

    public e61(gs gsVar, a4 a4Var) {
        this.t = gsVar;
        this.u = a4Var;
    }

    public final rw E0() {
        e61 e61Var;
        aa2 aa2Var;
        o61 o61Var;
        if (this.s) {
            if (!this.f.s) {
                kk0.b("visitAncestors called on an unattached node");
            }
            o01 o01Var = this.f.j;
            dr0 dr0VarQ = to1.Q(this);
            loop0: while (true) {
                if (dr0VarQ == null) {
                    aa2Var = null;
                    break;
                }
                if ((((o01) dr0VarQ.J.g).i & 262144) != 0) {
                    while (o01Var != null) {
                        if ((o01Var.h & 262144) != 0) {
                            o01 o01VarM = o01Var;
                            f31 f31Var = null;
                            while (o01VarM != null) {
                                if (o01VarM instanceof aa2) {
                                    aa2Var = (aa2) o01VarM;
                                    if (sm.d(p(), aa2Var.p()) && e61.class == aa2Var.getClass()) {
                                        break loop0;
                                    }
                                }
                                if ((o01VarM.h & 262144) != 0 && (o01VarM instanceof oz)) {
                                    int i = 0;
                                    for (o01 o01Var2 = ((oz) o01VarM).u; o01Var2 != null; o01Var2 = o01Var2.k) {
                                        if ((o01Var2.h & 262144) != 0) {
                                            i++;
                                            if (i == 1) {
                                                o01VarM = o01Var2;
                                            } else {
                                                if (f31Var == null) {
                                                    f31Var = new f31(new o01[16]);
                                                }
                                                if (o01VarM != null) {
                                                    f31Var.b(o01VarM);
                                                    o01VarM = null;
                                                }
                                                f31Var.b(o01Var2);
                                            }
                                        }
                                    }
                                    if (i == 1) {
                                    }
                                }
                                o01VarM = to1.M(f31Var);
                            }
                        }
                        o01Var = o01Var.j;
                    }
                }
                dr0VarQ = dr0VarQ.u();
                o01Var = (dr0VarQ == null || (o61Var = dr0VarQ.J) == null) ? null : (d32) o61Var.f;
            }
            e61Var = (e61) aa2Var;
        } else {
            e61Var = null;
        }
        rw rwVarE0 = e61Var != null ? e61Var.E0() : null;
        if (rwVarE0 != null && p5.G(rwVarE0)) {
            return rwVarE0;
        }
        rw rwVar = (rw) this.u.i;
        if (rwVar != null) {
            return rwVar;
        }
        dk.t("in order to access nested coroutine scope you need to attach dispatcher to the `Modifier.nestedScroll` first.");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    public final Object F0(long j, long j2, hv hvVar) {
        c61 c61Var;
        long j3;
        long j4;
        long j5;
        e61 e61Var;
        long j6;
        long j7;
        aa2 aa2Var;
        o61 o61Var;
        int i;
        int i2;
        if (hvVar instanceof c61) {
            c61Var = (c61) hvVar;
            int i3 = c61Var.m;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c61Var.m = i3 - Integer.MIN_VALUE;
            } else {
                c61Var = new c61(this, hvVar);
            }
        } else {
            c61Var = new c61(this, hvVar);
        }
        c61 c61Var2 = c61Var;
        Object objB = c61Var2.k;
        int i4 = c61Var2.m;
        f31 f31Var = null;
        int i5 = 1;
        sw swVar = sw.f;
        if (i4 == 0) {
            oa1.s(objB);
            c61Var2.i = j;
            c61Var2.j = j2;
            c61Var2.m = 1;
            objB = this.t.b(j, j2, c61Var2);
            if (objB != swVar) {
                j3 = j;
                j4 = j2;
            }
            return swVar;
        }
        if (i4 == 1) {
            j4 = c61Var2.j;
            j3 = c61Var2.i;
            oa1.s(objB);
        } else {
            if (i4 != 2) {
                dk.t("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j7 = c61Var2.i;
            oa1.s(objB);
        }
        j6 = ((ce2) objB).a;
        j5 = j7;
        return new ce2(ce2.e(j5, j6));
        j5 = ((ce2) objB).a;
        boolean z = this.s;
        if (!z) {
            e61Var = this.v;
        } else if (z && z) {
            if (!this.f.s) {
                kk0.b("visitAncestors called on an unattached node");
            }
            o01 o01Var = this.f.j;
            dr0 dr0VarQ = to1.Q(this);
            loop0: while (true) {
                if (dr0VarQ == null) {
                    aa2Var = null;
                    break;
                }
                int i6 = 262144;
                if ((((o01) dr0VarQ.J.g).i & 262144) != 0) {
                    while (o01Var != null) {
                        if ((o01Var.h & i6) != 0) {
                            o01 o01VarM = o01Var;
                            f31 f31Var2 = f31Var;
                            while (o01VarM != null) {
                                if (o01VarM instanceof aa2) {
                                    aa2Var = (aa2) o01VarM;
                                    i = i6;
                                    if (sm.d(p(), aa2Var.p()) && e61.class == aa2Var.getClass()) {
                                        break loop0;
                                    }
                                } else {
                                    i = i6;
                                }
                                if ((o01VarM.h & i) == 0 || !(o01VarM instanceof oz)) {
                                    i2 = i5;
                                } else {
                                    o01 o01Var2 = ((oz) o01VarM).u;
                                    int i7 = 0;
                                    while (o01Var2 != null) {
                                        if ((o01Var2.h & i) != 0) {
                                            i7++;
                                            if (i7 == i5) {
                                                o01VarM = o01Var2;
                                            } else {
                                                f31 f31Var3 = f31Var2 == null ? new f31(new o01[16]) : f31Var2;
                                                if (o01VarM != null) {
                                                    f31Var3.b(o01VarM);
                                                    o01VarM = null;
                                                }
                                                f31Var3.b(o01Var2);
                                                f31Var2 = f31Var3;
                                            }
                                        }
                                        o01Var2 = o01Var2.k;
                                        i5 = 1;
                                    }
                                    i2 = i5;
                                    if (i7 == i2) {
                                    }
                                    i6 = i;
                                    i5 = i2;
                                }
                                o01VarM = to1.M(f31Var2);
                                i6 = i;
                                i5 = i2;
                            }
                        }
                        o01Var = o01Var.j;
                        i6 = i6;
                        i5 = i5;
                        f31Var = null;
                    }
                }
                int i8 = i5;
                dr0VarQ = dr0VarQ.u();
                o01Var = (dr0VarQ == null || (o61Var = dr0VarQ.J) == null) ? null : (d32) o61Var.f;
                i5 = i8;
                f31Var = null;
            }
            e61Var = (e61) aa2Var;
        } else {
            e61Var = null;
        }
        if (e61Var != null) {
            long jE = ce2.e(j3, j5);
            long jD = ce2.d(j4, j5);
            c61Var2.i = j5;
            c61Var2.m = 2;
            objB = e61Var.F0(jE, jD, c61Var2);
            if (objB != swVar) {
                j7 = j5;
                j6 = ((ce2) objB).a;
                j5 = j7;
            }
            return swVar;
        }
        j6 = 0;
        return new ce2(ce2.e(j5, j6));
    }

    /* JADX WARN: Code duplicated, block: B:8:0x002e  */
    /* JADX WARN: Multi-variable type inference failed */
    public final long G0(int i, long j, long j2) {
        long jH;
        o61 o61Var;
        gs gsVar = this.t;
        if (gsVar.a) {
            us1 us1Var = (us1) gsVar.b;
            if (us1Var.a.b()) {
                jH = 0;
            } else {
                jH = us1Var.h(us1Var.d(us1Var.a.e(us1Var.d(us1Var.g(j2)))));
            }
        } else {
            jH = 0;
        }
        boolean z = this.s;
        aa2 aa2Var = null;
        if (z && z) {
            if (!this.f.s) {
                kk0.b("visitAncestors called on an unattached node");
            }
            o01 o01Var = this.f.j;
            dr0 dr0VarQ = to1.Q(this);
            loop0: while (dr0VarQ != null) {
                if ((((o01) dr0VarQ.J.g).i & 262144) != 0) {
                    while (o01Var != null) {
                        if ((o01Var.h & 262144) != 0) {
                            o01 o01VarM = o01Var;
                            f31 f31Var = null;
                            while (o01VarM != null) {
                                if (o01VarM instanceof aa2) {
                                    aa2 aa2Var2 = (aa2) o01VarM;
                                    if (sm.d(p(), aa2Var2.p()) && e61.class == aa2Var2.getClass()) {
                                        aa2Var = aa2Var2;
                                        break loop0;
                                    }
                                }
                                if ((o01VarM.h & 262144) != 0 && (o01VarM instanceof oz)) {
                                    int i2 = 0;
                                    for (o01 o01Var2 = ((oz) o01VarM).u; o01Var2 != null; o01Var2 = o01Var2.k) {
                                        if ((o01Var2.h & 262144) != 0) {
                                            i2++;
                                            if (i2 == 1) {
                                                o01VarM = o01Var2;
                                            } else {
                                                if (f31Var == null) {
                                                    f31Var = new f31(new o01[16]);
                                                }
                                                if (o01VarM != null) {
                                                    f31Var.b(o01VarM);
                                                    o01VarM = null;
                                                }
                                                f31Var.b(o01Var2);
                                            }
                                        }
                                    }
                                    if (i2 == 1) {
                                    }
                                }
                                o01VarM = to1.M(f31Var);
                            }
                        }
                        o01Var = o01Var.j;
                    }
                }
                dr0VarQ = dr0VarQ.u();
                o01Var = (dr0VarQ == null || (o61Var = dr0VarQ.J) == null) ? null : (d32) o61Var.f;
            }
            aa2Var = (e61) aa2Var;
        }
        e61 e61Var = aa2Var;
        return x71.e(jH, e61Var != 0 ? e61Var.G0(i, x71.e(j, jH), x71.d(j2, jH)) : 0L);
    }

    /* JADX WARN: Code duplicated, block: B:58:0x00d9 A[PHI: r14
  0x00d9: PHI (r14v2 f31) = (r14v1 f31), (r14v1 f31), (r14v4 f31) binds: [B:40:0x00a2, B:42:0x00a6, B:56:0x00d3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:80:0x0122  */
    public final Object H0(long j, gv gvVar) {
        d61 d61Var;
        e61 e61Var;
        long j2;
        long j3;
        aa2 aa2Var;
        o61 o61Var;
        int i;
        ce2 ce2Var;
        long j4;
        if (gvVar instanceof d61) {
            d61Var = (d61) gvVar;
            int i2 = d61Var.l;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                d61Var.l = i2 - Integer.MIN_VALUE;
            } else {
                d61Var = new d61(this, (hv) gvVar);
            }
        } else {
            d61Var = new d61(this, (hv) gvVar);
        }
        Object objH0 = d61Var.j;
        int i3 = d61Var.l;
        f31 f31Var = null;
        sw swVar = sw.f;
        if (i3 != 0) {
            if (i3 == 1) {
                j2 = d61Var.i;
                oa1.s(objH0);
            } else {
                if (i3 != 2) {
                    dk.t("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                j4 = d61Var.i;
                oa1.s(objH0);
            }
            return new ce2(ce2.e(j4, ((ce2) objH0).a));
        }
        oa1.s(objH0);
        boolean z = this.s;
        if (z && z) {
            if (!this.f.s) {
                kk0.b("visitAncestors called on an unattached node");
            }
            o01 o01Var = this.f.j;
            dr0 dr0VarQ = to1.Q(this);
            loop0: while (true) {
                if (dr0VarQ == null) {
                    aa2Var = null;
                    break;
                }
                int i4 = 262144;
                if ((((o01) dr0VarQ.J.g).i & 262144) != 0) {
                    while (o01Var != null) {
                        if ((o01Var.h & i4) != 0) {
                            o01 o01VarM = o01Var;
                            f31 f31Var2 = f31Var;
                            while (o01VarM != null) {
                                if (o01VarM instanceof aa2) {
                                    aa2 aa2Var2 = (aa2) o01VarM;
                                    i = i4;
                                    if (sm.d(p(), aa2Var2.p()) && e61.class == aa2Var2.getClass()) {
                                        aa2Var = aa2Var2;
                                        break loop0;
                                    }
                                } else {
                                    i = i4;
                                }
                                if ((o01VarM.h & i) == 0 || !(o01VarM instanceof oz)) {
                                    o01VarM = to1.M(f31Var2);
                                } else {
                                    int i5 = 0;
                                    for (o01 o01Var2 = ((oz) o01VarM).u; o01Var2 != null; o01Var2 = o01Var2.k) {
                                        if ((o01Var2.h & i) != 0) {
                                            i5++;
                                            if (i5 == 1) {
                                                o01VarM = o01Var2;
                                            } else {
                                                if (f31Var2 == null) {
                                                    f31Var2 = new f31(new o01[16]);
                                                }
                                                if (o01VarM != null) {
                                                    f31Var2.b(o01VarM);
                                                    o01VarM = null;
                                                }
                                                f31Var2.b(o01Var2);
                                            }
                                        }
                                    }
                                    if (i5 != 1) {
                                        o01VarM = to1.M(f31Var2);
                                    }
                                }
                                i4 = i;
                            }
                        }
                        o01Var = o01Var.j;
                        i4 = i4;
                        f31Var = null;
                    }
                }
                dr0VarQ = dr0VarQ.u();
                o01Var = (dr0VarQ == null || (o61Var = dr0VarQ.J) == null) ? null : (d32) o61Var.f;
                f31Var = null;
            }
            e61Var = (e61) aa2Var;
        } else {
            e61Var = null;
        }
        if (e61Var != null) {
            d61Var.i = j;
            d61Var.l = 1;
            objH0 = e61Var.H0(j, d61Var);
            if (objH0 != swVar) {
                j2 = j;
            }
        } else {
            j2 = j;
            j3 = 0;
            ce2.d(j2, j3);
            d61Var.i = j3;
            d61Var.l = 2;
            ce2Var = new ce2(0L);
            if (ce2Var != swVar) {
                objH0 = ce2Var;
                j4 = j3;
                return new ce2(ce2.e(j4, ((ce2) objH0).a));
            }
        }
        return swVar;
        j3 = ((ce2) objH0).a;
        ce2.d(j2, j3);
        d61Var.i = j3;
        d61Var.l = 2;
        ce2Var = new ce2(0L);
        if (ce2Var != swVar) {
            objH0 = ce2Var;
            j4 = j3;
            return new ce2(ce2.e(j4, ((ce2) objH0).a));
        }
        return swVar;
    }

    public final long I0(int i, long j) {
        o61 o61Var;
        boolean z = this.s;
        e61 e61Var = null;
        aa2 aa2Var = null;
        e61Var = null;
        if (z && z) {
            if (!this.f.s) {
                kk0.b("visitAncestors called on an unattached node");
            }
            o01 o01Var = this.f.j;
            dr0 dr0VarQ = to1.Q(this);
            loop0: while (dr0VarQ != null) {
                if ((((o01) dr0VarQ.J.g).i & 262144) != 0) {
                    while (o01Var != null) {
                        if ((o01Var.h & 262144) != 0) {
                            o01 o01VarM = o01Var;
                            f31 f31Var = null;
                            while (o01VarM != null) {
                                if (o01VarM instanceof aa2) {
                                    aa2 aa2Var2 = (aa2) o01VarM;
                                    if (sm.d(p(), aa2Var2.p()) && e61.class == aa2Var2.getClass()) {
                                        aa2Var = aa2Var2;
                                        break loop0;
                                    }
                                }
                                if ((o01VarM.h & 262144) != 0 && (o01VarM instanceof oz)) {
                                    int i2 = 0;
                                    for (o01 o01Var2 = ((oz) o01VarM).u; o01Var2 != null; o01Var2 = o01Var2.k) {
                                        if ((o01Var2.h & 262144) != 0) {
                                            i2++;
                                            if (i2 == 1) {
                                                o01VarM = o01Var2;
                                            } else {
                                                if (f31Var == null) {
                                                    f31Var = new f31(new o01[16]);
                                                }
                                                if (o01VarM != null) {
                                                    f31Var.b(o01VarM);
                                                    o01VarM = null;
                                                }
                                                f31Var.b(o01Var2);
                                            }
                                        }
                                    }
                                    if (i2 == 1) {
                                    }
                                }
                                o01VarM = to1.M(f31Var);
                            }
                        }
                        o01Var = o01Var.j;
                    }
                }
                dr0VarQ = dr0VarQ.u();
                o01Var = (dr0VarQ == null || (o61Var = dr0VarQ.J) == null) ? null : (d32) o61Var.f;
            }
            e61Var = (e61) aa2Var;
        }
        long jI0 = e61Var != null ? e61Var.I0(i, j) : 0L;
        x71.d(j, jI0);
        return x71.e(jI0, 0L);
    }

    @Override // defpackage.aa2
    public final Object p() {
        return this.w;
    }

    @Override // defpackage.o01
    public final void w0() {
        a4 a4Var = this.u;
        a4Var.f = this;
        a4Var.g = null;
        this.v = null;
        a4Var.h = new g8(this, (byte) 12);
        a4Var.i = s0();
    }

    @Override // defpackage.o01
    public final void x0() {
        yl1 yl1Var = new yl1();
        qa1.m(this, new t4(yl1Var, (byte) 2));
        e61 e61Var = (e61) ((aa2) yl1Var.f);
        this.v = e61Var;
        a4 a4Var = this.u;
        a4Var.g = e61Var;
        if (((e61) a4Var.f) == this) {
            a4Var.f = null;
        }
    }
}
