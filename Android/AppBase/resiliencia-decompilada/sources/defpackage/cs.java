package defpackage;

import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import android.view.ViewTreeObserver;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class cs implements ComponentCallbacks2, ViewTreeObserver.OnWindowFocusChangeListener {
    public final /* synthetic */ ds f;

    public cs(ds dsVar) {
        this.f = dsVar;
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        this.f.d(configuration);
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        ds dsVar = this.f;
        dsVar.f.a.clear();
        hn1 hn1Var = dsVar.g;
        synchronized (hn1Var) {
            hn1Var.a.c();
        }
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i) {
        ds dsVar = this.f;
        dsVar.f.a.clear();
        hn1 hn1Var = dsVar.g;
        synchronized (hn1Var) {
            hn1Var.a.c();
        }
    }

    @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
    public final void onWindowFocusChanged(boolean z) {
        this.f.s.a.setValue(Boolean.valueOf(z));
    }
}
