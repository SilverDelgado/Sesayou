package defpackage;

import android.graphics.Typeface;
import android.text.Spannable;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class av implements pd0 {
    public final /* synthetic */ byte f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ av(zc0 zc0Var, kd0 kd0Var) {
        this.f = (byte) 2;
        this.h = zc0Var;
        this.g = kd0Var;
    }

    @Override // defpackage.pd0
    public final Object d(Object obj, Object obj2, Object obj3) {
        Typeface typeface;
        byte b = this.f;
        gv gvVar = null;
        wg wgVar = fs.a;
        nc2 nc2Var = nc2.a;
        byte b2 = 1;
        Object obj4 = this.h;
        Object obj5 = this.g;
        switch (b) {
            case 0:
                kd0 kd0Var = (kd0) obj5;
                xu xuVar = (xu) obj4;
                he0 he0Var = (he0) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                if (he0Var.O(iIntValue & 1, (iIntValue & 17) != 16)) {
                    Object objL = he0Var.L();
                    if (objL == wgVar) {
                        objL = new yu();
                        he0Var.g0(objL);
                    }
                    yu yuVar = (yu) objL;
                    yuVar.a.clear();
                    kd0Var.k(yuVar);
                    yuVar.a(xuVar, he0Var, 0);
                } else {
                    he0Var.R();
                }
                return nc2Var;
            case 1:
                zc0 zc0Var = (zc0) obj5;
                zc0 zc0Var2 = (zc0) obj4;
                he0 he0Var2 = (he0) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((ip1) obj).getClass();
                if (he0Var2.O(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    yi.e(zc0Var, null, false, null, null, null, yi.d, he0Var2, 805306368);
                    yi.e(zc0Var2, null, false, null, null, null, yi.e, he0Var2, 805306368);
                } else {
                    he0Var2.R();
                }
                return nc2Var;
            case 2:
                zc0 zc0Var3 = (zc0) obj4;
                kd0 kd0Var2 = (kd0) obj5;
                he0 he0Var3 = (he0) obj2;
                ((Integer) obj3).getClass();
                he0Var3.W(759876635);
                Object objL2 = he0Var3.L();
                Object obj6 = objL2;
                if (objL2 == wgVar) {
                    h00 h00VarB = jy1.b(zc0Var3);
                    he0Var3.g0(h00VarB);
                    obj6 = h00VarB;
                }
                wz1 wz1Var = (wz1) obj6;
                Object objL3 = he0Var3.L();
                Object obj7 = objL3;
                if (objL3 == wgVar) {
                    x71 x71Var = (x71) wz1Var.getValue();
                    long j = x71Var.a;
                    la laVar = new la(x71Var, mu1.b, new x71(mu1.c), 8);
                    he0Var3.g0(laVar);
                    obj7 = laVar;
                }
                la laVar2 = (la) obj7;
                boolean zH = he0Var3.h(laVar2);
                Object objL4 = he0Var3.L();
                Object obj8 = objL4;
                if (zH || objL4 == wgVar) {
                    k kVar = new k(wz1Var, laVar2, gvVar, (byte) 12);
                    he0Var3.g0(kVar);
                    obj8 = kVar;
                }
                qk.e((od0) obj8, he0Var3, nc2Var);
                nb nbVar = laVar2.c;
                boolean zF = he0Var3.f(nbVar);
                Object objL5 = he0Var3.L();
                if (zF || objL5 == wgVar) {
                    objL5 = new c51(nbVar, b2);
                    he0Var3.g0(objL5);
                }
                p01 p01Var = (p01) kd0Var2.k((zc0) objL5);
                he0Var3.p(false);
                return p01Var;
            case 3:
                Spannable spannable = (Spannable) obj5;
                y7 y7Var = (y7) obj4;
                cz1 cz1Var = (cz1) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                int iIntValue4 = ((Integer) obj3).intValue();
                w22 w22Var = cz1Var.f;
                ya0 ya0Var = cz1Var.c;
                if (ya0Var == null) {
                    ya0Var = ya0.h;
                }
                wa0 wa0Var = cz1Var.d;
                int i = wa0Var != null ? wa0Var.a : 0;
                xa0 xa0Var = cz1Var.e;
                int i2 = xa0Var != null ? xa0Var.a : 65535;
                z7 z7Var = (z7) y7Var.g;
                hb2 hb2VarB = ((ba0) z7Var.e).b(w22Var, ya0Var, i, i2);
                if (hb2VarB instanceof hb2) {
                    Object obj9 = hb2VarB.f;
                    obj9.getClass();
                    typeface = (Typeface) obj9;
                } else {
                    ke keVar = new ke(hb2VarB, z7Var.j);
                    z7Var.j = keVar;
                    Object obj10 = keVar.i;
                    obj10.getClass();
                    typeface = (Typeface) obj10;
                }
                spannable.setSpan(new da0(typeface, (byte) 1), iIntValue3, iIntValue4, 33);
                return nc2Var;
            default:
                kd0 kd0Var3 = (kd0) obj5;
                f21 f21Var = (f21) obj4;
                he0 he0Var4 = (he0) obj2;
                ((Integer) obj3).getClass();
                he0Var4.W(-102778667);
                Object objL6 = he0Var4.L();
                Object obj11 = objL6;
                if (objL6 == wgVar) {
                    rw rwVarY = qk.y(he0Var4);
                    he0Var4.g0(rwVarY);
                    obj11 = rwVarY;
                }
                rw rwVar = (rw) obj11;
                Object objL7 = he0Var4.L();
                Object obj12 = objL7;
                if (objL7 == wgVar) {
                    jd1 jd1VarM = u71.m(null);
                    he0Var4.g0(jd1VarM);
                    obj12 = jd1VarM;
                }
                d31 d31Var = (d31) obj12;
                d31 d31VarQ = u71.q(kd0Var3, he0Var4);
                boolean zF2 = he0Var4.f(f21Var);
                Object objL8 = he0Var4.L();
                Object obj13 = objL8;
                if (zF2 || objL8 == wgVar) {
                    h hVar = new h(d31Var, f21Var);
                    he0Var4.g0(hVar);
                    obj13 = hVar;
                }
                qk.c(f21Var, (kd0) obj13, he0Var4);
                boolean zH2 = he0Var4.h(rwVar) | he0Var4.f(f21Var) | he0Var4.f(d31VarQ);
                Object objL9 = he0Var4.L();
                Object obj14 = objL9;
                if (zH2 || objL9 == wgVar) {
                    n52 n52Var = new n52(rwVar, d31Var, f21Var, d31VarQ);
                    he0Var4.g0(n52Var);
                    obj14 = n52Var;
                }
                p01 p01VarA = o22.a(m01.a, f21Var, (PointerInputEventHandler) obj14);
                he0Var4.p(false);
                return p01VarA;
        }
    }

    public /* synthetic */ av(Object obj, Object obj2, byte b) {
        this.f = b;
        this.g = obj;
        this.h = obj2;
    }
}
