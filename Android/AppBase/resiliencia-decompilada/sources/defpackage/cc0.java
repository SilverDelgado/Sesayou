package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class cc0 implements ac0 {
    public final /* synthetic */ dc0 a;

    public cc0(dc0 dc0Var) {
        this.a = dc0Var;
    }

    @Override // defpackage.ac0
    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        boolean zT;
        dc0 dc0Var = this.a;
        ArrayList arrayList3 = dc0Var.n;
        if (dc0.J(2)) {
            Log.v("FragmentManager", "FragmentManager has the following pending actions inside of prepareBackStackState: " + dc0Var.a);
        }
        if (dc0Var.d.isEmpty()) {
            Log.i("FragmentManager", "Ignoring call to start back stack pop because the back stack is empty.");
            zT = false;
        } else {
            ArrayList arrayList4 = dc0Var.d;
            pg pgVar = (pg) arrayList4.get(arrayList4.size() - 1);
            dc0Var.h = pgVar;
            ArrayList arrayList5 = pgVar.a;
            int size = arrayList5.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList5.get(i);
                i++;
                ob0 ob0Var = ((mc0) obj).b;
                if (ob0Var != null) {
                    ob0Var.r = true;
                }
            }
            zT = dc0Var.T(arrayList, arrayList2, -1, 0);
        }
        if (!arrayList3.isEmpty() && arrayList.size() > 0) {
            ((Boolean) arrayList2.get(arrayList.size() - 1)).getClass();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int size2 = arrayList.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList.get(i2);
                i2++;
                linkedHashSet.addAll(dc0.E((pg) obj2));
            }
            int size3 = arrayList3.size();
            int i3 = 0;
            while (i3 < size3) {
                Object obj3 = arrayList3.get(i3);
                i3++;
                if (obj3 != null) {
                    h81.m();
                    return false;
                }
                Iterator it = linkedHashSet.iterator();
                if (it.hasNext()) {
                    throw null;
                }
            }
        }
        return zT;
    }
}
