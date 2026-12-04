package defpackage;

import android.os.Build;
import android.view.View;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class vf1 implements ag0 {
    public final View a;

    public vf1(View view) {
        this.a = view;
    }

    public final void a() {
        WeakHashMap weakHashMap = we2.a;
        int i = Build.VERSION.SDK_INT < 27 ? -1 : 9;
        if (i == -1) {
            return;
        }
        this.a.performHapticFeedback(i);
    }
}
