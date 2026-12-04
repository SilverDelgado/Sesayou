package defpackage;

import java.io.Serializable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class wp1 implements Lazy, Serializable {
    public static final AtomicReferenceFieldUpdater h = AtomicReferenceFieldUpdater.newUpdater(wp1.class, Object.class, "g");
    public volatile zc0 f;
    public volatile Object g;

    @Override // kotlin.Lazy
    public final Object getValue() {
        Object obj = this.g;
        v01 v01Var = v01.B;
        if (obj != v01Var) {
            return obj;
        }
        zc0 zc0Var = this.f;
        if (zc0Var != null) {
            Object objA = zc0Var.a();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = h;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, v01Var, objA)) {
                if (atomicReferenceFieldUpdater.get(this) != v01Var) {
                }
            }
            this.f = null;
            return objA;
        }
        return this.g;
    }

    public final String toString() {
        return this.g != v01.B ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
