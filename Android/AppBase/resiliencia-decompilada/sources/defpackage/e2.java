package defpackage;

import android.view.View;
import androidx.appcompat.view.menu.ActionMenuItemView;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class e2 extends ib0 {
    public final /* synthetic */ byte o = 0;
    public final /* synthetic */ View p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e2(ActionMenuItemView actionMenuItemView) {
        super(actionMenuItemView);
        this.p = actionMenuItemView;
    }

    @Override // defpackage.ib0
    public final zw1 b() {
        g2 g2Var;
        byte b = this.o;
        View view = this.p;
        switch (b) {
            case 0:
                f2 f2Var = ((ActionMenuItemView) view).o;
                if (f2Var == null || (g2Var = ((h2) f2Var).a.y) == null) {
                    return null;
                }
                return g2Var.a();
            default:
                g2 g2Var2 = ((j2) view).h.x;
                if (g2Var2 == null) {
                    return null;
                }
                return g2Var2.a();
        }
    }

    @Override // defpackage.ib0
    public final boolean c() {
        zw1 zw1VarB;
        byte b = this.o;
        View view = this.p;
        switch (b) {
            case 0:
                ActionMenuItemView actionMenuItemView = (ActionMenuItemView) view;
                lz0 lz0Var = actionMenuItemView.m;
                return lz0Var != null && lz0Var.a(actionMenuItemView.j) && (zw1VarB = b()) != null && zw1VarB.a();
            default:
                ((j2) view).h.l();
                return true;
        }
    }

    @Override // defpackage.ib0
    public boolean d() {
        switch (this.o) {
            case 1:
                k2 k2Var = ((j2) this.p).h;
                if (k2Var.z != null) {
                    return false;
                }
                k2Var.c();
                return true;
            default:
                return super.d();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e2(j2 j2Var, j2 j2Var2) {
        super(j2Var2);
        this.p = j2Var;
    }
}
