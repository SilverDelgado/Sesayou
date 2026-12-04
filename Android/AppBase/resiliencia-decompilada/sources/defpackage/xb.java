package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class xb implements CharSequence {
    public final List f;
    public final String g;
    public final ArrayList h;
    public final ArrayList i;

    static {
        c81 c81Var = wq1.a;
    }

    public xb(List list, String str) {
        ArrayList arrayList;
        ArrayList arrayList2;
        this.f = list;
        this.g = str;
        if (list != null) {
            int size = list.size();
            arrayList = null;
            arrayList2 = null;
            for (int i = 0; i < size; i++) {
                wb wbVar = (wb) list.get(i);
                Object obj = wbVar.a;
                if (obj instanceof cz1) {
                    arrayList = arrayList == null ? new ArrayList() : arrayList;
                    arrayList.add(wbVar);
                } else if (obj instanceof tc1) {
                    arrayList2 = arrayList2 == null ? new ArrayList() : arrayList2;
                    arrayList2.add(wbVar);
                }
            }
        } else {
            arrayList = null;
            arrayList2 = null;
        }
        this.h = arrayList;
        this.i = arrayList2;
        List listT0 = arrayList2 != null ? oo.t0(arrayList2, new u90((byte) 5)) : null;
        if (listT0 == null || listT0.isEmpty()) {
            return;
        }
        int i2 = ((wb) oo.g0(listT0)).c;
        c21 c21Var = ul0.a;
        c21 c21Var2 = new c21(1);
        c21Var2.a(i2);
        int size2 = listT0.size();
        for (int i3 = 1; i3 < size2; i3++) {
            wb wbVar2 = (wb) listT0.get(i3);
            while (true) {
                int i4 = c21Var2.b;
                if (i4 == 0) {
                    break;
                }
                if (i4 == 0) {
                    h81.h("IntList is empty.");
                    throw null;
                }
                int i5 = c21Var2.a[i4 - 1];
                int i6 = wbVar2.b;
                int i7 = wbVar2.c;
                if (i6 < i5) {
                    if (i7 > i5) {
                        lk0.a("Paragraph overlap not allowed, end " + i7 + " should be less than or equal to " + i5);
                        break;
                    }
                    break;
                }
                c21Var2.d(i4 - 1);
            }
            c21Var2.a(wbVar2.c);
        }
    }

    @Override // java.lang.CharSequence
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final xb subSequence(int i, int i2) {
        if (!(i <= i2)) {
            lk0.a("start (" + i + ") should be less or equal to end (" + i2 + ')');
        }
        String str = this.g;
        if (i == 0 && i2 == str.length()) {
            return this;
        }
        String strSubstring = str.substring(i, i2);
        xb xbVar = yb.a;
        if (i > i2) {
            lk0.a("start (" + i + ") should be less than or equal to end (" + i2 + ')');
        }
        List list = this.f;
        ArrayList arrayList = null;
        if (list != null) {
            ArrayList arrayList2 = new ArrayList(list.size());
            int size = list.size();
            for (int i3 = 0; i3 < size; i3++) {
                wb wbVar = (wb) list.get(i3);
                int i4 = wbVar.b;
                int i5 = wbVar.c;
                if (yb.b(i, i2, i4, i5)) {
                    arrayList2.add(new wb(Math.max(i, wbVar.b) - i, Math.min(i2, i5) - i, wbVar.a, wbVar.d));
                }
            }
            if (!arrayList2.isEmpty()) {
                arrayList = arrayList2;
            }
        }
        return new xb(arrayList, strSubstring);
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i) {
        return this.g.charAt(i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xb)) {
            return false;
        }
        xb xbVar = (xb) obj;
        return sm.d(this.g, xbVar.g) && sm.d(this.f, xbVar.f);
    }

    public final int hashCode() {
        int iHashCode = this.g.hashCode() * 31;
        List list = this.f;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    @Override // java.lang.CharSequence
    public final int length() {
        return this.g.length();
    }

    @Override // java.lang.CharSequence
    public final String toString() {
        return this.g;
    }

    public /* synthetic */ xb(String str) {
        this(str, t50.f);
    }

    public xb(String str, List list) {
        this(list.isEmpty() ? null : list, str);
    }
}
