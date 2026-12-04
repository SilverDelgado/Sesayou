package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class hf {
    public static final int a;

    static {
        Object rn1Var;
        try {
            String property = System.getProperty("kotlinx.serialization.json.pool.size");
            rn1Var = property != null ? w02.G(property) : null;
        } catch (Throwable th) {
            rn1Var = new rn1(th);
        }
        Integer num = (Integer) (rn1Var instanceof rn1 ? null : rn1Var);
        a = num != null ? num.intValue() : 2097152;
    }
}
