package defpackage;

import android.app.Dialog;
import android.content.DialogInterface;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class o00 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ q00 f;

    public o00(q00 q00Var) {
        this.f = q00Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        q00 q00Var = this.f;
        Dialog dialog = q00Var.k0;
        if (dialog != null) {
            q00Var.onDismiss(dialog);
        }
    }
}
