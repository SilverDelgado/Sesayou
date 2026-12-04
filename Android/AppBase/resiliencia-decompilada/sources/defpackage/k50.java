package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class k50 implements j50 {
    public final int f;
    public int g = -1;
    public int h = -1;

    public k50(int i) {
        this.f = i;
    }

    @Override // defpackage.j50
    public final boolean j(CharSequence charSequence, int i, int i2, eb2 eb2Var) {
        int i3 = this.f;
        if (i > i3 || i3 >= i2) {
            return i2 <= i3;
        }
        this.g = i;
        this.h = i2;
        return false;
    }

    @Override // defpackage.j50
    public final Object a() {
        return this;
    }
}
