package defpackage;

import es.uma.seguridad.appbase.modelo.EstadoUi;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class kc1 implements pd0 {
    public final /* synthetic */ byte f;
    public final /* synthetic */ EstadoUi g;

    public /* synthetic */ kc1(EstadoUi estadoUi, byte b) {
        this.f = b;
        this.g = estadoUi;
    }

    @Override // defpackage.pd0
    public final Object d(Object obj, Object obj2, Object obj3) {
        byte b = this.f;
        nc2 nc2Var = nc2.a;
        EstadoUi estadoUi = this.g;
        switch (b) {
            case 0:
                ac1 ac1Var = (ac1) obj;
                he0 he0Var = (he0) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ac1Var.getClass();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= he0Var.f(ac1Var) ? 4 : 2;
                }
                if (!he0Var.O(iIntValue & 1, (iIntValue & 19) != 18)) {
                    he0Var.R();
                    return nc2Var;
                }
                o70 o70Var = jx1.b;
                p01 p01VarJ = qk.J(o70Var, ac1Var);
                cz0 cz0VarC = gj.c(o3.k, false);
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
                dw1.z(yr.e, he0Var, cz0VarC);
                dw1.z(yr.d, he0Var, xe1VarL);
                dw1.p(he0Var, Integer.valueOf(iHashCode), yr.f);
                dw1.w(he0Var, yr.g);
                dw1.z(yr.c, he0Var, p01VarI);
                if (estadoUi instanceof EstadoUi.Reposo) {
                    he0Var.W(-1216411146);
                    t62.b("Pulsa Recargar para cargar los datos", null, 0L, 0L, 0L, 0L, 0, false, 0, 0, null, he0Var, 6, 262142);
                    he0Var = he0Var;
                    he0Var.p(false);
                } else if (estadoUi instanceof EstadoUi.Cargando) {
                    he0Var.W(-1216408443);
                    xj1.a(null, 0L, 0.0f, 0L, 0, 0.0f, he0Var, 0);
                    he0Var.p(false);
                } else if (estadoUi instanceof EstadoUi.Error) {
                    he0Var.W(-1216406345);
                    t62.b("No se han podido cargar los elementos", null, 0L, 0L, 0L, 0L, 0, false, 0, 0, null, he0Var, 6, 262142);
                    he0Var = he0Var;
                    he0Var.p(false);
                } else {
                    if (!(estadoUi instanceof EstadoUi.Exito)) {
                        he0Var.W(-1216411789);
                        he0Var.p(false);
                        dk.n();
                        return null;
                    }
                    he0Var.W(-1216402906);
                    p01 p01VarK = qk.K(o70Var, 16.0f);
                    boolean zH = he0Var.h(estadoUi);
                    Object objL = he0Var.L();
                    if (zH || objL == fs.a) {
                        objL = new q(estadoUi, (byte) 19);
                        he0Var.g0(objL);
                    }
                    d91.e(p01VarK, null, null, null, null, null, false, null, (kd0) objL, he0Var, 6);
                    he0Var = he0Var;
                    he0Var.p(false);
                }
                he0Var.p(true);
                return nc2Var;
            default:
                he0 he0Var2 = (he0) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((ip1) obj).getClass();
                if (he0Var2.O(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    t62.b(estadoUi instanceof EstadoUi.Cargando ? "Entrando..." : "Entrar", null, 0L, 0L, 0L, 0L, 0, false, 0, 0, null, he0Var2, 0, 262142);
                } else {
                    he0Var2.R();
                }
                return nc2Var;
        }
    }
}
