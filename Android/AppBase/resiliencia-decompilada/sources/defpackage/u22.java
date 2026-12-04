package defpackage;

import java.io.Serializable;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class u22 implements Lazy, Serializable {
    public zc0 f;
    public volatile Object g;
    public final Object h;

    public u22(zc0 zc0Var) {
        zc0Var.getClass();
        this.f = zc0Var;
        this.g = v01.B;
        this.h = this;
    }

    @Override // kotlin.Lazy
    public final Object getValue() {
        Object objA;
        Object obj = this.g;
        v01 v01Var = v01.B;
        if (obj != v01Var) {
            return obj;
        }
        synchronized (this.h) {
            objA = this.g;
            if (objA == v01Var) {
                zc0 zc0Var = this.f;
                zc0Var.getClass();
                objA = zc0Var.a();
                this.g = objA;
                this.f = null;
            }
        }
        return objA;
    }

    public final String toString() {
        return this.g != v01.B ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
