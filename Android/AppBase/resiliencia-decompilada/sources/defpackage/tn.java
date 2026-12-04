package defpackage;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class tn implements rn {
    public static final Map b;
    public final Class a;

    static {
        List listD = d91.D(zc0.class, kd0.class, od0.class, pd0.class, qd0.class, rd0.class, sd0.class, td0.class, ud0.class, vd0.class, ad0.class, bd0.class, cd0.class, dd0.class, ed0.class, fd0.class, gd0.class, hd0.class, id0.class, jd0.class, ld0.class, md0.class, nd0.class);
        ArrayList arrayList = new ArrayList(po.X(listD, 10));
        int i = 0;
        for (Object obj : listD) {
            int i2 = i + 1;
            if (i < 0) {
                d91.T();
                throw null;
            }
            arrayList.add(new ic1((Class) obj, Integer.valueOf(i)));
            i = i2;
        }
        b = qy0.K(arrayList);
    }

    public tn(Class cls) {
        cls.getClass();
        this.a = cls;
    }

    public final Class a() {
        return this.a;
    }

    public final String b() {
        String strN;
        Class cls = this.a;
        cls.getClass();
        String strConcat = null;
        if (cls.isAnonymousClass() || cls.isLocalClass()) {
            return null;
        }
        if (!cls.isArray()) {
            String strN2 = tx.N(cls.getName());
            return strN2 == null ? cls.getCanonicalName() : strN2;
        }
        Class<?> componentType = cls.getComponentType();
        if (componentType.isPrimitive() && (strN = tx.N(componentType.getName())) != null) {
            strConcat = strN.concat("Array");
        }
        return strConcat == null ? "kotlin.Array" : strConcat;
    }

    public final String c() {
        String strP0;
        Class cls = this.a;
        cls.getClass();
        String strConcat = null;
        if (cls.isAnonymousClass()) {
            return null;
        }
        if (!cls.isLocalClass()) {
            if (!cls.isArray()) {
                String strP1 = tx.p0(cls.getName());
                return strP1 == null ? cls.getSimpleName() : strP1;
            }
            Class<?> componentType = cls.getComponentType();
            if (componentType.isPrimitive() && (strP0 = tx.p0(componentType.getName())) != null) {
                strConcat = strP0.concat("Array");
            }
            return strConcat == null ? "Array" : strConcat;
        }
        String simpleName = cls.getSimpleName();
        Method enclosingMethod = cls.getEnclosingMethod();
        if (enclosingMethod != null) {
            return p02.S(simpleName, enclosingMethod.getName() + '$', simpleName);
        }
        Constructor<?> enclosingConstructor = cls.getEnclosingConstructor();
        if (enclosingConstructor == null) {
            int iM = p02.M(simpleName, '$', 0, 6);
            return iM == -1 ? simpleName : simpleName.substring(iM + 1, simpleName.length());
        }
        return p02.S(simpleName, enclosingConstructor.getName() + '$', simpleName);
    }

    public final boolean d(Object obj) {
        Class clsS = this.a;
        clsS.getClass();
        Map map = b;
        map.getClass();
        Integer num = (Integer) map.get(clsS);
        if (num != null) {
            return wa2.v(num.intValue(), obj);
        }
        if (clsS.isPrimitive()) {
            clsS = np0.s(bm1.a(clsS));
        }
        return clsS.isInstance(obj);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof tn) && np0.s(this).equals(np0.s((tn) obj));
    }

    public final int hashCode() {
        return np0.s(this).hashCode();
    }

    public final String toString() {
        return this.a.toString() + " (Kotlin reflection is not available)";
    }
}
