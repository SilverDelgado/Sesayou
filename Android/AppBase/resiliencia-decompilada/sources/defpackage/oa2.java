package defpackage;

import es.uma.seguridad.appbase.datos.BaseDatos_Impl;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class oa2 {
    public static final String[] k = {"INSERT", "UPDATE", "DELETE"};
    public final BaseDatos_Impl a;
    public final LinkedHashMap b;
    public final boolean c;
    public final j d;
    public final String[] f;
    public final r71 g;
    public final p1 h;
    public final AtomicBoolean i = new AtomicBoolean(false);
    public zc0 j = new z2((byte) 9);
    public final LinkedHashMap e = new LinkedHashMap();

    public oa2(BaseDatos_Impl baseDatos_Impl, LinkedHashMap linkedHashMap, LinkedHashMap linkedHashMap2, String[] strArr, boolean z, j jVar) {
        String lowerCase;
        this.a = baseDatos_Impl;
        this.b = linkedHashMap;
        this.c = z;
        this.d = jVar;
        int length = strArr.length;
        String[] strArr2 = new String[length];
        for (int i = 0; i < length; i++) {
            String str = strArr[i];
            Locale locale = Locale.ROOT;
            String lowerCase2 = str.toLowerCase(locale);
            lowerCase2.getClass();
            this.e.put(lowerCase2, Integer.valueOf(i));
            String str2 = (String) this.b.get(strArr[i]);
            if (str2 != null) {
                lowerCase = str2.toLowerCase(locale);
                lowerCase.getClass();
            } else {
                lowerCase = null;
            }
            if (lowerCase != null) {
                lowerCase2 = lowerCase;
            }
            strArr2[i] = lowerCase2;
        }
        this.f = strArr2;
        for (Map.Entry entry : this.b.entrySet()) {
            String str3 = (String) entry.getValue();
            Locale locale2 = Locale.ROOT;
            String lowerCase3 = str3.toLowerCase(locale2);
            lowerCase3.getClass();
            if (this.e.containsKey(lowerCase3)) {
                String lowerCase4 = ((String) entry.getKey()).toLowerCase(locale2);
                lowerCase4.getClass();
                LinkedHashMap linkedHashMap3 = this.e;
                linkedHashMap3.put(lowerCase4, qy0.I(lowerCase3, linkedHashMap3));
            }
        }
        this.g = new r71(this.f.length);
        this.h = new p1(this.f.length);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(sh1 sh1Var, hv hvVar) {
        ia2 ia2Var;
        if (hvVar instanceof ia2) {
            ia2Var = (ia2) hvVar;
            int i = ia2Var.l;
            if ((i & Integer.MIN_VALUE) != 0) {
                ia2Var.l = i - Integer.MIN_VALUE;
            } else {
                ia2Var = new ia2(this, hvVar);
            }
        } else {
            ia2Var = new ia2(this, hvVar);
        }
        Object objD = ia2Var.j;
        int i2 = ia2Var.l;
        sw swVar = sw.f;
        if (i2 == 0) {
            oa1.s(objD);
            xq1 xq1Var = new xq1((byte) 23);
            ia2Var.i = sh1Var;
            ia2Var.l = 1;
            objD = sh1Var.d("SELECT * FROM room_table_modification_log WHERE invalidated = 1", xq1Var, ia2Var);
            if (objD != swVar) {
            }
            return swVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                dk.t("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            Set set = (Set) ia2Var.i;
            oa1.s(objD);
            return set;
        }
        sh1Var = (sh1) ia2Var.i;
        oa1.s(objD);
        Set set2 = (Set) objD;
        if (!set2.isEmpty()) {
            ia2Var.i = set2;
            ia2Var.l = 2;
            if (oa1.c(sh1Var, "UPDATE room_table_modification_log SET invalidated = 0 WHERE invalidated = 1", ia2Var) == swVar) {
                return swVar;
            }
        }
        return set2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(hv hvVar) throws Throwable {
        ja2 ja2Var;
        ke keVar;
        Object value;
        int[] iArr;
        if (hvVar instanceof ja2) {
            ja2Var = (ja2) hvVar;
            int i = ja2Var.l;
            if ((i & Integer.MIN_VALUE) != 0) {
                ja2Var.l = i - Integer.MIN_VALUE;
            } else {
                ja2Var = new ja2(this, hvVar);
            }
        } else {
            ja2Var = new ja2(this, hvVar);
        }
        Object objJ = ja2Var.j;
        int i2 = ja2Var.l;
        gv gvVar = null;
        if (i2 == 0) {
            oa1.s(objJ);
            BaseDatos_Impl baseDatos_Impl = this.a;
            ke keVar2 = baseDatos_Impl.g;
            boolean zB = keVar2.b();
            x50 x50Var = x50.f;
            if (!zB) {
                return x50Var;
            }
            try {
                if (!this.i.compareAndSet(true, false)) {
                    keVar2.E();
                    return x50Var;
                }
                if (!((Boolean) this.j.a()).booleanValue()) {
                    keVar2.E();
                    return x50Var;
                }
                j7 j7Var = new j7(this, gvVar, (byte) 4);
                ja2Var.i = keVar2;
                ja2Var.l = 1;
                objJ = baseDatos_Impl.j(false, j7Var, ja2Var);
                sw swVar = sw.f;
                if (objJ == swVar) {
                    return swVar;
                }
                keVar = keVar2;
            } catch (Throwable th) {
                th = th;
                keVar = keVar2;
                keVar.E();
                throw th;
            }
        } else {
            if (i2 != 1) {
                dk.t("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            keVar = ja2Var.i;
            try {
                oa1.s(objJ);
            } catch (Throwable th2) {
                th = th2;
                keVar.E();
                throw th;
            }
        }
        Set set = (Set) objJ;
        if (!set.isEmpty()) {
            p1 p1Var = this.h;
            set.getClass();
            if (!set.isEmpty()) {
                zz1 zz1Var = (zz1) p1Var.g;
                do {
                    value = zz1Var.getValue();
                    int[] iArr2 = (int[]) value;
                    int length = iArr2.length;
                    iArr = new int[length];
                    for (int i3 = 0; i3 < length; i3++) {
                        iArr[i3] = set.contains(Integer.valueOf(i3)) ? iArr2[i3] + 1 : iArr2[i3];
                    }
                    l50 l50Var = wa2.g;
                    if (value == null) {
                        value = l50Var;
                    }
                } while (!zz1Var.h(value, iArr));
            }
            this.d.k(set);
        }
        keVar.E();
        return set;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x007b  */
    /* JADX WARN: Code duplicated, block: B:23:0x0081  */
    /* JADX WARN: Code duplicated, block: B:24:0x0084  */
    /* JADX WARN: Code duplicated, block: B:29:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0066, code lost:
    
        if (defpackage.oa1.c(r13, r15, r0) == r4) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00e1, code lost:
    
        if (r15 == r4) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00e3, code lost:
    
        r13 = r13;
        return r4;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x00e1 -> B:28:0x00e4). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(defpackage.e92 r13, int r14, defpackage.hv r15) {
        /*
            Method dump skipped, instruction units count: 233
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oa2.c(e92, int, hv):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:16:0x004c  */
    /* JADX WARN: Code duplicated, block: B:18:0x0080 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x007e -> B:19:0x0081). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object d(defpackage.e92 r8, int r9, defpackage.hv r10) {
        /*
            r7 = this;
            boolean r0 = r10 instanceof defpackage.la2
            if (r0 == 0) goto L13
            r0 = r10
            la2 r0 = (defpackage.la2) r0
            int r1 = r0.p
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.p = r1
            goto L18
        L13:
            la2 r0 = new la2
            r0.<init>(r7, r10)
        L18:
            java.lang.Object r10 = r0.n
            int r1 = r0.p
            r2 = 1
            if (r1 == 0) goto L38
            if (r1 != r2) goto L31
            int r7 = r0.m
            int r8 = r0.l
            java.lang.String[] r9 = r0.k
            java.lang.String r1 = r0.j
            sh1 r3 = r0.i
            defpackage.oa1.s(r10)
            r10 = r9
            r9 = r3
            goto L81
        L31:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.dk.t(r7)
            r7 = 0
            return r7
        L38:
            defpackage.oa1.s(r10)
            java.lang.String[] r7 = r7.f
            r7 = r7[r9]
            java.lang.String[] r9 = defpackage.oa2.k
            r10 = 0
            r1 = 3
            r6 = r1
            r1 = r7
            r7 = r6
            r6 = r9
            r9 = r8
            r8 = r10
            r10 = r6
        L4a:
            if (r8 >= r7) goto L83
            r3 = r10[r8]
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "room_table_modification_trigger_"
            r4.<init>(r5)
            r4.append(r1)
            r5 = 95
            r4.append(r5)
            r4.append(r3)
            java.lang.String r3 = r4.toString()
            java.lang.String r4 = "DROP TRIGGER IF EXISTS `"
            r5 = 96
            java.lang.String r3 = defpackage.hz1.l(r4, r3, r5)
            r0.i = r9
            r0.j = r1
            r0.k = r10
            r0.l = r8
            r0.m = r7
            r0.p = r2
            java.lang.Object r3 = defpackage.oa1.c(r9, r3, r0)
            sw r4 = defpackage.sw.f
            if (r3 != r4) goto L81
            return r4
        L81:
            int r8 = r8 + r2
            goto L4a
        L83:
            nc2 r7 = defpackage.nc2.a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oa2.d(e92, int, hv):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(hv hvVar) throws Throwable {
        ma2 ma2Var;
        ke keVar;
        if (hvVar instanceof ma2) {
            ma2Var = (ma2) hvVar;
            int i = ma2Var.l;
            if ((i & Integer.MIN_VALUE) != 0) {
                ma2Var.l = i - Integer.MIN_VALUE;
            } else {
                ma2Var = new ma2(this, hvVar);
            }
        } else {
            ma2Var = new ma2(this, hvVar);
        }
        Object obj = ma2Var.j;
        int i2 = ma2Var.l;
        if (i2 == 0) {
            oa1.s(obj);
            BaseDatos_Impl baseDatos_Impl = this.a;
            ke keVar2 = baseDatos_Impl.g;
            if (keVar2.b()) {
                try {
                    my1 my1Var = new my1(this, null);
                    ma2Var.i = keVar2;
                    ma2Var.l = 1;
                    Object objJ = baseDatos_Impl.j(false, my1Var, ma2Var);
                    sw swVar = sw.f;
                    if (objJ == swVar) {
                        return swVar;
                    }
                    keVar = keVar2;
                    keVar.E();
                } catch (Throwable th) {
                    th = th;
                    keVar = keVar2;
                    keVar.E();
                    throw th;
                }
            }
        } else {
            if (i2 != 1) {
                dk.t("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            keVar = ma2Var.i;
            try {
                oa1.s(obj);
                keVar.E();
            } catch (Throwable th2) {
                th = th2;
                keVar.E();
                throw th;
            }
        }
        return nc2.a;
    }
}
