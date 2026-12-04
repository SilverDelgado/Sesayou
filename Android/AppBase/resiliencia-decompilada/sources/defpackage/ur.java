package defpackage;

import android.os.CancellationSignal;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ur implements CancellationSignal.OnCancelListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ur(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.os.CancellationSignal.OnCancelListener
    public final void onCancel() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((pz1) obj).d(null);
                break;
            default:
                a62 a62Var = (a62) obj;
                if (a62Var != null) {
                    bu0 bu0Var = a62Var.d;
                    if (bu0Var != null) {
                        bu0Var.e(d72.b);
                    }
                    bu0 bu0Var2 = a62Var.d;
                    if (bu0Var2 != null) {
                        bu0Var2.f(d72.b);
                    }
                }
                break;
        }
    }
}
