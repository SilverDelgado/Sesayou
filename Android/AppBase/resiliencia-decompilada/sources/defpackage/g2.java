package defpackage;

import android.content.Context;
import android.view.View;
import es.uma.seguridad.appbase.R;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class g2 extends wz0 {
    public final /* synthetic */ byte l = 0;
    public final /* synthetic */ k2 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g2(k2 k2Var, Context context, f12 f12Var, View view) {
        super(context, f12Var, view, false, R.attr.actionOverflowMenuStyle, 0);
        this.m = k2Var;
        if ((f12Var.A.x & 32) != 32) {
            View view2 = k2Var.n;
            this.e = view2 == null ? (View) k2Var.m : view2;
        }
        p1 p1Var = k2Var.B;
        this.h = p1Var;
        uz0 uz0Var = this.i;
        if (uz0Var != null) {
            uz0Var.e(p1Var);
        }
    }

    @Override // defpackage.wz0
    public final void c() {
        byte b = this.l;
        k2 k2Var = this.m;
        switch (b) {
            case 0:
                k2Var.y = null;
                super.c();
                break;
            default:
                mz0 mz0Var = k2Var.h;
                if (mz0Var != null) {
                    mz0Var.c(true);
                }
                k2Var.x = null;
                super.c();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g2(k2 k2Var, Context context, mz0 mz0Var, View view) {
        super(context, mz0Var, view, true, R.attr.actionOverflowMenuStyle, 0);
        this.m = k2Var;
        this.f = 8388613;
        p1 p1Var = k2Var.B;
        this.h = p1Var;
        uz0 uz0Var = this.i;
        if (uz0Var != null) {
            uz0Var.e(p1Var);
        }
    }
}
