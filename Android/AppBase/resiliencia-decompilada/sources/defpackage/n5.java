package defpackage;

import android.content.Context;
import android.view.PointerIcon;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class n5 {
    public static final n5 a = new n5();

    public final void a(View view, ch1 ch1Var) {
        Context context = view.getContext();
        PointerIcon systemIcon = ch1Var instanceof j8 ? PointerIcon.getSystemIcon(context, ((j8) ch1Var).b) : PointerIcon.getSystemIcon(context, 1000);
        if (sm.d(view.getPointerIcon(), systemIcon)) {
            return;
        }
        view.setPointerIcon(systemIcon);
    }
}
