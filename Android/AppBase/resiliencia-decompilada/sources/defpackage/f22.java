package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class f22 implements od0 {
    public final /* synthetic */ p01 f;
    public final /* synthetic */ jw1 g;
    public final /* synthetic */ long h;
    public final /* synthetic */ float i;
    public final /* synthetic */ xi j;
    public final /* synthetic */ float k;
    public final /* synthetic */ uq l;

    public f22(p01 p01Var, jw1 jw1Var, long j, float f, xi xiVar, float f2, uq uqVar) {
        this.f = p01Var;
        this.g = jw1Var;
        this.h = j;
        this.i = f;
        this.j = xiVar;
        this.k = f2;
        this.l = uqVar;
    }

    @Override // defpackage.od0
    public final Object g(Object obj, Object obj2) {
        he0 he0Var = (he0) obj;
        int iIntValue = ((Number) obj2).intValue();
        boolean zO = he0Var.O(iIntValue & 1, (iIntValue & 3) != 2);
        nc2 nc2Var = nc2.a;
        if (!zO) {
            he0Var.R();
            return nc2Var;
        }
        p01 p01VarB = h22.b(this.f, this.g, h22.c(this.h, this.i, he0Var), this.j, ((yz) he0Var.j(xs.h)).y(this.k));
        Object objL = he0Var.L();
        wg wgVar = fs.a;
        if (objL == wgVar) {
            objL = new xq1((byte) 10);
            he0Var.g0(objL);
        }
        AtomicInteger atomicInteger = qu1.a;
        p01 p01VarC = p01VarB.c(new me((kd0) objL, false));
        Object objL2 = he0Var.L();
        if (objL2 == wgVar) {
            objL2 = yy.c;
            he0Var.g0(objL2);
        }
        p01 p01VarA = o22.a(p01VarC, nc2Var, (PointerInputEventHandler) objL2);
        cz0 cz0VarC = gj.c(o3.g, true);
        int iO = sm.o(he0Var);
        xe1 xe1VarL = he0Var.l();
        p01 p01VarI = to1.I(he0Var, p01VarA);
        zr.d.getClass();
        ws wsVar = yr.b;
        he0Var.Z();
        if (he0Var.S) {
            he0Var.k(wsVar);
        } else {
            he0Var.j0();
        }
        dw1.z(yr.e, he0Var, cz0VarC);
        dw1.z(yr.d, he0Var, xe1VarL);
        ua uaVar = yr.f;
        if (he0Var.S || !sm.d(he0Var.L(), Integer.valueOf(iO))) {
            hz1.s(iO, he0Var, iO, uaVar);
        }
        dw1.z(yr.c, he0Var, p01VarI);
        this.l.g(he0Var, 0);
        he0Var.p(true);
        return nc2Var;
    }
}
