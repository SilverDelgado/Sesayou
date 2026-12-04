package defpackage;

import android.database.DataSetObserver;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class ex extends DataSetObserver {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ex(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.database.DataSetObserver
    public final void onChanged() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                p12 p12Var = (p12) obj;
                p12Var.f = true;
                p12Var.notifyDataSetChanged();
                break;
            default:
                bw0 bw0Var = (bw0) obj;
                if (bw0Var.D.isShowing()) {
                    bw0Var.c();
                }
                break;
        }
    }

    @Override // android.database.DataSetObserver
    public final void onInvalidated() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                p12 p12Var = (p12) obj;
                p12Var.f = false;
                p12Var.notifyDataSetInvalidated();
                break;
            default:
                ((bw0) obj).dismiss();
                break;
        }
    }
}
