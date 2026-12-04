package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class na {
    public static final /* synthetic */ int a = 0;

    static {
        Map map = xf2.a;
        Float.floatToRawIntBits(1.0f);
        Float.floatToRawIntBits(1.0f);
        Float.floatToRawIntBits(1.0f);
        Float.floatToRawIntBits(1.0f);
    }

    public static final wz1 a(Object obj, va2 va2Var, mb mbVar, String str, he0 he0Var, int i) {
        Object objL = he0Var.L();
        Object obj2 = fs.a;
        if (objL == obj2) {
            objL = u71.m(null);
            he0Var.g0(objL);
        }
        d31 d31Var = (d31) objL;
        Object objL2 = he0Var.L();
        if (objL2 == obj2) {
            objL2 = new la(obj, va2Var, null);
            he0Var.g0(objL2);
        }
        la laVar = (la) objL2;
        d31 d31VarQ = u71.q(null, he0Var);
        d31 d31VarQ2 = u71.q(mbVar, he0Var);
        Object objL3 = he0Var.L();
        if (objL3 == obj2) {
            objL3 = p5.a(-1, 6, null);
            he0Var.g0(objL3);
        }
        um umVar = (um) objL3;
        boolean zH = he0Var.h(umVar) | he0Var.h(obj);
        Object objL4 = he0Var.L();
        if (zH || objL4 == obj2) {
            objL4 = new k9((Object) umVar, obj, (byte) 1);
            he0Var.g0(objL4);
        }
        qk.j((zc0) objL4, he0Var);
        boolean zH2 = he0Var.h(umVar) | he0Var.h(laVar) | he0Var.f(d31VarQ2) | he0Var.f(d31VarQ);
        Object objL5 = he0Var.L();
        if (zH2 || objL5 == obj2) {
            Object maVar = new ma(umVar, laVar, d31VarQ2, d31VarQ, null);
            he0Var.g0(maVar);
            objL5 = maVar;
        }
        qk.e((od0) objL5, he0Var, umVar);
        wz1 wz1Var = (wz1) d31Var.getValue();
        return wz1Var == null ? laVar.c : wz1Var;
    }
}
