package defpackage;

import android.view.CollapsibleActionView;
import android.view.View;
import android.widget.FrameLayout;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class rz0 extends FrameLayout implements lo {
    public final CollapsibleActionView f;

    /* JADX WARN: Multi-variable type inference failed */
    public rz0(View view) {
        super(view.getContext());
        this.f = (CollapsibleActionView) view;
        addView(view);
    }

    @Override // defpackage.lo
    public final void onActionViewCollapsed() {
        this.f.onActionViewCollapsed();
    }

    @Override // defpackage.lo
    public final void onActionViewExpanded() {
        this.f.onActionViewExpanded();
    }
}
