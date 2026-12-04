package defpackage;

import android.os.Trace;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class t90 extends o01 implements ts, jq0, t71, r01, nz {
    public final od0 t;
    public boolean u;
    public boolean v;
    public final byte w;

    /* JADX WARN: Multi-variable type inference failed */
    public t90(int i, od0 od0Var, int i2) {
        this.t = (i2 & 4) != 0 ? null : od0Var;
        this.w = i;
    }

    public static boolean M0(t90 t90Var) {
        return t90Var.L0(7);
    }

    /* JADX WARN: Code duplicated, block: B:165:0x027b  */
    /* JADX WARN: Code duplicated, block: B:167:0x0282 A[ADDED_TO_REGION, LOOP:9: B:167:0x0282->B:174:0x0294, LOOP_START, PHI: r14
  0x0282: PHI (r14v3 int) = (r14v2 int), (r14v4 int) binds: [B:166:0x0280, B:174:0x0294] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:168:0x0284  */
    /* JADX WARN: Code duplicated, block: B:171:0x028f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:172:0x0291  */
    /* JADX WARN: Code duplicated, block: B:173:0x0293  */
    /* JADX WARN: Code duplicated, block: B:175:0x029a  */
    /* JADX WARN: Code duplicated, block: B:178:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:182:0x02ad A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:216:0x0218 A[SYNTHETIC] */
    public final boolean E0() {
        f31 f31Var;
        int i;
        t90 t90Var;
        s90 s90Var;
        o61 o61Var;
        boolean z;
        o61 o61Var2;
        int iOrdinal = qk.Q(this).ordinal();
        if (iOrdinal == 0) {
            m90 m90Var = (m90) ((b5) to1.R(this)).getFocusOwner();
            t90 t90VarF = m90Var.f();
            s90 s90VarJ0 = J0();
            if (t90VarF == this) {
                F0(s90VarJ0, s90VarJ0);
                return true;
            }
            if (t90VarF != null || ((m90) ((b5) to1.R(this)).getFocusOwner()).a.D()) {
                if (t90VarF != null) {
                    f31Var = new f31(new t90[16]);
                    if (!t90VarF.f.s) {
                        kk0.b("visitAncestors called on an unattached node");
                    }
                    o01 o01Var = t90VarF.f.j;
                    dr0 dr0VarQ = to1.Q(t90VarF);
                    while (dr0VarQ != null) {
                        if ((((o01) dr0VarQ.J.g).i & 1024) != 0) {
                            while (o01Var != null) {
                                if ((o01Var.h & 1024) != 0) {
                                    o01 o01VarM = o01Var;
                                    f31 f31Var2 = null;
                                    while (o01VarM != null) {
                                        if (o01VarM instanceof t90) {
                                            f31Var.b((t90) o01VarM);
                                        } else if ((o01VarM.h & 1024) != 0 && (o01VarM instanceof oz)) {
                                            int i2 = 0;
                                            for (o01 o01Var2 = ((oz) o01VarM).u; o01Var2 != null; o01Var2 = o01Var2.k) {
                                                if ((o01Var2.h & 1024) != 0) {
                                                    i2++;
                                                    if (i2 == 1) {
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
                                            if (i2 == 1) {
                                            }
                                        }
                                        o01VarM = to1.M(f31Var2);
                                    }
                                }
                                o01Var = o01Var.j;
                            }
                        }
                        dr0VarQ = dr0VarQ.u();
                        o01Var = (dr0VarQ == null || (o61Var2 = dr0VarQ.J) == null) ? null : (d32) o61Var2.f;
                    }
                } else {
                    f31Var = null;
                }
                Object[] objArr = new t90[16];
                Object[] objArr2 = new t90[16];
                if (!this.f.s) {
                    kk0.b("visitAncestors called on an unattached node");
                }
                o01 o01Var3 = this.f.j;
                dr0 dr0VarQ2 = to1.Q(this);
                int i3 = 0;
                int i4 = 0;
                boolean z2 = true;
                while (dr0VarQ2 != null) {
                    if ((((o01) dr0VarQ2.J.g).i & 1024) != 0) {
                        while (o01Var3 != null) {
                            if ((o01Var3.h & 1024) != 0) {
                                o01 o01VarM2 = o01Var3;
                                f31 f31Var3 = null;
                                while (o01VarM2 != null) {
                                    if (o01VarM2 instanceof t90) {
                                        t90 t90Var2 = (t90) o01VarM2;
                                        if (sm.d(f31Var != null ? Boolean.valueOf(f31Var.j(t90Var2)) : null, Boolean.TRUE)) {
                                            int i5 = i3 + 1;
                                            if (objArr.length < i5) {
                                                int length = objArr.length;
                                                Object[] objArr3 = new Object[Math.max(i5, length * 2)];
                                                System.arraycopy(objArr, 0, objArr3, 0, length);
                                                objArr = objArr3;
                                            }
                                            objArr[i3] = t90Var2;
                                            i3 = i5;
                                        } else {
                                            m90Var = m90Var;
                                            int i6 = i4 + 1;
                                            if (objArr2.length < i6) {
                                                int length2 = objArr2.length;
                                                Object[] objArr4 = new Object[Math.max(i6, length2 * 2)];
                                                System.arraycopy(objArr2, 0, objArr4, 0, length2);
                                                objArr2 = objArr4;
                                            }
                                            objArr2[i4] = t90Var2;
                                            i4 = i6;
                                        }
                                        if (t90Var2 == t90VarF) {
                                            z2 = false;
                                        }
                                        z = false;
                                    } else {
                                        m90Var = m90Var;
                                        z = true;
                                    }
                                    if (z && (o01VarM2.h & 1024) != 0 && (o01VarM2 instanceof oz)) {
                                        int i7 = 0;
                                        for (o01 o01Var4 = ((oz) o01VarM2).u; o01Var4 != null; o01Var4 = o01Var4.k) {
                                            if ((o01Var4.h & 1024) != 0) {
                                                int i8 = i7 + 1;
                                                if (i8 == 1) {
                                                    o01VarM2 = o01Var4;
                                                    i8 = i8;
                                                } else {
                                                    f31 f31Var4 = f31Var3 == null ? new f31(new o01[16]) : f31Var3;
                                                    if (o01VarM2 != null) {
                                                        f31Var4.b(o01VarM2);
                                                        o01VarM2 = null;
                                                    }
                                                    f31Var4.b(o01Var4);
                                                    f31Var3 = f31Var4;
                                                }
                                                i7 = i8;
                                            }
                                        }
                                        if (i7 != 1) {
                                            o01VarM2 = to1.M(f31Var3);
                                        }
                                    } else {
                                        o01VarM2 = to1.M(f31Var3);
                                    }
                                }
                            }
                            o01Var3 = o01Var3.j;
                            m90Var = m90Var;
                        }
                    }
                    m90 m90Var2 = m90Var;
                    dr0VarQ2 = dr0VarQ2.u();
                    o01Var3 = (dr0VarQ2 == null || (o61Var = dr0VarQ2.J) == null) ? null : (d32) o61Var.f;
                    m90Var = m90Var2;
                }
                m90 m90Var3 = m90Var;
                if (!z2 || t90VarF == null || qk.t(t90VarF, false)) {
                    u71.n(this, new g8(this, (byte) 4));
                    int iOrdinal2 = J0().ordinal();
                    if (iOrdinal2 != 0) {
                        if (iOrdinal2 == 1) {
                            ((m90) ((b5) to1.R(this)).getFocusOwner()).i(this);
                        } else if (iOrdinal2 != 2) {
                            if (iOrdinal2 != 3) {
                                dk.n();
                                return false;
                            }
                            ((m90) ((b5) to1.R(this)).getFocusOwner()).i(this);
                        }
                    }
                    s90 s90Var2 = s90.h;
                    s90 s90Var3 = s90.f;
                    if (z2 && t90VarF != null) {
                        t90VarF.F0(s90Var3, s90Var2);
                    }
                    s90 s90Var4 = s90.g;
                    if (f31Var != null) {
                        int i9 = f31Var.h - 1;
                        Object[] objArr5 = f31Var.f;
                        if (i9 < objArr5.length) {
                            while (i9 >= 0) {
                                t90 t90Var3 = (t90) objArr5[i9];
                                if (m90Var3.f() == this) {
                                    t90Var3.F0(s90Var4, s90Var2);
                                    i9--;
                                }
                            }
                            i = i4 - 1;
                            if (i < objArr2.length) {
                                while (i >= 0) {
                                    t90Var = (t90) objArr2[i];
                                    if (m90Var3.f() == this) {
                                        if (t90Var == t90VarF) {
                                            s90Var = s90Var3;
                                        } else {
                                            s90Var = s90Var2;
                                        }
                                        t90Var.F0(s90Var, s90Var4);
                                        i--;
                                    }
                                }
                                if (m90Var3.f() == this) {
                                    F0(s90VarJ0, s90Var3);
                                    if (m90Var3.f() != this) {
                                        return true;
                                    }
                                }
                            } else if (m90Var3.f() == this) {
                                F0(s90VarJ0, s90Var3);
                                if (m90Var3.f() != this) {
                                    return true;
                                }
                            }
                        } else {
                            i = i4 - 1;
                            if (i < objArr2.length) {
                                while (i >= 0) {
                                    t90Var = (t90) objArr2[i];
                                    if (m90Var3.f() == this) {
                                        if (t90Var == t90VarF) {
                                            s90Var = s90Var3;
                                        } else {
                                            s90Var = s90Var2;
                                        }
                                        t90Var.F0(s90Var, s90Var4);
                                        i--;
                                    }
                                }
                                if (m90Var3.f() == this) {
                                    F0(s90VarJ0, s90Var3);
                                    if (m90Var3.f() != this) {
                                        return true;
                                    }
                                }
                            } else if (m90Var3.f() == this) {
                                F0(s90VarJ0, s90Var3);
                                if (m90Var3.f() != this) {
                                    return true;
                                }
                            }
                        }
                    } else {
                        i = i4 - 1;
                        if (i < objArr2.length) {
                            while (i >= 0) {
                                t90Var = (t90) objArr2[i];
                                if (m90Var3.f() == this) {
                                    if (t90Var == t90VarF) {
                                        s90Var = s90Var3;
                                    } else {
                                        s90Var = s90Var2;
                                    }
                                    t90Var.F0(s90Var, s90Var4);
                                    i--;
                                }
                            }
                            if (m90Var3.f() == this) {
                                F0(s90VarJ0, s90Var3);
                                if (m90Var3.f() != this) {
                                    return true;
                                }
                            }
                        } else if (m90Var3.f() == this) {
                            F0(s90VarJ0, s90Var3);
                            if (m90Var3.f() != this) {
                                return true;
                            }
                        }
                    }
                }
                return false;
            }
        } else if (iOrdinal != 1) {
            if (iOrdinal == 2) {
                return true;
            }
            if (iOrdinal != 3) {
                dk.n();
                return false;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11, types: [o01] */
    /* JADX WARN: Type inference failed for: r3v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8, types: [o01] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4, types: [f31] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7, types: [f31] */
    /* JADX WARN: Type inference failed for: r6v5 */
    public final void F0(s90 s90Var, s90 s90Var2) {
        o61 o61Var;
        od0 od0Var;
        m90 m90Var = (m90) ((b5) to1.R(this)).getFocusOwner();
        t90 t90VarF = m90Var.f();
        if (!s90Var.equals(s90Var2) && (od0Var = this.t) != null) {
            od0Var.g(s90Var, s90Var2);
        }
        o01 o01Var = this.f;
        if (!o01Var.s) {
            kk0.b("visitAncestors called on an unattached node");
        }
        o01 o01Var2 = this.f;
        dr0 dr0VarQ = to1.Q(this);
        while (dr0VarQ != null) {
            if ((((o01) dr0VarQ.J.g).i & 5120) != 0) {
                while (o01Var2 != null) {
                    int i = o01Var2.h;
                    if ((i & 5120) != 0) {
                        if (o01Var2 != o01Var && (i & 1024) != 0) {
                            return;
                        }
                        if ((i & 4096) != 0) {
                            ?? M = o01Var2;
                            ?? f31Var = 0;
                            while (M != 0) {
                                if (M instanceof d90) {
                                    d90 d90Var = (d90) M;
                                    if (t90VarF == m90Var.f()) {
                                        d90Var.U(s90Var2);
                                    }
                                } else if ((M.h & 4096) != 0 && (M instanceof oz)) {
                                    o01 o01Var3 = ((oz) M).u;
                                    int i2 = 0;
                                    M = M;
                                    f31Var = f31Var;
                                    while (o01Var3 != null) {
                                        if ((o01Var3.h & 4096) != 0) {
                                            i2++;
                                            if (i2 == 1) {
                                                f31Var = f31Var;
                                                M = o01Var3;
                                            } else {
                                                if (f31Var == 0) {
                                                    f31Var = new f31(new o01[16]);
                                                }
                                                if (M != 0) {
                                                    f31Var.b(M);
                                                    M = 0;
                                                }
                                                f31Var.b(o01Var3);
                                            }
                                        }
                                        o01Var3 = o01Var3.k;
                                        M = M;
                                        f31Var = f31Var;
                                    }
                                    if (i2 == 1) {
                                    }
                                }
                                M = to1.M(f31Var);
                            }
                        }
                    }
                    o01Var2 = o01Var2.j;
                }
            }
            dr0VarQ = dr0VarQ.u();
            o01Var2 = (dr0VarQ == null || (o61Var = dr0VarQ.J) == null) ? null : (d32) o61Var.f;
        }
    }

    public final n90 G0() {
        boolean z;
        o61 o61Var;
        n90 n90Var = new n90();
        n90Var.a = true;
        o90 o90Var = o90.b;
        n90Var.b = o90Var;
        n90Var.c = o90Var;
        n90Var.d = o90Var;
        n90Var.e = o90Var;
        n90Var.f = o90Var;
        n90Var.g = o90Var;
        n90Var.h = o90Var;
        n90Var.i = o90Var;
        n90Var.j = u4.A;
        n90Var.k = u4.B;
        n90Var.l = o3.R;
        byte b = this.w;
        if (b == 1) {
            z = true;
        } else if (b == 0) {
            z = !(((uk0) ((wk0) ((vk0) wa2.i(this, xs.m))).a.getValue()).a == 1);
        } else {
            if (b != 2) {
                dk.t("Unknown Focusability");
                return null;
            }
            z = false;
        }
        n90Var.a = z;
        o01 o01Var = this.f;
        if (!o01Var.s) {
            kk0.b("visitAncestors called on an unattached node");
        }
        o01 o01Var2 = this.f;
        dr0 dr0VarQ = to1.Q(this);
        loop0: while (dr0VarQ != null) {
            if ((((o01) dr0VarQ.J.g).i & 3072) != 0) {
                while (o01Var2 != null) {
                    int i = o01Var2.h;
                    if ((i & 3072) != 0) {
                        if (o01Var2 != o01Var && (i & 1024) != 0) {
                            break loop0;
                        }
                        if ((i & 2048) != 0) {
                            f31 f31Var = null;
                            o01 o01VarM = o01Var2;
                            while (o01VarM != null) {
                                if (o01VarM instanceof ug) {
                                    n01 n01Var = ((ug) o01VarM).t;
                                    kk0.b("applyFocusProperties called on wrong node");
                                    n01Var.getClass();
                                    h81.m();
                                    return null;
                                }
                                if ((o01VarM.h & 2048) != 0 && (o01VarM instanceof oz)) {
                                    int i2 = 0;
                                    for (o01 o01Var3 = ((oz) o01VarM).u; o01Var3 != null; o01Var3 = o01Var3.k) {
                                        if ((o01Var3.h & 2048) != 0) {
                                            i2++;
                                            if (i2 == 1) {
                                                o01VarM = o01Var3;
                                            } else {
                                                if (f31Var == null) {
                                                    f31Var = new f31(new o01[16]);
                                                }
                                                if (o01VarM != null) {
                                                    f31Var.b(o01VarM);
                                                    o01VarM = null;
                                                }
                                                f31Var.b(o01Var3);
                                            }
                                        }
                                    }
                                    if (i2 == 1) {
                                    }
                                }
                                o01VarM = to1.M(f31Var);
                            }
                        } else {
                            continue;
                        }
                    }
                    o01Var2 = o01Var2.j;
                }
            }
            dr0VarQ = dr0VarQ.u();
            o01Var2 = (dr0VarQ == null || (o61Var = dr0VarQ.J) == null) ? null : (d32) o61Var.f;
        }
        return n90Var;
    }

    public final rl1 H0(lq0 lq0Var) {
        rl1 rl1Var = G0().l;
        if (rl1Var != o3.R) {
            return lq0Var == null ? rl1Var : rl1Var.i(lq0Var.H(to1.P(this), 0L));
        }
        return lq0Var != null ? lq0Var.M(to1.P(this), false) : u71.d(0L, wa2.G(to1.P(this).h));
    }

    public final as0 I0() {
        o61 o61Var;
        Object obj;
        if (!this.f.s) {
            kk0.b("visitAncestors called on an unattached node");
        }
        o01 o01Var = this.f.j;
        dr0 dr0VarQ = to1.Q(this);
        loop0: while (dr0VarQ != null) {
            if ((((o01) dr0VarQ.J.g).i & 8388640) != 0) {
                while (o01Var != null) {
                    int i = o01Var.h;
                    if ((i & 8388640) != 0) {
                        if ((8388608 & i) != 0) {
                            if (!(o01Var instanceof as0)) {
                                if (o01Var instanceof oz) {
                                    o01Var = null;
                                    for (o01 o01Var2 = ((oz) o01Var).u; o01Var2 != null; o01Var2 = o01Var2.k) {
                                        if (o01Var2 instanceof as0) {
                                            o01Var = o01Var2;
                                        }
                                    }
                                } else {
                                    o01Var = null;
                                }
                            }
                            as0 as0Var = (as0) o01Var;
                            if (as0Var != null) {
                                return as0Var;
                            }
                        } else if ((i & 32) != 0) {
                            if (o01Var instanceof r01) {
                                obj = o01Var;
                            } else if (o01Var instanceof oz) {
                                obj = null;
                                for (o01 o01Var3 = ((oz) o01Var).u; o01Var3 != null; o01Var3 = o01Var3.k) {
                                    if (o01Var3 instanceof r01) {
                                        obj = o01Var3;
                                    }
                                }
                            } else {
                                obj = null;
                            }
                            r01 r01Var = (r01) obj;
                            if (r01Var != null) {
                                r01Var.j();
                            }
                        }
                    }
                    o01Var = o01Var.j;
                }
            }
            dr0VarQ = dr0VarQ.u();
            o01Var = (dr0VarQ == null || (o61Var = dr0VarQ.J) == null) ? null : (d32) o61Var.f;
        }
        return null;
    }

    @Override // defpackage.t71
    public final void J() {
        K0();
    }

    public final s90 J0() {
        t90 t90VarF;
        o61 o61Var;
        boolean z = this.s;
        s90 s90Var = s90.h;
        if (!z || (t90VarF = ((m90) ((b5) to1.R(this)).getFocusOwner()).f()) == null) {
            return s90Var;
        }
        if (this == t90VarF) {
            return s90.f;
        }
        if (t90VarF.s) {
            if (!t90VarF.f.s) {
                kk0.b("visitAncestors called on an unattached node");
            }
            o01 o01Var = t90VarF.f.j;
            dr0 dr0VarQ = to1.Q(t90VarF);
            while (dr0VarQ != null) {
                if ((((o01) dr0VarQ.J.g).i & 1024) != 0) {
                    while (o01Var != null) {
                        if ((o01Var.h & 1024) != 0) {
                            o01 o01VarM = o01Var;
                            f31 f31Var = null;
                            while (o01VarM != null) {
                                if (o01VarM instanceof t90) {
                                    if (this == ((t90) o01VarM)) {
                                        return s90.g;
                                    }
                                } else if ((o01VarM.h & 1024) != 0 && (o01VarM instanceof oz)) {
                                    int i = 0;
                                    for (o01 o01Var2 = ((oz) o01VarM).u; o01Var2 != null; o01Var2 = o01Var2.k) {
                                        if ((o01Var2.h & 1024) != 0) {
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
        }
        return s90Var;
    }

    public final void K0() {
        int iOrdinal = J0().ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                return;
            }
            if (iOrdinal != 2) {
                if (iOrdinal == 3) {
                    return;
                }
                dk.n();
                return;
            }
        }
        yl1 yl1Var = new yl1();
        u71.n(this, new s4(yl1Var, this, (byte) 4));
        Object obj = yl1Var.f;
        if (obj == null) {
            sm.L("focusProperties");
            throw null;
        }
        if (((n90) obj).a) {
            return;
        }
        ((m90) ((b5) to1.R(this)).getFocusOwner()).b(8, true, true);
    }

    public final boolean L0(int i) {
        Trace.beginSection("FocusTransactions:requestFocus");
        try {
            return G0().a ? E0() : za1.t(this, i, new rb1(i));
        } finally {
            Trace.endSection();
        }
    }

    @Override // defpackage.o01
    public final boolean t0() {
        return false;
    }

    @Override // defpackage.o01
    public final void x0() {
        int iOrdinal = J0().ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                ((b5) to1.R(this)).getFocusOwner();
                tx.U(this);
                return;
            } else if (iOrdinal != 2) {
                if (iOrdinal == 3) {
                    return;
                }
                dk.n();
                return;
            }
        }
        m90 m90Var = (m90) ((b5) to1.R(this)).getFocusOwner();
        m90Var.b(8, true, false);
        m90Var.d.a();
    }

    @Override // defpackage.o01
    public final void y0() {
        if (J0().a()) {
            ((m90) ((b5) to1.R(this)).getFocusOwner()).b(8, true, true);
        }
    }

    @Override // defpackage.jq0
    public final void o(lq0 lq0Var) {
    }
}
