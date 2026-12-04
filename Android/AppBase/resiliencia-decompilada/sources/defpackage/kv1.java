package defpackage;

import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class kv1 extends tt1 {
    public final /* synthetic */ AtomicReferenceArray g;

    public kv1(long j, kv1 kv1Var, int i) {
        super(j, kv1Var, i);
        this.g = new AtomicReferenceArray(jv1.f);
    }

    @Override // defpackage.tt1
    public final int f() {
        return jv1.f;
    }

    @Override // defpackage.tt1
    public final void g(int i, iw iwVar) {
        this.g.set(i, jv1.e);
        h();
    }

    public final String toString() {
        return "SemaphoreSegment[id=" + this.d + ", hashCode=" + hashCode() + ']';
    }
}
