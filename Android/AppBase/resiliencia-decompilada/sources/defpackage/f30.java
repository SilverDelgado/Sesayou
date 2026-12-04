package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class f30 {
    public static final float a = 0.125f / 18.0f;

    /* JADX WARN: Code duplicated, block: B:24:0x0069  */
    /* JADX WARN: Code duplicated, block: B:27:0x007b A[LOOP:0: B:23:0x0067->B:27:0x007b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:54:0x007f A[EDGE_INSN: B:54:0x007f->B:29:0x007f BREAK  A[LOOP:0: B:23:0x0067->B:27:0x007b], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x005a -> B:22:0x005d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object a(defpackage.s22 r12, long r13, defpackage.hv r15) {
        /*
            boolean r0 = r15 instanceof defpackage.z20
            if (r0 == 0) goto L13
            r0 = r15
            z20 r0 = (defpackage.z20) r0
            int r1 = r0.l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.l = r1
            goto L18
        L13:
            z20 r0 = new z20
            r0.<init>(r15)
        L18:
            java.lang.Object r15 = r0.k
            int r1 = r0.l
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L33
            if (r1 != r2) goto L2d
            xl1 r12 = r0.j
            s22 r13 = r0.i
            defpackage.oa1.s(r15)
            r11 = r13
            r13 = r12
            r12 = r11
            goto L5d
        L2d:
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.dk.t(r12)
            return r3
        L33:
            defpackage.oa1.s(r15)
            t22 r15 = r12.j
            xg1 r15 = r15.x
            boolean r15 = e(r15, r13)
            if (r15 == 0) goto L42
            goto Lc2
        L42:
            xl1 r15 = new xl1
            r15.<init>()
            r15.f = r13
        L49:
            r0.i = r12
            r0.j = r15
            r0.l = r2
            yg1 r13 = defpackage.yg1.g
            java.lang.Object r13 = r12.a(r13, r0)
            sw r14 = defpackage.sw.f
            if (r13 != r14) goto L5a
            return r14
        L5a:
            r11 = r15
            r15 = r13
            r13 = r11
        L5d:
            xg1 r15 = (defpackage.xg1) r15
            java.util.List r14 = r15.a
            int r1 = r14.size()
            r4 = 0
            r5 = r4
        L67:
            if (r5 >= r1) goto L7e
            java.lang.Object r6 = r14.get(r5)
            r7 = r6
            eh1 r7 = (defpackage.eh1) r7
            long r7 = r7.a
            long r9 = r13.f
            boolean r7 = defpackage.ab1.h(r7, r9)
            if (r7 == 0) goto L7b
            goto L7f
        L7b:
            int r5 = r5 + 1
            goto L67
        L7e:
            r6 = r3
        L7f:
            eh1 r6 = (defpackage.eh1) r6
            if (r6 != 0) goto L85
            r6 = r3
            goto Lb9
        L85:
            boolean r14 = defpackage.za1.j(r6)
            if (r14 == 0) goto Lad
            java.util.List r14 = r15.a
            int r15 = r14.size()
        L91:
            if (r4 >= r15) goto La2
            java.lang.Object r1 = r14.get(r4)
            r5 = r1
            eh1 r5 = (defpackage.eh1) r5
            boolean r5 = r5.d
            if (r5 == 0) goto L9f
            goto La3
        L9f:
            int r4 = r4 + 1
            goto L91
        La2:
            r1 = r3
        La3:
            eh1 r1 = (defpackage.eh1) r1
            if (r1 != 0) goto La8
            goto Lb9
        La8:
            long r14 = r1.a
            r13.f = r14
            goto Lc3
        Lad:
            long r14 = defpackage.za1.H(r6, r2)
            r4 = 0
            boolean r14 = defpackage.x71.b(r14, r4)
            if (r14 != 0) goto Lc3
        Lb9:
            if (r6 == 0) goto Lc2
            boolean r12 = r6.b()
            if (r12 != 0) goto Lc2
            return r6
        Lc2:
            return r3
        Lc3:
            r15 = r13
            goto L49
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f30.a(s22, long, hv):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v3, types: [yl1] */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6 */
    public static final Object b(s22 s22Var, long j, hv hvVar) {
        a30 a30Var;
        Object obj;
        eh1 eh1Var;
        ul1 ul1Var;
        if (hvVar instanceof a30) {
            a30Var = (a30) hvVar;
            int i = a30Var.m;
            if ((i & Integer.MIN_VALUE) != 0) {
                a30Var.m = i - Integer.MIN_VALUE;
            } else {
                a30Var = new a30(hvVar);
            }
        } else {
            a30Var = new a30(hvVar);
        }
        Object obj2 = a30Var.l;
        int i2 = a30Var.m;
        try {
            if (i2 == 0) {
                oa1.s(obj2);
                if (!e(s22Var.j.x, j)) {
                    List list = s22Var.j.x.a;
                    int size = list.size();
                    int i3 = 0;
                    while (true) {
                        if (i3 >= size) {
                            obj = null;
                            break;
                        }
                        obj = list.get(i3);
                        if (ab1.h(((eh1) obj).a, j)) {
                            break;
                        }
                        i3++;
                    }
                    eh1Var = (eh1) obj;
                    if (eh1Var != null) {
                        yl1 yl1Var = new yl1();
                        yl1 yl1Var2 = new yl1();
                        yl1Var2.f = eh1Var;
                        long jC = s22Var.e().c();
                        ul1 ul1Var2 = new ul1();
                        od0 b30Var = new b30(ul1Var2, yl1Var2, yl1Var, null);
                        a30Var.i = eh1Var;
                        a30Var.j = yl1Var;
                        a30Var.k = ul1Var2;
                        a30Var.m = 1;
                        Object objK = s22Var.k(jC, b30Var, a30Var);
                        Object obj3 = sw.f;
                        if (objK == obj3) {
                            return obj3;
                        }
                        ul1Var = ul1Var2;
                        j = yl1Var;
                    }
                }
                return null;
            }
            if (i2 != 1) {
                dk.t("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ul1Var = a30Var.k;
            yl1 yl1Var3 = a30Var.j;
            eh1Var = a30Var.i;
            oa1.s(obj2);
            j = yl1Var3;
            if (ul1Var.f) {
                eh1 eh1Var2 = (eh1) j.f;
                return eh1Var2 == null ? eh1Var : eh1Var2;
            }
            return null;
        } catch (zg1 unused) {
            eh1 eh1Var3 = (eh1) j.f;
            return eh1Var3 == null ? eh1Var : eh1Var3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:30:0x00c8 A[LOOP:0: B:26:0x00af->B:30:0x00c8, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:68:0x00d4 A[EDGE_INSN: B:68:0x00d4->B:32:0x00d4 BREAK  A[LOOP:0: B:26:0x00af->B:30:0x00c8], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:61:0x0160 -> B:62:0x0162). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object c(defpackage.s22 r20, long r21, defpackage.u7 r23, defpackage.vg r24) {
        /*
            Method dump skipped, instruction units count: 371
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f30.c(s22, long, u7, vg):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0043 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:22:0x004b  */
    /* JADX WARN: Code duplicated, block: B:24:0x0051  */
    /* JADX WARN: Code duplicated, block: B:26:0x0054  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0041 -> B:18:0x0044). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object d(defpackage.s22 r4, long r5, defpackage.kd0 r7, defpackage.hv r8) {
        /*
            boolean r0 = r8 instanceof defpackage.e30
            if (r0 == 0) goto L13
            r0 = r8
            e30 r0 = (defpackage.e30) r0
            int r1 = r0.l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.l = r1
            goto L18
        L13:
            e30 r0 = new e30
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.k
            int r1 = r0.l
            r2 = 1
            if (r1 == 0) goto L32
            if (r1 != r2) goto L2b
            kd0 r4 = r0.j
            s22 r5 = r0.i
            defpackage.oa1.s(r8)
            r7 = r4
            r4 = r5
            goto L44
        L2b:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.dk.t(r4)
            r4 = 0
            return r4
        L32:
            defpackage.oa1.s(r8)
        L35:
            r0.i = r4
            r0.j = r7
            r0.l = r2
            java.lang.Object r8 = a(r4, r5, r0)
            sw r5 = defpackage.sw.f
            if (r8 != r5) goto L44
            return r5
        L44:
            eh1 r8 = (defpackage.eh1) r8
            if (r8 != 0) goto L4b
            java.lang.Boolean r4 = java.lang.Boolean.FALSE
            return r4
        L4b:
            boolean r5 = defpackage.za1.j(r8)
            if (r5 == 0) goto L54
            java.lang.Boolean r4 = java.lang.Boolean.TRUE
            return r4
        L54:
            r7.k(r8)
            long r5 = r8.a
            goto L35
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f30.d(s22, long, kd0, hv):java.lang.Object");
    }

    public static final boolean e(xg1 xg1Var, long j) {
        Object obj;
        List list = xg1Var.a;
        int size = list.size();
        boolean z = false;
        int i = 0;
        while (true) {
            if (i >= size) {
                obj = null;
                break;
            }
            obj = list.get(i);
            if (ab1.h(((eh1) obj).a, j)) {
                break;
            }
            i++;
        }
        eh1 eh1Var = (eh1) obj;
        if (eh1Var != null && eh1Var.d) {
            z = true;
        }
        return true ^ z;
    }

    public static final float f(ye2 ye2Var, int i) {
        return i == 2 ? ye2Var.d() * a : ye2Var.d();
    }
}
