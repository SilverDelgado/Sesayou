package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class ga2 extends fa2 {
    public final /* synthetic */ byte i;

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.i) {
            case 0:
                int i = this.h;
                this.h = i + 2;
                Object[] objArr = this.f;
                return new ly0(objArr[i], objArr[i + 1], (byte) 0);
            case 1:
                int i2 = this.h;
                this.h = i2 + 2;
                return this.f[i2];
            default:
                int i3 = this.h;
                this.h = i3 + 2;
                return this.f[i3 + 1];
        }
    }
}
