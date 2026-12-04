package defpackage;

import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class tw0 {
    public static final /* synthetic */ long f;
    public static final /* synthetic */ long g;
    public static final /* synthetic */ long h;
    private volatile /* synthetic */ Object _next$volatile = this;
    private volatile /* synthetic */ Object _prev$volatile = this;
    private volatile /* synthetic */ Object _removedRef$volatile;

    static {
        Unsafe unsafe = lf.a;
        f = unsafe.objectFieldOffset(tw0.class.getDeclaredField("_next$volatile"));
        g = unsafe.objectFieldOffset(tw0.class.getDeclaredField("_prev$volatile"));
        h = unsafe.objectFieldOffset(tw0.class.getDeclaredField("_removedRef$volatile"));
    }

    public final boolean e(tw0 tw0Var, int i) {
        tw0 tw0Var2;
        tw0 tw0Var3;
        while (true) {
            tw0 tw0VarJ = this.j();
            if (tw0VarJ instanceof tv0) {
                return (((tv0) tw0VarJ).i & i) == 0 && tw0VarJ.e(tw0Var, i);
            }
            Unsafe unsafe = lf.a;
            unsafe.putObjectVolatile(tw0Var, g, tw0VarJ);
            long j = f;
            unsafe.putObjectVolatile(tw0Var, j, this);
            while (true) {
                Unsafe unsafe2 = lf.a;
                tw0Var2 = this;
                tw0Var3 = tw0Var;
                if (unsafe2.compareAndSwapObject(tw0VarJ, f, tw0Var2, tw0Var3)) {
                    tw0Var3.g(tw0Var2);
                    return true;
                }
                if (unsafe2.getObjectVolatile(tw0VarJ, j) != tw0Var2) {
                    break;
                }
                this = tw0Var2;
                tw0Var = tw0Var3;
            }
            this = tw0Var2;
            tw0Var = tw0Var3;
        }
    }

    public final tw0 f() {
        while (true) {
            Unsafe unsafe = lf.a;
            long j = g;
            tw0 tw0Var = (tw0) unsafe.getObjectVolatile(this, j);
            tw0 tw0Var2 = null;
            tw0 tw0Var3 = tw0Var;
            while (true) {
                if (tw0Var3 == null) {
                    h81.m();
                    return null;
                }
                Unsafe unsafe2 = lf.a;
                long j2 = f;
                Object objectVolatile = unsafe2.getObjectVolatile(tw0Var3, j2);
                if (objectVolatile == this) {
                    if (tw0Var != tw0Var3) {
                        while (true) {
                            Unsafe unsafe3 = lf.a;
                            tw0 tw0Var4 = this;
                            boolean zCompareAndSwapObject = unsafe3.compareAndSwapObject(tw0Var4, g, tw0Var, tw0Var3);
                            tw0 tw0Var5 = tw0Var;
                            this = tw0Var4;
                            if (!zCompareAndSwapObject) {
                                if (unsafe3.getObjectVolatile(this, j) != tw0Var5) {
                                    break;
                                }
                                this = this;
                                tw0Var = tw0Var5;
                            }
                        }
                    }
                    return tw0Var3;
                }
                tw0Var = tw0Var;
                this = this;
                if (this.k()) {
                    return null;
                }
                if (!(objectVolatile instanceof nm1)) {
                    objectVolatile.getClass();
                    tw0Var2 = tw0Var3;
                    tw0Var3 = (tw0) objectVolatile;
                } else if (tw0Var2 != null) {
                    tw0 tw0Var6 = ((nm1) objectVolatile).a;
                    while (true) {
                        tw0 tw0Var7 = tw0Var3;
                        Unsafe unsafe4 = lf.a;
                        boolean zCompareAndSwapObject2 = unsafe4.compareAndSwapObject(tw0Var2, f, tw0Var7, tw0Var6);
                        tw0Var3 = tw0Var7;
                        if (zCompareAndSwapObject2) {
                            tw0Var3 = tw0Var2;
                            tw0Var2 = null;
                            break;
                        }
                        if (unsafe4.getObjectVolatile(tw0Var2, j2) != tw0Var3) {
                            break;
                        }
                    }
                } else {
                    if (tw0Var3 == null) {
                        h81.m();
                        return null;
                    }
                    tw0Var3 = (tw0) unsafe2.getObjectVolatile(tw0Var3, j);
                }
            }
            this = this;
        }
    }

    public final void g(tw0 tw0Var) {
        tw0 tw0Var2;
        while (true) {
            Unsafe unsafe = lf.a;
            long j = g;
            tw0 tw0Var3 = (tw0) unsafe.getObjectVolatile(tw0Var, j);
            if (this.h() != tw0Var) {
                return;
            }
            while (true) {
                Unsafe unsafe2 = lf.a;
                tw0Var2 = this;
                tw0 tw0Var4 = tw0Var;
                if (unsafe2.compareAndSwapObject(tw0Var4, g, tw0Var3, tw0Var2)) {
                    if (tw0Var2.k()) {
                        tw0Var4.f();
                        return;
                    }
                    return;
                } else {
                    tw0Var = tw0Var4;
                    if (unsafe2.getObjectVolatile(tw0Var4, j) != tw0Var3) {
                        break;
                    } else {
                        this = tw0Var2;
                    }
                }
            }
            this = tw0Var2;
        }
    }

    public final Object h() {
        return lf.a.getObjectVolatile(this, f);
    }

    public final tw0 i() {
        Object objH = h();
        nm1 nm1Var = objH instanceof nm1 ? (nm1) objH : null;
        if (nm1Var != null) {
            return nm1Var.a;
        }
        objH.getClass();
        return (tw0) objH;
    }

    public final tw0 j() {
        tw0 tw0VarF = f();
        if (tw0VarF != null) {
            return tw0VarF;
        }
        Unsafe unsafe = lf.a;
        long j = g;
        Object objectVolatile = unsafe.getObjectVolatile(this, j);
        while (true) {
            tw0 tw0Var = (tw0) objectVolatile;
            if (!tw0Var.k()) {
                return tw0Var;
            }
            objectVolatile = lf.a.getObjectVolatile(tw0Var, j);
        }
    }

    public boolean k() {
        return h() instanceof nm1;
    }

    public String toString() {
        return new ct0(this, tx.class, "classSimpleName", "getClassSimpleName(Ljava/lang/Object;)Ljava/lang/String;", 1, (byte) 1) + '@' + tx.a0(this);
    }
}
