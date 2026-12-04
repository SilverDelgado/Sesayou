package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class cs0 extends o01 implements v30 {
    public es0 t;

    @Override // defpackage.v30
    public final void M(fr0 fr0Var) {
        ArrayList arrayList = (ArrayList) this.t.h;
        if (arrayList.size() <= 0) {
            fr0Var.a();
        } else {
            hz1.x(arrayList.get(0));
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof cs0) && sm.d(this.t, ((cs0) obj).t);
    }

    public final int hashCode() {
        return this.t.hashCode();
    }

    public final String toString() {
        return "DisplayingDisappearingItemsNode(animator=" + this.t + ')';
    }

    @Override // defpackage.o01
    public final void w0() {
        this.t.getClass();
    }

    @Override // defpackage.o01
    public final void x0() {
        es0 es0Var = this.t;
        es0Var.c();
        es0Var.d = null;
    }
}
