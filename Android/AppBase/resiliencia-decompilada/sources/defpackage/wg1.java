package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public class wg1 implements SerialDescriptor, il {
    public final String a;
    public final ne0 b;
    public final int c;
    public int d = -1;
    public final String[] e;
    public final List[] f;
    public final boolean[] g;
    public Map h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;

    public wg1(String str, ne0 ne0Var, int i) {
        this.a = str;
        this.b = ne0Var;
        this.c = i;
        String[] strArr = new String[i];
        final byte b = 0;
        for (int i2 = 0; i2 < i; i2++) {
            strArr[i2] = "[UNINITIALIZED]";
        }
        this.e = strArr;
        int i3 = this.c;
        this.f = new List[i3];
        this.g = new boolean[i3];
        this.h = u50.f;
        zc0 zc0Var = new zc0(this) { // from class: vg1
            public final /* synthetic */ wg1 g;

            {
                this.g = this;
            }

            @Override // defpackage.zc0
            public final Object a() {
                KSerializer[] kSerializerArrChildSerializers;
                ArrayList arrayList;
                KSerializer[] kSerializerArrTypeParametersSerializers;
                byte b2 = b;
                wg1 wg1Var = this.g;
                switch (b2) {
                    case 0:
                        ne0 ne0Var2 = wg1Var.b;
                        return (ne0Var2 == null || (kSerializerArrChildSerializers = ne0Var2.childSerializers()) == null) ? to1.f : kSerializerArrChildSerializers;
                    case 1:
                        ne0 ne0Var3 = wg1Var.b;
                        if (ne0Var3 == null || (kSerializerArrTypeParametersSerializers = ne0Var3.typeParametersSerializers()) == null) {
                            arrayList = null;
                        } else {
                            arrayList = new ArrayList(kSerializerArrTypeParametersSerializers.length);
                            for (KSerializer kSerializer : kSerializerArrTypeParametersSerializers) {
                                arrayList.add(kSerializer.getDescriptor());
                            }
                        }
                        return d91.o(arrayList);
                    default:
                        return Integer.valueOf(ra1.h(wg1Var, (SerialDescriptor[]) wg1Var.j.getValue()));
                }
            }
        };
        rt0 rt0Var = rt0.f;
        this.i = to1.F(rt0Var, zc0Var);
        final byte b2 = 1;
        this.j = to1.F(rt0Var, new zc0(this) { // from class: vg1
            public final /* synthetic */ wg1 g;

            {
                this.g = this;
            }

            @Override // defpackage.zc0
            public final Object a() {
                KSerializer[] kSerializerArrChildSerializers;
                ArrayList arrayList;
                KSerializer[] kSerializerArrTypeParametersSerializers;
                byte b3 = b2;
                wg1 wg1Var = this.g;
                switch (b3) {
                    case 0:
                        ne0 ne0Var2 = wg1Var.b;
                        return (ne0Var2 == null || (kSerializerArrChildSerializers = ne0Var2.childSerializers()) == null) ? to1.f : kSerializerArrChildSerializers;
                    case 1:
                        ne0 ne0Var3 = wg1Var.b;
                        if (ne0Var3 == null || (kSerializerArrTypeParametersSerializers = ne0Var3.typeParametersSerializers()) == null) {
                            arrayList = null;
                        } else {
                            arrayList = new ArrayList(kSerializerArrTypeParametersSerializers.length);
                            for (KSerializer kSerializer : kSerializerArrTypeParametersSerializers) {
                                arrayList.add(kSerializer.getDescriptor());
                            }
                        }
                        return d91.o(arrayList);
                    default:
                        return Integer.valueOf(ra1.h(wg1Var, (SerialDescriptor[]) wg1Var.j.getValue()));
                }
            }
        });
        final byte b3 = 2;
        this.k = to1.F(rt0Var, new zc0(this) { // from class: vg1
            public final /* synthetic */ wg1 g;

            {
                this.g = this;
            }

            @Override // defpackage.zc0
            public final Object a() {
                KSerializer[] kSerializerArrChildSerializers;
                ArrayList arrayList;
                KSerializer[] kSerializerArrTypeParametersSerializers;
                byte b4 = b3;
                wg1 wg1Var = this.g;
                switch (b4) {
                    case 0:
                        ne0 ne0Var2 = wg1Var.b;
                        return (ne0Var2 == null || (kSerializerArrChildSerializers = ne0Var2.childSerializers()) == null) ? to1.f : kSerializerArrChildSerializers;
                    case 1:
                        ne0 ne0Var3 = wg1Var.b;
                        if (ne0Var3 == null || (kSerializerArrTypeParametersSerializers = ne0Var3.typeParametersSerializers()) == null) {
                            arrayList = null;
                        } else {
                            arrayList = new ArrayList(kSerializerArrTypeParametersSerializers.length);
                            for (KSerializer kSerializer : kSerializerArrTypeParametersSerializers) {
                                arrayList.add(kSerializer.getDescriptor());
                            }
                        }
                        return d91.o(arrayList);
                    default:
                        return Integer.valueOf(ra1.h(wg1Var, (SerialDescriptor[]) wg1Var.j.getValue()));
                }
            }
        });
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
    public t61 c() {
        return y02.b;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final int d() {
        return this.c;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final String e(int i) {
        return this.e[i];
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof wg1) {
            SerialDescriptor serialDescriptor = (SerialDescriptor) obj;
            if (this.a.equals(serialDescriptor.b()) && Arrays.equals((SerialDescriptor[]) this.j.getValue(), (SerialDescriptor[]) ((wg1) obj).j.getValue())) {
                int iD = serialDescriptor.d();
                int i = this.c;
                if (i == iD) {
                    for (int i2 = 0; i2 < i; i2++) {
                        if (sm.d(i(i2).b(), serialDescriptor.i(i2).b()) && sm.d(i(i2).c(), serialDescriptor.i(i2).c())) {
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
        return this.h.keySet();
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final List getAnnotations() {
        return t50.f;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final List h(int i) {
        List list = this.f[i];
        return list == null ? t50.f : list;
    }

    public int hashCode() {
        return ((Number) this.k.getValue()).intValue();
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public SerialDescriptor i(int i) {
        return ((KSerializer[]) this.i.getValue())[i].getDescriptor();
    }

    public final void j(String str, boolean z) {
        str.getClass();
        int i = this.d + 1;
        this.d = i;
        String[] strArr = this.e;
        strArr[i] = str;
        this.g[i] = z;
        this.f[i] = null;
        if (i == this.c - 1) {
            HashMap map = new HashMap();
            int length = strArr.length;
            for (int i2 = 0; i2 < length; i2++) {
                map.put(strArr[i2], Integer.valueOf(i2));
            }
            this.h = map;
        }
    }

    public String toString() {
        return ra1.u(this);
    }
}
