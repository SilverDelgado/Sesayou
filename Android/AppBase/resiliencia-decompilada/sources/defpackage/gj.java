package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class gj {
    public static final x21 a = b(true);
    public static final x21 b = b(false);
    public static final l6 c = l6.d;

    public static final void a(p01 p01Var, he0 he0Var, int i) {
        he0Var.X(-211209833);
        int i2 = (he0Var.f(p01Var) ? 4 : 2) | i;
        byte b2 = 1;
        if (he0Var.O(i2 & 1, (i2 & 3) != 2)) {
            int iHashCode = Long.hashCode(he0Var.T);
            p01 p01VarI = to1.I(he0Var, p01Var);
            xe1 xe1VarL = he0Var.l();
            zr.d.getClass();
            ws wsVar = yr.b;
            he0Var.Z();
            if (he0Var.S) {
                he0Var.k(wsVar);
            } else {
                he0Var.j0();
            }
            dw1.z(yr.e, he0Var, c);
            dw1.z(yr.d, he0Var, xe1VarL);
            dw1.w(he0Var, yr.g);
            dw1.z(yr.c, he0Var, p01VarI);
            dw1.p(he0Var, Integer.valueOf(iHashCode), yr.f);
            he0Var.p(true);
        } else {
            he0Var.R();
        }
        el1 el1VarR = he0Var.r();
        if (el1VarR != null) {
            el1VarR.d = new u7(p01Var, i, b2);
        }
    }

    public static final x21 b(boolean z) {
        x21 x21Var = new x21(9);
        ph phVar = o3.g;
        x21Var.n(phVar, new jj(phVar, z));
        ph phVar2 = o3.h;
        x21Var.n(phVar2, new jj(phVar2, z));
        ph phVar3 = o3.i;
        x21Var.n(phVar3, new jj(phVar3, z));
        ph phVar4 = o3.j;
        x21Var.n(phVar4, new jj(phVar4, z));
        ph phVar5 = o3.k;
        x21Var.n(phVar5, new jj(phVar5, z));
        ph phVar6 = o3.l;
        x21Var.n(phVar6, new jj(phVar6, z));
        ph phVar7 = o3.m;
        x21Var.n(phVar7, new jj(phVar7, z));
        ph phVar8 = o3.n;
        x21Var.n(phVar8, new jj(phVar8, z));
        ph phVar9 = o3.o;
        x21Var.n(phVar9, new jj(phVar9, z));
        return x21Var;
    }

    public static final cz0 c(ph phVar, boolean z) {
        cz0 cz0Var = (cz0) (z ? a : b).g(phVar);
        return cz0Var == null ? new jj(phVar, z) : cz0Var;
    }

    public static final void d(of1 of1Var, pf1 pf1Var, xy0 xy0Var, mq0 mq0Var, int i, int i2, ph phVar) {
        xy0Var.j();
        of1.i(of1Var, pf1Var, phVar.a((((long) pf1Var.f) << 32) | (((long) pf1Var.g) & 4294967295L), (((long) i) << 32) | (((long) i2) & 4294967295L), mq0Var));
    }
}
