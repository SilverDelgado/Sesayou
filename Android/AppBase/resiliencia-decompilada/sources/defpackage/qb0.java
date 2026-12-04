package defpackage;

import android.os.Handler;
import android.view.View;
import android.view.Window;
import es.uma.seguridad.appbase.MainActivity;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class qb0 extends d91 implements lf2, pu0, nq1, gc0 {
    public final MainActivity F;
    public final MainActivity G;
    public final Handler H;
    public final dc0 I;
    public final /* synthetic */ MainActivity J;

    public qb0(MainActivity mainActivity) {
        this.J = mainActivity;
        Handler handler = new Handler();
        this.F = mainActivity;
        this.G = mainActivity;
        this.H = handler;
        this.I = new dc0();
    }

    @Override // defpackage.d91
    public final View H(int i) {
        return this.J.findViewById(i);
    }

    @Override // defpackage.d91
    public final boolean I() {
        Window window = this.J.getWindow();
        return (window == null || window.peekDecorView() == null) ? false : true;
    }

    @Override // defpackage.nq1
    public final c81 b() {
        return (c81) this.J.i.h;
    }

    @Override // defpackage.lf2
    public final kf2 f() {
        return this.J.f();
    }

    @Override // defpackage.pu0
    public final su0 g() {
        return this.J.A;
    }

    @Override // defpackage.gc0
    public final void a() {
    }
}
