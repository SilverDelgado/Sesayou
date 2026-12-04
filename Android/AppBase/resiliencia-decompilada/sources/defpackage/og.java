package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class og extends ef2 {
    public final String b = "SaveableStateHolder_BackStackEntryKey";
    public final String c;
    public gg2 d;

    public og(eq1 eq1Var) {
        Object value;
        Object obj;
        eq1Var.getClass();
        mg mgVar = eq1Var.b;
        LinkedHashMap linkedHashMap = (LinkedHashMap) mgVar.a;
        LinkedHashMap linkedHashMap2 = (LinkedHashMap) mgVar.d;
        try {
            zz1 zz1Var = (zz1) linkedHashMap2.get("SaveableStateHolder_BackStackEntryKey");
            if (zz1Var == null || (value = zz1Var.getValue()) == null) {
                value = linkedHashMap.get("SaveableStateHolder_BackStackEntryKey");
            }
        } catch (ClassCastException unused) {
            linkedHashMap.remove("SaveableStateHolder_BackStackEntryKey");
            ((LinkedHashMap) mgVar.c).remove("SaveableStateHolder_BackStackEntryKey");
            linkedHashMap2.remove("SaveableStateHolder_BackStackEntryKey");
            value = null;
        }
        String string = (String) value;
        if (string == null) {
            string = UUID.randomUUID().toString();
            String str = this.b;
            str.getClass();
            if (string != null) {
                ArrayList arrayList = gq1.a;
                if (arrayList == null || !arrayList.isEmpty()) {
                    int size = arrayList.size();
                    int i = 0;
                    do {
                        if (i < size) {
                            obj = arrayList.get(i);
                            i++;
                        }
                    } while (!((Class) obj).isInstance(string));
                }
                h81.f(string.getClass(), " into saved state", "Can't put value with type ");
                throw null;
            }
            ArrayList arrayList2 = gq1.a;
            Object obj2 = eq1Var.a.get(str);
            g21 g21Var = obj2 instanceof g21 ? (g21) obj2 : null;
            if (g21Var != null) {
                g21Var.f(string);
            }
            mgVar.v(string, str);
        }
        this.c = string;
    }

    @Override // defpackage.ef2
    public final void d() {
        gg2 gg2Var = this.d;
        if (gg2Var == null) {
            sm.L("saveableStateHolderRef");
            throw null;
        }
        yp1 yp1Var = (yp1) gg2Var.a.get();
        if (yp1Var != null) {
            yp1Var.f(this.c);
        }
        gg2 gg2Var2 = this.d;
        if (gg2Var2 != null) {
            gg2Var2.a.clear();
        } else {
            sm.L("saveableStateHolderRef");
            throw null;
        }
    }
}
