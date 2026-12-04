package defpackage;

import android.content.res.TypedArray;
import android.media.MediaDrm;
import android.media.MediaMetadataRetriever;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcelable;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import es.uma.seguridad.appbase.MainActivity;
import es.uma.seguridad.appbase.R;
import es.uma.seguridad.appbase.modelo.EstadoUi;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.ListIterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class dc0 {
    public final xb0 A;
    public final wg B;
    public ke C;
    public ke D;
    public ke E;
    public ArrayDeque F;
    public boolean G;
    public boolean H;
    public boolean I;
    public boolean J;
    public boolean K;
    public ArrayList L;
    public ArrayList M;
    public ArrayList N;
    public fc0 O;
    public final y4 P;
    public boolean b;
    public ArrayList e;
    public u81 g;
    public final vb0 j;
    public final ArrayList n;
    public final sk0 o;
    public final CopyOnWriteArrayList p;
    public final tb0 q;
    public final tb0 r;
    public final tb0 s;
    public final tb0 t;
    public final wb0 u;
    public int v;
    public qb0 w;
    public d91 x;
    public ob0 y;
    public ob0 z;
    public final ArrayList a = new ArrayList();
    public final a4 c = new a4((byte) 3);
    public ArrayList d = new ArrayList();
    public final sb0 f = new sb0(this);
    public pg h = null;
    public boolean i = false;
    public final AtomicInteger k = new AtomicInteger();
    public final Map l = Collections.synchronizedMap(new HashMap());
    public final Map m = Collections.synchronizedMap(new HashMap());

    /* JADX WARN: Type inference failed for: r0v16, types: [tb0] */
    /* JADX WARN: Type inference failed for: r0v17, types: [tb0] */
    /* JADX WARN: Type inference failed for: r0v18, types: [tb0] */
    /* JADX WARN: Type inference failed for: r0v19, types: [tb0] */
    public dc0() {
        final byte b = 0;
        this.j = new vb0(this, b);
        Collections.synchronizedMap(new HashMap());
        this.n = new ArrayList();
        this.o = new sk0(this);
        this.p = new CopyOnWriteArrayList();
        this.q = new hu(this) { // from class: tb0
            public final /* synthetic */ dc0 b;

            {
                this.b = this;
            }

            @Override // defpackage.hu
            public final void accept(Object obj) {
                byte b2 = b;
                dc0 dc0Var = this.b;
                switch (b2) {
                    case 0:
                        if (dc0Var.L()) {
                            dc0Var.i(false);
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        if (dc0Var.L() && num.intValue() == 80) {
                            dc0Var.m(false);
                            break;
                        }
                        break;
                    case 2:
                        w11 w11Var = (w11) obj;
                        if (dc0Var.L()) {
                            boolean z = w11Var.a;
                            dc0Var.n(false);
                        }
                        break;
                    default:
                        lf1 lf1Var = (lf1) obj;
                        if (dc0Var.L()) {
                            boolean z2 = lf1Var.a;
                            dc0Var.s(false);
                        }
                        break;
                }
            }
        };
        final byte b2 = 1;
        this.r = new hu(this) { // from class: tb0
            public final /* synthetic */ dc0 b;

            {
                this.b = this;
            }

            @Override // defpackage.hu
            public final void accept(Object obj) {
                byte b3 = b2;
                dc0 dc0Var = this.b;
                switch (b3) {
                    case 0:
                        if (dc0Var.L()) {
                            dc0Var.i(false);
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        if (dc0Var.L() && num.intValue() == 80) {
                            dc0Var.m(false);
                            break;
                        }
                        break;
                    case 2:
                        w11 w11Var = (w11) obj;
                        if (dc0Var.L()) {
                            boolean z = w11Var.a;
                            dc0Var.n(false);
                        }
                        break;
                    default:
                        lf1 lf1Var = (lf1) obj;
                        if (dc0Var.L()) {
                            boolean z2 = lf1Var.a;
                            dc0Var.s(false);
                        }
                        break;
                }
            }
        };
        final byte b3 = 2;
        this.s = new hu(this) { // from class: tb0
            public final /* synthetic */ dc0 b;

            {
                this.b = this;
            }

            @Override // defpackage.hu
            public final void accept(Object obj) {
                byte b4 = b3;
                dc0 dc0Var = this.b;
                switch (b4) {
                    case 0:
                        if (dc0Var.L()) {
                            dc0Var.i(false);
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        if (dc0Var.L() && num.intValue() == 80) {
                            dc0Var.m(false);
                            break;
                        }
                        break;
                    case 2:
                        w11 w11Var = (w11) obj;
                        if (dc0Var.L()) {
                            boolean z = w11Var.a;
                            dc0Var.n(false);
                        }
                        break;
                    default:
                        lf1 lf1Var = (lf1) obj;
                        if (dc0Var.L()) {
                            boolean z2 = lf1Var.a;
                            dc0Var.s(false);
                        }
                        break;
                }
            }
        };
        final byte b4 = 3;
        this.t = new hu(this) { // from class: tb0
            public final /* synthetic */ dc0 b;

            {
                this.b = this;
            }

            @Override // defpackage.hu
            public final void accept(Object obj) {
                byte b5 = b4;
                dc0 dc0Var = this.b;
                switch (b5) {
                    case 0:
                        if (dc0Var.L()) {
                            dc0Var.i(false);
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        if (dc0Var.L() && num.intValue() == 80) {
                            dc0Var.m(false);
                            break;
                        }
                        break;
                    case 2:
                        w11 w11Var = (w11) obj;
                        if (dc0Var.L()) {
                            boolean z = w11Var.a;
                            dc0Var.n(false);
                        }
                        break;
                    default:
                        lf1 lf1Var = (lf1) obj;
                        if (dc0Var.L()) {
                            boolean z2 = lf1Var.a;
                            dc0Var.s(false);
                        }
                        break;
                }
            }
        };
        this.u = new wb0(this);
        this.v = -1;
        this.A = new xb0(this);
        this.B = new wg((byte) 22);
        this.F = new ArrayDeque();
        this.P = new y4(this, (byte) 7);
    }

    public static HashSet E(pg pgVar) {
        HashSet hashSet = new HashSet();
        for (int i = 0; i < pgVar.a.size(); i++) {
            ob0 ob0Var = ((mc0) pgVar.a.get(i)).b;
            if (ob0Var != null && pgVar.g) {
                hashSet.add(ob0Var);
            }
        }
        return hashSet;
    }

    public static boolean J(int i) {
        return Log.isLoggable("FragmentManager", i);
    }

    public static boolean K(ob0 ob0Var) {
        ArrayList arrayListT = ob0Var.A.c.t();
        int size = arrayListT.size();
        boolean zK = false;
        int i = 0;
        while (i < size) {
            Object obj = arrayListT.get(i);
            i++;
            ob0 ob0Var2 = (ob0) obj;
            if (ob0Var2 != null) {
                zK = K(ob0Var2);
            }
            if (zK) {
                return true;
            }
        }
        return false;
    }

    public static boolean M(ob0 ob0Var) {
        if (ob0Var == null) {
            return true;
        }
        if (ob0Var.I) {
            return ob0Var.y == null || M(ob0Var.B);
        }
        return false;
    }

    public static boolean N(ob0 ob0Var) {
        if (ob0Var == null) {
            return true;
        }
        dc0 dc0Var = ob0Var.y;
        return ob0Var == dc0Var.z && N(dc0Var.y);
    }

    public static void d0(ob0 ob0Var) {
        if (J(2)) {
            Log.v("FragmentManager", "show: " + ob0Var);
        }
        if (ob0Var.F) {
            ob0Var.F = false;
            ob0Var.O = !ob0Var.O;
        }
    }

    /* JADX WARN: Code duplicated, block: B:111:0x021c A[PHI: r15
  0x021c: PHI (r15v20 char) = (r15v19 char), (r15v22 char) binds: [B:103:0x0209, B:107:0x0213] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:63:0x0164  */
    public final void A(ArrayList arrayList, ArrayList arrayList2, int i, int i2) {
        boolean z;
        int i3;
        boolean z2;
        boolean z3;
        int i4;
        a4 a4Var = this.c;
        ArrayList arrayList3 = this.n;
        boolean z4 = ((pg) arrayList.get(i)).o;
        ArrayList arrayList4 = this.N;
        if (arrayList4 == null) {
            this.N = new ArrayList();
        } else {
            arrayList4.clear();
        }
        this.N.addAll(a4Var.u());
        ob0 ob0Var = this.z;
        int i5 = i;
        boolean z5 = false;
        while (i5 < i2) {
            pg pgVar = (pg) arrayList.get(i5);
            boolean zBooleanValue = ((Boolean) arrayList2.get(i5)).booleanValue();
            ArrayList arrayList5 = this.N;
            if (zBooleanValue) {
                z = z4;
                i3 = i5;
                z2 = z5;
                int i6 = 1;
                ArrayList arrayList6 = pgVar.a;
                int size = arrayList6.size() - 1;
                while (size >= 0) {
                    mc0 mc0Var = (mc0) arrayList6.get(size);
                    int i7 = mc0Var.a;
                    if (i7 != i6) {
                        if (i7 != 3) {
                            switch (i7) {
                                case 6:
                                    arrayList5.add(mc0Var.b);
                                    break;
                                case EstadoUi.Error.$stable /* 8 */:
                                    ob0Var = null;
                                    break;
                                case 9:
                                    ob0Var = mc0Var.b;
                                    break;
                                case 10:
                                    mc0Var.i = mc0Var.h;
                                    break;
                            }
                        } else {
                            arrayList5.add(mc0Var.b);
                        }
                        size--;
                        i6 = 1;
                    }
                    arrayList5.remove(mc0Var.b);
                    size--;
                    i6 = 1;
                }
            } else {
                ArrayList arrayList7 = pgVar.a;
                int i8 = 0;
                while (i8 < arrayList7.size()) {
                    mc0 mc0Var2 = (mc0) arrayList7.get(i8);
                    boolean z6 = z4;
                    int i9 = mc0Var2.a;
                    int i10 = i5;
                    int i11 = 1;
                    if (i9 != 1) {
                        z3 = z5;
                        if (i9 != 2) {
                            if (i9 == 3 || i9 == 6) {
                                arrayList5.remove(mc0Var2.b);
                                ob0 ob0Var2 = mc0Var2.b;
                                if (ob0Var2 == ob0Var) {
                                    arrayList7.add(i8, new mc0(9, ob0Var2));
                                    i8++;
                                    ob0Var = null;
                                }
                            } else if (i9 == 7) {
                                i11 = 1;
                            } else if (i9 == 8) {
                                arrayList7.add(i8, new mc0(9, ob0Var, 0));
                                mc0Var2.c = true;
                                i8++;
                                ob0Var = mc0Var2.b;
                            }
                            i11 = 1;
                        } else {
                            ob0 ob0Var3 = mc0Var2.b;
                            int i12 = ob0Var3.D;
                            int size2 = arrayList5.size() - 1;
                            boolean z7 = false;
                            while (size2 >= 0) {
                                int i13 = size2;
                                ob0 ob0Var4 = (ob0) arrayList5.get(size2);
                                if (ob0Var4.D != i12) {
                                    i12 = i12;
                                } else if (ob0Var4 == ob0Var3) {
                                    i12 = i12;
                                    z7 = true;
                                } else {
                                    if (ob0Var4 == ob0Var) {
                                        arrayList7.add(i8, new mc0(9, ob0Var4, 0));
                                        i8++;
                                        i4 = 0;
                                        ob0Var = null;
                                    } else {
                                        i4 = 0;
                                    }
                                    mc0 mc0Var3 = new mc0(3, ob0Var4, i4);
                                    mc0Var3.d = mc0Var2.d;
                                    mc0Var3.f = mc0Var2.f;
                                    mc0Var3.e = mc0Var2.e;
                                    mc0Var3.g = mc0Var2.g;
                                    arrayList7.add(i8, mc0Var3);
                                    arrayList5.remove(ob0Var4);
                                    i8++;
                                    ob0Var = ob0Var;
                                }
                                size2 = i13 - 1;
                                i12 = i12;
                            }
                            i11 = 1;
                            if (z7) {
                                arrayList7.remove(i8);
                                i8--;
                            } else {
                                mc0Var2.a = 1;
                                mc0Var2.c = true;
                                arrayList5.add(ob0Var3);
                            }
                        }
                        i8 += i11;
                        z4 = z6;
                        i5 = i10;
                        z5 = z3;
                    } else {
                        z3 = z5;
                    }
                    arrayList5.add(mc0Var2.b);
                    i8 += i11;
                    z4 = z6;
                    i5 = i10;
                    z5 = z3;
                }
                z = z4;
                i3 = i5;
                z2 = z5;
            }
            z5 = z2 || pgVar.g;
            i5 = i3 + 1;
            z4 = z;
        }
        boolean z8 = z4;
        boolean z9 = z5;
        this.N.clear();
        if (!z8 && this.v >= 1) {
            for (int i14 = i; i14 < i2; i14++) {
                ArrayList arrayList8 = ((pg) arrayList.get(i14)).a;
                int size3 = arrayList8.size();
                int i15 = 0;
                while (i15 < size3) {
                    Object obj = arrayList8.get(i15);
                    i15++;
                    ob0 ob0Var5 = ((mc0) obj).b;
                    if (ob0Var5 != null && ob0Var5.y != null) {
                        a4Var.x(g(ob0Var5));
                    }
                }
            }
        }
        String str = "Unknown cmd: ";
        int i16 = i;
        while (i16 < i2) {
            pg pgVar2 = (pg) arrayList.get(i16);
            if (((Boolean) arrayList2.get(i16)).booleanValue()) {
                pgVar2.c(-1);
                dc0 dc0Var = pgVar2.q;
                ArrayList arrayList9 = pgVar2.a;
                boolean z10 = true;
                for (int size4 = arrayList9.size() - 1; size4 >= 0; size4--) {
                    mc0 mc0Var4 = (mc0) arrayList9.get(size4);
                    ob0 ob0Var6 = mc0Var4.b;
                    if (ob0Var6 != null) {
                        if (ob0Var6.N != null) {
                            ob0Var6.c().a = z10;
                        }
                        int i17 = pgVar2.f;
                        char c = 8194;
                        char c2 = 4097;
                        if (i17 != 4097) {
                            if (i17 != 8194) {
                                c = 4100;
                                if (i17 != 8197) {
                                    c2 = 4099;
                                    if (i17 != 4099) {
                                        c = i17 != 4100 ? (char) 0 : (char) 8197;
                                    } else {
                                        c = c2;
                                    }
                                }
                            } else {
                                c = c2;
                            }
                        }
                        if (ob0Var6.N != null || c != 0) {
                            ob0Var6.c();
                            ob0Var6.N.getClass();
                        }
                        ob0Var6.c();
                        ob0Var6.N.getClass();
                    }
                    switch (mc0Var4.a) {
                        case 1:
                            ob0Var6.G(mc0Var4.d, mc0Var4.e, mc0Var4.f, mc0Var4.g);
                            z10 = true;
                            dc0Var.Z(ob0Var6, true);
                            dc0Var.U(ob0Var6);
                            break;
                        case 2:
                        default:
                            throw new IllegalArgumentException(str + mc0Var4.a);
                        case 3:
                            ob0Var6.G(mc0Var4.d, mc0Var4.e, mc0Var4.f, mc0Var4.g);
                            dc0Var.a(ob0Var6);
                            z10 = true;
                            break;
                        case 4:
                            ob0Var6.G(mc0Var4.d, mc0Var4.e, mc0Var4.f, mc0Var4.g);
                            d0(ob0Var6);
                            z10 = true;
                            break;
                        case 5:
                            ob0Var6.G(mc0Var4.d, mc0Var4.e, mc0Var4.f, mc0Var4.g);
                            dc0Var.Z(ob0Var6, true);
                            dc0Var.I(ob0Var6);
                            z10 = true;
                            break;
                        case 6:
                            ob0Var6.G(mc0Var4.d, mc0Var4.e, mc0Var4.f, mc0Var4.g);
                            dc0Var.c(ob0Var6);
                            z10 = true;
                            break;
                        case 7:
                            ob0Var6.G(mc0Var4.d, mc0Var4.e, mc0Var4.f, mc0Var4.g);
                            dc0Var.Z(ob0Var6, true);
                            dc0Var.h(ob0Var6);
                            z10 = true;
                            break;
                        case EstadoUi.Error.$stable /* 8 */:
                            dc0Var.b0(null);
                            z10 = true;
                            break;
                        case 9:
                            dc0Var.b0(ob0Var6);
                            z10 = true;
                            break;
                        case 10:
                            dc0Var.a0(ob0Var6, mc0Var4.h);
                            z10 = true;
                            break;
                    }
                }
            } else {
                pgVar2.c(1);
                dc0 dc0Var2 = pgVar2.q;
                ArrayList arrayList10 = pgVar2.a;
                int size5 = arrayList10.size();
                int i18 = 0;
                while (i18 < size5) {
                    mc0 mc0Var5 = (mc0) arrayList10.get(i18);
                    ob0 ob0Var7 = mc0Var5.b;
                    if (ob0Var7 != null) {
                        if (ob0Var7.N != null) {
                            ob0Var7.c().a = false;
                        }
                        int i19 = pgVar2.f;
                        if (ob0Var7.N != null || i19 != 0) {
                            ob0Var7.c();
                            ob0Var7.N.getClass();
                        }
                        ob0Var7.c();
                        ob0Var7.N.getClass();
                    }
                    switch (mc0Var5.a) {
                        case 1:
                            ob0Var7.G(mc0Var5.d, mc0Var5.e, mc0Var5.f, mc0Var5.g);
                            dc0Var2.Z(ob0Var7, false);
                            dc0Var2.a(ob0Var7);
                            i18++;
                            str = str;
                            break;
                        case 2:
                        default:
                            throw new IllegalArgumentException(str + mc0Var5.a);
                        case 3:
                            ob0Var7.G(mc0Var5.d, mc0Var5.e, mc0Var5.f, mc0Var5.g);
                            dc0Var2.U(ob0Var7);
                            i18++;
                            str = str;
                            break;
                        case 4:
                            ob0Var7.G(mc0Var5.d, mc0Var5.e, mc0Var5.f, mc0Var5.g);
                            dc0Var2.I(ob0Var7);
                            i18++;
                            str = str;
                            break;
                        case 5:
                            ob0Var7.G(mc0Var5.d, mc0Var5.e, mc0Var5.f, mc0Var5.g);
                            dc0Var2.Z(ob0Var7, false);
                            d0(ob0Var7);
                            i18++;
                            str = str;
                            break;
                        case 6:
                            ob0Var7.G(mc0Var5.d, mc0Var5.e, mc0Var5.f, mc0Var5.g);
                            dc0Var2.h(ob0Var7);
                            i18++;
                            str = str;
                            break;
                        case 7:
                            ob0Var7.G(mc0Var5.d, mc0Var5.e, mc0Var5.f, mc0Var5.g);
                            dc0Var2.Z(ob0Var7, false);
                            dc0Var2.c(ob0Var7);
                            i18++;
                            str = str;
                            break;
                        case EstadoUi.Error.$stable /* 8 */:
                            dc0Var2.b0(ob0Var7);
                            i18++;
                            str = str;
                            break;
                        case 9:
                            dc0Var2.b0(null);
                            i18++;
                            str = str;
                            break;
                        case 10:
                            dc0Var2.a0(ob0Var7, mc0Var5.i);
                            i18++;
                            str = str;
                            break;
                    }
                }
            }
            i16++;
            str = str;
        }
        boolean zBooleanValue2 = ((Boolean) arrayList2.get(i2 - 1)).booleanValue();
        if (z9 && !arrayList3.isEmpty()) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int size6 = arrayList.size();
            int i20 = 0;
            while (i20 < size6) {
                Object obj2 = arrayList.get(i20);
                i20++;
                linkedHashSet.addAll(E((pg) obj2));
            }
            if (this.h == null) {
                int size7 = arrayList3.size();
                int i21 = 0;
                while (i21 < size7) {
                    Object obj3 = arrayList3.get(i21);
                    i21++;
                    if (obj3 != null) {
                        h81.m();
                        return;
                    }
                    Iterator it = linkedHashSet.iterator();
                    if (it.hasNext()) {
                        throw null;
                    }
                }
                int size8 = arrayList3.size();
                int i22 = 0;
                while (i22 < size8) {
                    Object obj4 = arrayList3.get(i22);
                    i22++;
                    if (obj4 != null) {
                        h81.m();
                        return;
                    }
                    Iterator it2 = linkedHashSet.iterator();
                    if (it2.hasNext()) {
                        throw null;
                    }
                }
            }
        }
        for (int i23 = i; i23 < i2; i23++) {
            pg pgVar3 = (pg) arrayList.get(i23);
            if (zBooleanValue2) {
                for (int size9 = pgVar3.a.size() - 1; size9 >= 0; size9--) {
                    ob0 ob0Var8 = ((mc0) pgVar3.a.get(size9)).b;
                    if (ob0Var8 != null) {
                        g(ob0Var8).j();
                    }
                }
            } else {
                ArrayList arrayList11 = pgVar3.a;
                int size10 = arrayList11.size();
                int i24 = 0;
                while (i24 < size10) {
                    Object obj5 = arrayList11.get(i24);
                    i24++;
                    ob0 ob0Var9 = ((mc0) obj5).b;
                    if (ob0Var9 != null) {
                        g(ob0Var9).j();
                    }
                }
            }
        }
        P(this.v, true);
        int i25 = i;
        for (bz bzVar : f(arrayList, i25, i2)) {
            bzVar.e = zBooleanValue2;
            synchronized (bzVar.b) {
                bzVar.e();
                ArrayList arrayList12 = bzVar.b;
                ListIterator listIterator = arrayList12.listIterator(arrayList12.size());
                if (listIterator.hasPrevious()) {
                    throw null;
                }
                bzVar.f = false;
            }
            bzVar.b();
        }
        while (i25 < i2) {
            pg pgVar4 = (pg) arrayList.get(i25);
            if (((Boolean) arrayList2.get(i25)).booleanValue() && pgVar4.s >= 0) {
                pgVar4.s = -1;
            }
            if (pgVar4.p != null) {
                for (int i26 = 0; i26 < pgVar4.p.size(); i26++) {
                    ((Runnable) pgVar4.p.get(i26)).run();
                }
                pgVar4.p = null;
            }
            i25++;
        }
        if (!z9 || arrayList3.size() <= 0) {
            return;
        }
        arrayList3.get(0).getClass();
        h81.m();
    }

    public final ob0 B(int i) {
        a4 a4Var = this.c;
        ArrayList arrayList = (ArrayList) a4Var.f;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ob0 ob0Var = (ob0) arrayList.get(size);
            if (ob0Var != null && ob0Var.C == i) {
                return ob0Var;
            }
        }
        for (jc0 jc0Var : ((HashMap) a4Var.g).values()) {
            if (jc0Var != null) {
                ob0 ob0Var2 = jc0Var.c;
                if (ob0Var2.C == i) {
                    return ob0Var2;
                }
            }
        }
        return null;
    }

    public final ob0 C(String str) {
        a4 a4Var = this.c;
        ArrayList arrayList = (ArrayList) a4Var.f;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ob0 ob0Var = (ob0) arrayList.get(size);
            if (ob0Var != null && str.equals(ob0Var.E)) {
                return ob0Var;
            }
        }
        for (jc0 jc0Var : ((HashMap) a4Var.g).values()) {
            if (jc0Var != null) {
                ob0 ob0Var2 = jc0Var.c;
                if (str.equals(ob0Var2.E)) {
                    return ob0Var2;
                }
            }
        }
        return null;
    }

    public final void D() {
        for (bz bzVar : e()) {
            if (bzVar.f) {
                if (J(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: Forcing postponed operations");
                }
                bzVar.f = false;
                bzVar.b();
            }
        }
    }

    public final ViewGroup F(ob0 ob0Var) {
        ViewGroup viewGroup = ob0Var.K;
        if (viewGroup != null) {
            return viewGroup;
        }
        if (ob0Var.D <= 0 || !this.x.I()) {
            return null;
        }
        View viewH = this.x.H(ob0Var.D);
        if (viewH instanceof ViewGroup) {
            return (ViewGroup) viewH;
        }
        return null;
    }

    public final xb0 G() {
        ob0 ob0Var = this.y;
        return ob0Var != null ? ob0Var.y.G() : this.A;
    }

    public final wg H() {
        ob0 ob0Var = this.y;
        return ob0Var != null ? ob0Var.y.H() : this.B;
    }

    public final void I(ob0 ob0Var) {
        if (J(2)) {
            Log.v("FragmentManager", "hide: " + ob0Var);
        }
        if (ob0Var.F) {
            return;
        }
        ob0Var.F = true;
        ob0Var.O = true ^ ob0Var.O;
        c0(ob0Var);
    }

    public final boolean L() {
        ob0 ob0Var = this.y;
        if (ob0Var == null) {
            return true;
        }
        return ob0Var.p() && this.y.l().L();
    }

    public final boolean O() {
        return this.H || this.I;
    }

    public final void P(int i, boolean z) {
        qb0 qb0Var;
        if (this.w == null && i != -1) {
            dk.t("No activity");
            return;
        }
        if (z || i != this.v) {
            this.v = i;
            a4 a4Var = this.c;
            HashMap map = (HashMap) a4Var.g;
            ArrayList arrayList = (ArrayList) a4Var.f;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                jc0 jc0Var = (jc0) map.get(((ob0) obj).j);
                if (jc0Var != null) {
                    jc0Var.j();
                }
            }
            for (jc0 jc0Var2 : map.values()) {
                if (jc0Var2 != null) {
                    jc0Var2.j();
                    ob0 ob0Var = jc0Var2.c;
                    if (ob0Var.q && !ob0Var.r()) {
                        a4Var.y(jc0Var2);
                    }
                }
            }
            e0();
            if (this.G && (qb0Var = this.w) != null && this.v == 7) {
                qb0Var.J.invalidateOptionsMenu();
                this.G = false;
            }
        }
    }

    public final void Q() {
        if (this.w == null) {
            return;
        }
        this.H = false;
        this.I = false;
        this.O.g = false;
        for (ob0 ob0Var : this.c.u()) {
            if (ob0Var != null) {
                ob0Var.A.Q();
            }
        }
    }

    public final boolean R() {
        return S(-1, 0);
    }

    public final boolean S(int i, int i2) {
        z(false);
        y(true);
        ob0 ob0Var = this.z;
        if (ob0Var != null && i < 0 && ob0Var.i().R()) {
            return true;
        }
        boolean zT = T(this.L, this.M, i, i2);
        if (zT) {
            this.b = true;
            try {
                V(this.L, this.M);
                d();
            } catch (Throwable th) {
                d();
                throw th;
            }
        }
        g0();
        if (this.K) {
            this.K = false;
            e0();
        }
        ((HashMap) this.c.g).values().removeAll(Collections.singleton(null));
        return zT;
    }

    public final boolean T(ArrayList arrayList, ArrayList arrayList2, int i, int i2) {
        boolean z = (i2 & 1) != 0;
        int size = -1;
        if (!this.d.isEmpty()) {
            if (i < 0) {
                size = z ? 0 : this.d.size() - 1;
            } else {
                int size2 = this.d.size() - 1;
                while (size2 >= 0) {
                    pg pgVar = (pg) this.d.get(size2);
                    if (i >= 0 && i == pgVar.s) {
                        break;
                    }
                    size2--;
                }
                if (size2 < 0) {
                    size = size2;
                } else if (z) {
                    size = size2;
                    while (size > 0) {
                        pg pgVar2 = (pg) this.d.get(size - 1);
                        if (i < 0 || i != pgVar2.s) {
                            break;
                        }
                        size--;
                    }
                } else if (size2 != this.d.size() - 1) {
                    size = size2 + 1;
                }
            }
        }
        if (size < 0) {
            return false;
        }
        for (int size3 = this.d.size() - 1; size3 >= size; size3--) {
            arrayList.add((pg) this.d.remove(size3));
            arrayList2.add(Boolean.TRUE);
        }
        return true;
    }

    public final void U(ob0 ob0Var) {
        if (J(2)) {
            Log.v("FragmentManager", "remove: " + ob0Var + " nesting=" + ob0Var.x);
        }
        boolean zR = ob0Var.r();
        if (ob0Var.G && zR) {
            return;
        }
        a4 a4Var = this.c;
        synchronized (((ArrayList) a4Var.f)) {
            ((ArrayList) a4Var.f).remove(ob0Var);
        }
        ob0Var.p = false;
        if (K(ob0Var)) {
            this.G = true;
        }
        ob0Var.q = true;
        c0(ob0Var);
    }

    public final void V(ArrayList arrayList, ArrayList arrayList2) {
        if (arrayList.isEmpty()) {
            return;
        }
        if (arrayList.size() != arrayList2.size()) {
            dk.t("Internal error with the back stack records");
            return;
        }
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i < size) {
            if (!((pg) arrayList.get(i)).o) {
                if (i2 != i) {
                    A(arrayList, arrayList2, i2, i);
                }
                i2 = i + 1;
                if (((Boolean) arrayList2.get(i)).booleanValue()) {
                    while (i2 < size && ((Boolean) arrayList2.get(i2)).booleanValue() && !((pg) arrayList.get(i2)).o) {
                        i2++;
                    }
                }
                A(arrayList, arrayList2, i, i2);
                i = i2 - 1;
            }
            i++;
        }
        if (i2 != size) {
            A(arrayList, arrayList2, i2, size);
        }
    }

    public final void W(Bundle bundle) {
        sk0 sk0Var;
        int i;
        Bundle bundle2;
        jc0 jc0Var;
        Bundle bundle3;
        Bundle bundle4;
        for (String str : bundle.keySet()) {
            if (str.startsWith("result_") && (bundle4 = bundle.getBundle(str)) != null) {
                bundle4.setClassLoader(this.w.G.getClassLoader());
                this.m.put(str.substring(7), bundle4);
            }
        }
        HashMap map = new HashMap();
        for (String str2 : bundle.keySet()) {
            if (str2.startsWith("fragment_") && (bundle3 = bundle.getBundle(str2)) != null) {
                bundle3.setClassLoader(this.w.G.getClassLoader());
                map.put(str2.substring(9), bundle3);
            }
        }
        a4 a4Var = this.c;
        HashMap map2 = (HashMap) a4Var.h;
        HashMap map3 = (HashMap) a4Var.g;
        map2.clear();
        map2.putAll(map);
        ec0 ec0Var = (ec0) bundle.getParcelable("state");
        if (ec0Var == null) {
            return;
        }
        map3.clear();
        ArrayList arrayList = ec0Var.f;
        int size = arrayList.size();
        int i2 = 0;
        while (true) {
            sk0Var = this.o;
            int i3 = 2;
            if (i2 >= size) {
                break;
            }
            Object obj = arrayList.get(i2);
            i2++;
            Bundle bundleC = a4Var.C((String) obj, null);
            if (bundleC != null) {
                ob0 ob0Var = (ob0) this.O.b.get(((ic0) bundleC.getParcelable("state")).g);
                if (ob0Var != null) {
                    if (J(2)) {
                        Log.v("FragmentManager", "restoreSaveState: re-attaching retained " + ob0Var);
                    }
                    jc0Var = new jc0(sk0Var, a4Var, ob0Var, bundleC);
                    bundle2 = bundleC;
                } else {
                    i3 = 2;
                    bundle2 = bundleC;
                    jc0Var = new jc0(this.o, this.c, this.w.G.getClassLoader(), G(), bundleC);
                }
                ob0 ob0Var2 = jc0Var.c;
                ob0Var2.g = bundle2;
                ob0Var2.y = this;
                if (J(i3)) {
                    Log.v("FragmentManager", "restoreSaveState: active (" + ob0Var2.j + "): " + ob0Var2);
                }
                jc0Var.l(this.w.G.getClassLoader());
                a4Var.x(jc0Var);
                jc0Var.e = this.v;
            }
        }
        fc0 fc0Var = this.O;
        fc0Var.getClass();
        ArrayList arrayList2 = new ArrayList(fc0Var.b.values());
        int size2 = arrayList2.size();
        int i4 = 0;
        while (i4 < size2) {
            Object obj2 = arrayList2.get(i4);
            i4++;
            ob0 ob0Var3 = (ob0) obj2;
            if (map3.get(ob0Var3.j) == null) {
                if (J(2)) {
                    Log.v("FragmentManager", "Discarding retained Fragment " + ob0Var3 + " that was not found in the set of active Fragments " + ec0Var.f);
                }
                this.O.h(ob0Var3);
                ob0Var3.y = this;
                jc0 jc0Var2 = new jc0(sk0Var, a4Var, ob0Var3);
                jc0Var2.e = 1;
                jc0Var2.j();
                ob0Var3.q = true;
                jc0Var2.j();
            }
        }
        ArrayList arrayList3 = ec0Var.g;
        ((ArrayList) a4Var.f).clear();
        if (arrayList3 != null) {
            int size3 = arrayList3.size();
            int i5 = 0;
            while (i5 < size3) {
                Object obj3 = arrayList3.get(i5);
                i5++;
                String str3 = (String) obj3;
                ob0 ob0VarJ = a4Var.j(str3);
                if (ob0VarJ == null) {
                    dk.t(hz1.m("No instantiated fragment for (", str3, ")"));
                    return;
                }
                if (J(2)) {
                    Log.v("FragmentManager", "restoreSaveState: added (" + str3 + "): " + ob0VarJ);
                }
                a4Var.c(ob0VarJ);
            }
        }
        if (ec0Var.h != null) {
            this.d = new ArrayList(ec0Var.h.length);
            int i6 = 0;
            while (true) {
                qg[] qgVarArr = ec0Var.h;
                if (i6 >= qgVarArr.length) {
                    break;
                }
                qg qgVar = qgVarArr[i6];
                ArrayList arrayList4 = qgVar.g;
                pg pgVar = new pg(this);
                int[] iArr = qgVar.f;
                int i7 = 0;
                int i8 = 0;
                while (i7 < iArr.length) {
                    mc0 mc0Var = new mc0();
                    int i9 = i7 + 1;
                    mc0Var.a = iArr[i7];
                    if (J(2)) {
                        Log.v("FragmentManager", "Instantiate " + pgVar + " op #" + i8 + " base fragment #" + iArr[i9]);
                    }
                    mc0Var.h = iu0.values()[qgVar.h[i8]];
                    mc0Var.i = iu0.values()[qgVar.i[i8]];
                    int i10 = i7 + 2;
                    mc0Var.c = iArr[i9] != 0;
                    int i11 = iArr[i10];
                    mc0Var.d = i11;
                    int i12 = iArr[i7 + 3];
                    mc0Var.e = i12;
                    int i13 = i7 + 5;
                    int i14 = iArr[i7 + 4];
                    mc0Var.f = i14;
                    i7 += 6;
                    int[] iArr2 = iArr;
                    int i15 = iArr2[i13];
                    mc0Var.g = i15;
                    pgVar.b = i11;
                    pgVar.c = i12;
                    pgVar.d = i14;
                    pgVar.e = i15;
                    pgVar.b(mc0Var);
                    i8++;
                    iArr = iArr2;
                }
                pgVar.f = qgVar.j;
                pgVar.h = qgVar.k;
                pgVar.g = true;
                pgVar.i = qgVar.m;
                pgVar.j = qgVar.n;
                pgVar.k = qgVar.o;
                pgVar.l = qgVar.p;
                pgVar.m = qgVar.q;
                pgVar.n = qgVar.r;
                pgVar.o = qgVar.s;
                pgVar.s = qgVar.l;
                for (int i16 = 0; i16 < arrayList4.size(); i16++) {
                    String str4 = (String) arrayList4.get(i16);
                    if (str4 != null) {
                        ((mc0) pgVar.a.get(i16)).b = a4Var.j(str4);
                    }
                }
                pgVar.c(1);
                if (J(2)) {
                    StringBuilder sbQ = hz1.q(i6, "restoreAllState: back stack #", " (index ");
                    sbQ.append(pgVar.s);
                    sbQ.append("): ");
                    sbQ.append(pgVar);
                    Log.v("FragmentManager", sbQ.toString());
                    PrintWriter printWriter = new PrintWriter(new xw0());
                    pgVar.g("  ", printWriter, false);
                    printWriter.close();
                }
                this.d.add(pgVar);
                i6++;
            }
            i = 0;
        } else {
            i = 0;
            this.d = new ArrayList();
        }
        this.k.set(ec0Var.i);
        String str5 = ec0Var.j;
        if (str5 != null) {
            ob0 ob0VarJ2 = a4Var.j(str5);
            this.z = ob0VarJ2;
            r(ob0VarJ2);
        }
        ArrayList arrayList5 = ec0Var.k;
        if (arrayList5 != null) {
            for (int i17 = i; i17 < arrayList5.size(); i17++) {
                this.l.put((String) arrayList5.get(i17), (rg) ec0Var.l.get(i17));
            }
        }
        this.F = new ArrayDeque(ec0Var.m);
    }

    public final Bundle X() {
        int i;
        ArrayList arrayList;
        qg[] qgVarArr;
        Bundle bundle;
        Bundle bundle2 = new Bundle();
        D();
        w();
        z(true);
        this.H = true;
        this.O.g = true;
        a4 a4Var = this.c;
        a4Var.getClass();
        HashMap map = (HashMap) a4Var.g;
        ArrayList arrayList2 = new ArrayList(map.size());
        Iterator it = map.values().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            jc0 jc0Var = (jc0) it.next();
            if (jc0Var != null) {
                ob0 ob0Var = jc0Var.c;
                String str = ob0Var.j;
                Bundle bundle3 = new Bundle();
                ob0 ob0Var2 = jc0Var.c;
                if (ob0Var2.f == -1 && (bundle = ob0Var2.g) != null) {
                    bundle3.putAll(bundle);
                }
                bundle3.putParcelable("state", new ic0(ob0Var2));
                if (ob0Var2.f > -1) {
                    Bundle bundle4 = new Bundle();
                    ob0Var2.B(bundle4);
                    if (!bundle4.isEmpty()) {
                        bundle3.putBundle("savedInstanceState", bundle4);
                    }
                    jc0Var.a.y(ob0Var2, bundle4, false);
                    Bundle bundle5 = new Bundle();
                    ob0Var2.V.q(bundle5);
                    if (!bundle5.isEmpty()) {
                        bundle3.putBundle("registryState", bundle5);
                    }
                    Bundle bundleX = ob0Var2.A.X();
                    if (!bundleX.isEmpty()) {
                        bundle3.putBundle("childFragmentManager", bundleX);
                    }
                    SparseArray<? extends Parcelable> sparseArray = ob0Var2.h;
                    if (sparseArray != null) {
                        bundle3.putSparseParcelableArray("viewState", sparseArray);
                    }
                    Bundle bundle6 = ob0Var2.i;
                    if (bundle6 != null) {
                        bundle3.putBundle("viewRegistryState", bundle6);
                    }
                }
                Bundle bundle7 = ob0Var2.k;
                if (bundle7 != null) {
                    bundle3.putBundle("arguments", bundle7);
                }
                a4Var.C(str, bundle3);
                arrayList2.add(ob0Var.j);
                if (J(2)) {
                    Log.v("FragmentManager", "Saved state of " + ob0Var + ": " + ob0Var.g);
                }
            }
        }
        HashMap map2 = (HashMap) this.c.h;
        if (!map2.isEmpty()) {
            a4 a4Var2 = this.c;
            synchronized (((ArrayList) a4Var2.f)) {
                try {
                    if (((ArrayList) a4Var2.f).isEmpty()) {
                        arrayList = null;
                    } else {
                        arrayList = new ArrayList(((ArrayList) a4Var2.f).size());
                        ArrayList arrayList3 = (ArrayList) a4Var2.f;
                        int size = arrayList3.size();
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj = arrayList3.get(i2);
                            i2++;
                            ob0 ob0Var3 = (ob0) obj;
                            arrayList.add(ob0Var3.j);
                            if (J(2)) {
                                Log.v("FragmentManager", "saveAllState: adding fragment (" + ob0Var3.j + "): " + ob0Var3);
                            }
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            int size2 = this.d.size();
            if (size2 > 0) {
                qgVarArr = new qg[size2];
                for (i = 0; i < size2; i++) {
                    qgVarArr[i] = new qg((pg) this.d.get(i));
                    if (J(2)) {
                        StringBuilder sbQ = hz1.q(i, "saveAllState: adding back stack #", ": ");
                        sbQ.append(this.d.get(i));
                        Log.v("FragmentManager", sbQ.toString());
                    }
                }
            } else {
                qgVarArr = null;
            }
            ec0 ec0Var = new ec0();
            ec0Var.j = null;
            ArrayList arrayList4 = new ArrayList();
            ec0Var.k = arrayList4;
            ArrayList arrayList5 = new ArrayList();
            ec0Var.l = arrayList5;
            ec0Var.f = arrayList2;
            ec0Var.g = arrayList;
            ec0Var.h = qgVarArr;
            ec0Var.i = this.k.get();
            ob0 ob0Var4 = this.z;
            if (ob0Var4 != null) {
                ec0Var.j = ob0Var4.j;
            }
            arrayList4.addAll(this.l.keySet());
            arrayList5.addAll(this.l.values());
            ec0Var.m = new ArrayList(this.F);
            bundle2.putParcelable("state", ec0Var);
            for (String str2 : this.m.keySet()) {
                bundle2.putBundle("result_" + str2, (Bundle) this.m.get(str2));
            }
            for (String str3 : map2.keySet()) {
                bundle2.putBundle("fragment_" + str3, (Bundle) map2.get(str3));
            }
        } else if (J(2)) {
            Log.v("FragmentManager", "saveAllState: no fragments!");
            return bundle2;
        }
        return bundle2;
    }

    public final void Y() {
        synchronized (this.a) {
            try {
                if (this.a.size() == 1) {
                    this.w.H.removeCallbacks(this.P);
                    this.w.H.post(this.P);
                    g0();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void Z(ob0 ob0Var, boolean z) {
        ViewGroup viewGroupF = F(ob0Var);
        if (viewGroupF == null || !(viewGroupF instanceof rb0)) {
            return;
        }
        ((rb0) viewGroupF).setDrawDisappearingViewsLast(!z);
    }

    public final jc0 a(ob0 ob0Var) {
        String str = ob0Var.Q;
        if (str != null) {
            lc0.c(ob0Var, str);
        }
        if (J(2)) {
            Log.v("FragmentManager", "add: " + ob0Var);
        }
        jc0 jc0VarG = g(ob0Var);
        ob0Var.y = this;
        a4 a4Var = this.c;
        a4Var.x(jc0VarG);
        if (!ob0Var.G) {
            a4Var.c(ob0Var);
            ob0Var.q = false;
            ob0Var.O = false;
            if (K(ob0Var)) {
                this.G = true;
            }
        }
        return jc0VarG;
    }

    public final void a0(ob0 ob0Var, iu0 iu0Var) {
        if (ob0Var == this.c.j(ob0Var.j) && (ob0Var.z == null || ob0Var.y == this)) {
            ob0Var.R = iu0Var;
        } else {
            h81.j("Fragment ", ob0Var, " is not an active fragment of FragmentManager ", this);
        }
    }

    public final void b(qb0 qb0Var, d91 d91Var, ob0 ob0Var) {
        fc0 fc0Var;
        if (this.w != null) {
            dk.t("Already attached");
            return;
        }
        this.w = qb0Var;
        this.x = d91Var;
        this.y = ob0Var;
        CopyOnWriteArrayList copyOnWriteArrayList = this.p;
        if (ob0Var != null) {
            copyOnWriteArrayList.add(new yb0(ob0Var));
        } else if (qb0Var != null) {
            copyOnWriteArrayList.add(qb0Var);
        }
        if (this.y != null) {
            g0();
        }
        if (qb0Var != null) {
            u81 u81VarH = qb0Var.J.h();
            this.g = u81VarH;
            u81VarH.a(this.j, ob0Var != null ? ob0Var : qb0Var);
        }
        byte b = 0;
        if (ob0Var != null) {
            fc0 fc0Var2 = ob0Var.y.O;
            HashMap map = fc0Var2.c;
            fc0Var = (fc0) map.get(ob0Var.j);
            if (fc0Var == null) {
                fc0Var = new fc0(fc0Var2.e);
                map.put(ob0Var.j, fc0Var);
            }
            this.O = fc0Var;
        } else if (qb0Var != null) {
            kf2 kf2VarF = qb0Var.J.f();
            ww wwVar = ww.b;
            wwVar.getClass();
            a4 a4Var = new a4(kf2VarF, fc0.h, wwVar);
            tn tnVarA = bm1.a(fc0.class);
            String strB = tnVarA.b();
            if (strB == null) {
                dk.i("Local and anonymous classes can not be ViewModels");
                return;
            } else {
                fc0Var = (fc0) a4Var.w(tnVarA, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strB));
                this.O = fc0Var;
            }
        } else {
            fc0Var = new fc0(false);
            this.O = fc0Var;
        }
        fc0Var.g = O();
        this.c.i = this.O;
        qb0 qb0Var2 = this.w;
        byte b2 = 1;
        if (qb0Var2 != null && ob0Var == null) {
            c81 c81VarB = qb0Var2.b();
            c81VarB.r("android:support:fragments", new v10(this, b2));
            Bundle bundleJ = c81VarB.j("android:support:fragments");
            if (bundleJ != null) {
                W(bundleJ);
            }
        }
        qb0 qb0Var3 = this.w;
        if (qb0Var3 != null) {
            kq kqVar = qb0Var3.J.m;
            String strConcat = "FragmentManager:".concat(ob0Var != null ? hz1.p(new StringBuilder(), ob0Var.j, ":") : "");
            this.C = kqVar.c(strConcat.concat("StartActivityForResult"), new y2(b2), new ub0(this, b2));
            byte b3 = 2;
            this.D = kqVar.c(strConcat.concat("StartIntentSenderForResult"), new y2(b3), new ub0(this, b3));
            this.E = kqVar.c(strConcat.concat("RequestPermissions"), new y2(b), new ub0(this, b));
        }
        qb0 qb0Var4 = this.w;
        if (qb0Var4 != null) {
            MainActivity mainActivity = qb0Var4.J;
            tb0 tb0Var = this.q;
            tb0Var.getClass();
            mainActivity.n.add(tb0Var);
        }
        qb0 qb0Var5 = this.w;
        if (qb0Var5 != null) {
            MainActivity mainActivity2 = qb0Var5.J;
            tb0 tb0Var2 = this.r;
            tb0Var2.getClass();
            mainActivity2.o.add(tb0Var2);
        }
        qb0 qb0Var6 = this.w;
        if (qb0Var6 != null) {
            MainActivity mainActivity3 = qb0Var6.J;
            tb0 tb0Var3 = this.s;
            tb0Var3.getClass();
            mainActivity3.q.add(tb0Var3);
        }
        qb0 qb0Var7 = this.w;
        if (qb0Var7 != null) {
            MainActivity mainActivity4 = qb0Var7.J;
            tb0 tb0Var4 = this.t;
            tb0Var4.getClass();
            mainActivity4.r.add(tb0Var4);
        }
        qb0 qb0Var8 = this.w;
        if (qb0Var8 == null || ob0Var != null) {
            return;
        }
        MainActivity mainActivity5 = qb0Var8.J;
        wb0 wb0Var = this.u;
        wb0Var.getClass();
        ke keVar = mainActivity5.h;
        ((CopyOnWriteArrayList) keVar.i).add(wb0Var);
        ((bq) keVar.h).run();
    }

    public final void b0(ob0 ob0Var) {
        if (ob0Var != null) {
            if (ob0Var != this.c.j(ob0Var.j) || (ob0Var.z != null && ob0Var.y != this)) {
                h81.j("Fragment ", ob0Var, " is not an active fragment of FragmentManager ", this);
                return;
            }
        }
        ob0 ob0Var2 = this.z;
        this.z = ob0Var;
        r(ob0Var2);
        r(this.z);
    }

    public final void c(ob0 ob0Var) {
        if (J(2)) {
            Log.v("FragmentManager", "attach: " + ob0Var);
        }
        if (ob0Var.G) {
            ob0Var.G = false;
            if (ob0Var.p) {
                return;
            }
            this.c.c(ob0Var);
            if (J(2)) {
                Log.v("FragmentManager", "add from attach: " + ob0Var);
            }
            if (K(ob0Var)) {
                this.G = true;
            }
        }
    }

    public final void c0(ob0 ob0Var) {
        ViewGroup viewGroupF = F(ob0Var);
        if (viewGroupF != null) {
            nb0 nb0Var = ob0Var.N;
            if ((nb0Var == null ? 0 : nb0Var.e) + (nb0Var == null ? 0 : nb0Var.d) + (nb0Var == null ? 0 : nb0Var.c) + (nb0Var == null ? 0 : nb0Var.b) > 0) {
                if (viewGroupF.getTag(R.id.visible_removing_fragment_view_tag) == null) {
                    viewGroupF.setTag(R.id.visible_removing_fragment_view_tag, ob0Var);
                }
                ob0 ob0Var2 = (ob0) viewGroupF.getTag(R.id.visible_removing_fragment_view_tag);
                nb0 nb0Var2 = ob0Var.N;
                boolean z = nb0Var2 != null ? nb0Var2.a : false;
                if (ob0Var2.N == null) {
                    return;
                }
                ob0Var2.c().a = z;
            }
        }
    }

    public final void d() {
        this.b = false;
        this.M.clear();
        this.L.clear();
    }

    public final HashSet e() {
        bz bzVar;
        HashSet hashSet = new HashSet();
        ArrayList arrayListS = this.c.s();
        int size = arrayListS.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListS.get(i);
            i++;
            ViewGroup viewGroup = ((jc0) obj).c.K;
            if (viewGroup != null) {
                H().getClass();
                Object tag = viewGroup.getTag(R.id.special_effects_controller_view_tag);
                if (tag instanceof bz) {
                    bzVar = (bz) tag;
                } else {
                    bzVar = new bz(viewGroup);
                    viewGroup.setTag(R.id.special_effects_controller_view_tag, bzVar);
                }
                hashSet.add(bzVar);
            }
        }
        return hashSet;
    }

    public final void e0() {
        ArrayList arrayListS = this.c.s();
        int size = arrayListS.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListS.get(i);
            i++;
            jc0 jc0Var = (jc0) obj;
            ob0 ob0Var = jc0Var.c;
            if (ob0Var.L) {
                if (this.b) {
                    this.K = true;
                } else {
                    ob0Var.L = false;
                    jc0Var.j();
                }
            }
        }
    }

    public final HashSet f(ArrayList arrayList, int i, int i2) {
        ViewGroup viewGroup;
        bz bzVar;
        HashSet hashSet = new HashSet();
        while (i < i2) {
            ArrayList arrayList2 = ((pg) arrayList.get(i)).a;
            int size = arrayList2.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList2.get(i3);
                i3++;
                ob0 ob0Var = ((mc0) obj).b;
                if (ob0Var != null && (viewGroup = ob0Var.K) != null) {
                    H().getClass();
                    Object tag = viewGroup.getTag(R.id.special_effects_controller_view_tag);
                    if (tag instanceof bz) {
                        bzVar = (bz) tag;
                    } else {
                        bzVar = new bz(viewGroup);
                        viewGroup.setTag(R.id.special_effects_controller_view_tag, bzVar);
                    }
                    hashSet.add(bzVar);
                }
            }
            i++;
        }
        return hashSet;
    }

    public final void f0(IllegalStateException illegalStateException) {
        Log.e("FragmentManager", illegalStateException.getMessage());
        Log.e("FragmentManager", "Activity state:");
        PrintWriter printWriter = new PrintWriter(new xw0());
        qb0 qb0Var = this.w;
        if (qb0Var == null) {
            try {
                v("  ", null, printWriter, new String[0]);
                throw illegalStateException;
            } catch (Exception e) {
                Log.e("FragmentManager", "Failed dumping state", e);
                throw illegalStateException;
            }
        }
        try {
            qb0Var.J.dump("  ", null, printWriter, new String[0]);
            throw illegalStateException;
        } catch (Exception e2) {
            Log.e("FragmentManager", "Failed dumping state", e2);
            throw illegalStateException;
        }
    }

    public final jc0 g(ob0 ob0Var) {
        String str = ob0Var.j;
        a4 a4Var = this.c;
        jc0 jc0Var = (jc0) ((HashMap) a4Var.g).get(str);
        if (jc0Var != null) {
            return jc0Var;
        }
        jc0 jc0Var2 = new jc0(this.o, a4Var, ob0Var);
        jc0Var2.l(this.w.G.getClassLoader());
        jc0Var2.e = this.v;
        return jc0Var2;
    }

    public final void g0() {
        synchronized (this.a) {
            try {
                if (!this.a.isEmpty()) {
                    this.j.d(true);
                    if (J(3)) {
                        Log.d("FragmentManager", "FragmentManager " + this + " enabling OnBackPressedCallback, caused by non-empty pending actions");
                    }
                    return;
                }
                boolean z = this.d.size() + (this.h != null ? 1 : 0) > 0 && N(this.y);
                if (J(3)) {
                    Log.d("FragmentManager", "OnBackPressedCallback for FragmentManager " + this + " enabled state is " + z);
                }
                this.j.d(z);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void h(ob0 ob0Var) {
        if (J(2)) {
            Log.v("FragmentManager", "detach: " + ob0Var);
        }
        if (ob0Var.G) {
            return;
        }
        ob0Var.G = true;
        if (ob0Var.p) {
            if (J(2)) {
                Log.v("FragmentManager", "remove from detach: " + ob0Var);
            }
            a4 a4Var = this.c;
            synchronized (((ArrayList) a4Var.f)) {
                ((ArrayList) a4Var.f).remove(ob0Var);
            }
            ob0Var.p = false;
            if (K(ob0Var)) {
                this.G = true;
            }
            c0(ob0Var);
        }
    }

    public final void i(boolean z) {
        if (z && this.w != null) {
            f0(new IllegalStateException("Do not call dispatchConfigurationChanged() on host. Host implements OnConfigurationChangedProvider and automatically dispatches configuration changes to fragments."));
            throw null;
        }
        for (ob0 ob0Var : this.c.u()) {
            if (ob0Var != null) {
                ob0Var.J = true;
                if (z) {
                    ob0Var.A.i(true);
                }
            }
        }
    }

    public final boolean j() {
        if (this.v >= 1) {
            for (ob0 ob0Var : this.c.u()) {
                if (ob0Var != null) {
                    if (!ob0Var.F ? ob0Var.A.j() : false) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final boolean k() {
        if (this.v < 1) {
            return false;
        }
        ArrayList arrayList = null;
        boolean z = false;
        for (ob0 ob0Var : this.c.u()) {
            if (ob0Var != null && M(ob0Var)) {
                if (!ob0Var.F ? ob0Var.A.k() : false) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(ob0Var);
                    z = true;
                }
            }
        }
        if (this.e != null) {
            for (int i = 0; i < this.e.size(); i++) {
                ob0 ob0Var2 = (ob0) this.e.get(i);
                if (arrayList == null || !arrayList.contains(ob0Var2)) {
                    ob0Var2.getClass();
                }
            }
        }
        this.e = arrayList;
        return z;
    }

    public final void l() {
        boolean zIsTerminated;
        this.J = true;
        z(true);
        w();
        qb0 qb0Var = this.w;
        a4 a4Var = this.c;
        int i = 0;
        if (qb0Var != null ? ((fc0) a4Var.i).f : !qb0Var.G.isChangingConfigurations()) {
            Iterator it = this.l.values().iterator();
            while (it.hasNext()) {
                ArrayList arrayList = ((rg) it.next()).f;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    ((fc0) a4Var.i).f((String) obj, false);
                }
            }
        }
        u(-1);
        qb0 qb0Var2 = this.w;
        if (qb0Var2 != null) {
            MainActivity mainActivity = qb0Var2.J;
            tb0 tb0Var = this.r;
            tb0Var.getClass();
            mainActivity.o.remove(tb0Var);
        }
        qb0 qb0Var3 = this.w;
        if (qb0Var3 != null) {
            MainActivity mainActivity2 = qb0Var3.J;
            tb0 tb0Var2 = this.q;
            tb0Var2.getClass();
            mainActivity2.n.remove(tb0Var2);
        }
        qb0 qb0Var4 = this.w;
        if (qb0Var4 != null) {
            MainActivity mainActivity3 = qb0Var4.J;
            tb0 tb0Var3 = this.s;
            tb0Var3.getClass();
            mainActivity3.q.remove(tb0Var3);
        }
        qb0 qb0Var5 = this.w;
        if (qb0Var5 != null) {
            MainActivity mainActivity4 = qb0Var5.J;
            tb0 tb0Var4 = this.t;
            tb0Var4.getClass();
            mainActivity4.r.remove(tb0Var4);
        }
        qb0 qb0Var6 = this.w;
        if (qb0Var6 != null && this.y == null) {
            MainActivity mainActivity5 = qb0Var6.J;
            wb0 wb0Var = this.u;
            wb0Var.getClass();
            ke keVar = mainActivity5.h;
            ((CopyOnWriteArrayList) keVar.i).remove(wb0Var);
            if (((HashMap) keVar.g).remove(wb0Var) == null) {
                ((bq) keVar.h).run();
            } else {
                h81.m();
            }
        }
        this.w = null;
        this.x = null;
        this.y = null;
        if (this.g != null) {
            vb0 vb0Var = this.j;
            ArrayList arrayList2 = vb0Var.a;
            CopyOnWriteArrayList copyOnWriteArrayList = vb0Var.c;
            Iterator it2 = copyOnWriteArrayList.iterator();
            it2.getClass();
            while (it2.hasNext()) {
                AutoCloseable autoCloseable = (AutoCloseable) it2.next();
                if (autoCloseable instanceof AutoCloseable) {
                    autoCloseable.close();
                } else if (autoCloseable instanceof ExecutorService) {
                    ExecutorService executorService = (ExecutorService) autoCloseable;
                    if (executorService != ForkJoinPool.commonPool() && !(zIsTerminated = executorService.isTerminated())) {
                        executorService.shutdown();
                        boolean z = false;
                        while (!zIsTerminated) {
                            try {
                                zIsTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                            } catch (InterruptedException unused) {
                                if (!z) {
                                    executorService.shutdownNow();
                                    z = true;
                                }
                            }
                        }
                        if (z) {
                            Thread.currentThread().interrupt();
                        }
                    }
                } else if (autoCloseable instanceof TypedArray) {
                    ((TypedArray) autoCloseable).recycle();
                } else if (autoCloseable instanceof MediaMetadataRetriever) {
                    ((MediaMetadataRetriever) autoCloseable).release();
                } else {
                    if (!(autoCloseable instanceof MediaDrm)) {
                        throw new IllegalArgumentException();
                    }
                    ((MediaDrm) autoCloseable).release();
                }
            }
            copyOnWriteArrayList.clear();
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                ((o81) obj2).e();
            }
            arrayList2.clear();
            this.g = null;
        }
        ke keVar2 = this.C;
        if (keVar2 != null) {
            keVar2.F();
            this.D.F();
            this.E.F();
        }
    }

    public final void m(boolean z) {
        if (z && this.w != null) {
            f0(new IllegalStateException("Do not call dispatchLowMemory() on host. Host implements OnTrimMemoryProvider and automatically dispatches low memory callbacks to fragments."));
            throw null;
        }
        for (ob0 ob0Var : this.c.u()) {
            if (ob0Var != null) {
                ob0Var.J = true;
                if (z) {
                    ob0Var.A.m(true);
                }
            }
        }
    }

    public final void n(boolean z) {
        if (z && this.w != null) {
            f0(new IllegalStateException("Do not call dispatchMultiWindowModeChanged() on host. Host implements OnMultiWindowModeChangedProvider and automatically dispatches multi-window mode changes to fragments."));
            throw null;
        }
        for (ob0 ob0Var : this.c.u()) {
            if (ob0Var != null && z) {
                ob0Var.A.n(true);
            }
        }
    }

    public final void o() {
        ArrayList arrayListT = this.c.t();
        int size = arrayListT.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListT.get(i);
            i++;
            ob0 ob0Var = (ob0) obj;
            if (ob0Var != null) {
                ob0Var.q();
                ob0Var.A.o();
            }
        }
    }

    public final boolean p() {
        if (this.v >= 1) {
            for (ob0 ob0Var : this.c.u()) {
                if (ob0Var != null) {
                    if (!ob0Var.F ? ob0Var.A.p() : false) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final void q() {
        if (this.v < 1) {
            return;
        }
        for (ob0 ob0Var : this.c.u()) {
            if (ob0Var != null && !ob0Var.F) {
                ob0Var.A.q();
            }
        }
    }

    public final void r(ob0 ob0Var) {
        if (ob0Var != null) {
            if (ob0Var != this.c.j(ob0Var.j)) {
                return;
            }
            ob0Var.y.getClass();
            boolean zN = N(ob0Var);
            Boolean bool = ob0Var.o;
            if (bool == null || bool.booleanValue() != zN) {
                ob0Var.o = Boolean.valueOf(zN);
                dc0 dc0Var = ob0Var.A;
                dc0Var.g0();
                dc0Var.r(dc0Var.z);
            }
        }
    }

    public final void s(boolean z) {
        if (z && this.w != null) {
            f0(new IllegalStateException("Do not call dispatchPictureInPictureModeChanged() on host. Host implements OnPictureInPictureModeChangedProvider and automatically dispatches picture-in-picture mode changes to fragments."));
            throw null;
        }
        for (ob0 ob0Var : this.c.u()) {
            if (ob0Var != null && z) {
                ob0Var.A.s(true);
            }
        }
    }

    public final boolean t() {
        if (this.v < 1) {
            return false;
        }
        boolean z = false;
        for (ob0 ob0Var : this.c.u()) {
            if (ob0Var != null && M(ob0Var)) {
                if (!ob0Var.F ? ob0Var.A.t() : false) {
                    z = true;
                }
            }
        }
        return z;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("FragmentManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        ob0 ob0Var = this.y;
        if (ob0Var != null) {
            sb.append(ob0Var.getClass().getSimpleName());
            sb.append("{");
            sb.append(Integer.toHexString(System.identityHashCode(this.y)));
            sb.append("}");
        } else {
            qb0 qb0Var = this.w;
            if (qb0Var != null) {
                sb.append(qb0Var.getClass().getSimpleName());
                sb.append("{");
                sb.append(Integer.toHexString(System.identityHashCode(this.w)));
                sb.append("}");
            } else {
                sb.append("null");
            }
        }
        sb.append("}}");
        return sb.toString();
    }

    public final void u(int i) {
        try {
            this.b = true;
            for (jc0 jc0Var : ((HashMap) this.c.g).values()) {
                if (jc0Var != null) {
                    jc0Var.e = i;
                }
            }
            P(i, false);
            Iterator it = e().iterator();
            while (it.hasNext()) {
                ((bz) it.next()).c();
            }
            this.b = false;
            z(true);
        } catch (Throwable th) {
            this.b = false;
            throw th;
        }
    }

    public final void v(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        int size;
        String str2;
        String str3 = str + "    ";
        a4 a4Var = this.c;
        ArrayList arrayList = (ArrayList) a4Var.f;
        String str4 = str + "    ";
        HashMap map = (HashMap) a4Var.g;
        if (!map.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Active Fragments:");
            for (jc0 jc0Var : map.values()) {
                printWriter.print(str);
                if (jc0Var != null) {
                    ob0 ob0Var = jc0Var.c;
                    printWriter.println(ob0Var);
                    printWriter.print(str4);
                    printWriter.print("mFragmentId=#");
                    printWriter.print(Integer.toHexString(ob0Var.C));
                    printWriter.print(" mContainerId=#");
                    printWriter.print(Integer.toHexString(ob0Var.D));
                    printWriter.print(" mTag=");
                    printWriter.println(ob0Var.E);
                    printWriter.print(str4);
                    printWriter.print("mState=");
                    printWriter.print(ob0Var.f);
                    printWriter.print(" mWho=");
                    printWriter.print(ob0Var.j);
                    printWriter.print(" mBackStackNesting=");
                    printWriter.println(ob0Var.x);
                    printWriter.print(str4);
                    printWriter.print("mAdded=");
                    printWriter.print(ob0Var.p);
                    printWriter.print(" mRemoving=");
                    printWriter.print(ob0Var.q);
                    printWriter.print(" mFromLayout=");
                    printWriter.print(ob0Var.s);
                    printWriter.print(" mInLayout=");
                    printWriter.println(ob0Var.t);
                    printWriter.print(str4);
                    printWriter.print("mHidden=");
                    printWriter.print(ob0Var.F);
                    printWriter.print(" mDetached=");
                    printWriter.print(ob0Var.G);
                    printWriter.print(" mMenuVisible=");
                    printWriter.print(ob0Var.I);
                    printWriter.print(" mHasMenu=");
                    printWriter.println(false);
                    printWriter.print(str4);
                    printWriter.print("mRetainInstance=");
                    printWriter.print(ob0Var.H);
                    printWriter.print(" mUserVisibleHint=");
                    printWriter.println(ob0Var.M);
                    if (ob0Var.y != null) {
                        printWriter.print(str4);
                        printWriter.print("mFragmentManager=");
                        printWriter.println(ob0Var.y);
                    }
                    if (ob0Var.z != null) {
                        printWriter.print(str4);
                        printWriter.print("mHost=");
                        printWriter.println(ob0Var.z);
                    }
                    if (ob0Var.B != null) {
                        printWriter.print(str4);
                        printWriter.print("mParentFragment=");
                        printWriter.println(ob0Var.B);
                    }
                    if (ob0Var.k != null) {
                        printWriter.print(str4);
                        printWriter.print("mArguments=");
                        printWriter.println(ob0Var.k);
                    }
                    if (ob0Var.g != null) {
                        printWriter.print(str4);
                        printWriter.print("mSavedFragmentState=");
                        printWriter.println(ob0Var.g);
                    }
                    if (ob0Var.h != null) {
                        printWriter.print(str4);
                        printWriter.print("mSavedViewState=");
                        printWriter.println(ob0Var.h);
                    }
                    if (ob0Var.i != null) {
                        printWriter.print(str4);
                        printWriter.print("mSavedViewRegistryState=");
                        printWriter.println(ob0Var.i);
                    }
                    Object objJ = ob0Var.l;
                    if (objJ == null) {
                        dc0 dc0Var = ob0Var.y;
                        objJ = (dc0Var == null || (str2 = ob0Var.m) == null) ? null : dc0Var.c.j(str2);
                    }
                    if (objJ != null) {
                        printWriter.print(str4);
                        printWriter.print("mTarget=");
                        printWriter.print(objJ);
                        printWriter.print(" mTargetRequestCode=");
                        printWriter.println(ob0Var.n);
                    }
                    printWriter.print(str4);
                    printWriter.print("mPopDirection=");
                    nb0 nb0Var = ob0Var.N;
                    printWriter.println(nb0Var == null ? false : nb0Var.a);
                    nb0 nb0Var2 = ob0Var.N;
                    if ((nb0Var2 == null ? 0 : nb0Var2.b) != 0) {
                        printWriter.print(str4);
                        printWriter.print("getEnterAnim=");
                        nb0 nb0Var3 = ob0Var.N;
                        printWriter.println(nb0Var3 == null ? 0 : nb0Var3.b);
                    }
                    nb0 nb0Var4 = ob0Var.N;
                    if ((nb0Var4 == null ? 0 : nb0Var4.c) != 0) {
                        printWriter.print(str4);
                        printWriter.print("getExitAnim=");
                        nb0 nb0Var5 = ob0Var.N;
                        printWriter.println(nb0Var5 == null ? 0 : nb0Var5.c);
                    }
                    nb0 nb0Var6 = ob0Var.N;
                    if ((nb0Var6 == null ? 0 : nb0Var6.d) != 0) {
                        printWriter.print(str4);
                        printWriter.print("getPopEnterAnim=");
                        nb0 nb0Var7 = ob0Var.N;
                        printWriter.println(nb0Var7 == null ? 0 : nb0Var7.d);
                    }
                    nb0 nb0Var8 = ob0Var.N;
                    if ((nb0Var8 == null ? 0 : nb0Var8.e) != 0) {
                        printWriter.print(str4);
                        printWriter.print("getPopExitAnim=");
                        nb0 nb0Var9 = ob0Var.N;
                        printWriter.println(nb0Var9 == null ? 0 : nb0Var9.e);
                    }
                    if (ob0Var.K != null) {
                        printWriter.print(str4);
                        printWriter.print("mContainer=");
                        printWriter.println(ob0Var.K);
                    }
                    if (ob0Var.j() != null) {
                        sk0.E(ob0Var).C(str4, printWriter);
                    }
                    printWriter.print(str4);
                    printWriter.println("Child " + ob0Var.A + ":");
                    ob0Var.A.v(str4.concat("  "), fileDescriptor, printWriter, strArr);
                } else {
                    printWriter.println("null");
                }
            }
        }
        int size2 = arrayList.size();
        if (size2 > 0) {
            printWriter.print(str);
            printWriter.println("Added Fragments:");
            for (int i = 0; i < size2; i++) {
                ob0 ob0Var2 = (ob0) arrayList.get(i);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i);
                printWriter.print(": ");
                printWriter.println(ob0Var2.toString());
            }
        }
        ArrayList arrayList2 = this.e;
        if (arrayList2 != null && (size = arrayList2.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Fragments Created Menus:");
            for (int i2 = 0; i2 < size; i2++) {
                ob0 ob0Var3 = (ob0) this.e.get(i2);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i2);
                printWriter.print(": ");
                printWriter.println(ob0Var3.toString());
            }
        }
        int size3 = this.d.size();
        if (size3 > 0) {
            printWriter.print(str);
            printWriter.println("Back Stack:");
            for (int i3 = 0; i3 < size3; i3++) {
                pg pgVar = (pg) this.d.get(i3);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i3);
                printWriter.print(": ");
                printWriter.println(pgVar.toString());
                pgVar.g(str3, printWriter, true);
            }
        }
        printWriter.print(str);
        printWriter.println("Back Stack Index: " + this.k.get());
        synchronized (this.a) {
            try {
                int size4 = this.a.size();
                if (size4 > 0) {
                    printWriter.print(str);
                    printWriter.println("Pending Actions:");
                    for (int i4 = 0; i4 < size4; i4++) {
                        Object obj = (ac0) this.a.get(i4);
                        printWriter.print(str);
                        printWriter.print("  #");
                        printWriter.print(i4);
                        printWriter.print(": ");
                        printWriter.println(obj);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        printWriter.print(str);
        printWriter.println("FragmentManager misc state:");
        printWriter.print(str);
        printWriter.print("  mHost=");
        printWriter.println(this.w);
        printWriter.print(str);
        printWriter.print("  mContainer=");
        printWriter.println(this.x);
        if (this.y != null) {
            printWriter.print(str);
            printWriter.print("  mParent=");
            printWriter.println(this.y);
        }
        printWriter.print(str);
        printWriter.print("  mCurState=");
        printWriter.print(this.v);
        printWriter.print(" mStateSaved=");
        printWriter.print(this.H);
        printWriter.print(" mStopped=");
        printWriter.print(this.I);
        printWriter.print(" mDestroyed=");
        printWriter.println(this.J);
        if (this.G) {
            printWriter.print(str);
            printWriter.print("  mNeedMenuInvalidate=");
            printWriter.println(this.G);
        }
    }

    public final void w() {
        Iterator it = e().iterator();
        while (it.hasNext()) {
            ((bz) it.next()).c();
        }
    }

    public final void x(ac0 ac0Var, boolean z) {
        if (!z) {
            if (this.w == null) {
                if (this.J) {
                    dk.t("FragmentManager has been destroyed");
                    return;
                } else {
                    dk.t("FragmentManager has not been attached to a host.");
                    return;
                }
            }
            if (O()) {
                dk.t("Can not perform this action after onSaveInstanceState");
                return;
            }
        }
        synchronized (this.a) {
            try {
                if (this.w == null) {
                    if (!z) {
                        throw new IllegalStateException("Activity has been destroyed");
                    }
                } else {
                    this.a.add(ac0Var);
                    Y();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void y(boolean z) {
        if (this.b) {
            dk.t("FragmentManager is already executing transactions");
            return;
        }
        if (this.w == null) {
            if (this.J) {
                dk.t("FragmentManager has been destroyed");
                return;
            } else {
                dk.t("FragmentManager has not been attached to a host.");
                return;
            }
        }
        if (Looper.myLooper() != this.w.H.getLooper()) {
            dk.t("Must be called from main thread of fragment host");
            return;
        }
        if (!z && O()) {
            dk.t("Can not perform this action after onSaveInstanceState");
        } else if (this.L == null) {
            this.L = new ArrayList();
            this.M = new ArrayList();
        }
    }

    public final boolean z(boolean z) {
        boolean zA;
        ArrayList arrayList;
        pg pgVar;
        y(z);
        if (!this.i && (pgVar = this.h) != null) {
            pgVar.r = false;
            pgVar.d();
            if (J(3)) {
                Log.d("FragmentManager", "Reversing mTransitioningOp " + this.h + " as part of execPendingActions for actions " + this.a);
            }
            this.h.e(false, false);
            this.a.add(0, this.h);
            ArrayList arrayList2 = this.h.a;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                ob0 ob0Var = ((mc0) obj).b;
                if (ob0Var != null) {
                    ob0Var.r = false;
                }
            }
            this.h = null;
        }
        boolean z2 = false;
        while (true) {
            ArrayList arrayList3 = this.L;
            ArrayList arrayList4 = this.M;
            synchronized (this.a) {
                if (this.a.isEmpty()) {
                    zA = false;
                } else {
                    try {
                        int size2 = this.a.size();
                        int i2 = 0;
                        zA = false;
                        while (true) {
                            arrayList = this.a;
                            if (i2 >= size2) {
                                break;
                            }
                            zA |= ((ac0) arrayList.get(i2)).a(arrayList3, arrayList4);
                            i2++;
                            throw th;
                        }
                        arrayList.clear();
                        this.w.H.removeCallbacks(this.P);
                    } catch (Throwable th) {
                        this.a.clear();
                        this.w.H.removeCallbacks(this.P);
                        throw th;
                    }
                }
            }
            if (!zA) {
                break;
            }
            z2 = true;
            this.b = true;
            try {
                V(this.L, this.M);
                d();
            } catch (Throwable th2) {
                d();
                throw th2;
            }
        }
        g0();
        if (this.K) {
            this.K = false;
            e0();
        }
        ((HashMap) this.c.g).values().removeAll(Collections.singleton(null));
        return z2;
    }
}
