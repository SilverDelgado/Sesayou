package defpackage;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class cu implements nv1 {
    public final AtomicReference a;

    public cu(nv1 nv1Var) {
        this.a = new AtomicReference(nv1Var);
    }

    @Override // defpackage.nv1
    public final Iterator iterator() {
        nv1 nv1Var = (nv1) this.a.getAndSet(null);
        if (nv1Var != null) {
            return nv1Var.iterator();
        }
        dk.t("This sequence can be consumed only once.");
        return null;
    }
}
