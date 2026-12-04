package defpackage;

import android.view.ViewTreeObserver;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class us1 {
    public ns1 a;
    public t6 b;
    public jy c;
    public ua1 d;
    public boolean e;
    public a4 f;
    public final ms1 g;
    public final is1 h;
    public boolean i;
    public byte j = 1;
    public wr1 k = gs1.b;
    public final ss1 l = new ss1(this);
    public final q m = new q(this, 28);

    public us1(ns1 ns1Var, t6 t6Var, jy jyVar, ua1 ua1Var, boolean z, a4 a4Var, ms1 ms1Var, is1 is1Var) {
        this.a = ns1Var;
        this.b = t6Var;
        this.c = jyVar;
        this.d = ua1Var;
        this.e = z;
        this.f = a4Var;
        this.g = ms1Var;
        this.h = is1Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(long j, hv hvVar) {
        ps1 ps1Var;
        us1 us1Var;
        Throwable th;
        xl1 xl1Var;
        if (hvVar instanceof ps1) {
            ps1Var = (ps1) hvVar;
            int i = ps1Var.l;
            if ((i & Integer.MIN_VALUE) != 0) {
                ps1Var.l = i - Integer.MIN_VALUE;
            } else {
                ps1Var = new ps1(this, hvVar);
            }
        } else {
            ps1Var = new ps1(this, hvVar);
        }
        Object obj = ps1Var.j;
        int i2 = ps1Var.l;
        if (i2 != 0) {
            if (i2 != 1) {
                dk.t("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            xl1Var = ps1Var.i;
            try {
                oa1.s(obj);
                us1Var = this;
                us1Var.i = false;
                return new ce2(xl1Var.f);
            } catch (Throwable th2) {
                th = th2;
                us1Var = this;
                us1Var.i = false;
                throw th;
            }
        }
        oa1.s(obj);
        xl1 xl1Var2 = new xl1();
        xl1Var2.f = j;
        this.i = true;
        try {
            i31 i31Var = i31.f;
            us1Var = this;
            try {
                rs1 rs1Var = new rs1(us1Var, xl1Var2, j, null);
                ps1Var.i = xl1Var2;
                ps1Var.l = 1;
                Object objF = us1Var.f(i31Var, rs1Var, ps1Var);
                sw swVar = sw.f;
                if (objF == swVar) {
                    return swVar;
                }
                xl1Var = xl1Var2;
                us1Var.i = false;
                return new ce2(xl1Var.f);
            } catch (Throwable th3) {
                th = th3;
                th = th;
                us1Var.i = false;
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            us1Var = this;
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001a  */
    /* JADX WARN: Code duplicated, block: B:21:0x003f  */
    /* JADX WARN: Code duplicated, block: B:23:0x004c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x000d  */
    /* JADX WARN: Code duplicated, block: B:9:0x0014  */
    public final Object b(long j, boolean z, m22 m22Var) {
        int i;
        long jA;
        t6 t6Var;
        sw swVar;
        Object objS;
        nc2 nc2Var = nc2.a;
        if (z) {
            jy jyVar = this.c;
            xq1 xq1Var = gs1.a;
            if (!(jyVar instanceof jy)) {
                if (this.d == ua1.g) {
                    i = 1;
                } else {
                    i = 2;
                }
                jA = ce2.a(j, 0.0f, 0.0f, i);
                ts1 ts1Var = new ts1(this, null);
                t6Var = this.b;
                swVar = sw.f;
                if (t6Var == null && (this.a.c() || this.a.a())) {
                    Object objB = t6Var.b(jA, ts1Var, m22Var);
                    if (objB == swVar) {
                        return objB;
                    }
                } else {
                    ts1 ts1Var2 = new ts1(this, m22Var);
                    ts1Var2.l = jA;
                    objS = ts1Var2.s(nc2Var);
                    if (objS == swVar) {
                        return objS;
                    }
                }
            }
        } else {
            if (this.d == ua1.g) {
                i = 1;
            } else {
                i = 2;
            }
            jA = ce2.a(j, 0.0f, 0.0f, i);
            ts1 ts1Var3 = new ts1(this, null);
            t6Var = this.b;
            swVar = sw.f;
            if (t6Var == null) {
                ts1 ts1Var4 = new ts1(this, m22Var);
                ts1Var4.l = jA;
                objS = ts1Var4.s(nc2Var);
                if (objS == swVar) {
                    return objS;
                }
            } else {
                ts1 ts1Var5 = new ts1(this, m22Var);
                ts1Var5.l = jA;
                objS = ts1Var5.s(nc2Var);
                if (objS == swVar) {
                    return objS;
                }
            }
        }
        return nc2Var;
    }

    /* JADX WARN: Code duplicated, block: B:115:0x01b4 A[PHI: r7
  0x01b4: PHI (r7v7 f31) = (r7v6 f31), (r7v6 f31), (r7v9 f31) binds: [B:97:0x0181, B:99:0x0185, B:113:0x01b0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:45:0x009c A[PHI: r14
  0x009c: PHI (r14v4 f31) = (r14v3 f31), (r14v3 f31), (r14v6 f31) binds: [B:27:0x0068, B:29:0x006c, B:43:0x0097] A[DONT_GENERATE, DONT_INLINE]] */
    public final long c(wr1 wr1Var, long j, int i) {
        int i2;
        e61 e61Var;
        e61 e61Var2;
        long j2;
        long jG0;
        aa2 aa2Var;
        o61 o61Var;
        aa2 aa2Var2;
        o61 o61Var2;
        e61 e61Var3 = (e61) this.f.f;
        int i3 = 262144;
        f31 f31Var = null;
        if (e61Var3 == null || !e61Var3.s) {
            i2 = 262144;
            e61Var = null;
        } else {
            if (!e61Var3.f.s) {
                kk0.b("visitAncestors called on an unattached node");
            }
            o01 o01Var = e61Var3.f.j;
            dr0 dr0VarQ = to1.Q(e61Var3);
            loop0: while (true) {
                if (dr0VarQ == null) {
                    i2 = i3;
                    aa2Var2 = null;
                    break;
                }
                if ((((o01) dr0VarQ.J.g).i & i3) != 0) {
                    while (o01Var != null) {
                        if ((o01Var.h & i3) != 0) {
                            f31 f31Var2 = null;
                            o01 o01VarM = o01Var;
                            while (o01VarM != null) {
                                if (o01VarM instanceof aa2) {
                                    aa2Var2 = (aa2) o01VarM;
                                    i2 = i3;
                                    if (sm.d(e61Var3.p(), aa2Var2.p()) && e61.class == aa2Var2.getClass()) {
                                        break loop0;
                                    }
                                } else {
                                    i2 = i3;
                                }
                                if ((o01VarM.h & i2) == 0 || !(o01VarM instanceof oz)) {
                                    o01VarM = to1.M(f31Var2);
                                } else {
                                    int i4 = 0;
                                    for (o01 o01Var2 = ((oz) o01VarM).u; o01Var2 != null; o01Var2 = o01Var2.k) {
                                        if ((o01Var2.h & i2) != 0) {
                                            i4++;
                                            if (i4 == 1) {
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
                                    if (i4 != 1) {
                                        o01VarM = to1.M(f31Var2);
                                    }
                                }
                                i3 = i2;
                            }
                        }
                        o01Var = o01Var.j;
                        i3 = i3;
                    }
                }
                int i5 = i3;
                dr0VarQ = dr0VarQ.u();
                o01Var = (dr0VarQ == null || (o61Var2 = dr0VarQ.J) == null) ? null : (d32) o61Var2.f;
                i3 = i5;
            }
            e61Var = (e61) aa2Var2;
        }
        long jI0 = e61Var != null ? e61Var.I0(i, j) : 0L;
        long jD = x71.d(j, jI0);
        long jE = e(h(wr1Var.a(g(e(this.d == ua1.g ? x71.a(jD, 0.0f, 1) : x71.a(jD, 0.0f, 2))))));
        ms1 ms1Var = this.g;
        if (ms1Var.s) {
            ViewTreeObserver viewTreeObserver = ((b5) to1.R(ms1Var)).getViewTreeObserver();
            try {
                Method declaredMethod = b5.W0;
                if (declaredMethod == null) {
                    declaredMethod = viewTreeObserver.getClass().getDeclaredMethod("dispatchOnScrollChanged", null);
                    declaredMethod.setAccessible(true);
                    b5.W0 = declaredMethod;
                }
                declaredMethod.invoke(viewTreeObserver, null);
            } catch (Exception unused) {
            }
        }
        long jD2 = x71.d(jD, jE);
        e61 e61Var4 = (e61) this.f.f;
        if (e61Var4 == null || !e61Var4.s) {
            e61Var2 = null;
        } else {
            if (!e61Var4.f.s) {
                kk0.b("visitAncestors called on an unattached node");
            }
            o01 o01Var3 = e61Var4.f.j;
            dr0 dr0VarQ2 = to1.Q(e61Var4);
            loop3: while (true) {
                if (dr0VarQ2 == null) {
                    aa2Var = null;
                    break;
                }
                if ((((o01) dr0VarQ2.J.g).i & i2) != 0) {
                    while (o01Var3 != null) {
                        if ((o01Var3.h & i2) != 0) {
                            o01 o01VarM2 = o01Var3;
                            f31 f31Var3 = f31Var;
                            while (o01VarM2 != null) {
                                if (o01VarM2 instanceof aa2) {
                                    aa2 aa2Var3 = (aa2) o01VarM2;
                                    if (sm.d(e61Var4.p(), aa2Var3.p()) && e61.class == aa2Var3.getClass()) {
                                        aa2Var = aa2Var3;
                                        break loop3;
                                    }
                                }
                                if ((o01VarM2.h & i2) == 0 || !(o01VarM2 instanceof oz)) {
                                    o01VarM2 = to1.M(f31Var3);
                                } else {
                                    int i6 = 0;
                                    for (o01 o01Var4 = ((oz) o01VarM2).u; o01Var4 != null; o01Var4 = o01Var4.k) {
                                        if ((o01Var4.h & i2) != 0) {
                                            i6++;
                                            if (i6 == 1) {
                                                o01VarM2 = o01Var4;
                                            } else {
                                                if (f31Var3 == null) {
                                                    f31Var3 = new f31(new o01[16]);
                                                }
                                                if (o01VarM2 != null) {
                                                    f31Var3.b(o01VarM2);
                                                    o01VarM2 = null;
                                                }
                                                f31Var3.b(o01Var4);
                                            }
                                        }
                                    }
                                    if (i6 != 1) {
                                        o01VarM2 = to1.M(f31Var3);
                                    }
                                }
                            }
                        }
                        o01Var3 = o01Var3.j;
                        f31Var = null;
                    }
                }
                dr0VarQ2 = dr0VarQ2.u();
                o01Var3 = (dr0VarQ2 == null || (o61Var = dr0VarQ2.J) == null) ? null : (d32) o61Var.f;
                f31Var = null;
            }
            e61Var2 = (e61) aa2Var;
        }
        if (e61Var2 != null) {
            jG0 = e61Var2.G0(i, jE, jD2);
            j2 = jE;
        } else {
            j2 = jE;
            jG0 = 0;
        }
        return x71.e(x71.e(jI0, j2), jG0);
    }

    public final float d(float f) {
        return this.e ? f * (-1.0f) : f;
    }

    public final long e(long j) {
        return this.e ? x71.f(-1.0f, j) : j;
    }

    public final Object f(i31 i31Var, od0 od0Var, hv hvVar) {
        Object objD = this.a.d(i31Var, new k(this, od0Var, null, (byte) 11), hvVar);
        return objD == sw.f ? objD : nc2.a;
    }

    public final float g(long j) {
        return Float.intBitsToFloat((int) (this.d == ua1.g ? j >> 32 : j & 4294967295L));
    }

    public final long h(float f) {
        if (f == 0.0f) {
            return 0L;
        }
        if (this.d == ua1.g) {
            return (((long) Float.floatToRawIntBits(f)) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L);
        }
        return (((long) Float.floatToRawIntBits(f)) & 4294967295L) | (Float.floatToRawIntBits(0.0f) << 32);
    }

    public final float i(long j) {
        int i = (int) (4294967295L & j);
        int i2 = (int) (j >> 32);
        double dAtan2 = (float) Math.atan2(Math.abs(Float.intBitsToFloat(i)), Math.abs(Float.intBitsToFloat(i2)));
        ua1 ua1Var = this.d;
        if (dAtan2 >= 0.7853981633974483d) {
            if (ua1Var == ua1.f) {
                return Float.intBitsToFloat(i);
            }
            return 0.0f;
        }
        if (ua1Var == ua1.g) {
            return Float.intBitsToFloat(i2);
        }
        return 0.0f;
    }
}
