package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class bm1 {
    public static final cm1 a;

    static {
        cm1 cm1Var = null;
        try {
            cm1Var = (cm1) Class.forName("kotlin.reflect.jvm.internal.ReflectionFactoryImpl").newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
        }
        if (cm1Var == null) {
            cm1Var = new cm1();
        }
        a = cm1Var;
    }

    public static tn a(Class cls) {
        a.getClass();
        return new tn(cls);
    }
}
