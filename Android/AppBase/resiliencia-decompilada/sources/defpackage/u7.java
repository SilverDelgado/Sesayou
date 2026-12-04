package defpackage;

import android.app.RemoteAction;
import android.graphics.RectF;
import android.view.textclassifier.TextClassification;
import es.uma.seguridad.appbase.modelo.EstadoUi;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class u7 implements od0 {
    public final /* synthetic */ byte f;
    public final /* synthetic */ Object g;

    public /* synthetic */ u7(Object obj, byte b) {
        this.f = b;
        this.g = obj;
    }

    /* JADX WARN: Code duplicated, block: B:157:0x0314 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:158:0x0316 A[Catch: all -> 0x034d, LOOP:8: B:148:0x02ea->B:158:0x0316, LOOP_END, TryCatch #2 {all -> 0x034d, blocks: (B:145:0x02d5, B:148:0x02ea, B:150:0x02f6, B:152:0x0300, B:154:0x0306, B:155:0x030e, B:158:0x0316, B:159:0x0319, B:162:0x0324, B:164:0x0330, B:166:0x033a, B:168:0x0340, B:171:0x034f, B:174:0x0357, B:175:0x035a), top: B:242:0x02d5 }] */
    /* JADX WARN: Code duplicated, block: B:173:0x0355 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:174:0x0357 A[Catch: all -> 0x034d, LOOP:10: B:162:0x0324->B:174:0x0357, LOOP_END, TryCatch #2 {all -> 0x034d, blocks: (B:145:0x02d5, B:148:0x02ea, B:150:0x02f6, B:152:0x0300, B:154:0x0306, B:155:0x030e, B:158:0x0316, B:159:0x0319, B:162:0x0324, B:164:0x0330, B:166:0x033a, B:168:0x0340, B:171:0x034f, B:174:0x0357, B:175:0x035a), top: B:242:0x02d5 }] */
    /* JADX WARN: Code duplicated, block: B:251:0x0136 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:277:0x0319 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:282:0x035a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:0x0131 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:58:0x0133 A[LOOP:2: B:45:0x00fd->B:58:0x0133, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:74:0x0194  */
    /* JADX WARN: Code duplicated, block: B:84:0x01a9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:87:0x01b0  */
    /* JADX WARN: Instruction removed from duplicated block: B:87:0x01b0, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.od0
    public final Object g(Object obj, Object obj2) {
        boolean zG;
        aq1 aq1Var;
        char c;
        char c2;
        Object objQ0;
        char c3 = 7;
        xl xlVarY = null;
        lv1Var = null;
        lv1Var = null;
        lv1Var = null;
        lv1 lv1Var = null;
        mn0 mn0Var = null;
        switch (this.f) {
            case 0:
                h81 h81Var = (h81) this.g;
                rl1 rl1VarQ = t61.q((RectF) obj);
                rl1 rl1VarQ2 = t61.q((RectF) obj2);
                switch (h81Var.f) {
                    case 13:
                        zG = rl1VarQ.g(rl1VarQ2);
                        break;
                    default:
                        zG = rl1VarQ2.a(rl1VarQ.b());
                        break;
                }
                return Boolean.valueOf(zG);
            case 1:
                ((Integer) obj2).getClass();
                gj.a((p01) this.g, (he0) obj, ib1.v(1));
                return nc2.a;
            case 2:
                im1 im1Var = (im1) this.g;
                ((Integer) obj).getClass();
                if (obj2 instanceof nr) {
                    nr nrVar = (nr) obj2;
                    y21 y21Var = im1Var.h;
                    if (y21Var == null) {
                        y21 y21Var2 = jr1.a;
                        y21Var = new y21();
                        im1Var.h = y21Var;
                    }
                    y21Var.k(nrVar);
                    im1Var.f.b(nrVar);
                }
                if (obj2 instanceof le0) {
                    im1Var.e((le0) obj2);
                }
                if (obj2 instanceof el1) {
                    ((el1) obj2).c();
                }
                return nc2.a;
            case 3:
                ((Integer) obj2).getClass();
                np0.h((a62) this.g, (he0) obj, ib1.v(1));
                return nc2.a;
            case 4:
                i42 i42Var = (i42) this.g;
                he0 he0Var = (he0) obj;
                ((Integer) obj2).getClass();
                he0Var.W(666084174);
                String str = i42Var.b;
                he0Var.p(false);
                return str;
            case 5:
                ((Integer) obj2).getClass();
                p5.c((y00) this.g, (he0) obj, ib1.v(1));
                return nc2.a;
            case 6:
                he0 he0Var2 = (he0) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (he0Var2.O(iIntValue & 1, (iIntValue & 3) != 2)) {
                    throw null;
                }
                he0Var2.R();
                return nc2.a;
            case 7:
                ((Integer) obj2).getClass();
                ((ak0) this.g).a((he0) obj, ib1.v(1));
                return nc2.a;
            case EstadoUi.Error.$stable /* 8 */:
                ((Integer) obj2).getClass();
                tx.H((uq) this.g, (he0) obj, ib1.v(7));
                return nc2.a;
            case 9:
                xp1 xp1Var = (xp1) obj;
                List list = (List) ((od0) this.g).g(xp1Var, obj2);
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    Object obj3 = list.get(i);
                    if (obj3 != null && (aq1Var = xp1Var.g) != null && !aq1Var.c(obj3)) {
                        throw new IllegalArgumentException(("item at index " + i + " can't be saved: " + obj3).toString());
                    }
                }
                if (list.isEmpty()) {
                    return null;
                }
                return new ArrayList(list);
            case 10:
                ((v42) this.g).e(((x71) obj2).a);
                return nc2.a;
            case 11:
                u11 u11Var = (u11) this.g;
                Set set = (Set) obj;
                synchronized (u11Var.a) {
                    try {
                        x21 x21Var = u11Var.b;
                        h hVar = new h((Object) set, (Object) u11Var, (byte) 13);
                        wa2.f(1, hVar);
                        Object[] objArr = x21Var.b;
                        long[] jArr = x21Var.a;
                        int length = jArr.length - 2;
                        if (length >= 0) {
                            int i2 = 0;
                            while (true) {
                                long j = jArr[i2];
                                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                    int i3 = 8 - ((~(i2 - length)) >>> 31);
                                    for (int i4 = 0; i4 < i3; i4++) {
                                        if ((j & 255) < 128) {
                                            hVar.k(objArr[(i2 << 3) + i4]);
                                        }
                                        j >>= 8;
                                    }
                                    if (i3 == 8) {
                                        if (i2 != length) {
                                            i2++;
                                        }
                                    }
                                } else if (i2 != length) {
                                    i2++;
                                }
                            }
                        }
                        y21 y21Var3 = u11Var.d;
                        Object[] objArr2 = y21Var3.b;
                        long[] jArr2 = y21Var3.a;
                        int length2 = jArr2.length - 2;
                        if (length2 >= 0) {
                            int i5 = 0;
                            while (true) {
                                long j2 = jArr2[i5];
                                if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                                    int i6 = 8 - ((~(i5 - length2)) >>> 31);
                                    for (int i7 = 0; i7 < i6; i7++) {
                                        if ((j2 & 255) < 128) {
                                            ((lv1) objArr2[(i5 << 3) + i7]).c(nc2.a);
                                        }
                                        j2 >>= 8;
                                    }
                                    if (i6 == 8) {
                                        if (i5 != length2) {
                                            i5++;
                                        }
                                    }
                                } else if (i5 != length2) {
                                    i5++;
                                }
                            }
                        }
                        u11Var.d.b();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return nc2.a;
            case 12:
                bg2 bg2Var = (bg2) this.g;
                String str2 = (String) obj;
                String str3 = (String) obj2;
                str2.getClass();
                str3.getClass();
                bg2Var.getClass();
                wi2.v(to1.B(bg2Var), null, new zf2(bg2Var, str2, str3, null), 3);
                return nc2.a;
            case 13:
                ll1 ll1Var = (ll1) this.g;
                Set set2 = (Set) obj;
                synchronized (ll1Var.c) {
                    try {
                        if (((hl1) ll1Var.u.getValue()).compareTo(hl1.j) >= 0) {
                            y21 y21Var4 = ll1Var.h;
                            if (set2 instanceof kr1) {
                                y21 y21Var5 = ((kr1) set2).f;
                                Object[] objArr3 = y21Var5.b;
                                long[] jArr3 = y21Var5.a;
                                int length3 = jArr3.length - 2;
                                if (length3 >= 0) {
                                    int i8 = 0;
                                    while (true) {
                                        long j3 = jArr3[i8];
                                        if ((((~j3) << c3) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                                            int i9 = 8 - ((~(i8 - length3)) >>> 31);
                                            int i10 = 0;
                                            while (i10 < i9) {
                                                if ((j3 & 255) < 128) {
                                                    Object obj4 = objArr3[(i8 << 3) + i10];
                                                    c2 = c3;
                                                    if (!(obj4 instanceof d02) || ((d02) obj4).e(1)) {
                                                        y21Var4.a(obj4);
                                                    }
                                                } else {
                                                    c2 = c3;
                                                }
                                                j3 >>= 8;
                                                i10++;
                                                c3 = c2;
                                            }
                                            c = c3;
                                            if (i9 == 8) {
                                            }
                                        } else {
                                            c = c3;
                                        }
                                        if (i8 != length3) {
                                            i8++;
                                            c3 = c;
                                        }
                                    }
                                }
                            } else {
                                for (Object obj5 : set2) {
                                    if (!(obj5 instanceof d02) || ((d02) obj5).e(1)) {
                                        y21Var4.a(obj5);
                                    }
                                }
                            }
                            xlVarY = ll1Var.y();
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                    break;
                }
                if (xlVarY != null) {
                    ((zl) xlVarY).h(nc2.a);
                }
                return nc2.a;
            case 14:
                np1 np1Var = (np1) this.g;
                int iIntValue2 = ((Integer) obj).intValue();
                gw gwVar = (gw) obj2;
                hw key = gwVar.getKey();
                gw gwVarU = np1Var.j.u(key);
                if (key == o3.V) {
                    mn0 mn0Var2 = (mn0) gwVarU;
                    mn0 parent = (mn0) gwVar;
                    while (parent != null) {
                        if (parent != mn0Var2 && (parent instanceof lr1)) {
                            ln lnVar = (ln) lf.a.getObjectVolatile((lr1) parent, tn0.f);
                            parent = lnVar != null ? lnVar.getParent() : null;
                        } else {
                            mn0Var = parent;
                            if (mn0Var == mn0Var2) {
                                throw new IllegalStateException(("Flow invariant is violated:\n\t\tEmission from another coroutine is detected.\n\t\tChild of " + mn0Var + ", expected child of " + mn0Var2 + ".\n\t\tFlowCollector is not thread-safe and concurrent emissions are prohibited.\n\t\tTo mitigate this restriction please use 'channelFlow' builder instead of 'flow'").toString());
                            }
                            if (mn0Var2 != null) {
                                iIntValue2++;
                            }
                        }
                    }
                    if (mn0Var == mn0Var2) {
                        throw new IllegalStateException(("Flow invariant is violated:\n\t\tEmission from another coroutine is detected.\n\t\tChild of " + mn0Var + ", expected child of " + mn0Var2 + ".\n\t\tFlowCollector is not thread-safe and concurrent emissions are prohibited.\n\t\tTo mitigate this restriction please use 'channelFlow' builder instead of 'flow'").toString());
                    }
                    if (mn0Var2 != null) {
                        iIntValue2++;
                    }
                } else if (gwVar != gwVarU) {
                    iIntValue2 = Integer.MIN_VALUE;
                } else {
                    iIntValue2++;
                }
                return Integer.valueOf(iIntValue2);
            case ab1.f /* 15 */:
                ms1 ms1Var = (ms1) this.g;
                wi2.v(ms1Var.s0(), null, new ls1(ms1Var, ((Float) obj).floatValue(), ((Float) obj2).floatValue(), null), 3);
                return Boolean.TRUE;
            case 16:
                xl1 xl1Var = (xl1) this.g;
                ((eh1) obj).a();
                xl1Var.f = ((x71) obj2).a;
                return nc2.a;
            case 17:
                ex1 ex1Var = (ex1) this.g;
                Set set3 = (Set) obj;
                synchronized (ex1Var.a) {
                    try {
                        y21 y21Var6 = ex1Var.d;
                        if (y21Var6 != null) {
                            Object[] objArr4 = y21Var6.b;
                            long[] jArr4 = y21Var6.a;
                            int length4 = jArr4.length - 2;
                            if (length4 >= 0) {
                                int i11 = 0;
                                while (true) {
                                    long j4 = jArr4[i11];
                                    if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                                        int i12 = 8 - ((~(i11 - length4)) >>> 31);
                                        int i13 = 0;
                                        while (true) {
                                            if (i13 < i12) {
                                                if ((j4 & 255) >= 128 || !set3.contains(objArr4[(i11 << 3) + i13])) {
                                                    j4 >>= 8;
                                                    i13++;
                                                } else {
                                                    lv1Var = ex1Var.f;
                                                }
                                            } else if (i12 == 8) {
                                                if (i11 != length4) {
                                                    i11++;
                                                }
                                            }
                                        }
                                    } else if (i11 != length4) {
                                        i11++;
                                    }
                                }
                            }
                        } else if (oo.e0(set3, ex1Var.b)) {
                            lv1Var = ex1Var.f;
                        }
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
                if (lv1Var != null) {
                    lv1Var.c(nc2.a);
                }
                return nc2.a;
            case 18:
                ry1 ry1Var = (ry1) this.g;
                Set set4 = (Set) obj;
                AtomicReference atomicReference = ry1Var.b;
                while (true) {
                    Object obj6 = atomicReference.get();
                    if (obj6 == null) {
                        objQ0 = set4;
                    } else if (obj6 instanceof Set) {
                        objQ0 = d91.D(obj6, set4);
                    } else {
                        if (!(obj6 instanceof List)) {
                            ks.b("Unexpected notification");
                            dk.d();
                            return null;
                        }
                        objQ0 = oo.q0((Collection) obj6, d91.C(set4));
                    }
                    do {
                        if (atomicReference.compareAndSet(obj6, objQ0)) {
                            if (ry1Var.b()) {
                                ry1Var.a.k(new ht1(ry1Var, (byte) 4));
                            }
                            return nc2.a;
                        }
                    } while (atomicReference.get() == obj6);
                }
                break;
            case 19:
                TextClassification textClassification = (TextClassification) this.g;
                he0 he0Var3 = (he0) obj;
                ((Integer) obj2).getClass();
                he0Var3.W(950061013);
                String strValueOf = String.valueOf(textClassification.getLabel());
                he0Var3.p(false);
                return strValueOf;
            case 20:
                RemoteAction remoteAction = (RemoteAction) this.g;
                he0 he0Var4 = (he0) obj;
                ((Integer) obj2).intValue();
                he0Var4.W(-1376593684);
                String string = remoteAction.getTitle().toString();
                he0Var4.p(false);
                return string;
            case 21:
                ((kd0) this.g).k(obj);
                return nc2.a;
            default:
                return new xl0(((long) ((oh) this.g).a(0, (int) (((fm0) obj).a & 4294967295L))) & 4294967295L);
        }
    }

    public /* synthetic */ u7(Object obj, int i, byte b) {
        this.f = b;
        this.g = obj;
    }
}
