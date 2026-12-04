package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import java.lang.annotation.Annotation;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ib1 {
    public ib1() {
        new ConcurrentHashMap();
    }

    public static final void a(final String str, final kd0 kd0Var, final p01 p01Var, boolean z, k72 k72Var, final od0 od0Var, cg2 cg2Var, vp0 vp0Var, up0 up0Var, final boolean z2, int i, int i2, jw1 jw1Var, w42 w42Var, he0 he0Var, final int i3, final int i4) {
        cg2 cg2Var2;
        int i5;
        final boolean z3;
        final k72 k72Var2;
        final vp0 vp0Var2;
        final up0 up0Var2;
        final int i6;
        final int i7;
        final jw1 jw1Var2;
        final w42 w42Var2;
        final cg2 cg2Var3;
        k72 k72Var3;
        cg2 cg2Var4;
        jw1 jw1VarA;
        w42 w42VarQ;
        vp0 vp0Var3;
        boolean z4;
        up0 up0Var3;
        up0 up0Var4;
        long j;
        boolean z5;
        he0Var.X(1901501544);
        int i8 = i3 | (he0Var.f(str) ? 4 : 2) | 918645760;
        int i9 = i4 & 16384;
        if (i9 != 0) {
            i5 = 12610998;
            cg2Var2 = cg2Var;
        } else {
            cg2Var2 = cg2Var;
            i5 = (he0Var.f(cg2Var2) ? (char) 16384 : (char) 8192) | 3510;
        }
        if (he0Var.O(i8 & 1, ((i8 & 306783379) == 306783378 && ((i5 | 840630272) & 306783379) == 306783378) ? false : true)) {
            he0Var.T();
            if ((i3 & 1) == 0 || he0Var.y()) {
                k72Var3 = (k72) he0Var.j(t62.a);
                cg2 cg2Var5 = i9 != 0 ? v01.C : cg2Var2;
                int i10 = z2 ? 1 : Integer.MAX_VALUE;
                cg2Var4 = cg2Var5;
                i6 = i10;
                jw1VarA = ow1.a(yi.h, he0Var);
                w42VarQ = v01.q(he0Var);
                vp0Var3 = vp0.a;
                z4 = true;
                i7 = 1;
                up0Var3 = up0.a;
            } else {
                he0Var.R();
                z4 = z;
                k72Var3 = k72Var;
                vp0Var3 = vp0Var;
                up0Var3 = up0Var;
                i6 = i;
                i7 = i2;
                jw1VarA = jw1Var;
                cg2Var4 = cg2Var2;
                w42VarQ = w42Var;
            }
            he0Var.q();
            he0Var.W(1310051731);
            Object objL = he0Var.L();
            if (objL == fs.a) {
                objL = new f21();
                he0Var.g0(objL);
            }
            f21 f21Var = (f21) objL;
            he0Var.p(false);
            he0Var.W(1981927842);
            long jB = k72Var3.b();
            if (jB != 16) {
                z5 = false;
                up0Var4 = up0Var3;
            } else {
                boolean zBooleanValue = ((Boolean) yi.j(f21Var, he0Var, 0).getValue()).booleanValue();
                if (z4) {
                    up0Var4 = up0Var3;
                    j = zBooleanValue ? w42VarQ.a : w42VarQ.b;
                } else {
                    up0Var4 = up0Var3;
                    j = w42VarQ.c;
                }
                jB = j;
                z5 = false;
            }
            long j2 = jB;
            he0Var.p(z5);
            up0Var2 = up0Var4;
            vp0Var2 = vp0Var3;
            wi2.a(f72.a.a(w42VarQ.k), tm0.R(1874034984, new hb1(p01Var, od0Var, w42VarQ, str, kd0Var, z4, k72Var3.d(new k72(j2, 0L, null, 0L, 0, 0L, 16777214)), vp0Var2, up0Var2, z2, i6, i7, cg2Var4, f21Var, jw1VarA), he0Var), he0Var, 56);
            k72Var2 = k72Var3;
            w42Var2 = w42VarQ;
            z3 = z4;
            cg2Var3 = cg2Var4;
            jw1Var2 = jw1VarA;
        } else {
            he0Var.R();
            z3 = z;
            k72Var2 = k72Var;
            vp0Var2 = vp0Var;
            up0Var2 = up0Var;
            i6 = i;
            i7 = i2;
            jw1Var2 = jw1Var;
            w42Var2 = w42Var;
            cg2Var3 = cg2Var2;
        }
        el1 el1VarR = he0Var.r();
        if (el1VarR != null) {
            el1VarR.d = new od0(str, kd0Var, p01Var, z3, k72Var2, od0Var, cg2Var3, vp0Var2, up0Var2, z2, i6, i7, jw1Var2, w42Var2, i3, i4) { // from class: eb1
                public final /* synthetic */ String f;
                public final /* synthetic */ kd0 g;
                public final /* synthetic */ p01 h;
                public final /* synthetic */ boolean i;
                public final /* synthetic */ k72 j;
                public final /* synthetic */ od0 k;
                public final /* synthetic */ cg2 l;
                public final /* synthetic */ vp0 m;
                public final /* synthetic */ up0 n;
                public final /* synthetic */ boolean o;
                public final /* synthetic */ int p;
                public final /* synthetic */ boolean q;
                public final /* synthetic */ jw1 r;
                public final /* synthetic */ w42 s;
                public final /* synthetic */ int t;

                /* JADX WARN: Multi-variable type inference failed */
                {
                    this.t = i4;
                }

                @Override // defpackage.od0
                public final Object g(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iV = ib1.v(1573297);
                    String str2 = this.f;
                    kd0 kd0Var2 = this.g;
                    p01 p01Var2 = this.h;
                    boolean z6 = this.i;
                    k72 k72Var4 = this.j;
                    od0 od0Var2 = this.k;
                    cg2 cg2Var6 = this.l;
                    vp0 vp0Var4 = this.m;
                    up0 up0Var5 = this.n;
                    boolean z7 = this.o;
                    int i11 = this.p;
                    boolean z8 = this.q;
                    jw1 jw1Var3 = this.r;
                    w42 w42Var3 = this.s;
                    int i12 = this.t;
                    ib1.a(str2, kd0Var2, p01Var2, z6, k72Var4, od0Var2, cg2Var6, vp0Var4, up0Var5, z7, i11, z8 ? 1 : 0, jw1Var3, w42Var3, (he0) obj, iV, i12);
                    return nc2.a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:167:0x027d  */
    /* JADX WARN: Code duplicated, block: B:169:0x02a7  */
    /* JADX WARN: Code duplicated, block: B:170:0x02ab  */
    /* JADX WARN: Code duplicated, block: B:175:0x02c6  */
    /* JADX WARN: Code duplicated, block: B:177:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:179:0x02ee  */
    /* JADX WARN: Code duplicated, block: B:181:0x0315  */
    /* JADX WARN: Code duplicated, block: B:182:0x0319  */
    /* JADX WARN: Code duplicated, block: B:187:0x0334  */
    /* JADX WARN: Code duplicated, block: B:190:0x0352  */
    /* JADX WARN: Code duplicated, block: B:193:0x0366  */
    /* JADX WARN: Code duplicated, block: B:195:0x036c  */
    /* JADX WARN: Code duplicated, block: B:197:0x0370  */
    /* JADX WARN: Code duplicated, block: B:199:0x0376  */
    /* JADX WARN: Code duplicated, block: B:202:0x037e  */
    /* JADX WARN: Code duplicated, block: B:204:0x03b8  */
    /* JADX WARN: Code duplicated, block: B:205:0x03bc  */
    /* JADX WARN: Code duplicated, block: B:210:0x03d7  */
    /* JADX WARN: Code duplicated, block: B:212:0x03f3  */
    /* JADX WARN: Code duplicated, block: B:214:0x0405  */
    /* JADX WARN: Code duplicated, block: B:216:0x043d  */
    /* JADX WARN: Code duplicated, block: B:217:0x0441  */
    /* JADX WARN: Code duplicated, block: B:222:0x045c  */
    /* JADX WARN: Code duplicated, block: B:225:0x047c  */
    /* JADX WARN: Code duplicated, block: B:228:0x0492  */
    /* JADX WARN: Code duplicated, block: B:229:0x0495  */
    /* JADX WARN: Code duplicated, block: B:232:0x049c  */
    /* JADX WARN: Code duplicated, block: B:235:0x04a4  */
    /* JADX WARN: Code duplicated, block: B:236:0x04c6  */
    /* JADX WARN: Code duplicated, block: B:239:0x04f4  */
    /* JADX WARN: Code duplicated, block: B:240:0x04f8  */
    /* JADX WARN: Code duplicated, block: B:245:0x0513  */
    /* JADX WARN: Code duplicated, block: B:248:0x052c  */
    /* JADX WARN: Code duplicated, block: B:250:0x0537  */
    /* JADX WARN: Code duplicated, block: B:252:0x053b  */
    /* JADX WARN: Code duplicated, block: B:255:0x0544  */
    /* JADX WARN: Code duplicated, block: B:257:0x0548  */
    /* JADX WARN: Code duplicated, block: B:261:0x0551  */
    /* JADX WARN: Code duplicated, block: B:263:0x0555  */
    /* JADX WARN: Code duplicated, block: B:266:0x0591  */
    /* JADX WARN: Code duplicated, block: B:267:0x0595  */
    /* JADX WARN: Code duplicated, block: B:270:0x05a2  */
    /* JADX WARN: Code duplicated, block: B:272:0x05b0  */
    /* JADX WARN: Code duplicated, block: B:274:0x05cc  */
    /* JADX WARN: Code duplicated, block: B:276:0x05da  */
    /* JADX WARN: Code duplicated, block: B:278:0x0616  */
    /* JADX WARN: Code duplicated, block: B:279:0x061a  */
    /* JADX WARN: Code duplicated, block: B:284:0x0635  */
    /* JADX WARN: Code duplicated, block: B:286:0x0651  */
    public static final void b(final od0 od0Var, pd0 pd0Var, od0 od0Var2, final od0 od0Var3, final od0 od0Var4, final od0 od0Var5, od0 od0Var6, final boolean z, final j52 j52Var, final g52 g52Var, final kd0 kd0Var, final uq uqVar, od0 od0Var7, ac1 ac1Var, he0 he0Var, final int i, final int i2) {
        int i3;
        boolean z2;
        int i4;
        od0 od0Var8;
        pd0 pd0Var2;
        od0 od0Var9;
        final od0 od0Var10;
        he0 he0Var2;
        ph phVar;
        float f;
        he0 he0Var3;
        ph phVar2;
        ua uaVar;
        j01 j01Var;
        boolean z3;
        float fO;
        float fN;
        ph phVar3;
        boolean z4;
        od0 od0Var11;
        float f2;
        p01 p01VarM;
        pd0 pd0Var3;
        int iO;
        od0 od0Var12;
        od0 od0Var13;
        boolean z5;
        int iO2;
        Object obj;
        boolean z6;
        Object objL;
        int iO3;
        int iO4;
        int iO5;
        int iO6;
        int iO7;
        od0 od0Var14 = od0Var6;
        ac1 ac1Var2 = ac1Var;
        ph phVar4 = o3.k;
        ph phVar5 = o3.g;
        he0Var.X(753699262);
        int i5 = i & 6;
        m01 m01Var = m01.a;
        if (i5 == 0) {
            i3 = i | (he0Var.f(m01Var) ? 4 : 2);
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= he0Var.h(od0Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= he0Var.h(pd0Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= he0Var.h(od0Var2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= he0Var.h(od0Var3) ? 16384 : 8192;
        }
        if ((i & 196608) == 0) {
            i3 |= he0Var.h(od0Var4) ? 131072 : 65536;
        }
        if ((i & 1572864) == 0) {
            i3 |= he0Var.h(od0Var5) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i3 |= he0Var.h(od0Var14) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            z2 = z;
            i3 |= he0Var.g(z2) ? 67108864 : 33554432;
        } else {
            z2 = z;
        }
        if ((i & 805306368) == 0) {
            i3 |= he0Var.f(j52Var) ? 536870912 : 268435456;
        }
        if ((i2 & 6) == 0) {
            i4 = i2 | ((i2 & 8) == 0 ? he0Var.f(g52Var) : he0Var.h(g52Var) ? 4 : 2);
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= he0Var.h(kd0Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= he0Var.h(uqVar) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= he0Var.h(od0Var7) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i4 |= he0Var.f(ac1Var2) ? 16384 : 8192;
        }
        int i6 = i4;
        if (he0Var.O(i3 & 1, ((i3 & 306783379) == 306783378 && (i6 & 9363) == 9362) ? false : true)) {
            float f3 = ((h20) he0Var.j(lm0.c)).f;
            if (Float.isNaN(f3)) {
                f3 = 0.0f;
            }
            float f4 = (f3 - 24.0f) / 2.0f;
            if (f4 < 0.0f) {
                f4 = 0.0f;
            }
            int i7 = i6 & 14;
            boolean zC = ((i3 & 234881024) == 67108864) | ((i6 & 112) == 32) | ((i3 & 1879048192) == 536870912) | (i7 == 4 || ((i6 & 8) != 0 && he0Var.f(g52Var))) | ((i6 & 57344) == 16384) | he0Var.c(f4);
            Object objL2 = he0Var.L();
            wg wgVar = fs.a;
            if (zC || objL2 == wgVar) {
                phVar = phVar4;
                boolean z7 = z2;
                he0 he0Var4 = he0Var;
                f = f4;
                kb1 kb1Var = new kb1(kd0Var, z7, j52Var, g52Var, ac1Var2, f);
                he0Var4.g0(kb1Var);
                objL2 = kb1Var;
                he0Var3 = he0Var4;
            } else {
                phVar = phVar4;
                he0Var3 = he0Var;
                f = f4;
            }
            kb1 kb1Var2 = (kb1) objL2;
            mq0 mq0Var = (mq0) he0Var3.j(xs.n);
            int iO8 = sm.o(he0Var3);
            xe1 xe1VarL = he0Var3.l();
            p01 p01VarI = to1.I(he0Var3, r19);
            zr.d.getClass();
            float f5 = f;
            ws wsVar = yr.b;
            he0Var3.Z();
            if (he0Var3.S) {
                he0Var3.k(wsVar);
            } else {
                he0Var3.j0();
            }
            ua uaVar2 = yr.e;
            dw1.z(uaVar2, he0Var3, kb1Var2);
            ua uaVar3 = yr.d;
            dw1.z(uaVar3, he0Var3, xe1VarL);
            ua uaVar4 = yr.f;
            if (he0Var3.S) {
                phVar2 = r18;
            } else {
                phVar2 = phVar5;
                if (!sm.d(he0Var3.L(), Integer.valueOf(iO8))) {
                }
                uaVar = yr.c;
                dw1.z(uaVar, he0Var3, p01VarI);
                uqVar.g(he0Var3, Integer.valueOf((i6 >> 6) & 14));
                j01Var = j01.a;
                if (od0Var3 != null) {
                    he0Var3.W(2145628269);
                    p01 p01VarC = wa2.x(m01Var, "Leading").c(j01Var);
                    cz0 cz0VarC = gj.c(phVar, false);
                    iO7 = sm.o(he0Var3);
                    xe1 xe1VarL2 = he0Var3.l();
                    p01 p01VarI2 = to1.I(he0Var3, p01VarC);
                    he0Var3.Z();
                    if (he0Var3.S) {
                        he0Var3.k(wsVar);
                    } else {
                        he0Var3.j0();
                    }
                    dw1.z(uaVar2, he0Var3, cz0VarC);
                    dw1.z(uaVar3, he0Var3, xe1VarL2);
                    if (he0Var3.S || !sm.d(he0Var3.L(), Integer.valueOf(iO7))) {
                        hz1.s(iO7, he0Var3, iO7, uaVar4);
                    }
                    dw1.z(uaVar, he0Var3, p01VarI2);
                    od0Var3.g(he0Var3, Integer.valueOf((i3 >> 12) & 14));
                    he0Var3.p(true);
                    z3 = false;
                    he0Var3.p(false);
                } else {
                    z3 = false;
                    he0Var3.W(2145874285);
                    he0Var3.p(false);
                }
                if (od0Var4 != null) {
                    he0Var3.W(2145917003);
                    p01 p01VarC2 = wa2.x(r19, "Trailing").c(j01Var);
                    cz0 cz0VarC2 = gj.c(phVar, z3);
                    iO6 = sm.o(he0Var3);
                    xe1 xe1VarL3 = he0Var3.l();
                    p01 p01VarI3 = to1.I(he0Var3, p01VarC2);
                    he0Var3.Z();
                    if (he0Var3.S) {
                        he0Var3.k(wsVar);
                    } else {
                        he0Var3.j0();
                    }
                    dw1.z(uaVar2, he0Var3, cz0VarC2);
                    dw1.z(uaVar3, he0Var3, xe1VarL3);
                    if (he0Var3.S || !sm.d(he0Var3.L(), Integer.valueOf(iO6))) {
                        hz1.s(iO6, he0Var3, iO6, uaVar4);
                    }
                    dw1.z(uaVar, he0Var3, p01VarI3);
                    od0Var4.g(he0Var3, Integer.valueOf((i3 >> 15) & 14));
                    he0Var3.p(true);
                    he0Var3.p(false);
                } else {
                    he0Var3.W(2146164941);
                    he0Var3.p(z3);
                }
                ac1Var2 = ac1Var;
                fO = qk.o(ac1Var2, mq0Var);
                fN = qk.n(ac1Var2, mq0Var);
                if (od0Var3 != null) {
                    fO -= f5;
                    if (fO < 0.0f) {
                        fO = 0.0f;
                    }
                }
                if (od0Var4 != null) {
                    fN -= f5;
                    if (fN < 0.0f) {
                        fN = 0.0f;
                    }
                }
                if (od0Var5 != null) {
                    he0Var3.W(2146868920);
                    p01 p01VarM2 = qk.M(jx1.g(jx1.c(wa2.x(r19, "Prefix"), 24.0f, Float.NaN)), fO, 0.0f, 2.0f, 10);
                    phVar3 = phVar2;
                    cz0 cz0VarC3 = gj.c(phVar3, false);
                    iO5 = sm.o(he0Var3);
                    xe1 xe1VarL4 = he0Var3.l();
                    p01 p01VarI4 = to1.I(he0Var3, p01VarM2);
                    he0Var3.Z();
                    if (he0Var3.S) {
                        he0Var3.k(wsVar);
                    } else {
                        he0Var3.j0();
                    }
                    dw1.z(uaVar2, he0Var3, cz0VarC3);
                    dw1.z(uaVar3, he0Var3, xe1VarL4);
                    if (he0Var3.S || !sm.d(he0Var3.L(), Integer.valueOf(iO5))) {
                        hz1.s(iO5, he0Var3, iO5, uaVar4);
                    }
                    dw1.z(uaVar, he0Var3, p01VarI4);
                    od0Var5.g(he0Var3, Integer.valueOf((i3 >> 18) & 14));
                    he0Var3.p(true);
                    z4 = false;
                    he0Var3.p(false);
                } else {
                    phVar3 = phVar2;
                    z4 = false;
                    he0Var3.W(2147196621);
                    he0Var3.p(false);
                }
                if (od0Var6 != null) {
                    he0Var3.W(2147239866);
                    p01 p01VarM3 = qk.M(jx1.g(jx1.c(wa2.x(r19, "Suffix"), 24.0f, Float.NaN)), 2.0f, 0.0f, fN, 10);
                    cz0 cz0VarC4 = gj.c(phVar3, z4);
                    iO4 = sm.o(he0Var3);
                    xe1 xe1VarL5 = he0Var3.l();
                    p01 p01VarI5 = to1.I(he0Var3, p01VarM3);
                    he0Var3.Z();
                    if (he0Var3.S) {
                        he0Var3.k(wsVar);
                    } else {
                        he0Var3.j0();
                    }
                    dw1.z(uaVar2, he0Var3, cz0VarC4);
                    dw1.z(uaVar3, he0Var3, xe1VarL5);
                    if (he0Var3.S || !sm.d(he0Var3.L(), Integer.valueOf(iO4))) {
                        hz1.s(iO4, he0Var3, iO4, uaVar4);
                    }
                    dw1.z(uaVar, he0Var3, p01VarI5);
                    od0 od0Var15 = od0Var6;
                    od0Var15.g(he0Var3, Integer.valueOf((i3 >> 21) & 14));
                    he0Var3.p(true);
                    he0Var3.p(false);
                    od0Var11 = od0Var15;
                } else {
                    od0Var11 = od0Var6;
                    he0Var3.W(-2147401651);
                    he0Var3.p(z4);
                }
                p01 p01VarG = jx1.g(jx1.c(r19, 24.0f, Float.NaN));
                if (od0Var5 == null) {
                    f2 = fO;
                } else {
                    f2 = 0.0f;
                }
                if (od0Var11 != null) {
                    fN = 0.0f;
                }
                p01VarM = qk.M(p01VarG, f2, 0.0f, fN, 10);
                if (pd0Var != null) {
                    he0Var3.W(-2147031666);
                    pd0 pd0Var4 = pd0Var;
                    pd0Var4.d(wa2.x(r19, "Hint").c(p01VarM), he0Var3, Integer.valueOf((i3 >> 3) & 112));
                    he0Var3.p(false);
                    pd0Var3 = pd0Var4;
                } else {
                    pd0Var3 = pd0Var;
                    he0Var3.W(-2146940371);
                    he0Var3.p(false);
                }
                p01 p01VarC3 = wa2.x(r19, "TextField").c(p01VarM);
                cz0 cz0VarC5 = gj.c(phVar3, true);
                iO = sm.o(he0Var3);
                xe1 xe1VarL6 = he0Var3.l();
                p01 p01VarI6 = to1.I(he0Var3, p01VarC3);
                he0Var3.Z();
                if (he0Var3.S) {
                    he0Var3.k(wsVar);
                } else {
                    he0Var3.j0();
                }
                dw1.z(uaVar2, he0Var3, cz0VarC5);
                dw1.z(uaVar3, he0Var3, xe1VarL6);
                if (he0Var3.S || !sm.d(he0Var3.L(), Integer.valueOf(iO))) {
                    hz1.s(iO, he0Var3, iO, uaVar4);
                }
                dw1.z(uaVar, he0Var3, p01VarI6);
                od0Var.g(he0Var3, Integer.valueOf((i3 >> 3) & 14));
                he0Var3.p(true);
                if (od0Var2 != null) {
                    he0Var3.W(-2146287790);
                    if (i7 != 4) {
                        if ((i6 & 8) != 0) {
                            obj = g52Var;
                            if (he0Var3.h(obj)) {
                            }
                            objL = he0Var3.L();
                            if (z6 || objL == wgVar) {
                                objL = new v8(obj, (byte) 22);
                                he0Var3.g0(objL);
                            }
                            p01 p01VarC4 = wa2.x(jx1.g(p5.J(r19, new yl(objL, (byte) 6))), "Label").c(r19);
                            cz0 cz0VarC6 = gj.c(phVar3, false);
                            iO3 = sm.o(he0Var3);
                            xe1 xe1VarL7 = he0Var3.l();
                            p01 p01VarI7 = to1.I(he0Var3, p01VarC4);
                            he0Var3.Z();
                            if (he0Var3.S) {
                                he0Var3.k(wsVar);
                            } else {
                                he0Var3.j0();
                            }
                            dw1.z(uaVar2, he0Var3, cz0VarC6);
                            dw1.z(uaVar3, he0Var3, xe1VarL7);
                            if (he0Var3.S || !sm.d(he0Var3.L(), Integer.valueOf(iO3))) {
                                hz1.s(iO3, he0Var3, iO3, uaVar4);
                            }
                            dw1.z(uaVar, he0Var3, p01VarI7);
                            od0 od0Var16 = od0Var2;
                            od0Var16.g(he0Var3, Integer.valueOf((i3 >> 9) & 14));
                            he0Var3.p(true);
                            he0Var3.p(false);
                            od0Var12 = od0Var16;
                        } else {
                            obj = g52Var;
                        }
                        z6 = false;
                        objL = he0Var3.L();
                        if (z6) {
                            objL = new v8(obj, (byte) 22);
                            he0Var3.g0(objL);
                        } else {
                            objL = new v8(obj, (byte) 22);
                            he0Var3.g0(objL);
                        }
                        p01 p01VarC5 = wa2.x(jx1.g(p5.J(r19, new yl(objL, (byte) 6))), "Label").c(r19);
                        cz0 cz0VarC7 = gj.c(phVar3, false);
                        iO3 = sm.o(he0Var3);
                        xe1 xe1VarL8 = he0Var3.l();
                        p01 p01VarI8 = to1.I(he0Var3, p01VarC5);
                        he0Var3.Z();
                        if (he0Var3.S) {
                            he0Var3.k(wsVar);
                        } else {
                            he0Var3.j0();
                        }
                        dw1.z(uaVar2, he0Var3, cz0VarC7);
                        dw1.z(uaVar3, he0Var3, xe1VarL8);
                        if (he0Var3.S) {
                            hz1.s(iO3, he0Var3, iO3, uaVar4);
                        } else {
                            hz1.s(iO3, he0Var3, iO3, uaVar4);
                        }
                        dw1.z(uaVar, he0Var3, p01VarI8);
                        od0 od0Var17 = od0Var2;
                        od0Var17.g(he0Var3, Integer.valueOf((i3 >> 9) & 14));
                        he0Var3.p(true);
                        he0Var3.p(false);
                        od0Var12 = od0Var17;
                    } else {
                        obj = g52Var;
                    }
                    z6 = true;
                    objL = he0Var3.L();
                    if (z6) {
                        objL = new v8(obj, (byte) 22);
                        he0Var3.g0(objL);
                    } else {
                        objL = new v8(obj, (byte) 22);
                        he0Var3.g0(objL);
                    }
                    p01 p01VarC6 = wa2.x(jx1.g(p5.J(r19, new yl(objL, (byte) 6))), "Label").c(r19);
                    cz0 cz0VarC8 = gj.c(phVar3, false);
                    iO3 = sm.o(he0Var3);
                    xe1 xe1VarL9 = he0Var3.l();
                    p01 p01VarI9 = to1.I(he0Var3, p01VarC6);
                    he0Var3.Z();
                    if (he0Var3.S) {
                        he0Var3.k(wsVar);
                    } else {
                        he0Var3.j0();
                    }
                    dw1.z(uaVar2, he0Var3, cz0VarC8);
                    dw1.z(uaVar3, he0Var3, xe1VarL9);
                    if (he0Var3.S) {
                        hz1.s(iO3, he0Var3, iO3, uaVar4);
                    } else {
                        hz1.s(iO3, he0Var3, iO3, uaVar4);
                    }
                    dw1.z(uaVar, he0Var3, p01VarI9);
                    od0 od0Var18 = od0Var2;
                    od0Var18.g(he0Var3, Integer.valueOf((i3 >> 9) & 14));
                    he0Var3.p(true);
                    he0Var3.p(false);
                    od0Var12 = od0Var18;
                } else {
                    od0Var12 = od0Var2;
                    he0Var3.W(-2145892819);
                    he0Var3.p(false);
                }
                if (od0Var7 != null) {
                    he0Var3.W(-2145844304);
                    p01 p01VarJ = qk.J(jx1.g(jx1.c(wa2.x(r19, "Supporting"), 16.0f, Float.NaN)), new cc1(16.0f, 4.0f, 16.0f, 0.0f));
                    cz0 cz0VarC9 = gj.c(phVar3, false);
                    iO2 = sm.o(he0Var3);
                    xe1 xe1VarL10 = he0Var3.l();
                    p01 p01VarI10 = to1.I(he0Var3, p01VarJ);
                    he0Var3.Z();
                    if (he0Var3.S) {
                        he0Var3.k(wsVar);
                    } else {
                        he0Var3.j0();
                    }
                    dw1.z(uaVar2, he0Var3, cz0VarC9);
                    dw1.z(uaVar3, he0Var3, xe1VarL10);
                    if (he0Var3.S || !sm.d(he0Var3.L(), Integer.valueOf(iO2))) {
                        hz1.s(iO2, he0Var3, iO2, uaVar4);
                    }
                    dw1.z(uaVar, he0Var3, p01VarI10);
                    od0 od0Var19 = od0Var7;
                    od0Var19.g(he0Var3, Integer.valueOf((i6 >> 9) & 14));
                    z5 = true;
                    he0Var3.p(true);
                    he0Var3.p(false);
                    od0Var13 = od0Var19;
                } else {
                    od0Var13 = od0Var7;
                    z5 = true;
                    he0Var3.W(-2145508915);
                    he0Var3.p(false);
                }
                he0Var3.p(z5);
                he0Var2 = he0Var3;
                od0Var9 = od0Var12;
                od0Var10 = od0Var11;
                pd0Var2 = pd0Var3;
                od0Var8 = od0Var13;
            }
            hz1.s(iO8, he0Var3, iO8, uaVar4);
            uaVar = yr.c;
            dw1.z(uaVar, he0Var3, p01VarI);
            uqVar.g(he0Var3, Integer.valueOf((i6 >> 6) & 14));
            j01Var = j01.a;
            if (od0Var3 != null) {
                he0Var3.W(2145628269);
                p01 p01VarC7 = wa2.x(m01Var, "Leading").c(j01Var);
                cz0 cz0VarC10 = gj.c(phVar, false);
                iO7 = sm.o(he0Var3);
                xe1 xe1VarL11 = he0Var3.l();
                p01 p01VarI11 = to1.I(he0Var3, p01VarC7);
                he0Var3.Z();
                if (he0Var3.S) {
                    he0Var3.k(wsVar);
                } else {
                    he0Var3.j0();
                }
                dw1.z(uaVar2, he0Var3, cz0VarC10);
                dw1.z(uaVar3, he0Var3, xe1VarL11);
                if (he0Var3.S) {
                    hz1.s(iO7, he0Var3, iO7, uaVar4);
                } else {
                    hz1.s(iO7, he0Var3, iO7, uaVar4);
                }
                dw1.z(uaVar, he0Var3, p01VarI11);
                od0Var3.g(he0Var3, Integer.valueOf((i3 >> 12) & 14));
                he0Var3.p(true);
                z3 = false;
                he0Var3.p(false);
            } else {
                z3 = false;
                he0Var3.W(2145874285);
                he0Var3.p(false);
            }
            if (od0Var4 != null) {
                he0Var3.W(2145917003);
                p01 p01VarC8 = wa2.x(r19, "Trailing").c(j01Var);
                cz0 cz0VarC11 = gj.c(phVar, z3);
                iO6 = sm.o(he0Var3);
                xe1 xe1VarL12 = he0Var3.l();
                p01 p01VarI12 = to1.I(he0Var3, p01VarC8);
                he0Var3.Z();
                if (he0Var3.S) {
                    he0Var3.k(wsVar);
                } else {
                    he0Var3.j0();
                }
                dw1.z(uaVar2, he0Var3, cz0VarC11);
                dw1.z(uaVar3, he0Var3, xe1VarL12);
                if (he0Var3.S) {
                    hz1.s(iO6, he0Var3, iO6, uaVar4);
                } else {
                    hz1.s(iO6, he0Var3, iO6, uaVar4);
                }
                dw1.z(uaVar, he0Var3, p01VarI12);
                od0Var4.g(he0Var3, Integer.valueOf((i3 >> 15) & 14));
                he0Var3.p(true);
                he0Var3.p(false);
            } else {
                he0Var3.W(2146164941);
                he0Var3.p(z3);
            }
            ac1Var2 = ac1Var;
            fO = qk.o(ac1Var2, mq0Var);
            fN = qk.n(ac1Var2, mq0Var);
            if (od0Var3 != null) {
                fO -= f5;
                if (fO < 0.0f) {
                    fO = 0.0f;
                }
            }
            if (od0Var4 != null) {
                fN -= f5;
                if (fN < 0.0f) {
                    fN = 0.0f;
                }
            }
            if (od0Var5 != null) {
                he0Var3.W(2146868920);
                p01 p01VarM4 = qk.M(jx1.g(jx1.c(wa2.x(r19, "Prefix"), 24.0f, Float.NaN)), fO, 0.0f, 2.0f, 10);
                phVar3 = phVar2;
                cz0 cz0VarC12 = gj.c(phVar3, false);
                iO5 = sm.o(he0Var3);
                xe1 xe1VarL13 = he0Var3.l();
                p01 p01VarI13 = to1.I(he0Var3, p01VarM4);
                he0Var3.Z();
                if (he0Var3.S) {
                    he0Var3.k(wsVar);
                } else {
                    he0Var3.j0();
                }
                dw1.z(uaVar2, he0Var3, cz0VarC12);
                dw1.z(uaVar3, he0Var3, xe1VarL13);
                if (he0Var3.S) {
                    hz1.s(iO5, he0Var3, iO5, uaVar4);
                } else {
                    hz1.s(iO5, he0Var3, iO5, uaVar4);
                }
                dw1.z(uaVar, he0Var3, p01VarI13);
                od0Var5.g(he0Var3, Integer.valueOf((i3 >> 18) & 14));
                he0Var3.p(true);
                z4 = false;
                he0Var3.p(false);
            } else {
                phVar3 = phVar2;
                z4 = false;
                he0Var3.W(2147196621);
                he0Var3.p(false);
            }
            if (od0Var6 != null) {
                he0Var3.W(2147239866);
                p01 p01VarM5 = qk.M(jx1.g(jx1.c(wa2.x(r19, "Suffix"), 24.0f, Float.NaN)), 2.0f, 0.0f, fN, 10);
                cz0 cz0VarC13 = gj.c(phVar3, z4);
                iO4 = sm.o(he0Var3);
                xe1 xe1VarL14 = he0Var3.l();
                p01 p01VarI14 = to1.I(he0Var3, p01VarM5);
                he0Var3.Z();
                if (he0Var3.S) {
                    he0Var3.k(wsVar);
                } else {
                    he0Var3.j0();
                }
                dw1.z(uaVar2, he0Var3, cz0VarC13);
                dw1.z(uaVar3, he0Var3, xe1VarL14);
                if (he0Var3.S) {
                    hz1.s(iO4, he0Var3, iO4, uaVar4);
                } else {
                    hz1.s(iO4, he0Var3, iO4, uaVar4);
                }
                dw1.z(uaVar, he0Var3, p01VarI14);
                od0 od0Var110 = od0Var6;
                od0Var110.g(he0Var3, Integer.valueOf((i3 >> 21) & 14));
                he0Var3.p(true);
                he0Var3.p(false);
                od0Var11 = od0Var110;
            } else {
                od0Var11 = od0Var6;
                he0Var3.W(-2147401651);
                he0Var3.p(z4);
            }
            p01 p01VarG2 = jx1.g(jx1.c(r19, 24.0f, Float.NaN));
            if (od0Var5 == null) {
                f2 = fO;
            } else {
                f2 = 0.0f;
            }
            if (od0Var11 != null) {
                fN = 0.0f;
            }
            p01VarM = qk.M(p01VarG2, f2, 0.0f, fN, 10);
            if (pd0Var != null) {
                he0Var3.W(-2147031666);
                pd0 pd0Var5 = pd0Var;
                pd0Var5.d(wa2.x(r19, "Hint").c(p01VarM), he0Var3, Integer.valueOf((i3 >> 3) & 112));
                he0Var3.p(false);
                pd0Var3 = pd0Var5;
            } else {
                pd0Var3 = pd0Var;
                he0Var3.W(-2146940371);
                he0Var3.p(false);
            }
            p01 p01VarC9 = wa2.x(r19, "TextField").c(p01VarM);
            cz0 cz0VarC14 = gj.c(phVar3, true);
            iO = sm.o(he0Var3);
            xe1 xe1VarL15 = he0Var3.l();
            p01 p01VarI15 = to1.I(he0Var3, p01VarC9);
            he0Var3.Z();
            if (he0Var3.S) {
                he0Var3.k(wsVar);
            } else {
                he0Var3.j0();
            }
            dw1.z(uaVar2, he0Var3, cz0VarC14);
            dw1.z(uaVar3, he0Var3, xe1VarL15);
            if (he0Var3.S) {
                hz1.s(iO, he0Var3, iO, uaVar4);
            } else {
                hz1.s(iO, he0Var3, iO, uaVar4);
            }
            dw1.z(uaVar, he0Var3, p01VarI15);
            od0Var.g(he0Var3, Integer.valueOf((i3 >> 3) & 14));
            he0Var3.p(true);
            if (od0Var2 != null) {
                he0Var3.W(-2146287790);
                if (i7 != 4) {
                    if ((i6 & 8) != 0) {
                        obj = g52Var;
                        if (he0Var3.h(obj)) {
                        }
                        objL = he0Var3.L();
                        if (z6) {
                            objL = new v8(obj, (byte) 22);
                            he0Var3.g0(objL);
                        } else {
                            objL = new v8(obj, (byte) 22);
                            he0Var3.g0(objL);
                        }
                        p01 p01VarC10 = wa2.x(jx1.g(p5.J(r19, new yl(objL, (byte) 6))), "Label").c(r19);
                        cz0 cz0VarC15 = gj.c(phVar3, false);
                        iO3 = sm.o(he0Var3);
                        xe1 xe1VarL16 = he0Var3.l();
                        p01 p01VarI16 = to1.I(he0Var3, p01VarC10);
                        he0Var3.Z();
                        if (he0Var3.S) {
                            he0Var3.k(wsVar);
                        } else {
                            he0Var3.j0();
                        }
                        dw1.z(uaVar2, he0Var3, cz0VarC15);
                        dw1.z(uaVar3, he0Var3, xe1VarL16);
                        if (he0Var3.S) {
                            hz1.s(iO3, he0Var3, iO3, uaVar4);
                        } else {
                            hz1.s(iO3, he0Var3, iO3, uaVar4);
                        }
                        dw1.z(uaVar, he0Var3, p01VarI16);
                        od0 od0Var111 = od0Var2;
                        od0Var111.g(he0Var3, Integer.valueOf((i3 >> 9) & 14));
                        he0Var3.p(true);
                        he0Var3.p(false);
                        od0Var12 = od0Var111;
                    } else {
                        obj = g52Var;
                    }
                    z6 = false;
                    objL = he0Var3.L();
                    if (z6) {
                        objL = new v8(obj, (byte) 22);
                        he0Var3.g0(objL);
                    } else {
                        objL = new v8(obj, (byte) 22);
                        he0Var3.g0(objL);
                    }
                    p01 p01VarC11 = wa2.x(jx1.g(p5.J(r19, new yl(objL, (byte) 6))), "Label").c(r19);
                    cz0 cz0VarC16 = gj.c(phVar3, false);
                    iO3 = sm.o(he0Var3);
                    xe1 xe1VarL17 = he0Var3.l();
                    p01 p01VarI17 = to1.I(he0Var3, p01VarC11);
                    he0Var3.Z();
                    if (he0Var3.S) {
                        he0Var3.k(wsVar);
                    } else {
                        he0Var3.j0();
                    }
                    dw1.z(uaVar2, he0Var3, cz0VarC16);
                    dw1.z(uaVar3, he0Var3, xe1VarL17);
                    if (he0Var3.S) {
                        hz1.s(iO3, he0Var3, iO3, uaVar4);
                    } else {
                        hz1.s(iO3, he0Var3, iO3, uaVar4);
                    }
                    dw1.z(uaVar, he0Var3, p01VarI17);
                    od0 od0Var112 = od0Var2;
                    od0Var112.g(he0Var3, Integer.valueOf((i3 >> 9) & 14));
                    he0Var3.p(true);
                    he0Var3.p(false);
                    od0Var12 = od0Var112;
                } else {
                    obj = g52Var;
                }
                z6 = true;
                objL = he0Var3.L();
                if (z6) {
                    objL = new v8(obj, (byte) 22);
                    he0Var3.g0(objL);
                } else {
                    objL = new v8(obj, (byte) 22);
                    he0Var3.g0(objL);
                }
                p01 p01VarC12 = wa2.x(jx1.g(p5.J(r19, new yl(objL, (byte) 6))), "Label").c(r19);
                cz0 cz0VarC17 = gj.c(phVar3, false);
                iO3 = sm.o(he0Var3);
                xe1 xe1VarL18 = he0Var3.l();
                p01 p01VarI18 = to1.I(he0Var3, p01VarC12);
                he0Var3.Z();
                if (he0Var3.S) {
                    he0Var3.k(wsVar);
                } else {
                    he0Var3.j0();
                }
                dw1.z(uaVar2, he0Var3, cz0VarC17);
                dw1.z(uaVar3, he0Var3, xe1VarL18);
                if (he0Var3.S) {
                    hz1.s(iO3, he0Var3, iO3, uaVar4);
                } else {
                    hz1.s(iO3, he0Var3, iO3, uaVar4);
                }
                dw1.z(uaVar, he0Var3, p01VarI18);
                od0 od0Var113 = od0Var2;
                od0Var113.g(he0Var3, Integer.valueOf((i3 >> 9) & 14));
                he0Var3.p(true);
                he0Var3.p(false);
                od0Var12 = od0Var113;
            } else {
                od0Var12 = od0Var2;
                he0Var3.W(-2145892819);
                he0Var3.p(false);
            }
            if (od0Var7 != null) {
                he0Var3.W(-2145844304);
                p01 p01VarJ2 = qk.J(jx1.g(jx1.c(wa2.x(r19, "Supporting"), 16.0f, Float.NaN)), new cc1(16.0f, 4.0f, 16.0f, 0.0f));
                cz0 cz0VarC18 = gj.c(phVar3, false);
                iO2 = sm.o(he0Var3);
                xe1 xe1VarL19 = he0Var3.l();
                p01 p01VarI19 = to1.I(he0Var3, p01VarJ2);
                he0Var3.Z();
                if (he0Var3.S) {
                    he0Var3.k(wsVar);
                } else {
                    he0Var3.j0();
                }
                dw1.z(uaVar2, he0Var3, cz0VarC18);
                dw1.z(uaVar3, he0Var3, xe1VarL19);
                if (he0Var3.S) {
                    hz1.s(iO2, he0Var3, iO2, uaVar4);
                } else {
                    hz1.s(iO2, he0Var3, iO2, uaVar4);
                }
                dw1.z(uaVar, he0Var3, p01VarI19);
                od0 od0Var114 = od0Var7;
                od0Var114.g(he0Var3, Integer.valueOf((i6 >> 9) & 14));
                z5 = true;
                he0Var3.p(true);
                he0Var3.p(false);
                od0Var13 = od0Var114;
            } else {
                od0Var13 = od0Var7;
                z5 = true;
                he0Var3.W(-2145508915);
                he0Var3.p(false);
            }
            he0Var3.p(z5);
            he0Var2 = he0Var3;
            od0Var9 = od0Var12;
            od0Var10 = od0Var11;
            pd0Var2 = pd0Var3;
            od0Var8 = od0Var13;
        } else {
            od0Var8 = od0Var7;
            pd0Var2 = pd0Var;
            od0Var9 = od0Var2;
            he0 he0Var5 = he0Var;
            he0Var5.R();
            he0Var2 = he0Var5;
            od0Var10 = od0Var14;
        }
        el1 el1VarR = he0Var2.r();
        if (el1VarR != null) {
            final od0 od0Var20 = od0Var9;
            final pd0 pd0Var6 = pd0Var2;
            final ac1 ac1Var3 = ac1Var2;
            final od0 od0Var21 = od0Var8;
            el1VarR.d = new od0() { // from class: db1
                @Override // defpackage.od0
                public final Object g(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int iV = ib1.v(i | 1);
                    int iV2 = ib1.v(i2);
                    ib1.b(od0Var, pd0Var6, od0Var20, od0Var3, od0Var4, od0Var5, od0Var10, z, j52Var, g52Var, kd0Var, uqVar, od0Var21, ac1Var3, (he0) obj2, iV, iV2);
                    return nc2.a;
                }
            };
        }
    }

    public static final void c(he0 he0Var, int i) {
        he0Var.X(-1243723565);
        byte b = 1;
        if (he0Var.O(i & 1, i != 0)) {
            Context context = (Context) he0Var.j(r5.b);
            boolean zH = he0Var.h(context);
            Object objL = he0Var.L();
            if (zH || objL == fs.a) {
                objL = new u41(context, b);
                he0Var.g0(objL);
            }
            qk.c(nc2.a, (kd0) objL, he0Var);
        } else {
            he0Var.R();
        }
        el1 el1VarR = he0Var.r();
        if (el1VarR != null) {
            el1VarR.d = new t72(i);
        }
    }

    public static final String d(SerialDescriptor serialDescriptor, wn0 wn0Var) {
        serialDescriptor.getClass();
        wn0Var.getClass();
        for (Annotation annotation : serialDescriptor.getAnnotations()) {
            if (annotation instanceof bo0) {
                return ((bo0) annotation).discriminator();
            }
        }
        return "type";
    }

    public static final long i() {
        return Thread.currentThread().getId();
    }

    public static ux1 j() {
        return (ux1) dy1.b.f();
    }

    public static final w62 k(pu1 pu1Var) {
        kd0 kd0Var;
        ArrayList arrayList = new ArrayList();
        Object objG = pu1Var.f.g(ou1.a);
        if (objG == null) {
            objG = null;
        }
        t0 t0Var = (t0) objG;
        if (t0Var == null || (kd0Var = (kd0) t0Var.b) == null || !((Boolean) kd0Var.k(arrayList)).booleanValue()) {
            return null;
        }
        return (w62) arrayList.get(0);
    }

    public static ux1 l(ux1 ux1Var) {
        if (ux1Var instanceof x92) {
            x92 x92Var = (x92) ux1Var;
            if (x92Var.t == ec1.e()) {
                x92Var.r = null;
                return ux1Var;
            }
        }
        if (ux1Var instanceof y92) {
            y92 y92Var = (y92) ux1Var;
            if (y92Var.i == ec1.e()) {
                y92Var.h = null;
                return ux1Var;
            }
        }
        ux1 ux1VarE = dy1.e(ux1Var, null, false);
        ux1VarE.j();
        return ux1VarE;
    }

    public static dz0 m(ep1 ep1Var, int i, int i2, int i3, int i4, int i5, ez0 ez0Var, List list, pf1[] pf1VarArr, int i6) {
        int i7;
        float f;
        int i8;
        int i9;
        int i10;
        List list2 = list;
        long j = i5;
        int[] iArr = new int[i6];
        int iMax = 0;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        int iMin = 0;
        float f2 = 0.0f;
        while (i11 < i6) {
            xy0 xy0Var = (xy0) list2.get(i11);
            float fK = ab1.k(ab1.i(xy0Var));
            if (fK > 0.0f) {
                f2 += fK;
                i12++;
                i8 = i11;
            } else {
                int i14 = i3 - i13;
                pf1 pf1VarE = pf1VarArr[i11];
                if (pf1VarE == null) {
                    if (i3 == Integer.MAX_VALUE) {
                        i8 = i11;
                        i9 = i12;
                        i10 = Integer.MAX_VALUE;
                    } else {
                        i8 = i11;
                        i9 = i12;
                        i10 = i14 < 0 ? 0 : i14;
                    }
                    pf1VarE = xy0Var.e(ep1Var.e(0, i10, i4, false));
                } else {
                    i8 = i11;
                    i9 = i12;
                }
                pf1 pf1Var = pf1VarE;
                int i15 = ep1Var.i(pf1Var);
                int iF = ep1Var.f(pf1Var);
                iArr[i8] = i15;
                int i16 = i14 - i15;
                if (i16 < 0) {
                    i16 = 0;
                }
                iMin = Math.min(i5, i16);
                i13 += i15 + iMin;
                iMax = Math.max(iMax, iF);
                pf1VarArr[i8] = pf1Var;
                i12 = i9;
            }
            i11 = i8 + 1;
            j = j;
        }
        long j2 = j;
        int i17 = i12;
        if (i17 == 0) {
            i13 -= iMin;
            i7 = 0;
        } else {
            long j3 = ((long) (i17 - 1)) * j2;
            long jRound = ((long) ((i3 != Integer.MAX_VALUE ? i3 : i) - i13)) - j3;
            if (jRound < 0) {
                jRound = 0;
            }
            float f3 = jRound / f2;
            for (int i18 = 0; i18 < i6; i18++) {
                jRound -= (long) Math.round(ab1.k(ab1.i((xy0) list2.get(i18))) * f3);
            }
            int i19 = iMax;
            int i20 = 0;
            int i21 = 0;
            while (i20 < i6) {
                if (pf1VarArr[i20] == null) {
                    xy0 xy0Var2 = (xy0) list2.get(i20);
                    fp1 fp1VarI = ab1.i(xy0Var2);
                    float fK2 = ab1.k(fp1VarI);
                    if (fK2 <= 0.0f) {
                        ik0.b("All weights <= 0 should have placeables");
                    }
                    f = f3;
                    int iSignum = Long.signum(jRound);
                    jRound -= (long) iSignum;
                    int iMax2 = Math.max(0, Math.round(fK2 * f) + iSignum);
                    pf1 pf1VarE2 = xy0Var2.e(ep1Var.e((!(fp1VarI != null ? fp1VarI.b : true) || iMax2 == Integer.MAX_VALUE) ? 0 : iMax2, iMax2, i4, true));
                    int i22 = ep1Var.i(pf1VarE2);
                    int iF2 = ep1Var.f(pf1VarE2);
                    iArr[i20] = i22;
                    i21 += i22;
                    int iMax3 = Math.max(i19, iF2);
                    pf1VarArr[i20] = pf1VarE2;
                    i19 = iMax3;
                } else {
                    f = f3;
                }
                i20++;
                list2 = list;
                f3 = f;
            }
            i7 = (int) (((long) i21) + j3);
            int i23 = i3 - i13;
            if (i7 < 0) {
                i7 = 0;
            }
            if (i7 > i23) {
                i7 = i23;
            }
            iMax = i19;
        }
        int i24 = i7 + i13;
        if (i24 < 0) {
            i24 = 0;
        }
        int iMax4 = Math.max(i24, i);
        int iMax5 = Math.max(iMax, Math.max(i2, 0));
        int[] iArr2 = new int[i6];
        ep1Var.c(iMax4, ez0Var, iArr, iArr2);
        return ep1Var.a(pf1VarArr, ez0Var, iArr2, iMax4, iMax5);
    }

    public static final long n(float f, long j) {
        return (Float.isNaN(f) || f >= 1.0f) ? j : vo.b(vo.c(j) * f, j);
    }

    public static Object o(f00 f00Var, zc0 zc0Var) {
        ux1 x92Var;
        ux1 ux1Var = (ux1) dy1.b.f();
        if (ux1Var instanceof x92) {
            x92 x92Var2 = (x92) ux1Var;
            if (x92Var2.t == ec1.e()) {
                kd0 kd0Var = x92Var2.r;
                kd0 kd0Var2 = x92Var2.s;
                try {
                    ((x92) ux1Var).r = dy1.i(f00Var, kd0Var, true);
                    ((x92) ux1Var).s = kd0Var2;
                    return zc0Var.a();
                } finally {
                    x92Var2.r = kd0Var;
                    x92Var2.s = kd0Var2;
                }
            }
        }
        if (ux1Var == null || (ux1Var instanceof c31)) {
            x92Var = new x92(ux1Var instanceof c31 ? (c31) ux1Var : null, f00Var, null, true, false);
        } else {
            x92Var = ux1Var.u(f00Var);
        }
        try {
            ux1 ux1VarJ = x92Var.j();
            try {
                Object objA = zc0Var.a();
                ux1.q(ux1VarJ);
                x92Var.c();
                return objA;
            } catch (Throwable th) {
                ux1.q(ux1VarJ);
                throw th;
            }
        } catch (Throwable th2) {
            x92Var.c();
            throw th2;
        }
    }

    public static e7 p(String str) throws ProtocolException {
        int i;
        String strSubstring;
        boolean zStartsWith = str.startsWith("HTTP/1.");
        zj1 zj1Var = zj1.g;
        if (zStartsWith) {
            i = 9;
            if (str.length() < 9 || str.charAt(8) != ' ') {
                throw new ProtocolException("Unexpected status line: ".concat(str));
            }
            int iCharAt = str.charAt(7) - '0';
            if (iCharAt != 0) {
                if (iCharAt != 1) {
                    throw new ProtocolException("Unexpected status line: ".concat(str));
                }
                zj1Var = zj1.h;
            }
        } else {
            if (!str.startsWith("ICY ")) {
                throw new ProtocolException("Unexpected status line: ".concat(str));
            }
            i = 4;
        }
        int i2 = i + 3;
        if (str.length() < i2) {
            throw new ProtocolException("Unexpected status line: ".concat(str));
        }
        try {
            int i3 = Integer.parseInt(str.substring(i, i2));
            if (str.length() <= i2) {
                strSubstring = "";
            } else {
                if (str.charAt(i2) != ' ') {
                    throw new ProtocolException("Unexpected status line: ".concat(str));
                }
                strSubstring = str.substring(i + 4);
            }
            return new e7(zj1Var, i3, strSubstring);
        } catch (NumberFormatException unused) {
            throw new ProtocolException("Unexpected status line: ".concat(str));
        }
    }

    public static final List q(mp1 mp1Var) {
        int iJ = u71.j(mp1Var, "id");
        int iJ2 = u71.j(mp1Var, "seq");
        int iJ3 = u71.j(mp1Var, "from");
        int iJ4 = u71.j(mp1Var, "to");
        sv0 sv0VarQ = d91.q();
        while (mp1Var.K()) {
            sv0VarQ.add(new db0((int) mp1Var.getLong(iJ), (int) mp1Var.getLong(iJ2), mp1Var.h(iJ3), mp1Var.h(iJ4)));
        }
        return oo.s0(d91.m(sv0VarQ));
    }

    public static final a32 r(kp1 kp1Var, String str, boolean z) {
        mp1 mp1VarU = kp1Var.U("PRAGMA index_xinfo(`" + str + "`)");
        try {
            int iJ = u71.j(mp1VarU, "seqno");
            int iJ2 = u71.j(mp1VarU, "cid");
            int iJ3 = u71.j(mp1VarU, "name");
            int iJ4 = u71.j(mp1VarU, "desc");
            if (iJ != -1 && iJ2 != -1 && iJ3 != -1 && iJ4 != -1) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                while (mp1VarU.K()) {
                    if (((int) mp1VarU.getLong(iJ2)) >= 0) {
                        int i = (int) mp1VarU.getLong(iJ);
                        String strH = mp1VarU.h(iJ3);
                        String str2 = mp1VarU.getLong(iJ4) > 0 ? "DESC" : "ASC";
                        linkedHashMap.put(Integer.valueOf(i), strH);
                        linkedHashMap2.put(Integer.valueOf(i), str2);
                    }
                }
                List listT0 = oo.t0(linkedHashMap.entrySet(), new u90((byte) 9));
                byte b = 10;
                ArrayList arrayList = new ArrayList(po.X(listT0, 10));
                Iterator it = listT0.iterator();
                while (it.hasNext()) {
                    arrayList.add((String) ((Map.Entry) it.next()).getValue());
                }
                List listV0 = oo.v0(arrayList);
                List listT1 = oo.t0(linkedHashMap2.entrySet(), new u90(b));
                ArrayList arrayList2 = new ArrayList(po.X(listT1, 10));
                Iterator it2 = listT1.iterator();
                while (it2.hasNext()) {
                    arrayList2.add((String) ((Map.Entry) it2.next()).getValue());
                }
                a32 a32Var = new a32(str, z, listV0, oo.v0(arrayList2));
                wi2.l(mp1VarU, null);
                return a32Var;
            }
            wi2.l(mp1VarU, null);
            return null;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                wi2.l(mp1VarU, th);
                throw th2;
            }
        }
    }

    public static void s(ux1 ux1Var, ux1 ux1Var2, kd0 kd0Var) {
        if (ux1Var != ux1Var2) {
            ux1Var2.getClass();
            ux1.q(ux1Var);
            ux1Var2.c();
        } else if (ux1Var instanceof x92) {
            ((x92) ux1Var).r = kd0Var;
        } else if (ux1Var instanceof y92) {
            ((y92) ux1Var).h = kd0Var;
        } else {
            dk.h(ux1Var, "Non-transparent snapshot was reused: ");
        }
    }

    public static final void t(ga gaVar, int i) {
        Object next;
        Iterator<T> it = gaVar.getLayoutNodeToHolder().entrySet().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((dr0) ((Map.Entry) next).getKey()).g != i);
        Map.Entry entry = (Map.Entry) next;
        if (entry == null || entry.getValue() == null) {
            return;
        }
        h81.m();
    }

    public static final il0 u(zk0 zk0Var) {
        return new il0(zk0Var.a, zk0Var.b, zk0Var.c, zk0Var.d);
    }

    public static final int v(int i) {
        int i2 = 306783378 & i;
        int i3 = 613566756 & i;
        return (i & (-920350135)) | (i3 >> 1) | i2 | ((i2 << 1) & i3);
    }

    public abstract Typeface e(Context context, qa0 qa0Var, Resources resources, int i);

    public abstract Typeface f(Context context, ab0[] ab0VarArr, int i);

    public Typeface g(Context context, List list, int i) {
        throw new IllegalStateException("createFromFontInfoWithFallback must only be called on API 29+");
    }

    public abstract Typeface h(Context context, Resources resources, int i, String str);
}
