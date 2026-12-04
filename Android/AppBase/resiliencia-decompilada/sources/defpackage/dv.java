package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class dv {
    public static final xu a;

    static {
        k40 k40Var = r8.a;
        long j = vo.c;
        long j2 = vo.b;
        a = new xu(j, j2, j2, vo.b(0.38f, j2), vo.b(0.38f, j2));
    }

    public static final void a(xu xuVar, p01 p01Var, uq uqVar, he0 he0Var, int i) {
        int i2;
        he0Var.X(-527864079);
        if ((i & 6) == 0) {
            i2 = (he0Var.f(xuVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= he0Var.f(p01Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= he0Var.h(uqVar) ? 256 : 128;
        }
        if (he0Var.O(i2 & 1, (i2 & 147) != 146)) {
            oh ohVar = zu.a;
            ap1 ap1VarA = bp1.a(4.0f);
            boolean z = h20.a(3.0f, 0.0f) > 0;
            long j = ff0.a;
            p01 p01VarL = qk.L(p5.l((h20.a(3.0f, 0.0f) > 0 || z) ? p01Var.c(new hw1(ap1VarA, z, j, j)) : p01Var, xuVar.a, sm.j).c(new qm0()), 0.0f, zu.d, 1);
            Object[] objArr = new Object[0];
            boolean zD = he0Var.d(0);
            Object objL = he0Var.L();
            if (zD || objL == fs.a) {
                objL = new v31((byte) 8);
                he0Var.g0(objL);
            }
            p01 p01VarJ = wa2.J(p01VarL, (yr1) na1.q(objArr, yr1.j, (zc0) objL, he0Var, 0));
            int i3 = (i2 << 3) & 7168;
            lp lpVarA = jp.a(wi2.h, o3.r, he0Var, 0);
            int iHashCode = Long.hashCode(he0Var.T);
            xe1 xe1VarL = he0Var.l();
            p01 p01VarI = to1.I(he0Var, p01VarJ);
            zr.d.getClass();
            ws wsVar = yr.b;
            he0Var.Z();
            if (he0Var.S) {
                he0Var.k(wsVar);
            } else {
                he0Var.j0();
            }
            dw1.z(yr.e, he0Var, lpVarA);
            dw1.z(yr.d, he0Var, xe1VarL);
            dw1.p(he0Var, Integer.valueOf(iHashCode), yr.f);
            dw1.w(he0Var, yr.g);
            dw1.z(yr.c, he0Var, p01VarI);
            uqVar.d(mp.a, he0Var, Integer.valueOf(((i3 >> 6) & 112) | 6));
            he0Var.p(true);
        } else {
            he0Var.R();
        }
        el1 el1VarR = he0Var.r();
        if (el1VarR != null) {
            el1VarR.d = new x8((Object) xuVar, (Object) p01Var, (wd0) uqVar, i, (byte) 3);
        }
    }

    public static final void b(p01 p01Var, xu xuVar, final kd0 kd0Var, he0 he0Var, final int i, final int i2) {
        int i3;
        int i4;
        he0Var.X(-625529233);
        int i5 = i2 & 1;
        if (i5 != 0) {
            i3 = i | 6;
        } else {
            i3 = (he0Var.f(p01Var) ? 4 : 2) | i;
        }
        int i6 = i2 & 2;
        if (i6 != 0) {
            i4 = i3 | 48;
        } else {
            i4 = i3 | (he0Var.f(xuVar) ? 32 : 16);
        }
        int i7 = i4 | (he0Var.h(kd0Var) ? 256 : 128);
        byte b = 0;
        if (he0Var.O(i7 & 1, (i7 & 147) != 146)) {
            if (i5 != 0) {
                p01Var = m01.a;
            }
            if (i6 != 0) {
                xuVar = a;
            }
            a(xuVar, p01Var, tm0.R(-250345048, new av(kd0Var, xuVar, b), he0Var), he0Var, ((i7 << 3) & 112) | ((i7 >> 3) & 14) | 384);
        } else {
            he0Var.R();
        }
        final p01 p01Var2 = p01Var;
        final xu xuVar2 = xuVar;
        el1 el1VarR = he0Var.r();
        if (el1VarR != null) {
            el1VarR.d = new od0(xuVar2, kd0Var, i, i2) { // from class: bv
                public final /* synthetic */ xu g;
                public final /* synthetic */ kd0 h;
                public final /* synthetic */ byte i;

                /* JADX WARN: Multi-variable type inference failed */
                {
                    this.i = i2;
                }

                @Override // defpackage.od0
                public final Object g(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iV = ib1.v(1);
                    dv.b(this.f, this.g, this.h, (he0) obj, iV, this.i);
                    return nc2.a;
                }
            };
        }
    }

    public static final void c(final String str, final boolean z, final xu xuVar, final p01 p01Var, final pd0 pd0Var, final zc0 zc0Var, he0 he0Var, final int i) {
        int i2;
        boolean z2;
        he0Var.X(-2001167027);
        if ((i & 6) == 0) {
            i2 = (he0Var.f(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= he0Var.g(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= he0Var.f(xuVar) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= he0Var.f(p01Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= he0Var.h(pd0Var) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= he0Var.h(zc0Var) ? 131072 : 65536;
        }
        if (he0Var.O(i2 & 1, (74899 & i2) != 74898)) {
            oh ohVar = zu.a;
            float f = zu.c;
            ve veVar = new ve(f, new re((byte) 0));
            boolean z3 = ((i2 & 112) == 32) | ((458752 & i2) == 131072);
            Object objL = he0Var.L();
            if (z3 || objL == fs.a) {
                objL = new jt(z, zc0Var, (byte) 1);
                he0Var.g0(objL);
            }
            p01 p01VarL = qk.L(vy0.l(p01Var, z, str, (zc0) objL).c(jx1.a).c(new ix1(112.0f, 48.0f, 280.0f, 48.0f, true)), f, 0.0f, 2);
            hp1 hp1VarA = gp1.a(veVar, ohVar, he0Var, 54);
            int iHashCode = Long.hashCode(he0Var.T);
            xe1 xe1VarL = he0Var.l();
            p01 p01VarI = to1.I(he0Var, p01VarL);
            zr.d.getClass();
            ws wsVar = yr.b;
            he0Var.Z();
            if (he0Var.S) {
                he0Var.k(wsVar);
            } else {
                he0Var.j0();
            }
            ua uaVar = yr.e;
            dw1.z(uaVar, he0Var, hp1VarA);
            ua uaVar2 = yr.d;
            dw1.z(uaVar2, he0Var, xe1VarL);
            Integer numValueOf = Integer.valueOf(iHashCode);
            ua uaVar3 = yr.f;
            dw1.p(he0Var, numValueOf, uaVar3);
            u4 u4Var = yr.g;
            dw1.w(he0Var, u4Var);
            ua uaVar4 = yr.c;
            dw1.z(uaVar4, he0Var, p01VarI);
            if (pd0Var == null) {
                he0Var.W(-1597947094);
                he0Var.p(false);
                z2 = true;
            } else {
                he0Var.W(-1597947093);
                float f2 = zu.e;
                p01 p01VarD = jx1.d(m01.a, f2, 0.0f, f2, f2, 2);
                cz0 cz0VarC = gj.c(o3.g, false);
                int iHashCode2 = Long.hashCode(he0Var.T);
                xe1 xe1VarL2 = he0Var.l();
                p01 p01VarI2 = to1.I(he0Var, p01VarD);
                he0Var.Z();
                if (he0Var.S) {
                    he0Var.k(wsVar);
                } else {
                    he0Var.j0();
                }
                dw1.z(uaVar, he0Var, cz0VarC);
                dw1.z(uaVar2, he0Var, xe1VarL2);
                dw1.p(he0Var, Integer.valueOf(iHashCode2), uaVar3);
                dw1.w(he0Var, u4Var);
                dw1.z(uaVar4, he0Var, p01VarI2);
                pd0Var.d(new vo(z ? xuVar.c : xuVar.e), he0Var, 0);
                z2 = true;
                he0Var.p(true);
                he0Var.p(false);
            }
            long j = z ? xuVar.b : xuVar.d;
            qk.a(str, new sr0(1.0f), new k72(j, zu.h, zu.i, zu.k, zu.b, zu.j, 16613240), 0, false, 1, 0, he0Var, (i2 & 14) | 1572864, 952);
            he0Var.p(z2);
        } else {
            he0Var.R();
        }
        el1 el1VarR = he0Var.r();
        if (el1VarR != null) {
            el1VarR.d = new od0() { // from class: cv
                @Override // defpackage.od0
                public final Object g(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    dv.c(str, z, xuVar, p01Var, pd0Var, zc0Var, (he0) obj, ib1.v(i | 1));
                    return nc2.a;
                }
            };
        }
    }
}
