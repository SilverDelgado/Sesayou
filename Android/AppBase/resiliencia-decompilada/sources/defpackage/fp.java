package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class fp {
    public static final float[] a;
    public static final float[] b;
    public static final f92 c;
    public static final f92 d;
    public static final fo1 e;
    public static final fo1 f;
    public static final fo1 g;
    public static final fo1 h;
    public static final fo1 i;
    public static final fo1 j;
    public static final fo1 k;
    public static final fo1 l;
    public static final fo1 m;
    public static final fo1 n;
    public static final fo1 o;
    public static final fo1 p;
    public static final fo1 q;
    public static final fo1 r;
    public static final eq0 s;
    public static final eq0 t;
    public static final fo1 u;
    public static final fo1 v;
    public static final fo1 w;
    public static final k81 x;
    public static final dp[] y;

    static {
        float[] fArr = {0.64f, 0.33f, 0.3f, 0.6f, 0.15f, 0.06f};
        a = fArr;
        float[] fArr2 = {0.67f, 0.33f, 0.21f, 0.71f, 0.14f, 0.08f};
        b = fArr2;
        float[] fArr3 = {0.708f, 0.292f, 0.17f, 0.797f, 0.131f, 0.046f};
        f92 f92Var = new f92(2.4d, 0.9478672985781991d, 0.05213270142180095d, 0.07739938080495357d, 0.04045d);
        f92 f92Var2 = new f92(2.2d, 0.9478672985781991d, 0.05213270142180095d, 0.07739938080495357d, 0.04045d);
        f92 f92Var3 = new f92(-3.0d, 2.0d, 2.0d, 5.591816309728916d, 0.28466892d, 0.55991073d, -0.685490157d);
        c = f92Var3;
        f92 f92Var4 = new f92(-2.0d, -1.555223d, 1.860454d, 0.012683313515655966d, 18.8515625d, -18.6875d, 6.277394636015326d);
        d = f92Var4;
        ig2 ig2Var = tx.n;
        fo1 fo1Var = new fo1("sRGB IEC61966-2.1", fArr, ig2Var, f92Var, 0);
        e = fo1Var;
        fo1 fo1Var2 = new fo1("sRGB IEC61966-2.1 (Linear)", fArr, ig2Var, 1.0d, 0.0f, 1.0f, 1);
        f = fo1Var2;
        fo1 fo1Var3 = new fo1("scRGB-nl IEC 61966-2-2:2003", fArr, ig2Var, null, new dk((byte) 7), new dk((byte) 8), -0.799f, 2.399f, f92Var, 2);
        g = fo1Var3;
        fo1 fo1Var4 = new fo1("scRGB IEC 61966-2-2:2003", fArr, ig2Var, 1.0d, -0.5f, 7.499f, 3);
        h = fo1Var4;
        fo1 fo1Var5 = new fo1("Rec. ITU-R BT.709-5", new float[]{0.64f, 0.33f, 0.3f, 0.6f, 0.15f, 0.06f}, ig2Var, new f92(2.2222222222222223d, 0.9099181073703367d, 0.09008189262966333d, 0.2222222222222222d, 0.081d), 4);
        i = fo1Var5;
        fo1 fo1Var6 = new fo1("Rec. ITU-R BT.2020-1", new float[]{0.708f, 0.292f, 0.17f, 0.797f, 0.131f, 0.046f}, ig2Var, new f92(2.2222222222222223d, 0.9096697898662786d, 0.09033021013372146d, 0.2222222222222222d, 0.08145d), 5);
        j = fo1Var6;
        fo1 fo1Var7 = new fo1("SMPTE RP 431-2-2007 DCI (P3)", new float[]{0.68f, 0.32f, 0.265f, 0.69f, 0.15f, 0.06f}, new ig2(0.314f, 0.351f), 2.6d, 0.0f, 1.0f, 6);
        k = fo1Var7;
        fo1 fo1Var8 = new fo1("Display P3", new float[]{0.68f, 0.32f, 0.265f, 0.69f, 0.15f, 0.06f}, ig2Var, f92Var, 7);
        l = fo1Var8;
        fo1 fo1Var9 = new fo1("NTSC (1953)", fArr2, tx.k, new f92(2.2222222222222223d, 0.9099181073703367d, 0.09008189262966333d, 0.2222222222222222d, 0.081d), 8);
        m = fo1Var9;
        fo1 fo1Var10 = new fo1("SMPTE-C RGB", new float[]{0.63f, 0.34f, 0.31f, 0.595f, 0.155f, 0.07f}, ig2Var, new f92(2.2222222222222223d, 0.9099181073703367d, 0.09008189262966333d, 0.2222222222222222d, 0.081d), 9);
        n = fo1Var10;
        fo1 fo1Var11 = new fo1("Adobe RGB (1998)", new float[]{0.64f, 0.33f, 0.21f, 0.71f, 0.15f, 0.06f}, ig2Var, 2.2d, 0.0f, 1.0f, 10);
        o = fo1Var11;
        fo1 fo1Var12 = new fo1("ROMM RGB ISO 22028-2:2013", new float[]{0.7347f, 0.2653f, 0.1596f, 0.8404f, 0.0366f, 1.0E-4f}, tx.l, new f92(1.8d, 1.0d, 0.0d, 0.0625d, 0.031248d), 11);
        p = fo1Var12;
        ig2 ig2Var2 = tx.m;
        fo1 fo1Var13 = new fo1("SMPTE ST 2065-1:2012 ACES", new float[]{0.7347f, 0.2653f, 0.0f, 1.0f, 1.0E-4f, -0.077f}, ig2Var2, 1.0d, -65504.0f, 65504.0f, 12);
        q = fo1Var13;
        fo1 fo1Var14 = new fo1("Academy S-2014-004 ACEScg", new float[]{0.713f, 0.293f, 0.165f, 0.83f, 0.128f, 0.044f}, ig2Var2, 1.0d, -65504.0f, 65504.0f, 13);
        r = fo1Var14;
        eq0 eq0Var = new eq0("Generic XYZ", 12884901889L, 14, (byte) 1);
        s = eq0Var;
        eq0 eq0Var2 = new eq0("Generic L*a*b*", 12884901890L, 15, (byte) 0);
        t = eq0Var2;
        fo1 fo1Var15 = new fo1("None", fArr, ig2Var, f92Var2, 16);
        u = fo1Var15;
        fo1 fo1Var16 = new fo1("Hybrid Log Gamma encoding", fArr3, ig2Var, null, new dk((byte) 9), new dk((byte) 10), 0.0f, 1.0f, f92Var3, 17);
        v = fo1Var16;
        fo1 fo1Var17 = new fo1("Perceptual Quantizer encoding", fArr3, ig2Var, null, new dk((byte) 11), new dk((byte) 12), 0.0f, 1.0f, f92Var4, 18);
        w = fo1Var17;
        k81 k81Var = new k81("Oklab", 12884901890L, 19);
        x = k81Var;
        y = new dp[]{fo1Var, fo1Var2, fo1Var3, fo1Var4, fo1Var5, fo1Var6, fo1Var7, fo1Var8, fo1Var9, fo1Var10, fo1Var11, fo1Var12, fo1Var13, fo1Var14, eq0Var, eq0Var2, fo1Var15, fo1Var16, fo1Var17, k81Var};
    }

    public static double a(f92 f92Var, double d2) {
        double d3 = d2 < 0.0d ? -1.0d : 1.0d;
        double d4 = d2 * d3;
        double d5 = f92Var.b;
        double d6 = f92Var.c;
        double d7 = f92Var.d;
        double d8 = f92Var.e;
        double d9 = f92Var.f;
        double d10 = d5 * d4;
        return (f92Var.g + 1.0d) * d3 * (d10 <= 1.0d ? Math.pow(d10, d6) : Math.exp((d4 - d9) * d7) + d8);
    }

    public static double b(f92 f92Var, double d2) {
        double d3 = d2 < 0.0d ? -1.0d : 1.0d;
        double d4 = 1.0d / f92Var.b;
        double d5 = 1.0d / f92Var.c;
        double d6 = 1.0d / f92Var.d;
        double d7 = f92Var.e;
        double d8 = f92Var.f;
        double d9 = (d2 * d3) / (f92Var.g + 1.0d);
        return d3 * (d9 <= 1.0d ? Math.pow(d9, d5) * d4 : (Math.log(d9 - d7) * d6) + d8);
    }

    public static double c(f92 f92Var, double d2) {
        double d3 = d2 < 0.0d ? -1.0d : 1.0d;
        double d4 = d2 * d3;
        double d5 = f92Var.b;
        double d6 = f92Var.d;
        double dPow = (Math.pow(d4, d6) * f92Var.c) + d5;
        return Math.pow((dPow >= 0.0d ? dPow : 0.0d) / ((Math.pow(d4, d6) * f92Var.f) + f92Var.e), f92Var.g) * d3;
    }

    public static double d(f92 f92Var, double d2) {
        double d3 = d2 < 0.0d ? -1.0d : 1.0d;
        double d4 = d2 * d3;
        double d5 = -f92Var.b;
        double d6 = f92Var.e;
        double d7 = 1.0d / f92Var.g;
        return Math.pow(Math.max((Math.pow(d4, d7) * d6) + d5, 0.0d) / ((Math.pow(d4, d7) * (-f92Var.f)) + f92Var.c), 1.0d / f92Var.d) * d3;
    }
}
