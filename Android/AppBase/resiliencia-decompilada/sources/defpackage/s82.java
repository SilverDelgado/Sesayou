package defpackage;

import android.content.Context;
import android.view.View;
import android.view.Window;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class s82 implements View.OnClickListener {
    public final d2 f;
    public final /* synthetic */ u82 g;

    public s82(u82 u82Var) {
        this.g = u82Var;
        Context context = u82Var.a.getContext();
        CharSequence charSequence = u82Var.h;
        d2 d2Var = new d2();
        d2Var.e = 4096;
        d2Var.g = 4096;
        d2Var.l = null;
        d2Var.m = null;
        d2Var.n = false;
        d2Var.o = false;
        d2Var.p = 16;
        d2Var.i = context;
        d2Var.a = charSequence;
        this.f = d2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        u82 u82Var = this.g;
        Window.Callback callback = u82Var.k;
        if (callback == null || !u82Var.l) {
            return;
        }
        callback.onMenuItemSelected(0, this.f);
    }
}
