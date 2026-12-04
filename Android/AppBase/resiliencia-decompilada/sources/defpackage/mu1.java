package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class mu1 {
    public static final pb a = new pb(Float.NaN, Float.NaN);
    public static final va2 b = new va2(new xq1((byte) 5), new xq1((byte) 6));
    public static final long c;
    public static final lz1 d;

    static {
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(0.01f)) << 32) | (((long) Float.floatToRawIntBits(0.01f)) & 4294967295L);
        c = jFloatToRawIntBits;
        d = new lz1(new x71(jFloatToRawIntBits));
    }
}
