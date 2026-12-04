package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class ha2 extends fa2 {
    public final cf1 i;

    public ha2(cf1 cf1Var) {
        this.i = cf1Var;
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i = this.h;
        this.h = i + 2;
        Object[] objArr = this.f;
        return new k21(this.i, objArr[i], objArr[i + 1]);
    }
}
