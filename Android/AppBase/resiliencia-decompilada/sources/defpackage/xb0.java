package defpackage;

import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class xb0 {
    public static final ax1 b = new ax1(0);
    public final /* synthetic */ dc0 a;

    public xb0(dc0 dc0Var) {
        this.a = dc0Var;
    }

    public static Class b(ClassLoader classLoader, String str) throws ClassNotFoundException {
        ax1 ax1Var = b;
        ax1 ax1Var2 = (ax1) ax1Var.get(classLoader);
        if (ax1Var2 == null) {
            ax1Var2 = new ax1(0);
            ax1Var.put(classLoader, ax1Var2);
        }
        Class cls = (Class) ax1Var2.get(str);
        if (cls != null) {
            return cls;
        }
        Class<?> cls2 = Class.forName(str, false, classLoader);
        ax1Var2.put(str, cls2);
        return cls2;
    }

    public static Class c(ClassLoader classLoader, String str) {
        try {
            return b(classLoader, str);
        } catch (ClassCastException e) {
            throw new aq(hz1.m("Unable to instantiate fragment ", str, ": make sure class is a valid subclass of Fragment"), e);
        } catch (ClassNotFoundException e2) {
            throw new aq(hz1.m("Unable to instantiate fragment ", str, ": make sure class name exists"), e2);
        }
    }

    public final ob0 a(String str) {
        try {
            return (ob0) c(this.a.w.G.getClassLoader(), str).getConstructor(null).newInstance(null);
        } catch (IllegalAccessException e) {
            throw new aq(hz1.m("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e);
        } catch (InstantiationException e2) {
            throw new aq(hz1.m("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e2);
        } catch (NoSuchMethodException e3) {
            throw new aq(hz1.m("Unable to instantiate fragment ", str, ": could not find Fragment constructor"), e3);
        } catch (InvocationTargetException e4) {
            throw new aq(hz1.m("Unable to instantiate fragment ", str, ": calling Fragment constructor caused an exception"), e4);
        }
    }
}
