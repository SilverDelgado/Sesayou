package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class sv1 implements SerialDescriptor, il {
    public final String a;
    public final t61 b;
    public final int c;
    public final HashSet d;
    public final String[] e;
    public final SerialDescriptor[] f;
    public final List[] g;
    public final Map h;
    public final SerialDescriptor[] i;
    public final u22 j;

    public sv1(String str, t61 t61Var, int i, List list, un unVar) {
        this.a = str;
        this.b = t61Var;
        this.c = i;
        ArrayList arrayList = unVar.b;
        HashSet hashSet = new HashSet(qy0.J(po.X(arrayList, 12)));
        oo.u0(arrayList, hashSet);
        this.d = hashSet;
        byte b = 0;
        this.e = (String[]) arrayList.toArray(new String[0]);
        this.f = d91.o(unVar.d);
        this.g = (List[]) unVar.e.toArray(new List[0]);
        ArrayList arrayList2 = unVar.f;
        boolean[] zArr = new boolean[arrayList2.size()];
        int size = arrayList2.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList2.get(i3);
            i3++;
            zArr[i2] = ((Boolean) obj).booleanValue();
            i2++;
        }
        String[] strArr = this.e;
        strArr.getClass();
        fj0 fj0Var = new fj0(new v8((Object) strArr, (byte) 3), b);
        ArrayList arrayList3 = new ArrayList(po.X(fj0Var, 10));
        Iterator it = fj0Var.iterator();
        while (true) {
            z zVar = (z) it;
            if (!((Iterator) zVar.h).hasNext()) {
                this.h = qy0.K(arrayList3);
                this.i = d91.o(list);
                this.j = new u22(new ht1(this, (byte) 2));
                return;
            }
            ej0 ej0Var = (ej0) zVar.next();
            arrayList3.add(new ic1(ej0Var.b, Integer.valueOf(ej0Var.a)));
        }
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final int a(String str) {
        str.getClass();
        Integer num = (Integer) this.h.get(str);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final String b() {
        return this.a;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final t61 c() {
        return this.b;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final int d() {
        return this.c;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final String e(int i) {
        return this.e[i];
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof sv1) {
            SerialDescriptor serialDescriptor = (SerialDescriptor) obj;
            if (this.a.equals(serialDescriptor.b()) && Arrays.equals(this.i, ((sv1) obj).i)) {
                int iD = serialDescriptor.d();
                int i = this.c;
                if (i == iD) {
                    for (int i2 = 0; i2 < i; i2++) {
                        SerialDescriptor[] serialDescriptorArr = this.f;
                        if (sm.d(serialDescriptorArr[i2].b(), serialDescriptor.i(i2).b()) && sm.d(serialDescriptorArr[i2].c(), serialDescriptor.i(i2).c())) {
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    @Override // defpackage.il
    public final Set g() {
        return this.d;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final List getAnnotations() {
        return t50.f;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final List h(int i) {
        return this.g[i];
    }

    public final int hashCode() {
        return ((Number) this.j.getValue()).intValue();
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final SerialDescriptor i(int i) {
        return this.f[i];
    }

    public final String toString() {
        return ra1.u(this);
    }
}
