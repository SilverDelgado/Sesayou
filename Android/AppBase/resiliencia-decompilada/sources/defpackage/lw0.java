package defpackage;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class lw0 {
    public static final ak1 a;

    static {
        Object rn1Var;
        try {
            ClassLoader classLoader = nq1.class.getClassLoader();
            classLoader.getClass();
            Method method = classLoader.loadClass("androidx.compose.ui.platform.AndroidCompositionLocals_androidKt").getMethod("getLocalSavedStateRegistryOwner", null);
            Annotation[] annotations = method.getAnnotations();
            annotations.getClass();
            int length = annotations.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    Object objInvoke = method.invoke(null, null);
                    if (objInvoke instanceof ak1) {
                        rn1Var = (ak1) objInvoke;
                        break;
                    }
                } else if (!(annotations[i] instanceof d00)) {
                    i++;
                }
                rn1Var = null;
                break;
            }
        } catch (Throwable th) {
            rn1Var = new rn1(th);
        }
        ak1 k40Var = (ak1) (rn1Var instanceof rn1 ? null : rn1Var);
        if (k40Var == null) {
            k40Var = new k40(new z2((byte) 26), (byte) 1);
        }
        a = k40Var;
    }
}
