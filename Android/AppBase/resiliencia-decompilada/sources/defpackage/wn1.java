package defpackage;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class wn1 implements InvocationHandler {
    public final Object[] a = new Object[0];
    public final /* synthetic */ mg b;

    public wn1(mg mgVar) {
        this.b = mgVar;
    }

    /* JADX WARN: Code duplicated, block: B:52:0x0063 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:54:0x0072 A[SYNTHETIC] */
    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object obj, Method method, Object[] objArr) {
        gi0 gi0VarB;
        Object obj2;
        if (method.getDeclaringClass() == Object.class) {
            return method.invoke(this, objArr);
        }
        if (objArr == null) {
            objArr = this.a;
        }
        Object[] objArr2 = objArr;
        sw0 sw0Var = tf1.b;
        if (sw0Var.u(method)) {
            return sw0Var.s(obj, method, objArr2);
        }
        mg mgVar = this.b;
        while (true) {
            Object objPutIfAbsent = ((ConcurrentHashMap) mgVar.a).get(method);
            if (!(objPutIfAbsent instanceof gi0)) {
                if (objPutIfAbsent != null) {
                    synchronized (objPutIfAbsent) {
                        obj2 = ((ConcurrentHashMap) mgVar.a).get(method);
                        if (obj2 == null) {
                            gi0VarB = (gi0) obj2;
                            break;
                        }
                    }
                } else {
                    Object obj3 = new Object();
                    synchronized (obj3) {
                        try {
                            objPutIfAbsent = ((ConcurrentHashMap) mgVar.a).putIfAbsent(method, obj3);
                            if (objPutIfAbsent != null) {
                                synchronized (objPutIfAbsent) {
                                    try {
                                        obj2 = ((ConcurrentHashMap) mgVar.a).get(method);
                                        if (obj2 == null) {
                                        }
                                    } catch (Throwable th) {
                                        throw th;
                                    }
                                }
                                gi0VarB = (gi0) obj2;
                                break;
                            }
                            try {
                                gi0VarB = gi0.b(mgVar, method);
                                ((ConcurrentHashMap) mgVar.a).put(method, gi0VarB);
                                break;
                            } catch (Throwable th2) {
                                ((ConcurrentHashMap) mgVar.a).remove(method);
                                throw th2;
                            }
                        } catch (Throwable th3) {
                            throw th3;
                        }
                    }
                }
            } else {
                gi0VarB = (gi0) objPutIfAbsent;
                break;
            }
        }
        return gi0VarB.a(new g81(gi0VarB.a, obj, objArr2, gi0VarB.b, gi0VarB.c), objArr2);
    }
}
