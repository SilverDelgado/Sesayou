package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class bq1 implements aq1 {
    public final kd0 f;
    public final x21 g;
    public x21 h;

    public bq1(Map map, kd0 kd0Var) {
        x21 x21Var;
        this.f = kd0Var;
        if (map == null || map.isEmpty()) {
            x21Var = null;
        } else {
            x21Var = new x21(map.size());
            for (Map.Entry entry : map.entrySet()) {
                x21Var.n(entry.getKey(), entry.getValue());
            }
        }
        this.g = x21Var;
    }

    @Override // defpackage.aq1
    public final ke a(String str, zc0 zc0Var) {
        int length = str.length();
        for (int i = 0; i < length; i++) {
            if (!yi.H(str.charAt(i))) {
                x21 x21Var = this.h;
                if (x21Var == null) {
                    long[] jArr = ir1.a;
                    x21Var = new x21();
                    this.h = x21Var;
                }
                Object objG = x21Var.g(str);
                if (objG == null) {
                    objG = new ArrayList();
                    x21Var.n(str, objG);
                }
                ((List) objG).add(zc0Var);
                return new ke((Object) x21Var, (Object) str, (Object) zc0Var, (byte) 17);
            }
        }
        dk.i("Registered key is empty or blank");
        return null;
    }

    @Override // defpackage.aq1
    public final boolean c(Object obj) {
        return ((Boolean) this.f.k(obj)).booleanValue();
    }

    /* JADX WARN: Code duplicated, block: B:36:0x008e  */
    @Override // defpackage.aq1
    public final Map d() {
        char c;
        long j;
        long j2;
        long j3;
        long[] jArr;
        int i;
        long[] jArr2;
        int i2;
        x21 x21Var = this.g;
        if (x21Var == null && this.h == null) {
            return u50.f;
        }
        int i3 = 0;
        int i4 = x21Var != null ? x21Var.e : 0;
        x21 x21Var2 = this.h;
        HashMap map = new HashMap(i4 + (x21Var2 != null ? x21Var2.e : 0));
        char c2 = 7;
        long j4 = -9187201950435737472L;
        int i5 = 8;
        if (x21Var != null) {
            Object[] objArr = x21Var.b;
            Object[] objArr2 = x21Var.c;
            long[] jArr3 = x21Var.a;
            int length = jArr3.length - 2;
            if (length >= 0) {
                int i6 = 0;
                j2 = 128;
                while (true) {
                    long j5 = jArr3[i6];
                    j3 = 255;
                    if ((((~j5) << c2) & j5 & j4) != j4) {
                        int i7 = 8 - ((~(i6 - length)) >>> 31);
                        int i8 = 0;
                        while (i8 < i7) {
                            if ((j5 & 255) < 128) {
                                int i9 = (i6 << 3) + i8;
                                map.put((String) objArr[i9], (List) objArr2[i9]);
                            }
                            j5 >>= 8;
                            i8++;
                            c2 = c2;
                            j4 = j4;
                        }
                        c = c2;
                        j = j4;
                        if (i7 != 8) {
                            break;
                        }
                    } else {
                        c = c2;
                        j = j4;
                    }
                    if (i6 == length) {
                        break;
                    }
                    i6++;
                    c2 = c;
                    j4 = j;
                }
            } else {
                c = 7;
                j = -9187201950435737472L;
                j2 = 128;
                j3 = 255;
            }
        } else {
            c = 7;
            j = -9187201950435737472L;
            j2 = 128;
            j3 = 255;
        }
        x21 x21Var3 = this.h;
        if (x21Var3 != null) {
            Object[] objArr3 = x21Var3.b;
            Object[] objArr4 = x21Var3.c;
            long[] jArr4 = x21Var3.a;
            int length2 = jArr4.length - 2;
            if (length2 >= 0) {
                int i10 = 0;
                while (true) {
                    long j6 = jArr4[i10];
                    if ((((~j6) << c) & j6 & j) != j) {
                        int i11 = 8 - ((~(i10 - length2)) >>> 31);
                        int i12 = i3;
                        while (i12 < i11) {
                            if ((j6 & j3) < j2) {
                                int i13 = (i10 << 3) + i12;
                                Object obj = objArr3[i13];
                                List list = (List) objArr4[i13];
                                String str = (String) obj;
                                i2 = i5;
                                if (list.size() == 1) {
                                    Object objA = ((zc0) list.get(i3)).a();
                                    if (objA != null) {
                                        if (!c(objA)) {
                                            h81.e(na1.e(objA));
                                            return null;
                                        }
                                        map.put(str, d91.j(objA));
                                    }
                                    jArr2 = jArr4;
                                } else {
                                    int size = list.size();
                                    ArrayList arrayList = new ArrayList(size);
                                    while (i3 < size) {
                                        long[] jArr5 = jArr4;
                                        Object objA2 = ((zc0) list.get(i3)).a();
                                        if (objA2 != null && !c(objA2)) {
                                            h81.e(na1.e(objA2));
                                            return null;
                                        }
                                        arrayList.add(objA2);
                                        i3++;
                                        jArr4 = jArr5;
                                    }
                                    jArr2 = jArr4;
                                    map.put(str, arrayList);
                                }
                            } else {
                                jArr2 = jArr4;
                                i2 = i5;
                            }
                            j6 >>= i2;
                            i12++;
                            i5 = i2;
                            jArr4 = jArr2;
                            i3 = 0;
                        }
                        jArr = jArr4;
                        i = i5;
                        if (i11 != i) {
                            break;
                        }
                    } else {
                        jArr = jArr4;
                        i = i5;
                    }
                    if (i10 == length2) {
                        break;
                    }
                    i10++;
                    i5 = i;
                    jArr4 = jArr;
                    i3 = 0;
                }
            }
        }
        return map;
    }

    @Override // defpackage.aq1
    public final Object e(String str) {
        x21 x21Var = this.g;
        List list = x21Var != null ? (List) x21Var.l(str) : null;
        if (list == null || list.isEmpty()) {
            return null;
        }
        if (list.size() > 1 && x21Var != null) {
            List listSubList = list.subList(1, list.size());
            int iF = x21Var.f(str);
            if (iF < 0) {
                iF = ~iF;
            }
            Object[] objArr = x21Var.c;
            Object obj = objArr[iF];
            x21Var.b[iF] = str;
            objArr[iF] = listSubList;
        }
        return list.get(0);
    }
}
