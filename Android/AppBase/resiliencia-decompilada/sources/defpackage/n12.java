package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class n12 extends rw1 implements xz1 {
    @Override // defpackage.xz1
    public final Object getValue() {
        Integer numValueOf;
        synchronized (this) {
            Object[] objArr = this.m;
            objArr.getClass();
            numValueOf = Integer.valueOf(((Number) objArr[((int) ((this.n + ((long) ((int) ((m() + ((long) this.p)) - this.n)))) - 1)) & (objArr.length - 1)]).intValue());
        }
        return numValueOf;
    }

    public final void v(int i) {
        synchronized (this) {
            Object[] objArr = this.m;
            objArr.getClass();
            p(Integer.valueOf(((Number) objArr[((int) ((this.n + ((long) ((int) ((m() + ((long) this.p)) - this.n)))) - 1)) & (objArr.length - 1)]).intValue() + i));
        }
    }
}
