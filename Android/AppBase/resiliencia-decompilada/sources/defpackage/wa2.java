package defpackage;

import android.graphics.Bitmap;
import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.os.Build;
import android.view.View;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class wa2 {
    public static final l50 e;
    public static final l50 f;
    public static final l50 g;
    public static final j8 i;
    public static final StackTraceElement[] j;
    public static final v22 k;
    public static final se a = new se(0);
    public static final se b = new se(1);
    public static final uq c = new uq(-1571120048, false, new br());
    public static final uq d = new uq(-1455401925, false, new cr(0));
    public static final j8 h = new j8(1000);

    static {
        byte b2 = 1;
        e = new l50("UNDEFINED", b2);
        f = new l50("REUSABLE_CLAIMED", b2);
        g = new l50("NULL", b2);
        new j8(1007);
        i = new j8(1008);
        new j8(1002);
        j = new StackTraceElement[0];
        k = new v22((byte) 8);
    }

    public static final View A(o01 o01Var) {
        if (!o01Var.f.s) {
            kk0.b("Cannot get View because the Modifier node is not currently attached.");
        }
        return (View) gr0.a(to1.Q(o01Var));
    }

    public static final void B(gv gvVar, Object obj) {
        if (!(gvVar instanceof g10)) {
            gvVar.h(obj);
            return;
        }
        g10 g10Var = (g10) gvVar;
        kw kwVar = g10Var.i;
        hv hvVar = g10Var.j;
        Throwable thA = sn1.a(obj);
        Object zpVar = thA == null ? obj : new zp(thA, false);
        if (kwVar.W(hvVar.f())) {
            g10Var.k = zpVar;
            g10Var.h = 1;
            kwVar.V(hvVar.f(), g10Var);
            return;
        }
        p60 p60VarA = v72.a();
        if (p60VarA.h >= 4294967296L) {
            g10Var.k = zpVar;
            g10Var.h = 1;
            p60VarA.Z(g10Var);
            return;
        }
        p60VarA.a0(true);
        try {
            mn0 mn0Var = (mn0) hvVar.f().u(o3.V);
            if (mn0Var == null || mn0Var.b()) {
                Object obj2 = g10Var.l;
                iw iwVarF = hvVar.f();
                Object objP = sm.P(iwVarF, obj2);
                kc2 kc2VarX = objP != sm.l ? to1.X(hvVar, iwVarF, objP) : null;
                try {
                    hvVar.h(obj);
                    if (kc2VarX == null || kc2VarX.i0()) {
                        sm.G(iwVarF, objP);
                    }
                } catch (Throwable th) {
                    if (kc2VarX == null || kc2VarX.i0()) {
                        sm.G(iwVarF, objP);
                    }
                    throw th;
                }
            } else {
                g10Var.h(oa1.a(mn0Var.w()));
            }
            while (p60VarA.c0()) {
            }
        } catch (Throwable th2) {
            try {
                g10Var.k(th2);
            } finally {
                p60VarA.Y(true);
            }
        }
    }

    public static final Object C(iw iwVar, od0 od0Var) throws Throwable {
        p60 p60VarA;
        iw iwVarY;
        Thread threadCurrentThread = Thread.currentThread();
        hw hwVar = o3.F;
        kw kwVar = (kw) iwVar.u(hwVar);
        r50 r50Var = r50.f;
        if (kwVar == null) {
            p60VarA = v72.a();
            iwVarY = to1.y(r50Var, iwVar.q(p60VarA), true);
            uy uyVar = l10.a;
            if (iwVarY != uyVar && iwVarY.u(hwVar) == null) {
                iwVarY = iwVarY.q(uyVar);
            }
        } else {
            p60VarA = (p60) v72.a.get();
            iwVarY = to1.y(r50Var, iwVar, true);
            uy uyVar2 = l10.a;
            if (iwVarY != uyVar2 && iwVarY.u(hwVar) == null) {
                iwVarY = iwVarY.q(uyVar2);
            }
        }
        li liVar = new li(iwVarY, threadCurrentThread, p60VarA);
        liVar.h0(uw.f, liVar, od0Var);
        p60 p60Var = liVar.j;
        if (p60Var != null) {
            int i2 = p60.k;
            p60Var.a0(false);
        }
        while (!Thread.interrupted()) {
            try {
                long jB0 = p60Var != null ? p60Var.b0() : Long.MAX_VALUE;
                if (!(liVar.L() instanceof aj0)) {
                    if (p60Var != null) {
                        int i3 = p60.k;
                        p60Var.Y(false);
                    }
                    Object objQ = np0.Q(liVar.L());
                    zp zpVar = objQ instanceof zp ? (zp) objQ : null;
                    if (zpVar == null) {
                        return objQ;
                    }
                    throw zpVar.a;
                }
                LockSupport.parkNanos(liVar, jB0);
            } catch (Throwable th) {
                if (p60Var != null) {
                    int i4 = p60.k;
                    p60Var.Y(false);
                }
                throw th;
            }
        }
        InterruptedException interruptedException = new InterruptedException();
        liVar.s(interruptedException);
        throw interruptedException;
    }

    public static void D(Object obj, String str) {
        ClassCastException classCastException = new ClassCastException(hz1.m(obj == null ? "null" : obj.getClass().getName(), " cannot be cast to ", str));
        sm.H(classCastException, wa2.class.getName());
        throw classCastException;
    }

    public static final BlendMode E(int i2) {
        if (i2 == 0) {
            return BlendMode.CLEAR;
        }
        if (i2 == 1) {
            return BlendMode.SRC;
        }
        if (i2 == 2) {
            return BlendMode.DST;
        }
        if (i2 == 3) {
            return BlendMode.SRC_OVER;
        }
        if (i2 == 4) {
            return BlendMode.DST_OVER;
        }
        if (i2 == 5) {
            return BlendMode.SRC_IN;
        }
        if (i2 == 6) {
            return BlendMode.DST_IN;
        }
        if (i2 == 7) {
            return BlendMode.SRC_OUT;
        }
        if (i2 == 8) {
            return BlendMode.DST_OUT;
        }
        if (i2 == 9) {
            return BlendMode.SRC_ATOP;
        }
        if (i2 == 10) {
            return BlendMode.DST_ATOP;
        }
        if (i2 == 11) {
            return BlendMode.XOR;
        }
        if (i2 == 12) {
            return BlendMode.PLUS;
        }
        if (i2 == 13) {
            return BlendMode.MODULATE;
        }
        if (i2 == 14) {
            return BlendMode.SCREEN;
        }
        if (i2 == 15) {
            return BlendMode.OVERLAY;
        }
        if (i2 == 16) {
            return BlendMode.DARKEN;
        }
        if (i2 == 17) {
            return BlendMode.LIGHTEN;
        }
        if (i2 == 18) {
            return BlendMode.COLOR_DODGE;
        }
        if (i2 == 19) {
            return BlendMode.COLOR_BURN;
        }
        if (i2 == 20) {
            return BlendMode.HARD_LIGHT;
        }
        if (i2 == 21) {
            return BlendMode.SOFT_LIGHT;
        }
        if (i2 == 22) {
            return BlendMode.DIFFERENCE;
        }
        if (i2 == 23) {
            return BlendMode.EXCLUSION;
        }
        if (i2 == 24) {
            return BlendMode.MULTIPLY;
        }
        if (i2 == 25) {
            return BlendMode.HUE;
        }
        if (i2 == 26) {
            return BlendMode.SATURATION;
        }
        if (i2 == 27) {
            return BlendMode.COLOR;
        }
        return i2 == 28 ? BlendMode.LUMINOSITY : BlendMode.SRC_OVER;
    }

    public static final PorterDuff.Mode F(int i2) {
        if (i2 == 0) {
            return PorterDuff.Mode.CLEAR;
        }
        if (i2 == 1) {
            return PorterDuff.Mode.SRC;
        }
        if (i2 == 2) {
            return PorterDuff.Mode.DST;
        }
        if (i2 == 3) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (i2 == 4) {
            return PorterDuff.Mode.DST_OVER;
        }
        if (i2 == 5) {
            return PorterDuff.Mode.SRC_IN;
        }
        if (i2 == 6) {
            return PorterDuff.Mode.DST_IN;
        }
        if (i2 == 7) {
            return PorterDuff.Mode.SRC_OUT;
        }
        if (i2 == 8) {
            return PorterDuff.Mode.DST_OUT;
        }
        if (i2 == 9) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        if (i2 == 10) {
            return PorterDuff.Mode.DST_ATOP;
        }
        if (i2 == 11) {
            return PorterDuff.Mode.XOR;
        }
        if (i2 == 12) {
            return PorterDuff.Mode.ADD;
        }
        if (i2 == 14) {
            return PorterDuff.Mode.SCREEN;
        }
        if (i2 == 15) {
            return PorterDuff.Mode.OVERLAY;
        }
        if (i2 == 16) {
            return PorterDuff.Mode.DARKEN;
        }
        if (i2 == 17) {
            return PorterDuff.Mode.LIGHTEN;
        }
        return i2 == 13 ? PorterDuff.Mode.MULTIPLY : PorterDuff.Mode.SRC_OVER;
    }

    public static final long G(long j2) {
        return (((long) Float.floatToRawIntBits((int) (j2 & 4294967295L))) & 4294967295L) | (Float.floatToRawIntBits((int) (j2 >> 32)) << 32);
    }

    public static String H(int i2) {
        if (i2 == -1) {
            return "Unspecified";
        }
        if (i2 == 0) {
            return "None";
        }
        if (i2 == 1) {
            return "Characters";
        }
        if (i2 == 2) {
            return "Words";
        }
        return i2 == 3 ? "Sentences" : "Invalid";
    }

    public static final String I(float f2) {
        if (Float.isNaN(f2)) {
            return "NaN";
        }
        if (Float.isInfinite(f2)) {
            return f2 < 0.0f ? "-Infinity" : "Infinity";
        }
        int iMax = Math.max(1, 0);
        float fPow = (float) Math.pow(10.0d, iMax);
        float f3 = f2 * fPow;
        int i2 = (int) f3;
        if (f3 - i2 >= 0.5f) {
            i2++;
        }
        float f4 = i2 / fPow;
        return iMax > 0 ? String.valueOf(f4) : String.valueOf((int) f4);
    }

    public static p01 J(p01 p01Var, yr1 yr1Var) {
        return p01Var.c(tm0.l(m01.a, ug0.c)).c(new zr1(null, null, yr1Var.d, ua1.f, yr1Var, true, true)).c(new os1(yr1Var));
    }

    public static final void a(a81 a81Var, p3 p3Var, uq uqVar, he0 he0Var, int i2) {
        int i3;
        he0Var.X(-1090171650);
        if ((i2 & 6) == 0) {
            i3 = ((i2 & 8) == 0 ? he0Var.f(a81Var) : he0Var.h(a81Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= he0Var.f(p3Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= he0Var.h(uqVar) ? 256 : 128;
        }
        boolean z = true;
        if (he0Var.O(i3 & 1, (i3 & 147) != 146)) {
            boolean z2 = (i3 & 112) == 32;
            if ((i3 & 14) != 4 && ((i3 & 8) == 0 || !he0Var.f(a81Var))) {
                z = false;
            }
            boolean z3 = z2 | z;
            Object objL = he0Var.L();
            if (z3 || objL == fs.a) {
                objL = new sf0(p3Var, a81Var);
                he0Var.g0(objL);
            }
            r8.a((sf0) objL, null, new hi1(false, gt1.f, false, 0), uqVar, he0Var, ((i3 << 3) & 7168) | 384, 2);
        } else {
            he0Var.R();
        }
        el1 el1VarR = he0Var.r();
        if (el1VarR != null) {
            el1VarR.d = new x8((Object) a81Var, (Object) p3Var, (wd0) uqVar, i2, (byte) 0);
        }
    }

    public static final void b(final a81 a81Var, final boolean z, final gn1 gn1Var, final boolean z2, long j2, final float f2, final p01 p01Var, he0 he0Var, final int i2) {
        int i3;
        final long j3;
        int i4;
        long j4;
        final boolean z3;
        he0Var.X(-466280168);
        if ((i2 & 6) == 0) {
            i3 = ((i2 & 8) == 0 ? he0Var.f(a81Var) : he0Var.h(a81Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= he0Var.g(z) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= he0Var.d(gn1Var.ordinal()) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= he0Var.g(z2) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= 8192;
        }
        if ((1572864 & i2) == 0) {
            i3 |= he0Var.f(p01Var) ? 1048576 : 524288;
        }
        if (he0Var.O(i3 & 1, (533651 & i3) != 533650)) {
            he0Var.T();
            if ((i2 & 1) == 0 || he0Var.y()) {
                i4 = i3 & (-57345);
                j4 = 9205357640488583168L;
            } else {
                he0Var.R();
                i4 = i3 & (-57345);
                j4 = j2;
            }
            he0Var.q();
            gn1 gn1Var2 = gn1.g;
            gn1 gn1Var3 = gn1.f;
            if (z) {
                av1 av1Var = lu1.a;
                z3 = (gn1Var == gn1Var3 && !z2) || (gn1Var == gn1Var2 && z2);
            } else {
                av1 av1Var2 = lu1.a;
                z3 = (gn1Var != gn1Var3 || z2) && !(gn1Var == gn1Var2 && z2);
            }
            mh mhVar = z3 ? yi.b : yi.a;
            int i5 = i4 & 14;
            boolean zG = (i5 == 4 || ((i4 & 8) != 0 && he0Var.h(a81Var))) | ((i4 & 112) == 32) | he0Var.g(z3);
            Object objL = he0Var.L();
            if (zG || objL == fs.a) {
                objL = new kd0() { // from class: z8
                    @Override // defpackage.kd0
                    public final Object k(Object obj) {
                        bv1 bv1Var = (bv1) obj;
                        long jA = a81Var.a();
                        bv1Var.a(lu1.a, new ku1(z ? rf0.g : rf0.h, jA, z3 ? ju1.f : ju1.h, (9223372034707292159L & jA) != 9205357640488583168L));
                        return nc2.a;
                    }
                };
                he0Var.g0(objL);
            }
            final p01 p01VarA = qu1.a(p01Var, (kd0) objL);
            final ye2 ye2Var = (ye2) he0Var.j(xs.t);
            long j5 = j4;
            mh mhVar2 = mhVar;
            j3 = j5;
            a(a81Var, mhVar2, tm0.R(1365123137, new od0() { // from class: a9
                @Override // defpackage.od0
                public final Object g(Object obj, Object obj2) {
                    he0 he0Var2 = (he0) obj;
                    int iIntValue = ((Integer) obj2).intValue();
                    if (he0Var2.O(iIntValue & 1, (iIntValue & 3) != 2)) {
                        sc scVarA = xs.t.a(ye2Var);
                        final long j6 = j3;
                        final boolean z4 = z3;
                        final p01 p01Var2 = p01VarA;
                        final a81 a81Var2 = a81Var;
                        wi2.a(scVarA, tm0.R(1260045569, new od0() { // from class: c9
                            @Override // defpackage.od0
                            public final Object g(Object obj3, Object obj4) {
                                he0 he0Var3 = (he0) obj3;
                                int iIntValue2 = ((Integer) obj4).intValue();
                                final byte b2 = 1;
                                final byte b3 = 0;
                                if (he0Var3.O(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                                    long j7 = j6;
                                    boolean z5 = z4;
                                    p01 p01Var3 = p01Var2;
                                    final a81 a81Var3 = a81Var2;
                                    wg wgVar = fs.a;
                                    if (j7 != 9205357640488583168L) {
                                        he0Var3.W(3458246);
                                        se seVar = z5 ? wa2.b : wa2.a;
                                        p01 p01VarD = jx1.d(p01Var3, Float.intBitsToFloat((int) (j7 >> 32)), Float.intBitsToFloat((int) (j7 & 4294967295L)), 0.0f, 0.0f, 12);
                                        hp1 hp1VarA = gp1.a(seVar, o3.p, he0Var3, 0);
                                        int iHashCode = Long.hashCode(he0Var3.T);
                                        xe1 xe1VarL = he0Var3.l();
                                        p01 p01VarI = to1.I(he0Var3, p01VarD);
                                        zr.d.getClass();
                                        ws wsVar = yr.b;
                                        he0Var3.Z();
                                        if (he0Var3.S) {
                                            he0Var3.k(wsVar);
                                        } else {
                                            he0Var3.j0();
                                        }
                                        dw1.z(yr.e, he0Var3, hp1VarA);
                                        dw1.z(yr.d, he0Var3, xe1VarL);
                                        dw1.p(he0Var3, Integer.valueOf(iHashCode), yr.f);
                                        dw1.w(he0Var3, yr.g);
                                        dw1.z(yr.c, he0Var3, p01VarI);
                                        boolean zH = he0Var3.h(a81Var3);
                                        Object objL2 = he0Var3.L();
                                        if (zH || objL2 == wgVar) {
                                            objL2 = new zc0() { // from class: d9
                                                @Override // defpackage.zc0
                                                public final Object a() {
                                                    byte b4 = b3;
                                                    a81 a81Var4 = a81Var3;
                                                    switch (b4) {
                                                        case 0:
                                                            return Boolean.valueOf((9223372034707292159L & a81Var4.a()) != 9205357640488583168L);
                                                        default:
                                                            return Boolean.valueOf((9223372034707292159L & a81Var4.a()) != 9205357640488583168L);
                                                    }
                                                }
                                            };
                                            he0Var3.g0(objL2);
                                        }
                                        wa2.c(m01.a, (zc0) objL2, z5, he0Var3, 6);
                                        he0Var3.p(true);
                                        he0Var3.p(false);
                                    } else {
                                        he0Var3.W(4389176);
                                        boolean zH2 = he0Var3.h(a81Var3);
                                        Object objL3 = he0Var3.L();
                                        if (zH2 || objL3 == wgVar) {
                                            objL3 = new zc0() { // from class: d9
                                                @Override // defpackage.zc0
                                                public final Object a() {
                                                    byte b4 = b2;
                                                    a81 a81Var4 = a81Var3;
                                                    switch (b4) {
                                                        case 0:
                                                            return Boolean.valueOf((9223372034707292159L & a81Var4.a()) != 9205357640488583168L);
                                                        default:
                                                            return Boolean.valueOf((9223372034707292159L & a81Var4.a()) != 9205357640488583168L);
                                                    }
                                                }
                                            };
                                            he0Var3.g0(objL3);
                                        }
                                        wa2.c(p01Var3, (zc0) objL3, z5, he0Var3, 0);
                                        he0Var3.p(false);
                                    }
                                } else {
                                    he0Var3.R();
                                }
                                return nc2.a;
                            }
                        }, he0Var2), he0Var2, 56);
                    } else {
                        he0Var2.R();
                    }
                    return nc2.a;
                }
            }, he0Var), he0Var, i5 | 384);
        } else {
            he0Var.R();
            j3 = j2;
        }
        el1 el1VarR = he0Var.r();
        if (el1VarR != null) {
            final long j6 = j3;
            el1VarR.d = new od0() { // from class: b9
                @Override // defpackage.od0
                public final Object g(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    wa2.b(a81Var, z, gn1Var, z2, j6, f2, p01Var, (he0) obj, ib1.v(i2 | 1));
                    return nc2.a;
                }
            };
        }
    }

    public static final void c(final p01 p01Var, final zc0 zc0Var, final boolean z, he0 he0Var, final int i2) {
        int i3;
        he0Var.X(2111672474);
        if ((i2 & 6) == 0) {
            i3 = (he0Var.f(p01Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        int i4 = i3 | (he0Var.h(zc0Var) ? 32 : 16) | (he0Var.g(z) ? 256 : 128);
        if (he0Var.O(i4 & 1, (i4 & 147) != 146)) {
            av1 av1Var = lu1.a;
            qa1.b(he0Var, to1.t(jx1.f(p01Var, 25.0f), new pd0() { // from class: f9
                @Override // defpackage.pd0
                public final Object d(Object obj, Object obj2, Object obj3) {
                    p01 p01Var2 = (p01) obj;
                    he0 he0Var2 = (he0) obj2;
                    ((Integer) obj3).getClass();
                    he0Var2.W(-196777734);
                    final long j2 = ((e72) he0Var2.j(f72.a)).a;
                    boolean zE = he0Var2.e(j2);
                    final zc0 zc0Var2 = zc0Var;
                    boolean zF = zE | he0Var2.f(zc0Var2);
                    final boolean z2 = z;
                    boolean zG = zF | he0Var2.g(z2);
                    Object objL = he0Var2.L();
                    if (zG || objL == fs.a) {
                        objL = new kd0() { // from class: g9
                            @Override // defpackage.kd0
                            public final Object k(Object obj4) {
                                hl hlVar = (hl) obj4;
                                final d7 d7VarH = wa2.h(hlVar, Float.intBitsToFloat((int) (hlVar.f.d() >> 32)) / 2.0f);
                                final ii iiVar = new ii(5, j2);
                                final zc0 zc0Var3 = zc0Var2;
                                final boolean z3 = z2;
                                return hlVar.a(new kd0() { // from class: y8
                                    @Override // defpackage.kd0
                                    public final Object k(Object obj5) {
                                        fr0 fr0Var = (fr0) obj5;
                                        fr0Var.a();
                                        hm hmVar = fr0Var.f;
                                        boolean zBooleanValue = ((Boolean) zc0Var3.a()).booleanValue();
                                        nc2 nc2Var = nc2.a;
                                        if (!zBooleanValue) {
                                            return nc2Var;
                                        }
                                        boolean z4 = z3;
                                        d7 d7Var = d7VarH;
                                        ii iiVar2 = iiVar;
                                        if (!z4) {
                                            w30.K(fr0Var, d7Var, iiVar2);
                                            return nc2Var;
                                        }
                                        long jV = hmVar.V();
                                        ke keVar = hmVar.g;
                                        long jQ = keVar.q();
                                        keVar.h().l();
                                        try {
                                            ((p1) keVar.g).z(-1.0f, 1.0f, jV);
                                            w30.K(fr0Var, d7Var, iiVar2);
                                            return nc2Var;
                                        } finally {
                                            hz1.u(keVar, jQ);
                                        }
                                    }
                                });
                            }
                        };
                        he0Var2.g0(objL);
                    }
                    p01 p01VarM = yi.m(p01Var2, (kd0) objL);
                    he0Var2.p(false);
                    return p01VarM;
                }
            }));
        } else {
            he0Var.R();
        }
        el1 el1VarR = he0Var.r();
        if (el1VarR != null) {
            el1VarR.d = new od0() { // from class: e9
                @Override // defpackage.od0
                public final Object g(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iV = ib1.v(i2 | 1);
                    wa2.c(p01Var, zc0Var, z, (he0) obj, iV);
                    return nc2.a;
                }
            };
        }
    }

    public static final void d(bt0 bt0Var, Object obj, int i2, Object obj2, he0 he0Var, int i3) {
        he0Var.X(1439843069);
        int i4 = (he0Var.f(bt0Var) ? 4 : 2) | i3 | (he0Var.f(obj) ? 32 : 16) | (he0Var.d(i2) ? 256 : 128) | (he0Var.f(obj2) ? 2048 : 1024);
        if (he0Var.O(i4 & 1, (i4 & 1171) != 1170)) {
            ((yp1) obj).b(obj2, tm0.R(980966366, new hs0(i2, bt0Var, obj2), he0Var), he0Var, 48);
        } else {
            he0Var.R();
        }
        el1 el1VarR = he0Var.r();
        if (el1VarR != null) {
            el1VarR.d = new x8(bt0Var, obj, i2, obj2, i3);
        }
    }

    public static Map e(Object obj) {
        if ((obj instanceof cp0) && !(obj instanceof dp0)) {
            D(obj, "kotlin.collections.MutableMap");
            throw null;
        }
        try {
            return (Map) obj;
        } catch (ClassCastException e2) {
            sm.H(e2, wa2.class.getName());
            throw e2;
        }
    }

    public static void f(int i2, Object obj) {
        if (obj == null || v(i2, obj)) {
            return;
        }
        D(obj, "kotlin.jvm.functions.Function" + i2);
        throw null;
    }

    public static final long g(long j2, j40 j40Var) {
        long j3;
        int iOrdinal = j40Var.ordinal();
        if (iOrdinal == 2) {
            j3 = 1;
        } else if (iOrdinal == 3) {
            j3 = 1000;
        } else if (iOrdinal == 4) {
            j3 = 60000;
        } else if (iOrdinal == 5) {
            j3 = 3600000;
        } else {
            if (iOrdinal != 6) {
                dk.h(j40Var, "Wrong unit for millisMultiplier: ");
                return 0L;
            }
            j3 = 86400000;
        }
        if (j2 == 0) {
            return 0L;
        }
        if (j2 == 1) {
            if (j3 <= 4611686018427387903L) {
                return j3;
            }
        } else if (j3 != 1) {
            int iNumberOfLeadingZeros = (128 - Long.numberOfLeadingZeros(j2)) - Long.numberOfLeadingZeros(j3);
            if (iNumberOfLeadingZeros < 63) {
                return j2 * j3;
            }
            if (iNumberOfLeadingZeros <= 63) {
                long j4 = j2 * j3;
                if (j4 <= 4611686018427387903L) {
                    return j4;
                }
            }
        } else if (j2 <= 4611686018427387903L) {
            return j2;
        }
        return 4611686018427387903L;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0029  */
    public static final d7 h(hl hlVar, float f2) {
        int iCeil = ((int) Math.ceil(f2)) * 2;
        d7 d7VarD = yi.S;
        f4 f4Var = yi.T;
        hm hmVar = yi.U;
        if (d7VarD == null || f4Var == null) {
            d7VarD = p5.d(iCeil, iCeil, 1);
            yi.S = d7VarD;
            Canvas canvas = g4.a;
            f4Var = new f4();
            f4Var.a = new Canvas(sm.e(d7VarD));
            yi.T = f4Var;
        } else {
            Bitmap bitmap = d7VarD.a;
            if (iCeil > bitmap.getWidth() || iCeil > bitmap.getHeight()) {
                d7VarD = p5.d(iCeil, iCeil, 1);
                yi.S = d7VarD;
                Canvas canvas2 = g4.a;
                f4Var = new f4();
                f4Var.a = new Canvas(sm.e(d7VarD));
                yi.T = f4Var;
            }
        }
        d7 d7Var = d7VarD;
        f4 f4Var2 = f4Var;
        if (hmVar == null) {
            hmVar = new hm();
            yi.U = hmVar;
        }
        hm hmVar2 = hmVar;
        gm gmVar = hmVar2.f;
        mq0 layoutDirection = hlVar.f.getLayoutDirection();
        Bitmap bitmap2 = d7Var.a;
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(bitmap2.getWidth())) << 32) | (((long) Float.floatToRawIntBits(bitmap2.getHeight())) & 4294967295L);
        yz yzVar = gmVar.a;
        mq0 mq0Var = gmVar.b;
        fm fmVar = gmVar.c;
        long j2 = gmVar.d;
        gmVar.a = hlVar;
        gmVar.b = layoutDirection;
        gmVar.c = f4Var2;
        gmVar.d = jFloatToRawIntBits;
        f4Var2.l();
        w30.E(hmVar2, vo.b, hmVar2.d(), 58);
        w30.E(hmVar2, to1.c(4278190080L), (((long) Float.floatToRawIntBits(f2)) << 32) | (((long) Float.floatToRawIntBits(f2)) & 4294967295L), 120);
        w30.b0(hmVar2, to1.c(4278190080L), f2, (((long) Float.floatToRawIntBits(f2)) << 32) | (((long) Float.floatToRawIntBits(f2)) & 4294967295L), 120);
        f4Var2.i();
        gmVar.a = yzVar;
        gmVar.b = mq0Var;
        gmVar.c = fmVar;
        gmVar.d = j2;
        return d7Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object i(ts tsVar, ak1 ak1Var) {
        if (!((o01) tsVar).f.s) {
            kk0.b("Cannot read CompositionLocal because the Modifier node is not currently attached.");
        }
        xe1 xe1Var = (xe1) to1.Q(tsVar).F;
        xe1Var.getClass();
        return p5.T(xe1Var, ak1Var);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0060  */
    /* JADX WARN: Code duplicated, block: B:27:0x0061  */
    /* JADX WARN: Code duplicated, block: B:30:0x006d A[Catch: all -> 0x0035, TRY_LEAVE, TryCatch #0 {all -> 0x0035, blocks: (B:13:0x002f, B:24:0x0050, B:28:0x0065, B:30:0x006d, B:20:0x0045, B:23:0x004c), top: B:47:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x0082 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:34:0x0084  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x007f, code lost:
    
        if (r1.n(r10, r0) == r5) goto L32;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0, types: [oj1] */
    /* JADX WARN: Type inference failed for: r8v1, types: [um] */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v2, types: [um] */
    /* JADX WARN: Type inference failed for: r8v3, types: [um] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x007f -> B:14:0x0032). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object j(defpackage.s80 r7, defpackage.oj1 r8, boolean r9, defpackage.hv r10) {
        /*
            boolean r0 = r10 instanceof defpackage.t80
            if (r0 == 0) goto L13
            r0 = r10
            t80 r0 = (defpackage.t80) r0
            int r1 = r0.n
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.n = r1
            goto L18
        L13:
            t80 r0 = new t80
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.m
            int r1 = r0.n
            r2 = 0
            r3 = 2
            r4 = 1
            sw r5 = defpackage.sw.f
            if (r1 == 0) goto L49
            if (r1 == r4) goto L3d
            if (r1 != r3) goto L37
            boolean r9 = r0.l
            hk r7 = r0.k
            um r8 = r0.j
            s80 r1 = r0.i
            defpackage.oa1.s(r10)     // Catch: java.lang.Throwable -> L35
        L32:
            r10 = r7
            r7 = r1
            goto L50
        L35:
            r7 = move-exception
            goto L8a
        L37:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.dk.t(r7)
            return r2
        L3d:
            boolean r9 = r0.l
            hk r7 = r0.k
            um r8 = r0.j
            s80 r1 = r0.i
            defpackage.oa1.s(r10)     // Catch: java.lang.Throwable -> L35
            goto L65
        L49:
            defpackage.oa1.s(r10)
            hk r10 = r8.iterator()     // Catch: java.lang.Throwable -> L35
        L50:
            r0.i = r7     // Catch: java.lang.Throwable -> L35
            r0.j = r8     // Catch: java.lang.Throwable -> L35
            r0.k = r10     // Catch: java.lang.Throwable -> L35
            r0.l = r9     // Catch: java.lang.Throwable -> L35
            r0.n = r4     // Catch: java.lang.Throwable -> L35
            java.lang.Object r1 = r10.b(r0)     // Catch: java.lang.Throwable -> L35
            if (r1 != r5) goto L61
            goto L81
        L61:
            r6 = r1
            r1 = r7
            r7 = r10
            r10 = r6
        L65:
            java.lang.Boolean r10 = (java.lang.Boolean) r10     // Catch: java.lang.Throwable -> L35
            boolean r10 = r10.booleanValue()     // Catch: java.lang.Throwable -> L35
            if (r10 == 0) goto L82
            java.lang.Object r10 = r7.c()     // Catch: java.lang.Throwable -> L35
            r0.i = r1     // Catch: java.lang.Throwable -> L35
            r0.j = r8     // Catch: java.lang.Throwable -> L35
            r0.k = r7     // Catch: java.lang.Throwable -> L35
            r0.l = r9     // Catch: java.lang.Throwable -> L35
            r0.n = r3     // Catch: java.lang.Throwable -> L35
            java.lang.Object r10 = r1.n(r10, r0)     // Catch: java.lang.Throwable -> L35
            if (r10 != r5) goto L32
        L81:
            return r5
        L82:
            if (r9 == 0) goto L87
            r8.d(r2)
        L87:
            nc2 r7 = defpackage.nc2.a
            return r7
        L8a:
            throw r7     // Catch: java.lang.Throwable -> L8b
        L8b:
            r10 = move-exception
            if (r9 == 0) goto La4
            boolean r9 = r7 instanceof java.util.concurrent.CancellationException
            if (r9 == 0) goto L95
            r2 = r7
            java.util.concurrent.CancellationException r2 = (java.util.concurrent.CancellationException) r2
        L95:
            if (r2 != 0) goto La1
            java.util.concurrent.CancellationException r2 = new java.util.concurrent.CancellationException
            java.lang.String r9 = "Channel was consumed, consumer had failed"
            r2.<init>(r9)
            r2.initCause(r7)
        La1:
            r8.d(r2)
        La4:
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wa2.j(s80, oj1, boolean, hv):java.lang.Object");
    }

    public static final boolean k(long j2, long j3) {
        return j2 == j3;
    }

    public static final int l(int i2, List list) {
        int i3;
        byte b2;
        int i4 = ((oc1) oo.m0(list)).c;
        if (i2 > ((oc1) oo.m0(list)).c) {
            lk0.a("Index " + i2 + " should be less or equal than last line's end " + i4);
        }
        int size = list.size() - 1;
        int i5 = 0;
        while (true) {
            if (i5 > size) {
                i3 = -(i5 + 1);
                break;
            }
            i3 = (i5 + size) >>> 1;
            oc1 oc1Var = (oc1) list.get(i3);
            if (oc1Var.b > i2) {
                b2 = 1;
            } else {
                b2 = oc1Var.c <= i2 ? (byte) -1 : (byte) 0;
            }
            if (b2 >= 0) {
                if (b2 <= 0) {
                    break;
                }
                size = i3 - 1;
            } else {
                i5 = i3 + 1;
            }
        }
        if (i3 >= 0 && i3 < list.size()) {
            return i3;
        }
        StringBuilder sbQ = hz1.q(i3, "Found paragraph index ", " should be in range [0, ");
        sbQ.append(list.size());
        sbQ.append(").\nDebug info: index=");
        sbQ.append(i2);
        sbQ.append(", paragraphs=[");
        sbQ.append(cw0.a(list, null, new au0((byte) 5), 31));
        sbQ.append(']');
        lk0.a(sbQ.toString());
        return i3;
    }

    public static final int m(int i2, List list) {
        byte b2;
        int size = list.size() - 1;
        int i3 = 0;
        while (i3 <= size) {
            int i4 = (i3 + size) >>> 1;
            oc1 oc1Var = (oc1) list.get(i4);
            if (oc1Var.d > i2) {
                b2 = 1;
            } else {
                b2 = oc1Var.e <= i2 ? (byte) -1 : (byte) 0;
            }
            if (b2 < 0) {
                i3 = i4 + 1;
            } else {
                if (b2 <= 0) {
                    return i4;
                }
                size = i4 - 1;
            }
        }
        return -(i3 + 1);
    }

    public static final int n(ArrayList arrayList, float f2) {
        byte b2;
        if (f2 <= 0.0f) {
            return 0;
        }
        if (f2 >= ((oc1) oo.m0(arrayList)).g) {
            return arrayList.size() - 1;
        }
        int size = arrayList.size() - 1;
        int i2 = 0;
        while (i2 <= size) {
            int i3 = (i2 + size) >>> 1;
            oc1 oc1Var = (oc1) arrayList.get(i3);
            if (oc1Var.f > f2) {
                b2 = 1;
            } else {
                b2 = oc1Var.g <= f2 ? (byte) -1 : (byte) 0;
            }
            if (b2 < 0) {
                i2 = i3 + 1;
            } else {
                if (b2 <= 0) {
                    return i3;
                }
                size = i3 - 1;
            }
        }
        return -(i2 + 1);
    }

    public static final void o(ArrayList arrayList, long j2, kd0 kd0Var) {
        int size = arrayList.size();
        for (int iL = l(d72.f(j2), arrayList); iL < size; iL++) {
            oc1 oc1Var = (oc1) arrayList.get(iL);
            if (oc1Var.b >= d72.e(j2)) {
                return;
            }
            if (oc1Var.b != oc1Var.c) {
                kd0Var.k(oc1Var);
            }
        }
    }

    public static final p01 p(o90 o90Var) {
        return new p90(o90Var);
    }

    public static int q(ci ciVar, a4 a4Var) {
        ciVar.getClass();
        return a4Var != null ? 15 : 255;
    }

    public static final Object r(xy0 xy0Var) {
        Object objJ = xy0Var.j();
        qq0 qq0Var = objJ instanceof qq0 ? (qq0) objJ : null;
        if (qq0Var != null) {
            return qq0Var.t;
        }
        return null;
    }

    public static final qx0 s(qx0 qx0Var) {
        dr0 dr0Var = qx0Var.t.t;
        while (true) {
            dr0 dr0VarU = dr0Var.u();
            dr0 dr0Var2 = null;
            if ((dr0VarU != null ? dr0VarU.m : null) == null) {
                qx0 qx0VarP0 = ((s61) dr0Var.J.e).P0();
                qx0VarP0.getClass();
                return qx0VarP0;
            }
            dr0 dr0VarU2 = dr0Var.u();
            if (dr0VarU2 != null) {
                dr0Var2 = dr0VarU2.m;
            }
            dr0Var2.getClass();
            dr0 dr0VarU3 = dr0Var.u();
            dr0VarU3.getClass();
            dr0Var = dr0VarU3.m;
            dr0Var.getClass();
        }
    }

    public static final void t(iw iwVar, Throwable th) throws IllegalAccessException, InvocationTargetException {
        Throwable runtimeException;
        Iterator it = mw.a.iterator();
        while (it.hasNext()) {
            try {
                ((lw) it.next()).v(iwVar, th);
            } catch (Throwable th2) {
                if (th == th2) {
                    runtimeException = th;
                } else {
                    runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                    d91.i(runtimeException, th);
                }
                Thread threadCurrentThread = Thread.currentThread();
                threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, runtimeException);
            }
        }
        try {
            d91.i(th, new m00(iwVar));
        } catch (Throwable unused) {
        }
        Thread threadCurrentThread2 = Thread.currentThread();
        threadCurrentThread2.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread2, th);
    }

    public static boolean u(int i2) {
        return (i2 & 32768) != 0;
    }

    public static boolean v(int i2, Object obj) {
        int iC;
        if (obj instanceof wd0) {
            if (obj instanceof yd0) {
                iC = ((yd0) obj).c();
            } else if (obj instanceof zc0) {
                iC = 0;
            } else if (obj instanceof kd0) {
                iC = 1;
            } else if (obj instanceof od0) {
                iC = 2;
            } else if (obj instanceof pd0) {
                iC = 3;
            } else if (obj instanceof qd0) {
                iC = 4;
            } else if (obj instanceof rd0) {
                iC = 5;
            } else if (obj instanceof sd0) {
                iC = 6;
            } else if (obj instanceof td0) {
                iC = 7;
            } else if (obj instanceof ud0) {
                iC = 8;
            } else if (obj instanceof vd0) {
                iC = 9;
            } else if (obj instanceof ad0) {
                iC = 10;
            } else if (obj instanceof bd0) {
                iC = 11;
            } else if (obj instanceof dd0) {
                iC = 13;
            } else if (obj instanceof ed0) {
                iC = 14;
            } else if (obj instanceof fd0) {
                iC = 15;
            } else if (obj instanceof gd0) {
                iC = 16;
            } else if (obj instanceof hd0) {
                iC = 17;
            } else if (obj instanceof id0) {
                iC = 18;
            } else if (obj instanceof jd0) {
                iC = 19;
            } else if (obj instanceof ld0) {
                iC = 20;
            } else {
                iC = obj instanceof md0 ? 21 : -1;
            }
            if (iC == i2) {
                return true;
            }
        }
        return false;
    }

    public static boolean w(int i2) {
        if (i2 == 15 || i2 == 255) {
            return true;
        }
        if (i2 == 32768) {
            return Build.VERSION.SDK_INT >= 30;
        }
        if (i2 != 32783) {
            return i2 == 33023 || i2 == 0;
        }
        int i3 = Build.VERSION.SDK_INT;
        return i3 < 28 || i3 > 29;
    }

    public static final p01 x(p01 p01Var, String str) {
        return p01Var.c(new pq0(str));
    }

    public static int y(int i2, int i3, int i4) throws IOException {
        if ((i3 & 8) != 0) {
            i2--;
        }
        if (i4 <= i2) {
            return i2 - i4;
        }
        dk.v(hz1.i(i4, i2, "PROTOCOL_ERROR padding ", " > remaining length "));
        return 0;
    }

    public static String z(X509Certificate x509Certificate) throws NoSuchAlgorithmException {
        StringBuilder sb = new StringBuilder("sha256/");
        el elVar = el.i;
        byte[] encoded = x509Certificate.getPublicKey().getEncoded();
        encoded.getClass();
        int length = encoded.length;
        qk.q(encoded.length, 0L, length);
        d91.p(length, encoded.length);
        int i2 = 0;
        byte[] bArrCopyOfRange = Arrays.copyOfRange(encoded, 0, length);
        bArrCopyOfRange.getClass();
        el elVar2 = new el(bArrCopyOfRange);
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        messageDigest.update(bArrCopyOfRange, 0, elVar2.a());
        byte[] bArrDigest = messageDigest.digest();
        bArrDigest.getClass();
        new el(bArrDigest);
        byte[] bArr = a.a;
        bArr.getClass();
        byte[] bArr2 = new byte[((bArrDigest.length + 2) / 3) * 4];
        int length2 = bArrDigest.length - (bArrDigest.length % 3);
        int i3 = 0;
        while (i2 < length2) {
            byte b2 = bArrDigest[i2];
            int i4 = i2 + 2;
            byte b3 = bArrDigest[i2 + 1];
            i2 += 3;
            byte b4 = bArrDigest[i4];
            bArr2[i3] = bArr[(b2 & 255) >> 2];
            bArr2[i3 + 1] = bArr[((b2 & 3) << 4) | ((b3 & 255) >> 4)];
            int i5 = i3 + 3;
            bArr2[i3 + 2] = bArr[((b3 & 15) << 2) | ((b4 & 255) >> 6)];
            i3 += 4;
            bArr2[i5] = bArr[b4 & 63];
        }
        int length3 = bArrDigest.length - length2;
        if (length3 == 1) {
            byte b5 = bArrDigest[i2];
            bArr2[i3] = bArr[(b5 & 255) >> 2];
            bArr2[i3 + 1] = bArr[(b5 & 3) << 4];
            bArr2[i3 + 2] = 61;
            bArr2[i3 + 3] = 61;
        } else if (length3 == 2) {
            int i6 = i2 + 1;
            byte b6 = bArrDigest[i2];
            byte b7 = bArrDigest[i6];
            bArr2[i3] = bArr[(b6 & 255) >> 2];
            bArr2[i3 + 1] = bArr[((b6 & 3) << 4) | ((b7 & 255) >> 4)];
            bArr2[i3 + 2] = bArr[(b7 & 15) << 2];
            bArr2[i3 + 3] = 61;
        }
        sb.append(new String(bArr2, in.a));
        return sb.toString();
    }
}
