package defpackage;

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class vp1 implements Iterable {
    public sp1 f;
    public sp1 g;
    public final WeakHashMap h = new WeakHashMap();
    public int i = 0;

    public final Object a(s71 s71Var, gw0 gw0Var) {
        sp1 sp1Var = this.f;
        while (sp1Var != null && !sp1Var.f.equals(s71Var)) {
            sp1Var = sp1Var.h;
        }
        if (sp1Var != null) {
            return sp1Var.g;
        }
        sp1 sp1Var2 = new sp1(s71Var, gw0Var);
        this.i++;
        sp1 sp1Var3 = this.g;
        if (sp1Var3 == null) {
            this.f = sp1Var2;
            this.g = sp1Var2;
            return null;
        }
        sp1Var3.h = sp1Var2;
        sp1Var2.i = sp1Var3;
        this.g = sp1Var2;
        return null;
    }

    public final boolean equals(Object obj) {
        rp1 rp1Var;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof vp1)) {
            return false;
        }
        vp1 vp1Var = (vp1) obj;
        if (this.i != vp1Var.i) {
            return false;
        }
        Iterator it = iterator();
        Iterator it2 = vp1Var.iterator();
        while (true) {
            rp1Var = (rp1) it;
            if (!rp1Var.hasNext()) {
                break;
            }
            rp1 rp1Var2 = (rp1) it2;
            if (!rp1Var2.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) rp1Var.next();
            Object next = rp1Var2.next();
            if ((entry == null && next != null) || (entry != null && !entry.equals(next))) {
                return false;
            }
        }
        return (rp1Var.hasNext() || ((rp1) it2).hasNext()) ? false : true;
    }

    public final int hashCode() {
        Iterator it = iterator();
        int iHashCode = 0;
        while (true) {
            rp1 rp1Var = (rp1) it;
            if (!rp1Var.hasNext()) {
                return iHashCode;
            }
            iHashCode += ((Map.Entry) rp1Var.next()).hashCode();
        }
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        sp1 sp1Var = this.f;
        sp1 sp1Var2 = this.g;
        rp1 rp1Var = new rp1();
        rp1Var.f = sp1Var2;
        rp1Var.g = sp1Var;
        this.h.put(rp1Var, Boolean.FALSE);
        return rp1Var;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        Iterator it = iterator();
        while (true) {
            rp1 rp1Var = (rp1) it;
            if (!rp1Var.hasNext()) {
                sb.append("]");
                return sb.toString();
            }
            sb.append(((Map.Entry) rp1Var.next()).toString());
            if (rp1Var.hasNext()) {
                sb.append(", ");
            }
        }
    }
}
