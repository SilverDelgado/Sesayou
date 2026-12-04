package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class nz1 {
    public static final /* synthetic */ int a = 0;

    static {
        Object rn1Var;
        Object rn1Var2;
        Exception exc = new Exception();
        String simpleName = wi2.class.getSimpleName();
        StackTraceElement stackTraceElement = exc.getStackTrace()[0];
        new StackTraceElement("_COROUTINE.".concat(simpleName), "_", stackTraceElement.getFileName(), stackTraceElement.getLineNumber());
        try {
            rn1Var = vg.class.getCanonicalName();
        } catch (Throwable th) {
            rn1Var = new rn1(th);
        }
        if (sn1.a(rn1Var) != null) {
            rn1Var = "kotlin.coroutines.jvm.internal.BaseContinuationImpl";
        }
        try {
            rn1Var2 = nz1.class.getCanonicalName();
        } catch (Throwable th2) {
            rn1Var2 = new rn1(th2);
        }
        if (sn1.a(rn1Var2) != null) {
            rn1Var2 = "kotlinx.coroutines.internal.StackTraceRecoveryKt";
        }
    }
}
