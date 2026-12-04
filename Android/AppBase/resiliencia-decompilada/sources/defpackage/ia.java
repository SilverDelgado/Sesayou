package defpackage;

import android.R;
import android.app.RemoteAction;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.textclassifier.TextClassification;
import es.uma.seguridad.appbase.modelo.EstadoUi;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ia implements kd0 {
    public final /* synthetic */ byte f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;

    public /* synthetic */ ia(pu puVar, yc2 yc2Var, mn0 mn0Var, ss1 ss1Var) {
        this.f = (byte) 2;
        this.g = puVar;
        this.h = mn0Var;
        this.i = ss1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 21, insn: 0x0a61: MOVE (r5 I:??[OBJECT, ARRAY]) = (r21 I:??[OBJECT, ARRAY]) (LINE:2658), block:B:439:0x0a61 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // defpackage.kd0
    public final Object k(Object obj) {
        fm fmVar;
        fm fmVar2;
        byte b;
        uq uqVar;
        boolean z;
        bu0 bu0Var;
        Integer numE;
        Integer numD;
        Integer numD2;
        Integer numE2;
        w62 w62Var;
        w62 w62Var2;
        x62 x62Var;
        x62 x62Var2;
        w62 w62Var3;
        w62 w62Var4;
        x62 x62Var3;
        x62 x62Var4;
        Integer numD3;
        Integer numE3;
        Integer numE4;
        Integer numD4;
        c81 c81Var;
        byte b2 = this.f;
        byte b3 = 17;
        byte b4 = 4;
        final byte b5 = 2;
        byte b6 = 3;
        gv gvVar = null;
        i62 i62Var = null;
        i62Var = null;
        i62 i62Var2 = null;
        nc2 nc2Var = nc2.a;
        Object obj2 = this.i;
        Object obj3 = this.h;
        Object obj4 = this.g;
        byte b7 = 1;
        switch (b2) {
            case 0:
                la laVar = (la) obj4;
                nb nbVar = (nb) obj3;
                ul1 ul1Var = (ul1) obj2;
                lb lbVar = (lb) obj;
                dw1.E(lbVar, laVar.c);
                jd1 jd1Var = lbVar.e;
                Object objB = laVar.b(jd1Var.getValue());
                if (!sm.d(objB, jd1Var.getValue())) {
                    laVar.c.g.setValue(objB);
                    nbVar.g.setValue(objB);
                    lbVar.i.setValue(Boolean.FALSE);
                    lbVar.d.a();
                    ul1Var.f = true;
                }
                return nc2Var;
            case 1:
                kd0 kd0Var = (kd0) obj4;
                d31 d31Var = (d31) obj2;
                i62 i62Var3 = (i62) obj;
                ((d31) obj3).setValue(i62Var3);
                boolean zD = sm.d((String) d31Var.getValue(), i62Var3.a.g);
                xb xbVar = i62Var3.a;
                d31Var.setValue(xbVar.g);
                if (!zD) {
                    kd0Var.k(xbVar.g);
                }
                return nc2Var;
            case 2:
                pu puVar = (pu) obj4;
                mn0 mn0Var = (mn0) obj3;
                ss1 ss1Var = (ss1) obj2;
                float fFloatValue = ((Float) obj).floatValue();
                float f = puVar.v ? 1.0f : -1.0f;
                us1 us1Var = puVar.u;
                long jE = us1Var.e(us1Var.h(f * fFloatValue));
                us1 us1Var2 = ss1Var.a;
                float fG = us1Var.g(us1Var.e(us1Var2.c(us1Var2.k, jE, 1))) * f;
                if (Math.abs(fG) < Math.abs(fFloatValue)) {
                    CancellationException cancellationException = new CancellationException("Scroll animation cancelled because scroll was not consumed (" + fG + " < " + fFloatValue + ')');
                    cancellationException.initCause(null);
                    mn0Var.d(cancellationException);
                }
                return nc2Var;
            case 3:
                bu0 bu0Var2 = (bu0) obj4;
                long j = ((i62) obj3).b;
                z71 z71Var = (z71) obj2;
                w30 w30Var = (w30) obj;
                x62 x62VarD = bu0Var2.d();
                if (x62VarD != null) {
                    fm fmVarH = w30Var.C().h();
                    long j2 = ((d72) bu0Var2.A.getValue()).a;
                    long j3 = ((d72) bu0Var2.B.getValue()).a;
                    w62 w62Var5 = x62VarD.a;
                    p11 p11Var = w62Var5.b;
                    v62 v62Var = w62Var5.a;
                    s7 s7Var = bu0Var2.y;
                    long j4 = bu0Var2.z;
                    if (!d72.c(j2)) {
                        s7Var.g(j4);
                        int iR = z71Var.r(d72.f(j2));
                        int iR2 = z71Var.r(d72.e(j2));
                        if (iR != iR2) {
                            fmVarH.h(w62Var5.h(iR, iR2), s7Var);
                        }
                    } else if (!d72.c(j3)) {
                        long jB = v62Var.b.b();
                        vo voVar = jB == 16 ? null : new vo(jB);
                        long j5 = voVar != null ? voVar.a : vo.b;
                        s7Var.g(vo.b(vo.c(j5) * 0.2f, j5));
                        int iR3 = z71Var.r(d72.f(j3));
                        int iR4 = z71Var.r(d72.e(j3));
                        if (iR3 != iR4) {
                            fmVarH.h(w62Var5.h(iR3, iR4), s7Var);
                        }
                    } else if (!d72.c(j)) {
                        s7Var.g(j4);
                        int iR5 = z71Var.r(d72.f(j));
                        int iR6 = z71Var.r(d72.e(j));
                        if (iR5 != iR6) {
                            fmVarH.h(w62Var5.h(iR5, iR6), s7Var);
                        }
                    }
                    long j6 = w62Var5.c;
                    float f2 = (int) (j6 >> 32);
                    p11 p11Var2 = w62Var5.b;
                    boolean z2 = ((f2 > p11Var2.d ? 1 : (f2 == p11Var2.d ? 0 : -1)) < 0 || p11Var2.c || (((float) ((int) (j6 & 4294967295L))) > p11Var2.e ? 1 : (((float) ((int) (j6 & 4294967295L))) == p11Var2.e ? 0 : -1)) < 0) && v62Var.f != 3;
                    if (z2) {
                        long j7 = w62Var5.c;
                        rl1 rl1VarD = u71.d(0L, (((long) Float.floatToRawIntBits((int) (j7 & 4294967295L))) & 4294967295L) | (((long) Float.floatToRawIntBits((int) (j7 >> 32))) << 32));
                        fmVarH.l();
                        fm.k(fmVarH, rl1VarD);
                    }
                    cz1 cz1Var = v62Var.b.a;
                    r42 r42Var = cz1Var.m;
                    k62 k62Var = cz1Var.a;
                    if (r42Var == null) {
                        r42Var = r42.b;
                    }
                    r42 r42Var2 = r42Var;
                    gw1 gw1Var = cz1Var.n;
                    if (gw1Var == null) {
                        gw1Var = gw1.d;
                    }
                    gw1 gw1Var2 = gw1Var;
                    x30 x30Var = cz1Var.p;
                    if (x30Var == null) {
                        x30Var = n70.a;
                    }
                    x30 x30Var2 = x30Var;
                    try {
                        ak akVarC = k62Var.c();
                        j62 j62Var = j62.a;
                        try {
                            if (akVarC == null) {
                                fm fmVar3 = fmVarH;
                                long jB2 = k62Var != j62Var ? k62Var.b() : vo.b;
                                fmVar3.l();
                                ArrayList arrayList = p11Var.h;
                                int size = arrayList.size();
                                int i = 0;
                                while (i < size) {
                                    oc1 oc1Var = (oc1) arrayList.get(i);
                                    oc1Var.a.f(fmVar3, jB2, gw1Var2, r42Var2, x30Var2);
                                    fmVar = fmVar3;
                                    try {
                                        fmVar.g(0.0f, oc1Var.a.b());
                                        i++;
                                        fmVar3 = fmVar;
                                    } catch (Throwable th) {
                                        th = th;
                                        if (z2) {
                                            fmVar.i();
                                        }
                                        throw th;
                                    }
                                }
                                fmVar = fmVar3;
                                fmVar.i();
                            } else {
                                p11.i(p11Var, fmVarH, akVarC, k62Var != j62Var ? k62Var.a() : 1.0f, gw1Var2, r42Var2, x30Var2);
                                fmVar = fmVarH;
                            }
                            if (z2) {
                                fmVar.i();
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            fmVar = fmVar2;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        fmVar = fmVarH;
                    }
                    break;
                }
                return nc2Var;
            case 4:
                Context context = (Context) obj3;
                ch chVar = (ch) obj2;
                yu yuVar = (yu) obj;
                List list = ((a42) obj4).a;
                int size2 = list.size();
                int i2 = 0;
                while (i2 < size2) {
                    z32 z32Var = (z32) list.get(i2);
                    byte b8 = 6;
                    if (z32Var instanceof i42) {
                        i42 i42Var = (i42) z32Var;
                        yu.b(yuVar, new u7(i42Var, b4), i42Var.c == 0 ? gvVar : new uq(-1930700965, true, new fz(i42Var, (byte) 0)), new k9(i42Var, chVar, b8), 6);
                    } else {
                        if (!(z32Var instanceof o42)) {
                            b = 4;
                            if (z32Var instanceof m42) {
                                yuVar.a.add(wa2.d);
                            }
                        } else if (Build.VERSION.SDK_INT >= 28) {
                            o42 o42Var = (o42) z32Var;
                            if (context != null) {
                                int i3 = o42Var.c;
                                TextClassification textClassification = o42Var.b;
                                if (i3 < 0) {
                                    u7 u7Var = new u7(textClassification, (byte) 19);
                                    Drawable icon = textClassification.getIcon();
                                    yu.b(yuVar, u7Var, icon != null ? new uq(-1123224187, true, new fz(icon, b6)) : null, new k9(context, textClassification, b3), 6);
                                } else {
                                    RemoteAction remoteAction = (RemoteAction) textClassification.getActions().get(i3);
                                    boolean z3 = i3 == 0;
                                    u7 u7Var2 = new u7(remoteAction, (byte) 20);
                                    if (z3 || remoteAction.shouldShowIcon()) {
                                        b = 4;
                                        uqVar = new uq(-1261173016, true, new fz(remoteAction, b));
                                    } else {
                                        b = 4;
                                        uqVar = null;
                                    }
                                    yu.b(yuVar, u7Var2, uqVar, new ht1(remoteAction, (byte) 5), 6);
                                }
                            }
                        }
                        i2++;
                        b4 = b;
                        b3 = 17;
                        gvVar = null;
                    }
                    b = 4;
                    i2++;
                    b4 = b;
                    b3 = 17;
                    gvVar = null;
                }
                return nc2Var;
            case 5:
                py1 py1Var = (py1) obj4;
                w31 w31Var = (w31) obj3;
                py1Var.add(w31Var);
                return new pa((y00) obj2, w31Var, py1Var);
            case 6:
                d31 d31Var2 = (d31) obj4;
                ArrayList arrayList2 = (ArrayList) obj3;
                List list2 = (List) obj2;
                of1 of1Var = (of1) obj;
                of1Var.f = true;
                int size3 = arrayList2.size();
                for (int i4 = 0; i4 < size3; i4++) {
                    ((ht0) arrayList2.get(i4)).b(of1Var);
                }
                int size4 = list2.size();
                for (int i5 = 0; i5 < size4; i5++) {
                    ((ht0) list2.get(i5)).b(of1Var);
                }
                of1Var.f = false;
                d31Var2.getValue();
                return nc2Var;
            case 7:
                pu0 pu0Var = (pu0) obj4;
                final wu0 wu0Var = (wu0) obj3;
                final kd0 kd0Var2 = (kd0) obj2;
                final yl1 yl1Var = new yl1();
                nu0 nu0Var = new nu0() { // from class: lu0
                    @Override // defpackage.nu0
                    public final void p(pu0 pu0Var2, hu0 hu0Var) {
                        int i6 = mu0.a[hu0Var.ordinal()];
                        yl1 yl1Var2 = yl1Var;
                        if (i6 == 1) {
                            yl1Var2.f = kd0Var2.k(wu0Var);
                        } else {
                            if (i6 != 2) {
                                return;
                            }
                            x41 x41Var = (x41) yl1Var2.f;
                            if (x41Var != null) {
                                x41Var.a.f(false);
                            }
                            yl1Var2.f = null;
                        }
                    }
                };
                pu0Var.g().a(nu0Var);
                return new pa(pu0Var, nu0Var, yl1Var, b5);
            case EstadoUi.Error.$stable /* 8 */:
                ac1 ac1Var = (ac1) obj3;
                nh nhVar = (nh) obj2;
                fr0 fr0Var = (fr0) obj;
                long j8 = ((hx1) ((b52) obj4).get()).a;
                float fIntBitsToFloat = Float.intBitsToFloat((int) (j8 >> 32));
                if (fIntBitsToFloat > 0.0f) {
                    float fY = fr0Var.y(4.0f);
                    hm hmVar = fr0Var.f;
                    float fY2 = fr0Var.y(ac1Var.a(fr0Var.getLayoutDirection()));
                    float fA = nhVar.a(vy0.P(fIntBitsToFloat), vy0.P((Float.intBitsToFloat((int) (hmVar.d() >> 32)) - fY2) - fr0Var.y(ac1Var.b(fr0Var.getLayoutDirection()))), fr0Var.getLayoutDirection()) + fY2;
                    float f3 = fIntBitsToFloat / 2.0f;
                    float f4 = fA + f3;
                    float f5 = (f4 - f3) - fY;
                    float f6 = f5 < 0.0f ? 0.0f : f5;
                    float f7 = f4 + f3 + fY;
                    float fIntBitsToFloat2 = Float.intBitsToFloat((int) (hmVar.d() >> 32));
                    float f8 = f7 > fIntBitsToFloat2 ? fIntBitsToFloat2 : f7;
                    float fIntBitsToFloat3 = Float.intBitsToFloat((int) (j8 & 4294967295L));
                    float f9 = (-fIntBitsToFloat3) / 2.0f;
                    float f10 = fIntBitsToFloat3 / 2.0f;
                    ke keVar = hmVar.g;
                    long jQ = keVar.q();
                    keVar.h().l();
                    try {
                        ((ke) ((p1) keVar.g).g).h().f(f6, f9, f8, f10, 0);
                        fr0Var.a();
                    } finally {
                        hz1.u(keVar, jQ);
                    }
                } else {
                    fr0Var.a();
                }
                return nc2Var;
            case 9:
                zp1 zp1Var = (zp1) obj4;
                dq1 dq1Var = (dq1) obj2;
                x21 x21Var = zp1Var.g;
                if (x21Var.b(obj3)) {
                    h81.f(obj3, " was used multiple times ", "Key ");
                    return null;
                }
                zp1Var.f.remove(obj3);
                x21Var.n(obj3, dq1Var);
                return new pa(zp1Var, obj3, dq1Var, b6);
            case 10:
                dx1 dx1Var = (dx1) obj4;
                h81 h81Var = (h81) obj3;
                ul1 ul1Var2 = (ul1) obj2;
                eh1 eh1Var = (eh1) obj;
                long j9 = eh1Var.c;
                a62 a62Var = (a62) dx1Var.d;
                if (!a62Var.i() || a62Var.l().a.g.length() == 0 || (bu0Var = a62Var.d) == null || bu0Var.d() == null) {
                    z = false;
                } else {
                    dx1Var.c(a62Var.l(), j9, false, h81Var);
                    z = true;
                }
                if (z) {
                    eh1Var.a();
                    ul1Var2.f = true;
                }
                return nc2Var;
            case 11:
                kd0 kd0Var3 = (kd0) obj3;
                r62 r62Var = (r62) ((yl1) obj2).f;
                i62 i62VarN = ((sk0) obj4).n((List) obj);
                if (r62Var != null) {
                    r62Var.a(null, i62VarN);
                }
                kd0Var3.k(i62VarN);
                return nc2Var;
            case 12:
                h52 h52Var = (h52) obj3;
                ul1 ul1Var3 = (ul1) obj2;
                k52 k52Var = (k52) obj;
                byte b9 = 12;
                switch (((kp0) obj4).ordinal()) {
                    case 0:
                        k52Var.e.a = null;
                        if (k52Var.g.g.length() > 0) {
                            if (d72.c(k52Var.f)) {
                                k52Var.i();
                            } else {
                                boolean zF = k52Var.f();
                                long j10 = k52Var.f;
                                if (zF) {
                                    int iF = d72.f(j10);
                                    k52Var.q(iF, iF);
                                } else {
                                    int iE = d72.e(j10);
                                    k52Var.q(iE, iE);
                                }
                            }
                        }
                        break;
                    case 1:
                        k52Var.e.a = null;
                        if (k52Var.g.g.length() > 0) {
                            if (d72.c(k52Var.f)) {
                                k52Var.m();
                            } else {
                                boolean zF2 = k52Var.f();
                                long j11 = k52Var.f;
                                if (zF2) {
                                    int iE2 = d72.e(j11);
                                    k52Var.q(iE2, iE2);
                                } else {
                                    int iF2 = d72.f(j11);
                                    k52Var.q(iF2, iF2);
                                }
                            }
                        }
                        break;
                    case 2:
                        c72 c72Var = k52Var.e;
                        c72Var.a = null;
                        xb xbVar2 = k52Var.g;
                        String str = xbVar2.g;
                        String str2 = xbVar2.g;
                        if (str.length() > 0) {
                            if (k52Var.f()) {
                                c72Var.a = null;
                                if (str2.length() > 0 && (numD = k52Var.d()) != null) {
                                    int iIntValue = numD.intValue();
                                    k52Var.q(iIntValue, iIntValue);
                                }
                            } else {
                                c72Var.a = null;
                                if (str2.length() > 0 && (numE = k52Var.e()) != null) {
                                    int iIntValue2 = numE.intValue();
                                    k52Var.q(iIntValue2, iIntValue2);
                                }
                            }
                        }
                        break;
                    case 3:
                        c72 c72Var2 = k52Var.e;
                        c72Var2.a = null;
                        xb xbVar3 = k52Var.g;
                        String str3 = xbVar3.g;
                        String str4 = xbVar3.g;
                        if (str3.length() > 0) {
                            if (k52Var.f()) {
                                c72Var2.a = null;
                                if (str4.length() > 0 && (numE2 = k52Var.e()) != null) {
                                    int iIntValue3 = numE2.intValue();
                                    k52Var.q(iIntValue3, iIntValue3);
                                }
                            } else {
                                c72Var2.a = null;
                                if (str4.length() > 0 && (numD2 = k52Var.d()) != null) {
                                    int iIntValue4 = numD2.intValue();
                                    k52Var.q(iIntValue4, iIntValue4);
                                }
                            }
                        }
                        break;
                    case 4:
                        k52Var.j();
                        break;
                    case 5:
                        k52Var.l();
                        break;
                    case 6:
                        k52Var.o();
                        break;
                    case 7:
                        k52Var.n();
                        break;
                    case EstadoUi.Error.$stable /* 8 */:
                        k52Var.e.a = null;
                        if (k52Var.g.g.length() > 0) {
                            if (k52Var.f()) {
                                k52Var.o();
                            } else {
                                k52Var.n();
                            }
                        }
                        break;
                    case 9:
                        k52Var.e.a = null;
                        if (k52Var.g.g.length() > 0) {
                            if (k52Var.f()) {
                                k52Var.n();
                            } else {
                                k52Var.o();
                            }
                        }
                        break;
                    case 10:
                        if (k52Var.g.g.length() > 0 && (w62Var = k52Var.c) != null) {
                            int iG = k52Var.g(w62Var, -1);
                            k52Var.q(iG, iG);
                        }
                        break;
                    case 11:
                        if (k52Var.g.g.length() > 0 && (w62Var2 = k52Var.c) != null) {
                            int iG2 = k52Var.g(w62Var2, 1);
                            k52Var.q(iG2, iG2);
                        }
                        break;
                    case 12:
                    case 48:
                        break;
                    case 13:
                        if (k52Var.g.g.length() > 0 && (x62Var = k52Var.i) != null) {
                            int iH = k52Var.h(x62Var, -1);
                            k52Var.q(iH, iH);
                        }
                        break;
                    case 14:
                        if (k52Var.g.g.length() > 0 && (x62Var2 = k52Var.i) != null) {
                            int iH2 = k52Var.h(x62Var2, 1);
                            k52Var.q(iH2, iH2);
                        }
                        break;
                    case ab1.f /* 15 */:
                        k52Var.e.a = null;
                        if (k52Var.g.g.length() > 0) {
                            k52Var.q(0, 0);
                        }
                        break;
                    case 16:
                        k52Var.e.a = null;
                        xb xbVar4 = k52Var.g;
                        if (xbVar4.g.length() > 0) {
                            int length = xbVar4.g.length();
                            k52Var.q(length, length);
                        }
                        break;
                    case 17:
                        h52Var.b.a(false);
                        break;
                    case 18:
                        h52Var.b.o();
                        break;
                    case 19:
                        h52Var.b.c();
                        break;
                    case 20:
                        List listA = k52Var.a(new xq1(b9));
                        if (listA != null) {
                            h52Var.a(listA);
                        }
                        break;
                    case 21:
                        List listA2 = k52Var.a(new xq1((byte) 13));
                        if (listA2 != null) {
                            h52Var.a(listA2);
                        }
                        break;
                    case 22:
                        List listA3 = k52Var.a(new xq1((byte) 14));
                        if (listA3 != null) {
                            h52Var.a(listA3);
                        }
                        break;
                    case 23:
                        List listA4 = k52Var.a(new xq1((byte) 15));
                        if (listA4 != null) {
                            h52Var.a(listA4);
                        }
                        break;
                    case 24:
                        List listA5 = k52Var.a(new xq1((byte) 16));
                        if (listA5 != null) {
                            h52Var.a(listA5);
                        }
                        break;
                    case 25:
                        List listA6 = k52Var.a(new xq1(b3));
                        if (listA6 != null) {
                            h52Var.a(listA6);
                        }
                        break;
                    case 26:
                        k52Var.e.a = null;
                        xb xbVar5 = k52Var.g;
                        if (xbVar5.g.length() > 0) {
                            k52Var.q(0, xbVar5.g.length());
                        }
                        break;
                    case 27:
                        k52Var.i();
                        k52Var.p();
                        break;
                    case 28:
                        k52Var.m();
                        k52Var.p();
                        break;
                    case 29:
                        if (k52Var.g.g.length() > 0 && (w62Var3 = k52Var.c) != null) {
                            int iG3 = k52Var.g(w62Var3, -1);
                            k52Var.q(iG3, iG3);
                        }
                        k52Var.p();
                        break;
                    case 30:
                        if (k52Var.g.g.length() > 0 && (w62Var4 = k52Var.c) != null) {
                            int iG4 = k52Var.g(w62Var4, 1);
                            k52Var.q(iG4, iG4);
                        }
                        k52Var.p();
                        break;
                    case 31:
                        if (k52Var.g.g.length() > 0 && (x62Var3 = k52Var.i) != null) {
                            int iH3 = k52Var.h(x62Var3, -1);
                            k52Var.q(iH3, iH3);
                        }
                        k52Var.p();
                        break;
                    case 32:
                        if (k52Var.g.g.length() > 0 && (x62Var4 = k52Var.i) != null) {
                            int iH4 = k52Var.h(x62Var4, 1);
                            k52Var.q(iH4, iH4);
                        }
                        k52Var.p();
                        break;
                    case 33:
                        k52Var.e.a = null;
                        if (k52Var.g.g.length() > 0) {
                            k52Var.q(0, 0);
                        }
                        k52Var.p();
                        break;
                    case 34:
                        k52Var.e.a = null;
                        xb xbVar6 = k52Var.g;
                        if (xbVar6.g.length() > 0) {
                            int length2 = xbVar6.g.length();
                            k52Var.q(length2, length2);
                        }
                        k52Var.p();
                        break;
                    case 35:
                        c72 c72Var3 = k52Var.e;
                        c72Var3.a = null;
                        xb xbVar7 = k52Var.g;
                        String str5 = xbVar7.g;
                        String str6 = xbVar7.g;
                        if (str5.length() > 0) {
                            if (k52Var.f()) {
                                c72Var3.a = null;
                                if (str6.length() > 0 && (numE3 = k52Var.e()) != null) {
                                    int iIntValue5 = numE3.intValue();
                                    k52Var.q(iIntValue5, iIntValue5);
                                }
                            } else {
                                c72Var3.a = null;
                                if (str6.length() > 0 && (numD3 = k52Var.d()) != null) {
                                    int iIntValue6 = numD3.intValue();
                                    k52Var.q(iIntValue6, iIntValue6);
                                }
                            }
                        }
                        k52Var.p();
                        break;
                    case 36:
                        c72 c72Var4 = k52Var.e;
                        c72Var4.a = null;
                        xb xbVar8 = k52Var.g;
                        String str7 = xbVar8.g;
                        String str8 = xbVar8.g;
                        if (str7.length() > 0) {
                            if (k52Var.f()) {
                                c72Var4.a = null;
                                if (str8.length() > 0 && (numD4 = k52Var.d()) != null) {
                                    int iIntValue7 = numD4.intValue();
                                    k52Var.q(iIntValue7, iIntValue7);
                                }
                            } else {
                                c72Var4.a = null;
                                if (str8.length() > 0 && (numE4 = k52Var.e()) != null) {
                                    int iIntValue8 = numE4.intValue();
                                    k52Var.q(iIntValue8, iIntValue8);
                                }
                            }
                        }
                        k52Var.p();
                        break;
                    case 37:
                        k52Var.j();
                        k52Var.p();
                        break;
                    case 38:
                        k52Var.l();
                        k52Var.p();
                        break;
                    case 39:
                        k52Var.o();
                        k52Var.p();
                        break;
                    case 40:
                        k52Var.n();
                        k52Var.p();
                        break;
                    case 41:
                        k52Var.e.a = null;
                        if (k52Var.g.g.length() > 0) {
                            if (k52Var.f()) {
                                k52Var.o();
                            } else {
                                k52Var.n();
                            }
                        }
                        k52Var.p();
                        break;
                    case 42:
                        k52Var.e.a = null;
                        if (k52Var.g.g.length() > 0) {
                            if (k52Var.f()) {
                                k52Var.n();
                            } else {
                                k52Var.o();
                            }
                        }
                        k52Var.p();
                        break;
                    case 43:
                        k52Var.e.a = null;
                        if (k52Var.g.g.length() > 0) {
                            long j12 = k52Var.f;
                            int i6 = d72.c;
                            int i7 = (int) (j12 & 4294967295L);
                            k52Var.q(i7, i7);
                        }
                        break;
                    case 44:
                        if (h52Var.e) {
                            ul1Var3.f = h52Var.a.x.g.r.y(h52Var.k);
                        } else {
                            h52Var.a(d91.C(new pp("\n", 1)));
                        }
                        break;
                    case 45:
                        if (h52Var.e) {
                            ul1Var3.f = false;
                        } else {
                            h52Var.a(d91.C(new pp("\t", 1)));
                        }
                        break;
                    case 46:
                        h52Var.h.a(i62.a(k52Var.h, k52Var.g, k52Var.f, 4));
                        lc2 lc2Var = h52Var.h;
                        c81 c81Var2 = lc2Var.a;
                        if (c81Var2 != null && (c81Var = (c81) c81Var2.g) != null) {
                            lc2Var.a = c81Var;
                            lc2Var.c -= ((i62) c81Var2.h).a.g.length();
                            lc2Var.b = new c81(lc2Var.b, (i62) c81Var2.h, b9);
                            i62Var2 = (i62) c81Var.h;
                        }
                        if (i62Var2 != null) {
                            h52Var.j.k(i62Var2);
                        }
                        break;
                    case 47:
                        lc2 lc2Var2 = h52Var.h;
                        c81 c81Var3 = lc2Var2.b;
                        if (c81Var3 != null) {
                            lc2Var2.b = (c81) c81Var3.g;
                            i62 i62Var4 = (i62) c81Var3.h;
                            lc2Var2.a = new c81(lc2Var2.a, i62Var4, b9);
                            lc2Var2.c = i62Var4.a.g.length() + lc2Var2.c;
                            i62Var = (i62) c81Var3.h;
                        }
                        if (i62Var != null) {
                            h52Var.j.k(i62Var);
                        }
                        break;
                    default:
                        dk.n();
                        return null;
                }
                return nc2Var;
            default:
                final a62 a62Var2 = (a62) obj4;
                rw rwVar = (rw) obj3;
                Context context2 = (Context) obj2;
                y32 y32Var = (y32) obj;
                q21 q21Var = y32Var.a;
                q21 q21Var2 = y32Var.a;
                m42 m42Var = m42.b;
                q21Var.a(m42Var);
                j42 j42Var = j42.Autofill;
                boolean z4 = (d72.c(a62Var2.l().b) || !a62Var2.h() || (a62Var2.f instanceof ud1) || a62Var2.h == null) ? false : true;
                byte b10 = 18;
                k9 k9Var = new k9(rwVar, new u52(a62Var2, gvVar, b7), b10);
                Resources resources = context2.getResources();
                byte b11 = 27;
                h hVar = new h(k9Var, gvVar, b11);
                if (z4) {
                    q21Var2.a(new i42(yi.N, resources.getString(R.string.cut), R.attr.actionModeCutDrawable, hVar));
                }
                j42 j42Var2 = j42.Autofill;
                boolean z5 = (d72.c(a62Var2.l().b) || (a62Var2.f instanceof ud1) || a62Var2.h == null) ? false : true;
                k9 k9Var2 = new k9(rwVar, new u52(a62Var2, gvVar, b5), b10);
                Resources resources2 = context2.getResources();
                h hVar2 = new h(k9Var2, gvVar, b11);
                if (z5) {
                    q21Var2.a(new i42(yi.O, resources2.getString(R.string.copy), R.attr.actionModeCopyDrawable, hVar2));
                }
                j42 j42Var3 = j42.Autofill;
                boolean z6 = a62Var2.h() && ((Boolean) a62Var2.x.getValue()).booleanValue() && a62Var2.h != null;
                k9 k9Var3 = new k9(rwVar, new u52(a62Var2, gvVar, b6), b10);
                Resources resources3 = context2.getResources();
                h hVar3 = new h(k9Var3, gvVar, b11);
                if (z6) {
                    q21Var2.a(new i42(yi.P, resources3.getString(R.string.paste), R.attr.actionModePasteDrawable, hVar3));
                }
                j42 j42Var4 = j42.Autofill;
                boolean z7 = d72.d(a62Var2.l().b) != a62Var2.l().a.g.length();
                final byte b12 = 0;
                zc0 zc0Var = new zc0() { // from class: f62
                    @Override // defpackage.zc0
                    public final Object a() {
                        byte b13 = b12;
                        nc2 nc2Var2 = nc2.a;
                        a62 a62Var3 = a62Var2;
                        switch (b13) {
                            case 0:
                                return Boolean.valueOf(!a62Var3.B);
                            case 1:
                                i62 i62VarB = a62.b(a62Var3.l().a, qa1.c(0, a62Var3.l().a.g.length()));
                                a62Var3.c.k(i62VarB);
                                long j13 = i62VarB.b;
                                a62Var3.w = new d72(j13);
                                a62Var3.u = i62.a(a62Var3.u, null, j13, 5);
                                a62Var3.e(true);
                                return nc2Var2;
                            default:
                                zc0 zc0Var2 = a62Var3.g;
                                if (zc0Var2 != null) {
                                    zc0Var2.a();
                                }
                                return nc2Var2;
                        }
                    }
                };
                final byte b13 = 1;
                zc0 zc0Var2 = new zc0() { // from class: f62
                    @Override // defpackage.zc0
                    public final Object a() {
                        byte b14 = b13;
                        nc2 nc2Var2 = nc2.a;
                        a62 a62Var3 = a62Var2;
                        switch (b14) {
                            case 0:
                                return Boolean.valueOf(!a62Var3.B);
                            case 1:
                                i62 i62VarB = a62.b(a62Var3.l().a, qa1.c(0, a62Var3.l().a.g.length()));
                                a62Var3.c.k(i62VarB);
                                long j13 = i62VarB.b;
                                a62Var3.w = new d72(j13);
                                a62Var3.u = i62.a(a62Var3.u, null, j13, 5);
                                a62Var3.e(true);
                                return nc2Var2;
                            default:
                                zc0 zc0Var3 = a62Var3.g;
                                if (zc0Var3 != null) {
                                    zc0Var3.a();
                                }
                                return nc2Var2;
                        }
                    }
                };
                Resources resources4 = context2.getResources();
                h hVar4 = new h(zc0Var2, zc0Var, b11);
                if (z7) {
                    q21Var2.a(new i42(yi.Q, resources4.getString(R.string.selectAll), R.attr.actionModeSelectAllDrawable, hVar4));
                }
                j42 j42Var5 = j42.Autofill;
                boolean z8 = a62Var2.h() && d72.c(a62Var2.l().b);
                zc0 zc0Var3 = new zc0() { // from class: f62
                    @Override // defpackage.zc0
                    public final Object a() {
                        byte b14 = b5;
                        nc2 nc2Var2 = nc2.a;
                        a62 a62Var3 = a62Var2;
                        switch (b14) {
                            case 0:
                                return Boolean.valueOf(!a62Var3.B);
                            case 1:
                                i62 i62VarB = a62.b(a62Var3.l().a, qa1.c(0, a62Var3.l().a.g.length()));
                                a62Var3.c.k(i62VarB);
                                long j13 = i62VarB.b;
                                a62Var3.w = new d72(j13);
                                a62Var3.u = i62.a(a62Var3.u, null, j13, 5);
                                a62Var3.e(true);
                                return nc2Var2;
                            default:
                                zc0 zc0Var4 = a62Var3.g;
                                if (zc0Var4 != null) {
                                    zc0Var4.a();
                                }
                                return nc2Var2;
                        }
                    }
                };
                Resources resources5 = context2.getResources();
                h hVar5 = new h(zc0Var3, gvVar, b11);
                if (z8) {
                    q21Var2.a(new i42(j42Var5.f, resources5.getString(j42Var5.g), j42Var5.h, hVar5));
                }
                q21Var2.a(m42Var);
                return nc2Var;
        }
    }

    public /* synthetic */ ia(d31 d31Var, ArrayList arrayList, List list, boolean z) {
        this.f = (byte) 6;
        this.g = d31Var;
        this.h = arrayList;
        this.i = list;
    }

    public /* synthetic */ ia(Object obj, Object obj2, Object obj3, byte b) {
        this.f = b;
        this.g = obj;
        this.h = obj2;
        this.i = obj3;
    }
}
