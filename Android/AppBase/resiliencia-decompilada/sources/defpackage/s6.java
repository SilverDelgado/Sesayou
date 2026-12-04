package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class s6 implements PointerInputEventHandler {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ s6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(jh1 jh1Var, gv gvVar) {
        byte b = this.a;
        gv gvVar2 = null;
        Object obj = this.b;
        sw swVar = sw.f;
        nc2 nc2Var = nc2.a;
        switch (b) {
            case 0:
                Object objD = vy0.d(jh1Var, new r6((t6) obj, gvVar2, (byte) 0), gvVar);
                return objD == swVar ? objD : nc2Var;
            case 1:
                a62 a62Var = (a62) obj;
                dx1 dx1Var = a62Var.A;
                y52 y52Var = a62Var.z;
                t22 t22Var = (t22) jh1Var;
                t22Var.getClass();
                Object objD2 = vy0.d(jh1Var, new du1(new e7(to1.Q(t22Var).E), dx1Var, y52Var, null), gvVar);
                if (objD2 != swVar) {
                    objD2 = nc2Var;
                }
                return objD2 == swVar ? objD2 : nc2Var;
            case 2:
                Object objE0 = ((t22) jh1Var).E0(new iu1(null, (kd0) obj), gvVar);
                return objE0 == swVar ? objE0 : nc2Var;
            case 3:
                Object objD3 = vy0.d(jh1Var, new du1((a12) obj, null), gvVar);
                return objD3 == swVar ? objD3 : nc2Var;
            case 4:
                Object objD4 = vy0.d(jh1Var, new r6(new j(1, (f42) obj, f42.class, "tryShowContextMenu", "tryShowContextMenu-k-4lQ0M(J)V", 0, (byte) 3), gvVar2, (byte) 1), gvVar);
                if (objD4 != swVar) {
                    objD4 = nc2Var;
                }
                return objD4 == swVar ? objD4 : nc2Var;
            default:
                Object objR = p5.r(new t00(jh1Var, (v42) obj, null), gvVar);
                if (objR != swVar) {
                    objR = nc2Var;
                }
                return objR == swVar ? objR : nc2Var;
        }
    }
}
