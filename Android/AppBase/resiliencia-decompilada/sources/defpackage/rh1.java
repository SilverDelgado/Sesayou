package defpackage;

import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class rh1 {
    public final int a;
    public final zc0 b;
    public final ReentrantLock c = new ReentrantLock();
    public int d;
    public boolean e;
    public final st[] f;
    public final iv1 g;
    public final ze h;

    public rh1(int i, zc0 zc0Var) {
        this.a = i;
        this.b = zc0Var;
        this.f = new st[i];
        int i2 = jv1.a;
        this.g = new iv1(i);
        this.h = new ze(i);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object a(hv hvVar) {
        ph1 ph1Var;
        int andDecrement;
        iv1 iv1Var = this.g;
        int i = iv1Var.f;
        ze zeVar = this.h;
        if (hvVar instanceof ph1) {
            ph1Var = (ph1) hvVar;
            int i2 = ph1Var.k;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                ph1Var.k = i2 - Integer.MIN_VALUE;
            } else {
                ph1Var = new ph1(this, hvVar);
            }
        } else {
            ph1Var = new ph1(this, hvVar);
        }
        Object obj = ph1Var.i;
        int i3 = ph1Var.k;
        if (i3 == 0) {
            oa1.s(obj);
            ph1Var.k = 1;
            do {
                andDecrement = hv1.j.getAndDecrement(iv1Var);
            } while (andDecrement > i);
            Object obj2 = nc2.a;
            sw swVar = sw.f;
            if (andDecrement <= 0) {
                zl zlVarS = sm.s(p5.E(ph1Var));
                try {
                    if (!iv1Var.a(zlVarS)) {
                        while (true) {
                            int andDecrement2 = hv1.j.getAndDecrement(iv1Var);
                            if (andDecrement2 <= i) {
                                if (andDecrement2 > 0) {
                                    zlVarS.i(obj2, iv1Var.g);
                                    break;
                                }
                                if (iv1Var.a(zlVarS)) {
                                    break;
                                }
                            }
                        }
                    }
                    Object objU = zlVarS.u();
                    if (objU != swVar) {
                        objU = obj2;
                    }
                    if (objU == swVar) {
                        obj2 = objU;
                    }
                } catch (Throwable th) {
                    zlVarS.C();
                    throw th;
                }
            }
            if (obj2 == swVar) {
                return swVar;
            }
        } else {
            if (i3 != 1) {
                dk.t("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            oa1.s(obj);
        }
        try {
            ReentrantLock reentrantLock = this.c;
            reentrantLock.lock();
            try {
                if (this.e) {
                    rc1.o("Connection pool is closed", 21);
                    throw null;
                }
                if (zeVar.isEmpty() && this.d < this.a) {
                    st stVar = new st((kp1) this.b.a());
                    st[] stVarArr = this.f;
                    int i4 = this.d;
                    this.d = i4 + 1;
                    stVarArr[i4] = stVar;
                    zeVar.addLast(stVar);
                }
                st stVar2 = (st) zeVar.removeLast();
                reentrantLock.unlock();
                return stVar2;
            } catch (Throwable th2) {
                reentrantLock.unlock();
                throw th2;
            }
        } catch (Throwable th3) {
            iv1Var.c();
            throw th3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0053 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:24:0x0054  */
    /* JADX WARN: Code duplicated, block: B:31:0x0069 A[Catch: all -> 0x006d, TryCatch #2 {all -> 0x006d, blocks: (B:29:0x0065, B:31:0x0069, B:35:0x0071, B:39:0x0078), top: B:48:0x0065 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x006f  */
    /* JADX WARN: Code duplicated, block: B:35:0x0071 A[Catch: all -> 0x006d, TryCatch #2 {all -> 0x006d, blocks: (B:29:0x0065, B:31:0x0069, B:35:0x0071, B:39:0x0078), top: B:48:0x0065 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x0075 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:39:0x0078 A[Catch: all -> 0x006d, TRY_LEAVE, TryCatch #2 {all -> 0x006d, blocks: (B:29:0x0065, B:31:0x0069, B:35:0x0071, B:39:0x0078), top: B:48:0x0065 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0054 -> B:25:0x0056). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:24:0x0054
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object b(long r7, defpackage.jt r9, defpackage.hv r10) {
        /*
            r6 = this;
            boolean r0 = r10 instanceof defpackage.qh1
            if (r0 == 0) goto L13
            r0 = r10
            qh1 r0 = (defpackage.qh1) r0
            int r1 = r0.n
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.n = r1
            goto L18
        L13:
            qh1 r0 = new qh1
            r0.<init>(r6, r10)
        L18:
            java.lang.Object r10 = r0.l
            int r1 = r0.n
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L34
            if (r1 != r2) goto L2e
            long r7 = r0.i
            yl1 r9 = r0.k
            zc0 r1 = r0.j
            defpackage.oa1.s(r10)     // Catch: java.lang.Throwable -> L2c
            goto L56
        L2c:
            r10 = move-exception
            goto L60
        L2e:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.dk.t(r6)
            return r3
        L34:
            defpackage.oa1.s(r10)
        L37:
            yl1 r10 = new yl1
            r10.<init>()
            k r1 = new k     // Catch: java.lang.Throwable -> L5b
            r4 = 8
            r1.<init>(r10, r6, r3, r4)     // Catch: java.lang.Throwable -> L5b
            r0.j = r9     // Catch: java.lang.Throwable -> L5b
            r0.k = r10     // Catch: java.lang.Throwable -> L5b
            r0.i = r7     // Catch: java.lang.Throwable -> L5b
            r0.n = r2     // Catch: java.lang.Throwable -> L5b
            java.lang.Object r1 = defpackage.rc1.u(r7, r1, r0)     // Catch: java.lang.Throwable -> L5b
            sw r4 = defpackage.sw.f
            if (r1 != r4) goto L54
            return r4
        L54:
            r1 = r9
            r9 = r10
        L56:
            r10 = r9
            r9 = r1
            r1 = r0
            r0 = r3
            goto L65
        L5b:
            r1 = move-exception
            r5 = r1
            r1 = r9
            r9 = r10
            r10 = r5
        L60:
            r5 = r10
            r10 = r9
            r9 = r1
            r1 = r0
            r0 = r5
        L65:
            boolean r4 = r0 instanceof defpackage.f82     // Catch: java.lang.Throwable -> L6d
            if (r4 == 0) goto L6f
            r9.a()     // Catch: java.lang.Throwable -> L6d
            goto L76
        L6d:
            r7 = move-exception
            goto L79
        L6f:
            if (r0 != 0) goto L78
            java.lang.Object r10 = r10.f     // Catch: java.lang.Throwable -> L6d
            if (r10 == 0) goto L76
            return r10
        L76:
            r0 = r1
            goto L37
        L78:
            throw r0     // Catch: java.lang.Throwable -> L6d
        L79:
            java.lang.Object r8 = r10.f
            st r8 = (defpackage.st) r8
            if (r8 == 0) goto L82
            r6.e(r8)
        L82:
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rh1.b(long, jt, hv):java.lang.Object");
    }

    public final void c() {
        ReentrantLock reentrantLock = this.c;
        reentrantLock.lock();
        try {
            this.e = true;
            for (st stVar : this.f) {
                if (stVar != null) {
                    stVar.close();
                }
            }
            reentrantLock.unlock();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final void d(StringBuilder sb) {
        ze zeVar = this.h;
        ReentrantLock reentrantLock = this.c;
        reentrantLock.lock();
        try {
            sv0 sv0VarQ = d91.q();
            int i = zeVar.h;
            for (int i2 = 0; i2 < i; i2++) {
                sv0VarQ.add(zeVar.get(i2));
            }
            sv0 sv0VarM = d91.m(sv0VarQ);
            sb.append('\t' + toString() + " (");
            sb.append("capacity=" + this.a + ", ");
            sb.append("permits=" + Math.max(lf.a.getIntVolatile(this.g, hv1.k), 0) + ", ");
            sb.append("queue=(size=" + sv0VarM.a() + ")[" + oo.l0(sv0VarM, null, null, null, null, 63) + ']');
            sb.append(")");
            sb.append('\n');
            st[] stVarArr = this.f;
            int length = stVarArr.length;
            int i3 = 0;
            for (int i4 = 0; i4 < length; i4++) {
                st stVar = stVarArr[i4];
                i3++;
                StringBuilder sb2 = new StringBuilder();
                sb2.append("\t\t[");
                sb2.append(i3);
                sb2.append("] - ");
                sb2.append(stVar != null ? stVar.f.toString() : null);
                sb.append(sb2.toString());
                sb.append('\n');
                if (stVar != null) {
                    stVar.k(sb);
                }
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void e(st stVar) {
        ReentrantLock reentrantLock = this.c;
        reentrantLock.lock();
        try {
            this.h.addLast(stVar);
            reentrantLock.unlock();
            this.g.c();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }
}
