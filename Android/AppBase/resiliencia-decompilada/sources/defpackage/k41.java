package defpackage;

import android.net.Uri;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class k41 {
    public static final /* synthetic */ int j = 0;
    public final String f;
    public final oc g;
    public n41 h;
    public final ez1 i;

    static {
        new LinkedHashMap();
    }

    public k41(v51 v51Var) {
        LinkedHashMap linkedHashMap = w51.b;
        this.f = wi2.s(v51Var.getClass());
        this.g = new oc(this);
        this.i = new ez1(0);
    }

    public final Bundle a(Bundle bundle) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.g.e;
        if (bundle == null && linkedHashMap.isEmpty()) {
            return null;
        }
        Bundle bundleM = p5.m((ic1[]) Arrays.copyOf(new ic1[0], 0));
        Iterator it = linkedHashMap.entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            entry.getValue().getClass();
            h81.m();
            return null;
        }
        if (bundle != null) {
            bundleM.putAll(bundle);
            Iterator it2 = linkedHashMap.entrySet().iterator();
            if (it2.hasNext()) {
                Map.Entry entry2 = (Map.Entry) it2.next();
                entry2.getValue().getClass();
                h81.m();
                return null;
            }
        }
        return bundleM;
    }

    public j41 b(ke keVar) {
        boolean zB;
        dm1 dm1Var;
        ke keVarA;
        oc ocVar = this.g;
        LinkedHashMap linkedHashMap = (LinkedHashMap) ocVar.e;
        Uri uri = (Uri) keVar.g;
        ArrayList arrayList = (ArrayList) ocVar.d;
        if (arrayList.isEmpty()) {
            return null;
        }
        int size = arrayList.size();
        j41 j41Var = null;
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            i41 i41Var = (i41) obj;
            i41Var.getClass();
            u22 u22Var = i41Var.d;
            if (((dm1) u22Var.getValue()) == null) {
                zB = true;
            } else if (uri == null) {
                zB = false;
            } else {
                dm1 dm1Var2 = (dm1) u22Var.getValue();
                dm1Var2.getClass();
                zB = dm1Var2.b(uri.toString());
            }
            if (zB) {
                Bundle bundleD = uri != null ? i41Var.d(uri, linkedHashMap) : null;
                int iB = i41Var.b(uri);
                String str = (String) keVar.h;
                boolean z = str != null && str.equals(null);
                if (bundleD == null) {
                    if (z) {
                        Bundle bundleM = p5.m((ic1[]) Arrays.copyOf(new ic1[0], 0));
                        if (uri != null && (dm1Var = (dm1) u22Var.getValue()) != null && (keVarA = dm1Var.a(uri.toString())) != null) {
                            i41Var.e(keVarA, bundleM, linkedHashMap);
                            if (((Boolean) i41Var.e.getValue()).booleanValue()) {
                                i41Var.f(uri, bundleM, linkedHashMap);
                            }
                        }
                        if (wi2.w(linkedHashMap, new g41(bundleM, (byte) 1)).isEmpty()) {
                        }
                    }
                }
                j41 j41Var2 = new j41((k41) ocVar.c, bundleD, i41Var.l, iB, z);
                if (j41Var == null || j41Var2.compareTo(j41Var) > 0) {
                    j41Var = j41Var2;
                }
            }
        }
        return j41Var;
    }

    public boolean equals(Object obj) {
        boolean z;
        boolean z2;
        if (this != obj) {
            if (obj != null && (obj instanceof k41)) {
                oc ocVar = this.g;
                ArrayList arrayList = (ArrayList) ocVar.d;
                k41 k41Var = (k41) obj;
                ez1 ez1Var = k41Var.i;
                oc ocVar2 = k41Var.g;
                boolean zEquals = arrayList.equals((ArrayList) ocVar2.d);
                ez1 ez1Var2 = this.i;
                if (ez1Var2.f() != ez1Var.f()) {
                    z = false;
                    break;
                }
                Iterator it = ((cu) pv1.t(new fz1(ez1Var2))).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z = true;
                        break;
                    }
                    int iIntValue = ((Number) it.next()).intValue();
                    if (!sm.d(np0.m(ez1Var2, iIntValue), np0.m(ez1Var, iIntValue))) {
                        z = false;
                        break;
                    }
                }
                LinkedHashMap linkedHashMap = (LinkedHashMap) ocVar.e;
                LinkedHashMap linkedHashMap2 = (LinkedHashMap) ocVar2.e;
                if (linkedHashMap.size() != linkedHashMap2.size()) {
                    z2 = false;
                    break;
                }
                Set setEntrySet = linkedHashMap.entrySet();
                setEntrySet.getClass();
                Iterator it2 = setEntrySet.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        z2 = true;
                        break;
                    }
                    Map.Entry entry = (Map.Entry) it2.next();
                    if (!linkedHashMap2.containsKey(entry.getKey()) || !sm.d(linkedHashMap2.get(entry.getKey()), entry.getValue())) {
                        z2 = false;
                        break;
                    }
                }
                if (ocVar.b != ocVar2.b || !sm.d((String) ocVar.f, (String) ocVar2.f) || !zEquals || !z || !z2) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        oc ocVar = this.g;
        int i = ocVar.b * 31;
        String str = (String) ocVar.f;
        int iHashCode = i + (str != null ? str.hashCode() : 0);
        ArrayList arrayList = (ArrayList) ocVar.d;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            iHashCode = (((i41) obj).a.hashCode() + (iHashCode * 31)) * 961;
        }
        ez1 ez1Var = this.i;
        ez1Var.getClass();
        if (ez1Var.f() > 0) {
            ez1Var.g(0).getClass();
            h81.m();
            return 0;
        }
        LinkedHashMap linkedHashMap = (LinkedHashMap) ocVar.e;
        for (String str2 : linkedHashMap.keySet()) {
            int iF = hz1.f(iHashCode * 31, 31, str2);
            Object obj2 = linkedHashMap.get(str2);
            iHashCode = iF + (obj2 != null ? obj2.hashCode() : 0);
        }
        return iHashCode;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(getClass().getSimpleName());
        sb.append("(0x");
        oc ocVar = this.g;
        ocVar.getClass();
        sb.append(Integer.toHexString(ocVar.b));
        sb.append(")");
        String str = (String) ocVar.f;
        if (str != null && !p02.O(str)) {
            sb.append(" route=");
            sb.append((String) ocVar.f);
        }
        return sb.toString();
    }
}
