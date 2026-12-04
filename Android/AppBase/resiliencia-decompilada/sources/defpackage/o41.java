package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class o41 extends l41 {
    public final w51 f;
    public final String g;
    public final ArrayList h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o41(w51 w51Var, String str) {
        super(w51Var.b(wi2.s(s41.class)), null);
        w51Var.getClass();
        this.h = new ArrayList();
        this.f = w51Var;
        this.g = str;
    }

    public final n41 c() {
        int iHashCode;
        n41 n41Var = (n41) super.a();
        q41 q41Var = n41Var.k;
        q41Var.getClass();
        ArrayList arrayList = this.h;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            k41 k41Var = (k41) obj;
            if (k41Var != null) {
                ez1 ez1Var = q41Var.b;
                n41 n41Var2 = q41Var.a;
                oc ocVar = n41Var2.g;
                oc ocVar2 = k41Var.g;
                int i2 = ocVar2.b;
                String str = (String) ocVar2.f;
                if (i2 == 0 && str == null) {
                    dk.i("Destinations must have an id or route. Call setId(), setRoute(), or include an android:id or app:route in your navigation XML.");
                    return null;
                }
                String str2 = (String) ocVar.f;
                if (str2 != null && sm.d(str, str2)) {
                    dk.k("Destination ", k41Var, " cannot have the same route as graph ", n41Var2);
                    return null;
                }
                if (i2 == ocVar.b) {
                    dk.k("Destination ", k41Var, " cannot have the same id as graph ", n41Var2);
                    return null;
                }
                k41 k41Var2 = (k41) np0.m(ez1Var, i2);
                if (k41Var2 == k41Var) {
                    continue;
                } else {
                    if (k41Var.h != null) {
                        dk.t("Destination already has a parent set. Call NavGraph.remove() to remove the previous parent.");
                        return null;
                    }
                    if (k41Var2 != null) {
                        k41Var2.h = null;
                    }
                    k41Var.h = n41Var2;
                    ez1Var.e(ocVar2.b, k41Var);
                }
            }
        }
        n41 n41Var3 = q41Var.a;
        String str3 = this.g;
        if (str3 != null) {
            if (str3.equals((String) n41Var3.g.f)) {
                dk.k("Start destination ", str3, " cannot use the same route as the graph ", n41Var3);
            } else if (p02.O(str3)) {
                dk.i("Cannot have an empty start destination route");
            } else {
                int i3 = k41.j;
                iHashCode = "android-app://androidx.navigation/".concat(str3).hashCode();
            }
            return n41Var;
        }
        iHashCode = 0;
        q41Var.c = iHashCode;
        q41Var.e = str3;
        return n41Var;
    }
}
