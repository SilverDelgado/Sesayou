package defpackage;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class pe2 implements View.OnApplyWindowInsetsListener {
    public th2 a = null;
    public final /* synthetic */ View b;
    public final /* synthetic */ l81 c;

    public pe2(View view, l81 l81Var) {
        this.b = view;
        this.c = l81Var;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        th2 th2VarC = th2.c(windowInsets, view);
        int i = Build.VERSION.SDK_INT;
        l81 l81Var = this.c;
        if (i < 30) {
            qe2.a(windowInsets, this.b);
            if (th2VarC.equals(this.a)) {
                return l81Var.a(view, th2VarC).b();
            }
        }
        this.a = th2VarC;
        th2 th2VarA = l81Var.a(view, th2VarC);
        if (i >= 30) {
            return th2VarA.b();
        }
        WeakHashMap weakHashMap = we2.a;
        view.requestApplyInsets();
        return th2VarA.b();
    }
}
