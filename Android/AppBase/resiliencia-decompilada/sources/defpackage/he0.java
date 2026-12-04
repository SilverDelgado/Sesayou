package defpackage;

import android.os.Trace;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class he0 {
    public int A;
    public int B;
    public boolean C;
    public final ge0 D;
    public final ArrayList E;
    public boolean F;
    public ox1 G;
    public px1 H;
    public sx1 I;
    public boolean J;
    public xe1 K;
    public sm L;
    public final hs M;
    public be0 N;
    public c80 O;
    public yw1 P;
    public final qs Q;
    public final iw R;
    public boolean S;
    public long T;
    public ie0 U;
    public final ic2 a;
    public final ns b;
    public final px1 c;
    public final a31 d;
    public final sm e;
    public final sm f;
    public final p1 g;
    public final ss h;
    public ke0 j;
    public int k;
    public int l;
    public int m;
    public int[] o;
    public b21 p;
    public boolean q;
    public boolean r;
    public d21 v;
    public boolean w;
    public boolean y;
    public final ArrayList i = new ArrayList();
    public final gm0 n = new gm0();
    public final ArrayList s = new ArrayList();
    public final gm0 t = new gm0();
    public xe1 u = xe1.i;
    public final gm0 x = new gm0();
    public int z = -1;

    public he0(ic2 ic2Var, ns nsVar, px1 px1Var, a31 a31Var, sm smVar, sm smVar2, p1 p1Var, ss ssVar) {
        this.a = ic2Var;
        this.b = nsVar;
        this.c = px1Var;
        this.d = a31Var;
        this.e = smVar;
        this.f = smVar2;
        this.g = p1Var;
        this.h = ssVar;
        this.C = nsVar.f() || nsVar.d();
        this.D = new ge0(this, (byte) 0);
        this.E = new ArrayList();
        ox1 ox1VarC = px1Var.c();
        ox1VarC.c();
        this.G = ox1VarC;
        px1 px1Var2 = new px1();
        if (nsVar.f()) {
            px1Var2.b();
        }
        if (nsVar.d()) {
            px1Var2.p = new d21();
        }
        this.H = px1Var2;
        sx1 sx1VarD = px1Var2.d();
        sx1VarD.e(true);
        this.I = sx1VarD;
        this.M = new hs(this, smVar);
        ox1 ox1VarC2 = this.H.c();
        try {
            be0 be0VarA = ox1VarC2.a(0);
            ox1VarC2.c();
            this.N = be0VarA;
            this.O = new c80();
            this.Q = new qs(this);
            iw iwVarJ = nsVar.j();
            iw iwVarZ = z();
            this.R = iwVarJ.q(iwVarZ == null ? r50.f : iwVarZ);
        } catch (Throwable th) {
            ox1VarC2.c();
            throw th;
        }
    }

    public static final int N(he0 he0Var, int i, boolean z, int i2) throws Throwable {
        int i3;
        long[] jArr;
        int i4;
        int i5;
        ox1 ox1Var;
        ox1 ox1Var2 = he0Var.G;
        int i6 = 0;
        if (ox1Var2.j(i)) {
            int i7 = ox1Var2.i(i);
            Object objP = ox1Var2.p(ox1Var2.b, i);
            if (i7 == 206 && sm.d(objP, ks.e)) {
                Object objH = ox1Var2.h(i, 0);
                le0 le0Var = objH instanceof le0 ? (le0) objH : null;
                jm1 jm1Var = le0Var != null ? le0Var.a : null;
                ee0 ee0Var = jm1Var instanceof ee0 ? (ee0) jm1Var : null;
                if (ee0Var != null) {
                    y21 y21Var = ee0Var.f.e;
                    Object[] objArr = y21Var.b;
                    long[] jArr2 = y21Var.a;
                    int length = jArr2.length - 2;
                    if (length >= 0) {
                        int i8 = 0;
                        while (true) {
                            long j = jArr2[i8];
                            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                int i9 = 8;
                                int i10 = 8 - ((~(i8 - length)) >>> 31);
                                int i11 = i6;
                                while (i11 < i10) {
                                    if ((255 & j) < 128) {
                                        he0 he0Var2 = (he0) objArr[(i8 << 3) + i11];
                                        px1 px1Var = he0Var2.c;
                                        if (px1Var.g <= 0 || (px1Var.f[1] & 67108864) == 0) {
                                            i5 = i6;
                                        } else {
                                            ss ssVar = he0Var2.h;
                                            synchronized (ssVar.i) {
                                                ssVar.p();
                                                x21 x21Var = ssVar.s;
                                                ssVar.s = ec1.c();
                                                try {
                                                    ssVar.A.c0(x21Var);
                                                } catch (Throwable th) {
                                                    ssVar.s = x21Var;
                                                    throw th;
                                                }
                                            }
                                            sm smVar = new sm();
                                            he0Var2.L = smVar;
                                            ox1 ox1VarC = he0Var2.c.c();
                                            try {
                                                he0Var2.G = ox1VarC;
                                                hs hsVar = he0Var2.M;
                                                sm smVar2 = hsVar.b;
                                                try {
                                                    hsVar.b = smVar;
                                                    he0Var2.M(0);
                                                    hs hsVar2 = he0Var2.M;
                                                    hsVar2.b();
                                                    try {
                                                        if (hsVar2.c) {
                                                            ox1Var = ox1VarC;
                                                            try {
                                                                hsVar2.b.a.t(ea1.c);
                                                                if (hsVar2.c) {
                                                                    hsVar2.d(false);
                                                                    hsVar2.d(false);
                                                                    hsVar2.b.a.t(o91.c);
                                                                    i5 = 0;
                                                                    hsVar2.c = false;
                                                                }
                                                                hsVar.b = smVar2;
                                                                ox1Var.c();
                                                            } catch (Throwable th2) {
                                                                th = th2;
                                                                hsVar.b = smVar2;
                                                                throw th;
                                                            }
                                                        } else {
                                                            ox1Var = ox1VarC;
                                                        }
                                                        hsVar.b = smVar2;
                                                        ox1Var.c();
                                                    } catch (Throwable th3) {
                                                        th = th3;
                                                        ox1Var.c();
                                                        throw th;
                                                    }
                                                    i5 = 0;
                                                } catch (Throwable th4) {
                                                    th = th4;
                                                    ox1Var = ox1VarC;
                                                }
                                            } catch (Throwable th5) {
                                                th = th5;
                                                ox1Var = ox1VarC;
                                            }
                                        }
                                        he0Var.b.r(he0Var2.h);
                                    } else {
                                        jArr2 = jArr2;
                                        i5 = i6;
                                        i9 = i9;
                                    }
                                    j >>= i9;
                                    i11++;
                                    i9 = i9;
                                    i6 = i5;
                                    jArr2 = jArr2;
                                }
                                jArr = jArr2;
                                i4 = i6;
                                if (i10 != i9) {
                                    break;
                                }
                            } else {
                                jArr = jArr2;
                                i4 = i6;
                            }
                            if (i8 == length) {
                                break;
                            }
                            i8++;
                            i6 = i4;
                            jArr2 = jArr;
                        }
                    }
                }
                return ox1Var2.o(i);
            }
            i3 = 1;
            if (!ox1Var2.l(i)) {
                return ox1Var2.o(i);
            }
        } else {
            i3 = 1;
            if (ox1Var2.d(i)) {
                int i12 = ox1Var2.b[(i * 5) + 3] + i;
                int iN = 0;
                for (int i13 = i + 1; i13 < i12; i13 += ox1Var2.b[(i13 * 5) + 3]) {
                    boolean zL = ox1Var2.l(i13);
                    if (zL) {
                        he0Var.M.c();
                        hs hsVar3 = he0Var.M;
                        Object objN = ox1Var2.n(i13);
                        hsVar3.c();
                        hsVar3.h.add(objN);
                    }
                    iN += N(he0Var, i13, zL || z, zL ? 0 : i2 + iN);
                    if (zL) {
                        he0Var.M.c();
                        he0Var.M.a();
                    }
                }
                if (!ox1Var2.l(i)) {
                    return iN;
                }
            } else if (!ox1Var2.l(i)) {
                return ox1Var2.o(i);
            }
        }
        return i3;
    }

    public final boolean A() {
        el1 el1VarX;
        return (this.S || this.y || this.w || (el1VarX = x()) == null || (el1VarX.b & 8) != 0) ? false : true;
    }

    public final void B(ArrayList arrayList) {
        he0 he0Var = this;
        sm smVar = he0Var.f;
        hs hsVar = he0Var.M;
        sm smVar2 = hsVar.b;
        try {
            hsVar.b = smVar;
            smVar.a.t(ca1.c);
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                ic1 ic1Var = (ic1) arrayList.get(i);
                m11 m11Var = (m11) ic1Var.f;
                m11Var.getClass();
                be0 be0VarK = to1.k(null);
                px1 px1VarA = rx1.a(null);
                int iA = px1VarA.a(be0VarK);
                cm0 cm0Var = new cm0();
                hsVar.b();
                pa1 pa1Var = hsVar.b.a;
                pa1Var.t(l91.c);
                oa1.r(pa1Var, 0, cm0Var, 1, be0VarK);
                if (px1VarA == he0Var.H) {
                    if (!he0Var.I.w) {
                        ks.a("Check failed");
                    }
                    he0Var.v();
                }
                ox1 ox1VarC = px1VarA.c();
                try {
                    ox1VarC.r(iA);
                    hsVar.f = iA;
                    sm smVar3 = new sm();
                    he0Var.G(null, null, null, t50.f, new kg(he0Var, smVar3, ox1VarC, m11Var));
                    sm smVar4 = hsVar.b;
                    smVar4.getClass();
                    if (!smVar3.a.s()) {
                        pa1 pa1Var2 = smVar4.a;
                        pa1Var2.t(h91.c);
                        oa1.r(pa1Var2, 0, smVar3, 1, cm0Var);
                    }
                    ox1VarC.c();
                    hsVar.b.a.t(ea1.c);
                    i++;
                    he0Var = this;
                } catch (Throwable th) {
                    ox1VarC.c();
                    throw th;
                }
            }
            hsVar.b();
            hsVar.b.a.t(p91.c);
            hsVar.f = 0;
            hsVar.b = smVar2;
        } catch (Throwable th2) {
            hsVar.b = smVar2;
            throw th2;
        }
    }

    public final void C(xe1 xe1Var, Object obj) {
        S(126665345, 0, null, null);
        D();
        h0(obj);
        long j = this.T;
        try {
            this.T = 126665345L;
            if (this.S) {
                sx1.y(this.I);
            }
            boolean z = (this.S || sm.d(this.G.f(), xe1Var)) ? false : true;
            if (z) {
                J(xe1Var);
            }
            S(202, 0, ks.c, xe1Var);
            this.K = null;
            boolean z2 = this.w;
            this.w = z;
            to1.C(this, new uq(-59194059, true, new u7(obj, (byte) 6)));
            this.w = z2;
            p(false);
            this.K = null;
            this.T = j;
            p(false);
        } catch (Throwable th) {
            try {
                vy0.W(th, new de0(this, (byte) 2));
                throw th;
            } catch (Throwable th2) {
                p(false);
                this.K = null;
                this.T = j;
                p(false);
                throw th2;
            }
        }
    }

    public final Object D() {
        boolean z = this.S;
        wg wgVar = fs.a;
        if (!z) {
            Object objM = this.G.m();
            if (!this.y || (objM instanceof xn1)) {
                return objM;
            }
        } else if (this.r) {
            ks.a("A call to createNode(), emitNode() or useNode() expected");
            return wgVar;
        }
        return wgVar;
    }

    public final List E() {
        ns nsVar = this.b;
        ms msVarH = nsVar.h();
        ss ssVar = msVarH != null ? (ss) msVarH : null;
        if (ssVar != null) {
            px1 px1Var = ssVar.k;
            ox1 ox1VarC = rx1.a(px1Var).c();
            try {
                Integer numQ = np0.q(ox1VarC, nsVar, 0, ox1VarC.c);
                ox1VarC.c();
                if (numQ != null) {
                    ox1 ox1VarC2 = rx1.a(px1Var).c();
                    try {
                        return oo.q0(np0.P(ox1VarC2, numQ.intValue(), 0), ssVar.A.E());
                    } finally {
                        ox1VarC2.c();
                    }
                }
            } catch (Throwable th) {
                ox1VarC.c();
                throw th;
            }
        }
        return t50.f;
    }

    public final int F(int i) {
        int iQ = this.G.q(i) + 1;
        int i2 = 0;
        while (iQ < i) {
            if (!this.G.k(iQ)) {
                i2++;
            }
            iQ += this.G.b[(iQ * 5) + 3];
        }
        return i2;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0055 A[Catch: all -> 0x0024, TRY_LEAVE, TryCatch #0 {all -> 0x0024, blocks: (B:3:0x0005, B:6:0x0012, B:8:0x0020, B:12:0x0029, B:11:0x0026, B:15:0x0030, B:20:0x003c, B:22:0x0044, B:24:0x004a, B:25:0x004e, B:26:0x004f, B:28:0x0055, B:21:0x0040), top: B:33:0x0005, inners: #1 }] */
    public final Object G(ss ssVar, ss ssVar2, Integer num, List list, zc0 zc0Var) {
        Object objA;
        boolean z = this.F;
        int i = this.k;
        try {
            this.F = true;
            this.k = 0;
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                ic1 ic1Var = (ic1) list.get(i2);
                el1 el1Var = (el1) ic1Var.f;
                Object obj = ic1Var.g;
                if (obj != null) {
                    b0(el1Var, obj);
                } else {
                    b0(el1Var, null);
                }
            }
            if (ssVar == null) {
                objA = zc0Var.a();
            } else {
                int iIntValue = num != null ? num.intValue() : -1;
                if (ssVar2 == null || ssVar2 == ssVar || iIntValue < 0) {
                    objA = zc0Var.a();
                } else {
                    ssVar.w = ssVar2;
                    ssVar.x = iIntValue;
                    try {
                        objA = zc0Var.a();
                        ssVar.w = null;
                        ssVar.x = 0;
                    } catch (Throwable th) {
                        ssVar.w = null;
                        ssVar.x = 0;
                        throw th;
                    }
                }
                if (objA == null) {
                    objA = zc0Var.a();
                }
            }
            this.F = z;
            this.k = i;
            return objA;
        } catch (Throwable th2) {
            this.F = z;
            this.k = i;
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x003e  */
    /* JADX WARN: Code duplicated, block: B:200:0x0131 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x0120 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:56:0x0122 A[LOOP:7: B:37:0x00cb->B:56:0x0122, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:57:0x012b  */
    /* JADX WARN: Code duplicated, block: B:61:0x0139  */
    /* JADX WARN: Code duplicated, block: B:68:0x0164  */
    /* JADX WARN: Code duplicated, block: B:69:0x0166  */
    /* JADX WARN: Code duplicated, block: B:72:0x016b  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:73:0x0177
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:272)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:237)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:80)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:49)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    public final void H() {
        /*
            Method dump skipped, instruction units count: 887
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.he0.H():void");
    }

    public final void I() throws Throwable {
        int i;
        M(this.G.g);
        hs hsVar = this.M;
        hsVar.d(false);
        gm0 gm0Var = hsVar.d;
        he0 he0Var = hsVar.a;
        ox1 ox1Var = he0Var.G;
        if (ox1Var.c > 0 && gm0Var.a(-2) != (i = ox1Var.i)) {
            if (!hsVar.c && hsVar.e) {
                hsVar.d(false);
                hsVar.b.a.t(s91.c);
                hsVar.c = true;
            }
            if (i > 0) {
                be0 be0VarA = ox1Var.a(i);
                gm0Var.c(i);
                hsVar.d(false);
                pa1 pa1Var = hsVar.b.a;
                pa1Var.t(r91.c);
                oa1.q(pa1Var, 0, be0VarA);
                hsVar.c = true;
            }
        }
        hsVar.b.a.t(aa1.c);
        int i2 = hsVar.f;
        ox1 ox1Var2 = he0Var.G;
        hsVar.f = ox1Var2.b[(ox1Var2.g * 5) + 3] + i2;
    }

    public final void J(xe1 xe1Var) {
        d21 d21Var = this.v;
        if (d21Var == null) {
            d21Var = new d21();
            this.v = d21Var;
        }
        d21Var.h(this.G.g, xe1Var);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x001a  */
    public final void K(int i, int i2, int i3) {
        ox1 ox1Var = this.G;
        if (i == i2) {
            i3 = i;
        } else if (i != i3 && i2 != i3) {
            if (ox1Var.q(i) == i2) {
                i3 = i2;
            } else if (ox1Var.q(i2) == i) {
                i3 = i;
            } else if (ox1Var.q(i) == ox1Var.q(i2)) {
                i3 = ox1Var.q(i);
            } else {
                int iQ = i;
                int i4 = 0;
                while (iQ > 0 && iQ != i3) {
                    iQ = ox1Var.q(iQ);
                    i4++;
                }
                int iQ2 = i2;
                int i5 = 0;
                while (iQ2 > 0 && iQ2 != i3) {
                    iQ2 = ox1Var.q(iQ2);
                    i5++;
                }
                int i6 = i4 - i5;
                int iQ3 = i;
                for (int i7 = 0; i7 < i6; i7++) {
                    iQ3 = ox1Var.q(iQ3);
                }
                int i8 = i5 - i4;
                int iQ4 = i2;
                for (int i9 = 0; i9 < i8; i9++) {
                    iQ4 = ox1Var.q(iQ4);
                }
                i3 = iQ3;
                for (int iQ5 = iQ4; i3 != iQ5; iQ5 = ox1Var.q(iQ5)) {
                    i3 = ox1Var.q(i3);
                }
            }
        }
        while (i > 0 && i != i3) {
            if (ox1Var.l(i)) {
                this.M.a();
            }
            i = ox1Var.q(i);
        }
        o(i2, i3);
    }

    public final Object L() {
        boolean z = this.S;
        wg wgVar = fs.a;
        if (!z) {
            Object objM = this.G.m();
            if (!this.y || (objM instanceof xn1)) {
                return objM instanceof le0 ? ((le0) objM).a : objM;
            }
        } else if (this.r) {
            ks.a("A call to createNode(), emitNode() or useNode() expected");
            return wgVar;
        }
        return wgVar;
    }

    public final void M(int i) throws Throwable {
        boolean zL = this.G.l(i);
        hs hsVar = this.M;
        if (zL) {
            hsVar.c();
            Object objN = this.G.n(i);
            hsVar.c();
            hsVar.h.add(objN);
        }
        N(this, i, zL, 0);
        hsVar.c();
        if (zL) {
            hsVar.a();
        }
    }

    public final boolean O(int i, boolean z) {
        el1 el1VarX;
        if ((i & 1) == 0 && (this.S || this.y)) {
            yw1 yw1Var = this.P;
            if (yw1Var != null && (el1VarX = x()) != null && yw1Var.a()) {
                int i2 = el1VarX.b;
                if ((i2 & 512) != 0) {
                    return true;
                }
                int i3 = i2 | 1;
                el1VarX.b = i3;
                el1VarX.b = (this.y ? i2 | 129 : i3 & (-129)) | 256;
                pa1 pa1Var = this.M.b.a;
                pa1Var.t(z91.c);
                oa1.q(pa1Var, 0, el1VarX);
                this.b.q(el1VarX);
                return false;
            }
        } else if (!z && A()) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0093  */
    /* JADX WARN: Code duplicated, block: B:30:0x009f  */
    /* JADX WARN: Code duplicated, block: B:38:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:40:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:42:0x00ea  */
    public final void P() {
        long jRotateLeft;
        if (this.s.isEmpty()) {
            this.l = this.G.s() + this.l;
            return;
        }
        ox1 ox1Var = this.G;
        int iG = ox1Var.g();
        int[] iArr = ox1Var.b;
        int i = ox1Var.g;
        Object objP = i < ox1Var.h ? ox1Var.p(iArr, i) : null;
        Object objF = ox1Var.f();
        int i2 = this.m;
        wg wgVar = fs.a;
        if (objP == null) {
            if (objF == null || iG != 207 || objF.equals(wgVar)) {
                jRotateLeft = Long.rotateLeft(Long.rotateLeft(this.T, 3) ^ ((long) iG), 3) ^ ((long) i2);
            } else {
                this.T = Long.rotateLeft(Long.rotateLeft(this.T, 3) ^ ((long) objF.hashCode()), 3) ^ ((long) i2);
            }
            V(null, (iArr[(ox1Var.g * 5) + 1] & 1073741824) != 0);
            H();
            ox1Var.e();
            if (objP != null) {
                if (objP instanceof Enum) {
                    this.T = Long.rotateRight(Long.rotateRight(this.T, 3) ^ ((long) ((Enum) objP).ordinal()), 3);
                } else {
                    this.T = Long.rotateRight(Long.rotateRight(this.T, 3) ^ ((long) objP.hashCode()), 3);
                }
            }
            if (objF == null && iG == 207 && !objF.equals(wgVar)) {
                this.T = Long.rotateRight(Long.rotateRight(this.T ^ ((long) i2), 3) ^ ((long) objF.hashCode()), 3);
                return;
            } else {
                this.T = Long.rotateRight(((long) iG) ^ Long.rotateRight(this.T ^ ((long) i2), 3), 3);
            }
        }
        jRotateLeft = Long.rotateLeft(Long.rotateLeft(this.T, 3) ^ ((long) (objP instanceof Enum ? ((Enum) objP).ordinal() : objP.hashCode())), 3);
        this.T = jRotateLeft;
        V(null, (iArr[(ox1Var.g * 5) + 1] & 1073741824) != 0);
        H();
        ox1Var.e();
        if (objP != null) {
            if (objF == null) {
            }
            this.T = Long.rotateRight(((long) iG) ^ Long.rotateRight(this.T ^ ((long) i2), 3), 3);
        } else if (objP instanceof Enum) {
            this.T = Long.rotateRight(Long.rotateRight(this.T, 3) ^ ((long) ((Enum) objP).ordinal()), 3);
        } else {
            this.T = Long.rotateRight(Long.rotateRight(this.T, 3) ^ ((long) objP.hashCode()), 3);
        }
    }

    public final void Q() {
        ox1 ox1Var = this.G;
        int i = ox1Var.i;
        this.l = i >= 0 ? ox1Var.b[(i * 5) + 1] & 67108863 : 0;
        ox1Var.t();
    }

    public final void R() {
        if (this.l != 0) {
            ks.a("No nodes can be emitted before calling skipAndEndGroup");
        }
        if (this.S) {
            return;
        }
        el1 el1VarX = x();
        if (el1VarX != null) {
            int i = el1VarX.b;
            if ((i & 128) == 0) {
                el1VarX.b = i | 16;
            }
        }
        if (this.s.isEmpty()) {
            Q();
        } else {
            H();
        }
    }

    /* JADX WARN: Code duplicated, block: B:173:0x0326  */
    /* JADX WARN: Code duplicated, block: B:176:0x033c  */
    /* JADX WARN: Code duplicated, block: B:179:0x0357  */
    /* JADX WARN: Code duplicated, block: B:180:0x035d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:181:0x035f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:183:0x0363  */
    /* JADX WARN: Code duplicated, block: B:185:0x036a  */
    /* JADX WARN: Code duplicated, block: B:187:0x036d  */
    /* JADX WARN: Code duplicated, block: B:188:0x036f  */
    /* JADX WARN: Code duplicated, block: B:192:0x039d  */
    /* JADX WARN: Code duplicated, block: B:193:0x039f  */
    /* JADX WARN: Code duplicated, block: B:22:0x0072  */
    /* JADX WARN: Code duplicated, block: B:25:0x007a  */
    /* JADX WARN: Code duplicated, block: B:26:0x007c  */
    /* JADX WARN: Code duplicated, block: B:29:0x0083  */
    /* JADX WARN: Code duplicated, block: B:31:0x0090  */
    /* JADX WARN: Code duplicated, block: B:32:0x0094 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:33:0x0096 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:34:0x0098  */
    /* JADX WARN: Code duplicated, block: B:36:0x009d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:37:0x009f  */
    /* JADX WARN: Code duplicated, block: B:41:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:44:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:49:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:52:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:57:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:58:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:61:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:62:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:66:0x010b  */
    /* JADX WARN: Code duplicated, block: B:69:0x0111  */
    /* JADX WARN: Code duplicated, block: B:71:0x0125  */
    /* JADX WARN: Code duplicated, block: B:72:0x0129  */
    /* JADX WARN: Code duplicated, block: B:77:0x014d  */
    /* JADX WARN: Code duplicated, block: B:79:0x0155  */
    /* JADX WARN: Code duplicated, block: B:80:0x015f  */
    /* JADX WARN: Code duplicated, block: B:83:0x0173  */
    /* JADX WARN: Code duplicated, block: B:84:0x0175  */
    /* JADX WARN: Code duplicated, block: B:86:0x0179  */
    /* JADX WARN: Code duplicated, block: B:88:0x0186  */
    /* JADX WARN: Code duplicated, block: B:91:0x018e  */
    /* JADX WARN: Code duplicated, block: B:93:0x0197  */
    public final void S(int i, int i2, Object obj, Object obj2) {
        long jRotateLeft;
        boolean z;
        boolean z2;
        boolean z3;
        ke0 ke0Var;
        ke0 ke0Var2;
        ArrayList arrayList;
        d21 d21Var;
        int i3;
        Object objValueOf;
        x21 x21Var;
        Object objG;
        q21 q21Var;
        sx1 sx1Var;
        int i4;
        Object obj3;
        int i5;
        int i6;
        Object[] objArr;
        Object[] objArr2;
        int i7;
        int i8;
        int i9;
        ox1 ox1Var;
        int[] iArr;
        ArrayList arrayList2;
        int i10;
        int i11;
        int i12;
        ox1 ox1Var2;
        int i13;
        Object objP;
        sx1 sx1Var2;
        int i14;
        ke0 ke0Var3;
        Object obj4 = obj;
        if (this.r) {
            ks.a("A call to createNode(), emitNode() or useNode() expected");
        }
        int i15 = this.m;
        Object obj5 = fs.a;
        if (obj4 == null) {
            if (obj2 == null || i != 207 || obj2.equals(obj5)) {
                jRotateLeft = Long.rotateLeft(Long.rotateLeft(this.T, 3) ^ ((long) i), 3) ^ ((long) i15);
            } else {
                this.T = Long.rotateLeft(Long.rotateLeft(this.T, 3) ^ ((long) obj2.hashCode()), 3) ^ ((long) i15);
            }
            if (obj4 == null) {
                this.m++;
            }
            if (i2 != 0) {
                z = true;
            } else {
                z = false;
            }
            if (this.S) {
                this.G.k++;
                sx1Var2 = this.I;
                i14 = sx1Var2.t;
                if (z) {
                    sx1Var2.P(i, obj5, true, obj5);
                } else if (obj2 != null) {
                    if (obj4 == null) {
                        obj4 = obj5;
                    }
                    sx1Var2.P(i, obj4, false, obj2);
                } else {
                    if (obj4 == null) {
                        obj4 = obj5;
                    }
                    sx1Var2.P(i, obj4, false, obj5);
                }
                ke0Var3 = this.j;
                if (ke0Var3 != null) {
                    int i16 = (-2) - i14;
                    op0 op0Var = new op0(-1, i, i16, -1);
                    ke0Var3.e.h(i16, new mf0(-1, this.k - ke0Var3.b, 0));
                    ke0Var3.d.add(op0Var);
                }
                u(z, null);
                return;
            }
            if (i2 != 1 && this.y) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (this.j == null) {
                int iG = this.G.g();
                if (!z2 && iG == i) {
                    ox1Var2 = this.G;
                    i13 = ox1Var2.g;
                    if (i13 < ox1Var2.h) {
                        objP = ox1Var2.p(ox1Var2.b, i13);
                    } else {
                        objP = null;
                    }
                    if (sm.d(obj4, objP)) {
                        V(obj2, z);
                        z3 = z2;
                    }
                }
                ox1Var = this.G;
                iArr = ox1Var.b;
                arrayList2 = new ArrayList();
                if (ox1Var.k <= 0) {
                    i10 = ox1Var.g;
                    while (i10 < ox1Var.h) {
                        int i17 = i10 * 5;
                        int i18 = iArr[i17];
                        Object objP2 = ox1Var.p(iArr, i10);
                        i11 = iArr[i17 + 1];
                        if ((i11 & 1073741824) != 0) {
                            i12 = 1;
                        } else {
                            i12 = i11 & 67108863;
                        }
                        arrayList2.add(new op0(objP2, i18, i10, i12));
                        i10 += iArr[i17 + 3];
                        z2 = z2;
                    }
                }
                z3 = z2;
                this.j = new ke0(this.k, arrayList2);
            } else {
                z3 = z2;
            }
            ke0Var = this.j;
            if (ke0Var != null) {
                arrayList = ke0Var.d;
                d21Var = ke0Var.e;
                i3 = ke0Var.b;
                if (obj4 != null) {
                    objValueOf = new un0(Integer.valueOf(i), obj4);
                } else {
                    objValueOf = Integer.valueOf(i);
                }
                x21Var = ((v11) ke0Var.f.getValue()).a;
                objG = x21Var.g(objValueOf);
                if (objG == null) {
                    objG = null;
                } else if (objG instanceof q21) {
                    q21Var = (q21) objG;
                    Object objK = q21Var.k(0);
                    if (q21Var.h()) {
                        x21Var.l(objValueOf);
                    }
                    if (q21Var.b == 1) {
                        x21Var.n(objValueOf, q21Var.e());
                    }
                    objG = objK;
                } else {
                    x21Var.l(objValueOf);
                }
                op0 op0Var2 = (op0) objG;
                if (!z3 || op0Var2 == null) {
                    this.G.k++;
                    this.S = true;
                    this.K = null;
                    if (this.I.w) {
                        sx1 sx1VarD = this.H.d();
                        this.I = sx1VarD;
                        sx1VarD.L();
                        this.J = false;
                        this.K = null;
                    }
                    this.I.d();
                    sx1Var = this.I;
                    int i19 = sx1Var.t;
                    if (z) {
                        sx1Var.P(i, obj5, true, obj5);
                        i4 = 0;
                    } else if (obj2 != null) {
                        if (obj != null) {
                            obj5 = obj;
                        }
                        i4 = 0;
                        sx1Var.P(i, obj5, false, obj2);
                    } else {
                        i4 = 0;
                        if (obj == null) {
                            obj3 = obj5;
                        } else {
                            obj3 = obj;
                        }
                        sx1Var.P(i, obj3, false, obj5);
                    }
                    this.N = this.I.b(i19);
                    int i20 = (-2) - i19;
                    op0 op0Var3 = new op0(-1, i, i20, -1);
                    d21Var.h(i20, new mf0(-1, this.k - i3, i4));
                    arrayList.add(op0Var3);
                    ArrayList arrayList3 = new ArrayList();
                    if (z) {
                        i5 = i4;
                    } else {
                        i5 = this.k;
                    }
                    ke0Var2 = new ke0(i5, arrayList3);
                } else {
                    int i21 = op0Var2.c;
                    arrayList.add(op0Var2);
                    mf0 mf0Var = (mf0) d21Var.b(i21);
                    this.k = (mf0Var != null ? mf0Var.b : -1) + i3;
                    mf0 mf0Var2 = (mf0) d21Var.b(i21);
                    int i22 = mf0Var2 != null ? mf0Var2.a : -1;
                    int i23 = ke0Var.c;
                    int i24 = i22 - i23;
                    int i25 = 8;
                    if (i22 <= i23) {
                        i6 = i24;
                        if (i23 > i22) {
                            Object[] objArr3 = d21Var.c;
                            long[] jArr = d21Var.a;
                            int length = jArr.length - 2;
                            if (length >= 0) {
                                int i26 = 0;
                                while (true) {
                                    long j = jArr[i26];
                                    if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                        int i27 = 8 - ((~(i26 - length)) >>> 31);
                                        int i28 = 0;
                                        while (i28 < i27) {
                                            if ((j & 255) >= 128) {
                                                objArr2 = objArr3;
                                            } else {
                                                mf0 mf0Var3 = (mf0) objArr3[(i26 << 3) + i28];
                                                int i29 = mf0Var3.a;
                                                if (i29 == i22) {
                                                    mf0Var3.a = i23;
                                                    objArr2 = objArr3;
                                                } else {
                                                    objArr2 = objArr3;
                                                    if (i22 + 1 <= i29 && i29 < i23) {
                                                        mf0Var3.a = i29 - 1;
                                                    }
                                                }
                                            }
                                            j >>= 8;
                                            i28++;
                                            objArr3 = objArr2;
                                        }
                                        objArr = objArr3;
                                        if (i27 != 8) {
                                            break;
                                        }
                                    } else {
                                        objArr = objArr3;
                                    }
                                    if (i26 == length) {
                                        break;
                                    }
                                    i26++;
                                    objArr3 = objArr;
                                }
                            }
                        }
                    } else {
                        Object[] objArr4 = d21Var.c;
                        long[] jArr2 = d21Var.a;
                        int length2 = jArr2.length - 2;
                        if (length2 >= 0) {
                            int i30 = 0;
                            while (true) {
                                long j2 = jArr2[i30];
                                if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                                    int i31 = 8 - ((~(i30 - length2)) >>> 31);
                                    int i32 = 0;
                                    while (i32 < i31) {
                                        if ((j2 & 255) < 128) {
                                            i9 = i25;
                                            mf0 mf0Var4 = (mf0) objArr4[(i30 << 3) + i32];
                                            i8 = i24;
                                            int i33 = mf0Var4.a;
                                            if (i33 == i22) {
                                                mf0Var4.a = i23;
                                            } else if (i23 <= i33 && i33 < i22) {
                                                mf0Var4.a = i33 + 1;
                                            }
                                        } else {
                                            i8 = i24;
                                            i9 = i25;
                                        }
                                        j2 >>= i9;
                                        i32++;
                                        i24 = i8;
                                        i25 = i9;
                                    }
                                    i6 = i24;
                                    if (i31 != i25) {
                                        break;
                                    }
                                } else {
                                    i6 = i24;
                                }
                                if (i30 == length2) {
                                    break;
                                }
                                i30++;
                                i24 = i6;
                                i25 = 8;
                            }
                        } else {
                            i6 = i24;
                        }
                    }
                    hs hsVar = this.M;
                    int i34 = hsVar.f;
                    he0 he0Var = hsVar.a;
                    hsVar.f = (i21 - he0Var.G.g) + i34;
                    this.G.r(i21);
                    if (i6 > 0) {
                        hsVar.d(false);
                        gm0 gm0Var = hsVar.d;
                        ox1 ox1Var3 = he0Var.G;
                        if (ox1Var3.c > 0 && gm0Var.a(-2) != (i7 = ox1Var3.i)) {
                            if (!hsVar.c && hsVar.e) {
                                hsVar.d(false);
                                hsVar.b.a.t(s91.c);
                                hsVar.c = true;
                            }
                            if (i7 > 0) {
                                be0 be0VarA = ox1Var3.a(i7);
                                gm0Var.c(i7);
                                hsVar.d(false);
                                pa1 pa1Var = hsVar.b.a;
                                pa1Var.t(r91.c);
                                oa1.q(pa1Var, 0, be0VarA);
                                hsVar.c = true;
                            }
                        }
                        pa1 pa1Var2 = hsVar.b.a;
                        pa1Var2.t(w91.c);
                        pa1Var2.c[pa1Var2.d - pa1Var2.a[pa1Var2.b - 1].a] = i6;
                    }
                    V(obj2, z);
                    ke0Var2 = null;
                }
            } else {
                ke0Var2 = null;
            }
            u(z, ke0Var2);
        }
        jRotateLeft = Long.rotateLeft(Long.rotateLeft(this.T, 3) ^ ((long) (obj4 instanceof Enum ? ((Enum) obj4).ordinal() : obj4.hashCode())), 3);
        this.T = jRotateLeft;
        if (obj4 == null) {
            this.m++;
        }
        if (i2 != 0) {
            z = true;
        } else {
            z = false;
        }
        if (this.S) {
            this.G.k++;
            sx1Var2 = this.I;
            i14 = sx1Var2.t;
            if (z) {
                sx1Var2.P(i, obj5, true, obj5);
            } else if (obj2 != null) {
                if (obj4 == null) {
                    obj4 = obj5;
                }
                sx1Var2.P(i, obj4, false, obj2);
            } else {
                if (obj4 == null) {
                    obj4 = obj5;
                }
                sx1Var2.P(i, obj4, false, obj5);
            }
            ke0Var3 = this.j;
            if (ke0Var3 != null) {
                int i110 = (-2) - i14;
                op0 op0Var4 = new op0(-1, i, i110, -1);
                ke0Var3.e.h(i110, new mf0(-1, this.k - ke0Var3.b, 0));
                ke0Var3.d.add(op0Var4);
            }
            u(z, null);
            return;
        }
        if (i2 != 1) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (this.j == null) {
            int iG2 = this.G.g();
            if (!z2) {
                ox1Var2 = this.G;
                i13 = ox1Var2.g;
                if (i13 < ox1Var2.h) {
                    objP = ox1Var2.p(ox1Var2.b, i13);
                } else {
                    objP = null;
                }
                if (sm.d(obj4, objP)) {
                    V(obj2, z);
                    z3 = z2;
                }
            }
            ox1Var = this.G;
            iArr = ox1Var.b;
            arrayList2 = new ArrayList();
            if (ox1Var.k <= 0) {
                i10 = ox1Var.g;
                while (i10 < ox1Var.h) {
                    int i111 = i10 * 5;
                    int i112 = iArr[i111];
                    Object objP3 = ox1Var.p(iArr, i10);
                    i11 = iArr[i111 + 1];
                    if ((i11 & 1073741824) != 0) {
                        i12 = 1;
                    } else {
                        i12 = i11 & 67108863;
                    }
                    arrayList2.add(new op0(objP3, i112, i10, i12));
                    i10 += iArr[i111 + 3];
                    z2 = z2;
                }
            }
            z3 = z2;
            this.j = new ke0(this.k, arrayList2);
        } else {
            z3 = z2;
        }
        ke0Var = this.j;
        if (ke0Var != null) {
            arrayList = ke0Var.d;
            d21Var = ke0Var.e;
            i3 = ke0Var.b;
            if (obj4 != null) {
                objValueOf = new un0(Integer.valueOf(i), obj4);
            } else {
                objValueOf = Integer.valueOf(i);
            }
            x21Var = ((v11) ke0Var.f.getValue()).a;
            objG = x21Var.g(objValueOf);
            if (objG == null) {
                objG = null;
            } else if (objG instanceof q21) {
                q21Var = (q21) objG;
                Object objK2 = q21Var.k(0);
                if (q21Var.h()) {
                    x21Var.l(objValueOf);
                }
                if (q21Var.b == 1) {
                    x21Var.n(objValueOf, q21Var.e());
                }
                objG = objK2;
            } else {
                x21Var.l(objValueOf);
            }
            op0 op0Var5 = (op0) objG;
            if (z3) {
            }
            this.G.k++;
            this.S = true;
            this.K = null;
            if (this.I.w) {
                sx1 sx1VarD2 = this.H.d();
                this.I = sx1VarD2;
                sx1VarD2.L();
                this.J = false;
                this.K = null;
            }
            this.I.d();
            sx1Var = this.I;
            int i113 = sx1Var.t;
            if (z) {
                sx1Var.P(i, obj5, true, obj5);
                i4 = 0;
            } else if (obj2 != null) {
                if (obj != null) {
                    obj5 = obj;
                }
                i4 = 0;
                sx1Var.P(i, obj5, false, obj2);
            } else {
                i4 = 0;
                if (obj == null) {
                    obj3 = obj5;
                } else {
                    obj3 = obj;
                }
                sx1Var.P(i, obj3, false, obj5);
            }
            this.N = this.I.b(i113);
            int i210 = (-2) - i113;
            op0 op0Var6 = new op0(-1, i, i210, -1);
            d21Var.h(i210, new mf0(-1, this.k - i3, i4));
            arrayList.add(op0Var6);
            ArrayList arrayList4 = new ArrayList();
            if (z) {
                i5 = i4;
            } else {
                i5 = this.k;
            }
            ke0Var2 = new ke0(i5, arrayList4);
        } else {
            ke0Var2 = null;
        }
        u(z, ke0Var2);
    }

    public final void T() {
        S(-127, 0, null, null);
    }

    public final void U(int i, c91 c91Var) {
        S(i, 0, c91Var, null);
    }

    public final void V(Object obj, boolean z) {
        if (z) {
            ox1 ox1Var = this.G;
            if (ox1Var.k <= 0) {
                if ((ox1Var.b[(ox1Var.g * 5) + 1] & 1073741824) == 0) {
                    li1.a("Expected a node group");
                }
                ox1Var.u();
                return;
            }
            return;
        }
        if (obj != null && this.G.f() != obj) {
            hs hsVar = this.M;
            hsVar.getClass();
            hsVar.d(false);
            pa1 pa1Var = hsVar.b.a;
            pa1Var.t(ha1.c);
            oa1.q(pa1Var, 0, obj);
        }
        this.G.u();
    }

    public final void W(int i) {
        int i2;
        int i3;
        if (this.j != null) {
            S(i, 0, null, null);
            return;
        }
        if (this.r) {
            ks.a("A call to createNode(), emitNode() or useNode() expected");
        }
        this.T = Long.rotateLeft(Long.rotateLeft(this.T, 3) ^ ((long) i), 3) ^ ((long) this.m);
        this.m++;
        ox1 ox1Var = this.G;
        boolean z = this.S;
        wg wgVar = fs.a;
        if (z) {
            ox1Var.k++;
            this.I.P(i, wgVar, false, wgVar);
            u(false, null);
            return;
        }
        if (ox1Var.g() == i && ((i3 = ox1Var.g) >= ox1Var.h || (ox1Var.b[(i3 * 5) + 1] & 536870912) == 0)) {
            ox1Var.u();
            u(false, null);
            return;
        }
        if (ox1Var.k <= 0 && (i2 = ox1Var.g) != ox1Var.h) {
            int i4 = this.k;
            I();
            this.M.e(i4, ox1Var.s());
            p5.V(this.s, i2, ox1Var.g);
        }
        ox1Var.k++;
        this.S = true;
        this.K = null;
        if (this.I.w) {
            sx1 sx1VarD = this.H.d();
            this.I = sx1VarD;
            sx1VarD.L();
            this.J = false;
            this.K = null;
        }
        sx1 sx1Var = this.I;
        sx1Var.d();
        int i5 = sx1Var.t;
        sx1Var.P(i, wgVar, false, wgVar);
        this.N = sx1Var.b(i5);
        u(false, null);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x006e  */
    public final he0 X(int i) {
        el1 el1Var;
        boolean z;
        W(i);
        boolean z2 = this.S;
        p1 p1Var = this.g;
        ArrayList arrayList = this.E;
        ss ssVar = this.h;
        if (z2) {
            el1 el1Var2 = new el1(ssVar);
            arrayList.add(el1Var2);
            h0(el1Var2);
            el1Var2.e = this.B;
            el1Var2.b &= -17;
            p1Var.p();
            return this;
        }
        int i2 = this.G.i;
        ArrayList arrayList2 = this.s;
        int iY = p5.y(i2, arrayList2);
        bn0 bn0Var = iY >= 0 ? (bn0) arrayList2.remove(iY) : null;
        Object objM = this.G.m();
        if (sm.d(objM, fs.a)) {
            el1Var = new el1(ssVar);
            h0(el1Var);
        } else {
            objM.getClass();
            el1Var = (el1) objM;
        }
        if (bn0Var == null) {
            int i3 = el1Var.b;
            boolean z3 = (i3 & 64) != 0;
            if (z3) {
                el1Var.b = i3 & (-65);
            }
            if (z3) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = true;
        }
        int i4 = el1Var.b;
        el1Var.b = z ? i4 | 8 : i4 & (-9);
        arrayList.add(el1Var);
        el1Var.e = this.B;
        el1Var.b &= -17;
        p1Var.p();
        int i5 = el1Var.b;
        if ((i5 & 256) != 0) {
            el1Var.b = (i5 & (-257)) | 512;
            pa1 pa1Var = this.M.b.a;
            pa1Var.t(fa1.c);
            oa1.q(pa1Var, 0, el1Var);
            if (!this.y) {
                int i6 = el1Var.b;
                if ((i6 & 128) != 0) {
                    this.y = true;
                    this.z = this.G.i;
                    el1Var.b = i6 | 1024;
                }
            }
        }
        return this;
    }

    public final void Y(Object obj) {
        if (!this.S && this.G.g() == 207 && !sm.d(this.G.f(), obj) && this.z < 0) {
            this.z = this.G.g;
            this.y = true;
        }
        S(207, 0, null, obj);
    }

    public final void Z() {
        S(125, 2, null, null);
        this.r = true;
    }

    public final void a() {
        i();
        this.i.clear();
        this.n.b = 0;
        this.t.b = 0;
        this.x.b = 0;
        this.v = null;
        c80 c80Var = this.O;
        c80Var.b.q();
        c80Var.a.q();
        this.T = 0L;
        this.A = 0;
        this.r = false;
        this.S = false;
        this.y = false;
        this.F = false;
        this.z = -1;
        ox1 ox1Var = this.G;
        if (!ox1Var.f) {
            ox1Var.c();
        }
        if (this.I.w) {
            return;
        }
        v();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void a0() {
        this.m = 0;
        this.G = this.c.c();
        S(100, 0, null, null);
        ns nsVar = this.b;
        nsVar.t();
        xe1 xe1VarI = nsVar.i();
        this.x.c(this.w ? 1 : 0);
        this.w = f(xe1VarI);
        this.K = null;
        if (!this.q) {
            this.q = nsVar.e();
        }
        boolean zF = this.C;
        if (!zF) {
            zF = nsVar.f();
            this.C = zF;
        }
        if (zF) {
            k40 k40Var = rs.a;
            k40Var.getClass();
            xe1VarI = xe1VarI.b(k40Var, new f02(z()));
        }
        this.u = xe1VarI;
        Set set = (Set) p5.T(xe1VarI, kl0.a);
        if (set != null) {
            set.add(w());
            nsVar.o(set);
        }
        S(Long.hashCode(nsVar.g()), 0, null, null);
    }

    public final void b(od0 od0Var, Object obj) {
        if (this.S) {
            pa1 pa1Var = this.O.a;
            pa1Var.t(ia1.c);
            oa1.q(pa1Var, 0, obj);
            od0Var.getClass();
            wa2.f(2, od0Var);
            oa1.q(pa1Var, 1, od0Var);
            return;
        }
        hs hsVar = this.M;
        hsVar.b();
        pa1 pa1Var2 = hsVar.b.a;
        pa1Var2.t(ia1.c);
        od0Var.getClass();
        wa2.f(2, od0Var);
        oa1.r(pa1Var2, 0, obj, 1, od0Var);
    }

    public final boolean b0(el1 el1Var, Object obj) {
        be0 be0Var = el1Var.c;
        if (be0Var == null) {
            return false;
        }
        int iA = this.G.a.a(to1.k(be0Var));
        if (!this.F || iA < this.G.g) {
            return false;
        }
        ArrayList arrayList = this.s;
        int iY = p5.y(iA, arrayList);
        if (iY < 0) {
            int i = -(iY + 1);
            if (!(obj instanceof h00)) {
                obj = null;
            }
            arrayList.add(i, new bn0(el1Var, iA, obj));
            return true;
        }
        bn0 bn0Var = (bn0) arrayList.get(iY);
        if (!(obj instanceof h00)) {
            bn0Var.c = null;
            return true;
        }
        Object obj2 = bn0Var.c;
        if (obj2 == null) {
            bn0Var.c = obj;
            return true;
        }
        if (obj2 instanceof y21) {
            ((y21) obj2).a(obj);
            return true;
        }
        y21 y21Var = jr1.a;
        y21 y21Var2 = new y21(2);
        y21Var2.k(obj2);
        y21Var2.k(obj);
        bn0Var.c = y21Var2;
        return true;
    }

    public final boolean c(float f) {
        Object objD = D();
        if ((objD instanceof Float) && f == ((Number) objD).floatValue()) {
            return false;
        }
        h0(Float.valueOf(f));
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0091 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x0093 A[LOOP:1: B:20:0x0043->B:35:0x0093, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:43:0x0096 A[EDGE_INSN: B:43:0x0096->B:36:0x0096 BREAK  A[LOOP:1: B:20:0x0043->B:35:0x0093], SYNTHETIC] */
    public final void c0(x21 x21Var) {
        ArrayList arrayList = this.s;
        for (int iZ = d91.z(arrayList); -1 < iZ; iZ--) {
            bn0 bn0Var = (bn0) arrayList.get(iZ);
            be0 be0Var = bn0Var.a.c;
            be0 be0VarK = be0Var != null ? to1.k(be0Var) : null;
            if (be0VarK == null || !be0VarK.a()) {
                arrayList.remove(iZ);
            } else {
                int i = bn0Var.b;
                int i2 = be0VarK.a;
                if (i != i2) {
                    bn0Var.b = i2;
                }
            }
        }
        Object[] objArr = x21Var.b;
        Object[] objArr2 = x21Var.c;
        long[] jArr = x21Var.a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i3 = 0;
            while (true) {
                long j = jArr[i3];
                if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i3 != length) {
                        break;
                        break;
                    }
                    i3++;
                } else {
                    int i4 = 8 - ((~(i3 - length)) >>> 31);
                    for (int i5 = 0; i5 < i4; i5++) {
                        if ((255 & j) < 128) {
                            int i6 = (i3 << 3) + i5;
                            Object obj = objArr[i6];
                            Object obj2 = objArr2[i6];
                            obj.getClass();
                            el1 el1Var = (el1) obj;
                            be0 be0Var2 = el1Var.c;
                            if (be0Var2 != null) {
                                int i7 = to1.k(be0Var2).a;
                                if (obj2 == v01.p) {
                                    obj2 = null;
                                }
                                arrayList.add(new bn0(el1Var, i7, obj2));
                            }
                        }
                        j >>= 8;
                    }
                    if (i4 != 8) {
                        break;
                    } else if (i3 != length) {
                        break;
                    } else {
                        i3++;
                    }
                }
            }
        }
        so.Y(arrayList, p5.d);
    }

    public final boolean d(int i) {
        Object objD = D();
        if ((objD instanceof Integer) && i == ((Number) objD).intValue()) {
            return false;
        }
        h0(Integer.valueOf(i));
        return true;
    }

    public final void d0(int i, int i2) {
        if (i0(i) != i2) {
            if (i < 0) {
                b21 b21Var = this.p;
                if (b21Var == null) {
                    b21Var = new b21();
                    this.p = b21Var;
                }
                b21Var.f(i, i2);
                return;
            }
            int[] iArr = this.o;
            if (iArr == null) {
                int i3 = this.G.c;
                int[] iArr2 = new int[i3];
                Arrays.fill(iArr2, 0, i3, -1);
                this.o = iArr2;
                iArr = iArr2;
            }
            iArr[i] = i2;
        }
    }

    public final boolean e(long j) {
        Object objD = D();
        if ((objD instanceof Long) && j == ((Number) objD).longValue()) {
            return false;
        }
        h0(Long.valueOf(j));
        return true;
    }

    public final void e0(int i, int i2) {
        int iI0 = i0(i);
        if (iI0 != i2) {
            int i3 = i2 - iI0;
            ArrayList arrayList = this.i;
            int size = arrayList.size() - 1;
            while (i != -1) {
                int iI1 = i0(i) + i3;
                d0(i, iI1);
                for (int i4 = size; -1 < i4; i4--) {
                    ke0 ke0Var = (ke0) arrayList.get(i4);
                    if (ke0Var != null && ke0Var.a(i, iI1)) {
                        size = i4 - 1;
                        break;
                    }
                }
                ox1 ox1Var = this.G;
                if (i < 0) {
                    i = ox1Var.i;
                } else if (ox1Var.l(i)) {
                    return;
                } else {
                    i = this.G.q(i);
                }
            }
        }
    }

    public final boolean f(Object obj) {
        if (sm.d(D(), obj)) {
            return false;
        }
        h0(obj);
        return true;
    }

    public final xe1 f0(xe1 xe1Var, xe1 xe1Var2) {
        xe1Var.getClass();
        we1 we1Var = new we1(xe1Var);
        we1Var.putAll(xe1Var2);
        xe1 xe1VarA = we1Var.a();
        U(204, ks.d);
        D();
        h0(xe1VarA);
        D();
        h0(xe1Var2);
        p(false);
        return xe1VarA;
    }

    public final boolean g(boolean z) {
        Object objD = D();
        if ((objD instanceof Boolean) && z == ((Boolean) objD).booleanValue()) {
            return false;
        }
        h0(Boolean.valueOf(z));
        return true;
    }

    public final void g0(Object obj) {
        if (obj instanceof jm1) {
            le0 le0Var = new le0((jm1) obj, this.m - 1);
            if (this.S) {
                pa1 pa1Var = this.M.b.a;
                pa1Var.t(y91.c);
                oa1.q(pa1Var, 0, le0Var);
            }
            this.d.add(obj);
            obj = le0Var;
        }
        h0(obj);
    }

    public final boolean h(Object obj) {
        if (D() == obj) {
            return false;
        }
        h0(obj);
        return true;
    }

    public final void h0(Object obj) {
        if (this.S) {
            sx1 sx1Var = this.I;
            if (sx1Var.n <= 0 || sx1Var.i == sx1Var.k) {
                sx1Var.E(obj);
                return;
            }
            d21 d21Var = sx1Var.s;
            if (d21Var == null) {
                d21Var = new d21();
            }
            sx1Var.s = d21Var;
            int i = sx1Var.v;
            Object objB = d21Var.b(i);
            if (objB == null) {
                objB = new q21();
                d21Var.h(i, objB);
            }
            ((q21) objB).a(obj);
            return;
        }
        ox1 ox1Var = this.G;
        boolean z = ox1Var.n;
        hs hsVar = this.M;
        if (!z) {
            be0 be0VarA = ox1Var.a(ox1Var.i);
            pa1 pa1Var = hsVar.b.a;
            pa1Var.t(g91.c);
            oa1.r(pa1Var, 0, be0VarA, 1, obj);
            return;
        }
        int iD = (ox1Var.l - rx1.d(ox1Var.b, ox1Var.i)) - 1;
        if (hsVar.a.G.i - hsVar.f >= 0) {
            hsVar.d(true);
            pa1 pa1Var2 = hsVar.b.a;
            pa1Var2.t(t91.g);
            oa1.q(pa1Var2, 0, obj);
            pa1Var2.c[pa1Var2.d - pa1Var2.a[pa1Var2.b - 1].a] = iD;
            return;
        }
        ox1 ox1Var2 = this.G;
        be0 be0VarA2 = ox1Var2.a(ox1Var2.i);
        pa1 pa1Var3 = hsVar.b.a;
        pa1Var3.t(t91.f);
        oa1.r(pa1Var3, 0, obj, 1, be0VarA2);
        pa1Var3.c[pa1Var3.d - pa1Var3.a[pa1Var3.b - 1].a] = iD;
    }

    public final void i() {
        this.j = null;
        this.k = 0;
        this.l = 0;
        this.T = 0L;
        this.r = false;
        hs hsVar = this.M;
        hsVar.c = false;
        hsVar.d.b = 0;
        hsVar.f = 0;
        hsVar.e = true;
        hsVar.g = 0;
        hsVar.h.clear();
        hsVar.i = -1;
        hsVar.j = -1;
        hsVar.k = -1;
        hsVar.l = 0;
        this.E.clear();
        this.o = null;
        this.p = null;
    }

    public final int i0(int i) {
        int i2;
        if (i >= 0) {
            int[] iArr = this.o;
            return (iArr == null || (i2 = iArr[i]) < 0) ? this.G.o(i) : i2;
        }
        b21 b21Var = this.p;
        if (b21Var != null && b21Var.c(i) >= 0) {
            int iC = b21Var.c(i);
            if (iC >= 0) {
                return b21Var.c[iC];
            }
            h81.h(hz1.k("Cannot find value for key ", i));
        }
        return 0;
    }

    public final Object j(ak1 ak1Var) {
        return p5.T(l(), ak1Var);
    }

    public final void j0() {
        if (!this.r) {
            ks.a("A call to createNode(), emitNode() or useNode() expected was not expected");
        }
        this.r = false;
        if (this.S) {
            ks.a("useNode() called while inserting");
        }
        ox1 ox1Var = this.G;
        Object objN = ox1Var.n(ox1Var.i);
        hs hsVar = this.M;
        hsVar.c();
        hsVar.h.add(objN);
        if (this.y && (objN instanceof nr)) {
            hsVar.b();
            hsVar.b.a.t(ka1.c);
        }
    }

    public final void k(zc0 zc0Var) {
        if (!this.r) {
            ks.a("A call to createNode(), emitNode() or useNode() expected was not expected");
        }
        this.r = false;
        if (!this.S) {
            ks.a("createNode() can only be called when inserting");
        }
        gm0 gm0Var = this.n;
        int i = gm0Var.a[gm0Var.b - 1];
        sx1 sx1Var = this.I;
        be0 be0VarB = sx1Var.b(sx1Var.v);
        this.l++;
        c80 c80Var = this.O;
        pa1 pa1Var = c80Var.a;
        pa1Var.t(t91.d);
        oa1.q(pa1Var, 0, zc0Var);
        pa1Var.c[pa1Var.d - pa1Var.a[pa1Var.b - 1].a] = i;
        oa1.q(pa1Var, 1, be0VarB);
        pa1 pa1Var2 = c80Var.b;
        pa1Var2.t(t91.e);
        pa1Var2.c[pa1Var2.d - pa1Var2.a[pa1Var2.b - 1].a] = i;
        oa1.q(pa1Var2, 0, be0VarB);
    }

    public final xe1 l() {
        xe1 xe1Var;
        xe1 xe1Var2 = this.K;
        if (xe1Var2 != null) {
            return xe1Var2;
        }
        int iQ = this.G.i;
        boolean z = this.S;
        c91 c91Var = ks.c;
        if (z && this.J) {
            int iD = this.I.v;
            while (iD > 0) {
                if (this.I.r(iD) == 202 && sm.d(this.I.s(iD), c91Var)) {
                    Object objP = this.I.p(iD);
                    objP.getClass();
                    xe1 xe1Var3 = (xe1) objP;
                    this.K = xe1Var3;
                    return xe1Var3;
                }
                sx1 sx1Var = this.I;
                iD = sx1Var.D(sx1Var.b, iD);
            }
        }
        if (this.G.c > 0) {
            while (iQ > 0) {
                if (this.G.i(iQ) == 202) {
                    ox1 ox1Var = this.G;
                    if (sm.d(ox1Var.p(ox1Var.b, iQ), c91Var)) {
                        d21 d21Var = this.v;
                        if (d21Var == null || (xe1Var = (xe1) d21Var.b(iQ)) == null) {
                            ox1 ox1Var2 = this.G;
                            Object objB = ox1Var2.b(ox1Var2.b, iQ);
                            objB.getClass();
                            xe1Var = (xe1) objB;
                        }
                        this.K = xe1Var;
                        return xe1Var;
                    }
                }
                iQ = this.G.q(iQ);
            }
        }
        xe1 xe1Var4 = this.u;
        this.K = xe1Var4;
        return xe1Var4;
    }

    public final vr m() {
        Collection collection;
        if (!this.b.k()) {
            return null;
        }
        sv0 sv0VarQ = d91.q();
        sx1 sx1Var = this.I;
        sv0VarQ.addAll(np0.i(sx1Var, null, sx1Var.t, null));
        ox1 ox1Var = this.G;
        boolean z = ox1Var.f;
        int[] iArr = ox1Var.b;
        if (z || ox1Var.c == 0) {
            collection = t50.f;
        } else {
            ok1 ok1Var = new ok1(ox1Var);
            int iQ = ox1Var.i;
            Object objValueOf = Integer.valueOf(ox1Var.l - rx1.d(iArr, iQ));
            while (iQ >= 0) {
                ok1Var.g(ox1Var.i(iQ), ox1Var.k(iQ) ? ox1Var.p(iArr, iQ) : fs.a, ox1Var.a.f(iQ), objValueOf);
                objValueOf = ox1Var.a(iQ);
                iQ = ox1Var.q(iQ);
            }
            collection = (ArrayList) ok1Var.a;
        }
        sv0VarQ.addAll(collection);
        sv0VarQ.addAll(E());
        return new vr(d91.m(sv0VarQ), this.C);
    }

    public final void n(x21 x21Var, od0 od0Var) {
        ArrayList arrayList = this.s;
        if (this.F) {
            ks.a("Reentrant composition is not supported");
        }
        this.g.p();
        Trace.beginSection("Compose:recompose");
        try {
            this.B = Long.hashCode(dy1.h().g());
            this.v = null;
            c0(x21Var);
            this.k = 0;
            byte b = 1;
            this.F = true;
            try {
                a0();
                Object objD = D();
                if (objD != od0Var && od0Var != null) {
                    h0(od0Var);
                }
                ge0 ge0Var = this.D;
                f31 f31VarA = jy1.a();
                try {
                    f31VarA.b(ge0Var);
                    c91 c91Var = ks.a;
                    if (od0Var != null) {
                        U(200, c91Var);
                        to1.C(this, od0Var);
                        p(false);
                    } else if (!this.w || objD == null || objD.equals(fs.a)) {
                        P();
                    } else {
                        U(200, c91Var);
                        wa2.f(2, objD);
                        to1.C(this, (od0) objD);
                        p(false);
                    }
                    f31VarA.k(f31VarA.h - 1);
                    t();
                    this.F = false;
                    arrayList.clear();
                    if (!this.I.w) {
                        ks.a("Check failed");
                    }
                    v();
                    Trace.endSection();
                } catch (Throwable th) {
                    f31VarA.k(f31VarA.h - 1);
                    throw th;
                }
            } catch (Throwable th2) {
                try {
                    vy0.W(th2, new de0(this, b));
                    throw th2;
                } catch (Throwable th3) {
                    this.F = false;
                    arrayList.clear();
                    a();
                    if (!this.I.w) {
                        ks.a("Check failed");
                    }
                    v();
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            Trace.endSection();
            throw th4;
        }
    }

    public final void o(int i, int i2) {
        if (i <= 0 || i == i2) {
            return;
        }
        o(this.G.q(i), i2);
        if (this.G.l(i)) {
            Object objN = this.G.n(i);
            hs hsVar = this.M;
            hsVar.c();
            hsVar.h.add(objN);
        }
    }

    /* JADX WARN: Code duplicated, block: B:150:0x039a  */
    /* JADX WARN: Code duplicated, block: B:202:0x050c  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v29, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v32 */
    public final void p(boolean z) {
        long jRotateRight;
        gm0 gm0Var;
        ArrayList arrayList;
        int i;
        ?? r3;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        gm0 gm0Var2;
        int i7;
        y21 y21Var;
        int i8;
        int i9;
        ArrayList arrayList2;
        ArrayList arrayList3;
        HashSet hashSet;
        int i10;
        int i11;
        Object[] objArr;
        long[] jArr;
        int i12;
        Object[] objArr2;
        long[] jArr2;
        int i13;
        Object[] objArr3;
        long[] jArr3;
        int i14;
        Object[] objArr4;
        long[] jArr4;
        long jRotateRight2;
        gm0 gm0Var3 = this.n;
        int i15 = gm0Var3.a[gm0Var3.b - 2] - 1;
        boolean z2 = this.S;
        wg wgVar = fs.a;
        if (z2) {
            sx1 sx1Var = this.I;
            int i16 = sx1Var.v;
            int iR = sx1Var.r(i16);
            Object objS = this.I.s(i16);
            Object objP = this.I.p(i16);
            if (objS != null) {
                jRotateRight2 = Long.rotateRight(this.T, 3) ^ ((long) (objS instanceof Enum ? ((Enum) objS).ordinal() : objS.hashCode()));
            } else if (objP == null || iR != 207 || objP.equals(wgVar)) {
                jRotateRight2 = Long.rotateRight(this.T ^ ((long) i15), 3) ^ ((long) iR);
            } else {
                this.T = Long.rotateRight(Long.rotateRight(this.T ^ ((long) i15), 3) ^ ((long) objP.hashCode()), 3);
            }
            this.T = Long.rotateRight(jRotateRight2, 3);
        } else {
            ox1 ox1Var = this.G;
            int i17 = ox1Var.i;
            int i18 = ox1Var.i(i17);
            ox1 ox1Var2 = this.G;
            Object objP2 = ox1Var2.p(ox1Var2.b, i17);
            ox1 ox1Var3 = this.G;
            Object objB = ox1Var3.b(ox1Var3.b, i17);
            if (objP2 != null) {
                jRotateRight = Long.rotateRight(this.T, 3) ^ ((long) (objP2 instanceof Enum ? ((Enum) objP2).ordinal() : objP2.hashCode()));
            } else if (objB == null || i18 != 207 || objB.equals(wgVar)) {
                jRotateRight = Long.rotateRight(this.T ^ ((long) i15), 3) ^ ((long) i18);
            } else {
                this.T = Long.rotateRight(Long.rotateRight(this.T ^ ((long) i15), 3) ^ ((long) objB.hashCode()), 3);
            }
            this.T = Long.rotateRight(jRotateRight, 3);
        }
        int i19 = this.l;
        ke0 ke0Var = this.j;
        ArrayList arrayList4 = this.s;
        hs hsVar = this.M;
        if (ke0Var != null) {
            d21 d21Var = ke0Var.e;
            int i20 = ke0Var.b;
            ArrayList arrayList5 = ke0Var.a;
            if (arrayList5.size() > 0) {
                ArrayList arrayList6 = ke0Var.d;
                HashSet hashSet2 = new HashSet(arrayList6.size());
                int size = arrayList6.size();
                for (int i21 = 0; i21 < size; i21++) {
                    hashSet2.add(arrayList6.get(i21));
                }
                i = -1;
                y21 y21Var2 = jr1.a;
                y21 y21Var3 = new y21();
                int size2 = arrayList6.size();
                int size3 = arrayList5.size();
                int i22 = 0;
                int i23 = 0;
                int i24 = 0;
                while (i22 < size3) {
                    op0 op0Var = (op0) arrayList5.get(i22);
                    if (hashSet2.contains(op0Var)) {
                        gm0Var2 = gm0Var3;
                        i7 = i22;
                        if (!y21Var3.c(op0Var)) {
                            int i25 = i23;
                            if (i25 < size2) {
                                op0 op0Var2 = (op0) arrayList6.get(i25);
                                if (op0Var2 != op0Var) {
                                    mf0 mf0Var = (mf0) d21Var.b(op0Var2.c);
                                    int i26 = mf0Var != null ? mf0Var.b : -1;
                                    y21Var3.a(op0Var2);
                                    i10 = i24;
                                    if (i26 != i10) {
                                        mf0 mf0Var2 = (mf0) d21Var.b(op0Var2.c);
                                        int i27 = mf0Var2 != null ? mf0Var2.c : op0Var2.d;
                                        y21Var = y21Var3;
                                        int i28 = i26 + i20;
                                        i8 = size2;
                                        int i29 = i10 + i20;
                                        if (i27 > 0) {
                                            i9 = i20;
                                            int i30 = hsVar.l;
                                            if (i30 > 0) {
                                                arrayList2 = arrayList5;
                                                if (hsVar.j == i28 - i30 && hsVar.k == i29 - i30) {
                                                    hsVar.l = i30 + i27;
                                                }
                                            } else {
                                                arrayList2 = arrayList5;
                                            }
                                            hsVar.c();
                                            hsVar.j = i28;
                                            hsVar.k = i29;
                                            hsVar.l = i27;
                                        } else {
                                            i9 = i20;
                                            arrayList2 = arrayList5;
                                            hsVar.getClass();
                                        }
                                        if (i26 <= i10) {
                                            int i31 = i27;
                                            arrayList4 = arrayList4;
                                            arrayList3 = arrayList6;
                                            hashSet = hashSet2;
                                            if (i10 > i26) {
                                                Object[] objArr5 = d21Var.c;
                                                long[] jArr5 = d21Var.a;
                                                int length = jArr5.length - 2;
                                                if (length >= 0) {
                                                    int i32 = 0;
                                                    while (true) {
                                                        long j = jArr5[i32];
                                                        if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                                            int i33 = 8 - ((~(i32 - length)) >>> 31);
                                                            int i34 = 0;
                                                            while (i34 < i33) {
                                                                if ((j & 255) < 128) {
                                                                    objArr2 = objArr5;
                                                                    mf0 mf0Var3 = (mf0) objArr5[(i32 << 3) + i34];
                                                                    jArr2 = jArr5;
                                                                    int i35 = mf0Var3.b;
                                                                    i13 = i26;
                                                                    if (i26 <= i35 && i35 < i13 + i31) {
                                                                        mf0Var3.b = (i35 - i13) + i10;
                                                                    } else if (i13 + 1 <= i35 && i35 < i10) {
                                                                        mf0Var3.b = i35 - i31;
                                                                    }
                                                                } else {
                                                                    objArr2 = objArr5;
                                                                    jArr2 = jArr5;
                                                                    i13 = i26;
                                                                }
                                                                j >>= 8;
                                                                i34++;
                                                                jArr5 = jArr2;
                                                                objArr5 = objArr2;
                                                                i26 = i13;
                                                            }
                                                            objArr = objArr5;
                                                            jArr = jArr5;
                                                            i12 = i26;
                                                            if (i33 != 8) {
                                                                break;
                                                            }
                                                        } else {
                                                            objArr = objArr5;
                                                            jArr = jArr5;
                                                            i12 = i26;
                                                        }
                                                        if (i32 == length) {
                                                            break;
                                                        }
                                                        i32++;
                                                        jArr5 = jArr;
                                                        objArr5 = objArr;
                                                        i26 = i12;
                                                    }
                                                }
                                            }
                                        } else {
                                            Object[] objArr6 = d21Var.c;
                                            long[] jArr6 = d21Var.a;
                                            int length2 = jArr6.length - 2;
                                            if (length2 >= 0) {
                                                arrayList3 = arrayList6;
                                                hashSet = hashSet2;
                                                int i36 = 0;
                                                while (true) {
                                                    long j2 = jArr6[i36];
                                                    int i37 = i27;
                                                    arrayList4 = arrayList4;
                                                    if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                        int i38 = 8 - ((~(i36 - length2)) >>> 31);
                                                        int i39 = 0;
                                                        while (i39 < i38) {
                                                            if ((j2 & 255) < 128) {
                                                                i14 = i39;
                                                                mf0 mf0Var4 = (mf0) objArr6[(i36 << 3) + i39];
                                                                objArr4 = objArr6;
                                                                int i40 = mf0Var4.b;
                                                                jArr4 = jArr6;
                                                                if (i26 <= i40 && i40 < i26 + i37) {
                                                                    mf0Var4.b = (i40 - i26) + i10;
                                                                } else if (i10 <= i40 && i40 < i26) {
                                                                    mf0Var4.b = i40 + i37;
                                                                }
                                                            } else {
                                                                i14 = i39;
                                                                objArr4 = objArr6;
                                                                jArr4 = jArr6;
                                                            }
                                                            j2 >>= 8;
                                                            i39 = i14 + 1;
                                                            objArr6 = objArr4;
                                                            jArr6 = jArr4;
                                                        }
                                                        objArr3 = objArr6;
                                                        jArr3 = jArr6;
                                                        if (i38 != 8) {
                                                            break;
                                                        }
                                                    } else {
                                                        objArr3 = objArr6;
                                                        jArr3 = jArr6;
                                                    }
                                                    if (i36 == length2) {
                                                        break;
                                                    }
                                                    i36++;
                                                    arrayList4 = arrayList4;
                                                    i27 = i37;
                                                    objArr6 = objArr3;
                                                    jArr6 = jArr3;
                                                }
                                            }
                                        }
                                        i11 = i7;
                                    } else {
                                        y21Var = y21Var3;
                                        i8 = size2;
                                        i9 = i20;
                                        arrayList2 = arrayList5;
                                    }
                                    arrayList3 = arrayList6;
                                    hashSet = hashSet2;
                                    i11 = i7;
                                } else {
                                    arrayList4 = arrayList4;
                                    y21Var = y21Var3;
                                    i8 = size2;
                                    i9 = i20;
                                    arrayList2 = arrayList5;
                                    arrayList3 = arrayList6;
                                    hashSet = hashSet2;
                                    i10 = i24;
                                    i11 = i7 + 1;
                                }
                                i23 = i25 + 1;
                                mf0 mf0Var5 = (mf0) d21Var.b(op0Var2.c);
                                int i41 = i10 + (mf0Var5 != null ? mf0Var5.c : op0Var2.d);
                                i22 = i11;
                                ke0Var = ke0Var;
                                y21Var3 = y21Var;
                                size2 = i8;
                                i20 = i9;
                                arrayList5 = arrayList2;
                                arrayList6 = arrayList3;
                                hashSet2 = hashSet;
                                arrayList4 = arrayList4;
                                i24 = i41;
                                gm0Var3 = gm0Var2;
                            } else {
                                i23 = i25;
                                gm0Var3 = gm0Var2;
                                i22 = i7;
                            }
                        }
                    } else {
                        gm0Var2 = gm0Var3;
                        mf0 mf0Var6 = (mf0) d21Var.b(op0Var.c);
                        int i42 = mf0Var6 != null ? mf0Var6.b : -1;
                        int i43 = op0Var.c;
                        i7 = i22;
                        hsVar.e(i42 + i20, op0Var.d);
                        ke0Var.a(i43, 0);
                        hsVar.f = (i43 - hsVar.a.G.g) + hsVar.f;
                        this.G.r(i43);
                        I();
                        this.G.s();
                        p5.V(arrayList4, i43, this.G.b[(i43 * 5) + 3] + i43);
                    }
                    i22 = i7 + 1;
                    gm0Var3 = gm0Var2;
                }
                gm0Var = gm0Var3;
                arrayList = arrayList4;
                hsVar.c();
                if (arrayList5.size() > 0) {
                    ox1 ox1Var4 = this.G;
                    hsVar.f = (ox1Var4.h - hsVar.a.G.g) + hsVar.f;
                    ox1Var4.t();
                }
            } else {
                gm0Var = gm0Var3;
                arrayList = arrayList4;
                i = -1;
            }
        } else {
            gm0Var = gm0Var3;
            arrayList = arrayList4;
            i = -1;
        }
        boolean z3 = this.S;
        if (!z3) {
            ox1 ox1Var5 = this.G;
            int i44 = ox1Var5.m - ox1Var5.l;
            if (i44 > 0) {
                if (i44 > 0) {
                    hsVar.d(false);
                    gm0 gm0Var4 = hsVar.d;
                    ox1 ox1Var6 = hsVar.a.G;
                    if (ox1Var6.c > 0 && gm0Var4.a(-2) != (i6 = ox1Var6.i)) {
                        if (!hsVar.c && hsVar.e) {
                            hsVar.d(false);
                            hsVar.b.a.t(s91.c);
                            hsVar.c = true;
                        }
                        if (i6 > 0) {
                            be0 be0VarA = ox1Var6.a(i6);
                            gm0Var4.c(i6);
                            hsVar.d(false);
                            pa1 pa1Var = hsVar.b.a;
                            pa1Var.t(r91.c);
                            oa1.q(pa1Var, 0, be0VarA);
                            hsVar.c = true;
                        }
                    }
                    pa1 pa1Var2 = hsVar.b.a;
                    pa1Var2.t(ga1.c);
                    pa1Var2.c[pa1Var2.d - pa1Var2.a[pa1Var2.b - 1].a] = i44;
                } else {
                    hsVar.getClass();
                }
            }
        }
        int i45 = this.k;
        while (true) {
            ox1 ox1Var7 = this.G;
            if (ox1Var7.k > 0 || (i5 = ox1Var7.g) == ox1Var7.h) {
                break;
            }
            I();
            hsVar.e(i45, this.G.s());
            p5.V(arrayList, i5, this.G.g);
        }
        if (z3) {
            if (z) {
                c80 c80Var = this.O;
                pa1 pa1Var3 = c80Var.b;
                if (pa1Var3.b == 0) {
                    ks.a("Cannot end node insertion, there are no pending operations that can be realized.");
                }
                pa1 pa1Var4 = c80Var.a;
                la1[] la1VarArr = pa1Var3.a;
                int i46 = pa1Var3.b - 1;
                pa1Var3.b = i46;
                la1 la1Var = la1VarArr[i46];
                la1VarArr[i46] = null;
                pa1Var4.t(la1Var);
                Object[] objArr7 = pa1Var3.e;
                Object[] objArr8 = pa1Var4.e;
                int i47 = pa1Var4.f;
                int i48 = la1Var.b;
                int i49 = pa1Var3.f;
                int i50 = i49 - i48;
                System.arraycopy(objArr7, i50, objArr8, i47 - i48, i49 - i50);
                Object[] objArr9 = pa1Var3.e;
                int i51 = pa1Var3.f;
                Arrays.fill(objArr9, i51 - i48, i51, (Object) null);
                int[] iArr = pa1Var3.c;
                int[] iArr2 = pa1Var4.c;
                int i52 = pa1Var4.d;
                int i53 = la1Var.a;
                int i54 = pa1Var3.d;
                kf.Z(i52 - i53, i54 - i53, i54, iArr, iArr2);
                pa1Var3.f -= i48;
                pa1Var3.d -= i53;
                i19 = 1;
            }
            ox1 ox1Var8 = this.G;
            if (ox1Var8.k <= 0) {
                li1.a("Unbalanced begin/end empty");
            }
            ox1Var8.k--;
            sx1 sx1Var2 = this.I;
            int i55 = sx1Var2.v;
            sx1Var2.i();
            if (this.G.k <= 0) {
                int i56 = (-2) - i55;
                this.I.j();
                this.I.e(true);
                be0 be0Var = this.N;
                boolean zS = this.O.a.s();
                px1 px1Var = this.H;
                if (zS) {
                    hsVar.b();
                    hsVar.d(false);
                    gm0 gm0Var5 = hsVar.d;
                    ox1 ox1Var9 = hsVar.a.G;
                    if (ox1Var9.c <= 0 || gm0Var5.a(-2) == (i4 = ox1Var9.i)) {
                        i3 = 1;
                    } else {
                        if (!hsVar.c && hsVar.e) {
                            hsVar.d(false);
                            hsVar.b.a.t(s91.c);
                            hsVar.c = true;
                        }
                        if (i4 > 0) {
                            be0 be0VarA2 = ox1Var9.a(i4);
                            gm0Var5.c(i4);
                            hsVar.d(false);
                            pa1 pa1Var5 = hsVar.b.a;
                            pa1Var5.t(r91.c);
                            oa1.q(pa1Var5, 0, be0VarA2);
                            i3 = 1;
                            hsVar.c = true;
                        } else {
                            i3 = 1;
                        }
                    }
                    hsVar.c();
                    pa1 pa1Var6 = hsVar.b.a;
                    pa1Var6.t(u91.c);
                    oa1.r(pa1Var6, 0, be0Var, i3, px1Var);
                    r3 = 0;
                } else {
                    c80 c80Var2 = this.O;
                    hsVar.b();
                    hsVar.d(false);
                    gm0 gm0Var6 = hsVar.d;
                    ox1 ox1Var10 = hsVar.a.G;
                    if (ox1Var10.c > 0 && gm0Var6.a(-2) != (i2 = ox1Var10.i)) {
                        if (!hsVar.c && hsVar.e) {
                            hsVar.d(false);
                            hsVar.b.a.t(s91.c);
                            hsVar.c = true;
                        }
                        if (i2 > 0) {
                            be0 be0VarA3 = ox1Var10.a(i2);
                            gm0Var6.c(i2);
                            hsVar.d(false);
                            pa1 pa1Var7 = hsVar.b.a;
                            pa1Var7.t(r91.c);
                            oa1.q(pa1Var7, 0, be0VarA3);
                            hsVar.c = true;
                        }
                    }
                    hsVar.c();
                    pa1 pa1Var8 = hsVar.b.a;
                    pa1Var8.t(v91.c);
                    int i57 = pa1Var8.f - pa1Var8.a[pa1Var8.b - 1].b;
                    Object[] objArr10 = pa1Var8.e;
                    objArr10[i57] = be0Var;
                    objArr10[i57 + 1] = px1Var;
                    objArr10[i57 + 2] = c80Var2;
                    this.O = new c80();
                    r3 = 0;
                }
                this.S = r3;
                if (this.c.g != 0) {
                    d0(i56, r3);
                    e0(i56, i19);
                }
            }
        } else {
            if (z) {
                hsVar.a();
            }
            int i58 = hsVar.a.G.i;
            gm0 gm0Var7 = hsVar.d;
            int i59 = i;
            if (gm0Var7.a(i59) > i58) {
                ks.a("Missed recording an endGroup");
            }
            if (gm0Var7.a(i59) == i58) {
                hsVar.d(false);
                gm0Var7.b();
                hsVar.b.a.t(o91.c);
            }
            int i60 = this.G.i;
            if (i19 != i0(i60)) {
                e0(i60, i19);
            }
            if (z) {
                i19 = 1;
            }
            this.G.e();
            hsVar.c();
        }
        ArrayList arrayList7 = this.i;
        ke0 ke0Var2 = (ke0) arrayList7.remove(arrayList7.size() - 1);
        if (ke0Var2 != null && !z3) {
            ke0Var2.c++;
        }
        this.j = ke0Var2;
        this.k = gm0Var.b() + i19;
        this.m = gm0Var.b();
        this.l = gm0Var.b() + i19;
    }

    public final void q() {
        p(false);
        el1 el1VarX = x();
        if (el1VarX != null) {
            int i = el1VarX.b;
            if ((i & 1) != 0) {
                el1VarX.b = i | 2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x007f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x0081 A[LOOP:0: B:16:0x003f->B:28:0x0081, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:29:0x0085 A[EDGE_INSN: B:29:0x0085->B:30:0x0086 BREAK  A[LOOP:0: B:16:0x003f->B:28:0x0081]] */
    /* JADX WARN: Code duplicated, block: B:57:0x0101  */
    /* JADX WARN: Code duplicated, block: B:62:0x0085 A[SYNTHETIC] */
    public final el1 r() {
        el1 el1Var;
        be0 be0VarA;
        dl1 dl1Var;
        ArrayList arrayList = this.E;
        el1 el1Var2 = !arrayList.isEmpty() ? (el1) arrayList.remove(arrayList.size() - 1) : null;
        byte b = 0;
        if (el1Var2 != null) {
            el1Var2.b &= -9;
            this.g.p();
            int i = this.B;
            m21 m21Var = el1Var2.f;
            if (m21Var == null || (el1Var2.b & 16) != 0) {
                dl1Var = null;
                break;
            }
            Object[] objArr = m21Var.b;
            int[] iArr = m21Var.c;
            long[] jArr = m21Var.a;
            int length = jArr.length - 2;
            if (length < 0) {
                dl1Var = null;
                break;
            }
            int i2 = 0;
            loop0: while (true) {
                long j = jArr[i2];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i3 = 8 - ((~(i2 - length)) >>> 31);
                    for (int i4 = 0; i4 < i3; i4++) {
                        if ((j & 255) < 128) {
                            int i5 = (i2 << 3) + i4;
                            Object obj = objArr[i5];
                            if (iArr[i5] != i) {
                                dl1Var = new dl1(b, i, el1Var2, m21Var);
                                break loop0;
                            }
                        }
                        j >>= 8;
                    }
                    if (i3 == 8) {
                        if (i2 == length) {
                            i2++;
                        }
                    }
                    dl1Var = null;
                    break;
                }
                if (i2 == length) {
                    dl1Var = null;
                    break;
                }
                i2++;
            }
            hs hsVar = this.M;
            if (dl1Var != null) {
                pa1 pa1Var = hsVar.b.a;
                pa1Var.t(n91.c);
                oa1.r(pa1Var, 0, dl1Var, 1, this.h);
            }
            int i6 = el1Var2.b;
            if ((i6 & 512) != 0) {
                el1Var2.b = i6 & (-513);
                pa1 pa1Var2 = hsVar.b.a;
                pa1Var2.t(q91.c);
                oa1.q(pa1Var2, 0, el1Var2);
                int i7 = el1Var2.b;
                el1Var2.b = i7 & (-129);
                if ((i7 & 1024) != 0) {
                    el1Var2.b = i7 & (-1153);
                    if (this.z == this.G.i) {
                        this.y = false;
                        this.z = -1;
                    }
                }
            }
        }
        if (el1Var2 != null) {
            int i8 = el1Var2.b;
            if ((i8 & 16) == 0 && ((i8 & 1) != 0 || this.q)) {
                if (el1Var2.c == null) {
                    if (this.S) {
                        sx1 sx1Var = this.I;
                        be0VarA = sx1Var.b(sx1Var.v);
                    } else {
                        ox1 ox1Var = this.G;
                        be0VarA = ox1Var.a(ox1Var.i);
                    }
                    el1Var2.c = be0VarA;
                }
                el1Var2.b &= -5;
                el1Var = el1Var2;
            } else {
                el1Var = null;
            }
        } else {
            el1Var = null;
        }
        p(false);
        return el1Var;
    }

    public final void s() {
        if (this.F || this.z != 0) {
            li1.a("Cannot disable reuse from root if it was caused by other groups");
        }
        this.z = -1;
        this.y = false;
    }

    public final void t() {
        p(false);
        this.b.c();
        p(false);
        hs hsVar = this.M;
        if (hsVar.c) {
            hsVar.d(false);
            hsVar.d(false);
            hsVar.b.a.t(o91.c);
            hsVar.c = false;
        }
        hsVar.b();
        if (hsVar.d.b != 0) {
            ks.a("Missed recording an endGroup()");
        }
        if (!this.i.isEmpty()) {
            ks.a("Start/end imbalance");
        }
        i();
        this.G.c();
        this.w = this.x.b() != 0;
    }

    public final void u(boolean z, ke0 ke0Var) {
        this.i.add(this.j);
        this.j = ke0Var;
        int i = this.l;
        gm0 gm0Var = this.n;
        gm0Var.c(i);
        gm0Var.c(this.m);
        gm0Var.c(this.k);
        if (z) {
            this.k = 0;
        }
        this.l = 0;
        this.m = 0;
    }

    public final void v() {
        px1 px1Var = new px1();
        if (this.C) {
            px1Var.b();
        }
        if (this.b.d()) {
            px1Var.p = new d21();
        }
        this.H = px1Var;
        sx1 sx1VarD = px1Var.d();
        sx1VarD.e(true);
        this.I = sx1VarD;
    }

    public final ps w() {
        ie0 ie0Var = this.U;
        if (ie0Var != null) {
            return ie0Var;
        }
        ie0 ie0Var2 = new ie0(this.h);
        this.U = ie0Var2;
        return ie0Var2;
    }

    public final el1 x() {
        if (this.A != 0) {
            return null;
        }
        ArrayList arrayList = this.E;
        if (arrayList.isEmpty()) {
            return null;
        }
        return (el1) arrayList.get(arrayList.size() - 1);
    }

    public final boolean y() {
        if (!A() || this.w) {
            return true;
        }
        el1 el1VarX = x();
        return (el1VarX == null || (el1VarX.b & 4) == 0) ? false : true;
    }

    public final qs z() {
        if (this.b.k()) {
            return this.Q;
        }
        return null;
    }
}
