package defpackage;

import java.io.Serializable;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class uc2 implements Lazy, Serializable {
    public zc0 f;
    public Object g;

    @Override // kotlin.Lazy
    public final Object getValue() {
        Object obj = this.g;
        if (obj != v01.B) {
            return obj;
        }
        zc0 zc0Var = this.f;
        zc0Var.getClass();
        Object objA = zc0Var.a();
        this.g = objA;
        this.f = null;
        return objA;
    }

    public final String toString() {
        return this.g != v01.B ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
