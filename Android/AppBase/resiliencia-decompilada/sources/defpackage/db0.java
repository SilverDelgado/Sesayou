package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class db0 implements Comparable {
    public final int f;
    public final int g;
    public final String h;
    public final String i;

    public db0(int i, int i2, String str, String str2) {
        str.getClass();
        str2.getClass();
        this.f = i;
        this.g = i2;
        this.h = str;
        this.i = str2;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        db0 db0Var = (db0) obj;
        db0Var.getClass();
        int i = this.f - db0Var.f;
        return i == 0 ? this.g - db0Var.g : i;
    }
}
