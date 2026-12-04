package defpackage;

import android.os.Bundle;
import es.uma.seguridad.appbase.MainActivity;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class ql1 implements nu0 {
    public final /* synthetic */ byte f;
    public final Object g;

    public /* synthetic */ ql1(Object obj, byte b) {
        this.f = b;
        this.g = obj;
    }

    @Override // defpackage.nu0
    public final void p(pu0 pu0Var, hu0 hu0Var) {
        byte b = this.f;
        Object obj = this.g;
        switch (b) {
            case 0:
                nq1 nq1Var = (nq1) obj;
                if (hu0Var != hu0.ON_CREATE) {
                    throw new AssertionError("Next event must be ON_CREATE");
                }
                pu0Var.g().f(this);
                Bundle bundleJ = nq1Var.b().j("androidx.savedstate.Restarter");
                if (bundleJ == null) {
                    return;
                }
                ArrayList<String> stringArrayList = bundleJ.getStringArrayList("classes_to_restore");
                if (stringArrayList == null) {
                    dk.t("SavedState with restored state for the component \"androidx.savedstate.Restarter\" must contain list of strings by the key \"classes_to_restore\"");
                    return;
                }
                int size = stringArrayList.size();
                int i = 0;
                while (i < size) {
                    String str = stringArrayList.get(i);
                    i++;
                    String str2 = str;
                    try {
                        Class<? extends U> clsAsSubclass = Class.forName(str2, false, ql1.class.getClassLoader()).asSubclass(kq1.class);
                        clsAsSubclass.getClass();
                        try {
                            Constructor declaredConstructor = clsAsSubclass.getDeclaredConstructor(null);
                            declaredConstructor.setAccessible(true);
                            try {
                                Object objNewInstance = declaredConstructor.newInstance(null);
                                objNewInstance.getClass();
                                if (!(nq1Var instanceof lf2)) {
                                    h81.g(nq1Var, "Internal error: OnRecreation should be registered only on components that implement ViewModelStoreOwner. Received owner: ");
                                    return;
                                }
                                kf2 kf2VarF = ((lf2) nq1Var).f();
                                c81 c81VarB = nq1Var.b();
                                LinkedHashMap linkedHashMap = kf2VarF.a;
                                LinkedHashMap linkedHashMap2 = kf2VarF.a;
                                Iterator it = oo.y0(linkedHashMap.keySet()).iterator();
                                while (it.hasNext()) {
                                    ef2 ef2Var = (ef2) linkedHashMap2.get(it.next());
                                    if (ef2Var != null) {
                                        sm.f(ef2Var, c81VarB, nq1Var.g());
                                    }
                                }
                                if (!oo.y0(linkedHashMap2.keySet()).isEmpty()) {
                                    c81VarB.s();
                                }
                            } catch (Exception e) {
                                h81.k("Failed to instantiate ", str2, e);
                                return;
                            }
                        } catch (NoSuchMethodException e2) {
                            throw new IllegalStateException("Class " + clsAsSubclass.getSimpleName() + " must have default constructor in order to be automatically recreated", e2);
                        }
                    } catch (ClassNotFoundException e3) {
                        throw new RuntimeException(hz1.m("Class ", str2, " wasn't found"), e3);
                    }
                }
                return;
            case 1:
                MainActivity mainActivity = (MainActivity) obj;
                if (mainActivity.j == null) {
                    hq hqVar = (hq) mainActivity.getLastNonConfigurationInstance();
                    if (hqVar != null) {
                        mainActivity.j = hqVar.a;
                    }
                    if (mainActivity.j == null) {
                        mainActivity.j = new kf2();
                    }
                }
                mainActivity.f.f(this);
                return;
            case 2:
                new HashMap();
                me0[] me0VarArr = (me0[]) obj;
                if (me0VarArr.length > 0) {
                    me0 me0Var = me0VarArr[0];
                    throw null;
                }
                if (me0VarArr.length <= 0) {
                    return;
                }
                me0 me0Var2 = me0VarArr[0];
                throw null;
            default:
                if (hu0Var != hu0.ON_CREATE) {
                    h81.g(hu0Var, "Next event must be ON_CREATE, it was ");
                    return;
                } else {
                    pu0Var.g().f(this);
                    ((iq1) obj).b();
                    return;
                }
        }
    }
}
