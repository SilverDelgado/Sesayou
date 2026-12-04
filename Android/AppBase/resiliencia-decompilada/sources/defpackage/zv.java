package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class zv implements PointerInputEventHandler {
    public final /* synthetic */ v42 a;
    public final /* synthetic */ a62 b;

    public zv(v42 v42Var, a62 a62Var) {
        this.a = v42Var;
        this.b = a62Var;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(jh1 jh1Var, gv gvVar) {
        Object objR = p5.r(new yv(jh1Var, this.a, this.b, null), gvVar);
        return objR == sw.f ? objR : nc2.a;
    }
}
