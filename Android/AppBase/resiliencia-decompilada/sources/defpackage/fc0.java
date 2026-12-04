package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class fc0 extends ef2 {
    public static final iz h = new iz((byte) 1);
    public final boolean e;
    public final HashMap b = new HashMap();
    public final HashMap c = new HashMap();
    public final HashMap d = new HashMap();
    public boolean f = false;
    public boolean g = false;

    public fc0(boolean z) {
        this.e = z;
    }

    @Override // defpackage.ef2
    public final void d() {
        if (dc0.J(3)) {
            Log.d("FragmentManager", "onCleared called for " + this);
        }
        this.f = true;
    }

    public final void e(ob0 ob0Var, boolean z) {
        if (dc0.J(3)) {
            Log.d("FragmentManager", "Clearing non-config state for " + ob0Var);
        }
        g(ob0Var.j, z);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || fc0.class != obj.getClass()) {
            return false;
        }
        fc0 fc0Var = (fc0) obj;
        return this.b.equals(fc0Var.b) && this.c.equals(fc0Var.c) && this.d.equals(fc0Var.d);
    }

    public final void f(String str, boolean z) {
        if (dc0.J(3)) {
            Log.d("FragmentManager", "Clearing non-config state for saved state of Fragment " + str);
        }
        g(str, z);
    }

    public final void g(String str, boolean z) {
        HashMap map = this.c;
        fc0 fc0Var = (fc0) map.get(str);
        if (fc0Var != null) {
            if (z) {
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(fc0Var.c.keySet());
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    fc0Var.f((String) obj, true);
                }
            }
            fc0Var.d();
            map.remove(str);
        }
        HashMap map2 = this.d;
        kf2 kf2Var = (kf2) map2.get(str);
        if (kf2Var != null) {
            kf2Var.a();
            map2.remove(str);
        }
    }

    public final void h(ob0 ob0Var) {
        if (this.g) {
            if (dc0.J(2)) {
                Log.v("FragmentManager", "Ignoring removeRetainedFragment as the state is already saved");
            }
        } else {
            if (this.b.remove(ob0Var.j) == null || !dc0.J(2)) {
                return;
            }
            Log.v("FragmentManager", "Updating retained Fragments: Removed " + ob0Var);
        }
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + (this.b.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FragmentManagerViewModel{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} Fragments (");
        Iterator it = this.b.values().iterator();
        while (it.hasNext()) {
            sb.append(it.next());
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") Child Non Config (");
        Iterator it2 = this.c.keySet().iterator();
        while (it2.hasNext()) {
            sb.append((String) it2.next());
            if (it2.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") ViewModelStores (");
        Iterator it3 = this.d.keySet().iterator();
        while (it3.hasNext()) {
            sb.append((String) it3.next());
            if (it3.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(')');
        return sb.toString();
    }
}
