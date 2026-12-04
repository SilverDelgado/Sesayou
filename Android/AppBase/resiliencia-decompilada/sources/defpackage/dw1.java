package defpackage;

import android.app.AppOpsManager;
import android.content.Context;
import android.os.Binder;
import android.os.Build;
import android.os.Process;
import android.view.View;
import android.view.ViewParent;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import es.uma.seguridad.appbase.R;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.Set;
import java.util.regex.Matcher;

/* JADX INFO: loaded from: classes.dex */
public abstract class dw1 {
    public static final int A(c21 c21Var) {
        int iC;
        int i = c21Var.b;
        int iC2 = c21Var.c(0);
        while (c21Var.b != 0 && c21Var.c(0) == iC2) {
            int i2 = c21Var.b;
            if (i2 == 0) {
                h81.h("IntList is empty.");
                return 0;
            }
            c21Var.e(0, c21Var.a[i2 - 1]);
            c21Var.d(c21Var.b - 1);
            int i3 = c21Var.b;
            int i4 = i3 >>> 1;
            int i5 = 0;
            while (i5 < i4) {
                int iC3 = c21Var.c(i5);
                int i6 = (i5 + 1) * 2;
                int i7 = i6 - 1;
                int iC4 = c21Var.c(i7);
                if (i6 < i3 && (iC = c21Var.c(i6)) > iC4) {
                    if (iC <= iC3) {
                        break;
                    }
                    c21Var.e(i5, iC);
                    c21Var.e(i6, iC3);
                    i5 = i6;
                } else {
                    if (iC4 <= iC3) {
                        break;
                    }
                    c21Var.e(i5, iC4);
                    c21Var.e(i7, iC3);
                    i5 = i7;
                }
            }
        }
        return iC2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x009e, code lost:
    
        if (r15 == r6) goto L35;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object B(defpackage.s22 r12, defpackage.v42 r13, defpackage.xg1 r14, defpackage.vg r15) {
        /*
            Method dump skipped, instruction units count: 213
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dw1.B(s22, v42, xg1, vg):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00c1, code lost:
    
        if (r15 == r6) goto L48;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object C(defpackage.s22 r11, defpackage.v42 r12, defpackage.xg1 r13, int r14, defpackage.vg r15) {
        /*
            Method dump skipped, instruction units count: 247
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dw1.C(s22, v42, xg1, int, vg):java.lang.Object");
    }

    public static final void D() {
        throw new UnsupportedOperationException();
    }

    public static final void E(lb lbVar, nb nbVar) {
        nbVar.g.setValue(lbVar.e.getValue());
        sb sbVar = nbVar.h;
        sb sbVar2 = lbVar.f;
        int iB = sbVar.b();
        for (int i = 0; i < iB; i++) {
            sbVar.e(i, sbVar2.a(i));
        }
        nbVar.j = lbVar.h;
        nbVar.i = lbVar.g;
        nbVar.k = ((Boolean) lbVar.i.getValue()).booleanValue();
    }

    public static final void a(final boolean z, final gn1 gn1Var, final a62 a62Var, he0 he0Var, final int i) {
        int i2;
        x62 x62VarD;
        he0Var.X(-1344558920);
        if ((i & 6) == 0) {
            i2 = (he0Var.g(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= he0Var.d(gn1Var.ordinal()) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= he0Var.h(a62Var) ? 256 : 128;
        }
        if (he0Var.O(i2 & 1, (i2 & 147) != 146)) {
            int i3 = i2 & 14;
            boolean zF = (i3 == 4) | he0Var.f(a62Var);
            Object objL = he0Var.L();
            wg wgVar = fs.a;
            if (zF || objL == wgVar) {
                objL = new x52(a62Var, z);
                he0Var.g0(objL);
            }
            v42 v42Var = (v42) objL;
            boolean zH = (i3 == 4) | he0Var.h(a62Var);
            Object objL2 = he0Var.L();
            if (zH || objL2 == wgVar) {
                objL2 = new c62(a62Var, z);
                he0Var.g0(objL2);
            }
            a81 a81Var = (a81) objL2;
            boolean zG = d72.g(a62Var.l().b);
            int i4 = (int) (z ? a62Var.l().b >> 32 : a62Var.l().b & 4294967295L);
            bu0 bu0Var = a62Var.d;
            float fE = 0.0f;
            if (bu0Var != null && (x62VarD = bu0Var.d()) != null) {
                w62 w62Var = x62VarD.a;
                if (i4 >= 0) {
                    v62 v62Var = w62Var.a;
                    p11 p11Var = w62Var.b;
                    if (v62Var.a.g.length() != 0) {
                        int iMin = Math.min(p11Var.d(i4), Math.min(p11Var.b - 1, p11Var.f - 1));
                        if (i4 <= p11Var.c(iMin, false)) {
                            p11Var.l(iMin);
                            ArrayList arrayList = p11Var.h;
                            oc1 oc1Var = (oc1) arrayList.get(wa2.m(iMin, arrayList));
                            v7 v7Var = oc1Var.a;
                            int i5 = iMin - oc1Var.d;
                            u62 u62Var = v7Var.d;
                            fE = u62Var.e(i5) - u62Var.g(i5);
                        }
                    }
                }
            }
            float f = fE;
            boolean zH2 = he0Var.h(v42Var);
            Object objL3 = he0Var.L();
            if (zH2 || objL3 == wgVar) {
                objL3 = new s6(v42Var, (byte) 5);
                he0Var.g0(objL3);
            }
            wa2.b(a81Var, z, gn1Var, zG, 0L, f, o22.a(m01.a, v42Var, (PointerInputEventHandler) objL3), he0Var, (i2 << 3) & 1008);
        } else {
            he0Var.R();
        }
        el1 el1VarR = he0Var.r();
        if (el1VarR != null) {
            el1VarR.d = new od0() { // from class: b62
                @Override // defpackage.od0
                public final Object g(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iV = ib1.v(i | 1);
                    dw1.a(z, gn1Var, a62Var, (he0) obj, iV);
                    return nc2.a;
                }
            };
        }
    }

    public static final void b(c21 c21Var, int i) {
        if (c21Var.b == 0 || !(c21Var.c(0) == i || c21Var.c(c21Var.b - 1) == i)) {
            int i2 = c21Var.b;
            c21Var.a(i);
            while (i2 > 0) {
                int i3 = ((i2 + 1) >>> 1) - 1;
                int iC = c21Var.c(i3);
                if (i <= iC) {
                    break;
                }
                c21Var.e(i2, iC);
                i2 = i3;
            }
            c21Var.e(i2, i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:52:0x011e A[Catch: CancellationException -> 0x0189, TRY_LEAVE, TryCatch #4 {CancellationException -> 0x0189, blocks: (B:50:0x0109, B:52:0x011e), top: B:91:0x0109 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x0152 A[Catch: CancellationException -> 0x003e, TryCatch #3 {CancellationException -> 0x003e, blocks: (B:14:0x0039, B:56:0x0142, B:58:0x0152, B:60:0x015c, B:61:0x0169, B:62:0x016e, B:63:0x016f), top: B:89:0x0039 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x015c A[Catch: CancellationException -> 0x003e, TryCatch #3 {CancellationException -> 0x003e, blocks: (B:14:0x0039, B:56:0x0142, B:58:0x0152, B:60:0x015c, B:61:0x0169, B:62:0x016e, B:63:0x016f), top: B:89:0x0039 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x0169 A[Catch: CancellationException -> 0x003e, TryCatch #3 {CancellationException -> 0x003e, blocks: (B:14:0x0039, B:56:0x0142, B:58:0x0152, B:60:0x015c, B:61:0x0169, B:62:0x016e, B:63:0x016f), top: B:89:0x0039 }] */
    /* JADX WARN: Code duplicated, block: B:63:0x016f A[Catch: CancellationException -> 0x003e, TRY_LEAVE, TryCatch #3 {CancellationException -> 0x003e, blocks: (B:14:0x0039, B:56:0x0142, B:58:0x0152, B:60:0x015c, B:61:0x0169, B:62:0x016e, B:63:0x016f), top: B:89:0x0039 }] */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object c(defpackage.nb r24, defpackage.jb r25, long r26, final defpackage.kd0 r28, defpackage.hv r29) {
        /*
            Method dump skipped, instruction units count: 434
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dw1.c(nb, jb, long, kd0, hv):java.lang.Object");
    }

    public static Object d(float f, float f2, sa2 sa2Var, od0 od0Var, m22 m22Var, int i) {
        mb mbVarS = sa2Var;
        if ((i & 8) != 0) {
            mbVarS = qk.S(0.0f, 0.0f, null, 7);
        }
        mb mbVar = mbVarS;
        va2 va2Var = d91.s;
        Float f3 = new Float(f);
        Float f4 = new Float(f2);
        Float f5 = new Float(0.0f);
        kd0 kd0Var = va2Var.a;
        sb sbVarC = (sb) kd0Var.k(f5);
        if (sbVarC == null) {
            sbVarC = ((sb) kd0Var.k(f3)).c();
        }
        sb sbVar = sbVarC;
        Object objC = c(new nb(va2Var, f3, sbVar, 56), new n32(mbVar, va2Var, f3, f4, sbVar), Long.MIN_VALUE, new rv1((Object) od0Var, (byte) 4), m22Var);
        nc2 nc2Var = nc2.a;
        sw swVar = sw.f;
        if (objC != swVar) {
            objC = nc2Var;
        }
        return objC == swVar ? objC : nc2Var;
    }

    public static final Object e(nb nbVar, Float f, y70 y70Var, kd0 kd0Var, m22 m22Var) {
        Object objC = c(nbVar, new n32(y70Var, nbVar.f, nbVar.g.getValue(), f, nbVar.h), nbVar.i, kd0Var, m22Var);
        return objC == sw.f ? objC : nc2.a;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x003f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x004b  */
    /* JADX WARN: Code duplicated, block: B:23:0x0058 A[LOOP:0: B:19:0x0049->B:23:0x0058, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:26:0x0031 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x003d -> B:18:0x0040). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object f(defpackage.s22 r6, defpackage.vg r7) {
        /*
            boolean r0 = r7 instanceof defpackage.cu1
            if (r0 == 0) goto L13
            r0 = r7
            cu1 r0 = (defpackage.cu1) r0
            int r1 = r0.k
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.k = r1
            goto L18
        L13:
            cu1 r0 = new cu1
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.j
            int r1 = r0.k
            r2 = 1
            if (r1 == 0) goto L2e
            if (r1 != r2) goto L27
            s22 r6 = r0.i
            defpackage.oa1.s(r7)
            goto L40
        L27:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.dk.t(r6)
            r6 = 0
            return r6
        L2e:
            defpackage.oa1.s(r7)
        L31:
            r0.i = r6
            r0.k = r2
            yg1 r7 = defpackage.yg1.g
            java.lang.Object r7 = r6.a(r7, r0)
            sw r1 = defpackage.sw.f
            if (r7 != r1) goto L40
            return r1
        L40:
            xg1 r7 = (defpackage.xg1) r7
            java.util.List r1 = r7.a
            int r3 = r1.size()
            r4 = 0
        L49:
            if (r4 >= r3) goto L5b
            java.lang.Object r5 = r1.get(r4)
            eh1 r5 = (defpackage.eh1) r5
            boolean r5 = defpackage.za1.g(r5)
            if (r5 != 0) goto L58
            goto L31
        L58:
            int r4 = r4 + 1
            goto L49
        L5b:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dw1.f(s22, vg):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0076 A[RETURN] */
    public static final boolean g(t90 t90Var, qa qaVar) {
        int iOrdinal = t90Var.J0().ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                t90 t90VarX = tx.X(t90Var);
                if (t90VarX == null) {
                    dk.t("ActiveParent must have a focusedChild");
                    return false;
                }
                int iOrdinal2 = t90VarX.J0().ordinal();
                if (iOrdinal2 != 0) {
                    if (iOrdinal2 == 1) {
                        if (g(t90VarX, qaVar) || m(t90Var, t90VarX, 2, qaVar) || (t90VarX.G0().a && ((Boolean) qaVar.k(t90VarX)).booleanValue())) {
                            return true;
                        }
                        return false;
                    }
                    if (iOrdinal2 != 2) {
                        if (iOrdinal2 != 3) {
                            dk.n();
                            return false;
                        }
                        dk.t("ActiveParent must have a focusedChild");
                        return false;
                    }
                }
                return m(t90Var, t90VarX, 2, qaVar);
            }
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    dk.n();
                    return false;
                }
                if (!t(t90Var, qaVar)) {
                    if (!(t90Var.G0().a ? ((Boolean) qaVar.k(t90Var)).booleanValue() : false)) {
                        return false;
                    }
                }
                return true;
            }
        }
        return t(t90Var, qaVar);
    }

    public static zv1 h(zv1 zv1Var) {
        iy0 iy0Var = zv1Var.f;
        iy0Var.b();
        return iy0Var.n > 0 ? zv1Var : zv1.g;
    }

    public static int i(Context context, String str) {
        int iNoteProxyOpNoThrow;
        int iMyPid = Process.myPid();
        int iMyUid = Process.myUid();
        String packageName = context.getPackageName();
        if (context.checkPermission(str, iMyPid, iMyUid) != -1) {
            String strPermissionToOp = AppOpsManager.permissionToOp(str);
            if (strPermissionToOp != null) {
                if (packageName == null) {
                    String[] packagesForUid = context.getPackageManager().getPackagesForUid(iMyUid);
                    if (packagesForUid != null && packagesForUid.length > 0) {
                        packageName = packagesForUid[0];
                    }
                }
                int iMyUid2 = Process.myUid();
                String packageName2 = context.getPackageName();
                if (iMyUid2 == iMyUid && Objects.equals(packageName2, packageName) && Build.VERSION.SDK_INT >= 29) {
                    AppOpsManager appOpsManager = (AppOpsManager) context.getSystemService(AppOpsManager.class);
                    iNoteProxyOpNoThrow = appOpsManager == null ? 1 : appOpsManager.checkOpNoThrow(strPermissionToOp, Binder.getCallingUid(), packageName);
                    if (iNoteProxyOpNoThrow == 0) {
                        iNoteProxyOpNoThrow = appOpsManager != null ? appOpsManager.checkOpNoThrow(strPermissionToOp, iMyUid, le.b(context)) : 1;
                    }
                } else {
                    iNoteProxyOpNoThrow = ((AppOpsManager) context.getSystemService(AppOpsManager.class)).noteProxyOpNoThrow(strPermissionToOp, packageName);
                }
                if (iNoteProxyOpNoThrow != 0) {
                    return -2;
                }
            }
            return 0;
        }
        return -1;
    }

    public static final void j(lb lbVar, long j, float f, jb jbVar, nb nbVar, kd0 kd0Var) {
        long jC = f == 0.0f ? jbVar.c() : (long) ((j - lbVar.c) / f);
        lbVar.g = j;
        lbVar.e.setValue(jbVar.b(jC));
        lbVar.f = jbVar.f(jC);
        if (jbVar.g(jC)) {
            lbVar.h = lbVar.g;
            lbVar.i.setValue(Boolean.FALSE);
        }
        E(lbVar, nbVar);
        kd0Var.k(lbVar);
    }

    public static final ke k(Matcher matcher, int i, CharSequence charSequence) {
        if (matcher.find(i)) {
            return new ke(matcher, charSequence);
        }
        return null;
    }

    public static final boolean l(t90 t90Var, qa qaVar) {
        int iOrdinal = t90Var.J0().ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                t90 t90VarX = tx.X(t90Var);
                if (t90VarX != null) {
                    return l(t90VarX, qaVar) || m(t90Var, t90VarX, 1, qaVar);
                }
                dk.t("ActiveParent must have a focusedChild");
                return false;
            }
            if (iOrdinal != 2) {
                if (iOrdinal == 3) {
                    return t90Var.G0().a ? ((Boolean) qaVar.k(t90Var)).booleanValue() : u(t90Var, qaVar);
                }
                dk.n();
                return false;
            }
        }
        return u(t90Var, qaVar);
    }

    public static final boolean m(t90 t90Var, t90 t90Var2, int i, qa qaVar) {
        if (y(t90Var, t90Var2, i, qaVar)) {
            return true;
        }
        Boolean bool = (Boolean) tm0.S(t90Var, i, new a91(((m90) ((b5) to1.R(t90Var)).getFocusOwner()).f(), t90Var, t90Var2, i, qaVar));
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public static final float n(iw iwVar) {
        w01 w01Var = (w01) iwVar.u(v01.g);
        float fG = w01Var != null ? w01Var.G() : 1.0f;
        if (fG >= 0.0f) {
            return fG;
        }
        ni1.b("negative scale factor");
        return fG;
    }

    public static final ViewParent o(View view) {
        view.getClass();
        ViewParent parent = view.getParent();
        if (parent != null) {
            return parent;
        }
        Object tag = view.getTag(R.id.view_tree_disjoint_parent);
        if (tag instanceof ViewParent) {
            return (ViewParent) tag;
        }
        return null;
    }

    public static final void p(he0 he0Var, Integer num, od0 od0Var) {
        if (he0Var.S) {
            he0Var.b(od0Var, num);
        }
    }

    public static final boolean q(a62 a62Var, boolean z) {
        lq0 lq0VarC;
        bu0 bu0Var = a62Var.d;
        if (bu0Var == null || (lq0VarC = bu0Var.c()) == null) {
            return false;
        }
        rl1 rl1VarP = qa1.p(lq0VarC);
        long j = a62Var.j(z);
        float f = rl1VarP.a;
        float f2 = rl1VarP.c;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
        if (f > fIntBitsToFloat || fIntBitsToFloat > f2) {
            return false;
        }
        float f3 = rl1VarP.b;
        float f4 = rl1VarP.d;
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L));
        return f3 <= fIntBitsToFloat2 && fIntBitsToFloat2 <= f4;
    }

    /* JADX WARN: Code duplicated, block: B:107:0x00d8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x00bd A[Catch: all -> 0x0053, TryCatch #1 {all -> 0x0053, blocks: (B:21:0x004f, B:44:0x00b5, B:46:0x00bd, B:48:0x00c9, B:50:0x00d5, B:41:0x009b), top: B:99:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:48:0x00c9 A[Catch: all -> 0x0053, TryCatch #1 {all -> 0x0053, blocks: (B:21:0x004f, B:44:0x00b5, B:46:0x00bd, B:48:0x00c9, B:50:0x00d5, B:41:0x009b), top: B:99:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:50:0x00d5 A[Catch: all -> 0x0053, TRY_LEAVE, TryCatch #1 {all -> 0x0053, blocks: (B:21:0x004f, B:44:0x00b5, B:46:0x00bd, B:48:0x00c9, B:50:0x00d5, B:41:0x009b), top: B:99:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0166, code lost:
    
        if (r3 == r13) goto L83;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object r(defpackage.s22 r17, defpackage.dx1 r18, defpackage.e7 r19, defpackage.xg1 r20, defpackage.vg r21) {
        /*
            Method dump skipped, instruction units count: 414
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dw1.r(s22, dx1, e7, xg1, vg):java.lang.Object");
    }

    public static long s(int i, int i2, int i3, int i4) {
        return (((long) (i2 & 32767)) << 15) | ((long) (i & 32767)) | (((long) (i3 & 32767)) << 30) | (((long) (i4 & 32767)) << 45) | Long.MIN_VALUE;
    }

    public static final boolean t(t90 t90Var, qa qaVar) {
        Object[] objArr = new t90[16];
        if (!t90Var.f.s) {
            kk0.b("visitChildren called on an unattached node");
        }
        f31 f31Var = new f31(new o01[16]);
        o01 o01Var = t90Var.f;
        o01 o01Var2 = o01Var.k;
        if (o01Var2 == null) {
            to1.i(f31Var, o01Var);
        } else {
            f31Var.b(o01Var2);
        }
        int i = 0;
        while (true) {
            int i2 = f31Var.h;
            if (i2 == 0) {
                break;
            }
            o01 o01VarM = (o01) f31Var.k(i2 - 1);
            if ((o01VarM.i & 1024) == 0) {
                to1.i(f31Var, o01VarM);
            } else {
                while (o01VarM != null) {
                    if ((o01VarM.h & 1024) != 0) {
                        f31 f31Var2 = null;
                        while (o01VarM != null) {
                            if (o01VarM instanceof t90) {
                                t90 t90Var2 = (t90) o01VarM;
                                int i3 = i + 1;
                                if (objArr.length < i3) {
                                    int length = objArr.length;
                                    Object[] objArr2 = new Object[Math.max(i3, length * 2)];
                                    System.arraycopy(objArr, 0, objArr2, 0, length);
                                    objArr = objArr2;
                                }
                                objArr[i] = t90Var2;
                                i = i3;
                            } else if ((o01VarM.h & 1024) != 0 && (o01VarM instanceof oz)) {
                                int i4 = 0;
                                for (o01 o01Var3 = ((oz) o01VarM).u; o01Var3 != null; o01Var3 = o01Var3.k) {
                                    if ((o01Var3.h & 1024) != 0) {
                                        i4++;
                                        if (i4 == 1) {
                                            o01VarM = o01Var3;
                                        } else {
                                            if (f31Var2 == null) {
                                                f31Var2 = new f31(new o01[16]);
                                            }
                                            if (o01VarM != null) {
                                                f31Var2.b(o01VarM);
                                                o01VarM = null;
                                            }
                                            f31Var2.b(o01Var3);
                                        }
                                    }
                                }
                                if (i4 == 1) {
                                }
                            }
                            o01VarM = to1.M(f31Var2);
                        }
                        break;
                    }
                    o01VarM = o01VarM.k;
                }
            }
        }
        Arrays.sort(objArr, 0, i, u90.b);
        int i5 = i - 1;
        if (i5 < objArr.length) {
            while (i5 >= 0) {
                t90 t90Var3 = (t90) objArr[i5];
                if (tx.c0(t90Var3) && g(t90Var3, qaVar)) {
                    return true;
                }
                i5--;
            }
        }
        return false;
    }

    public static final boolean u(t90 t90Var, qa qaVar) {
        Object[] objArr = new t90[16];
        if (!t90Var.f.s) {
            kk0.b("visitChildren called on an unattached node");
        }
        f31 f31Var = new f31(new o01[16]);
        o01 o01Var = t90Var.f;
        o01 o01Var2 = o01Var.k;
        if (o01Var2 == null) {
            to1.i(f31Var, o01Var);
        } else {
            f31Var.b(o01Var2);
        }
        int i = 0;
        while (true) {
            int i2 = f31Var.h;
            if (i2 == 0) {
                break;
            }
            o01 o01VarM = (o01) f31Var.k(i2 - 1);
            if ((o01VarM.i & 1024) == 0) {
                to1.i(f31Var, o01VarM);
            } else {
                while (o01VarM != null) {
                    if ((o01VarM.h & 1024) != 0) {
                        f31 f31Var2 = null;
                        while (o01VarM != null) {
                            if (o01VarM instanceof t90) {
                                t90 t90Var2 = (t90) o01VarM;
                                int i3 = i + 1;
                                if (objArr.length < i3) {
                                    int length = objArr.length;
                                    Object[] objArr2 = new Object[Math.max(i3, length * 2)];
                                    System.arraycopy(objArr, 0, objArr2, 0, length);
                                    objArr = objArr2;
                                }
                                objArr[i] = t90Var2;
                                i = i3;
                            } else if ((o01VarM.h & 1024) != 0 && (o01VarM instanceof oz)) {
                                int i4 = 0;
                                for (o01 o01Var3 = ((oz) o01VarM).u; o01Var3 != null; o01Var3 = o01Var3.k) {
                                    if ((o01Var3.h & 1024) != 0) {
                                        i4++;
                                        if (i4 == 1) {
                                            o01VarM = o01Var3;
                                        } else {
                                            if (f31Var2 == null) {
                                                f31Var2 = new f31(new o01[16]);
                                            }
                                            if (o01VarM != null) {
                                                f31Var2.b(o01VarM);
                                                o01VarM = null;
                                            }
                                            f31Var2.b(o01Var3);
                                        }
                                    }
                                }
                                if (i4 == 1) {
                                }
                            }
                            o01VarM = to1.M(f31Var2);
                        }
                        break;
                    }
                    o01VarM = o01VarM.k;
                }
            }
        }
        Arrays.sort(objArr, 0, i, u90.b);
        for (int i5 = 0; i5 < i; i5++) {
            t90 t90Var3 = (t90) objArr[i5];
            if (tx.c0(t90Var3) && l(t90Var3, qaVar)) {
                return true;
            }
        }
        return false;
    }

    public static LinkedHashSet v(Set set, w31 w31Var) {
        set.getClass();
        LinkedHashSet linkedHashSet = new LinkedHashSet(qy0.J(set.size() + 1));
        linkedHashSet.addAll(set);
        linkedHashSet.add(w31Var);
        return linkedHashSet;
    }

    public static final void w(he0 he0Var, kd0 kd0Var) {
        he0Var.b(new u7(kd0Var, (byte) 21), nc2.a);
    }

    public static final zp1 x(he0 he0Var) {
        he0Var.W(1967007413);
        Object[] objArr = new Object[0];
        Object objL = he0Var.L();
        if (objL == fs.a) {
            objL = new v31((byte) 6);
            he0Var.g0(objL);
        }
        zp1 zp1Var = (zp1) na1.q(objArr, zp1.j, (zc0) objL, he0Var, 384);
        zp1Var.h = (aq1) he0Var.j(cq1.a);
        he0Var.p(false);
        return zp1Var;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x014c  */
    /* JADX WARN: Code duplicated, block: B:129:0x019e  */
    /* JADX WARN: Code duplicated, block: B:158:0x014a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:166:0x0187 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:87:0x011f  */
    /* JADX WARN: Code duplicated, block: B:90:0x012e  */
    /* JADX WARN: Code duplicated, block: B:92:0x013a A[ADDED_TO_REGION, LOOP:6: B:92:0x013a->B:120:0x0187, LOOP_START, PHI: r13
  0x013a: PHI (r13v13 o01) = (r13v7 o01), (r13v14 o01) binds: [B:91:0x0138, B:120:0x0187] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:93:0x013c  */
    /* JADX WARN: Code duplicated, block: B:95:0x0142  */
    /* JADX WARN: Code duplicated, block: B:97:0x0146  */
    public static final boolean y(t90 t90Var, t90 t90Var2, int i, qa qaVar) {
        o01 o01Var;
        o01 o01Var2;
        dr0 dr0VarQ;
        o61 o61Var;
        o01 o01VarM;
        f31 f31Var;
        if (t90Var.J0() != s90.g) {
            dk.t("This function should only be used within a parent that has focus.");
            return false;
        }
        Object[] objArr = new t90[16];
        if (!t90Var.f.s) {
            kk0.b("visitChildren called on an unattached node");
        }
        f31 f31Var2 = new f31(new o01[16]);
        o01 o01Var3 = t90Var.f;
        o01 o01Var4 = o01Var3.k;
        if (o01Var4 == null) {
            to1.i(f31Var2, o01Var3);
        } else {
            f31Var2.b(o01Var4);
        }
        int i2 = 0;
        while (true) {
            int i3 = f31Var2.h;
            o01Var = null;
            if (i3 == 0) {
                break;
            }
            o01 o01VarM2 = (o01) f31Var2.k(i3 - 1);
            if ((o01VarM2.i & 1024) == 0) {
                to1.i(f31Var2, o01VarM2);
            } else {
                while (o01VarM2 != null) {
                    if ((o01VarM2.h & 1024) != 0) {
                        f31 f31Var3 = null;
                        while (o01VarM2 != null) {
                            if (o01VarM2 instanceof t90) {
                                t90 t90Var3 = (t90) o01VarM2;
                                int i4 = i2 + 1;
                                if (objArr.length < i4) {
                                    int length = objArr.length;
                                    Object[] objArr2 = new Object[Math.max(i4, length * 2)];
                                    System.arraycopy(objArr, 0, objArr2, 0, length);
                                    objArr = objArr2;
                                }
                                objArr[i2] = t90Var3;
                                i2 = i4;
                            } else if ((o01VarM2.h & 1024) != 0 && (o01VarM2 instanceof oz)) {
                                int i5 = 0;
                                for (o01 o01Var5 = ((oz) o01VarM2).u; o01Var5 != null; o01Var5 = o01Var5.k) {
                                    if ((o01Var5.h & 1024) != 0) {
                                        i5++;
                                        if (i5 == 1) {
                                            o01VarM2 = o01Var5;
                                        } else {
                                            if (f31Var3 == null) {
                                                f31Var3 = new f31(new o01[16]);
                                            }
                                            if (o01VarM2 != null) {
                                                f31Var3.b(o01VarM2);
                                                o01VarM2 = null;
                                            }
                                            f31Var3.b(o01Var5);
                                        }
                                    }
                                }
                                if (i5 == 1) {
                                }
                            }
                            o01VarM2 = to1.M(f31Var3);
                        }
                        break;
                    }
                    o01VarM2 = o01VarM2.k;
                }
            }
        }
        Arrays.sort(objArr, 0, i2, u90.b);
        if (i != 1) {
            if (i != 2) {
                dk.t("This function should only be used for 1-D focus search");
                return false;
            }
            am0 am0VarL = za1.L(0, i2);
            int i6 = am0VarL.f;
            int i7 = am0VarL.g;
            if (i6 <= i7) {
                boolean z = false;
                while (true) {
                    if (z) {
                        t90 t90Var4 = (t90) objArr[i7];
                        if (tx.c0(t90Var4) && g(t90Var4, qaVar)) {
                            return true;
                        }
                    }
                    if (sm.d(objArr[i7], t90Var2)) {
                        z = true;
                    }
                    if (i7 == i6) {
                        break;
                    }
                    i7--;
                }
            }
            if (i != 1) {
                if (!t90Var.f.s) {
                    kk0.b("visitAncestors called on an unattached node");
                }
                o01Var2 = t90Var.f.j;
                dr0VarQ = to1.Q(t90Var);
                loop5: while (dr0VarQ != null) {
                    if ((((o01) dr0VarQ.J.g).i & 1024) != 0) {
                        while (o01Var2 != null) {
                            if ((o01Var2.h & 1024) != 0) {
                                o01VarM = o01Var2;
                                f31Var = null;
                                while (o01VarM != null) {
                                    if (o01VarM instanceof t90) {
                                        o01Var = o01VarM;
                                        break loop5;
                                    }
                                    if ((o01VarM.h & 1024) == 0) {
                                    }
                                    o01VarM = to1.M(f31Var);
                                }
                            }
                            o01Var2 = o01Var2.j;
                        }
                    }
                    dr0VarQ = dr0VarQ.u();
                    if (dr0VarQ != null) {
                    }
                }
                if (o01Var != null) {
                    return ((Boolean) qaVar.k(t90Var)).booleanValue();
                }
            }
            return false;
        }
        am0 am0VarL2 = za1.L(0, i2);
        int i8 = am0VarL2.f;
        int i9 = am0VarL2.g;
        if (i8 <= i9) {
            boolean z2 = false;
            while (true) {
                if (z2) {
                    t90 t90Var5 = (t90) objArr[i8];
                    if (tx.c0(t90Var5) && l(t90Var5, qaVar)) {
                        return true;
                    }
                }
                if (sm.d(objArr[i8], t90Var2)) {
                    z2 = true;
                }
                if (i8 == i9) {
                    break;
                }
                i8++;
            }
        }
        if (i != 1 && t90Var.G0().a) {
            if (!t90Var.f.s) {
                kk0.b("visitAncestors called on an unattached node");
            }
            o01Var2 = t90Var.f.j;
            dr0VarQ = to1.Q(t90Var);
            loop5: while (dr0VarQ != null) {
                if ((((o01) dr0VarQ.J.g).i & 1024) != 0) {
                    while (o01Var2 != null) {
                        if ((o01Var2.h & 1024) != 0) {
                            o01VarM = o01Var2;
                            f31Var = null;
                            while (o01VarM != null) {
                                if (o01VarM instanceof t90) {
                                    o01Var = o01VarM;
                                    break loop5;
                                }
                                if ((o01VarM.h & 1024) == 0 && (o01VarM instanceof oz)) {
                                    int i10 = 0;
                                    for (o01 o01Var6 = ((oz) o01VarM).u; o01Var6 != null; o01Var6 = o01Var6.k) {
                                        if ((o01Var6.h & 1024) != 0) {
                                            i10++;
                                            if (i10 == 1) {
                                                o01VarM = o01Var6;
                                            } else {
                                                if (f31Var == null) {
                                                    f31Var = new f31(new o01[16]);
                                                }
                                                if (o01VarM != null) {
                                                    f31Var.b(o01VarM);
                                                    o01VarM = null;
                                                }
                                                f31Var.b(o01Var6);
                                            }
                                        }
                                    }
                                    if (i10 == 1) {
                                    }
                                }
                                o01VarM = to1.M(f31Var);
                            }
                        }
                        o01Var2 = o01Var2.j;
                    }
                }
                dr0VarQ = dr0VarQ.u();
                o01Var2 = (dr0VarQ != null || (o61Var = dr0VarQ.J) == null) ? null : (d32) o61Var.f;
            }
            if (o01Var != null) {
                return ((Boolean) qaVar.k(t90Var)).booleanValue();
            }
        }
        return false;
    }

    public static final void z(od0 od0Var, he0 he0Var, Object obj) {
        if (he0Var.S || !sm.d(he0Var.L(), obj)) {
            he0Var.g0(obj);
            he0Var.b(od0Var, obj);
        }
    }
}
