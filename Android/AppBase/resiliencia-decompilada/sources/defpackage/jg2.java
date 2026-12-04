package defpackage;

import android.view.View;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class jg2 extends u71 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ lg2 c;

    public /* synthetic */ jg2(lg2 lg2Var, byte b) {
        this.b = b;
        this.c = lg2Var;
    }

    @Override // defpackage.sf2
    public final void a() {
        View view;
        byte b = this.b;
        lg2 lg2Var = this.c;
        switch (b) {
            case 0:
                if (lg2Var.o && (view = lg2Var.g) != null) {
                    view.setTranslationY(0.0f);
                    lg2Var.d.setTranslationY(0.0f);
                }
                lg2Var.d.setVisibility(8);
                lg2Var.d.setTransitioning(false);
                lg2Var.s = null;
                sk0 sk0Var = lg2Var.k;
                if (sk0Var != null) {
                    sk0Var.J(lg2Var.j);
                    lg2Var.j = null;
                    lg2Var.k = null;
                }
                ActionBarOverlayLayout actionBarOverlayLayout = lg2Var.c;
                if (actionBarOverlayLayout != null) {
                    WeakHashMap weakHashMap = we2.a;
                    actionBarOverlayLayout.requestApplyInsets();
                }
                break;
            default:
                lg2Var.s = null;
                lg2Var.d.requestLayout();
                break;
        }
    }
}
