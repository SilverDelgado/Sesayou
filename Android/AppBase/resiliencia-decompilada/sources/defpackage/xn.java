package defpackage;

import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class xn {
    public static final xn c = new xn();
    public final HashMap a = new HashMap();
    public final HashMap b = new HashMap();

    public static void b(HashMap map, wn wnVar, hu0 hu0Var, Class cls) {
        hu0 hu0Var2 = (hu0) map.get(wnVar);
        if (hu0Var2 == null || hu0Var == hu0Var2) {
            if (hu0Var2 == null) {
                map.put(wnVar, hu0Var);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Method " + wnVar.b.getName() + " in " + cls.getName() + " already declared with different @OnLifecycleEvent value: previous value " + String.valueOf(hu0Var2) + ", new value " + String.valueOf(hu0Var));
    }

    public final vn a(Class cls, Method[] methodArr) {
        int i;
        Class superclass = cls.getSuperclass();
        HashMap map = new HashMap();
        HashMap map2 = this.a;
        if (superclass != null) {
            vn vnVarA = (vn) map2.get(superclass);
            if (vnVarA == null) {
                vnVarA = a(superclass, null);
            }
            map.putAll(vnVarA.b);
        }
        for (Class<?> cls2 : cls.getInterfaces()) {
            vn vnVarA2 = (vn) map2.get(cls2);
            if (vnVarA2 == null) {
                vnVarA2 = a(cls2, null);
            }
            for (Map.Entry entry : vnVarA2.b.entrySet()) {
                b(map, (wn) entry.getKey(), (hu0) entry.getValue(), cls);
            }
        }
        if (methodArr == null) {
            try {
                methodArr = cls.getDeclaredMethods();
            } catch (NoClassDefFoundError e) {
                throw new IllegalArgumentException("The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor.", e);
            }
        }
        boolean z = false;
        for (Method method : methodArr) {
            x81 x81Var = (x81) method.getAnnotation(x81.class);
            if (x81Var != null) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length <= 0) {
                    i = 0;
                } else {
                    if (!pu0.class.isAssignableFrom(parameterTypes[0])) {
                        dk.i("invalid parameter type. Must be one and instanceof LifecycleOwner");
                        return null;
                    }
                    i = 1;
                }
                hu0 hu0VarValue = x81Var.value();
                if (parameterTypes.length > 1) {
                    if (!hu0.class.isAssignableFrom(parameterTypes[1])) {
                        dk.i("invalid parameter type. second arg must be an event");
                        return null;
                    }
                    if (hu0VarValue != hu0.ON_ANY) {
                        dk.i("Second arg is supported only for ON_ANY value");
                        return null;
                    }
                    i = 2;
                }
                if (parameterTypes.length > 2) {
                    dk.i("cannot have more than 2 params");
                    return null;
                }
                b(map, new wn(method, i), hu0VarValue, cls);
                z = true;
            }
        }
        vn vnVar = new vn(map);
        map2.put(cls, vnVar);
        this.b.put(cls, Boolean.valueOf(z));
        return vnVar;
    }
}
