package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class st1 {
    public final byte[] a;
    public int b;
    public int c;
    public boolean d;
    public final boolean e;
    public st1 f;
    public st1 g;

    public st1(byte[] bArr, int i, int i2, boolean z) {
        bArr.getClass();
        this.a = bArr;
        this.b = i;
        this.c = i2;
        this.d = z;
        this.e = false;
    }

    public final st1 a() {
        st1 st1Var = this.f;
        if (st1Var == this) {
            st1Var = null;
        }
        st1 st1Var2 = this.g;
        st1Var2.getClass();
        st1Var2.f = this.f;
        st1 st1Var3 = this.f;
        st1Var3.getClass();
        st1Var3.g = this.g;
        this.f = null;
        this.g = null;
        return st1Var;
    }

    public final void b(st1 st1Var) {
        st1Var.getClass();
        st1Var.g = this;
        st1Var.f = this.f;
        st1 st1Var2 = this.f;
        st1Var2.getClass();
        st1Var2.g = st1Var;
        this.f = st1Var;
    }

    public final st1 c() {
        this.d = true;
        return new st1(this.a, this.b, this.c, true);
    }

    public final void d(st1 st1Var, int i) {
        st1Var.getClass();
        byte[] bArr = st1Var.a;
        if (!st1Var.e) {
            dk.t("only owner can write");
            return;
        }
        int i2 = st1Var.c;
        int i3 = i2 + i;
        if (i3 > 8192) {
            if (st1Var.d) {
                throw new IllegalArgumentException();
            }
            int i4 = st1Var.b;
            if (i3 - i4 > 8192) {
                throw new IllegalArgumentException();
            }
            kf.a0(bArr, bArr, 0, i4, i2);
            i2 = st1Var.c - st1Var.b;
            st1Var.c = i2;
            st1Var.b = 0;
        }
        int i5 = this.b;
        kf.a0(this.a, bArr, i2, i5, i5 + i);
        st1Var.c += i;
        this.b += i;
    }

    public st1() {
        this.a = new byte[8192];
        this.e = true;
        this.d = false;
    }
}
