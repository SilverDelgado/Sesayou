package defpackage;

import android.view.Choreographer;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class x9 extends m22 implements od0 {
    @Override // defpackage.od0
    public final Object g(Object obj, Object obj2) {
        return ((x9) p((gv) obj2, (rw) obj)).s(nc2.a);
    }

    @Override // defpackage.vg
    public final gv p(gv gvVar, Object obj) {
        return new x9(2, gvVar);
    }

    @Override // defpackage.vg
    public final Object s(Object obj) {
        oa1.s(obj);
        return Choreographer.getInstance();
    }
}
