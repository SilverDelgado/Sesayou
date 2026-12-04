package defpackage;

import android.os.Trace;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class qi1 implements ps0 {
    public final int f;
    public final ke g;
    public final kd0 h;
    public du i;
    public h12 j;
    public qr0 k;
    public boolean l;
    public boolean m;
    public boolean n;
    public Object o;
    public boolean p;
    public pi1 q;
    public boolean r;
    public long s;
    public long t;
    public long u;
    public boolean v;
    public final /* synthetic */ gq0 w;

    public qi1(gq0 gq0Var, int i, ke keVar, q2 q2Var) {
        this.w = gq0Var;
        this.f = i;
        this.g = keVar;
        this.h = q2Var;
        int i2 = u01.b;
        this.u = System.nanoTime() - u01.a;
    }

    @Override // defpackage.ps0
    public final void a() {
        this.r = true;
    }

    public final void b() {
        qr0 qr0Var = this.k;
        if (qr0Var != null) {
            switch (qr0Var.a) {
                case 0:
                    break;
                default:
                    jr0 jr0VarB = qr0Var.b();
                    if ((jr0VarB != null ? jr0VarB.f : null) != null) {
                        qr0Var.b.g(qr0Var.c);
                    }
                    break;
            }
        }
        this.k = null;
        h12 h12Var = this.j;
        if (h12Var != null) {
            h12Var.a();
        }
        this.j = null;
        this.q = null;
    }

    public final boolean c(t8 t8Var) {
        boolean zD;
        if (!this.w.a) {
            return false;
        }
        if (this.r) {
            Trace.beginSection("compose:lazy:prefetch:execute:urgent");
            try {
                zD = d(t8Var);
                Trace.endSection();
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        } else {
            zD = d(t8Var);
        }
        yi.S("compose:lazy:prefetch:execute:item", -1L);
        return zD;
    }

    @Override // defpackage.ps0
    public final void cancel() {
        if (this.m) {
            return;
        }
        this.m = true;
        b();
    }

    /* JADX WARN: Failed to calculate best type for var: r15v3 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r15v3 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 6 more
     */
    /* JADX WARN: Failed to calculate best type for var: r15v3 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r15v3 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r15v4 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r15v4 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r15v3 ??, new type: char
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
        	... 5 more
        */
    public final boolean d(defpackage.t8 r26) {
        /*
            Method dump skipped, instruction units count: 862
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qi1.d(t8):boolean");
    }

    public final boolean e() {
        qr0 qr0Var;
        return this.n || ((qr0Var = this.k) != null && qr0Var.c());
    }

    public final void f(Object obj, Object obj2, final hg hgVar) {
        qr0 qr0Var;
        qr0 qr0Var2 = this.k;
        byte b = 0;
        if (qr0Var2 == null) {
            gq0 gq0Var = this.w;
            od0 od0VarA = ((gs0) gq0Var.b).a(this.f, obj, obj2);
            rr0 rr0VarA = ((j12) gq0Var.c).a();
            if (rr0VarA.f.H()) {
                rr0VarA.k(obj, od0VarA, true);
                qr0Var = new qr0(rr0VarA, obj, (byte) 1);
            } else {
                qr0Var = new qr0(rr0VarA, obj, b);
            }
            qr0Var2 = qr0Var;
            this.k = qr0Var2;
            this.o = obj;
        }
        this.v = false;
        while (!qr0Var2.c() && !this.v) {
            yw1 yw1Var = new yw1() { // from class: oi1
                @Override // defpackage.yw1
                public final boolean a() {
                    qi1 qi1Var = this.f;
                    boolean z = qi1Var.v;
                    if (z) {
                        return z;
                    }
                    qi1Var.h();
                    long j = qi1Var.t;
                    hg hgVar2 = hgVar;
                    long jA = hg.a(j, hgVar2.a);
                    hgVar2.a = jA;
                    boolean z2 = !qi1Var.g(qi1Var.s, jA + hgVar2.b);
                    qi1Var.v = z2;
                    return z2;
                }
            };
            switch (qr0Var2.a) {
                case 0:
                    break;
                default:
                    jr0 jr0VarB = qr0Var2.b();
                    se1 se1Var = jr0VarB != null ? jr0VarB.f : null;
                    if (se1Var == null || se1Var.c()) {
                        break;
                    } else {
                        ux1 ux1VarJ = ib1.j();
                        kd0 kd0VarE = ux1VarJ != null ? ux1VarJ.e() : null;
                        ux1 ux1VarL = ib1.l(ux1VarJ);
                        try {
                            se1Var.e(yw1Var);
                            ib1.s(ux1VarJ, ux1VarL, kd0VarE);
                            break;
                        } catch (Throwable th) {
                            try {
                                jr0VarB.getClass();
                                throw th;
                            } catch (Throwable th2) {
                                ib1.s(ux1VarJ, ux1VarL, kd0VarE);
                                throw th2;
                            }
                        }
                    }
                    break;
            }
        }
        h();
        boolean z = this.v;
        long j = this.t;
        if (z) {
            hgVar.b = hg.a(j, hgVar.b);
        } else {
            hgVar.a = hg.a(j, hgVar.a);
        }
    }

    public final boolean g(long j, long j2) {
        if (this.r) {
            j2 = 0;
        }
        return j > j2;
    }

    public final void h() {
        long j;
        int i = u01.b;
        long jNanoTime = System.nanoTime() - u01.a;
        long j2 = this.u;
        long jV = 0;
        if (((j2 - 1) | 1) == Long.MAX_VALUE) {
            if (jNanoTime == j2) {
                wg wgVar = f40.g;
            } else {
                jV = f40.g(j2 < 0 ? f40.i : f40.h);
            }
        } else if ((1 | (jNanoTime - 1)) == Long.MAX_VALUE) {
            jV = jNanoTime < 0 ? f40.i : f40.h;
        } else {
            long j3 = jNanoTime - j2;
            long j4 = (j3 ^ jNanoTime) & (~(j3 ^ j2));
            j40 j40Var = j40.NANOSECONDS;
            if (j4 < 0) {
                j40 j40Var2 = j40.MILLISECONDS;
                if (j40Var.compareTo(j40Var2) < 0) {
                    long j5 = (jNanoTime / 1000000) - (j2 / 1000000);
                    long j6 = (jNanoTime % 1000000) - (j2 % 1000000);
                    wg wgVar2 = f40.g;
                    jV = f40.e(to1.V(j5, j40Var2), to1.V(j6, j40Var));
                } else {
                    jV = f40.g(j3 < 0 ? f40.i : f40.h);
                }
            } else {
                jV = to1.V(j3, j40Var);
            }
        }
        long j7 = jV >> 1;
        wg wgVar3 = f40.g;
        if ((1 & ((int) jV)) == 0) {
            j = j7;
        } else if (j7 > 9223372036854L) {
            j = Long.MAX_VALUE;
        } else {
            j = j7 < -9223372036854L ? Long.MIN_VALUE : j7 * 1000000;
        }
        this.t = j;
        long j8 = this.s - j;
        this.s = j8;
        this.u = jNanoTime;
        yi.S("compose:lazy:prefetch:available_time_nanos", j8);
    }

    public final String toString() {
        return "HandleAndRequestImpl { index = " + this.f + ", constraints = " + this.i + ", isComposed = " + e() + ", isMeasured = " + this.l + ", isCanceled = " + this.m + " }";
    }
}
