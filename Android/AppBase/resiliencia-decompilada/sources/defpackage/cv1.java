package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class cv1 extends fq0 implements od0 {
    public static final cv1 h;
    public static final cv1 i;
    public final /* synthetic */ byte g;

    static {
        int i2 = 2;
        h = new cv1(i2, (byte) 0);
        i = new cv1(i2, (byte) 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cv1(int i2, byte b) {
        super(i2);
        this.g = b;
    }

    @Override // defpackage.od0
    public final Object g(Object obj, Object obj2) {
        switch (this.g) {
            case 0:
                tu1 tu1Var = (tu1) obj2;
                Object objValueOf = Float.valueOf(0.0f);
                pu1 pu1Var = ((tu1) obj).d;
                av1 av1Var = xu1.u;
                Object objG = pu1Var.f.g(av1Var);
                if (objG == null) {
                    objG = objValueOf;
                }
                float fFloatValue = ((Number) objG).floatValue();
                Object objG2 = tu1Var.d.f.g(av1Var);
                if (objG2 != null) {
                    objValueOf = objG2;
                }
                return Integer.valueOf(Float.compare(fFloatValue, ((Number) objValueOf).floatValue()));
            default:
                return obj == null ? obj2 : obj;
        }
    }
}
