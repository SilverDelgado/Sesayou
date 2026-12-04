package defpackage;

import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class w92 {
    public static final xq1 a = new xq1((byte) 21);
    public static final Lazy b = to1.F(rt0.g, new v31((byte) 16));

    public static final void a(r92 r92Var, p92 p92Var, Object obj, Object obj2, lz1 lz1Var, he0 he0Var, int i) {
        int i2;
        he0Var.X(867041821);
        if ((i & 6) == 0) {
            i2 = (he0Var.f(r92Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= he0Var.f(p92Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= (i & 512) == 0 ? he0Var.f(obj) : he0Var.h(obj) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= (i & 4096) == 0 ? he0Var.f(obj2) : he0Var.h(obj2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= (32768 & i) == 0 ? he0Var.f(lz1Var) : he0Var.h(lz1Var) ? 16384 : 8192;
        }
        if (!he0Var.O(i2 & 1, (i2 & 9363) != 9362)) {
            he0Var.R();
        } else if (r92Var.g()) {
            p92Var.f(obj, obj2, lz1Var);
        } else {
            p92Var.g(obj2, lz1Var);
        }
        el1 el1VarR = he0Var.r();
        if (el1VarR != null) {
            el1VarR.d = new ty0(r92Var, p92Var, obj, obj2, lz1Var, i, (byte) 1);
        }
    }

    public static final m92 b(r92 r92Var, va2 va2Var, String str, he0 he0Var, int i, int i2) {
        l92 l92Var;
        if ((i2 & 2) != 0) {
            str = "DeferredAnimation";
        }
        boolean zF = he0Var.f(r92Var);
        Object objL = he0Var.L();
        Object obj = fs.a;
        if (zF || objL == obj) {
            objL = new m92(r92Var, va2Var, str);
            he0Var.g0(objL);
        }
        m92 m92Var = (m92) objL;
        boolean zF2 = he0Var.f(r92Var) | he0Var.h(m92Var);
        Object objL2 = he0Var.L();
        if (zF2 || objL2 == obj) {
            objL2 = new u92(r92Var, m92Var, (byte) 1);
            he0Var.g0(objL2);
        }
        qk.c(m92Var, (kd0) objL2, he0Var);
        if (r92Var.g() && (l92Var = (l92) m92Var.b.getValue()) != null) {
            r92 r92Var2 = m92Var.c;
            l92Var.f.f(l92Var.h.k(r92Var2.f().a()), l92Var.h.k(r92Var2.f().c()), (y70) l92Var.g.k(r92Var2.f()));
        }
        return m92Var;
    }

    public static final p92 c(r92 r92Var, Object obj, Object obj2, lz1 lz1Var, va2 va2Var, he0 he0Var) {
        boolean zF = he0Var.f(r92Var);
        Object objL = he0Var.L();
        Object obj3 = fs.a;
        if (zF || objL == obj3) {
            ux1 ux1VarJ = ib1.j();
            kd0 kd0VarE = ux1VarJ != null ? ux1VarJ.e() : null;
            ux1 ux1VarL = ib1.l(ux1VarJ);
            try {
                sb sbVar = (sb) va2Var.a.k(obj2);
                sbVar.d();
                Object p92Var = new p92(r92Var, obj, sbVar, va2Var);
                ib1.s(ux1VarJ, ux1VarL, kd0VarE);
                he0Var.g0(p92Var);
                objL = p92Var;
            } catch (Throwable th) {
                ib1.s(ux1VarJ, ux1VarL, kd0VarE);
                throw th;
            }
        }
        p92 p92Var2 = (p92) objL;
        a(r92Var, p92Var2, obj, obj2, lz1Var, he0Var, 0);
        boolean zF2 = he0Var.f(r92Var) | he0Var.f(p92Var2);
        Object objL2 = he0Var.L();
        if (zF2 || objL2 == obj3) {
            objL2 = new h((Object) r92Var, (Object) p92Var2, (byte) 29);
            he0Var.g0(objL2);
        }
        qk.c(p92Var2, (kd0) objL2, he0Var);
        return p92Var2;
    }
}
