package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class z61 extends x implements mn0 {
    public static final z61 g = new z61(o3.V);

    @Override // defpackage.mn0
    public final t10 D(kd0 kd0Var) {
        return a71.f;
    }

    @Override // defpackage.mn0
    public final Object Q(hv hvVar) {
        throw new UnsupportedOperationException("This job is always active");
    }

    @Override // defpackage.mn0
    public final t10 T(boolean z, boolean z2, j jVar) {
        return a71.f;
    }

    @Override // defpackage.mn0
    public final boolean b() {
        return true;
    }

    @Override // defpackage.mn0
    public final ln p(tn0 tn0Var) {
        return a71.f;
    }

    @Override // defpackage.mn0
    public final boolean start() {
        return false;
    }

    public final String toString() {
        return "NonCancellable";
    }

    @Override // defpackage.mn0
    public final CancellationException w() {
        throw new IllegalStateException("This job is always active");
    }

    @Override // defpackage.mn0, defpackage.um
    public final void d(CancellationException cancellationException) {
    }
}
