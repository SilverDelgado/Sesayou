package defpackage;

import es.uma.seguridad.appbase.modelo.EstadoUi;
import es.uma.seguridad.appbase.modelo.MotivoError;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class nc1 {
    /* JADX WARN: Code duplicated, block: B:45:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:46:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:52:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:55:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:57:0x020f  */
    /* JADX WARN: Code duplicated, block: B:59:0x0213  */
    /* JADX WARN: Code duplicated, block: B:61:0x021b  */
    /* JADX WARN: Code duplicated, block: B:62:0x021e  */
    /* JADX WARN: Code duplicated, block: B:64:0x0226  */
    /* JADX WARN: Code duplicated, block: B:65:0x0229  */
    /* JADX WARN: Code duplicated, block: B:67:0x0231  */
    /* JADX WARN: Code duplicated, block: B:69:0x0262  */
    /* JADX WARN: Code duplicated, block: B:71:0x0266  */
    /* JADX WARN: Code duplicated, block: B:73:0x026d  */
    /* JADX WARN: Code duplicated, block: B:74:0x0283  */
    public static final void a(EstadoUi estadoUi, od0 od0Var, he0 he0Var, int i) {
        d31 d31Var;
        d31 d31Var2;
        EstadoUi estadoUi2;
        boolean z;
        Object objL;
        boolean z2;
        MotivoError motivo;
        String str;
        Object obj = estadoUi;
        he0 he0Var2 = he0Var;
        obj.getClass();
        od0Var.getClass();
        he0Var2.X(1245833611);
        int i2 = i | (he0Var2.f(obj) ? 4 : 2) | (he0Var2.h(od0Var) ? 32 : 16);
        if (he0Var2.O(i2 & 1, (i2 & 19) != 18)) {
            Object objL2 = he0Var2.L();
            wg wgVar = fs.a;
            if (objL2 == wgVar) {
                objL2 = u71.m("");
                he0Var2.g0(objL2);
            }
            d31 d31Var3 = (d31) objL2;
            Object objL3 = he0Var2.L();
            if (objL3 == wgVar) {
                objL3 = u71.m("");
                he0Var2.g0(objL3);
            }
            d31 d31Var4 = (d31) objL3;
            p01 p01VarK = qk.K(jx1.b, 24.0f);
            lp lpVarA = jp.a(wi2.i, o3.s, he0Var2, 54);
            int iHashCode = Long.hashCode(he0Var2.T);
            xe1 xe1VarL = he0Var2.l();
            p01 p01VarI = to1.I(he0Var2, p01VarK);
            zr.d.getClass();
            ws wsVar = yr.b;
            he0Var2.Z();
            if (he0Var2.S) {
                he0Var2.k(wsVar);
            } else {
                he0Var2.j0();
            }
            dw1.z(yr.e, he0Var2, lpVarA);
            dw1.z(yr.d, he0Var2, xe1VarL);
            dw1.p(he0Var2, Integer.valueOf(iHashCode), yr.f);
            dw1.w(he0Var2, yr.g);
            dw1.z(yr.c, he0Var2, p01VarI);
            t62.b("Acceso", null, 0L, 0L, 0L, 0L, 0, false, 0, 0, ((jb2) he0Var2.j(lb2.a)).e, he0Var, 6, 131070);
            m01 m01Var = m01.a;
            qa1.b(he0Var, jx1.b(m01Var, 24.0f));
            String str2 = (String) d31Var3.getValue();
            o70 o70Var = jx1.a;
            Object objL4 = he0Var.L();
            if (objL4 == wgVar) {
                d31Var = d31Var3;
                objL4 = new u9(d31Var, (byte) 2);
                he0Var.g0(objL4);
            } else {
                d31Var = d31Var3;
            }
            d31 d31Var5 = d31Var;
            ib1.a(str2, (kd0) objL4, o70Var, false, null, qk.h, null, null, null, true, 0, 0, null, null, he0Var, 1573296, 8257464);
            qa1.b(he0Var, jx1.b(m01Var, 12.0f));
            String str3 = (String) d31Var4.getValue();
            ud1 ud1Var = new ud1();
            Object objL5 = he0Var.L();
            if (objL5 == wgVar) {
                d31Var2 = d31Var4;
                objL5 = new u9(d31Var2, (byte) 3);
                he0Var.g0(objL5);
            } else {
                d31Var2 = d31Var4;
            }
            d31 d31Var6 = d31Var2;
            ib1.a(str3, (kd0) objL5, o70Var, false, null, qk.i, ud1Var, null, null, true, 0, 0, null, null, he0Var, 1573296, 8241080);
            he0Var2 = he0Var;
            qa1.b(he0Var2, jx1.b(m01Var, 20.0f));
            if (p02.O((String) d31Var5.getValue()) || p02.O((String) d31Var6.getValue())) {
                estadoUi2 = estadoUi;
            } else {
                estadoUi2 = estadoUi;
                boolean z3 = estadoUi2 instanceof EstadoUi.Cargando ? false : true;
                if ((i2 & 112) == 32) {
                    z = true;
                } else {
                    z = false;
                }
                objL = he0Var2.L();
                if (z || objL == wgVar) {
                    objL = new kg(od0Var, d31Var5, d31Var6, (byte) 6);
                    he0Var2.g0(objL);
                }
                yi.a((zc0) objL, o70Var, z3, null, null, null, null, tm0.R(-1493582223, new kc1(estadoUi2, (byte) 1), he0Var2), he0Var2, 805306416, 504);
                qa1.b(he0Var2, jx1.b(m01Var, 16.0f));
                if (estadoUi2 instanceof EstadoUi.Error) {
                    he0Var2.W(-1035076000);
                    motivo = ((EstadoUi.Error) estadoUi2).getMotivo();
                    if (sm.d(motivo, MotivoError.SinConexion.INSTANCE)) {
                        str = "No se ha podido conectar. Inténtalo de nuevo.";
                    } else if (sm.d(motivo, MotivoError.CredencialesNoValidas.INSTANCE)) {
                        str = "Usuario o contraseña incorrectos.";
                    } else if (sm.d(motivo, MotivoError.SesionCaducada.INSTANCE)) {
                        str = "La sesión ha caducado. Vuelve a entrar.";
                    } else {
                        if (sm.d(motivo, MotivoError.Desconocido.INSTANCE)) {
                            dk.n();
                            return;
                        }
                        str = "Ha ocurrido un error. Inténtalo de nuevo.";
                    }
                    String str4 = str;
                    obj = estadoUi;
                    z2 = true;
                    t62.b(str4, null, ((ap) he0Var2.j(cp.a)).w, 0L, 0L, 0L, 0, false, 0, 0, null, he0Var, 0, 262138);
                    he0Var2 = he0Var;
                    he0Var2.p(false);
                } else {
                    obj = estadoUi2;
                    z2 = true;
                    if (obj instanceof EstadoUi.Cargando) {
                        he0Var2.W(-1035070852);
                        xj1.a(null, 0L, 0.0f, 0L, 0, 0.0f, he0Var2, 0);
                        he0Var2.p(false);
                    } else {
                        he0Var2.W(-1035069339);
                        he0Var2.p(false);
                    }
                }
                he0Var2.p(z2);
            }
            if ((i2 & 112) == 32) {
                z = true;
            } else {
                z = false;
            }
            objL = he0Var2.L();
            if (z) {
                objL = new kg(od0Var, d31Var5, d31Var6, (byte) 6);
                he0Var2.g0(objL);
            } else {
                objL = new kg(od0Var, d31Var5, d31Var6, (byte) 6);
                he0Var2.g0(objL);
            }
            yi.a((zc0) objL, o70Var, z3, null, null, null, null, tm0.R(-1493582223, new kc1(estadoUi2, (byte) 1), he0Var2), he0Var2, 805306416, 504);
            qa1.b(he0Var2, jx1.b(m01Var, 16.0f));
            if (estadoUi2 instanceof EstadoUi.Error) {
                he0Var2.W(-1035076000);
                motivo = ((EstadoUi.Error) estadoUi2).getMotivo();
                if (sm.d(motivo, MotivoError.SinConexion.INSTANCE)) {
                    str = "No se ha podido conectar. Inténtalo de nuevo.";
                } else if (sm.d(motivo, MotivoError.CredencialesNoValidas.INSTANCE)) {
                    str = "Usuario o contraseña incorrectos.";
                } else if (sm.d(motivo, MotivoError.SesionCaducada.INSTANCE)) {
                    str = "La sesión ha caducado. Vuelve a entrar.";
                } else {
                    if (sm.d(motivo, MotivoError.Desconocido.INSTANCE)) {
                        dk.n();
                        return;
                    }
                    str = "Ha ocurrido un error. Inténtalo de nuevo.";
                }
                String str5 = str;
                obj = estadoUi;
                z2 = true;
                t62.b(str5, null, ((ap) he0Var2.j(cp.a)).w, 0L, 0L, 0L, 0, false, 0, 0, null, he0Var, 0, 262138);
                he0Var2 = he0Var;
                he0Var2.p(false);
            } else {
                obj = estadoUi2;
                z2 = true;
                if (obj instanceof EstadoUi.Cargando) {
                    he0Var2.W(-1035070852);
                    xj1.a(null, 0L, 0.0f, 0L, 0, 0.0f, he0Var2, 0);
                    he0Var2.p(false);
                } else {
                    he0Var2.W(-1035069339);
                    he0Var2.p(false);
                }
            }
            he0Var2.p(z2);
        } else {
            he0Var2.R();
        }
        el1 el1VarR = he0Var2.r();
        if (el1VarR != null) {
            el1VarR.d = new jm((byte) 16, i, obj, od0Var);
        }
    }
}
