package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class q02 extends u71 {
    public static String w(String str) {
        byte b = 2;
        e32 e32Var = new e32(new uo(str, b), new v40("    ", b), (byte) 1);
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) "");
        int i = 0;
        for (Object obj : e32Var) {
            i++;
            if (i > 1) {
                sb.append((CharSequence) "\n");
            }
            u71.g(sb, obj, null);
        }
        sb.append((CharSequence) "");
        return sb.toString();
    }

    public static String x(String str) {
        Comparable comparable;
        String strSubstring;
        List listQ = p02.Q(str);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listQ) {
            if (!p02.O((String) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(po.X(arrayList, 10));
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj2 = arrayList.get(i2);
            i2++;
            String str2 = (String) obj2;
            int length = str2.length();
            int length2 = 0;
            while (true) {
                if (length2 >= length) {
                    length2 = -1;
                    break;
                }
                if (!yi.H(str2.charAt(length2))) {
                    break;
                }
                length2++;
            }
            if (length2 == -1) {
                length2 = str2.length();
            }
            arrayList2.add(Integer.valueOf(length2));
        }
        Iterator it = arrayList2.iterator();
        if (it.hasNext()) {
            comparable = (Comparable) it.next();
            while (it.hasNext()) {
                Comparable comparable2 = (Comparable) it.next();
                if (comparable.compareTo(comparable2) > 0) {
                    comparable = comparable2;
                }
            }
        } else {
            comparable = null;
        }
        Integer num = (Integer) comparable;
        int iIntValue = num != null ? num.intValue() : 0;
        int length3 = str.length();
        listQ.size();
        int size2 = listQ.size() - 1;
        ArrayList arrayList3 = new ArrayList();
        for (Object obj3 : listQ) {
            int i3 = i + 1;
            if (i < 0) {
                d91.T();
                throw null;
            }
            String str3 = (String) obj3;
            if ((i == 0 || i == size2) && p02.O(str3)) {
                strSubstring = null;
            } else {
                str3.getClass();
                if (iIntValue < 0) {
                    dk.e(hz1.j(iIntValue, "Requested character count ", " is less than zero."));
                    return null;
                }
                int length4 = str3.length();
                if (iIntValue <= length4) {
                    length4 = iIntValue;
                }
                strSubstring = str3.substring(length4);
            }
            if (strSubstring != null) {
                arrayList3.add(strSubstring);
            }
            i = i3;
        }
        StringBuilder sb = new StringBuilder(length3);
        oo.k0(arrayList3, sb, null, 124);
        return sb.toString();
    }

    public static String y(String str) {
        if (p02.O("|")) {
            dk.i("marginPrefix must be non-blank string.");
            return null;
        }
        List listQ = p02.Q(str);
        int length = str.length();
        listQ.size();
        int size = listQ.size() - 1;
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (Object obj : listQ) {
            int i2 = i + 1;
            if (i < 0) {
                d91.T();
                throw null;
            }
            String str2 = (String) obj;
            if ((i == 0 || i == size) && p02.O(str2)) {
                str2 = null;
            } else {
                int length2 = str2.length();
                int i3 = 0;
                while (true) {
                    if (i3 >= length2) {
                        i3 = -1;
                        break;
                    }
                    if (!yi.H(str2.charAt(i3))) {
                        break;
                    }
                    i3++;
                }
                String strSubstring = (i3 != -1 && w02.E(str2, "|", i3, false)) ? str2.substring("|".length() + i3) : null;
                if (strSubstring != null) {
                    str2 = strSubstring;
                }
            }
            if (str2 != null) {
                arrayList.add(str2);
            }
            i = i2;
        }
        StringBuilder sb = new StringBuilder(length);
        oo.k0(arrayList, sb, null, 124);
        return sb.toString();
    }
}
