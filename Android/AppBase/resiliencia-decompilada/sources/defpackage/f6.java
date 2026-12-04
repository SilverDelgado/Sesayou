package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class f6 {
    public static final float a = (25.0f * 2.0f) / 2.4142137f;

    public static final void a(final a81 a81Var, final p01 p01Var, final long j, he0 he0Var, final int i) {
        int i2;
        he0Var.X(1776202187);
        int i3 = (he0Var.f(a81Var) ? 4 : 2) | i | (he0Var.f(p01Var) ? 32 : 16) | 128;
        if (he0Var.O(i3 & 1, (i3 & 147) != 146)) {
            he0Var.T();
            if ((i & 1) == 0 || he0Var.y()) {
                i2 = i3 & (-897);
                j = 9205357640488583168L;
            } else {
                he0Var.R();
                i2 = i3 & (-897);
            }
            he0Var.q();
            int i4 = i2 & 14;
            boolean z = i4 == 4;
            Object objL = he0Var.L();
            if (z || objL == fs.a) {
                objL = new q(a81Var, (byte) 3);
                he0Var.g0(objL);
            }
            final p01 p01VarA = qu1.a(p01Var, (kd0) objL);
            wa2.a(a81Var, o3.h, tm0.R(-1653527038, new od0() { // from class: a6
                @Override // defpackage.od0
                public final Object g(Object obj, Object obj2) {
                    he0 he0Var2 = (he0) obj;
                    int iIntValue = ((Integer) obj2).intValue();
                    if (he0Var2.O(iIntValue & 1, (iIntValue & 3) != 2)) {
                        long j2 = j;
                        p01 p01Var2 = p01VarA;
                        if (j2 != 9205357640488583168L) {
                            he0Var2.W(-1244013944);
                            p01 p01VarD = jx1.d(p01Var2, Float.intBitsToFloat((int) (j2 >> 32)), Float.intBitsToFloat((int) (4294967295L & j2)), 0.0f, 0.0f, 12);
                            cz0 cz0VarC = gj.c(o3.h, false);
                            int iHashCode = Long.hashCode(he0Var2.T);
                            xe1 xe1VarL = he0Var2.l();
                            p01 p01VarI = to1.I(he0Var2, p01VarD);
                            zr.d.getClass();
                            ws wsVar = yr.b;
                            he0Var2.Z();
                            if (he0Var2.S) {
                                he0Var2.k(wsVar);
                            } else {
                                he0Var2.j0();
                            }
                            dw1.z(yr.e, he0Var2, cz0VarC);
                            dw1.z(yr.d, he0Var2, xe1VarL);
                            dw1.p(he0Var2, Integer.valueOf(iHashCode), yr.f);
                            dw1.w(he0Var2, yr.g);
                            dw1.z(yr.c, he0Var2, p01VarI);
                            f6.b(null, he0Var2, 0, 1);
                            he0Var2.p(true);
                            he0Var2.p(false);
                        } else {
                            he0Var2.W(-1243644858);
                            f6.b(p01Var2, he0Var2, 0, 0);
                            he0Var2.p(false);
                        }
                    } else {
                        he0Var2.R();
                    }
                    return nc2.a;
                }
            }, he0Var), he0Var, i4 | 432);
        } else {
            he0Var.R();
        }
        final long j2 = j;
        el1 el1VarR = he0Var.r();
        if (el1VarR != null) {
            el1VarR.d = new od0(p01Var, j2, i) { // from class: b6
                public final /* synthetic */ p01 g;
                public final /* synthetic */ long h;

                @Override // defpackage.od0
                public final Object g(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iV = ib1.v(1);
                    f6.a(this.f, this.g, this.h, (he0) obj, iV);
                    return nc2.a;
                }
            };
        }
    }

    public static final void b(p01 p01Var, he0 he0Var, int i, int i2) {
        int i3;
        he0Var.X(694251107);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else {
            i3 = (he0Var.f(p01Var) ? 4 : 2) | i;
        }
        byte b = 1;
        if (he0Var.O(i3 & 1, (i3 & 3) != 2)) {
            if (i4 != 0) {
                p01Var = m01.a;
            }
            qa1.b(he0Var, to1.t(jx1.f(p01Var, a), new cr(b)));
        } else {
            he0Var.R();
        }
        el1 el1VarR = he0Var.r();
        if (el1VarR != null) {
            el1VarR.d = new c6(p01Var, i, i2);
        }
    }
}
