package defpackage;

import es.uma.seguridad.appbase.modelo.EstadoUi;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class mc1 {
    public static final void a(EstadoUi estadoUi, zc0 zc0Var, zc0 zc0Var2, he0 he0Var, int i) {
        estadoUi.getClass();
        zc0Var.getClass();
        zc0Var2.getClass();
        he0Var.X(818248449);
        int i2 = i | (he0Var.f(estadoUi) ? 4 : 2) | (he0Var.h(zc0Var) ? 32 : 16) | (he0Var.h(zc0Var2) ? 256 : 128);
        if (he0Var.O(i2 & 1, (i2 & 147) != 146)) {
            ib1.c(he0Var, 0);
            za1.b(null, tm0.R(454351813, new jm(zc0Var, zc0Var2, (byte) 15), he0Var), null, null, null, 0, 0L, 0L, null, tm0.R(219130768, new kc1(estadoUi, (byte) 0), he0Var), he0Var, 805306416);
        } else {
            he0Var.R();
        }
        el1 el1VarR = he0Var.r();
        if (el1VarR != null) {
            el1VarR.d = new t9(estadoUi, zc0Var, zc0Var2, i, (byte) 3);
        }
    }
}
