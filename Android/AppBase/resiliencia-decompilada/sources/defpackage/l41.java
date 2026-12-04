package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class l41 {
    public final v51 a;
    public final String b;
    public final LinkedHashMap c = new LinkedHashMap();
    public final ArrayList d = new ArrayList();
    public final LinkedHashMap e = new LinkedHashMap();

    public l41(v51 v51Var, String str) {
        this.a = v51Var;
        this.b = str;
    }

    public k41 a() {
        k41 k41VarB = b();
        k41VarB.getClass();
        oc ocVar = k41VarB.g;
        Iterator it = this.c.entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            String str = (String) entry.getKey();
            if (entry.getValue() != null) {
                h81.m();
                return null;
            }
            str.getClass();
            throw null;
        }
        ArrayList arrayList = this.d;
        int size = arrayList.size();
        final byte b = 0;
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            final i41 i41Var = (i41) obj;
            i41Var.getClass();
            ocVar.getClass();
            final byte b2 = 1;
            ArrayList arrayListW = wi2.w((LinkedHashMap) ocVar.e, new kd0() { // from class: m41
                @Override // defpackage.kd0
                public final Object k(Object obj2) {
                    boolean zContains;
                    byte b3 = b2;
                    i41 i41Var2 = i41Var;
                    String str2 = (String) obj2;
                    switch (b3) {
                        case 0:
                            str2.getClass();
                            zContains = i41Var2.c().contains(str2);
                            break;
                        default:
                            str2.getClass();
                            zContains = i41Var2.c().contains(str2);
                            break;
                    }
                    return Boolean.valueOf(!zContains);
                }
            });
            if (!arrayListW.isEmpty()) {
                throw new IllegalArgumentException(("Deep link " + i41Var.a + " can't be used to open destination " + ((k41) ocVar.c) + ".\nFollowing required arguments are missing: " + arrayListW).toString());
            }
            ((ArrayList) ocVar.d).add(i41Var);
        }
        Iterator it2 = this.e.entrySet().iterator();
        if (it2.hasNext()) {
            Map.Entry entry2 = (Map.Entry) it2.next();
            ((Number) entry2.getKey()).intValue();
            entry2.getValue().getClass();
            h81.m();
            return null;
        }
        String str2 = this.b;
        if (str2 != null) {
            ocVar.getClass();
            if (p02.O(str2)) {
                dk.i("Cannot have an empty route");
                return null;
            }
            String strConcat = "android-app://androidx.navigation/".concat(str2);
            final i41 i41Var2 = new i41(strConcat);
            ArrayList arrayListW2 = wi2.w((LinkedHashMap) ocVar.e, new kd0() { // from class: m41
                @Override // defpackage.kd0
                public final Object k(Object obj2) {
                    boolean zContains;
                    byte b3 = b;
                    i41 i41Var3 = i41Var2;
                    String str3 = (String) obj2;
                    switch (b3) {
                        case 0:
                            str3.getClass();
                            zContains = i41Var3.c().contains(str3);
                            break;
                        default:
                            str3.getClass();
                            zContains = i41Var3.c().contains(str3);
                            break;
                    }
                    return Boolean.valueOf(!zContains);
                }
            });
            if (!arrayListW2.isEmpty()) {
                throw new IllegalArgumentException(("Cannot set route \"" + str2 + "\" for destination " + ((k41) ocVar.c) + ". Following required arguments are missing: " + arrayListW2).toString());
            }
            ocVar.g = new u22(new v8((Object) strConcat, (byte) 18));
            ocVar.b = strConcat.hashCode();
            ocVar.f = str2;
        }
        return k41VarB;
    }

    public k41 b() {
        return this.a.a();
    }
}
