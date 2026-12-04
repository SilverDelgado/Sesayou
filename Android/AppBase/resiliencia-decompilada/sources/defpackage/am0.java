package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class am0 extends yl0 {
    public static final am0 i = new am0(1, 0, 1);

    @Override // defpackage.yl0
    public final boolean equals(Object obj) {
        if (!(obj instanceof am0)) {
            return false;
        }
        if (isEmpty() && ((am0) obj).isEmpty()) {
            return true;
        }
        am0 am0Var = (am0) obj;
        return this.f == am0Var.f && this.g == am0Var.g;
    }

    @Override // defpackage.yl0
    public final int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (this.f * 31) + this.g;
    }

    @Override // defpackage.yl0
    public final boolean isEmpty() {
        return this.f > this.g;
    }

    @Override // defpackage.yl0
    public final String toString() {
        return this.f + ".." + this.g;
    }
}
