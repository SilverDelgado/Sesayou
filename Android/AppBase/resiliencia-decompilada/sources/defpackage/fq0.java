package defpackage;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class fq0 implements yd0, Serializable {
    public final byte f;

    /* JADX WARN: Multi-variable type inference failed */
    public fq0(int i) {
        this.f = i;
    }

    @Override // defpackage.yd0
    public final int c() {
        return this.f;
    }

    public final String toString() {
        bm1.a.getClass();
        return cm1.a(this);
    }
}
