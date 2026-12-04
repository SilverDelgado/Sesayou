package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class ce0 {
    public final /* synthetic */ byte a = 0;
    public int b;
    public int c;
    public int d;
    public Object e;

    public ce0(int i, int i2, int i3, w62 w62Var) {
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = w62Var;
    }

    public yt1 a(int i) {
        return new yt1(oa1.j((w62) this.e, i), i, 1L);
    }

    public int b() {
        return this.d - this.c;
    }

    public int c(int i) {
        return ((pa1) this.e).c[this.c + i];
    }

    public Object d(int i) {
        return ((pa1) this.e).e[this.d + i];
    }

    public String toString() {
        switch (this.a) {
            case 0:
                return "";
            case 1:
            default:
                return super.toString();
            case 2:
                StringBuilder sb = new StringBuilder("SelectionInfo(id=1, range=(");
                int i = this.b;
                sb.append(i);
                sb.append('-');
                w62 w62Var = (w62) this.e;
                sb.append(oa1.j(w62Var, i));
                sb.append(',');
                int i2 = this.c;
                sb.append(i2);
                sb.append('-');
                sb.append(oa1.j(w62Var, i2));
                sb.append("), prevOffset=");
                return hz1.o(sb, this.d, ')');
        }
    }

    public ce0(pa1 pa1Var) {
        this.e = pa1Var;
    }

    public /* synthetic */ ce0() {
    }
}
