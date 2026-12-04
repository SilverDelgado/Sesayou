package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class lo1 {
    public static final k40 a = new k40(new v31((byte) 5), (byte) 0);
    public static final no1 b;

    static {
        long j = vo.g;
        b = new no1(j, true);
        new no1(j, false);
    }

    public static no1 a() {
        long j = vo.g;
        return (h20.b(Float.NaN, Float.NaN) && yb2.a(j, j)) ? b : new no1(j, true);
    }
}
