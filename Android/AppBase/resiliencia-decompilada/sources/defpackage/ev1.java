package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ev1 {
    public static final Comparator[] a;
    public static final cv1 b;

    static {
        Comparator[] comparatorArr = new Comparator[2];
        int i = 0;
        while (i < 2) {
            comparatorArr[i] = new dv1(new dv1(i == 0 ? u90.e : u90.c));
            i++;
        }
        a = comparatorArr;
        b = cv1.h;
    }

    public static final void a(tu1 tu1Var, ArrayList arrayList, u3 u3Var, u3 u3Var2, d21 d21Var) {
        pu1 pu1Var = tu1Var.d;
        Object objG = pu1Var.f.g(xu1.n);
        if (objG == null) {
            objG = Boolean.FALSE;
        }
        boolean zBooleanValue = ((Boolean) objG).booleanValue();
        if ((zBooleanValue || ((Boolean) u3Var2.k(tu1Var)).booleanValue()) && ((Boolean) u3Var.k(tu1Var)).booleanValue()) {
            arrayList.add(tu1Var);
        }
        if (zBooleanValue) {
            d21Var.h(tu1Var.f, b(tu1Var, u3Var, u3Var2, tu1.j(7, tu1Var)));
            return;
        }
        List listJ = tu1.j(7, tu1Var);
        int size = listJ.size();
        for (int i = 0; i < size; i++) {
            a((tu1) listJ.get(i), arrayList, u3Var, u3Var2, d21Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00d5  */
    public static final ArrayList b(tu1 tu1Var, u3 u3Var, u3 u3Var2, List list) {
        byte b2;
        d21 d21Var = wl0.a;
        d21 d21Var2 = new d21();
        ArrayList arrayList = new ArrayList();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            a((tu1) list.get(i), arrayList, u3Var, u3Var2, d21Var2);
        }
        byte b3 = 1;
        char c = tu1Var.c.D == mq0.g ? (char) 1 : (char) 0;
        ArrayList arrayList2 = new ArrayList(arrayList.size() / 2);
        int size2 = arrayList.size() - 1;
        if (size2 >= 0) {
            int i2 = 0;
            while (true) {
                tu1 tu1Var2 = (tu1) arrayList.get(i2);
                if (i2 == 0) {
                    b2 = b3;
                    arrayList2.add(new ic1(tu1Var2.h(), d91.F(tu1Var2)));
                    break;
                }
                float f = tu1Var2.h().b;
                float f2 = tu1Var2.h().d;
                byte b4 = f >= f2 ? b3 : (byte) 0;
                int size3 = arrayList2.size() - b3;
                if (size3 >= 0) {
                    int i3 = 0;
                    while (true) {
                        rl1 rl1Var = (rl1) ((ic1) arrayList2.get(i3)).f;
                        float f3 = rl1Var.b;
                        b2 = b3;
                        float f4 = rl1Var.d;
                        byte b5 = f3 >= f4 ? b2 : (byte) 0;
                        if (b4 == 0 && b5 == 0 && Math.max(f, f3) < Math.min(f2, f4)) {
                            arrayList2.set(i3, new ic1(new rl1(Math.max(rl1Var.a, 0.0f), Math.max(rl1Var.b, f), Math.min(rl1Var.c, Float.POSITIVE_INFINITY), Math.min(f4, f2)), ((ic1) arrayList2.get(i3)).g));
                            ((List) ((ic1) arrayList2.get(i3)).g).add(tu1Var2);
                            break;
                        }
                        if (i3 != size3) {
                            i3++;
                            b3 = b2;
                        }
                    }
                } else {
                    b2 = b3;
                }
                arrayList2.add(new ic1(tu1Var2.h(), d91.F(tu1Var2)));
                break;
                if (i2 == size2) {
                    break;
                }
                i2++;
                b3 = b2;
            }
        } else {
            b2 = 1;
        }
        so.Y(arrayList2, u90.f);
        ArrayList arrayList3 = new ArrayList();
        Comparator comparator = a[c ^ 1];
        int size4 = arrayList2.size();
        for (int i4 = 0; i4 < size4; i4++) {
            ic1 ic1Var = (ic1) arrayList2.get(i4);
            so.Y((List) ic1Var.g, comparator);
            arrayList3.addAll((Collection) ic1Var.g);
        }
        byte b6 = b2;
        so.Y(arrayList3, new rp(b, b6));
        int size5 = 0;
        while (size5 <= arrayList3.size() - b6) {
            List list2 = (List) d21Var2.b(((tu1) arrayList3.get(size5)).f);
            if (list2 != null) {
                if (((Boolean) u3Var2.k(arrayList3.get(size5))).booleanValue()) {
                    size5++;
                } else {
                    arrayList3.remove(size5);
                }
                arrayList3.addAll(size5, list2);
                size5 += list2.size();
            } else {
                size5++;
            }
        }
        return arrayList3;
    }
}
