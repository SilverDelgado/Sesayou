package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class ln1 {
    public ed a;
    public zj1 b;
    public String d;
    public xf0 e;
    public on1 g;
    public nn1 h;
    public nn1 i;
    public nn1 j;
    public long k;
    public long l;
    public nn m;
    public int c = -1;
    public p1 f = new p1((byte) 18);

    public static void b(nn1 nn1Var, String str) {
        if (nn1Var != null) {
            if (nn1Var.l != null) {
                dk.e(str.concat(".body != null"));
                return;
            }
            if (nn1Var.m != null) {
                dk.e(str.concat(".networkResponse != null"));
            } else if (nn1Var.n != null) {
                dk.e(str.concat(".cacheResponse != null"));
            } else {
                if (nn1Var.o == null) {
                    return;
                }
                dk.e(str.concat(".priorResponse != null"));
            }
        }
    }

    public final nn1 a() {
        int i = this.c;
        if (i < 0) {
            h81.i("code < 0: ", this.c);
            return null;
        }
        ed edVar = this.a;
        if (edVar == null) {
            dk.t("request == null");
            return null;
        }
        zj1 zj1Var = this.b;
        if (zj1Var == null) {
            dk.t("protocol == null");
            return null;
        }
        String str = this.d;
        if (str != null) {
            return new nn1(edVar, zj1Var, str, i, this.e, this.f.m(), this.g, this.h, this.i, this.j, this.k, this.l, this.m);
        }
        dk.t("message == null");
        return null;
    }
}
