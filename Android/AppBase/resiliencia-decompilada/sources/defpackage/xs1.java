package defpackage;

import androidx.appcompat.widget.SearchView;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class xs1 implements Runnable {
    public final /* synthetic */ byte f;
    public final /* synthetic */ SearchView g;

    public /* synthetic */ xs1(SearchView searchView, byte b) {
        this.f = b;
        this.g = searchView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.f;
        SearchView searchView = this.g;
        switch (b) {
            case 0:
                searchView.r();
                break;
            default:
                fx fxVar = searchView.T;
                if (fxVar instanceof p12) {
                    fxVar.b(null);
                }
                break;
        }
    }
}
