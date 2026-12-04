package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.inputmethod.BaseInputConnection;
import android.view.inputmethod.InputMethodManager;
import es.uma.seguridad.appbase.datos.BaseDatos_Impl;
import es.uma.seguridad.appbase.modelo.EstadoUi;
import java.util.Arrays;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class v8 implements zc0 {
    public final /* synthetic */ byte f;
    public final /* synthetic */ Object g;

    public /* synthetic */ v8(ak akVar, long j) {
        this.f = (byte) 2;
        this.g = akVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.zc0
    public final Object a() {
        byte b = this.f;
        nc2 nc2Var = nc2.a;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object obj = this.g;
        switch (b) {
            case 0:
                d91.B((w8) obj);
                return nc2Var;
            case 1:
                return ((b42) obj).n0();
            case 2:
                return ((bk) ((ak) obj)).c;
            case 3:
                Object[] objArr3 = (Object[]) obj;
                objArr3.getClass();
                return new z(objArr3);
            case 4:
                return new w40((BaseDatos_Impl) obj);
            case 5:
                return (rl1) obj;
            case 6:
                return ((sk0) obj).d(":memory:");
            case 7:
                return ((bu0) obj).d();
            case EstadoUi.Error.$stable /* 8 */:
                return new r52((ua1) obj, 0.0f);
            case 9:
                ((ch) obj).close();
                return nc2Var;
            case 10:
                vc0 vc0Var = (vc0) obj;
                Context context = vc0Var.f;
                String str = vc0Var.g;
                p1 p1Var = new p1((byte) 17, (boolean) (objArr == true ? 1 : 0));
                p1Var.g = null;
                uc0 uc0Var = new uc0(context, str, p1Var, vc0Var.h);
                uc0Var.setWriteAheadLoggingEnabled(vc0Var.j);
                return uc0Var;
            case 11:
                return Float.valueOf(dw1.n(((rw) obj).k()));
            case 12:
                Object systemService = ((View) ((sk0) obj).g).getContext().getSystemService("input_method");
                systemService.getClass();
                return (InputMethodManager) systemService;
            case 13:
                BaseDatos_Impl baseDatos_Impl = ((dn0) obj).a;
                return Boolean.valueOf(!baseDatos_Impl.g() || baseDatos_Impl.i());
            case 14:
                return Integer.valueOf(((mt0) obj).g().n);
            case ab1.f /* 15 */:
                return new BaseInputConnection(((cu0) obj).a, false);
            case 16:
                Object objG = ((ik) obj).g();
                return (f11) (objG instanceof an ? null : objG);
            case 17:
                w31 w31Var = (w31) obj;
                if (!w31Var.n) {
                    dk.t("You cannot access the NavBackStackEntry's SavedStateHandle until it is added to the NavController's back stack (i.e., the Lifecycle of the NavBackStackEntry reaches the CREATED state).");
                    return null;
                }
                if (w31Var.p.h == iu0.f) {
                    dk.t("You cannot access the NavBackStackEntry's SavedStateHandle after the NavBackStackEntry is destroyed.");
                    return null;
                }
                if2 if2Var = (if2) w31Var.q.getValue();
                yw ywVarI = t61.i(w31Var);
                if2Var.getClass();
                ywVarI.getClass();
                a4 a4Var = new a4(w31Var.f(), if2Var, ywVarI);
                tn tnVarA = bm1.a(oq1.class);
                String strB = tnVarA.b();
                if (strB != null) {
                    return ((oq1) a4Var.w(tnVarA, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strB))).b;
                }
                dk.i("Local and anonymous classes can not be ViewModels");
                return null;
            case 18:
                return new i41((String) obj);
            case 19:
                return tx.R((Context) obj);
            case 20:
                bg2 bg2Var = (bg2) obj;
                bg2Var.getClass();
                wi2.v(to1.B(bg2Var), null, new yf2(bg2Var, null), 3);
                return nc2Var;
            case 21:
                return new s81((u81) obj);
            case 22:
                return new h20(p5.K(24.0f, 16.0f, ((g52) obj).a()));
            case 23:
                td1 td1Var = (td1) obj;
                return td1Var.f.d(td1Var.g);
            case 24:
                oh1 oh1Var = (oh1) obj;
                return new wu(rc1.d("kotlinx.serialization.Polymorphic", nh1.b, new SerialDescriptor[0], new q(oh1Var, (byte) 21)), oh1Var.a);
            case 25:
                xp1 xp1Var = (xp1) obj;
                rq1 rq1Var = xp1Var.f;
                Object obj2 = xp1Var.i;
                if (obj2 != null) {
                    return rq1Var.h(xp1Var, obj2);
                }
                dk.i("Value should be initialized");
                return null;
            case 26:
                c81 c81Var = ((dq1) obj).h;
                if (c81Var == null) {
                    return null;
                }
                Bundle bundleM = p5.m((ic1[]) Arrays.copyOf(new ic1[0], 0));
                c81Var.q(bundleM);
                if (bundleM.isEmpty()) {
                    return null;
                }
                return bundleM;
            case 27:
                return vy0.A((lf2) obj);
            case 28:
                nq1 nq1Var = (nq1) obj;
                nq1Var.g().a(new ql1(nq1Var, objArr2 == true ? 1 : 0));
                return nc2Var;
            default:
                as1 as1Var = (as1) obj;
                u6 u6Var = (u6) wa2.i(as1Var, nb1.a);
                as1Var.E = u6Var;
                as1Var.F = u6Var != null ? new t6(u6Var.a, u6Var.b, u6Var.c, u6Var.d) : null;
                return nc2Var;
        }
    }

    public /* synthetic */ v8(Object obj, byte b) {
        this.f = b;
        this.g = obj;
    }
}
