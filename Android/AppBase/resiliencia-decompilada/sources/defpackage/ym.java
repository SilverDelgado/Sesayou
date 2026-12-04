package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class ym implements r80 {
    public final iw f;
    public final int g;
    public final gk h;
    public final r80 i;
    public final pd0 j;

    public ym(pd0 pd0Var, r80 r80Var, iw iwVar, int i, gk gkVar) {
        this.f = iwVar;
        this.g = i;
        this.h = gkVar;
        this.i = r80Var;
        this.j = pd0Var;
    }

    public final Object a(s80 s80Var, hv hvVar) {
        Object objR = p5.r(new vm(this, s80Var, null), hvVar);
        return objR == sw.f ? objR : nc2.a;
    }

    public final String b() {
        ArrayList arrayList = new ArrayList(4);
        r50 r50Var = r50.f;
        iw iwVar = this.f;
        if (iwVar != r50Var) {
            arrayList.add("context=" + iwVar);
        }
        int i = this.g;
        if (i != -3) {
            arrayList.add("capacity=" + i);
        }
        gk gkVar = gk.f;
        gk gkVar2 = this.h;
        if (gkVar2 != gkVar) {
            arrayList.add("onBufferOverflow=" + gkVar2);
        }
        return getClass().getSimpleName() + '[' + oo.l0(arrayList, ", ", null, null, null, 62) + ']';
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0072  */
    /* JADX WARN: Code duplicated, block: B:27:0x007f  */
    /* JADX WARN: Code duplicated, block: B:29:0x0082 A[RETURN] */
    @Override // defpackage.r80
    public final Object c(s80 s80Var, gv gvVar) {
        Object objR;
        int i = this.g;
        gv gvVar2 = null;
        sw swVar = sw.f;
        nc2 nc2Var = nc2.a;
        if (i == -3) {
            iw iwVarF = gvVar.f();
            Boolean bool = Boolean.FALSE;
            re reVar = new re((byte) 8);
            iw iwVar = this.f;
            iw iwVarQ = !((Boolean) iwVar.y(reVar, bool)).booleanValue() ? iwVarF.q(iwVar) : to1.y(iwVarF, iwVar, false);
            if (sm.d(iwVarQ, iwVarF)) {
                Object objA = a(s80Var, (hv) gvVar);
                if (objA == swVar) {
                    return objA;
                }
            } else {
                o3 o3Var = o3.F;
                if (sm.d(iwVarQ.u(o3Var), iwVarF.u(o3Var))) {
                    iw iwVarF2 = gvVar.f();
                    if (!(s80Var instanceof mv1) && !(s80Var instanceof b71)) {
                        s80Var = new gb(s80Var, iwVarF2);
                    }
                    Object objH = wi2.H(iwVarQ, s80Var, sm.K(iwVarQ), new i(this, gvVar2, (byte) 7), gvVar);
                    if (objH == swVar) {
                        return objH;
                    }
                } else {
                    objR = p5.r(new k(s80Var, this, gvVar2, (byte) 3), gvVar);
                    if (objR != swVar) {
                        objR = nc2Var;
                    }
                    if (objR == swVar) {
                        return objR;
                    }
                }
            }
        } else {
            objR = p5.r(new k(s80Var, this, gvVar2, (byte) 3), gvVar);
            if (objR != swVar) {
                objR = nc2Var;
            }
            if (objR == swVar) {
                return objR;
            }
        }
        return nc2Var;
    }

    public final String toString() {
        return this.i + " -> " + b();
    }
}
