package defpackage;

import android.app.Dialog;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class p00 extends d91 {
    public final /* synthetic */ byte F = 1;
    public final /* synthetic */ ob0 G;

    public p00(q00 q00Var, p00 p00Var) {
        this.G = q00Var;
    }

    @Override // defpackage.d91
    public final View H(int i) {
        byte b = this.F;
        ob0 ob0Var = this.G;
        switch (b) {
            case 0:
                Dialog dialog = ((q00) ob0Var).k0;
                if (dialog != null) {
                    return dialog.findViewById(i);
                }
                return null;
            default:
                throw new IllegalStateException("Fragment " + ob0Var + " does not have a view");
        }
    }

    @Override // defpackage.d91
    public final boolean I() {
        switch (this.F) {
            case 0:
                return ((q00) this.G).o0;
            default:
                return false;
        }
    }

    public p00(ob0 ob0Var) {
        this.G = ob0Var;
    }
}
