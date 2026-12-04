package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class v72 {
    public static final ThreadLocal a = new ThreadLocal();

    public static p60 a() {
        ThreadLocal threadLocal = a;
        p60 p60Var = (p60) threadLocal.get();
        if (p60Var != null) {
            return p60Var;
        }
        mi miVar = new mi(Thread.currentThread());
        threadLocal.set(miVar);
        return miVar;
    }
}
