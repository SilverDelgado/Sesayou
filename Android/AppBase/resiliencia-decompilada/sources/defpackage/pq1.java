package defpackage;

import android.app.Application;
import android.os.Bundle;
import java.lang.reflect.Constructor;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class pq1 implements if2 {
    public final Application a;
    public final hf2 b;
    public final Bundle c;
    public final su0 d;
    public final c81 e;

    public pq1(Application application, nq1 nq1Var, Bundle bundle) {
        hf2 hf2Var;
        this.e = nq1Var.b();
        this.d = nq1Var.g();
        this.c = bundle;
        this.a = application;
        if (application != null) {
            hf2Var = hf2.c;
            if (hf2Var == null) {
                hf2Var = new hf2(application);
                hf2.c = hf2Var;
            }
        } else {
            hf2Var = new hf2(null);
        }
        this.b = hf2Var;
    }

    @Override // defpackage.if2
    public final ef2 a(Class cls) {
        String canonicalName = cls.getCanonicalName();
        if (canonicalName != null) {
            return d(canonicalName, cls);
        }
        dk.i("Local and anonymous classes can not be ViewModels");
        return null;
    }

    @Override // defpackage.if2
    public final ef2 b(Class cls, a21 a21Var) {
        v22 v22Var = wa2.k;
        LinkedHashMap linkedHashMap = a21Var.a;
        String str = (String) linkedHashMap.get(v22Var);
        if (str == null) {
            dk.t("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
            return null;
        }
        if (linkedHashMap.get(vy0.o) == null || linkedHashMap.get(vy0.p) == null) {
            if (this.d != null) {
                return d(str, cls);
            }
            dk.t("SAVED_STATE_REGISTRY_OWNER_KEY andVIEW_MODEL_STORE_OWNER_KEY must be provided in the creation extras tosuccessfully create a ViewModel.");
            return null;
        }
        Application application = (Application) linkedHashMap.get(hf2.d);
        boolean zIsAssignableFrom = fa.class.isAssignableFrom(cls);
        Constructor constructorA = (!zIsAssignableFrom || application == null) ? qq1.a(cls, qq1.b) : qq1.a(cls, qq1.a);
        if (constructorA == null) {
            return this.b.b(cls, a21Var);
        }
        return (!zIsAssignableFrom || application == null) ? qq1.b(cls, constructorA, vy0.m(a21Var)) : qq1.b(cls, constructorA, application, vy0.m(a21Var));
    }

    @Override // defpackage.if2
    public final ef2 c(tn tnVar, a21 a21Var) {
        Class cls = tnVar.a;
        cls.getClass();
        return b(cls, a21Var);
    }

    public final ef2 d(String str, Class cls) {
        eq1 eq1Var;
        su0 su0Var = this.d;
        if (su0Var == null) {
            throw new UnsupportedOperationException("SavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
        }
        boolean zIsAssignableFrom = fa.class.isAssignableFrom(cls);
        Application application = this.a;
        Constructor constructorA = (!zIsAssignableFrom || application == null) ? qq1.a(cls, qq1.b) : qq1.a(cls, qq1.a);
        if (constructorA == null) {
            if (application != null) {
                return this.b.a(cls);
            }
            jf2 jf2Var = jf2.a;
            if (jf2Var == null) {
                jf2Var = new jf2();
                jf2.a = jf2Var;
            }
            return jf2Var.a(cls);
        }
        c81 c81Var = this.e;
        c81Var.getClass();
        Bundle bundleJ = c81Var.j(str);
        if (bundleJ == null) {
            bundleJ = this.c;
        }
        if (bundleJ == null) {
            eq1Var = new eq1();
        } else {
            ClassLoader classLoader = eq1.class.getClassLoader();
            classLoader.getClass();
            bundleJ.setClassLoader(classLoader);
            iy0 iy0Var = new iy0(bundleJ.size());
            for (String str2 : bundleJ.keySet()) {
                str2.getClass();
                iy0Var.put(str2, bundleJ.get(str2));
            }
            eq1Var = new eq1(iy0Var.b());
        }
        fq1 fq1Var = new fq1(str, eq1Var);
        fq1Var.q(c81Var, su0Var);
        iu0 iu0Var = su0Var.h;
        if (iu0Var == iu0.g || iu0Var.compareTo(iu0.i) >= 0) {
            c81Var.s();
        } else {
            su0Var.a(new ty((Object) su0Var, (Object) c81Var, (byte) 1));
        }
        ef2 ef2VarB = (!zIsAssignableFrom || application == null) ? qq1.b(cls, constructorA, eq1Var) : qq1.b(cls, constructorA, application, eq1Var);
        ef2VarB.a("androidx.lifecycle.savedstate.vm.tag", fq1Var);
        return ef2VarB;
    }

    public pq1() {
        this.b = new hf2(null);
    }
}
