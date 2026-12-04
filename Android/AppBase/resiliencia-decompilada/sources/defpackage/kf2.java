package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class kf2 {
    public final LinkedHashMap a = new LinkedHashMap();

    public final void a() {
        LinkedHashMap linkedHashMap = this.a;
        Map mapL = qy0.L(linkedHashMap);
        linkedHashMap.clear();
        Iterator it = mapL.values().iterator();
        while (it.hasNext()) {
            ((ef2) it.next()).b();
        }
    }

    public final String toString() {
        String strC = bm1.a(kf2.class).c();
        if (strC == null) {
            strC = "ViewModelStore";
        }
        int iHashCode = hashCode();
        yi.i(16);
        String string = Integer.toString(iHashCode, 16);
        string.getClass();
        return strC + "@" + string + "(keys=" + oo.y0(this.a.keySet()) + ")";
    }
}
