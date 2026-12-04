package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class n52 implements PointerInputEventHandler {
    public final /* synthetic */ rw a;
    public final /* synthetic */ d31 b;
    public final /* synthetic */ f21 c;
    public final /* synthetic */ d31 d;

    public n52(rw rwVar, d31 d31Var, f21 f21Var, d31 d31Var2) {
        this.a = rwVar;
        this.b = d31Var;
        this.c = f21Var;
        this.d = d31Var2;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(jh1 jh1Var, gv gvVar) {
        m52 m52Var = new m52(this.a, this.b, this.c, null);
        u9 u9Var = new u9(this.d, (byte) 8);
        o30 o30Var = m32.a;
        Object objR = p5.r(new l7(jh1Var, m52Var, u9Var, new wi1(jh1Var), (gv) null), gvVar);
        nc2 nc2Var = nc2.a;
        sw swVar = sw.f;
        if (objR != swVar) {
            objR = nc2Var;
        }
        return objR == swVar ? objR : nc2Var;
    }
}
