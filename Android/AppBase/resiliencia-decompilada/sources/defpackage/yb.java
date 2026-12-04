package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class yb {
    public static final xb a = new xb("");

    public static final List a(xb xbVar, int i, int i2, q2 q2Var) {
        List list;
        if (i == i2 || (list = xbVar.f) == null) {
            return null;
        }
        int i3 = 0;
        if (i == 0 && i2 >= xbVar.g.length()) {
            if (q2Var == null) {
                return list;
            }
            ArrayList arrayList = new ArrayList(list.size());
            int size = list.size();
            while (i3 < size) {
                Object obj = list.get(i3);
                if (((Boolean) q2Var.k(((wb) obj).a)).booleanValue()) {
                    arrayList.add(obj);
                }
                i3++;
            }
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList(list.size());
        int size2 = list.size();
        while (i3 < size2) {
            wb wbVar = (wb) list.get(i3);
            if (q2Var != null ? ((Boolean) q2Var.k(wbVar.a)).booleanValue() : true) {
                int i4 = wbVar.b;
                int i5 = wbVar.c;
                if (b(i, i2, i4, i5)) {
                    arrayList2.add(new wb(za1.m(wbVar.b, i, i2) - i, za1.m(i5, i, i2) - i, (tb) wbVar.a, wbVar.d));
                }
            }
            i3++;
        }
        return arrayList2;
    }

    public static final boolean b(int i, int i2, int i3, int i4) {
        return ((i < i4) & (i3 < i2)) | (((i == i2) | (i3 == i4)) & (i == i3));
    }
}
