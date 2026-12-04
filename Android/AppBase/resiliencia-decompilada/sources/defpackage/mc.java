package defpackage;

import es.uma.seguridad.appbase.modelo.EstadoUi;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class mc {
    public static final k40 a = new k40(new z2((byte) 1), (byte) 0);
    public static final float b;
    public static final float c;

    static {
        new st0(new z2((byte) 2));
        new cx(0.8f, 0.0f, 0.8f, 0.15f);
        b = 4.0f;
        c = 12.0f;
    }

    public static final void a(final p01 p01Var, final k72 k72Var, final k72 k72Var2, final od0 od0Var, final uq uqVar, final float f, final og2 og2Var, final v82 v82Var, he0 he0Var, final int i, final int i2) {
        int i3;
        float f2;
        og2 og2Var2;
        int i4;
        uq uqVar2 = yi.c;
        nh nhVar = o3.r;
        he0Var.X(-2033800111);
        if ((i & 6) == 0) {
            i3 = (he0Var.f(p01Var) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= he0Var.h(uqVar2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= he0Var.f(k72Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= he0Var.h(null) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= he0Var.f(k72Var2) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i3 |= he0Var.f(nhVar) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i3 |= he0Var.h(od0Var) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i3 |= he0Var.h(uqVar) ? 8388608 : 4194304;
        }
        if ((100663296 & i) == 0) {
            f2 = f;
            i3 |= he0Var.c(f2) ? 67108864 : 33554432;
        } else {
            f2 = f;
        }
        if ((805306368 & i) == 0) {
            og2Var2 = og2Var;
            i3 |= he0Var.f(og2Var2) ? 536870912 : 268435456;
        } else {
            og2Var2 = og2Var;
        }
        if ((i2 & 6) == 0) {
            i4 = i2 | (he0Var.f(v82Var) ? 4 : 2);
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= he0Var.f(null) ? 32 : 16;
        }
        if (he0Var.O(i3 & 1, ((306783379 & i3) == 306783378 && (i4 & 19) == 18) ? false : true)) {
            ((az) he0Var.j(a)).a(new cx1(p01Var, k72Var, k72Var2, od0Var, uqVar, f2, og2Var2, v82Var), he0Var, 0);
        } else {
            he0Var.R();
        }
        el1 el1VarR = he0Var.r();
        if (el1VarR != null) {
            el1VarR.d = new od0() { // from class: ic
                @Override // defpackage.od0
                public final Object g(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    mc.a(p01Var, k72Var, k72Var2, od0Var, uqVar, f, og2Var, v82Var, (he0) obj, ib1.v(i | 1), ib1.v(i2));
                    return nc2.a;
                }
            };
        }
    }

    public static final void b(p01 p01Var, od0 od0Var, final uq uqVar, float f, og2 og2Var, v82 v82Var, he0 he0Var, final int i) {
        final p01 p01Var2;
        final od0 od0Var2;
        final float f2;
        final og2 og2Var2;
        final v82 v82Var2;
        v82 v82Var3;
        float f3;
        og2 og2Var3;
        v82 v82Var4;
        od0 od0Var3;
        p01 p01Var3;
        k72 k72Var;
        he0Var.X(1784421840);
        int i2 = i | 13197744;
        if (he0Var.O(i2 & 1, (4793491 & i2) != 4793490)) {
            he0Var.T();
            if ((i & 1) == 0 || he0Var.y()) {
                uq uqVar2 = zq.a;
                WeakHashMap weakHashMap = uh2.v;
                yu0 yu0Var = new yu0(new mc2(za1.q(he0Var).g, za1.q(he0Var).b), 15 | 16);
                ap apVar = (ap) he0Var.j(cp.a);
                v82 v82Var5 = apVar.Z;
                if (v82Var5 == null) {
                    v82Var3 = new v82(cp.c(apVar, d91.f), cp.c(apVar, d91.h), cp.c(apVar, d91.g), cp.c(apVar, d91.j), cp.c(apVar, d91.k), cp.c(apVar, d91.i));
                    apVar.Z = v82Var3;
                } else {
                    v82Var3 = v82Var5;
                }
                f3 = 64.0f;
                og2Var3 = yu0Var;
                v82Var4 = v82Var3;
                od0Var3 = uqVar2;
                p01Var3 = m01.a;
            } else {
                he0Var.R();
                p01Var3 = p01Var;
                od0Var3 = od0Var;
                f3 = f;
                og2Var3 = og2Var;
                v82Var4 = v82Var;
            }
            he0Var.q();
            kb2 kb2Var = vy0.a;
            jb2 jb2Var = (jb2) he0Var.j(lb2.a);
            switch (kb2Var.ordinal()) {
                case 0:
                    k72Var = jb2Var.j;
                    break;
                case 1:
                    k72Var = jb2Var.k;
                    break;
                case 2:
                    k72Var = jb2Var.l;
                    break;
                case 3:
                    k72Var = jb2Var.a;
                    break;
                case 4:
                    k72Var = jb2Var.b;
                    break;
                case 5:
                    k72Var = jb2Var.c;
                    break;
                case 6:
                    k72Var = jb2Var.d;
                    break;
                case 7:
                    k72Var = jb2Var.e;
                    break;
                case EstadoUi.Error.$stable /* 8 */:
                    k72Var = jb2Var.f;
                    break;
                case 9:
                    k72Var = jb2Var.m;
                    break;
                case 10:
                    k72Var = jb2Var.n;
                    break;
                case 11:
                    k72Var = jb2Var.o;
                    break;
                case 12:
                    k72Var = jb2Var.g;
                    break;
                case 13:
                    k72Var = jb2Var.h;
                    break;
                case 14:
                    k72Var = jb2Var.i;
                    break;
                case ab1.f /* 15 */:
                    k72Var = jb2Var.y;
                    break;
                case 16:
                    k72Var = jb2Var.z;
                    break;
                case 17:
                    k72Var = jb2Var.A;
                    break;
                case 18:
                    k72Var = jb2Var.p;
                    break;
                case 19:
                    k72Var = jb2Var.q;
                    break;
                case 20:
                    k72Var = jb2Var.r;
                    break;
                case 21:
                    k72Var = jb2Var.s;
                    break;
                case 22:
                    k72Var = jb2Var.t;
                    break;
                case 23:
                    k72Var = jb2Var.u;
                    break;
                case 24:
                    k72Var = jb2Var.B;
                    break;
                case 25:
                    k72Var = jb2Var.C;
                    break;
                case 26:
                    k72Var = jb2Var.D;
                    break;
                case 27:
                    k72Var = jb2Var.v;
                    break;
                case 28:
                    k72Var = jb2Var.w;
                    break;
                case 29:
                    k72Var = jb2Var.x;
                    break;
                default:
                    dk.n();
                    return;
            }
            a(p01Var3, k72Var, k72.d, od0Var3, uqVar, (h20.b(f3, Float.NaN) || h20.b(f3, Float.POSITIVE_INFINITY)) ? 64.0f : f3, og2Var3, v82Var4, he0Var, 14380086, 48);
            p01Var2 = p01Var3;
            od0Var2 = od0Var3;
            og2Var2 = og2Var3;
            v82Var2 = v82Var4;
            f2 = f3;
        } else {
            he0Var.R();
            p01Var2 = p01Var;
            od0Var2 = od0Var;
            f2 = f;
            og2Var2 = og2Var;
            v82Var2 = v82Var;
        }
        el1 el1VarR = he0Var.r();
        if (el1VarR != null) {
            el1VarR.d = new od0(od0Var2, uqVar, f2, og2Var2, v82Var2, i) { // from class: lc
                public final /* synthetic */ od0 g;
                public final /* synthetic */ uq h;
                public final /* synthetic */ float i;
                public final /* synthetic */ og2 j;
                public final /* synthetic */ v82 k;

                @Override // defpackage.od0
                public final Object g(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iV = ib1.v(3079);
                    mc.b(this.f, this.g, this.h, this.i, this.j, this.k, (he0) obj, iV);
                    return nc2.a;
                }
            };
        }
    }

    public static final void c(final p01 p01Var, final l80 l80Var, final long j, final long j2, final long j3, long j4, final k72 k72Var, final k72 k72Var2, final zc0 zc0Var, final od0 od0Var, uq uqVar, final float f, he0 he0Var, final int i) {
        final uq uqVar2;
        final long j5 = j4;
        uq uqVar3 = yi.c;
        Object obj = o3.r;
        he0Var.X(126395868);
        int i2 = (he0Var.h(null) ? 67108864 : 33554432) | i | (he0Var.f(p01Var) ? 4 : 2) | (he0Var.f(l80Var) ? 32 : 16) | (he0Var.e(j) ? 256 : 128) | (he0Var.e(j2) ? 2048 : 1024) | (he0Var.e(j3) ? 16384 : 8192) | (he0Var.e(j5) ? 131072 : 65536) | (he0Var.h(uqVar3) ? 1048576 : 524288) | (he0Var.f(k72Var) ? 8388608 : 4194304) | (he0Var.f(k72Var2) ? 536870912 : 268435456);
        int i3 = 1600566 | (he0Var.f(obj) ? 256 : 128) | (he0Var.h(od0Var) ? 131072 : 65536) | (he0Var.c(f) ? 8388608 : 4194304);
        if (he0Var.O(i2 & 1, ((i2 & 306783379) == 306783378 && (4793491 & i3) == 4793490) ? false : true)) {
            boolean z = ((i2 & 112) == 32) | ((i3 & 896) == 256) | ((29360128 & i3) == 8388608);
            Object objL = he0Var.L();
            Object obj2 = fs.a;
            if (z || objL == obj2) {
                objL = new x82(l80Var, f);
                he0Var.g0(objL);
            }
            x82 x82Var = (x82) objL;
            int iO = sm.o(he0Var);
            xe1 xe1VarL = he0Var.l();
            p01 p01VarI = to1.I(he0Var, p01Var);
            zr.d.getClass();
            zc0 zc0Var2 = yr.b;
            he0Var.Z();
            if (he0Var.S) {
                he0Var.k(zc0Var2);
            } else {
                he0Var.j0();
            }
            ua uaVar = yr.e;
            dw1.z(uaVar, he0Var, x82Var);
            ua uaVar2 = yr.d;
            dw1.z(uaVar2, he0Var, xe1VarL);
            ua uaVar3 = yr.f;
            if (he0Var.S || !sm.d(he0Var.L(), Integer.valueOf(iO))) {
                hz1.s(iO, he0Var, iO, uaVar3);
            }
            ua uaVar4 = yr.c;
            dw1.z(uaVar4, he0Var, p01VarI);
            m01 m01Var = m01.a;
            p01 p01VarX = wa2.x(m01Var, "navigationIcon");
            float f2 = b;
            p01 p01VarM = qk.M(p01VarX, f2, 0.0f, 0.0f, 14);
            ph phVar = o3.g;
            cz0 cz0VarC = gj.c(phVar, false);
            int iO2 = sm.o(he0Var);
            xe1 xe1VarL2 = he0Var.l();
            p01 p01VarI2 = to1.I(he0Var, p01VarM);
            he0Var.Z();
            if (he0Var.S) {
                he0Var.k(zc0Var2);
            } else {
                he0Var.j0();
            }
            dw1.z(uaVar, he0Var, cz0VarC);
            dw1.z(uaVar2, he0Var, xe1VarL2);
            if (he0Var.S || !sm.d(he0Var.L(), Integer.valueOf(iO2))) {
                hz1.s(iO2, he0Var, iO2, uaVar3);
            }
            dw1.z(uaVar4, he0Var, p01VarI2);
            k40 k40Var = ku.a;
            wi2.a(k40Var.a(new vo(j)), od0Var, he0Var, ((i3 >> 12) & 112) | 8);
            he0Var.p(true);
            he0Var.W(-1359701523);
            p01 p01VarL = qk.L(wa2.x(m01Var, "title"), f2, 0.0f, 2);
            he0Var.W(510340109);
            he0Var.p(false);
            p01 p01VarC = p01VarL.c(m01Var);
            Object objL2 = he0Var.L();
            if (objL2 == obj2) {
                objL2 = new jc(zc0Var, (byte) 0);
                he0Var.g0(objL2);
            }
            p01 p01VarB = yi.B(p01VarC, (kd0) objL2);
            cz0 cz0VarC2 = gj.c(phVar, false);
            int iO3 = sm.o(he0Var);
            xe1 xe1VarL3 = he0Var.l();
            p01 p01VarI3 = to1.I(he0Var, p01VarB);
            he0Var.Z();
            if (he0Var.S) {
                he0Var.k(zc0Var2);
            } else {
                he0Var.j0();
            }
            dw1.z(uaVar, he0Var, cz0VarC2);
            dw1.z(uaVar2, he0Var, xe1VarL3);
            if (he0Var.S || !sm.d(he0Var.L(), Integer.valueOf(iO3))) {
                hz1.s(iO3, he0Var, iO3, uaVar3);
            }
            dw1.z(uaVar4, he0Var, p01VarI3);
            ra1.a(j2, k72Var, uqVar3, he0Var, ((i2 >> 9) & 14) | ((i2 >> 18) & 112) | ((i2 >> 12) & 896));
            he0Var.p(true);
            he0Var.p(false);
            p01 p01VarM2 = qk.M(wa2.x(m01Var, "actionIcons"), 0.0f, 0.0f, f2, 11);
            cz0 cz0VarC3 = gj.c(phVar, false);
            int iO4 = sm.o(he0Var);
            xe1 xe1VarL4 = he0Var.l();
            p01 p01VarI4 = to1.I(he0Var, p01VarM2);
            he0Var.Z();
            if (he0Var.S) {
                he0Var.k(zc0Var2);
            } else {
                he0Var.j0();
            }
            dw1.z(uaVar, he0Var, cz0VarC3);
            dw1.z(uaVar2, he0Var, xe1VarL4);
            if (he0Var.S || !sm.d(he0Var.L(), Integer.valueOf(iO4))) {
                hz1.s(iO4, he0Var, iO4, uaVar3);
            }
            dw1.z(uaVar4, he0Var, p01VarI4);
            j5 = j4;
            uqVar2 = uqVar;
            wi2.a(k40Var.a(new vo(j5)), uqVar2, he0Var, 56);
            he0Var.p(true);
            he0Var.p(true);
        } else {
            uqVar2 = uqVar;
            he0Var.R();
        }
        el1 el1VarR = he0Var.r();
        if (el1VarR != null) {
            el1VarR.d = new od0(l80Var, j, j2, j3, j5, k72Var, k72Var2, zc0Var, od0Var, uqVar2, f, i) { // from class: kc
                public final /* synthetic */ l80 g;
                public final /* synthetic */ long h;
                public final /* synthetic */ long i;
                public final /* synthetic */ long j;
                public final /* synthetic */ long k;
                public final /* synthetic */ k72 l;
                public final /* synthetic */ k72 m;
                public final /* synthetic */ zc0 n;
                public final /* synthetic */ od0 o;
                public final /* synthetic */ uq p;
                public final /* synthetic */ float q;

                @Override // defpackage.od0
                public final Object g(Object obj3, Object obj4) {
                    ((Integer) obj4).getClass();
                    int iV = ib1.v(1);
                    mc.c(this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.p, this.q, (he0) obj3, iV);
                    return nc2.a;
                }
            };
        }
    }
}
