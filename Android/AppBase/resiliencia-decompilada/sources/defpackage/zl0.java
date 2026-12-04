package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class zl0 extends tl0 {
    public final int f;
    public final int g;
    public boolean h;
    public int i;

    public zl0(int i, int i2, int i3) {
        this.f = i3;
        this.g = i2;
        boolean z = false;
        if (i3 <= 0 ? i >= i2 : i <= i2) {
            z = true;
        }
        this.h = z;
        this.i = z ? i : i2;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.h;
    }

    @Override // defpackage.tl0
    public final int nextInt() {
        int i = this.i;
        if (i != this.g) {
            this.i = this.f + i;
            return i;
        }
        if (this.h) {
            this.h = false;
            return i;
        }
        h81.b();
        return 0;
    }
}
