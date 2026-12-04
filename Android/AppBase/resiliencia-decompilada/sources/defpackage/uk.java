package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class uk {
    public static final cc1 a;
    public static final cc1 b;
    public static final float c;
    public static final float d;

    static {
        float f = p5.g;
        float f2 = p5.h;
        a = new cc1(f, 8.0f, f2, 8.0f);
        if (!(f2 >= 0.0f)) {
            ik0.a("Padding must be non-negative");
        }
        b = new cc1(12.0f, 8.0f, 12.0f, 8.0f);
        if (!((8.0f >= 0.0f) & (8.0f >= 0.0f))) {
            ik0.a("Padding must be non-negative");
        }
        c = 58.0f;
        d = 40.0f;
    }
}
