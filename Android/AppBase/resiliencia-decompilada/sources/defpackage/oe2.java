package defpackage;

import android.view.View;
import android.view.WindowInsets;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class oe2 {
    public static WindowInsets a(View view, WindowInsets windowInsets) {
        int i = ze2.a;
        return view.dispatchApplyWindowInsets(windowInsets);
    }
}
