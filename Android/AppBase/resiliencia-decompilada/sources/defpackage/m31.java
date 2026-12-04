package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class m31 extends m22 implements od0 {
    public final /* synthetic */ byte j;
    public q31 k;
    public Object l;
    public byte m;
    public /* synthetic */ Object n;
    public final /* synthetic */ kd0 o;
    public Object p;
    public final /* synthetic */ Object q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m31(Object obj, kd0 kd0Var, gv gvVar, byte b) {
        super(2, gvVar);
        this.j = b;
        this.q = obj;
        this.o = kd0Var;
    }

    @Override // defpackage.od0
    public final Object g(Object obj, Object obj2) {
        byte b = this.j;
        nc2 nc2Var = nc2.a;
        rw rwVar = (rw) obj;
        gv gvVar = (gv) obj2;
        switch (b) {
            case 0:
                break;
        }
        return ((m31) p(gvVar, rwVar)).s(nc2Var);
    }

    @Override // defpackage.vg
    public final gv p(gv gvVar, Object obj) {
        byte b = this.j;
        kd0 kd0Var = this.o;
        Object obj2 = this.q;
        switch (b) {
            case 0:
                m31 m31Var = new m31((o31) obj2, kd0Var, gvVar, (byte) 0);
                m31Var.n = obj;
                return m31Var;
            default:
                m31 m31Var2 = new m31((p31) obj2, kd0Var, gvVar, (byte) 1);
                m31Var2.n = obj;
                return m31Var2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, kd0, q31] */
    /* JADX WARN: Type inference failed for: r1v1, types: [kd0] */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v8, types: [kd0] */
    @Override // defpackage.vg
    public final Object s(Object obj) {
        k31 k31Var;
        q31 q31Var;
        ?? r1;
        Throwable th;
        k31 k31Var2;
        o31 o31Var;
        q31 q31Var2;
        AtomicReference atomicReference;
        AtomicReference atomicReference2;
        q31 q31Var3;
        l31 l31Var;
        ?? r2;
        Throwable th2;
        l31 l31Var2;
        q31 q31Var4;
        AtomicReference atomicReference3;
        AtomicReference atomicReference4;
        byte b = this.j;
        ?? r3 = this.o;
        sw swVar = sw.f;
        Object obj2 = this.q;
        switch (b) {
            case 0:
                o31 o31Var2 = (o31) obj2;
                byte b2 = this.m;
                try {
                    try {
                        if (b2 == 0) {
                            oa1.s(obj);
                            gw gwVarU = ((rw) this.n).k().u(o3.V);
                            gwVarU.getClass();
                            k31Var = new k31(i31.f, (mn0) gwVarU);
                            o31Var2.a(k31Var);
                            q31Var = o31Var2.b;
                            this.n = k31Var;
                            this.k = q31Var;
                            this.l = r3;
                            this.p = o31Var2;
                            this.m = (byte) 1;
                            if (q31Var.d(this) == swVar) {
                                r1 = r3;
                                return swVar;
                            }
                        } else {
                            if (b2 != 1) {
                                if (b2 != 2) {
                                    dk.t("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                o31Var = (o31) this.l;
                                q31Var2 = this.k;
                                k31Var2 = (k31) this.n;
                                try {
                                    oa1.s(obj);
                                    atomicReference2 = o31Var.a;
                                    while (!atomicReference2.compareAndSet(k31Var2, null) && atomicReference2.get() == k31Var2) {
                                    }
                                    q31Var2.b(null);
                                    return obj;
                                } catch (Throwable th3) {
                                    th = th3;
                                    atomicReference = o31Var.a;
                                    while (!atomicReference.compareAndSet(k31Var2, null)) {
                                    }
                                    throw th;
                                }
                            }
                            o31Var2 = (o31) this.p;
                            kd0 kd0Var = (kd0) this.l;
                            q31 q31Var5 = this.k;
                            k31 k31Var3 = (k31) this.n;
                            oa1.s(obj);
                            q31Var = q31Var5;
                            k31Var = k31Var3;
                            r1 = kd0Var;
                        }
                        r1 = r3;
                        this.n = k31Var;
                        this.k = q31Var;
                        this.l = o31Var2;
                        this.p = null;
                        this.m = (byte) 2;
                        Object objK = r1.k(this);
                        if (objK == swVar) {
                            return swVar;
                        }
                        q31Var2 = q31Var;
                        obj = objK;
                        k31Var2 = k31Var;
                        o31Var = o31Var2;
                        atomicReference2 = o31Var.a;
                        while (!atomicReference2.compareAndSet(k31Var2, null)) {
                        }
                        q31Var2.b(null);
                        return obj;
                    } catch (Throwable th4) {
                        th = th4;
                        k31Var2 = k31Var;
                        o31Var = o31Var2;
                        atomicReference = o31Var.a;
                        while (!atomicReference.compareAndSet(k31Var2, null) && atomicReference.get() == k31Var2) {
                        }
                        throw th;
                    }
                } catch (Throwable th5) {
                    r3.b(null);
                    throw th5;
                }
            default:
                p31 p31Var = (p31) obj2;
                byte b3 = this.m;
                try {
                    try {
                        if (b3 == 0) {
                            oa1.s(obj);
                            gw gwVarU2 = ((rw) this.n).k().u(o3.V);
                            gwVarU2.getClass();
                            l31 l31Var3 = new l31((mn0) gwVarU2);
                            AtomicReference atomicReference5 = p31Var.a;
                            while (true) {
                                l31 l31Var4 = (l31) atomicReference5.get();
                                if (l31Var4 != null) {
                                    j31 j31Var = j31.f;
                                    if (j31Var.compareTo(j31Var) < 0) {
                                        throw new CancellationException("Current mutation had a higher priority");
                                    }
                                }
                                while (true) {
                                    if (atomicReference5.compareAndSet(l31Var4, l31Var3)) {
                                        if (l31Var4 != null) {
                                            l31Var4.a.d(new jn("Mutation interrupted", (byte) 1));
                                        }
                                        q31Var3 = p31Var.b;
                                        this.n = l31Var3;
                                        this.k = q31Var3;
                                        this.l = r3;
                                        this.p = p31Var;
                                        this.m = (byte) 1;
                                        if (q31Var3.d(this) == swVar) {
                                            return swVar;
                                        }
                                        l31Var = l31Var3;
                                        r2 = r3;
                                    } else if (atomicReference5.get() != l31Var4) {
                                    }
                                }
                            }
                        } else {
                            if (b3 != 1) {
                                if (b3 != 2) {
                                    dk.t("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                p31Var = (p31) this.l;
                                q31Var4 = this.k;
                                l31Var2 = (l31) this.n;
                                try {
                                    oa1.s(obj);
                                    atomicReference4 = p31Var.a;
                                    while (!atomicReference4.compareAndSet(l31Var2, null) && atomicReference4.get() == l31Var2) {
                                    }
                                    q31Var4.b(null);
                                    return obj;
                                } catch (Throwable th6) {
                                    th2 = th6;
                                    atomicReference3 = p31Var.a;
                                    while (!atomicReference3.compareAndSet(l31Var2, null) && atomicReference3.get() == l31Var2) {
                                    }
                                    throw th2;
                                }
                            }
                            p31Var = (p31) this.p;
                            kd0 kd0Var2 = (kd0) this.l;
                            q31 q31Var6 = this.k;
                            l31Var = (l31) this.n;
                            oa1.s(obj);
                            q31Var3 = q31Var6;
                            r2 = kd0Var2;
                        }
                        this.n = l31Var;
                        this.k = q31Var3;
                        this.l = p31Var;
                        this.p = null;
                        this.m = (byte) 2;
                        Object objK2 = r2.k(this);
                        if (objK2 == swVar) {
                            return swVar;
                        }
                        q31Var4 = q31Var3;
                        obj = objK2;
                        l31Var2 = l31Var;
                        atomicReference4 = p31Var.a;
                        while (!atomicReference4.compareAndSet(l31Var2, null)) {
                        }
                        q31Var4.b(null);
                        return obj;
                    } catch (Throwable th7) {
                        th2 = th7;
                        l31Var2 = l31Var;
                        atomicReference3 = p31Var.a;
                        while (!atomicReference3.compareAndSet(l31Var2, null)) {
                        }
                        throw th2;
                    }
                } catch (Throwable th8) {
                    r3.b(null);
                    throw th8;
                }
        }
    }
}
