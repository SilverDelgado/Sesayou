package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ie2 {
    public final gf a;
    public final gf b;
    public final gf c;

    public ie2(gf gfVar, gf gfVar2, gf gfVar3) {
        this.a = gfVar;
        this.b = gfVar2;
        this.c = gfVar3;
    }

    public abstract je2 a();

    public final Class b(Class cls) throws ClassNotFoundException {
        String name = cls.getName();
        gf gfVar = this.c;
        Class cls2 = (Class) gfVar.get(name);
        if (cls2 != null) {
            return cls2;
        }
        Class<?> cls3 = Class.forName(cls.getPackage().getName() + "." + cls.getSimpleName() + "Parcelizer", false, cls.getClassLoader());
        gfVar.put(cls.getName(), cls3);
        return cls3;
    }

    public final Method c(String str) throws NoSuchMethodException {
        gf gfVar = this.a;
        Method method = (Method) gfVar.get(str);
        if (method != null) {
            return method;
        }
        System.currentTimeMillis();
        Method declaredMethod = Class.forName(str, true, ie2.class.getClassLoader()).getDeclaredMethod("read", ie2.class);
        gfVar.put(str, declaredMethod);
        return declaredMethod;
    }

    public final Method d(Class cls) throws NoSuchMethodException, ClassNotFoundException {
        String name = cls.getName();
        gf gfVar = this.b;
        Method method = (Method) gfVar.get(name);
        if (method != null) {
            return method;
        }
        Class clsB = b(cls);
        System.currentTimeMillis();
        Method declaredMethod = clsB.getDeclaredMethod("write", cls, ie2.class);
        gfVar.put(cls.getName(), declaredMethod);
        return declaredMethod;
    }

    public abstract boolean e(int i);

    public final Parcelable f(Parcelable parcelable, int i) {
        if (!e(i)) {
            return parcelable;
        }
        return ((je2) this).e.readParcelable(je2.class.getClassLoader());
    }

    public final ke2 g() {
        String string = ((je2) this).e.readString();
        if (string == null) {
            return null;
        }
        try {
            return (ke2) c(string).invoke(null, a());
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("VersionedParcel encountered ClassNotFoundException", e);
        } catch (IllegalAccessException e2) {
            throw new RuntimeException("VersionedParcel encountered IllegalAccessException", e2);
        } catch (NoSuchMethodException e3) {
            throw new RuntimeException("VersionedParcel encountered NoSuchMethodException", e3);
        } catch (InvocationTargetException e4) {
            if (e4.getCause() instanceof RuntimeException) {
                throw ((RuntimeException) e4.getCause());
            }
            throw new RuntimeException("VersionedParcel encountered InvocationTargetException", e4);
        }
    }

    public abstract void h(int i);

    public final void i(ke2 ke2Var) {
        if (ke2Var == null) {
            ((je2) this).e.writeString(null);
            return;
        }
        try {
            ((je2) this).e.writeString(b(ke2Var.getClass()).getName());
            je2 je2VarA = a();
            try {
                d(ke2Var.getClass()).invoke(null, ke2Var, je2VarA);
                Parcel parcel = je2VarA.e;
                int i = je2VarA.i;
                if (i >= 0) {
                    int i2 = je2VarA.d.get(i);
                    int iDataPosition = parcel.dataPosition();
                    parcel.setDataPosition(i2);
                    parcel.writeInt(iDataPosition - i2);
                    parcel.setDataPosition(iDataPosition);
                }
            } catch (ClassNotFoundException e) {
                throw new RuntimeException("VersionedParcel encountered ClassNotFoundException", e);
            } catch (IllegalAccessException e2) {
                throw new RuntimeException("VersionedParcel encountered IllegalAccessException", e2);
            } catch (NoSuchMethodException e3) {
                throw new RuntimeException("VersionedParcel encountered NoSuchMethodException", e3);
            } catch (InvocationTargetException e4) {
                if (!(e4.getCause() instanceof RuntimeException)) {
                    throw new RuntimeException("VersionedParcel encountered InvocationTargetException", e4);
                }
                throw ((RuntimeException) e4.getCause());
            }
        } catch (ClassNotFoundException e5) {
            throw new RuntimeException(ke2Var.getClass().getSimpleName().concat(" does not have a Parcelizer"), e5);
        }
    }
}
