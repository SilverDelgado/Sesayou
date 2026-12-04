package defpackage;

import android.view.View;
import android.view.WindowInsets;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class re2 {
    public static th2 a(View view) {
        WindowInsets rootWindowInsets = view.getRootWindowInsets();
        if (rootWindowInsets == null) {
            return null;
        }
        th2 th2VarC = th2.c(rootWindowInsets, null);
        qh2 qh2Var = th2VarC.a;
        qh2Var.w(th2VarC);
        View rootView = view.getRootView();
        qh2Var.d(rootView);
        qh2Var.o(rootView);
        qh2Var.p();
        return th2VarC;
    }
}
