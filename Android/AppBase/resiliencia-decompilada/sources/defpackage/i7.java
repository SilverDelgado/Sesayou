package defpackage;

import android.os.Build;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class i7 implements s80 {
    public final /* synthetic */ byte f;
    public final /* synthetic */ Object g;

    public /* synthetic */ i7(Object obj, byte b) {
        this.f = b;
        this.g = obj;
    }

    @Override // defpackage.s80
    public final Object n(Object obj, gv gvVar) {
        byte b = this.f;
        nc2 nc2Var = nc2.a;
        Object obj2 = this.g;
        switch (b) {
            case 0:
                sk0 sk0Var = (sk0) obj2;
                if (Build.VERSION.SDK_INT >= 34) {
                    sk0Var.D().startStylusHandwriting((View) sk0Var.g);
                }
                break;
            case 1:
                im0 im0Var = (im0) obj;
                py1 py1Var = (py1) obj2;
                if (im0Var instanceof xg0) {
                    py1Var.add(im0Var);
                } else if (im0Var instanceof yg0) {
                    py1Var.remove(((yg0) im0Var).a);
                } else if (im0Var instanceof e90) {
                    py1Var.add(im0Var);
                } else if (im0Var instanceof f90) {
                    py1Var.remove(((f90) im0Var).a);
                } else if (im0Var instanceof yi1) {
                    py1Var.add(im0Var);
                } else if (im0Var instanceof zi1) {
                    py1Var.remove(((zi1) im0Var).a);
                } else if (im0Var instanceof xi1) {
                    py1Var.remove(((xi1) im0Var).a);
                }
                break;
            default:
                ((x01) obj2).h.h(((Number) obj).floatValue());
                break;
        }
        return nc2Var;
    }
}
