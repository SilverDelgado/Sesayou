package defpackage;

import android.view.View;
import es.uma.seguridad.appbase.R;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class is0 implements pd0 {
    public final /* synthetic */ byte f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ Object j;

    public /* synthetic */ is0(od0 od0Var, yu yuVar, pd0 pd0Var, zc0 zc0Var) {
        this.f = (byte) 1;
        this.g = od0Var;
        this.h = yuVar;
        this.i = pd0Var;
        this.j = zc0Var;
    }

    @Override // defpackage.pd0
    public final Object d(Object obj, Object obj2, Object obj3) {
        boolean z;
        p01 p01VarC;
        boolean z2;
        boolean z3;
        Object objN;
        Object obj4;
        byte b = this.f;
        nc2 nc2Var = nc2.a;
        byte b2 = 8;
        wg wgVar = fs.a;
        Object obj5 = this.j;
        Object obj6 = this.i;
        Object obj7 = this.h;
        Object obj8 = this.g;
        switch (b) {
            case 0:
                qs0 qs0Var = (qs0) obj8;
                p01 p01Var = (p01) obj7;
                ft0 ft0Var = (ft0) obj6;
                d31 d31Var = (d31) obj5;
                yp1 yp1Var = (yp1) obj;
                he0 he0Var = (he0) obj2;
                ((Integer) obj3).getClass();
                Object objL = he0Var.L();
                Object obj9 = objL;
                if (objL == wgVar) {
                    gs0 gs0Var = new gs0(yp1Var, new s9(d31Var, (byte) 3));
                    he0Var.g0(gs0Var);
                    obj9 = gs0Var;
                }
                gs0 gs0Var2 = (gs0) obj9;
                Object objL2 = he0Var.L();
                Object obj10 = objL2;
                if (objL2 == wgVar) {
                    j12 j12Var = new j12(new sk0(gs0Var2));
                    he0Var.g0(j12Var);
                    obj10 = j12Var;
                }
                j12 j12Var2 = (j12) obj10;
                if (qs0Var != null) {
                    he0Var.W(1743490539);
                    he0Var.W(887527095);
                    Object obj11 = ti1.a;
                    if (obj11 != null) {
                        he0Var.W(1345554384);
                        z2 = false;
                        he0Var.p(false);
                    } else {
                        he0Var.W(1345603457);
                        View view = (View) he0Var.j(r5.f);
                        boolean zF = he0Var.f(view);
                        Object objL3 = he0Var.L();
                        if (zF || objL3 == wgVar) {
                            Object tag = view.getTag(R.id.compose_prefetch_scheduler);
                            ri1 u8Var = tag instanceof ri1 ? (ri1) tag : null;
                            if (u8Var == null) {
                                u8Var = new u8(view);
                                view.setTag(R.id.compose_prefetch_scheduler, u8Var);
                            }
                            objL3 = u8Var;
                            he0Var.g0(objL3);
                        }
                        obj11 = (ri1) objL3;
                        z2 = false;
                        he0Var.p(false);
                    }
                    Object obj12 = obj11;
                    he0Var.p(z2);
                    Object[] objArr = {qs0Var, gs0Var2, j12Var2, obj12};
                    boolean zF2 = he0Var.f(qs0Var) | he0Var.h(gs0Var2) | he0Var.h(j12Var2) | he0Var.h(obj12);
                    Object objL4 = he0Var.L();
                    if (zF2 || objL4 == wgVar) {
                        qv qvVar = new qv(qs0Var, gs0Var2, j12Var2, obj12, (byte) 3);
                        he0Var.g0(qvVar);
                        objL4 = qvVar;
                    }
                    kd0 kd0Var = (kd0) objL4;
                    boolean zF3 = false;
                    for (Object obj13 : Arrays.copyOf(objArr, 4)) {
                        zF3 |= he0Var.f(obj13);
                    }
                    Object objL5 = he0Var.L();
                    if (zF3 || objL5 == wgVar) {
                        he0Var.g0(new p10(kd0Var));
                    }
                    z = false;
                } else {
                    z = false;
                    he0Var.W(1737291469);
                }
                he0Var.p(z);
                int i = rs0.a;
                if (qs0Var != null && (p01VarC = p01Var.c(new ba2(qs0Var))) != null) {
                    p01Var = p01VarC;
                }
                boolean zF4 = he0Var.f(gs0Var2) | he0Var.f(ft0Var);
                Object objL6 = he0Var.L();
                Object obj14 = objL6;
                if (zF4 || objL6 == wgVar) {
                    jm jmVar = new jm(gs0Var2, ft0Var, (byte) 9);
                    he0Var.g0(jmVar);
                    obj14 = jmVar;
                }
                to1.g(j12Var2, p01Var, (od0) obj14, he0Var, 8);
                return nc2Var;
            case 1:
                od0 od0Var = (od0) obj8;
                yu yuVar = (yu) obj7;
                pd0 pd0Var = (pd0) obj6;
                zc0 zc0Var = (zc0) obj5;
                xu xuVar = (xu) obj;
                he0 he0Var2 = (he0) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= he0Var2.f(xuVar) ? 4 : 2;
                }
                if (he0Var2.O(iIntValue & 1, (iIntValue & 19) != 18)) {
                    String str = (String) od0Var.g(he0Var2, 0);
                    if (p02.O(str)) {
                        nk0.c("Label must not be blank");
                    }
                    yuVar.getClass();
                    wa2.c.b(str, Boolean.TRUE, xuVar, pd0Var, zc0Var, he0Var2, Integer.valueOf((iIntValue << 9) & 7168));
                } else {
                    he0Var2.R();
                }
                return nc2Var;
            default:
                xy1 xy1Var = (xy1) obj8;
                bu0 bu0Var = (bu0) obj7;
                i62 i62Var = (i62) obj6;
                long j = i62Var.b;
                z71 z71Var = (z71) obj5;
                p01 p01Var2 = (p01) obj;
                he0 he0Var3 = (he0) obj2;
                ((Integer) obj3).getClass();
                he0Var3.W(-84507373);
                boolean zBooleanValue = ((Boolean) he0Var3.j(xs.x)).booleanValue();
                boolean zG = he0Var3.g(zBooleanValue);
                Object objL7 = he0Var3.L();
                Object obj15 = objL7;
                if (zG || objL7 == wgVar) {
                    ix ixVar = new ix(zBooleanValue);
                    he0Var3.g0(ixVar);
                    obj15 = ixVar;
                }
                ix ixVar2 = (ix) obj15;
                boolean z4 = xy1Var.a != 16;
                if (((Boolean) ((tt0) ((mg2) he0Var3.j(xs.u))).a.getValue()).booleanValue() && bu0Var.b() && d72.c(j) && z4) {
                    he0Var3.W(-707487962);
                    xb xbVar = i62Var.a;
                    d72 d72Var = new d72(j);
                    boolean zH = he0Var3.h(ixVar2);
                    Object objL8 = he0Var3.L();
                    if (zH || objL8 == wgVar) {
                        obj4 = objL8;
                        cy cyVar = new cy((Object) ixVar2, (gv) (false ? 1 : 0), b2);
                        he0Var3.g0(cyVar);
                        obj4 = cyVar;
                    }
                    qk.f(xbVar, d72Var, (od0) obj4, he0Var3);
                    boolean zH2 = he0Var3.h(ixVar2) | he0Var3.h(z71Var) | he0Var3.f(i62Var) | he0Var3.h(bu0Var) | he0Var3.f(xy1Var);
                    Object objL9 = he0Var3.L();
                    if (zH2 || objL9 == wgVar) {
                        h7 h7Var = new h7(ixVar2, z71Var, i62Var, bu0Var, xy1Var);
                        he0Var3.g0(h7Var);
                        objL9 = h7Var;
                    }
                    objN = yi.n(p01Var2, (kd0) objL9);
                    z3 = false;
                    he0Var3.p(false);
                } else {
                    z3 = false;
                    he0Var3.W(-705473241);
                    he0Var3.p(false);
                    objN = m01.a;
                }
                he0Var3.p(z3);
                return objN;
        }
    }

    public /* synthetic */ is0(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.f = b;
        this.g = obj;
        this.h = obj2;
        this.i = obj3;
        this.j = obj4;
    }
}
