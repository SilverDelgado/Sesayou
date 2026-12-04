package defpackage;

import android.view.autofill.AutofillManager;
import android.view.autofill.AutofillValue;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class wu1 {
    public final dr0 a;
    public final v50 b;
    public final vl0 c;
    public final q21 d = new q21(2);

    public wu1(dr0 dr0Var, v50 v50Var, d21 d21Var) {
        this.a = dr0Var;
        this.b = v50Var;
        this.c = d21Var;
    }

    public final tu1 a() {
        return new tu1(this.b, false, this.a, new pu1());
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0036  */
    /* JADX WARN: Code duplicated, block: B:20:0x004b  */
    public final void b(dr0 dr0Var, pu1 pu1Var) {
        String str;
        String strV;
        l82 l82Var;
        l82 l82Var2;
        w6 w6Var;
        w6 w6Var2;
        q21 q21Var = this.d;
        Object[] objArr = q21Var.a;
        int i = q21Var.b;
        for (int i2 = 0; i2 < i; i2++) {
            d4 d4Var = (d4) objArr[i2];
            p1 p1Var = d4Var.f;
            AutofillManager autofillManager = (AutofillManager) p1Var.g;
            b5 b5Var = d4Var.h;
            pu1 pu1VarW = dr0Var.w();
            int i3 = dr0Var.g;
            if (pu1Var != null) {
                Object objG = pu1Var.f.g(xu1.F);
                if (objG == null) {
                    objG = null;
                }
                xb xbVar = (xb) objG;
                if (xbVar != null) {
                    str = xbVar.g;
                } else {
                    str = null;
                }
            } else {
                str = null;
            }
            if (pu1VarW != null) {
                Object objG2 = pu1VarW.f.g(xu1.F);
                if (objG2 == null) {
                    objG2 = null;
                }
                xb xbVar2 = (xb) objG2;
                if (xbVar2 != null) {
                    strV = xbVar2.g;
                } else {
                    strV = null;
                }
            } else {
                strV = null;
            }
            if (str != strV) {
                if (str == null) {
                    p1Var.u(b5Var, i3, true);
                } else if (strV == null) {
                    p1Var.u(b5Var, i3, false);
                } else if (sm.d((y5) ra1.g(pu1VarW, xu1.s), o3.D)) {
                    if (strV.length() >= 5000) {
                        strV = (Character.isHighSurrogate(strV.charAt(4999)) && Character.isLowSurrogate(strV.charAt(5000))) ? p02.V(strV, 4999) : p02.V(strV, 5000);
                    }
                    autofillManager.notifyValueChanged(b5Var, i3, AutofillValue.forText(strV));
                }
            }
            if (pu1Var != null) {
                Object objG3 = pu1Var.f.g(xu1.K);
                if (objG3 == null) {
                    objG3 = null;
                }
                l82Var = (l82) objG3;
            } else {
                l82Var = null;
            }
            if (pu1VarW != null) {
                Object objG4 = pu1VarW.f.g(xu1.K);
                if (objG4 == null) {
                    objG4 = null;
                }
                l82Var2 = (l82) objG4;
            } else {
                l82Var2 = null;
            }
            if (l82Var != l82Var2) {
                if (l82Var == null) {
                    p1Var.u(b5Var, i3, true);
                } else if (l82Var2 == null) {
                    p1Var.u(b5Var, i3, false);
                } else if (sm.d((y5) ra1.g(pu1VarW, xu1.s), o3.E)) {
                    int iOrdinal = l82Var2.ordinal();
                    Boolean bool = iOrdinal != 0 ? iOrdinal != 1 ? null : Boolean.FALSE : Boolean.TRUE;
                    if (bool != null) {
                        autofillManager.notifyValueChanged(b5Var, i3, AutofillValue.forToggle(bool.booleanValue()));
                    }
                }
            }
            if (pu1Var != null) {
                Object objG5 = pu1Var.f.g(xu1.t);
                if (objG5 == null) {
                    objG5 = null;
                }
                w6Var = (w6) objG5;
            } else {
                w6Var = null;
            }
            if (pu1VarW != null) {
                Object objG6 = pu1VarW.f.g(xu1.t);
                if (objG6 == null) {
                    objG6 = null;
                }
                w6Var2 = (w6) objG6;
            } else {
                w6Var2 = null;
            }
            if (!sm.d(w6Var, w6Var2)) {
                if (w6Var == null) {
                    p1Var.u(b5Var, i3, true);
                } else if (w6Var2 == null) {
                    p1Var.u(b5Var, i3, false);
                } else {
                    autofillManager.notifyValueChanged(b5Var, i3, w6Var2.a);
                }
            }
            boolean z = pu1Var != null && pu1Var.f.b(xu1.r);
            boolean z2 = pu1VarW != null && pu1VarW.f.b(xu1.r);
            if (z != z2) {
                e21 e21Var = d4Var.m;
                if (z2) {
                    e21Var.a(i3);
                } else {
                    e21Var.e(i3);
                }
            }
        }
    }
}
