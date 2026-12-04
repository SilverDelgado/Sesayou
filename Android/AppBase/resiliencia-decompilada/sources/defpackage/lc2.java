package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class lc2 {
    public c81 a;
    public c81 b;
    public int c;
    public Long d;
    public boolean e;

    /* JADX WARN: Code duplicated, block: B:30:0x0069  */
    public final void a(i62 i62Var) {
        c81 c81Var;
        xb xbVar = i62Var.a;
        this.e = false;
        c81 c81Var2 = this.a;
        if (i62Var.equals(c81Var2 != null ? (i62) c81Var2.h : null)) {
            return;
        }
        String str = xbVar.g;
        c81 c81Var3 = this.a;
        boolean zD = sm.d(str, c81Var3 != null ? ((i62) c81Var3.h).a.g : null);
        c81 c81Var4 = this.a;
        if (zD) {
            if (c81Var4 != null) {
                c81Var4.h = i62Var;
                return;
            }
            return;
        }
        this.a = new c81(c81Var4, i62Var, (byte) 12);
        this.b = null;
        int length = xbVar.g.length() + this.c;
        this.c = length;
        if (length > 100000) {
            c81 c81Var5 = this.a;
            if ((c81Var5 != null ? (c81) c81Var5.g : null) == null) {
                return;
            }
            while (true) {
                if (c81Var5 == null) {
                    c81Var = null;
                } else {
                    c81 c81Var6 = (c81) c81Var5.g;
                    if (c81Var6 != null) {
                        c81Var = (c81) c81Var6.g;
                    } else {
                        c81Var = null;
                    }
                }
                if (c81Var == null) {
                    break;
                } else {
                    c81Var5 = (c81) c81Var5.g;
                }
            }
            if (c81Var5 != null) {
                c81Var5.g = null;
            }
        }
    }
}
