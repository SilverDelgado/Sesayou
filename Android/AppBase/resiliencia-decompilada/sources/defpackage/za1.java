package defpackage;

import android.text.Spanned;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class za1 {
    public static final boolean A(rl1 rl1Var, rl1 rl1Var2, rl1 rl1Var3, int i) {
        if (!B(i, rl1Var, rl1Var3)) {
            return false;
        }
        if (B(i, rl1Var2, rl1Var3) && !e(rl1Var3, rl1Var, rl1Var2, i)) {
            return !e(rl1Var3, rl1Var2, rl1Var, i) && C(i, rl1Var3, rl1Var) < C(i, rl1Var3, rl1Var2);
        }
        return true;
    }

    public static final boolean B(int i, rl1 rl1Var, rl1 rl1Var2) {
        if (i == 3) {
            float f = rl1Var2.c;
            float f2 = rl1Var2.a;
            float f3 = rl1Var.c;
            return (f > f3 || f2 >= f3) && f2 > rl1Var.a;
        }
        if (i == 4) {
            float f4 = rl1Var2.a;
            float f5 = rl1Var2.c;
            float f6 = rl1Var.a;
            return (f4 < f6 || f5 <= f6) && f5 < rl1Var.c;
        }
        if (i == 5) {
            float f7 = rl1Var2.d;
            float f8 = rl1Var2.b;
            float f9 = rl1Var.d;
            return (f7 > f9 || f8 >= f9) && f8 > rl1Var.b;
        }
        if (i != 6) {
            dk.t("This function should only be used for 2-D focus search");
            return false;
        }
        float f10 = rl1Var2.b;
        float f11 = rl1Var2.d;
        float f12 = rl1Var.b;
        return (f10 < f12 || f11 <= f12) && f11 < rl1Var.d;
    }

    public static final long C(int i, rl1 rl1Var, rl1 rl1Var2) {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        if (i == 3) {
            f = rl1Var.a;
            f2 = rl1Var2.c;
        } else if (i == 4) {
            f = rl1Var2.a;
            f2 = rl1Var.c;
        } else if (i == 5) {
            f = rl1Var.b;
            f2 = rl1Var2.d;
        } else {
            if (i != 6) {
                dk.t("This function should only be used for 2-D focus search");
                return 0L;
            }
            f = rl1Var2.b;
            f2 = rl1Var.d;
        }
        float f6 = f - f2;
        if (f6 < 0.0f) {
            f6 = 0.0f;
        }
        long j = (long) f6;
        if (i == 3 || i == 4) {
            float f7 = rl1Var.b;
            f3 = ((rl1Var.d - f7) / 2.0f) + f7;
            f4 = rl1Var2.b;
            f5 = rl1Var2.d;
        } else {
            if (i != 5 && i != 6) {
                dk.t("This function should only be used for 2-D focus search");
                return 0L;
            }
            float f8 = rl1Var.a;
            f3 = ((rl1Var.c - f8) / 2.0f) + f8;
            f4 = rl1Var2.a;
            f5 = rl1Var2.c;
        }
        long j2 = (long) (f3 - (((f5 - f4) / 2.0f) + f4));
        return (j2 * j2) + (13 * j * j);
    }

    public static final boolean D(eh1 eh1Var, long j, long j2) {
        int i = eh1Var.i == 1 ? 1 : 0;
        long j3 = eh1Var.c;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j3 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j3 & 4294967295L));
        float f = i;
        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (j2 >> 32)) * f;
        float f2 = ((int) (j >> 32)) + fIntBitsToFloat3;
        float fIntBitsToFloat4 = Float.intBitsToFloat((int) (j2 & 4294967295L)) * f;
        return (fIntBitsToFloat > f2) | (fIntBitsToFloat < (-fIntBitsToFloat3)) | (fIntBitsToFloat2 < (-fIntBitsToFloat4)) | (fIntBitsToFloat2 > ((int) (j & 4294967295L)) + fIntBitsToFloat4);
    }

    public static final boolean E(yo1 yo1Var) {
        long j = yo1Var.e;
        return (j >>> 32) == (4294967295L & j) && j == yo1Var.f && j == yo1Var.g && j == yo1Var.h;
    }

    public static List F(sx1 sx1Var, int i, sx1 sx1Var2, boolean z, boolean z2, boolean z3) {
        List list;
        boolean z4;
        int iT = sx1Var.t(i);
        int i2 = i + iT;
        int iF = sx1Var.f(sx1Var.b, sx1Var.q(i));
        int iF2 = sx1Var.f(sx1Var.b, sx1Var.q(i2));
        int i3 = iF2 - iF;
        boolean z5 = i >= 0 && (sx1Var.b[(sx1Var.q(i) * 5) + 1] & 201326592) != 0;
        sx1Var2.v(iT);
        sx1Var2.w(i3, sx1Var2.t);
        if (sx1Var.g < i2) {
            sx1Var.A(i2);
        }
        if (sx1Var.k < iF2) {
            sx1Var.B(iF2, i2);
        }
        int[] iArr = sx1Var2.b;
        int i4 = sx1Var2.t;
        int i5 = i4 * 5;
        kf.Z(i5, i * 5, i2 * 5, sx1Var.b, iArr);
        Object[] objArr = sx1Var2.c;
        int i6 = sx1Var2.i;
        System.arraycopy(sx1Var.c, iF, objArr, i6, i3);
        int i7 = sx1Var2.v;
        iArr[i5 + 2] = i7;
        int i8 = i4 - i;
        int i9 = i4 + iT;
        int iF3 = i6 - sx1Var2.f(iArr, i4);
        int i10 = sx1Var2.m;
        int i11 = sx1Var2.l;
        int length = objArr.length;
        boolean z6 = z5;
        int i12 = i10;
        int i13 = i4;
        while (i13 < i9) {
            if (i13 != i4) {
                int i14 = (i13 * 5) + 2;
                iArr[i14] = iArr[i14] + i8;
            }
            int[] iArr2 = iArr;
            iArr2[(i13 * 5) + 4] = sx1.h(sx1Var2.f(iArr, i13) + iF3, i12 < i13 ? 0 : sx1Var2.k, i11, length);
            if (i13 == i12) {
                i12++;
            }
            i13++;
            i4 = i4;
            iArr = iArr2;
        }
        int[] iArr3 = iArr;
        sx1Var2.m = i12;
        int iB = rx1.b(sx1Var.d, i, sx1Var.o());
        int iB2 = rx1.b(sx1Var.d, i2, sx1Var.o());
        if (iB < iB2) {
            ArrayList arrayList = sx1Var.d;
            ArrayList arrayList2 = new ArrayList(iB2 - iB);
            for (int i15 = iB; i15 < iB2; i15++) {
                be0 be0Var = (be0) arrayList.get(i15);
                be0Var.a += i8;
                arrayList2.add(be0Var);
            }
            sx1Var2.d.addAll(rx1.b(sx1Var2.d, sx1Var2.t, sx1Var2.o()), arrayList2);
            arrayList.subList(iB, iB2).clear();
            list = arrayList2;
        } else {
            list = t50.f;
        }
        if (!list.isEmpty()) {
            HashMap map = sx1Var.e;
            HashMap map2 = sx1Var2.e;
            if (map != null && map2 != null) {
                int size = list.size();
                for (int i16 = 0; i16 < size; i16++) {
                }
            }
        }
        int i17 = sx1Var2.v;
        sx1Var2.N(i7);
        int iD = sx1Var.D(sx1Var.b, i);
        if (!z3) {
            z4 = false;
        } else if (z) {
            boolean z7 = iD >= 0;
            if (z7) {
                sx1Var.O();
                sx1Var.a(iD - sx1Var.t);
                sx1Var.O();
            }
            sx1Var.a(i - sx1Var.t);
            boolean zG = sx1Var.G();
            if (z7) {
                sx1Var.L();
                sx1Var.i();
                sx1Var.L();
                sx1Var.i();
            }
            z4 = zG;
        } else {
            boolean zH = sx1Var.H(i, iT);
            sx1Var.I(iF, i3, i - 1);
            z4 = zH;
        }
        if (z4) {
            ks.a("Unexpectedly removed anchors");
        }
        int i18 = sx1Var2.o;
        int i19 = iArr3[i5 + 1];
        sx1Var2.o = i18 + ((1073741824 & i19) != 0 ? 1 : i19 & 67108863);
        if (z2) {
            sx1Var2.t = i9;
            sx1Var2.i = i6 + i3;
        }
        if (z6) {
            sx1Var2.S(i7);
        }
        return list;
    }

    public static final long G(float f, long j) {
        long jFloatToRawIntBits = j | (((long) Float.floatToRawIntBits(f)) & 4294967295L);
        o72[] o72VarArr = n72.b;
        return jFloatToRawIntBits;
    }

    public static final long H(eh1 eh1Var, boolean z) {
        long jD = x71.d(eh1Var.c, eh1Var.g);
        if (z || !eh1Var.b()) {
            return jD;
        }
        return 0L;
    }

    public static final boolean I(int i, qa qaVar, t90 t90Var, rl1 rl1Var) {
        t90 t90VarS;
        f31 f31Var = new f31(new t90[16]);
        if (!t90Var.f.s) {
            kk0.b("visitChildren called on an unattached node");
        }
        f31 f31Var2 = new f31(new o01[16]);
        o01 o01Var = t90Var.f;
        o01 o01Var2 = o01Var.k;
        if (o01Var2 == null) {
            to1.i(f31Var2, o01Var);
        } else {
            f31Var2.b(o01Var2);
        }
        while (true) {
            int i2 = f31Var2.h;
            if (i2 == 0) {
                break;
            }
            o01 o01VarM = (o01) f31Var2.k(i2 - 1);
            if ((o01VarM.i & 1024) == 0) {
                to1.i(f31Var2, o01VarM);
            } else {
                while (o01VarM != null) {
                    if ((o01VarM.h & 1024) != 0) {
                        f31 f31Var3 = null;
                        while (o01VarM != null) {
                            if (o01VarM instanceof t90) {
                                t90 t90Var2 = (t90) o01VarM;
                                if (t90Var2.s) {
                                    f31Var.b(t90Var2);
                                }
                            } else if ((o01VarM.h & 1024) != 0 && (o01VarM instanceof oz)) {
                                int i3 = 0;
                                for (o01 o01Var3 = ((oz) o01VarM).u; o01Var3 != null; o01Var3 = o01Var3.k) {
                                    if ((o01Var3.h & 1024) != 0) {
                                        i3++;
                                        if (i3 == 1) {
                                            o01VarM = o01Var3;
                                        } else {
                                            if (f31Var3 == null) {
                                                f31Var3 = new f31(new o01[16]);
                                            }
                                            if (o01VarM != null) {
                                                f31Var3.b(o01VarM);
                                                o01VarM = null;
                                            }
                                            f31Var3.b(o01Var3);
                                        }
                                    }
                                }
                                if (i3 == 1) {
                                }
                            }
                            o01VarM = to1.M(f31Var3);
                        }
                        break;
                    }
                    o01VarM = o01VarM.k;
                }
            }
        }
        while (f31Var.h != 0 && (t90VarS = s(f31Var, rl1Var, i)) != null) {
            if (t90VarS.G0().a) {
                return ((Boolean) qaVar.k(t90VarS)).booleanValue();
            }
            if (u(i, qaVar, t90VarS, rl1Var)) {
                return true;
            }
            f31Var.j(t90VarS);
        }
        return false;
    }

    public static yl0 J(am0 am0Var, int i) {
        am0Var.getClass();
        boolean z = i > 0;
        Integer numValueOf = Integer.valueOf(i);
        if (!z) {
            throw new IllegalArgumentException("Step must be positive, was: " + numValueOf + '.');
        }
        int i2 = am0Var.f;
        int i3 = am0Var.g;
        if (am0Var.h <= 0) {
            i = -i;
        }
        return new yl0(i2, i3, i);
    }

    public static final Boolean K(int i, qa qaVar, t90 t90Var, rl1 rl1Var) {
        int iOrdinal = t90Var.J0().ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                t90 t90VarX = tx.X(t90Var);
                if (t90VarX == null) {
                    dk.t("ActiveParent must have a focusedChild");
                    return null;
                }
                int iOrdinal2 = t90VarX.J0().ordinal();
                if (iOrdinal2 != 0) {
                    if (iOrdinal2 == 1) {
                        Boolean boolK = K(i, qaVar, t90VarX, rl1Var);
                        if (!sm.d(boolK, Boolean.FALSE)) {
                            return boolK;
                        }
                        if (rl1Var == null) {
                            if (t90VarX.J0() != s90.g) {
                                dk.t("Searching for active node in inactive hierarchy");
                                return null;
                            }
                            t90 t90VarU = tx.U(t90VarX);
                            if (t90VarU == null) {
                                dk.t("ActiveParent must have a focusedChild");
                                return null;
                            }
                            rl1Var = tx.V(t90VarU);
                        }
                        return Boolean.valueOf(u(i, qaVar, t90Var, rl1Var));
                    }
                    if (iOrdinal2 != 2) {
                        if (iOrdinal2 != 3) {
                            dk.n();
                            return null;
                        }
                        dk.t("ActiveParent must have a focusedChild");
                        return null;
                    }
                }
                if (rl1Var == null) {
                    rl1Var = tx.V(t90VarX);
                }
                return Boolean.valueOf(u(i, qaVar, t90Var, rl1Var));
            }
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    dk.n();
                    return null;
                }
                if (t90Var.G0().a) {
                    return (Boolean) qaVar.k(t90Var);
                }
                return rl1Var == null ? Boolean.valueOf(t(t90Var, i, qaVar)) : Boolean.valueOf(I(i, qaVar, t90Var, rl1Var));
            }
        }
        return Boolean.valueOf(t(t90Var, i, qaVar));
    }

    public static am0 L(int i, int i2) {
        if (i2 > Integer.MIN_VALUE) {
            return new am0(i, i2 - 1, 1);
        }
        am0 am0Var = am0.i;
        return am0.i;
    }

    public static ld2 M(String str, int i) {
        return new ld2(new il0(0, 0, 0, 0), str);
    }

    public static final yo1 a(float f, float f2, float f3, float f4, long j) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L));
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (4294967295L & ((long) Float.floatToRawIntBits(fIntBitsToFloat2)));
        return new yo1(f, f2, f3, f4, jFloatToRawIntBits, jFloatToRawIntBits, jFloatToRawIntBits, jFloatToRawIntBits);
    }

    public static final void b(p01 p01Var, final uq uqVar, od0 od0Var, od0 od0Var2, od0 od0Var3, int i, long j, long j2, og2 og2Var, final uq uqVar2, he0 he0Var, final int i2) {
        final p01 p01Var2;
        final od0 od0Var4;
        final od0 od0Var5;
        final od0 od0Var6;
        final int i3;
        final long j3;
        final long j4;
        final og2 og2Var2;
        od0 od0Var7;
        od0 od0Var8;
        od0 od0Var9;
        long j5;
        long jA;
        int i4;
        p01 p01Var3;
        og2 og2Var3;
        he0Var.X(-1211482744);
        int i5 = i2 | 38497670;
        if (he0Var.O(i5 & 1, (306783379 & i5) != 306783378)) {
            he0Var.T();
            if ((i2 & 1) == 0 || he0Var.y()) {
                od0Var7 = er.a;
                od0Var8 = er.b;
                od0Var9 = er.c;
                j5 = ((ap) he0Var.j(cp.a)).n;
                he0Var.W(89374938);
                jA = cp.a((ap) he0Var.j(cp.a), j5);
                if (jA == 16) {
                    jA = ((vo) he0Var.j(ku.a)).a;
                }
                he0Var.p(false);
                WeakHashMap weakHashMap = uh2.v;
                mc2 mc2Var = new mc2(q(he0Var).g, q(he0Var).b);
                i4 = 2;
                p01Var3 = m01.a;
                og2Var3 = mc2Var;
            } else {
                he0Var.R();
                p01Var3 = p01Var;
                od0Var7 = od0Var;
                od0Var8 = od0Var2;
                od0Var9 = od0Var3;
                i4 = i;
                j5 = j;
                jA = j2;
                og2Var3 = og2Var;
            }
            he0Var.q();
            boolean zF = he0Var.f(og2Var3);
            Object objL = he0Var.L();
            Object obj = fs.a;
            if (zF || objL == obj) {
                objL = new h31(og2Var3);
                he0Var.g0(objL);
            }
            h31 h31Var = (h31) objL;
            boolean zF2 = he0Var.f(h31Var) | he0Var.f(og2Var3);
            Object objL2 = he0Var.L();
            if (zF2 || objL2 == obj) {
                objL2 = new h((Object) h31Var, (Object) og2Var3, (byte) 21);
                he0Var.g0(objL2);
            }
            od0 od0Var10 = od0Var7;
            od0 od0Var11 = od0Var8;
            od0 od0Var12 = od0Var9;
            int i6 = i4;
            long j6 = jA;
            long j7 = j5;
            h22.a(p5.P(p01Var3, (kd0) objL2), null, j7, j6, 0.0f, tm0.R(848889571, new cr1(i6, uqVar, uqVar2, od0Var11, od0Var12, h31Var, od0Var10), he0Var), he0Var, 12582912, 114);
            j3 = j7;
            j4 = j6;
            og2Var2 = og2Var3;
            od0Var4 = od0Var10;
            od0Var5 = od0Var11;
            od0Var6 = od0Var12;
            i3 = i6;
            p01Var2 = p01Var3;
        } else {
            he0Var.R();
            p01Var2 = p01Var;
            od0Var4 = od0Var;
            od0Var5 = od0Var2;
            od0Var6 = od0Var3;
            i3 = i;
            j3 = j;
            j4 = j2;
            og2Var2 = og2Var;
        }
        el1 el1VarR = he0Var.r();
        if (el1VarR != null) {
            el1VarR.d = new od0(uqVar, od0Var4, od0Var5, od0Var6, i3, j3, j4, og2Var2, uqVar2, i2) { // from class: zq1
                public final /* synthetic */ uq g;
                public final /* synthetic */ od0 h;
                public final /* synthetic */ od0 i;
                public final /* synthetic */ od0 j;
                public final /* synthetic */ byte k;
                public final /* synthetic */ long l;
                public final /* synthetic */ long m;
                public final /* synthetic */ og2 n;
                public final /* synthetic */ uq o;

                @Override // defpackage.od0
                public final Object g(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int iV = ib1.v(805306417);
                    za1.b(this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, (he0) obj2, iV);
                    return nc2.a;
                }
            };
        }
    }

    public static final void c(final int i, final uq uqVar, final uq uqVar2, final od0 od0Var, final od0 od0Var2, final og2 og2Var, final od0 od0Var3, he0 he0Var, final int i2) {
        int i3;
        he0Var.X(-280287501);
        int i4 = i2 | (he0Var.d(i) ? 4 : 2) | (he0Var.h(uqVar) ? 32 : 16) | (he0Var.h(uqVar2) ? 256 : 128) | (he0Var.h(od0Var) ? 2048 : 1024) | (he0Var.h(od0Var2) ? 16384 : 8192) | (he0Var.f(og2Var) ? 131072 : 65536) | (he0Var.h(od0Var3) ? 1048576 : 524288);
        byte b = 1;
        if (he0Var.O(i4 & 1, (599187 & i4) != 599186)) {
            Object objL = he0Var.L();
            Object obj = fs.a;
            if (objL == obj) {
                objL = new er1();
                he0Var.g0(objL);
            }
            final er1 er1Var = (er1) objL;
            boolean z = (i4 & 112) == 32;
            Object objL2 = he0Var.L();
            if (z || objL2 == obj) {
                objL2 = new uq(605195056, true, new nm(uqVar, b));
                he0Var.g0(objL2);
            }
            final od0 od0Var4 = (od0) objL2;
            boolean z2 = (i4 & 7168) == 2048;
            Object objL3 = he0Var.L();
            if (z2 || objL3 == obj) {
                objL3 = new uq(418899191, true, new dr1(od0Var, (byte) 2));
                he0Var.g0(objL3);
            }
            final od0 od0Var5 = (od0) objL3;
            boolean z3 = (57344 & i4) == 16384;
            Object objL4 = he0Var.L();
            if (z3 || objL4 == obj) {
                objL4 = new uq(338600263, true, new dr1(od0Var2, b));
                he0Var.g0(objL4);
            }
            final od0 od0Var6 = (od0) objL4;
            boolean z4 = (i4 & 896) == 256;
            Object objL5 = he0Var.L();
            if (z4 || objL5 == obj) {
                objL5 = new uq(-1776388365, true, new zk(uqVar2, er1Var));
                he0Var.g0(objL5);
            }
            final od0 od0Var7 = (od0) objL5;
            boolean z5 = (i4 & 3670016) == 1048576;
            Object objL6 = he0Var.L();
            if (z5 || objL6 == obj) {
                objL6 = new uq(-1731662488, true, new dr1(od0Var3, (byte) 0));
                he0Var.g0(objL6);
            }
            final od0 od0Var8 = (od0) objL6;
            boolean zF = ((i4 & 458752) == 131072) | he0Var.f(od0Var4) | he0Var.f(od0Var5) | he0Var.f(od0Var6) | ((i4 & 14) == 4) | he0Var.f(od0Var8) | he0Var.f(od0Var7);
            Object objL7 = he0Var.L();
            if (zF || objL7 == obj) {
                i3 = 0;
                Object obj2 = new od0() { // from class: ar1
                    @Override // defpackage.od0
                    public final Object g(Object obj3, Object obj4) {
                        int i5;
                        int iP;
                        int iP2;
                        e70 e70Var;
                        Integer numValueOf;
                        int i6;
                        int iIntValue;
                        int iP3;
                        int iA;
                        final k12 k12Var = (k12) obj3;
                        du duVar = (du) obj4;
                        final int iH = du.h(duVar.a);
                        final int iG = du.g(duVar.a);
                        long jA = du.a(duVar.a, 0, 0, 0, 0, 10);
                        mq0 layoutDirection = k12Var.getLayoutDirection();
                        final og2 og2Var2 = og2Var;
                        int iD = og2Var2.d(k12Var, layoutDirection);
                        int iC = og2Var2.c(k12Var, k12Var.getLayoutDirection());
                        int iA2 = og2Var2.a(k12Var);
                        final pf1 pf1VarE = ((xy0) oo.g0(k12Var.G(od0Var4, fr1.f))).e(jA);
                        int i7 = (-iD) - iC;
                        int i8 = -iA2;
                        final pf1 pf1VarE2 = ((xy0) oo.g0(k12Var.G(od0Var5, fr1.h))).e(eu.i(i7, i8, jA));
                        final pf1 pf1VarE3 = ((xy0) oo.g0(k12Var.G(od0Var6, fr1.i))).e(eu.i(i7, i8, jA));
                        int i9 = pf1VarE3.f;
                        byte b2 = i;
                        if (i9 == 0 && pf1VarE3.g == 0) {
                            e70Var = null;
                        } else {
                            int i10 = pf1VarE3.g;
                            mq0 mq0Var = mq0.f;
                            if (b2 == 0) {
                                i5 = iD;
                                if (k12Var.getLayoutDirection() == mq0Var) {
                                    iP = k12Var.P(16.0f);
                                    iP2 = iP + i5;
                                } else {
                                    iP2 = ((iH - k12Var.P(16.0f)) - i9) - iC;
                                }
                            } else {
                                i5 = iD;
                                if (b2 != 2 && b2 != 3) {
                                    iP2 = (((iH - i9) + i5) - iC) / 2;
                                } else if (k12Var.getLayoutDirection() == mq0Var) {
                                    iP2 = ((iH - k12Var.P(16.0f)) - i9) - iC;
                                } else {
                                    iP = k12Var.P(16.0f);
                                    iP2 = iP + i5;
                                }
                            }
                            e70Var = new e70();
                            e70Var.a = iP2;
                            e70Var.b = i10;
                        }
                        final pf1 pf1VarE4 = ((xy0) oo.g0(k12Var.G(od0Var8, fr1.j))).e(jA);
                        boolean z6 = pf1VarE4.f == 0 && pf1VarE4.g == 0;
                        if (e70Var != null) {
                            int i11 = e70Var.b;
                            if (z6 || b2 == 3) {
                                iP3 = k12Var.P(16.0f) + i11;
                                iA = og2Var2.a(k12Var);
                            } else {
                                iP3 = pf1VarE4.g + i11;
                                iA = k12Var.P(16.0f);
                            }
                            numValueOf = Integer.valueOf(iA + iP3);
                        } else {
                            numValueOf = null;
                        }
                        int i12 = pf1VarE2.g;
                        if (i12 != 0) {
                            if (numValueOf != null) {
                                iIntValue = numValueOf.intValue();
                            } else {
                                Integer numValueOf2 = Integer.valueOf(pf1VarE4.g);
                                if (z6) {
                                    numValueOf2 = null;
                                }
                                iIntValue = numValueOf2 != null ? numValueOf2.intValue() : og2Var2.a(k12Var);
                            }
                            i6 = i12 + iIntValue;
                        } else {
                            i6 = 0;
                        }
                        hl0 hl0Var = new hl0(og2Var2, k12Var);
                        final e70 e70Var2 = e70Var;
                        er1Var.a.setValue(new cc1(qk.o(hl0Var, k12Var.getLayoutDirection()), (pf1VarE.f == 0 && pf1VarE.g == 0) ? hl0Var.d() : k12Var.m0(pf1VarE.g), qk.n(hl0Var, k12Var.getLayoutDirection()), z6 ? hl0Var.c() : k12Var.m0(pf1VarE4.g)));
                        final pf1 pf1VarE5 = ((xy0) oo.g0(k12Var.G(od0Var7, fr1.g))).e(jA);
                        final Integer num = numValueOf;
                        final int i13 = i6;
                        return k12Var.d0(iH, iG, u50.f, new kd0() { // from class: yq1
                            @Override // defpackage.kd0
                            public final Object k(Object obj5) {
                                of1 of1Var = (of1) obj5;
                                of1.h(of1Var, pf1VarE5, 0, 0);
                                of1.h(of1Var, pf1VarE, 0, 0);
                                pf1 pf1Var = pf1VarE2;
                                int i14 = iH - pf1Var.f;
                                k12 k12Var2 = k12Var;
                                mq0 layoutDirection2 = k12Var2.getLayoutDirection();
                                og2 og2Var3 = og2Var2;
                                int iD2 = ((og2Var3.d(k12Var2, layoutDirection2) + i14) - og2Var3.c(k12Var2, k12Var2.getLayoutDirection())) / 2;
                                int i15 = iG;
                                of1.h(of1Var, pf1Var, iD2, i15 - i13);
                                pf1 pf1Var2 = pf1VarE4;
                                of1.h(of1Var, pf1Var2, 0, i15 - pf1Var2.g);
                                e70 e70Var3 = e70Var2;
                                if (e70Var3 != null) {
                                    int i16 = e70Var3.a;
                                    Integer num2 = num;
                                    num2.getClass();
                                    of1.h(of1Var, pf1VarE3, i16, i15 - num2.intValue());
                                }
                                return nc2.a;
                            }
                        });
                    }
                };
                he0Var.g0(obj2);
                objL7 = obj2;
            } else {
                i3 = 0;
            }
            to1.f(null, (od0) objL7, he0Var, i3);
        } else {
            he0Var.R();
        }
        el1 el1VarR = he0Var.r();
        if (el1VarR != null) {
            el1VarR.d = new od0(i, uqVar, uqVar2, od0Var, od0Var2, og2Var, od0Var3, i2) { // from class: br1
                public final /* synthetic */ byte f;
                public final /* synthetic */ uq g;
                public final /* synthetic */ uq h;
                public final /* synthetic */ od0 i;
                public final /* synthetic */ od0 j;
                public final /* synthetic */ og2 k;
                public final /* synthetic */ od0 l;

                @Override // defpackage.od0
                public final Object g(Object obj3, Object obj4) {
                    ((Integer) obj4).getClass();
                    int iV = ib1.v(1);
                    za1.c(this.f, this.g, this.h, this.i, this.j, this.k, this.l, (he0) obj3, iV);
                    return nc2.a;
                }
            };
        }
    }

    public static final long d(float f, float f2) {
        return (((long) Float.floatToRawIntBits(f2)) & 4294967295L) | (Float.floatToRawIntBits(f) << 32);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0033, code lost:
    
        if (r11 >= r2) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x003a, code lost:
    
        if (r10 <= r7) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0041, code lost:
    
        if (r9 >= r6) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0048, code lost:
    
        if (r8 <= r5) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x004a, code lost:
    
        if (r21 != 3) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x004d, code lost:
    
        if (r21 != 4) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x004f, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0050, code lost:
    
        if (r21 != 3) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0052, code lost:
    
        r1 = r11 - r19.c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0057, code lost:
    
        if (r21 != 4) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0059, code lost:
    
        r1 = r19.a - r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x005d, code lost:
    
        if (r21 != 5) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x005f, code lost:
    
        r1 = r9 - r19.d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0064, code lost:
    
        if (r21 != 6) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0066, code lost:
    
        r1 = r19.b - r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x006d, code lost:
    
        if (r1 >= 0.0f) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x006f, code lost:
    
        r1 = 0.0f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0071, code lost:
    
        if (r21 != 3) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0073, code lost:
    
        r11 = r11 - r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0075, code lost:
    
        if (r21 != 4) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0077, code lost:
    
        r11 = r2 - r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x007a, code lost:
    
        if (r21 != 5) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x007c, code lost:
    
        r11 = r9 - r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x007f, code lost:
    
        if (r21 != 6) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0081, code lost:
    
        r11 = r6 - r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0087, code lost:
    
        if (r11 >= 1.0f) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0089, code lost:
    
        r11 = 1.0f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x008c, code lost:
    
        if (r1 >= r11) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x008e, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x008f, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0090, code lost:
    
        defpackage.dk.t("This function should only be used for 2-D focus search");
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0093, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0094, code lost:
    
        defpackage.dk.t("This function should only be used for 2-D focus search");
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0097, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0098, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean e(defpackage.rl1 r18, defpackage.rl1 r19, defpackage.rl1 r20, int r21) {
        /*
            r0 = r18
            r1 = r19
            r2 = r20
            r3 = r21
            boolean r4 = f(r3, r2, r0)
            float r5 = r2.b
            float r6 = r2.d
            float r7 = r2.a
            float r2 = r2.c
            float r8 = r0.d
            float r9 = r0.b
            float r10 = r0.c
            float r11 = r0.a
            r12 = 0
            if (r4 != 0) goto L9c
            boolean r0 = f(r3, r1, r0)
            if (r0 != 0) goto L27
            goto L9c
        L27:
            java.lang.String r4 = "This function should only be used for 2-D focus search"
            r13 = 6
            r14 = 5
            r15 = 4
            r18 = 1
            r0 = 3
            if (r3 != r0) goto L36
            int r16 = (r11 > r2 ? 1 : (r11 == r2 ? 0 : -1))
            if (r16 < 0) goto L98
            goto L4a
        L36:
            if (r3 != r15) goto L3d
            int r16 = (r10 > r7 ? 1 : (r10 == r7 ? 0 : -1))
            if (r16 > 0) goto L98
            goto L4a
        L3d:
            if (r3 != r14) goto L44
            int r16 = (r9 > r6 ? 1 : (r9 == r6 ? 0 : -1))
            if (r16 < 0) goto L98
            goto L4a
        L44:
            if (r3 != r13) goto L99
            int r16 = (r8 > r5 ? 1 : (r8 == r5 ? 0 : -1))
            if (r16 > 0) goto L98
        L4a:
            if (r3 != r0) goto L4d
            goto L4f
        L4d:
            if (r3 != r15) goto L50
        L4f:
            return r18
        L50:
            if (r3 != r0) goto L57
            float r1 = r1.c
            float r1 = r11 - r1
            goto L69
        L57:
            if (r3 != r15) goto L5d
            float r1 = r1.a
            float r1 = r1 - r10
            goto L69
        L5d:
            if (r3 != r14) goto L64
            float r1 = r1.d
            float r1 = r9 - r1
            goto L69
        L64:
            if (r3 != r13) goto L94
            float r1 = r1.b
            float r1 = r1 - r8
        L69:
            r16 = 0
            int r17 = (r1 > r16 ? 1 : (r1 == r16 ? 0 : -1))
            if (r17 >= 0) goto L71
            r1 = r16
        L71:
            if (r3 != r0) goto L75
            float r11 = r11 - r7
            goto L83
        L75:
            if (r3 != r15) goto L7a
            float r11 = r2 - r10
            goto L83
        L7a:
            if (r3 != r14) goto L7f
            float r11 = r9 - r5
            goto L83
        L7f:
            if (r3 != r13) goto L90
            float r11 = r6 - r8
        L83:
            r0 = 1065353216(0x3f800000, float:1.0)
            int r2 = (r11 > r0 ? 1 : (r11 == r0 ? 0 : -1))
            if (r2 >= 0) goto L8a
            r11 = r0
        L8a:
            int r0 = (r1 > r11 ? 1 : (r1 == r11 ? 0 : -1))
            if (r0 >= 0) goto L8f
            return r18
        L8f:
            return r12
        L90:
            defpackage.dk.t(r4)
            return r12
        L94:
            defpackage.dk.t(r4)
            return r12
        L98:
            return r18
        L99:
            defpackage.dk.t(r4)
        L9c:
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.za1.e(rl1, rl1, rl1, int):boolean");
    }

    public static final boolean f(int i, rl1 rl1Var, rl1 rl1Var2) {
        if (i == 3 || i == 4) {
            return rl1Var.d > rl1Var2.b && rl1Var.b < rl1Var2.d;
        }
        if (i == 5 || i == 6) {
            return rl1Var.c > rl1Var2.a && rl1Var.a < rl1Var2.c;
        }
        dk.t("This function should only be used for 2-D focus search");
        return false;
    }

    public static final boolean g(eh1 eh1Var) {
        return (eh1Var.b() || eh1Var.h || !eh1Var.d) ? false : true;
    }

    public static final boolean h(eh1 eh1Var) {
        return !eh1Var.h && eh1Var.d;
    }

    public static final boolean i(eh1 eh1Var) {
        return (eh1Var.b() || !eh1Var.h || eh1Var.d) ? false : true;
    }

    public static final boolean j(eh1 eh1Var) {
        return eh1Var.h && !eh1Var.d;
    }

    public static double k(double d, double d2, double d3) {
        if (d2 <= d3) {
            if (d < d2) {
                return d2;
            }
            return d > d3 ? d3 : d;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + d3 + " is less than minimum " + d2 + '.');
    }

    public static float l(float f, float f2, float f3) {
        if (f2 <= f3) {
            if (f < f2) {
                return f2;
            }
            return f > f3 ? f3 : f;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + f3 + " is less than minimum " + f2 + '.');
    }

    public static int m(int i, int i2, int i3) {
        if (i2 <= i3) {
            if (i < i2) {
                return i2;
            }
            return i > i3 ? i3 : i;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + i3 + " is less than minimum " + i2 + '.');
    }

    public static long n(long j) {
        if (j < -4611686018427387903L) {
            return -4611686018427387903L;
        }
        if (j > 4611686018427387903L) {
            return 4611686018427387903L;
        }
        return j;
    }

    public static final void o(t90 t90Var, f31 f31Var) {
        if (!t90Var.f.s) {
            kk0.b("visitChildren called on an unattached node");
        }
        f31 f31Var2 = new f31(new o01[16]);
        o01 o01Var = t90Var.f;
        o01 o01Var2 = o01Var.k;
        if (o01Var2 == null) {
            to1.i(f31Var2, o01Var);
        } else {
            f31Var2.b(o01Var2);
        }
        while (true) {
            int i = f31Var2.h;
            if (i == 0) {
                return;
            }
            o01 o01VarM = (o01) f31Var2.k(i - 1);
            if ((o01VarM.i & 1024) == 0) {
                to1.i(f31Var2, o01VarM);
            } else {
                while (o01VarM != null) {
                    if ((o01VarM.h & 1024) != 0) {
                        f31 f31Var3 = null;
                        while (o01VarM != null) {
                            if (o01VarM instanceof t90) {
                                t90 t90Var2 = (t90) o01VarM;
                                if (t90Var2.s && !to1.Q(t90Var2).S) {
                                    if (t90Var2.G0().a) {
                                        f31Var.b(t90Var2);
                                    } else {
                                        o(t90Var2, f31Var);
                                    }
                                }
                            } else if ((o01VarM.h & 1024) != 0 && (o01VarM instanceof oz)) {
                                int i2 = 0;
                                for (o01 o01Var3 = ((oz) o01VarM).u; o01Var3 != null; o01Var3 = o01Var3.k) {
                                    if ((o01Var3.h & 1024) != 0) {
                                        i2++;
                                        if (i2 == 1) {
                                            o01VarM = o01Var3;
                                        } else {
                                            if (f31Var3 == null) {
                                                f31Var3 = new f31(new o01[16]);
                                            }
                                            if (o01VarM != null) {
                                                f31Var3.b(o01VarM);
                                                o01VarM = null;
                                            }
                                            f31Var3.b(o01Var3);
                                        }
                                    }
                                }
                                if (i2 == 1) {
                                }
                            }
                            o01VarM = to1.M(f31Var3);
                        }
                        break;
                    }
                    o01VarM = o01VarM.k;
                }
            }
        }
    }

    public static final a42 p(nz nzVar) {
        m42 m42Var;
        y32 y32Var = new y32();
        qa1.l(nzVar, c42.a, new rv1(new rv1((Object) y32Var, (byte) 6), new j(1, y32Var, y32.class, "addFilter", "addFilter$foundation(Lkotlin/jvm/functions/Function1;)V", 0, (byte) 4)));
        q21 q21Var = new q21();
        q21 q21Var2 = y32Var.a;
        Object[] objArr = q21Var2.a;
        int i = q21Var2.b;
        byte b = 0;
        int i2 = 0;
        boolean z = true;
        z32 z32Var = null;
        while (true) {
            m42Var = m42.b;
            if (i2 >= i) {
                break;
            }
            z32 z32Var2 = (z32) objArr[i2];
            if (!z || z32Var2 != m42Var) {
                if (z32Var2 == m42Var && z32Var == m42Var) {
                    z = false;
                } else {
                    if (z32Var2 != m42Var) {
                        q21 q21Var3 = y32Var.b;
                        Object[] objArr2 = q21Var3.a;
                        int i3 = q21Var3.b;
                        int i4 = 0;
                        while (true) {
                            if (i4 < i3) {
                                if (((Boolean) ((kd0) objArr2[i4]).k(z32Var2)).booleanValue()) {
                                    i4++;
                                } else {
                                    z = false;
                                }
                            }
                        }
                    }
                    q21Var.a(z32Var2);
                    z = false;
                    z32Var = z32Var2;
                }
            }
            i2++;
        }
        if (((z32) (q21Var.h() ? null : q21Var.a[q21Var.b - 1])) == m42Var) {
            q21Var.k(q21Var.b - 1);
        }
        o21 o21Var = q21Var.c;
        if (o21Var == null) {
            o21Var = new o21(q21Var, b);
            q21Var.c = o21Var;
        }
        return new a42(o21Var);
    }

    public static uh2 q(he0 he0Var) {
        uh2 uh2Var;
        View view = (View) he0Var.j(r5.f);
        WeakHashMap weakHashMap = uh2.v;
        synchronized (weakHashMap) {
            try {
                Object uh2Var2 = weakHashMap.get(view);
                if (uh2Var2 == null) {
                    uh2Var2 = new uh2(view);
                    weakHashMap.put(view, uh2Var2);
                }
                uh2Var = (uh2) uh2Var2;
            } catch (Throwable th) {
                throw th;
            }
        }
        boolean zH = he0Var.h(uh2Var) | he0Var.h(view);
        Object objL = he0Var.L();
        if (zH || objL == fs.a) {
            objL = new u92(uh2Var, view, (byte) 3);
            he0Var.g0(objL);
        }
        qk.c(uh2Var, (kd0) objL, he0Var);
        return uh2Var;
    }

    public static final rl1 r(o01 o01Var, boolean z, boolean z2) {
        if (!o01Var.f.s) {
            return rl1.e;
        }
        if (z) {
            return to1.O(o01Var, 8).n1();
        }
        s61 s61VarO = to1.O(o01Var, 8);
        return qk.A(s61VarO).M(s61VarO, z2);
    }

    public static final t90 s(f31 f31Var, rl1 rl1Var, int i) {
        rl1 rl1VarH;
        t90 t90Var = null;
        if (i == 3) {
            rl1VarH = rl1Var.h((rl1Var.c - rl1Var.a) + 1.0f, 0.0f);
        } else if (i == 4) {
            rl1VarH = rl1Var.h(-((rl1Var.c - rl1Var.a) + 1.0f), 0.0f);
        } else if (i == 5) {
            rl1VarH = rl1Var.h(0.0f, (rl1Var.d - rl1Var.b) + 1.0f);
        } else {
            if (i != 6) {
                dk.t("This function should only be used for 2-D focus search");
                return null;
            }
            rl1VarH = rl1Var.h(0.0f, -((rl1Var.d - rl1Var.b) + 1.0f));
        }
        Object[] objArr = f31Var.f;
        int i2 = f31Var.h;
        for (int i3 = 0; i3 < i2; i3++) {
            t90 t90Var2 = (t90) objArr[i3];
            if (tx.c0(t90Var2)) {
                rl1 rl1VarV = tx.V(t90Var2);
                if (A(rl1VarV, rl1VarH, rl1Var, i)) {
                    t90Var = t90Var2;
                    rl1VarH = rl1VarV;
                }
            }
        }
        return t90Var;
    }

    public static final boolean t(t90 t90Var, int i, kd0 kd0Var) {
        rl1 rl1Var;
        f31 f31Var = new f31(new t90[16]);
        o(t90Var, f31Var);
        int i2 = f31Var.h;
        if (i2 <= 1) {
            t90 t90Var2 = (t90) (i2 == 0 ? null : f31Var.f[0]);
            if (t90Var2 != null) {
                return ((Boolean) kd0Var.k(t90Var2)).booleanValue();
            }
        } else {
            if (i == 7) {
                i = 4;
            }
            if (i == 4 || i == 6) {
                rl1 rl1VarV = tx.V(t90Var);
                float f = rl1VarV.a;
                float f2 = rl1VarV.b;
                rl1Var = new rl1(f, f2, f, f2);
            } else {
                if (i != 3 && i != 5) {
                    dk.t("This function should only be used for 2-D focus search");
                    return false;
                }
                rl1 rl1VarV2 = tx.V(t90Var);
                float f3 = rl1VarV2.c;
                float f4 = rl1VarV2.d;
                rl1Var = new rl1(f3, f4, f3, f4);
            }
            t90 t90VarS = s(f31Var, rl1Var, i);
            if (t90VarS != null) {
                return ((Boolean) kd0Var.k(t90VarS)).booleanValue();
            }
        }
        return false;
    }

    public static final boolean u(int i, qa qaVar, t90 t90Var, rl1 rl1Var) {
        if (I(i, qaVar, t90Var, rl1Var)) {
            return true;
        }
        Boolean bool = (Boolean) tm0.S(t90Var, i, new ua2(((m90) ((b5) to1.R(t90Var)).getFocusOwner()).f(), t90Var, rl1Var, i, qaVar));
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public static final long w(double d) {
        return G((float) d, 4294967296L);
    }

    public static final long x(int i) {
        return G(i, 4294967296L);
    }

    public static final boolean y(Spanned spanned, Class cls) {
        return spanned.nextSpanTransition(-1, spanned.length(), cls) != spanned.length();
    }

    public static final void z(ru1 ru1Var) {
        to1.Q(ru1Var).F();
    }

    public abstract rl1 v();
}
