package defpackage;

import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.view.ViewStructure;
import android.view.autofill.AutofillId;
import android.view.autofill.AutofillValue;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class t61 {
    public final /* synthetic */ byte a;

    public /* synthetic */ t61(byte b) {
        this.a = b;
    }

    /* JADX WARN: Code duplicated, block: B:220:0x0317  */
    /* JADX WARN: Code duplicated, block: B:237:0x0365  */
    /* JADX WARN: Code duplicated, block: B:239:0x0369  */
    /* JADX WARN: Code duplicated, block: B:246:0x0394  */
    /* JADX WARN: Code duplicated, block: B:248:0x0397  */
    /* JADX WARN: Code duplicated, block: B:250:0x039a  */
    /* JADX WARN: Code duplicated, block: B:252:0x039e  */
    /* JADX WARN: Code duplicated, block: B:254:0x03a2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:255:0x03a4  */
    /* JADX WARN: Code duplicated, block: B:258:0x03bd  */
    /* JADX WARN: Code duplicated, block: B:260:0x03c0  */
    /* JADX WARN: Code duplicated, block: B:262:0x03c3  */
    /* JADX WARN: Code duplicated, block: B:264:0x03c7  */
    /* JADX WARN: Code duplicated, block: B:266:0x03cb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:270:0x0403  */
    /* JADX WARN: Code duplicated, block: B:272:0x0407  */
    /* JADX WARN: Code duplicated, block: B:275:0x041c  */
    /* JADX WARN: Code duplicated, block: B:278:0x0421  */
    /* JADX WARN: Code duplicated, block: B:282:0x044a  */
    /* JADX WARN: Code duplicated, block: B:284:0x044e  */
    /* JADX WARN: Code duplicated, block: B:287:0x046d  */
    /* JADX WARN: Code duplicated, block: B:288:0x0470  */
    /* JADX WARN: Code duplicated, block: B:291:0x04ab A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:292:0x04ad  */
    /* JADX WARN: Code duplicated, block: B:295:0x0504  */
    /* JADX WARN: Code duplicated, block: B:298:0x0513  */
    /* JADX WARN: Code duplicated, block: B:299:0x0524  */
    /* JADX WARN: Code duplicated, block: B:302:0x054e  */
    /* JADX WARN: Code duplicated, block: B:305:0x0572  */
    /* JADX WARN: Code duplicated, block: B:308:0x05c1  */
    /* JADX WARN: Code duplicated, block: B:312:0x0600  */
    /* JADX WARN: Code duplicated, block: B:315:0x060e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:316:0x0610  */
    public static final void a(final CharSequence charSequence, final od0 od0Var, final j52 j52Var, final pd0 pd0Var, final boolean z, final boolean z2, final f21 f21Var, final ac1 ac1Var, final w42 w42Var, final uq uqVar, he0 he0Var, final int i, final int i2) {
        int i3;
        CharSequence charSequence2;
        int i4;
        xk0 xk0Var;
        int i5;
        long j;
        float f;
        float f2;
        float f3;
        wr wrVar;
        float f4;
        n92 n92VarF;
        p92 p92VarC;
        int iOrdinal;
        float f5;
        int iOrdinal2;
        p92 p92VarC2;
        xk0 xk0Var2;
        int[] iArr;
        long j2;
        boolean zF;
        Object objL;
        wg wgVar;
        xk0 xk0Var3;
        long j3;
        xk0 xk0Var4;
        long j4;
        wg wgVar2;
        p92 p92VarC3;
        dp dpVarE;
        boolean zF2;
        Object objL2;
        p92 p92VarC4;
        Object objL3;
        e52 e52Var;
        p92 p92Var;
        boolean z3;
        uq uqVarR;
        Object objL4;
        byte b;
        Object objL5;
        Object objL6;
        d31 d31Var;
        boolean zF3;
        Object objL7;
        he0 he0Var2 = he0Var;
        he0Var2.X(546805032);
        if ((i & 6) == 0) {
            i3 = (he0Var2.d(1) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            charSequence2 = charSequence;
            i3 |= he0Var2.h(charSequence2) ? 32 : 16;
        } else {
            charSequence2 = charSequence;
        }
        if ((i & 384) == 0) {
            i3 |= he0Var2.h(od0Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= he0Var2.f(j52Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= he0Var2.h(pd0Var) ? 16384 : 8192;
        }
        if ((i & 196608) == 0) {
            i3 |= he0Var2.h(null) ? 131072 : 65536;
        }
        if ((i & 1572864) == 0) {
            i3 |= he0Var2.h(null) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i3 |= he0Var2.h(null) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i3 |= he0Var2.h(null) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i3 |= he0Var2.h(null) ? 536870912 : 268435456;
        }
        if ((i2 & 6) == 0) {
            i4 = i2 | (he0Var2.h(null) ? 4 : 2);
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= he0Var2.g(z) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= he0Var2.g(z2) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= he0Var2.g(false) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i4 |= he0Var2.f(f21Var) ? 16384 : 8192;
        }
        if ((i2 & 196608) == 0) {
            i4 |= he0Var2.f(ac1Var) ? 131072 : 65536;
        }
        if ((i2 & 1572864) == 0) {
            i4 |= he0Var2.f(w42Var) ? 1048576 : 524288;
        }
        if ((i2 & 12582912) == 0) {
            i4 |= he0Var2.h(uqVar) ? 8388608 : 4194304;
        }
        if (he0Var2.O(i3 & 1, ((306783379 & i3) == 306783378 && (i4 & 4793491) == 4793490) ? false : true)) {
            boolean zBooleanValue = ((Boolean) yi.j(f21Var, he0Var2, (i4 >> 12) & 14).getValue()).booleanValue();
            xk0 xk0Var5 = xk0.h;
            xk0 xk0Var6 = xk0.g;
            xk0 xk0Var7 = xk0.f;
            if (zBooleanValue) {
                xk0Var = xk0Var7;
            } else {
                xk0Var = charSequence2.length() == 0 ? xk0Var6 : xk0Var5;
            }
            if (z2) {
                i5 = i3;
                j = zBooleanValue ? w42Var.x : w42Var.y;
            } else {
                i5 = i3;
                j = w42Var.z;
            }
            jb2 jb2Var = (jb2) he0Var2.j(lb2.a);
            k72 k72Var = jb2Var.j;
            k72 k72Var2 = jb2Var.l;
            long j5 = j;
            long jB = k72Var.b();
            long j6 = vo.g;
            boolean z4 = (yb2.a(jB, j6) && !yb2.a(k72Var2.b(), j6)) || (!yb2.a(k72Var.b(), j6) && yb2.a(k72Var2.b(), j6));
            long jB2 = k72Var2.b();
            long j7 = (z4 && jB2 == 16) ? j5 : jB2;
            long jB3 = k72Var.b();
            long j8 = (z4 && jB3 == 16) ? j5 : jB3;
            boolean z5 = pd0Var != null;
            xq1 xq1Var = w92.a;
            Object objL8 = he0Var2.L();
            wg wgVar3 = fs.a;
            if (objL8 == wgVar3) {
                objL8 = new r92(new e31(xk0Var), null, "TextFieldInputState");
                he0Var2.g0(objL8);
            }
            r92 r92Var = (r92) objL8;
            r92Var.a(xk0Var, he0Var2, 48);
            jd1 jd1Var = r92Var.d;
            Object objL9 = he0Var2.L();
            if (objL9 == wgVar3) {
                objL9 = new t92(r92Var, (byte) 0);
                he0Var2.g0(objL9);
            }
            qk.c(r92Var, (kd0) objL9, he0Var2);
            wr wrVar2 = r92Var.a;
            lz1 lz1VarW = d91.W(d11.f, he0Var2);
            va2 va2Var = d91.s;
            xk0 xk0Var8 = (xk0) wrVar2.f();
            he0Var2.W(-1436405362);
            int iOrdinal3 = xk0Var8.ordinal();
            float f6 = 0.0f;
            if (iOrdinal3 == 0) {
                f = 1.0f;
            } else {
                if (iOrdinal3 != 1) {
                    if (iOrdinal3 != 2) {
                        dk.n();
                        return;
                    }
                } else if (z5) {
                    f = 0.0f;
                }
                f = 1.0f;
            }
            he0Var2.p(false);
            Float fValueOf = Float.valueOf(f);
            xk0 xk0Var9 = (xk0) jd1Var.getValue();
            he0Var2.W(-1436405362);
            int iOrdinal4 = xk0Var9.ordinal();
            if (iOrdinal4 == 0) {
                f2 = 1.0f;
            } else {
                if (iOrdinal4 != 1) {
                    if (iOrdinal4 != 2) {
                        dk.n();
                        return;
                    }
                } else if (z5) {
                    f2 = 0.0f;
                }
                f2 = 1.0f;
            }
            he0Var2.p(false);
            Float fValueOf2 = Float.valueOf(f2);
            r92Var.f();
            he0Var2.W(-709912974);
            he0Var2.p(false);
            int i6 = i5;
            p92 p92VarC5 = w92.c(r92Var, fValueOf, fValueOf2, lz1VarW, va2Var, he0Var2);
            d11 d11Var = d11.h;
            lz1 lz1VarW2 = d91.W(d11Var, he0Var2);
            lz1 lz1VarW3 = d91.W(d11.i, he0Var2);
            xk0 xk0Var10 = (xk0) wrVar2.f();
            he0Var2.W(-1093194547);
            int iOrdinal5 = xk0Var10.ordinal();
            if (iOrdinal5 == 0) {
                f3 = 1.0f;
            } else {
                if (iOrdinal5 != 1) {
                    if (iOrdinal5 != 2) {
                        dk.n();
                        return;
                    }
                } else if (!z5) {
                    f3 = 1.0f;
                }
                f3 = 0.0f;
            }
            he0Var2.p(false);
            Float fValueOf3 = Float.valueOf(f3);
            xk0 xk0Var11 = (xk0) jd1Var.getValue();
            he0Var2.W(-1093194547);
            int iOrdinal6 = xk0Var11.ordinal();
            if (iOrdinal6 != 0) {
                wrVar = wrVar2;
                if (iOrdinal6 == 1) {
                    if (z5) {
                    }
                    he0Var2.p(false);
                    Float fValueOf4 = Float.valueOf(f4);
                    n92VarF = r92Var.f();
                    he0Var2.W(-984009111);
                    if (n92VarF.b(xk0Var7, xk0Var6) || (!n92VarF.b(xk0Var6, xk0Var7) && !n92VarF.b(xk0Var5, xk0Var6))) {
                        lz1VarW3 = lz1VarW2;
                    }
                    he0Var2.p(false);
                    p92VarC = w92.c(r92Var, fValueOf3, fValueOf4, lz1VarW3, va2Var, he0Var2);
                    xk0 xk0Var12 = (xk0) wrVar.f();
                    he0Var2.W(-1258455321);
                    iOrdinal = xk0Var12.ordinal();
                    if (iOrdinal == 0) {
                        f5 = 1.0f;
                    } else {
                        if (iOrdinal != 1) {
                            if (iOrdinal != 2) {
                                dk.n();
                                return;
                            }
                        } else if (z5) {
                            f5 = 0.0f;
                        }
                        f5 = 1.0f;
                    }
                    he0Var2.p(false);
                    Float fValueOf5 = Float.valueOf(f5);
                    xk0 xk0Var13 = (xk0) jd1Var.getValue();
                    he0Var2.W(-1258455321);
                    iOrdinal2 = xk0Var13.ordinal();
                    if (iOrdinal2 == 0) {
                        f6 = 1.0f;
                    } else {
                        if (iOrdinal2 != 1) {
                            if (iOrdinal2 != 2) {
                                dk.n();
                                return;
                            }
                        } else if (!z5) {
                        }
                        f6 = 1.0f;
                    }
                    he0Var2.p(false);
                    Float fValueOf6 = Float.valueOf(f6);
                    r92Var.f();
                    he0Var2.W(2126293195);
                    he0Var2.p(false);
                    p92VarC2 = w92.c(r92Var, fValueOf5, fValueOf6, lz1VarW2, va2Var, he0Var2);
                    lz1 lz1VarW4 = d91.W(d11Var, he0Var2);
                    xk0Var2 = (xk0) jd1Var.getValue();
                    he0Var2.W(-12973394);
                    iArr = f52.a;
                    if (iArr[xk0Var2.ordinal()] == 1) {
                        j2 = j7;
                    } else {
                        j2 = j8;
                    }
                    he0Var2.p(false);
                    dp dpVarE2 = vo.e(j2);
                    zF = he0Var2.f(dpVarE2);
                    objL = he0Var2.L();
                    byte b2 = 7;
                    if (zF) {
                        wgVar = wgVar3;
                    } else {
                        wgVar = wgVar3;
                        if (objL == wgVar) {
                        }
                        va2 va2Var2 = (va2) objL;
                        xk0Var3 = (xk0) wrVar.f();
                        he0Var2.W(-12973394);
                        if (iArr[xk0Var3.ordinal()] == 1) {
                            j3 = j7;
                        } else {
                            j3 = j8;
                        }
                        he0Var2.p(false);
                        vo voVar = new vo(j3);
                        xk0Var4 = (xk0) jd1Var.getValue();
                        he0Var2.W(-12973394);
                        if (iArr[xk0Var4.ordinal()] == 1) {
                            j4 = j7;
                        } else {
                            j4 = j8;
                        }
                        he0Var2.p(false);
                        wgVar2 = wgVar;
                        vo voVar2 = new vo(j4);
                        r92Var.f();
                        he0Var2.W(1954111929);
                        he0Var2.p(false);
                        p92VarC3 = w92.c(r92Var, voVar, voVar2, lz1VarW4, va2Var2, he0Var2);
                        he0Var2.W(-464752477);
                        he0Var2.p(false);
                        dpVarE = vo.e(j5);
                        zF2 = he0Var2.f(dpVarE);
                        objL2 = he0Var2.L();
                        if (zF2 || objL2 == wgVar2) {
                            va2 va2Var3 = new va2(u4.q, new u3(dpVarE, (byte) 7));
                            he0Var2.g0(va2Var3);
                            objL2 = va2Var3;
                        }
                        he0Var2.W(-464752477);
                        he0Var2.p(false);
                        vo voVar3 = new vo(j5);
                        he0Var2.W(-464752477);
                        he0Var2.p(false);
                        vo voVar4 = new vo(j5);
                        r92Var.f();
                        he0Var2.W(1190923886);
                        he0Var2.p(false);
                        p92VarC4 = w92.c(r92Var, voVar3, voVar4, lz1VarW4, (va2) objL2, he0Var2);
                        objL3 = he0Var2.L();
                        if (objL3 == wgVar2) {
                            objL3 = new e52();
                            he0Var2.g0(objL3);
                        }
                        e52Var = (e52) objL3;
                        if (pd0Var == null) {
                            he0Var2.W(-1891724857);
                            he0Var2.p(false);
                            uqVarR = null;
                            p92Var = p92VarC5;
                            z3 = true;
                        } else {
                            he0Var2.W(-1891724856);
                            p92Var = p92VarC5;
                            z3 = true;
                            uqVarR = tm0.R(-1076580032, new d52(k72Var, k72Var2, p92Var, p92VarC4, z4, p92VarC3, pd0Var, e52Var), he0Var2);
                            he0Var2.p(false);
                        }
                        objL4 = he0Var2.L();
                        b = 3;
                        if (objL4 == wgVar2) {
                            v01 v01Var = v01.w;
                            c51 c51Var = new c51(p92VarC, b);
                            ke keVar = jy1.a;
                            h00 h00Var = new h00(c51Var, v01Var);
                            he0Var2.g0(h00Var);
                            objL4 = h00Var;
                        }
                        he0Var2.W(-1890217110);
                        he0Var2.p(false);
                        objL5 = he0Var2.L();
                        if (objL5 == wgVar2) {
                            v01 v01Var2 = v01.w;
                            c51 c51Var2 = new c51(p92VarC2, (byte) 4);
                            ke keVar2 = jy1.a;
                            h00 h00Var2 = new h00(c51Var2, v01Var2);
                            he0Var2.g0(h00Var2);
                            objL5 = h00Var2;
                        }
                        he0Var2.W(-1889500886);
                        he0Var2.p(false);
                        he0Var2.W(-1888924534);
                        he0Var2.p(false);
                        he0Var2.W(-1888749663);
                        he0Var2.p(false);
                        he0Var2.W(-1888469888);
                        he0Var2.p(false);
                        he0Var2.W(-1888176380);
                        he0Var2.p(false);
                        he0Var2.W(-1886778186);
                        objL6 = he0Var2.L();
                        if (objL6 == wgVar2) {
                            objL6 = u71.m(new hx1(0L));
                            he0Var2.g0(objL6);
                        }
                        d31Var = (d31) objL6;
                        uq uqVarR2 = tm0.R(528115858, new c52(d31Var, j52Var, ac1Var, uqVar), he0Var2);
                        g52 g52Var = new g52(new ct0(p92Var, wz1.class, "value", "getValue()Ljava/lang/Object;", 0, (byte) 3));
                        if ((i6 & 7168) != 2048) {
                            z3 = false;
                        }
                        zF3 = z3 | he0Var2.f(p92Var);
                        objL7 = he0Var2.L();
                        if (zF3 || objL7 == wgVar2) {
                            objL7 = new h(j52Var, p92Var, d31Var);
                            he0Var2.g0(objL7);
                        }
                        ib1.b(od0Var, null, uqVarR, null, null, null, null, z, j52Var, g52Var, (kd0) objL7, uqVarR2, null, ac1Var, he0Var2, ((i6 >> 3) & 112) | 6 | ((i4 << 21) & 234881024) | ((i6 << 18) & 1879048192), (57344 & (i4 >> 3)) | 384);
                        he0Var2 = he0Var2;
                        he0Var2.p(false);
                    }
                    va2 va2Var4 = new va2(u4.q, new u3(dpVarE2, b2));
                    he0Var2.g0(va2Var4);
                    objL = va2Var4;
                    va2 va2Var5 = (va2) objL;
                    xk0Var3 = (xk0) wrVar.f();
                    he0Var2.W(-12973394);
                    if (iArr[xk0Var3.ordinal()] == 1) {
                        j3 = j7;
                    } else {
                        j3 = j8;
                    }
                    he0Var2.p(false);
                    vo voVar5 = new vo(j3);
                    xk0Var4 = (xk0) jd1Var.getValue();
                    he0Var2.W(-12973394);
                    if (iArr[xk0Var4.ordinal()] == 1) {
                        j4 = j7;
                    } else {
                        j4 = j8;
                    }
                    he0Var2.p(false);
                    wgVar2 = wgVar;
                    vo voVar6 = new vo(j4);
                    r92Var.f();
                    he0Var2.W(1954111929);
                    he0Var2.p(false);
                    p92VarC3 = w92.c(r92Var, voVar5, voVar6, lz1VarW4, va2Var5, he0Var2);
                    he0Var2.W(-464752477);
                    he0Var2.p(false);
                    dpVarE = vo.e(j5);
                    zF2 = he0Var2.f(dpVarE);
                    objL2 = he0Var2.L();
                    if (zF2) {
                        va2 va2Var6 = new va2(u4.q, new u3(dpVarE, (byte) 7));
                        he0Var2.g0(va2Var6);
                        objL2 = va2Var6;
                    } else {
                        va2 va2Var7 = new va2(u4.q, new u3(dpVarE, (byte) 7));
                        he0Var2.g0(va2Var7);
                        objL2 = va2Var7;
                    }
                    he0Var2.W(-464752477);
                    he0Var2.p(false);
                    vo voVar7 = new vo(j5);
                    he0Var2.W(-464752477);
                    he0Var2.p(false);
                    vo voVar8 = new vo(j5);
                    r92Var.f();
                    he0Var2.W(1190923886);
                    he0Var2.p(false);
                    p92VarC4 = w92.c(r92Var, voVar7, voVar8, lz1VarW4, (va2) objL2, he0Var2);
                    objL3 = he0Var2.L();
                    if (objL3 == wgVar2) {
                        objL3 = new e52();
                        he0Var2.g0(objL3);
                    }
                    e52Var = (e52) objL3;
                    if (pd0Var == null) {
                        he0Var2.W(-1891724857);
                        he0Var2.p(false);
                        uqVarR = null;
                        p92Var = p92VarC5;
                        z3 = true;
                    } else {
                        he0Var2.W(-1891724856);
                        p92Var = p92VarC5;
                        z3 = true;
                        uqVarR = tm0.R(-1076580032, new d52(k72Var, k72Var2, p92Var, p92VarC4, z4, p92VarC3, pd0Var, e52Var), he0Var2);
                        he0Var2.p(false);
                    }
                    objL4 = he0Var2.L();
                    b = 3;
                    if (objL4 == wgVar2) {
                        v01 v01Var3 = v01.w;
                        c51 c51Var3 = new c51(p92VarC, b);
                        ke keVar3 = jy1.a;
                        h00 h00Var3 = new h00(c51Var3, v01Var3);
                        he0Var2.g0(h00Var3);
                        objL4 = h00Var3;
                    }
                    he0Var2.W(-1890217110);
                    he0Var2.p(false);
                    objL5 = he0Var2.L();
                    if (objL5 == wgVar2) {
                        v01 v01Var4 = v01.w;
                        c51 c51Var4 = new c51(p92VarC2, (byte) 4);
                        ke keVar4 = jy1.a;
                        h00 h00Var4 = new h00(c51Var4, v01Var4);
                        he0Var2.g0(h00Var4);
                        objL5 = h00Var4;
                    }
                    he0Var2.W(-1889500886);
                    he0Var2.p(false);
                    he0Var2.W(-1888924534);
                    he0Var2.p(false);
                    he0Var2.W(-1888749663);
                    he0Var2.p(false);
                    he0Var2.W(-1888469888);
                    he0Var2.p(false);
                    he0Var2.W(-1888176380);
                    he0Var2.p(false);
                    he0Var2.W(-1886778186);
                    objL6 = he0Var2.L();
                    if (objL6 == wgVar2) {
                        objL6 = u71.m(new hx1(0L));
                        he0Var2.g0(objL6);
                    }
                    d31Var = (d31) objL6;
                    uq uqVarR3 = tm0.R(528115858, new c52(d31Var, j52Var, ac1Var, uqVar), he0Var2);
                    g52 g52Var2 = new g52(new ct0(p92Var, wz1.class, "value", "getValue()Ljava/lang/Object;", 0, (byte) 3));
                    if ((i6 & 7168) != 2048) {
                        z3 = false;
                    }
                    zF3 = z3 | he0Var2.f(p92Var);
                    objL7 = he0Var2.L();
                    if (zF3) {
                        objL7 = new h(j52Var, p92Var, d31Var);
                        he0Var2.g0(objL7);
                    } else {
                        objL7 = new h(j52Var, p92Var, d31Var);
                        he0Var2.g0(objL7);
                    }
                    ib1.b(od0Var, null, uqVarR, null, null, null, null, z, j52Var, g52Var2, (kd0) objL7, uqVarR3, null, ac1Var, he0Var2, ((i6 >> 3) & 112) | 6 | ((i4 << 21) & 234881024) | ((i6 << 18) & 1879048192), (57344 & (i4 >> 3)) | 384);
                    he0Var2 = he0Var2;
                    he0Var2.p(false);
                } else if (iOrdinal6 != 2) {
                    dk.n();
                    return;
                }
                f4 = 0.0f;
                he0Var2.p(false);
                Float fValueOf7 = Float.valueOf(f4);
                n92VarF = r92Var.f();
                he0Var2.W(-984009111);
                if (n92VarF.b(xk0Var7, xk0Var6)) {
                    lz1VarW3 = lz1VarW2;
                } else {
                    lz1VarW3 = lz1VarW2;
                }
                he0Var2.p(false);
                p92VarC = w92.c(r92Var, fValueOf3, fValueOf7, lz1VarW3, va2Var, he0Var2);
                xk0 xk0Var14 = (xk0) wrVar.f();
                he0Var2.W(-1258455321);
                iOrdinal = xk0Var14.ordinal();
                if (iOrdinal == 0) {
                    f5 = 1.0f;
                } else {
                    if (iOrdinal != 1) {
                        if (iOrdinal != 2) {
                            dk.n();
                            return;
                        }
                    } else if (z5) {
                        f5 = 0.0f;
                    }
                    f5 = 1.0f;
                }
                he0Var2.p(false);
                Float fValueOf8 = Float.valueOf(f5);
                xk0 xk0Var15 = (xk0) jd1Var.getValue();
                he0Var2.W(-1258455321);
                iOrdinal2 = xk0Var15.ordinal();
                if (iOrdinal2 == 0) {
                    f6 = 1.0f;
                } else {
                    if (iOrdinal2 != 1) {
                        if (iOrdinal2 != 2) {
                            dk.n();
                            return;
                        }
                    } else if (!z5) {
                    }
                    f6 = 1.0f;
                }
                he0Var2.p(false);
                Float fValueOf9 = Float.valueOf(f6);
                r92Var.f();
                he0Var2.W(2126293195);
                he0Var2.p(false);
                p92VarC2 = w92.c(r92Var, fValueOf8, fValueOf9, lz1VarW2, va2Var, he0Var2);
                lz1 lz1VarW5 = d91.W(d11Var, he0Var2);
                xk0Var2 = (xk0) jd1Var.getValue();
                he0Var2.W(-12973394);
                iArr = f52.a;
                if (iArr[xk0Var2.ordinal()] == 1) {
                    j2 = j7;
                } else {
                    j2 = j8;
                }
                he0Var2.p(false);
                dp dpVarE3 = vo.e(j2);
                zF = he0Var2.f(dpVarE3);
                objL = he0Var2.L();
                byte b3 = 7;
                if (zF) {
                    wgVar = wgVar3;
                    if (objL == wgVar) {
                    }
                    va2 va2Var8 = (va2) objL;
                    xk0Var3 = (xk0) wrVar.f();
                    he0Var2.W(-12973394);
                    if (iArr[xk0Var3.ordinal()] == 1) {
                        j3 = j7;
                    } else {
                        j3 = j8;
                    }
                    he0Var2.p(false);
                    vo voVar9 = new vo(j3);
                    xk0Var4 = (xk0) jd1Var.getValue();
                    he0Var2.W(-12973394);
                    if (iArr[xk0Var4.ordinal()] == 1) {
                        j4 = j7;
                    } else {
                        j4 = j8;
                    }
                    he0Var2.p(false);
                    wgVar2 = wgVar;
                    vo voVar10 = new vo(j4);
                    r92Var.f();
                    he0Var2.W(1954111929);
                    he0Var2.p(false);
                    p92VarC3 = w92.c(r92Var, voVar9, voVar10, lz1VarW5, va2Var8, he0Var2);
                    he0Var2.W(-464752477);
                    he0Var2.p(false);
                    dpVarE = vo.e(j5);
                    zF2 = he0Var2.f(dpVarE);
                    objL2 = he0Var2.L();
                    if (zF2) {
                        va2 va2Var9 = new va2(u4.q, new u3(dpVarE, (byte) 7));
                        he0Var2.g0(va2Var9);
                        objL2 = va2Var9;
                    } else {
                        va2 va2Var10 = new va2(u4.q, new u3(dpVarE, (byte) 7));
                        he0Var2.g0(va2Var10);
                        objL2 = va2Var10;
                    }
                    he0Var2.W(-464752477);
                    he0Var2.p(false);
                    vo voVar11 = new vo(j5);
                    he0Var2.W(-464752477);
                    he0Var2.p(false);
                    vo voVar12 = new vo(j5);
                    r92Var.f();
                    he0Var2.W(1190923886);
                    he0Var2.p(false);
                    p92VarC4 = w92.c(r92Var, voVar11, voVar12, lz1VarW5, (va2) objL2, he0Var2);
                    objL3 = he0Var2.L();
                    if (objL3 == wgVar2) {
                        objL3 = new e52();
                        he0Var2.g0(objL3);
                    }
                    e52Var = (e52) objL3;
                    if (pd0Var == null) {
                        he0Var2.W(-1891724857);
                        he0Var2.p(false);
                        uqVarR = null;
                        p92Var = p92VarC5;
                        z3 = true;
                    } else {
                        he0Var2.W(-1891724856);
                        p92Var = p92VarC5;
                        z3 = true;
                        uqVarR = tm0.R(-1076580032, new d52(k72Var, k72Var2, p92Var, p92VarC4, z4, p92VarC3, pd0Var, e52Var), he0Var2);
                        he0Var2.p(false);
                    }
                    objL4 = he0Var2.L();
                    b = 3;
                    if (objL4 == wgVar2) {
                        v01 v01Var5 = v01.w;
                        c51 c51Var5 = new c51(p92VarC, b);
                        ke keVar5 = jy1.a;
                        h00 h00Var5 = new h00(c51Var5, v01Var5);
                        he0Var2.g0(h00Var5);
                        objL4 = h00Var5;
                    }
                    he0Var2.W(-1890217110);
                    he0Var2.p(false);
                    objL5 = he0Var2.L();
                    if (objL5 == wgVar2) {
                        v01 v01Var6 = v01.w;
                        c51 c51Var6 = new c51(p92VarC2, (byte) 4);
                        ke keVar6 = jy1.a;
                        h00 h00Var6 = new h00(c51Var6, v01Var6);
                        he0Var2.g0(h00Var6);
                        objL5 = h00Var6;
                    }
                    he0Var2.W(-1889500886);
                    he0Var2.p(false);
                    he0Var2.W(-1888924534);
                    he0Var2.p(false);
                    he0Var2.W(-1888749663);
                    he0Var2.p(false);
                    he0Var2.W(-1888469888);
                    he0Var2.p(false);
                    he0Var2.W(-1888176380);
                    he0Var2.p(false);
                    he0Var2.W(-1886778186);
                    objL6 = he0Var2.L();
                    if (objL6 == wgVar2) {
                        objL6 = u71.m(new hx1(0L));
                        he0Var2.g0(objL6);
                    }
                    d31Var = (d31) objL6;
                    uq uqVarR4 = tm0.R(528115858, new c52(d31Var, j52Var, ac1Var, uqVar), he0Var2);
                    g52 g52Var3 = new g52(new ct0(p92Var, wz1.class, "value", "getValue()Ljava/lang/Object;", 0, (byte) 3));
                    if ((i6 & 7168) != 2048) {
                        z3 = false;
                    }
                    zF3 = z3 | he0Var2.f(p92Var);
                    objL7 = he0Var2.L();
                    if (zF3) {
                        objL7 = new h(j52Var, p92Var, d31Var);
                        he0Var2.g0(objL7);
                    } else {
                        objL7 = new h(j52Var, p92Var, d31Var);
                        he0Var2.g0(objL7);
                    }
                    ib1.b(od0Var, null, uqVarR, null, null, null, null, z, j52Var, g52Var3, (kd0) objL7, uqVarR4, null, ac1Var, he0Var2, ((i6 >> 3) & 112) | 6 | ((i4 << 21) & 234881024) | ((i6 << 18) & 1879048192), (57344 & (i4 >> 3)) | 384);
                    he0Var2 = he0Var2;
                    he0Var2.p(false);
                } else {
                    wgVar = wgVar3;
                }
                va2 va2Var11 = new va2(u4.q, new u3(dpVarE3, b3));
                he0Var2.g0(va2Var11);
                objL = va2Var11;
                va2 va2Var12 = (va2) objL;
                xk0Var3 = (xk0) wrVar.f();
                he0Var2.W(-12973394);
                if (iArr[xk0Var3.ordinal()] == 1) {
                    j3 = j7;
                } else {
                    j3 = j8;
                }
                he0Var2.p(false);
                vo voVar13 = new vo(j3);
                xk0Var4 = (xk0) jd1Var.getValue();
                he0Var2.W(-12973394);
                if (iArr[xk0Var4.ordinal()] == 1) {
                    j4 = j7;
                } else {
                    j4 = j8;
                }
                he0Var2.p(false);
                wgVar2 = wgVar;
                vo voVar14 = new vo(j4);
                r92Var.f();
                he0Var2.W(1954111929);
                he0Var2.p(false);
                p92VarC3 = w92.c(r92Var, voVar13, voVar14, lz1VarW5, va2Var12, he0Var2);
                he0Var2.W(-464752477);
                he0Var2.p(false);
                dpVarE = vo.e(j5);
                zF2 = he0Var2.f(dpVarE);
                objL2 = he0Var2.L();
                if (zF2) {
                    va2 va2Var13 = new va2(u4.q, new u3(dpVarE, (byte) 7));
                    he0Var2.g0(va2Var13);
                    objL2 = va2Var13;
                } else {
                    va2 va2Var14 = new va2(u4.q, new u3(dpVarE, (byte) 7));
                    he0Var2.g0(va2Var14);
                    objL2 = va2Var14;
                }
                he0Var2.W(-464752477);
                he0Var2.p(false);
                vo voVar15 = new vo(j5);
                he0Var2.W(-464752477);
                he0Var2.p(false);
                vo voVar16 = new vo(j5);
                r92Var.f();
                he0Var2.W(1190923886);
                he0Var2.p(false);
                p92VarC4 = w92.c(r92Var, voVar15, voVar16, lz1VarW5, (va2) objL2, he0Var2);
                objL3 = he0Var2.L();
                if (objL3 == wgVar2) {
                    objL3 = new e52();
                    he0Var2.g0(objL3);
                }
                e52Var = (e52) objL3;
                if (pd0Var == null) {
                    he0Var2.W(-1891724857);
                    he0Var2.p(false);
                    uqVarR = null;
                    p92Var = p92VarC5;
                    z3 = true;
                } else {
                    he0Var2.W(-1891724856);
                    p92Var = p92VarC5;
                    z3 = true;
                    uqVarR = tm0.R(-1076580032, new d52(k72Var, k72Var2, p92Var, p92VarC4, z4, p92VarC3, pd0Var, e52Var), he0Var2);
                    he0Var2.p(false);
                }
                objL4 = he0Var2.L();
                b = 3;
                if (objL4 == wgVar2) {
                    v01 v01Var7 = v01.w;
                    c51 c51Var7 = new c51(p92VarC, b);
                    ke keVar7 = jy1.a;
                    h00 h00Var7 = new h00(c51Var7, v01Var7);
                    he0Var2.g0(h00Var7);
                    objL4 = h00Var7;
                }
                he0Var2.W(-1890217110);
                he0Var2.p(false);
                objL5 = he0Var2.L();
                if (objL5 == wgVar2) {
                    v01 v01Var8 = v01.w;
                    c51 c51Var8 = new c51(p92VarC2, (byte) 4);
                    ke keVar8 = jy1.a;
                    h00 h00Var8 = new h00(c51Var8, v01Var8);
                    he0Var2.g0(h00Var8);
                    objL5 = h00Var8;
                }
                he0Var2.W(-1889500886);
                he0Var2.p(false);
                he0Var2.W(-1888924534);
                he0Var2.p(false);
                he0Var2.W(-1888749663);
                he0Var2.p(false);
                he0Var2.W(-1888469888);
                he0Var2.p(false);
                he0Var2.W(-1888176380);
                he0Var2.p(false);
                he0Var2.W(-1886778186);
                objL6 = he0Var2.L();
                if (objL6 == wgVar2) {
                    objL6 = u71.m(new hx1(0L));
                    he0Var2.g0(objL6);
                }
                d31Var = (d31) objL6;
                uq uqVarR5 = tm0.R(528115858, new c52(d31Var, j52Var, ac1Var, uqVar), he0Var2);
                g52 g52Var4 = new g52(new ct0(p92Var, wz1.class, "value", "getValue()Ljava/lang/Object;", 0, (byte) 3));
                if ((i6 & 7168) != 2048) {
                    z3 = false;
                }
                zF3 = z3 | he0Var2.f(p92Var);
                objL7 = he0Var2.L();
                if (zF3) {
                    objL7 = new h(j52Var, p92Var, d31Var);
                    he0Var2.g0(objL7);
                } else {
                    objL7 = new h(j52Var, p92Var, d31Var);
                    he0Var2.g0(objL7);
                }
                ib1.b(od0Var, null, uqVarR, null, null, null, null, z, j52Var, g52Var4, (kd0) objL7, uqVarR5, null, ac1Var, he0Var2, ((i6 >> 3) & 112) | 6 | ((i4 << 21) & 234881024) | ((i6 << 18) & 1879048192), (57344 & (i4 >> 3)) | 384);
                he0Var2 = he0Var2;
                he0Var2.p(false);
            } else {
                wrVar = wrVar2;
            }
            f4 = 1.0f;
            he0Var2.p(false);
            Float fValueOf10 = Float.valueOf(f4);
            n92VarF = r92Var.f();
            he0Var2.W(-984009111);
            if (n92VarF.b(xk0Var7, xk0Var6)) {
                lz1VarW3 = lz1VarW2;
            } else {
                lz1VarW3 = lz1VarW2;
            }
            he0Var2.p(false);
            p92VarC = w92.c(r92Var, fValueOf3, fValueOf10, lz1VarW3, va2Var, he0Var2);
            xk0 xk0Var16 = (xk0) wrVar.f();
            he0Var2.W(-1258455321);
            iOrdinal = xk0Var16.ordinal();
            if (iOrdinal == 0) {
                f5 = 1.0f;
            } else {
                if (iOrdinal != 1) {
                    if (iOrdinal != 2) {
                        dk.n();
                        return;
                    }
                } else if (z5) {
                    f5 = 0.0f;
                }
                f5 = 1.0f;
            }
            he0Var2.p(false);
            Float fValueOf11 = Float.valueOf(f5);
            xk0 xk0Var17 = (xk0) jd1Var.getValue();
            he0Var2.W(-1258455321);
            iOrdinal2 = xk0Var17.ordinal();
            if (iOrdinal2 == 0) {
                f6 = 1.0f;
            } else {
                if (iOrdinal2 != 1) {
                    if (iOrdinal2 != 2) {
                        dk.n();
                        return;
                    }
                } else if (!z5) {
                }
                f6 = 1.0f;
            }
            he0Var2.p(false);
            Float fValueOf12 = Float.valueOf(f6);
            r92Var.f();
            he0Var2.W(2126293195);
            he0Var2.p(false);
            p92VarC2 = w92.c(r92Var, fValueOf11, fValueOf12, lz1VarW2, va2Var, he0Var2);
            lz1 lz1VarW6 = d91.W(d11Var, he0Var2);
            xk0Var2 = (xk0) jd1Var.getValue();
            he0Var2.W(-12973394);
            iArr = f52.a;
            if (iArr[xk0Var2.ordinal()] == 1) {
                j2 = j7;
            } else {
                j2 = j8;
            }
            he0Var2.p(false);
            dp dpVarE4 = vo.e(j2);
            zF = he0Var2.f(dpVarE4);
            objL = he0Var2.L();
            byte b4 = 7;
            if (zF) {
                wgVar = wgVar3;
                if (objL == wgVar) {
                }
                va2 va2Var15 = (va2) objL;
                xk0Var3 = (xk0) wrVar.f();
                he0Var2.W(-12973394);
                if (iArr[xk0Var3.ordinal()] == 1) {
                    j3 = j7;
                } else {
                    j3 = j8;
                }
                he0Var2.p(false);
                vo voVar17 = new vo(j3);
                xk0Var4 = (xk0) jd1Var.getValue();
                he0Var2.W(-12973394);
                if (iArr[xk0Var4.ordinal()] == 1) {
                    j4 = j7;
                } else {
                    j4 = j8;
                }
                he0Var2.p(false);
                wgVar2 = wgVar;
                vo voVar18 = new vo(j4);
                r92Var.f();
                he0Var2.W(1954111929);
                he0Var2.p(false);
                p92VarC3 = w92.c(r92Var, voVar17, voVar18, lz1VarW6, va2Var15, he0Var2);
                he0Var2.W(-464752477);
                he0Var2.p(false);
                dpVarE = vo.e(j5);
                zF2 = he0Var2.f(dpVarE);
                objL2 = he0Var2.L();
                if (zF2) {
                    va2 va2Var16 = new va2(u4.q, new u3(dpVarE, (byte) 7));
                    he0Var2.g0(va2Var16);
                    objL2 = va2Var16;
                } else {
                    va2 va2Var17 = new va2(u4.q, new u3(dpVarE, (byte) 7));
                    he0Var2.g0(va2Var17);
                    objL2 = va2Var17;
                }
                he0Var2.W(-464752477);
                he0Var2.p(false);
                vo voVar19 = new vo(j5);
                he0Var2.W(-464752477);
                he0Var2.p(false);
                vo voVar110 = new vo(j5);
                r92Var.f();
                he0Var2.W(1190923886);
                he0Var2.p(false);
                p92VarC4 = w92.c(r92Var, voVar19, voVar110, lz1VarW6, (va2) objL2, he0Var2);
                objL3 = he0Var2.L();
                if (objL3 == wgVar2) {
                    objL3 = new e52();
                    he0Var2.g0(objL3);
                }
                e52Var = (e52) objL3;
                if (pd0Var == null) {
                    he0Var2.W(-1891724857);
                    he0Var2.p(false);
                    uqVarR = null;
                    p92Var = p92VarC5;
                    z3 = true;
                } else {
                    he0Var2.W(-1891724856);
                    p92Var = p92VarC5;
                    z3 = true;
                    uqVarR = tm0.R(-1076580032, new d52(k72Var, k72Var2, p92Var, p92VarC4, z4, p92VarC3, pd0Var, e52Var), he0Var2);
                    he0Var2.p(false);
                }
                objL4 = he0Var2.L();
                b = 3;
                if (objL4 == wgVar2) {
                    v01 v01Var9 = v01.w;
                    c51 c51Var9 = new c51(p92VarC, b);
                    ke keVar9 = jy1.a;
                    h00 h00Var9 = new h00(c51Var9, v01Var9);
                    he0Var2.g0(h00Var9);
                    objL4 = h00Var9;
                }
                he0Var2.W(-1890217110);
                he0Var2.p(false);
                objL5 = he0Var2.L();
                if (objL5 == wgVar2) {
                    v01 v01Var10 = v01.w;
                    c51 c51Var10 = new c51(p92VarC2, (byte) 4);
                    ke keVar10 = jy1.a;
                    h00 h00Var10 = new h00(c51Var10, v01Var10);
                    he0Var2.g0(h00Var10);
                    objL5 = h00Var10;
                }
                he0Var2.W(-1889500886);
                he0Var2.p(false);
                he0Var2.W(-1888924534);
                he0Var2.p(false);
                he0Var2.W(-1888749663);
                he0Var2.p(false);
                he0Var2.W(-1888469888);
                he0Var2.p(false);
                he0Var2.W(-1888176380);
                he0Var2.p(false);
                he0Var2.W(-1886778186);
                objL6 = he0Var2.L();
                if (objL6 == wgVar2) {
                    objL6 = u71.m(new hx1(0L));
                    he0Var2.g0(objL6);
                }
                d31Var = (d31) objL6;
                uq uqVarR6 = tm0.R(528115858, new c52(d31Var, j52Var, ac1Var, uqVar), he0Var2);
                g52 g52Var5 = new g52(new ct0(p92Var, wz1.class, "value", "getValue()Ljava/lang/Object;", 0, (byte) 3));
                if ((i6 & 7168) != 2048) {
                    z3 = false;
                }
                zF3 = z3 | he0Var2.f(p92Var);
                objL7 = he0Var2.L();
                if (zF3) {
                    objL7 = new h(j52Var, p92Var, d31Var);
                    he0Var2.g0(objL7);
                } else {
                    objL7 = new h(j52Var, p92Var, d31Var);
                    he0Var2.g0(objL7);
                }
                ib1.b(od0Var, null, uqVarR, null, null, null, null, z, j52Var, g52Var5, (kd0) objL7, uqVarR6, null, ac1Var, he0Var2, ((i6 >> 3) & 112) | 6 | ((i4 << 21) & 234881024) | ((i6 << 18) & 1879048192), (57344 & (i4 >> 3)) | 384);
                he0Var2 = he0Var2;
                he0Var2.p(false);
            } else {
                wgVar = wgVar3;
            }
            va2 va2Var18 = new va2(u4.q, new u3(dpVarE4, b4));
            he0Var2.g0(va2Var18);
            objL = va2Var18;
            va2 va2Var19 = (va2) objL;
            xk0Var3 = (xk0) wrVar.f();
            he0Var2.W(-12973394);
            if (iArr[xk0Var3.ordinal()] == 1) {
                j3 = j7;
            } else {
                j3 = j8;
            }
            he0Var2.p(false);
            vo voVar111 = new vo(j3);
            xk0Var4 = (xk0) jd1Var.getValue();
            he0Var2.W(-12973394);
            if (iArr[xk0Var4.ordinal()] == 1) {
                j4 = j7;
            } else {
                j4 = j8;
            }
            he0Var2.p(false);
            wgVar2 = wgVar;
            vo voVar112 = new vo(j4);
            r92Var.f();
            he0Var2.W(1954111929);
            he0Var2.p(false);
            p92VarC3 = w92.c(r92Var, voVar111, voVar112, lz1VarW6, va2Var19, he0Var2);
            he0Var2.W(-464752477);
            he0Var2.p(false);
            dpVarE = vo.e(j5);
            zF2 = he0Var2.f(dpVarE);
            objL2 = he0Var2.L();
            if (zF2) {
                va2 va2Var110 = new va2(u4.q, new u3(dpVarE, (byte) 7));
                he0Var2.g0(va2Var110);
                objL2 = va2Var110;
            } else {
                va2 va2Var111 = new va2(u4.q, new u3(dpVarE, (byte) 7));
                he0Var2.g0(va2Var111);
                objL2 = va2Var111;
            }
            he0Var2.W(-464752477);
            he0Var2.p(false);
            vo voVar113 = new vo(j5);
            he0Var2.W(-464752477);
            he0Var2.p(false);
            vo voVar114 = new vo(j5);
            r92Var.f();
            he0Var2.W(1190923886);
            he0Var2.p(false);
            p92VarC4 = w92.c(r92Var, voVar113, voVar114, lz1VarW6, (va2) objL2, he0Var2);
            objL3 = he0Var2.L();
            if (objL3 == wgVar2) {
                objL3 = new e52();
                he0Var2.g0(objL3);
            }
            e52Var = (e52) objL3;
            if (pd0Var == null) {
                he0Var2.W(-1891724857);
                he0Var2.p(false);
                uqVarR = null;
                p92Var = p92VarC5;
                z3 = true;
            } else {
                he0Var2.W(-1891724856);
                p92Var = p92VarC5;
                z3 = true;
                uqVarR = tm0.R(-1076580032, new d52(k72Var, k72Var2, p92Var, p92VarC4, z4, p92VarC3, pd0Var, e52Var), he0Var2);
                he0Var2.p(false);
            }
            objL4 = he0Var2.L();
            b = 3;
            if (objL4 == wgVar2) {
                v01 v01Var11 = v01.w;
                c51 c51Var11 = new c51(p92VarC, b);
                ke keVar11 = jy1.a;
                h00 h00Var11 = new h00(c51Var11, v01Var11);
                he0Var2.g0(h00Var11);
                objL4 = h00Var11;
            }
            he0Var2.W(-1890217110);
            he0Var2.p(false);
            objL5 = he0Var2.L();
            if (objL5 == wgVar2) {
                v01 v01Var12 = v01.w;
                c51 c51Var12 = new c51(p92VarC2, (byte) 4);
                ke keVar12 = jy1.a;
                h00 h00Var12 = new h00(c51Var12, v01Var12);
                he0Var2.g0(h00Var12);
                objL5 = h00Var12;
            }
            he0Var2.W(-1889500886);
            he0Var2.p(false);
            he0Var2.W(-1888924534);
            he0Var2.p(false);
            he0Var2.W(-1888749663);
            he0Var2.p(false);
            he0Var2.W(-1888469888);
            he0Var2.p(false);
            he0Var2.W(-1888176380);
            he0Var2.p(false);
            he0Var2.W(-1886778186);
            objL6 = he0Var2.L();
            if (objL6 == wgVar2) {
                objL6 = u71.m(new hx1(0L));
                he0Var2.g0(objL6);
            }
            d31Var = (d31) objL6;
            uq uqVarR7 = tm0.R(528115858, new c52(d31Var, j52Var, ac1Var, uqVar), he0Var2);
            g52 g52Var6 = new g52(new ct0(p92Var, wz1.class, "value", "getValue()Ljava/lang/Object;", 0, (byte) 3));
            if ((i6 & 7168) != 2048) {
                z3 = false;
            }
            zF3 = z3 | he0Var2.f(p92Var);
            objL7 = he0Var2.L();
            if (zF3) {
                objL7 = new h(j52Var, p92Var, d31Var);
                he0Var2.g0(objL7);
            } else {
                objL7 = new h(j52Var, p92Var, d31Var);
                he0Var2.g0(objL7);
            }
            ib1.b(od0Var, null, uqVarR, null, null, null, null, z, j52Var, g52Var6, (kd0) objL7, uqVarR7, null, ac1Var, he0Var2, ((i6 >> 3) & 112) | 6 | ((i4 << 21) & 234881024) | ((i6 << 18) & 1879048192), (57344 & (i4 >> 3)) | 384);
            he0Var2 = he0Var2;
            he0Var2.p(false);
        } else {
            he0Var2.R();
        }
        el1 el1VarR = he0Var2.r();
        if (el1VarR != null) {
            el1VarR.d = new od0() { // from class: z42
                @Override // defpackage.od0
                public final Object g(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    t61.a(charSequence, od0Var, j52Var, pd0Var, z, z2, f21Var, ac1Var, w42Var, uqVar, (he0) obj, ib1.v(i | 1), ib1.v(i2));
                    return nc2.a;
                }
            };
        }
    }

    public static final void b(long j, k72 k72Var, uq uqVar, he0 he0Var, final int i) {
        he0 he0Var2;
        final uq uqVar2;
        final k72 k72Var2;
        final long j2;
        he0Var.X(396611577);
        int i2 = (he0Var.e(j) ? 4 : 2) | i | (he0Var.f(k72Var) ? 32 : 16);
        if ((i & 384) == 0) {
            i2 |= he0Var.h(uqVar) ? 256 : 128;
        }
        if (he0Var.O(i2 & 1, (i2 & 147) != 146)) {
            he0Var2 = he0Var;
            ra1.a(j, k72Var, uqVar, he0Var2, i2 & 1022);
            j2 = j;
            k72Var2 = k72Var;
            uqVar2 = uqVar;
        } else {
            he0Var2 = he0Var;
            uqVar2 = uqVar;
            k72Var2 = k72Var;
            j2 = j;
            he0Var2.R();
        }
        el1 el1VarR = he0Var2.r();
        if (el1VarR != null) {
            el1VarR.d = new od0() { // from class: a52
                @Override // defpackage.od0
                public final Object g(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    t61.b(j2, k72Var2, uqVar2, (he0) obj, ib1.v(i | 1));
                    return nc2.a;
                }
            };
        }
    }

    public static final d31 d(qk1 qk1Var, he0 he0Var) {
        Object value = qk1Var.f.getValue();
        Object obj = r50.f;
        boolean zH = he0Var.h(obj) | he0Var.h(qk1Var);
        Object objL = he0Var.L();
        gv gvVar = null;
        Object obj2 = fs.a;
        if (zH || objL == obj2) {
            objL = new my1(obj, qk1Var, gvVar, (byte) 0);
            he0Var.g0(objL);
        }
        od0 od0Var = (od0) objL;
        Object objL2 = he0Var.L();
        if (objL2 == obj2) {
            objL2 = u71.m(value);
            he0Var.g0(objL2);
        }
        d31 d31Var = (d31) objL2;
        boolean zH2 = he0Var.h(od0Var);
        Object objL3 = he0Var.L();
        if (zH2 || objL3 == obj2) {
            objL3 = new ky1(od0Var, d31Var, gvVar, (byte) 1);
            he0Var.g0(objL3);
        }
        qk.f(qk1Var, obj, (od0) objL3, he0Var);
        return d31Var;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static k82 e(String str) {
        str.getClass();
        int iHashCode = str.hashCode();
        if (iHashCode != 79201641) {
            if (iHashCode != 79923350) {
                switch (iHashCode) {
                    case -503070503:
                        if (str.equals("TLSv1.1")) {
                            return k82.i;
                        }
                        break;
                    case -503070502:
                        if (str.equals("TLSv1.2")) {
                            return k82.h;
                        }
                        break;
                    case -503070501:
                        if (str.equals("TLSv1.3")) {
                            return k82.g;
                        }
                        break;
                }
            } else if (str.equals("TLSv1")) {
                return k82.j;
            }
        } else if (str.equals("SSLv3")) {
            return k82.k;
        }
        dk.i("Unexpected TLS version: ".concat(str));
        return null;
    }

    public static final int f(mp1 mp1Var, String str) {
        int iJ = u71.j(mp1Var, str);
        if (iJ >= 0) {
            return iJ;
        }
        int columnCount = mp1Var.getColumnCount();
        ArrayList arrayList = new ArrayList(columnCount);
        for (int i = 0; i < columnCount; i++) {
            arrayList.add(mp1Var.getColumnName(i));
        }
        throw new IllegalArgumentException("Column '" + str + "' does not exist. Available columns: [" + oo.l0(arrayList, null, null, null, null, 63) + ']');
    }

    public static final nh g(j52 j52Var) {
        if (j52Var instanceof j52) {
            return o3.r;
        }
        throw new IllegalArgumentException("Unknown position: " + j52Var);
    }

    public static final tt1 h(Object obj) {
        if (obj != tm0.n) {
            return (tt1) obj;
        }
        dk.t("Does not contain segment");
        return null;
    }

    public static final yw i(lf2 lf2Var) {
        return lf2Var instanceof bg0 ? ((bg0) lf2Var).e() : ww.b;
    }

    public static final if2 j(lf2 lf2Var) {
        return lf2Var instanceof bg0 ? ((bg0) lf2Var).d() : iz.b;
    }

    public static final boolean k(Object obj) {
        return obj == tm0.n;
    }

    public static final o01 l(nz nzVar, int i) {
        o01 o01Var = ((o01) nzVar).f.k;
        if (o01Var == null || (o01Var.i & i) == 0) {
            return null;
        }
        while (o01Var != null) {
            int i2 = o01Var.h;
            if ((i2 & 2) != 0) {
                return null;
            }
            if ((i2 & i) != 0) {
                return o01Var;
            }
            o01Var = o01Var.k;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:113:0x02af  */
    /* JADX WARN: Code duplicated, block: B:201:0x0195 A[EDGE_INSN: B:201:0x0195->B:68:0x0195 BREAK  A[LOOP:0: B:7:0x003c->B:66:0x0173], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:0x0171 A[DONT_INVERT, PHI: r6 r20 r21 r22 r23 r24 r25 r26 r27 r28 r29
  0x0171: PHI (r6v7 y5) = (r6v6 y5), (r6v8 y5) binds: [B:8:0x004b, B:64:0x016f] A[DONT_GENERATE, DONT_INLINE]
  0x0171: PHI (r20v6 boolean) = (r20v5 boolean), (r20v7 boolean) binds: [B:8:0x004b, B:64:0x016f] A[DONT_GENERATE, DONT_INLINE]
  0x0171: PHI (r21v5 l82) = (r21v4 l82), (r21v6 l82) binds: [B:8:0x004b, B:64:0x016f] A[DONT_GENERATE, DONT_INLINE]
  0x0171: PHI (r22v9 xb) = (r22v8 xb), (r22v10 xb) binds: [B:8:0x004b, B:64:0x016f] A[DONT_GENERATE, DONT_INLINE]
  0x0171: PHI (r23v15 w6) = (r23v14 w6), (r23v16 w6) binds: [B:8:0x004b, B:64:0x016f] A[DONT_GENERATE, DONT_INLINE]
  0x0171: PHI (r24v6 tu) = (r24v5 tu), (r24v7 tu) binds: [B:8:0x004b, B:64:0x016f] A[DONT_GENERATE, DONT_INLINE]
  0x0171: PHI (r25v6 java.lang.Boolean) = (r25v5 java.lang.Boolean), (r25v7 java.lang.Boolean) binds: [B:8:0x004b, B:64:0x016f] A[DONT_GENERATE, DONT_INLINE]
  0x0171: PHI (r26v6 oo1) = (r26v5 oo1), (r26v7 oo1) binds: [B:8:0x004b, B:64:0x016f] A[DONT_GENERATE, DONT_INLINE]
  0x0171: PHI (r27v6 boolean) = (r27v5 boolean), (r27v7 boolean) binds: [B:8:0x004b, B:64:0x016f] A[DONT_GENERATE, DONT_INLINE]
  0x0171: PHI (r28v6 boolean) = (r28v5 boolean), (r28v7 boolean) binds: [B:8:0x004b, B:64:0x016f] A[DONT_GENERATE, DONT_INLINE]
  0x0171: PHI (r29v6 java.lang.Integer) = (r29v5 java.lang.Integer), (r29v7 java.lang.Integer) binds: [B:8:0x004b, B:64:0x016f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:66:0x0173 A[LOOP:0: B:7:0x003c->B:66:0x0173, LOOP_END] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v44 */
    /* JADX WARN: Type inference failed for: r13v45 */
    /* JADX WARN: Type inference failed for: r13v46 */
    /* JADX WARN: Type inference failed for: r13v5, types: [boolean] */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r23v2 */
    /* JADX WARN: Type inference failed for: r23v3 */
    /* JADX WARN: Type inference failed for: r23v4 */
    /* JADX WARN: Type inference failed for: r23v5 */
    /* JADX WARN: Type inference failed for: r23v6 */
    /* JADX WARN: Type inference failed for: r23v7 */
    /* JADX WARN: Type inference failed for: r38v0, types: [android.view.ViewStructure] */
    public static final void m(ViewStructure viewStructure, dr0 dr0Var, AutofillId autofillId, String str, tl1 tl1Var) {
        long j;
        long j2;
        char c;
        long j3;
        boolean zBooleanValue;
        l82 l82Var;
        xb xbVar;
        w6 w6Var;
        y5 y5Var;
        boolean z;
        tu tuVar;
        Boolean bool;
        oo1 oo1Var;
        boolean z2;
        Integer num;
        int i;
        List list;
        Integer numValueOf;
        ?? r13;
        ?? r14;
        String[] strArrY;
        String[] strArrY2;
        long[] jArr;
        Object[] objArr;
        int i2;
        long[] jArr2;
        Object[] objArr2;
        l82 l82Var2;
        xb xbVar2;
        w6 w6Var2;
        av1 av1Var = xu1.a;
        av1 av1Var2 = ou1.a;
        pu1 pu1VarW = dr0Var.w();
        int i3 = 8;
        if (pu1VarW != null) {
            x21 x21Var = pu1VarW.f;
            Object[] objArr3 = x21Var.b;
            j = 128;
            Object[] objArr4 = x21Var.c;
            long[] jArr3 = x21Var.a;
            int length = jArr3.length - 2;
            if (length >= 0) {
                zBooleanValue = true;
                int i4 = 0;
                y5Var = null;
                j2 = 255;
                z = false;
                l82Var2 = null;
                xbVar2 = null;
                w6Var2 = null;
                tuVar = null;
                bool = null;
                oo1Var = null;
                z2 = false;
                num = null;
                c = 7;
                while (true) {
                    long j4 = jArr3[i4];
                    j3 = -9187201950435737472L;
                    if ((((~j4) << 7) & j4 & (-9187201950435737472L)) == -9187201950435737472L) {
                        if (i4 != length) {
                            break;
                            break;
                        }
                        i4++;
                    } else {
                        int i5 = 8 - ((~(i4 - length)) >>> 31);
                        for (int i6 = 0; i6 < i5; i6++) {
                            if ((j4 & 255) < 128) {
                                int i7 = (i4 << 3) + i6;
                                Object obj = objArr3[i7];
                                Object obj2 = objArr4[i7];
                                av1 av1Var3 = (av1) obj;
                                if (sm.d(av1Var3, xu1.s)) {
                                    obj2.getClass();
                                    y5Var = (y5) obj2;
                                } else if (sm.d(av1Var3, xu1.a)) {
                                    obj2.getClass();
                                    String str2 = (String) oo.h0((List) obj2);
                                    if (str2 != null) {
                                        viewStructure.setContentDescription(str2);
                                    }
                                } else if (sm.d(av1Var3, xu1.r)) {
                                    obj2.getClass();
                                    tuVar = (tu) obj2;
                                } else if (sm.d(av1Var3, xu1.t)) {
                                    obj2.getClass();
                                    w6Var2 = (w6) obj2;
                                } else if (sm.d(av1Var3, xu1.G)) {
                                    obj2.getClass();
                                    xbVar2 = (xb) obj2;
                                } else if (sm.d(av1Var3, xu1.l)) {
                                    obj2.getClass();
                                    viewStructure.setFocused(((Boolean) obj2).booleanValue());
                                } else if (sm.d(av1Var3, xu1.P)) {
                                    obj2.getClass();
                                    num = (Integer) obj2;
                                } else if (sm.d(av1Var3, xu1.L)) {
                                    z2 = true;
                                } else if (sm.d(av1Var3, xu1.o)) {
                                    obj2.getClass();
                                    zBooleanValue = ((Boolean) obj2).booleanValue();
                                } else if (sm.d(av1Var3, xu1.z)) {
                                    obj2.getClass();
                                    oo1Var = (oo1) obj2;
                                } else if (sm.d(av1Var3, xu1.J)) {
                                    obj2.getClass();
                                    bool = (Boolean) obj2;
                                } else if (sm.d(av1Var3, xu1.K)) {
                                    obj2.getClass();
                                    l82Var2 = (l82) obj2;
                                } else if (sm.d(av1Var3, ou1.b)) {
                                    viewStructure.setClickable(true);
                                } else if (sm.d(av1Var3, ou1.c)) {
                                    viewStructure.setLongClickable(true);
                                } else if (sm.d(av1Var3, ou1.w)) {
                                    viewStructure.setFocusable(true);
                                } else if (sm.d(av1Var3, ou1.k)) {
                                    z = true;
                                }
                            }
                            j4 >>= 8;
                        }
                        if (i5 != 8) {
                            break;
                        } else if (i4 != length) {
                            break;
                        } else {
                            i4++;
                        }
                    }
                }
            } else {
                j2 = 255;
                c = 7;
                j3 = -9187201950435737472L;
                zBooleanValue = true;
                y5Var = null;
                z = false;
                l82Var2 = null;
                xbVar2 = null;
                w6Var2 = null;
                tuVar = null;
                bool = null;
                oo1Var = null;
                z2 = false;
                num = null;
            }
            l82Var = l82Var2;
            xbVar = xbVar2;
            w6Var = w6Var2;
        } else {
            j = 128;
            j2 = 255;
            c = 7;
            j3 = -9187201950435737472L;
            zBooleanValue = true;
            l82Var = null;
            xbVar = null;
            w6Var = null;
            y5Var = null;
            z = false;
            tuVar = null;
            bool = null;
            oo1Var = null;
            z2 = false;
            num = null;
        }
        pu1 pu1VarW2 = dr0Var.w();
        if (pu1VarW2 != null && pu1VarW2.h && !pu1VarW2.i) {
            pu1 pu1Var = new pu1();
            pu1Var.h = pu1VarW2.h;
            pu1Var.i = pu1VarW2.i;
            pu1Var.f.k(pu1VarW2.f);
            q21 q21Var = new q21(((f31) ((o21) dr0Var.n()).g).h);
            q21Var.c(dr0Var.n());
            while (q21Var.i()) {
                dr0 dr0Var2 = (dr0) q21Var.k(q21Var.b - 1);
                pu1 pu1VarW3 = dr0Var2.w();
                if (pu1VarW3 != null && !pu1VarW3.h) {
                    pu1Var.c(pu1VarW3);
                    if (!pu1VarW3.i) {
                        q21Var.c(dr0Var2.n());
                    }
                }
            }
            pu1VarW2 = pu1Var;
        }
        if (pu1VarW2 != null) {
            x21 x21Var2 = pu1VarW2.f;
            Object[] objArr5 = x21Var2.b;
            Object[] objArr6 = x21Var2.c;
            long[] jArr4 = x21Var2.a;
            int length2 = jArr4.length - 2;
            if (length2 >= 0) {
                int i8 = 1;
                int i9 = 0;
                list = null;
                while (true) {
                    long j5 = jArr4[i9];
                    int i10 = i3;
                    List list2 = list;
                    if ((((~j5) << c) & j5 & j3) != j3) {
                        int i11 = 8 - ((~(i9 - length2)) >>> 31);
                        i = i8;
                        list = list2;
                        int i12 = 0;
                        while (i12 < i11) {
                            if ((j5 & j2) < j) {
                                int i13 = (i9 << 3) + i12;
                                Object obj3 = objArr5[i13];
                                Object obj4 = objArr6[i13];
                                jArr2 = jArr4;
                                av1 av1Var4 = (av1) obj3;
                                objArr2 = objArr5;
                                if (sm.d(av1Var4, xu1.j)) {
                                    viewStructure.setEnabled(false);
                                } else if (sm.d(av1Var4, xu1.C)) {
                                    obj4.getClass();
                                    list = (List) obj4;
                                }
                            } else {
                                jArr2 = jArr4;
                                objArr2 = objArr5;
                            }
                            j5 >>= i10;
                            i12++;
                            objArr5 = objArr2;
                            jArr4 = jArr2;
                        }
                        jArr = jArr4;
                        objArr = objArr5;
                        i2 = i10;
                        if (i11 != i2) {
                            break;
                        }
                    } else {
                        jArr = jArr4;
                        objArr = objArr5;
                        i = i8;
                        i2 = i10;
                        list = list2;
                    }
                    if (i9 == length2) {
                        break;
                    }
                    i9++;
                    i3 = i2;
                    i8 = i;
                    objArr5 = objArr;
                    jArr4 = jArr;
                }
            } else {
                i = 1;
                list = null;
            }
        } else {
            i = 1;
            list = null;
        }
        Integer numValueOf2 = Integer.valueOf(dr0Var.g);
        if (dr0Var.u() == null) {
            numValueOf2 = null;
        }
        int iIntValue = numValueOf2 != null ? numValueOf2.intValue() : -1;
        viewStructure.setAutofillId(autofillId, iIntValue);
        viewStructure.setId(iIntValue, str, null, null);
        if (y5Var != null) {
            numValueOf = Integer.valueOf(y5Var.a);
        } else if (z) {
            numValueOf = Integer.valueOf(i);
        } else {
            numValueOf = l82Var != null ? 2 : null;
        }
        if (numValueOf != null) {
            viewStructure.setAutofillType(numValueOf.intValue());
        }
        if (xbVar != null) {
            String strV = xbVar.g;
            if (strV.length() >= 5000) {
                strV = (Character.isHighSurrogate(strV.charAt(4999)) && Character.isLowSurrogate(strV.charAt(5000))) ? p02.V(strV, 4999) : p02.V(strV, 5000);
            }
            viewStructure.setAutofillValue(AutofillValue.forText(strV));
        }
        if (w6Var != null) {
            viewStructure.setAutofillValue(w6Var.a);
        }
        if (tuVar != null && (strArrY2 = tx.Y(tuVar)) != null) {
            viewStructure.setAutofillHints(strArrY2);
        }
        tl1Var.b.g(dr0Var.g, new bi1(viewStructure));
        if (bool != null) {
            viewStructure.setSelected(bool.booleanValue());
        }
        if (l82Var != null) {
            ?? r15 = i;
            viewStructure.setCheckable(r15);
            viewStructure.setChecked(l82Var == l82.f ? r15 == true ? 1 : 0 : false);
            r14 = r15;
        } else {
            r13 = i;
            if (bool != null) {
                r14 = r13;
                viewStructure.setCheckable(r13);
                viewStructure.setChecked(bool.booleanValue());
                r14 = r13;
            }
        }
        r14 = r13;
        tu.a.getClass();
        ?? r23 = (z2 || ((tuVar == null || (strArrY = tx.Y(tuVar)) == null || kf.m0(strArrY, (String) kf.k0(tx.Y(su.b))) < 0) ? 0 : r14) != 0) ? r14 : 0;
        viewStructure.setDataIsSensitive((r23 != 0 || zBooleanValue) ? r14 : 0);
        viewStructure.setVisibility(((s61) dr0Var.J.e).Z0() ? 4 : 0);
        if (list != null) {
            int size = list.size();
            String str3 = "";
            for (int i14 = 0; i14 < size; i14++) {
                str3 = str3 + ((xb) list.get(i14)).g + '\n';
            }
            viewStructure.setText(str3);
            viewStructure.setClassName("android.widget.TextView");
        }
        if (((o21) dr0Var.n()).isEmpty() && oo1Var != null) {
            viewStructure.setClassName("android.widget.Button");
        }
        if (z) {
            viewStructure.setClassName("android.widget.EditText");
            if (Build.VERSION.SDK_INT >= 28 && num != null) {
                viewStructure.setMaxTextLength(num.intValue());
            }
            if (r23 != 0) {
                viewStructure.setInputType(129);
            }
        }
    }

    public static final Object n(lr1 lr1Var, lr1 lr1Var2, od0 od0Var) throws Throwable {
        Object zpVar;
        Object objS;
        try {
            wa2.f(2, od0Var);
            zpVar = od0Var.g(lr1Var2, lr1Var);
        } catch (Throwable th) {
            zpVar = new zp(th, false);
        }
        sw swVar = sw.f;
        if (zpVar == swVar || (objS = lr1Var.S(zpVar)) == np0.k) {
            return swVar;
        }
        if (objS instanceof zp) {
            throw ((zp) objS).a;
        }
        return np0.Q(objS);
    }

    public static final Rect o(bm0 bm0Var) {
        return new Rect(bm0Var.a, bm0Var.b, bm0Var.c, bm0Var.d);
    }

    public static final RectF p(rl1 rl1Var) {
        return new RectF(rl1Var.a, rl1Var.b, rl1Var.c, rl1Var.d);
    }

    public static final rl1 q(RectF rectF) {
        return new rl1(rectF.left, rectF.top, rectF.right, rectF.bottom);
    }

    public void c(zm1 zm1Var, Object obj) {
        y11 y11Var = (y11) obj;
        if (y11Var != null) {
            ((ArrayList) zm1Var.i.i).add(y11Var);
        }
    }

    public int hashCode() {
        switch (this.a) {
            case 6:
                return toString().hashCode();
            default:
                return super.hashCode();
        }
    }

    public String toString() {
        switch (this.a) {
            case 6:
                String strC = bm1.a(getClass()).c();
                strC.getClass();
                return strC;
            default:
                return super.toString();
        }
    }
}
