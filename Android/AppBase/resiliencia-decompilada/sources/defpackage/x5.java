package defpackage;

import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewStructure;
import android.view.autofill.AutofillId;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class x5 implements ry, View.OnAttachStateChangeListener {
    public final b5 f;
    public final q4 g;
    public sk0 h;
    public final ArrayList i = new ArrayList();
    public s5 j = s5.f;
    public boolean k = true;
    public final ik l = p5.a(1, 6, null);
    public d21 m;
    public long n;
    public final d21 o;
    public uu1 p;
    public boolean q;
    public final t r;

    public x5(b5 b5Var, q4 q4Var) {
        this.f = b5Var;
        this.g = q4Var;
        new Handler(Looper.getMainLooper());
        d21 d21Var = wl0.a;
        d21Var.getClass();
        this.m = d21Var;
        this.o = new d21();
        this.p = new uu1(b5Var.getSemanticsOwner().a(), d21Var);
        this.r = new t(this, (byte) 3);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x004f  */
    /* JADX WARN: Code duplicated, block: B:24:0x005a  */
    /* JADX WARN: Code duplicated, block: B:26:0x0063  */
    /* JADX WARN: Code duplicated, block: B:29:0x0070 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:34:0x0086  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0083, code lost:
    
        if (defpackage.d91.r(100, r0) == r4) goto L33;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x0083 -> B:13:0x002b). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(defpackage.hv r9) {
        /*
            r8 = this;
            boolean r0 = r9 instanceof defpackage.v5
            if (r0 == 0) goto L13
            r0 = r9
            v5 r0 = (defpackage.v5) r0
            int r1 = r0.l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.l = r1
            goto L18
        L13:
            v5 r0 = new v5
            r0.<init>(r8, r9)
        L18:
            java.lang.Object r9 = r0.j
            int r1 = r0.l
            r2 = 2
            r3 = 1
            sw r4 = defpackage.sw.f
            if (r1 == 0) goto L3a
            if (r1 == r3) goto L34
            if (r1 != r2) goto L2d
            hk r1 = r0.i
            defpackage.oa1.s(r9)
        L2b:
            r9 = r1
            goto L44
        L2d:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.dk.t(r8)
            r8 = 0
            return r8
        L34:
            hk r1 = r0.i
            defpackage.oa1.s(r9)
            goto L52
        L3a:
            defpackage.oa1.s(r9)
            hk r9 = new hk
            ik r1 = r8.l
            r9.<init>(r1)
        L44:
            r0.i = r9
            r0.l = r3
            java.lang.Object r1 = r9.b(r0)
            if (r1 != r4) goto L4f
            goto L85
        L4f:
            r7 = r1
            r1 = r9
            r9 = r7
        L52:
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            if (r9 == 0) goto L86
            r1.c()
            boolean r9 = r8.f()
            if (r9 == 0) goto L66
            r8.g()
        L66:
            b5 r9 = r8.f
            android.os.Handler r9 = r9.getHandler()
            boolean r5 = r8.q
            if (r5 != 0) goto L79
            if (r9 == 0) goto L79
            r8.q = r3
            t r5 = r8.r
            r9.post(r5)
        L79:
            r0.i = r1
            r0.l = r2
            r5 = 100
            java.lang.Object r9 = defpackage.d91.r(r5, r0)
            if (r9 != r4) goto L2b
        L85:
            return r4
        L86:
            nc2 r8 = defpackage.nc2.a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x5.a(hv):java.lang.Object");
    }

    @Override // defpackage.ry
    public final void b(pu0 pu0Var) {
        l(this.f.getSemanticsOwner().a());
        g();
        this.h = null;
    }

    /* JADX WARN: Code duplicated, block: B:105:0x0173 A[EDGE_INSN: B:105:0x0173->B:80:0x0173 BREAK  A[LOOP:4: B:48:0x00e9->B:79:0x016c], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:41:0x00c9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x00cb A[LOOP:2: B:21:0x006f->B:42:0x00cb, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:78:0x016a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:79:0x016c A[LOOP:4: B:48:0x00e9->B:79:0x016c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:99:0x00d4 A[EDGE_INSN: B:99:0x00d4->B:44:0x00d4 BREAK  A[LOOP:2: B:21:0x006f->B:42:0x00cb], SYNTHETIC] */
    public final void c(vl0 vl0Var) {
        int[] iArr;
        int[] iArr2;
        long j;
        char c;
        long j2;
        int i;
        int i2;
        long j3;
        long j4;
        vl0 vl0Var2 = vl0Var;
        int[] iArr3 = vl0Var2.b;
        long[] jArr = vl0Var2.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i3 = 0;
        while (true) {
            long j5 = jArr[i3];
            char c2 = 7;
            long j6 = -9187201950435737472L;
            if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i4 = 8;
                int i5 = 8 - ((~(i3 - length)) >>> 31);
                int i6 = 0;
                while (i6 < i5) {
                    if ((j5 & 255) < 128) {
                        int i7 = iArr3[(i3 << 3) + i6];
                        c = c2;
                        uu1 uu1Var = (uu1) this.o.b(i7);
                        vu1 vu1Var = (vu1) vl0Var2.b(i7);
                        tu1 tu1Var = vu1Var != null ? vu1Var.a : null;
                        if (tu1Var == null) {
                            throw hz1.h("no value for specified key");
                        }
                        j2 = j6;
                        int i8 = tu1Var.f;
                        x21 x21Var = tu1Var.d.f;
                        if (uu1Var == null) {
                            Object[] objArr = x21Var.b;
                            long[] jArr2 = x21Var.a;
                            int length2 = jArr2.length - 2;
                            iArr2 = iArr3;
                            if (length2 >= 0) {
                                int i9 = i4;
                                int i10 = 0;
                                while (true) {
                                    long j7 = jArr2[i10];
                                    j = j5;
                                    if ((((~j7) << c) & j7 & j2) != j2) {
                                        int i11 = 8 - ((~(i10 - length2)) >>> 31);
                                        for (int i12 = 0; i12 < i11; i12++) {
                                            if ((j7 & 255) < 128) {
                                                j4 = j7;
                                                av1 av1Var = (av1) objArr[(i10 << 3) + i12];
                                                av1 av1Var2 = xu1.C;
                                                if (sm.d(av1Var, av1Var2)) {
                                                    Object objG = x21Var.g(av1Var2);
                                                    if (objG == null) {
                                                        objG = null;
                                                    }
                                                    List list = (List) objG;
                                                    i(String.valueOf(list != null ? (xb) oo.h0(list) : null), i8);
                                                }
                                            } else {
                                                j4 = j7;
                                            }
                                            j7 = j4 >> i9;
                                        }
                                        if (i11 != i9) {
                                            break;
                                        }
                                        if (i10 != length2) {
                                            break;
                                        }
                                        i10++;
                                        j5 = j;
                                        i9 = 8;
                                    } else if (i10 != length2) {
                                        break;
                                        break;
                                    } else {
                                        i10++;
                                        j5 = j;
                                        i9 = 8;
                                    }
                                }
                            } else {
                                j = j5;
                            }
                        } else {
                            iArr2 = iArr3;
                            j = j5;
                            Object[] objArr2 = x21Var.b;
                            long[] jArr3 = x21Var.a;
                            int length3 = jArr3.length - 2;
                            if (length3 >= 0) {
                                long[] jArr4 = jArr3;
                                int i13 = 0;
                                while (true) {
                                    long j8 = jArr4[i13];
                                    long[] jArr5 = jArr4;
                                    i = i6;
                                    if ((((~j8) << c) & j8 & j2) != j2) {
                                        int i14 = 8 - ((~(i13 - length3)) >>> 31);
                                        int i15 = 0;
                                        while (i15 < i14) {
                                            if ((j8 & 255) < 128) {
                                                j3 = j8;
                                                av1 av1Var3 = (av1) objArr2[(i13 << 3) + i15];
                                                av1 av1Var4 = xu1.C;
                                                if (sm.d(av1Var3, av1Var4)) {
                                                    Object objG2 = uu1Var.a.f.g(av1Var4);
                                                    if (objG2 == null) {
                                                        objG2 = null;
                                                    }
                                                    List list2 = (List) objG2;
                                                    xb xbVar = list2 != null ? (xb) oo.h0(list2) : null;
                                                    Object objG3 = x21Var.g(av1Var4);
                                                    if (objG3 == null) {
                                                        objG3 = null;
                                                    }
                                                    List list3 = (List) objG3;
                                                    xb xbVar2 = list3 != null ? (xb) oo.h0(list3) : null;
                                                    if (!sm.d(xbVar, xbVar2)) {
                                                        i(String.valueOf(xbVar2), i8);
                                                    }
                                                }
                                            } else {
                                                j3 = j8;
                                            }
                                            i15++;
                                            j8 = j3 >> 8;
                                        }
                                        if (i14 != 8) {
                                            break;
                                        }
                                        if (i13 != length3) {
                                            break;
                                        }
                                        i13++;
                                        i6 = i;
                                        jArr4 = jArr5;
                                    } else if (i13 != length3) {
                                        break;
                                        break;
                                    } else {
                                        i13++;
                                        i6 = i;
                                        jArr4 = jArr5;
                                    }
                                }
                            }
                            i2 = 8;
                        }
                        i = i6;
                        i2 = 8;
                    } else {
                        iArr2 = iArr3;
                        j = j5;
                        c = c2;
                        j2 = j6;
                        i = i6;
                        i2 = i4;
                    }
                    j5 = j >> i2;
                    i6 = i + 1;
                    i4 = i2;
                    c2 = c;
                    j6 = j2;
                    iArr3 = iArr2;
                    vl0Var2 = vl0Var;
                }
                iArr = iArr3;
                if (i5 != i4) {
                    return;
                }
            } else {
                iArr = iArr3;
            }
            if (i3 == length) {
                return;
            }
            i3++;
            vl0Var2 = vl0Var;
            iArr3 = iArr;
        }
    }

    @Override // defpackage.ry
    public final void d(pu0 pu0Var) {
        this.h = (sk0) this.g.a();
        j(-1, this.f.getSemanticsOwner().a());
        g();
    }

    public final vl0 e() {
        if (this.k) {
            this.k = false;
            this.m = p5.z(this.f.getSemanticsOwner(), u4.k);
            this.n = System.currentTimeMillis();
        }
        return this.m;
    }

    public final boolean f() {
        return this.h != null;
    }

    public final void g() {
        sk0 sk0Var = this.h;
        if (sk0Var == null) {
            return;
        }
        Object obj = sk0Var.h;
        if (Build.VERSION.SDK_INT < 29) {
            return;
        }
        ArrayList arrayList = this.i;
        if (arrayList.isEmpty()) {
            return;
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            iu iuVar = (iu) arrayList.get(i);
            int iOrdinal = iuVar.c.ordinal();
            if (iOrdinal == 0) {
                gh1 gh1Var = iuVar.d;
                if (gh1Var != null) {
                    ViewStructure viewStructure = (ViewStructure) gh1Var.g;
                    if (Build.VERSION.SDK_INT >= 29) {
                        le.e(e4.f(obj), viewStructure);
                    }
                }
            } else {
                if (iOrdinal != 1) {
                    dk.n();
                    return;
                }
                AutofillId autofillIdI = sk0Var.I(iuVar.a);
                if (autofillIdI != null && Build.VERSION.SDK_INT >= 29) {
                    le.f(e4.f(obj), autofillIdI);
                }
            }
        }
        if (Build.VERSION.SDK_INT >= 29) {
            le.h(e4.f(obj), ((View) sk0Var.g).getAutofillId(), new long[]{Long.MIN_VALUE});
        }
        arrayList.clear();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void h(tu1 tu1Var, uu1 uu1Var) {
        w5 w5Var = new w5(uu1Var, this, 0 == true ? 1 : 0);
        tu1Var.getClass();
        List listJ = tu1.j(4, tu1Var);
        int size = listJ.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            Object obj = listJ.get(i2);
            if (e().a(((tu1) obj).f)) {
                w5Var.g(Integer.valueOf(i), obj);
                i++;
            }
        }
        List listJ2 = tu1.j(4, tu1Var);
        int size2 = listJ2.size();
        for (int i3 = 0; i3 < size2; i3++) {
            tu1 tu1Var2 = (tu1) listJ2.get(i3);
            vl0 vl0VarE = e();
            int i4 = tu1Var2.f;
            if (vl0VarE.a(i4)) {
                d21 d21Var = this.o;
                if (d21Var.a(i4)) {
                    Object objB = d21Var.b(i4);
                    if (objB == null) {
                        throw hz1.h("node not present in pruned tree before this change");
                    }
                    h(tu1Var2, (uu1) objB);
                } else {
                    continue;
                }
            }
        }
    }

    public final void i(String str, int i) {
        sk0 sk0Var;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 29 && (sk0Var = this.h) != null) {
            AutofillId autofillIdI = sk0Var.I(i);
            if (autofillIdI == null) {
                throw hz1.h("Invalid content capture ID");
            }
            if (i2 >= 29) {
                le.g(e4.f(sk0Var.h), autofillIdI, str);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0187  */
    /* JADX WARN: Code duplicated, block: B:34:0x0075  */
    public final void j(int i, tu1 tu1Var) {
        kd0 kd0Var;
        int i2;
        rl1 rl1VarA;
        gh1 gh1Var;
        kd0 kd0Var2;
        if (f()) {
            x21 x21Var = tu1Var.d.f;
            Object objG = x21Var.g(xu1.E);
            if (objG == null) {
                objG = null;
            }
            Boolean bool = (Boolean) objG;
            if (this.j == s5.f && sm.d(bool, Boolean.TRUE)) {
                Object objG2 = x21Var.g(ou1.m);
                if (objG2 == null) {
                    objG2 = null;
                }
                t0 t0Var = (t0) objG2;
                if (t0Var != null && (kd0Var2 = (kd0) t0Var.b) != null) {
                }
            } else if (this.j == s5.g && sm.d(bool, Boolean.FALSE)) {
                Object objG3 = x21Var.g(ou1.m);
                if (objG3 == null) {
                    objG3 = null;
                }
                t0 t0Var2 = (t0) objG3;
                if (t0Var2 != null && (kd0Var = (kd0) t0Var2.b) != null) {
                }
            }
            int i3 = tu1Var.f;
            sk0 sk0Var = this.h;
            if (sk0Var != null && (i2 = Build.VERSION.SDK_INT) >= 29) {
                AutofillId autofillId = this.f.getAutofillId();
                tu1 tu1VarL = tu1Var.l();
                int i4 = tu1Var.f;
                if (tu1VarL == null || (autofillId = sk0Var.I(tu1VarL.f)) != null) {
                    gh1 gh1Var2 = i2 >= 29 ? new gh1((Object) le.d(e4.f(sk0Var.h), autofillId, i4), (byte) 23) : null;
                    if (gh1Var2 == null) {
                        gh1Var = null;
                    } else {
                        ViewStructure viewStructure = (ViewStructure) gh1Var2.g;
                        pu1 pu1Var = tu1Var.d;
                        av1 av1Var = xu1.L;
                        x21 x21Var2 = pu1Var.f;
                        if (x21Var2.c(av1Var)) {
                            gh1Var = null;
                        } else {
                            Bundle extras = viewStructure.getExtras();
                            if (extras != null) {
                                extras.putLong("android.view.contentcapture.EventTimestamp", this.n);
                                extras.putInt("android.view.ViewStructure.extra.EXTRA_VIEW_NODE_INDEX", i);
                            }
                            Object objG4 = x21Var2.g(xu1.A);
                            if (objG4 == null) {
                                objG4 = null;
                            }
                            String str = (String) objG4;
                            if (str != null) {
                                viewStructure.setId(i4, null, null, str);
                            }
                            Object objG5 = x21Var2.g(xu1.n);
                            if (objG5 == null) {
                                objG5 = null;
                            }
                            if (((Boolean) objG5) != null) {
                                viewStructure.setClassName("android.widget.ViewGroup");
                            }
                            Object objG6 = x21Var2.g(xu1.C);
                            if (objG6 == null) {
                                objG6 = null;
                            }
                            List list = (List) objG6;
                            if (list != null) {
                                viewStructure.setClassName("android.widget.TextView");
                                viewStructure.setText(cw0.a(list, "\n", null, 62));
                            }
                            Object objG7 = x21Var2.g(xu1.G);
                            if (objG7 == null) {
                                objG7 = null;
                            }
                            xb xbVar = (xb) objG7;
                            if (xbVar != null) {
                                viewStructure.setClassName("android.widget.EditText");
                                viewStructure.setText(xbVar);
                            }
                            Object objG8 = x21Var2.g(xu1.a);
                            if (objG8 == null) {
                                objG8 = null;
                            }
                            List list2 = (List) objG8;
                            if (list2 != null) {
                                viewStructure.setContentDescription(cw0.a(list2, "\n", null, 62));
                            }
                            Object objG9 = x21Var2.g(xu1.z);
                            if (objG9 == null) {
                                objG9 = null;
                            }
                            if (((oo1) objG9) != null) {
                                viewStructure.setClassName("android.widget.Button");
                            }
                            w62 w62VarK = ib1.k(pu1Var);
                            if (w62VarK != null) {
                                v62 v62Var = w62VarK.a;
                                k72 k72Var = v62Var.b;
                                yz yzVar = v62Var.g;
                                viewStructure.setTextStyle(yzVar.l() * yzVar.b() * n72.c(k72Var.a.b), 0, 0, 0);
                            }
                            s61 s61VarD = tu1Var.d();
                            if (s61VarD == null) {
                                rl1VarA = rl1.e;
                            } else {
                                s61 s61Var = s61VarD.R0().s ? s61VarD : null;
                                if (s61Var != null) {
                                    rl1VarA = tu1Var.a(s61Var);
                                } else {
                                    rl1VarA = rl1.e;
                                }
                            }
                            float f = rl1VarA.a;
                            float f2 = rl1VarA.b;
                            viewStructure.setDimens((int) f, (int) f2, 0, 0, (int) (rl1VarA.c - f), (int) (rl1VarA.d - f2));
                            gh1Var = gh1Var2;
                        }
                    }
                } else {
                    gh1Var = null;
                }
            } else {
                gh1Var = null;
            }
            if (gh1Var != null) {
                this.i.add(new iu(i3, this.n, ju.f, gh1Var));
            }
            List listJ = tu1.j(4, tu1Var);
            int size = listJ.size();
            int i5 = 0;
            for (int i6 = 0; i6 < size; i6++) {
                Object obj = listJ.get(i6);
                if (e().a(((tu1) obj).f)) {
                    j(i5, (tu1) obj);
                    i5++;
                }
            }
        }
    }

    public final void l(tu1 tu1Var) {
        if (f()) {
            this.i.add(new iu(tu1Var.f, this.n, ju.g, null));
            List listJ = tu1.j(4, tu1Var);
            int size = listJ.size();
            for (int i = 0; i < size; i++) {
                l((tu1) listJ.get(i));
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0059 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:15:0x005b A[LOOP:0: B:5:0x0017->B:15:0x005b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:19:0x005e A[EDGE_INSN: B:19:0x005e->B:16:0x005e BREAK  A[LOOP:0: B:5:0x0017->B:15:0x005b], SYNTHETIC] */
    public final void m() {
        d21 d21Var = this.o;
        d21Var.c();
        vl0 vl0VarE = e();
        int[] iArr = vl0VarE.b;
        Object[] objArr = vl0VarE.c;
        long[] jArr = vl0VarE.a;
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
                            int i4 = (i << 3) + i3;
                            d21Var.h(iArr[i4], new uu1(((vu1) objArr[i4]).a, e()));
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
        this.p = new uu1(this.f.getSemanticsOwner().a(), e());
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        Handler handler = this.f.getHandler();
        handler.getClass();
        handler.removeCallbacks(this.r);
        this.h = null;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }
}
