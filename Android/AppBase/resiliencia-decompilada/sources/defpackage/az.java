package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class az {
    public static final az a = new az();

    public final void a(cx1 cx1Var, he0 he0Var, int i) {
        he0 he0Var2 = he0Var;
        float f = cx1Var.f;
        he0Var2.X(2137486921);
        int i2 = i | (he0Var2.f(cx1Var) ? 4 : 2);
        if (he0Var2.O(i2 & 1, (i2 & 3) != 2)) {
            v82 v82Var = cx1Var.h;
            if (Float.isNaN(f) || (Float.floatToRawIntBits(f) & Integer.MAX_VALUE) >= 2139095040) {
                dk.i("The expandedHeight is expected to be specified and finite");
                return;
            }
            boolean zF = he0Var2.f(v82Var) | he0Var2.f(null);
            Object objL = he0Var2.L();
            wg wgVar = fs.a;
            if (zF || objL == wgVar) {
                objL = jy1.b(new zy(cx1Var, (byte) 0));
                he0Var2.g0(objL);
            }
            wz1 wz1VarA = fx1.a(((vo) ((wz1) objL).getValue()).a, d91.W(d11.g, he0Var2), he0Var2);
            uq uqVarR = tm0.R(-1658896622, new nm(cx1Var, (byte) 2), he0Var2);
            he0Var2.W(690108113);
            he0Var2.p(false);
            p01 p01VarC = cx1Var.a.c(m01.a);
            boolean zF2 = he0Var2.f(wz1VarA);
            Object objL2 = he0Var2.L();
            if (zF2 || objL2 == wgVar) {
                objL2 = new q(wz1VarA, (byte) 8);
                he0Var2.g0(objL2);
            }
            p01 p01VarL = yi.l(p01VarC, (kd0) objL2);
            Object objL3 = he0Var2.L();
            if (objL3 == wgVar) {
                objL3 = new q2((byte) 16);
                he0Var2.g0(objL3);
            }
            p01 p01VarA = qu1.a(p01VarL, (kd0) objL3);
            Object objL4 = he0Var2.L();
            if (objL4 == wgVar) {
                objL4 = yy.b;
                he0Var2.g0(objL4);
            }
            p01 p01VarA2 = o22.a(p01VarA, nc2.a, (PointerInputEventHandler) objL4);
            cz0 cz0VarC = gj.c(o3.g, false);
            int iO = sm.o(he0Var2);
            xe1 xe1VarL = he0Var2.l();
            p01 p01VarI = to1.I(he0Var2, p01VarA2);
            zr.d.getClass();
            ws wsVar = yr.b;
            he0Var2.Z();
            if (he0Var2.S) {
                he0Var2.k(wsVar);
            } else {
                he0Var2.j0();
            }
            dw1.z(yr.e, he0Var2, cz0VarC);
            dw1.z(yr.d, he0Var2, xe1VarL);
            ua uaVar = yr.f;
            if (he0Var2.S || !sm.d(he0Var2.L(), Integer.valueOf(iO))) {
                hz1.s(iO, he0Var2, iO, uaVar);
            }
            dw1.z(yr.c, he0Var2, p01VarI);
            p01 p01VarM = tm0.m(p5.b0(cx1Var.g));
            k40 k40Var = mc.a;
            boolean z = (i2 & 14) == 4;
            Object objL5 = he0Var2.L();
            if (z || objL5 == wgVar) {
                objL5 = new xy();
                he0Var2.g0(objL5);
            }
            l80 l80Var = (l80) objL5;
            long j = v82Var.c;
            long j2 = v82Var.d;
            long j3 = v82Var.e;
            long j4 = v82Var.f;
            k72 k72Var = cx1Var.b;
            k72 k72Var2 = cx1Var.c;
            od0 od0Var = cx1Var.d;
            float f2 = cx1Var.f;
            Object objL6 = he0Var2.L();
            if (objL6 == wgVar) {
                objL6 = new z2((byte) 8);
                he0Var2.g0(objL6);
            }
            mc.c(p01VarM, l80Var, j, j2, j4, j3, k72Var, k72Var2, (zc0) objL6, od0Var, uqVarR, f2, he0Var, 0);
            he0Var2 = he0Var;
            he0Var2.p(true);
        } else {
            he0Var2.R();
        }
        el1 el1VarR = he0Var2.r();
        if (el1VarR != null) {
            el1VarR.d = new jm((byte) 2, i, this, cx1Var);
        }
    }
}
