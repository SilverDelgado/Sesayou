package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public class y61 {
    public final f31 a = new f31(new l61[16]);
    public final q21 b = new q21(10);

    public boolean a(kx0 kx0Var, lq0 lq0Var, sk0 sk0Var, boolean z) {
        f31 f31Var = this.a;
        Object[] objArr = f31Var.f;
        int i = f31Var.h;
        boolean z2 = false;
        for (int i2 = 0; i2 < i; i2++) {
            z2 = ((l61) objArr[i2]).a(kx0Var, lq0Var, sk0Var, z) || z2;
        }
        return z2;
    }

    public void b(sk0 sk0Var) {
        f31 f31Var = this.a;
        int i = f31Var.h;
        while (true) {
            i--;
            if (-1 >= i) {
                return;
            }
            if (((l61) f31Var.f[i]).d.b == 0) {
                f31Var.k(i);
            }
        }
    }
}
