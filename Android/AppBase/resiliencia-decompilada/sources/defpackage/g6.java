package defpackage;

import android.view.ActionMode;
import android.view.Window;
import es.uma.seguridad.appbase.R;
import es.uma.seguridad.appbase.modelo.EstadoUi;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class g6 implements q10 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ g6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // defpackage.q10
    public final void a() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                b10 b10Var = (b10) obj;
                b10Var.dismiss();
                b10Var.m.f();
                break;
            case 1:
                di1 di1Var = (di1) obj;
                di1Var.f();
                di1Var.setTag(R.id.view_tree_lifecycle_owner, null);
                di1Var.u.removeViewImmediate(di1Var);
                break;
            case 2:
                q9 q9Var = (q9) obj;
                ry1 ry1Var = q9Var.e;
                r81 r81Var = ry1Var.h;
                if (r81Var != null) {
                    r81Var.a();
                }
                ry1Var.a();
                ActionMode actionMode = q9Var.h;
                if (actionMode != null) {
                    actionMode.finish();
                }
                q9Var.h = null;
                break;
            case 3:
                ch chVar = (ch) ((dh) obj).c.getValue();
                if (chVar != null) {
                    chVar.close();
                }
                break;
            case 4:
                ((u10) obj).g.a();
                break;
            case 5:
                ((a62) obj).m();
                break;
            case 6:
                ((fs0) obj).d = null;
                break;
            case 7:
                qs0 qs0Var = (qs0) obj;
                gq0 gq0Var = qs0Var.c;
                if (gq0Var != null) {
                    gq0Var.a = false;
                }
                qs0Var.c = null;
                break;
            case EstadoUi.Error.$stable /* 8 */:
                ((ls0) obj).f = true;
                break;
            case 9:
                ((v41) obj).e();
                break;
            default:
                Window window = (Window) obj;
                if (window != null) {
                    window.clearFlags(8192);
                }
                break;
        }
    }
}
