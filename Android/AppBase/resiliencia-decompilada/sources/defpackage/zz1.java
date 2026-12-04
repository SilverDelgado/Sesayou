package defpackage;

import java.util.concurrent.atomic.AtomicReference;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class zz1 extends r0 implements r80, xz1, b31 {
    public static final /* synthetic */ long k = lf.a.objectFieldOffset(zz1.class.getDeclaredField("_state$volatile"));
    private volatile /* synthetic */ Object _state$volatile;
    public int j;

    public zz1(Object obj) {
        this._state$volatile = obj;
    }

    @Override // defpackage.r0
    public final s0 b() {
        return new a02();
    }

    /* JADX WARN: Code duplicated, block: B:57:0x00e8 A[Catch: all -> 0x0038, TryCatch #0 {all -> 0x0038, blocks: (B:14:0x0034, B:32:0x007c, B:34:0x0086, B:37:0x008d, B:38:0x0091, B:40:0x0094, B:50:0x00b5, B:53:0x00c5, B:54:0x00e1, B:60:0x00f1, B:57:0x00e8, B:59:0x00ee, B:42:0x009a, B:46:0x00a1, B:65:0x00fb, B:66:0x0100, B:21:0x004b), top: B:69:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:74:0x00ee A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:? A[LOOP:0: B:54:0x00e1->B:75:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1, types: [s0] */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5, types: [a02] */
    /* JADX WARN: Type inference failed for: r1v6, types: [a02] */
    /* JADX WARN: Type inference failed for: r1v7, types: [a02] */
    /* JADX WARN: Type inference failed for: r1v9, types: [a02] */
    /* JADX WARN: Type inference failed for: r8v1, types: [r0] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:52:0x00c4 -> B:31:0x007a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.r80
    public final java.lang.Object c(defpackage.s80 r14, defpackage.gv r15) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 261
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zz1.c(s80, gv):java.lang.Object");
    }

    @Override // defpackage.r0
    public final s0[] d() {
        return new a02[2];
    }

    public final void g(Object obj) {
        if (obj == null) {
            obj = wa2.g;
        }
        h(null, obj);
    }

    @Override // defpackage.xz1
    public final Object getValue() {
        l50 l50Var = wa2.g;
        Object objectVolatile = lf.a.getObjectVolatile(this, k);
        if (objectVolatile == l50Var) {
            return null;
        }
        return objectVolatile;
    }

    public final boolean h(Object obj, Object obj2) {
        int i;
        s0[] s0VarArr;
        l50 l50Var;
        synchronized (this) {
            Unsafe unsafe = lf.a;
            long j = k;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (obj != null && !sm.d(objectVolatile, obj)) {
                return false;
            }
            if (sm.d(objectVolatile, obj2)) {
                return true;
            }
            unsafe.putObjectVolatile(this, j, obj2);
            int i2 = this.j;
            if ((i2 & 1) != 0) {
                this.j = i2 + 2;
                return true;
            }
            int i3 = i2 + 1;
            this.j = i3;
            s0[] s0VarArr2 = this.f;
            while (true) {
                a02[] a02VarArr = (a02[]) s0VarArr2;
                if (a02VarArr != null) {
                    for (a02 a02Var : a02VarArr) {
                        if (a02Var != null) {
                            AtomicReference atomicReference = a02Var.a;
                            while (true) {
                                Object obj3 = atomicReference.get();
                                if (obj3 == null || obj3 == (l50Var = vy0.s)) {
                                    break;
                                }
                                l50 l50Var2 = vy0.r;
                                if (obj3 != l50Var2) {
                                    do {
                                        if (atomicReference.compareAndSet(obj3, l50Var2)) {
                                            ((zl) obj3).h(nc2.a);
                                            break;
                                        }
                                    } while (atomicReference.get() == obj3);
                                } else {
                                    do {
                                        if (atomicReference.compareAndSet(obj3, l50Var)) {
                                            break;
                                        }
                                    } while (atomicReference.get() == obj3);
                                }
                            }
                        }
                    }
                }
                synchronized (this) {
                    i = this.j;
                    if (i == i3) {
                        this.j = i3 + 1;
                        return true;
                    }
                    s0VarArr = this.f;
                }
                s0VarArr2 = s0VarArr;
                i3 = i;
            }
        }
    }

    @Override // defpackage.s80
    public final Object n(Object obj, gv gvVar) {
        g(obj);
        return nc2.a;
    }
}
