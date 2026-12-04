package defpackage;

import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class w51 {
    public static final LinkedHashMap b = new LinkedHashMap();
    public final LinkedHashMap a = new LinkedHashMap();

    public final void a(v51 v51Var) {
        v51Var.getClass();
        String strS = wi2.s(v51Var.getClass());
        if (strS.length() <= 0) {
            dk.i("navigator name cannot be an empty string");
            return;
        }
        LinkedHashMap linkedHashMap = this.a;
        v51 v51Var2 = (v51) linkedHashMap.get(strS);
        if (sm.d(v51Var2, v51Var)) {
            return;
        }
        if (v51Var2 != null && v51Var2.b) {
            dk.r("Navigator ", v51Var, " is replacing an already attached ", v51Var2);
        } else if (v51Var.b) {
            dk.o(v51Var, " is already attached to another NavController", "Navigator ");
        }
    }

    public final v51 b(String str) {
        str.getClass();
        if (str.length() <= 0) {
            dk.i("navigator name cannot be an empty string");
            return null;
        }
        v51 v51Var = (v51) this.a.get(str);
        if (v51Var != null) {
            return v51Var;
        }
        dk.t(hz1.m("Could not find Navigator with name \"", str, "\". You must call NavController.addNavigator() for each navigation type."));
        return null;
    }
}
