package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import javax.net.SocketFactory;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class es0 {
    public final ArrayList a;
    public final ArrayList b;
    public final Object c;
    public Object d;
    public final Object e;
    public final Object f;
    public final List g;
    public final List h;
    public final Object i;

    public es0(byte b) {
        switch (b) {
            case 1:
                this.c = new a4((byte) 2);
                this.d = new p1((byte) 8);
                this.a = new ArrayList();
                this.b = new ArrayList();
                this.e = new h81((byte) 17);
                SocketFactory socketFactory = SocketFactory.getDefault();
                socketFactory.getClass();
                this.f = socketFactory;
                this.g = i81.r;
                this.h = i81.q;
                this.i = rm.c;
                break;
            default:
                long[] jArr = ir1.a;
                this.c = new x21();
                y21 y21Var = jr1.a;
                this.e = new y21();
                this.a = new ArrayList();
                this.b = new ArrayList();
                this.f = new ArrayList();
                this.g = new ArrayList();
                this.h = new ArrayList();
                this.i = new bs0(this);
                break;
        }
    }

    public static int e(int[] iArr, ht0 ht0Var) {
        ht0Var.getClass();
        int i = iArr[0] + ht0Var.l;
        iArr[0] = i;
        return Math.max(0, i);
    }

    public long a() {
        ArrayList arrayList = (ArrayList) this.h;
        if (arrayList.size() <= 0) {
            return 0L;
        }
        hz1.x(arrayList.get(0));
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:118:0x00ba A[EDGE_INSN: B:118:0x00ba->B:34:0x00ba BREAK  A[LOOP:2: B:21:0x007f->B:33:0x00b5], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:32:0x00b3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:33:0x00b5 A[LOOP:2: B:21:0x007f->B:33:0x00b5, LOOP_END] */
    public void b(int i, int i2, ArrayList arrayList, e7 e7Var, et0 et0Var, boolean z, boolean z2, int i3, int i4) {
        ArrayList arrayList2;
        x21 x21Var;
        byte b;
        x21 x21Var2;
        byte b2;
        y21 y21Var = (y21) this.e;
        Object obj = this.c;
        x21 x21Var3 = (x21) obj;
        ArrayList arrayList3 = (ArrayList) this.g;
        ArrayList arrayList4 = (ArrayList) this.f;
        e7 e7Var2 = (e7) this.d;
        this.d = e7Var;
        int size = arrayList.size();
        for (int i5 = 0; i5 < size; i5++) {
            ht0 ht0Var = (ht0) arrayList.get(i5);
            int size2 = ht0Var.b.size();
            int i6 = 0;
            while (i6 < size2) {
                ((pf1) ht0Var.b.get(i6)).j();
                i6++;
                obj = obj;
            }
        }
        Object obj2 = obj;
        if (x21Var3.i()) {
            c();
            return;
        }
        boolean z3 = z || !z2;
        Object[] objArr = x21Var3.b;
        long[] jArr = x21Var3.a;
        int length = jArr.length - 2;
        int i7 = 8;
        boolean z4 = z3;
        if (length >= 0) {
            int i8 = 0;
            while (true) {
                long j = jArr[i8];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i9 = 8 - ((~(i8 - length)) >>> 31);
                    int i10 = 0;
                    while (i10 < i9) {
                        if ((j & 255) < 128) {
                            y21Var.a(objArr[(i8 << 3) + i10]);
                        }
                        j >>= i7;
                        i10++;
                        i7 = i7;
                    }
                    if (i9 != i7) {
                        break;
                    }
                    if (i8 != length) {
                        break;
                    }
                    i8++;
                    i7 = 8;
                } else if (i8 != length) {
                    break;
                    break;
                } else {
                    i8++;
                    i7 = 8;
                }
            }
        }
        int size3 = arrayList.size();
        for (int i11 = 0; i11 < size3; i11++) {
            ht0 ht0Var2 = (ht0) arrayList.get(i11);
            Object obj3 = ht0Var2.g;
            List list = ht0Var2.b;
            y21Var.l(obj3);
            int size4 = list.size();
            for (int i12 = 0; i12 < size4; i12++) {
                ((pf1) list.get(i12)).j();
            }
            hz1.x(((x21) obj2).l(ht0Var2.g));
        }
        int[] iArr = new int[1];
        ArrayList arrayList5 = this.b;
        ArrayList arrayList6 = this.a;
        if (z4 && e7Var2 != null) {
            if (arrayList6.isEmpty()) {
                b2 = 0;
            } else {
                if (arrayList6.size() > 1) {
                    so.Y(arrayList6, new ds0(e7Var2, (byte) 2));
                }
                if (arrayList6.size() > 0) {
                    ht0 ht0Var3 = (ht0) arrayList6.get(0);
                    e(iArr, ht0Var3);
                    Object objG = x21Var3.g(ht0Var3.g);
                    objG.getClass();
                    hz1.x(objG);
                    ht0Var3.a(0);
                    throw null;
                }
                b2 = 0;
                Arrays.fill(iArr, 0, 1, 0);
            }
            if (!arrayList5.isEmpty()) {
                if (arrayList5.size() > 1) {
                    so.Y(arrayList5, new ds0(e7Var2, b2));
                }
                if (arrayList5.size() > 0) {
                    ht0 ht0Var4 = (ht0) arrayList5.get(b2);
                    e(iArr, ht0Var4);
                    Object objG2 = x21Var3.g(ht0Var4.g);
                    objG2.getClass();
                    hz1.x(objG2);
                    ht0Var4.a(b2);
                    throw null;
                }
                Arrays.fill(iArr, (int) b2, 1, (int) b2);
            }
        }
        Object[] objArr2 = y21Var.b;
        long[] jArr2 = y21Var.a;
        int length2 = jArr2.length - 2;
        if (length2 >= 0) {
            x21 x21Var4 = x21Var3;
            int i13 = 0;
            while (true) {
                long j2 = jArr2[i13];
                long[] jArr3 = jArr2;
                arrayList2 = arrayList5;
                if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i14 = 8 - ((~(i13 - length2)) >>> 31);
                    long j3 = j2;
                    int i15 = 0;
                    while (i15 < i14) {
                        if ((j3 & 255) < 128) {
                            x21Var2 = x21Var4;
                            hz1.x(x21Var2.g(objArr2[(i13 << 3) + i15]));
                        } else {
                            x21Var2 = x21Var4;
                        }
                        j3 >>= 8;
                        i15++;
                        x21Var4 = x21Var2;
                    }
                    x21Var = x21Var4;
                    if (i14 != 8) {
                        break;
                    }
                } else {
                    x21Var = x21Var4;
                }
                if (i13 == length2) {
                    break;
                }
                i13++;
                x21Var4 = x21Var;
                arrayList5 = arrayList2;
                jArr2 = jArr3;
            }
        } else {
            arrayList2 = arrayList5;
            x21Var = x21Var3;
        }
        if (arrayList4.isEmpty()) {
            b = 1;
        } else {
            if (arrayList4.size() > 1) {
                so.Y(arrayList4, new ds0(e7Var, (byte) 3));
            }
            int size5 = arrayList4.size();
            for (int i16 = 0; i16 < size5; i16++) {
                ht0 ht0Var5 = (ht0) arrayList4.get(i16);
                Object objG3 = x21Var.g(ht0Var5.g);
                objG3.getClass();
                hz1.x(objG3);
                ht0Var5.c((z ? (int) (((ht0) oo.g0(arrayList)).a(0) & 4294967295L) : 0) - e(iArr, ht0Var5), i, i2);
                if (z4) {
                    d(ht0Var5, true);
                    throw null;
                }
            }
            b = 1;
            Arrays.fill(iArr, 0, 1, 0);
        }
        if (!arrayList3.isEmpty()) {
            if (arrayList3.size() > b) {
                so.Y(arrayList3, new ds0(e7Var, b));
            }
            int size6 = arrayList3.size();
            for (int i17 = 0; i17 < size6; i17++) {
                ht0 ht0Var6 = (ht0) arrayList3.get(i17);
                Object objG4 = x21Var.g(ht0Var6.g);
                objG4.getClass();
                hz1.x(objG4);
                ht0Var6.c((0 - ht0Var6.l) + e(iArr, ht0Var6), i, i2);
                if (z4) {
                    d(ht0Var6, true);
                    throw null;
                }
            }
        }
        Collections.reverse(arrayList4);
        arrayList.addAll(0, arrayList4);
        arrayList.addAll(arrayList3);
        arrayList6.clear();
        arrayList2.clear();
        arrayList4.clear();
        arrayList3.clear();
        y21Var.b();
    }

    /* JADX WARN: Code duplicated, block: B:17:0x004a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:18:0x004c A[LOOP:0: B:7:0x0015->B:18:0x004c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:22:0x004f A[EDGE_INSN: B:22:0x004f->B:19:0x004f BREAK  A[LOOP:0: B:7:0x0015->B:18:0x004c], SYNTHETIC] */
    public void c() {
        x21 x21Var = (x21) this.c;
        if (x21Var.j()) {
            Object[] objArr = x21Var.c;
            long[] jArr = x21Var.a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i = 0;
                while (true) {
                    long j = jArr[i];
                    if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                        if (i != length) {
                            break;
                            break;
                        }
                        i++;
                    } else {
                        int i2 = 8 - ((~(i - length)) >>> 31);
                        for (int i3 = 0; i3 < i2; i3++) {
                            if ((255 & j) < 128) {
                                hz1.x(objArr[(i << 3) + i3]);
                                throw null;
                            }
                            j >>= 8;
                        }
                        if (i2 != 8) {
                            break;
                        } else if (i != length) {
                            break;
                        } else {
                            i++;
                        }
                    }
                }
            }
            x21Var.a();
        }
    }

    public void d(ht0 ht0Var, boolean z) {
        Object objG = ((x21) this.c).g(ht0Var.g);
        objG.getClass();
        hz1.x(objG);
        throw null;
    }
}
