package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class uy0 {
    public static final k40 a;

    static {
        to1.E(new z2((byte) 27));
        a = new k40(new z2((byte) 28), (byte) 1);
    }

    public static final void a(ap apVar, c11 c11Var, nw1 nw1Var, jb2 jb2Var, uq uqVar, he0 he0Var, int i) {
        int i2;
        he0Var.X(904511636);
        if ((i & 6) == 0) {
            i2 = (he0Var.f(apVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= he0Var.f(c11Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= he0Var.f(nw1Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= he0Var.f(jb2Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= he0Var.h(uqVar) ? 16384 : 8192;
        }
        byte b = 1;
        if (he0Var.O(i2 & 1, (i2 & 9363) != 9362)) {
            he0Var.T();
            if ((i & 1) != 0 && !he0Var.y()) {
                he0Var.R();
            }
            he0Var.q();
            no1 no1VarA = lo1.a();
            long j = apVar.a;
            boolean zE = he0Var.e(j);
            Object objL = he0Var.L();
            if (zE || objL == fs.a) {
                objL = new e72(j, vo.b(0.4f, j));
                he0Var.g0(objL);
            }
            wi2.d(new sc[]{cp.a.a(apVar), a.a(c11Var), gj0.a.a(no1VarA), ow1.a.a(nw1Var), f72.a.a((e72) objL), lb2.a.a(jb2Var)}, tm0.R(-1750539308, new zk(jb2Var, uqVar, b), he0Var), he0Var, 56);
        } else {
            he0Var.R();
        }
        el1 el1VarR = he0Var.r();
        if (el1VarR != null) {
            el1VarR.d = new ty0(apVar, c11Var, nw1Var, jb2Var, uqVar, i, (byte) 0);
        }
    }

    public static final void b(ap apVar, nw1 nw1Var, jb2 jb2Var, uq uqVar, he0 he0Var, int i) {
        int i2;
        ap apVar2;
        he0 he0Var2;
        uq uqVar2;
        jb2 jb2Var2;
        nw1 nw1Var2;
        he0Var.X(-449719819);
        if ((i & 6) == 0) {
            i2 = (he0Var.f(apVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= 16;
        }
        if ((i & 384) == 0) {
            i2 |= he0Var.f(jb2Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= he0Var.h(uqVar) ? 2048 : 1024;
        }
        if (he0Var.O(i2 & 1, (i2 & 1171) != 1170)) {
            he0Var.T();
            if ((i & 1) == 0 || he0Var.y()) {
                nw1Var = (nw1) he0Var.j(ow1.a);
            } else {
                he0Var.R();
            }
            int i3 = i2 & (-113);
            nw1 nw1Var3 = nw1Var;
            he0Var.q();
            int i4 = i3 & 14;
            int i5 = i3 << 3;
            apVar2 = apVar;
            he0Var2 = he0Var;
            a(apVar2, (c11) he0Var.j(a), nw1Var3, jb2Var, uqVar, he0Var2, i4 | (i5 & 7168) | (i5 & 57344));
            jb2Var2 = jb2Var;
            uqVar2 = uqVar;
            nw1Var2 = nw1Var3;
        } else {
            apVar2 = apVar;
            he0Var2 = he0Var;
            uqVar2 = uqVar;
            jb2Var2 = jb2Var;
            he0Var2.R();
            nw1Var2 = nw1Var;
        }
        el1 el1VarR = he0Var2.r();
        if (el1VarR != null) {
            el1VarR.d = new qq(apVar2, nw1Var2, jb2Var2, uqVar2, i);
        }
    }
}
