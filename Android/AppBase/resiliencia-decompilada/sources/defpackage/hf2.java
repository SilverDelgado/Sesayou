package defpackage;

import android.app.Application;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class hf2 extends jf2 {
    public static hf2 c;
    public static final v22 d = new v22((byte) 7);
    public final Application b;

    public hf2(Application application) {
        this.b = application;
    }

    @Override // defpackage.jf2, defpackage.if2
    public final ef2 a(Class cls) {
        Application application = this.b;
        if (application != null) {
            return d(cls, application);
        }
        throw new UnsupportedOperationException("AndroidViewModelFactory constructed with empty constructor works only with create(modelClass: Class<T>, extras: CreationExtras).");
    }

    @Override // defpackage.jf2, defpackage.if2
    public final ef2 b(Class cls, a21 a21Var) {
        if (this.b != null) {
            return a(cls);
        }
        Application application = (Application) a21Var.a.get(d);
        if (application != null) {
            return d(cls, application);
        }
        if (!fa.class.isAssignableFrom(cls)) {
            return vy0.n(cls);
        }
        dk.i("CreationExtras must have an application by `APPLICATION_KEY`");
        return null;
    }

    public final ef2 d(Class cls, Application application) {
        if (!fa.class.isAssignableFrom(cls)) {
            return vy0.n(cls);
        }
        try {
            ef2 ef2Var = (ef2) cls.getConstructor(Application.class).newInstance(application);
            ef2Var.getClass();
            return ef2Var;
        } catch (IllegalAccessException e) {
            h81.k("Cannot create an instance of ", cls, e);
            return null;
        } catch (InstantiationException e2) {
            h81.k("Cannot create an instance of ", cls, e2);
            return null;
        } catch (NoSuchMethodException e3) {
            h81.k("Cannot create an instance of ", cls, e3);
            return null;
        } catch (InvocationTargetException e4) {
            h81.k("Cannot create an instance of ", cls, e4);
            return null;
        }
    }
}
