package defpackage;

import es.uma.seguridad.appbase.modelo.EstadoUi;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class mv implements kd0 {
    public final /* synthetic */ byte f;
    public final /* synthetic */ boolean g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ Object j;
    public final /* synthetic */ Object k;

    public /* synthetic */ mv(bu0 bu0Var, o90 o90Var, boolean z, a62 a62Var, z71 z71Var) {
        this.f = (byte) 0;
        this.h = bu0Var;
        this.i = o90Var;
        this.g = z;
        this.j = a62Var;
        this.k = z71Var;
    }

    @Override // defpackage.kd0
    public final Object k(Object obj) {
        byte b = this.f;
        nc2 nc2Var = nc2.a;
        Object obj2 = this.k;
        final boolean z = this.g;
        Object obj3 = this.j;
        Object obj4 = this.i;
        Object obj5 = this.h;
        switch (b) {
            case 0:
                bu0 bu0Var = (bu0) obj5;
                o90 o90Var = (o90) obj4;
                a62 a62Var = (a62) obj3;
                z71 z71Var = (z71) obj2;
                x71 x71Var = (x71) obj;
                if (bu0Var.b()) {
                    uy1 uy1Var = bu0Var.c;
                    if (uy1Var != null) {
                        ((qz) uy1Var).b();
                    }
                } else {
                    o90.a(o90Var);
                }
                if (bu0Var.b() && z) {
                    if (bu0Var.a() == tf0.g) {
                        a62Var.d(x71Var);
                    } else {
                        x62 x62VarD = bu0Var.d();
                        if (x62VarD != null) {
                            long j = x71Var.a;
                            sk0 sk0Var = bu0Var.d;
                            rv rvVar = bu0Var.v;
                            int iN = z71Var.n(x62VarD.b(j, true));
                            rvVar.k(i62.a((i62) sk0Var.g, null, qa1.c(iN, iN), 5));
                            if (bu0Var.a.a.g.length() > 0) {
                                bu0Var.k.setValue(tf0.h);
                            }
                        }
                    }
                }
                break;
            case 1:
                w31 w31Var = (w31) obj;
                w31Var.getClass();
                ((ul1) obj5).f = true;
                ((ul1) obj4).f = true;
                ((e41) obj3).m(w31Var, z, (ze) obj2);
                break;
            default:
                final bg2 bg2Var = (bg2) obj5;
                final t41 t41Var = (t41) obj4;
                final wz1 wz1Var = (wz1) obj3;
                final wz1 wz1Var2 = (wz1) obj2;
                o41 o41Var = (o41) obj;
                o41Var.getClass();
                qk.v(o41Var, "login", new uq(2134919929, true, new qd0() { // from class: k51
                    @Override // defpackage.qd0
                    public final Object o(Object obj6, Object obj7, Object obj8, Object obj9) {
                        he0 he0Var = (he0) obj8;
                        ((Integer) obj9).getClass();
                        ((xa) obj6).getClass();
                        ((w31) obj7).getClass();
                        wz1 wz1Var3 = wz1Var;
                        EstadoUi estadoUi = (EstadoUi) wz1Var3.getValue();
                        bg2 bg2Var2 = bg2Var;
                        boolean zH = he0Var.h(bg2Var2);
                        Object objL = he0Var.L();
                        wg wgVar = fs.a;
                        if (zH || objL == wgVar) {
                            objL = new u7(bg2Var2, (byte) 12);
                            he0Var.g0(objL);
                        }
                        nc1.a(estadoUi, (od0) objL, he0Var, 0);
                        if (((EstadoUi) wz1Var3.getValue()) instanceof EstadoUi.Exito) {
                            he0Var.W(1524100348);
                            Object objL2 = he0Var.L();
                            if (objL2 == wgVar) {
                                objL2 = new au0((byte) 16);
                                he0Var.g0(objL2);
                            }
                            t41Var.a("lista", (kd0) objL2);
                        } else {
                            he0Var.W(1522766697);
                        }
                        he0Var.p(false);
                        return nc2.a;
                    }
                }));
                qk.v(o41Var, "lista", new uq(1135516130, true, new qd0() { // from class: l51
                    @Override // defpackage.qd0
                    public final Object o(Object obj6, Object obj7, Object obj8, Object obj9) {
                        he0 he0Var = (he0) obj8;
                        ((Integer) obj9).getClass();
                        ((xa) obj6).getClass();
                        ((w31) obj7).getClass();
                        boolean z2 = z;
                        Boolean boolValueOf = Boolean.valueOf(z2);
                        boolean zG = he0Var.g(z2);
                        bg2 bg2Var2 = bg2Var;
                        boolean zH = zG | he0Var.h(bg2Var2);
                        Object objL = he0Var.L();
                        wg wgVar = fs.a;
                        if (zH || objL == wgVar) {
                            objL = new cy(z2, bg2Var2, (gv) null);
                            he0Var.g0(objL);
                        }
                        qk.e((od0) objL, he0Var, boolValueOf);
                        EstadoUi estadoUi = (EstadoUi) wz1Var2.getValue();
                        boolean zH2 = he0Var.h(bg2Var2);
                        Object objL2 = he0Var.L();
                        if (zH2 || objL2 == wgVar) {
                            objL2 = new v8(bg2Var2, (byte) 20);
                            he0Var.g0(objL2);
                        }
                        zc0 zc0Var = (zc0) objL2;
                        boolean zH3 = he0Var.h(bg2Var2);
                        t41 t41Var2 = t41Var;
                        boolean zH4 = zH3 | he0Var.h(t41Var2);
                        Object objL3 = he0Var.L();
                        if (zH4 || objL3 == wgVar) {
                            objL3 = new k9(bg2Var2, t41Var2, (byte) 14);
                            he0Var.g0(objL3);
                        }
                        mc1.a(estadoUi, zc0Var, (zc0) objL3, he0Var, 0);
                        return nc2.a;
                    }
                }));
                break;
        }
        return nc2Var;
    }

    public /* synthetic */ mv(Object obj, Object obj2, Object obj3, boolean z, Object obj4, byte b) {
        this.f = b;
        this.h = obj;
        this.i = obj2;
        this.j = obj3;
        this.g = z;
        this.k = obj4;
    }
}
