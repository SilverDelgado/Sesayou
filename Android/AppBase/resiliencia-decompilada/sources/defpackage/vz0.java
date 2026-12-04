package defpackage;

import android.widget.PopupWindow;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class vz0 implements PopupWindow.OnDismissListener {
    public final /* synthetic */ wz0 f;

    public vz0(wz0 wz0Var) {
        this.f = wz0Var;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        this.f.c();
    }
}
