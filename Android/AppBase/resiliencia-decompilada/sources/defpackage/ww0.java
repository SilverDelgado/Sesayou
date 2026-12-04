package defpackage;

import java.util.concurrent.atomic.AtomicReferenceArray;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class ww0 {
    public static final l50 e;
    public static final /* synthetic */ long f;
    public static final /* synthetic */ long g;
    private volatile /* synthetic */ Object _next$volatile;
    private volatile /* synthetic */ long _state$volatile;
    public final int a;
    public final boolean b;
    public final int c;
    public final /* synthetic */ AtomicReferenceArray d;

    static {
        Unsafe unsafe = lf.a;
        f = unsafe.objectFieldOffset(ww0.class.getDeclaredField("_next$volatile"));
        g = unsafe.objectFieldOffset(ww0.class.getDeclaredField("_state$volatile"));
        e = new l50("REMOVE_FROZEN", (byte) 1);
    }

    public ww0(int i, boolean z) {
        this.a = i;
        this.b = z;
        int i2 = i - 1;
        this.c = i2;
        this.d = new AtomicReferenceArray(i);
        if (i2 > 1073741823) {
            dk.t("Check failed.");
            throw null;
        }
        if ((i & i2) == 0) {
            return;
        }
        dk.t("Check failed.");
        throw null;
    }

    public final int a(Object obj) {
        ww0 ww0Var = this;
        while (true) {
            Unsafe unsafe = lf.a;
            long j = g;
            long longVolatile = unsafe.getLongVolatile(ww0Var, j);
            if ((3458764513820540928L & longVolatile) != 0) {
                return (2305843009213693952L & longVolatile) != 0 ? 2 : 1;
            }
            int i = (int) (1073741823 & longVolatile);
            int i2 = (int) ((1152921503533105152L & longVolatile) >> 30);
            int i3 = ww0Var.c;
            if (((i2 + 2) & i3) == (i & i3)) {
                return 1;
            }
            boolean z = ww0Var.b;
            AtomicReferenceArray atomicReferenceArray = ww0Var.d;
            if (z || atomicReferenceArray.get(i2 & i3) == null) {
                if (unsafe.compareAndSwapLong(ww0Var, g, longVolatile, ((-1152921503533105153L) & longVolatile) | (((long) ((i2 + 1) & 1073741823)) << 30))) {
                    atomicReferenceArray.set(i2 & i3, obj);
                    ww0 ww0VarC = this;
                    while ((lf.a.getLongVolatile(ww0VarC, j) & 1152921504606846976L) != 0) {
                        ww0VarC = ww0VarC.c();
                        AtomicReferenceArray atomicReferenceArray2 = ww0VarC.d;
                        int i4 = ww0VarC.c & i2;
                        Object obj2 = atomicReferenceArray2.get(i4);
                        if ((obj2 instanceof vw0) && ((vw0) obj2).a == i2) {
                            atomicReferenceArray2.set(i4, obj);
                        } else {
                            ww0VarC = null;
                        }
                        if (ww0VarC == null) {
                            return 0;
                        }
                    }
                    return 0;
                }
                ww0Var = this;
            } else {
                int i5 = ww0Var.a;
                if (i5 < 1024 || ((i2 - i) & 1073741823) > (i5 >> 1)) {
                    return 1;
                }
            }
        }
    }

    public final boolean b() {
        while (true) {
            long longVolatile = lf.a.getLongVolatile(this, g);
            if ((longVolatile & 2305843009213693952L) != 0) {
                return true;
            }
            if ((1152921504606846976L & longVolatile) != 0) {
                return false;
            }
            ww0 ww0Var = this;
            if (lf.a.compareAndSwapLong(ww0Var, g, longVolatile, longVolatile | 2305843009213693952L)) {
                return true;
            }
            this = ww0Var;
        }
    }

    public final ww0 c() {
        Unsafe unsafe;
        long j;
        long longVolatile;
        long j2;
        Unsafe unsafe2;
        do {
            unsafe = lf.a;
            j = g;
            longVolatile = unsafe.getLongVolatile(this, j);
            if ((longVolatile & 1152921504606846976L) != 0) {
                j2 = longVolatile;
                break;
            }
            j2 = 1152921504606846976L | longVolatile;
        } while (!unsafe.compareAndSwapLong(this, j, longVolatile, j2));
        while (true) {
            Unsafe unsafe3 = lf.a;
            long j3 = f;
            ww0 ww0Var = (ww0) unsafe3.getObjectVolatile(this, j3);
            if (ww0Var != null) {
                return ww0Var;
            }
            ww0 ww0Var2 = new ww0(this.a * 2, this.b);
            int i = (int) (1073741823 & j2);
            int i2 = (int) ((1152921503533105152L & j2) >> 30);
            while (true) {
                int i3 = this.c;
                int i4 = i & i3;
                if (i4 == (i3 & i2)) {
                    break;
                }
                Object vw0Var = this.d.get(i4);
                if (vw0Var == null) {
                    vw0Var = new vw0(i);
                }
                ww0Var2.d.set(ww0Var2.c & i, vw0Var);
                i++;
            }
            lf.a.putLongVolatile(ww0Var2, g, j2 & (-1152921504606846977L));
            do {
                unsafe2 = lf.a;
                if (unsafe2.compareAndSwapObject(this, f, (Object) null, ww0Var2)) {
                    break;
                }
            } while (unsafe2.getObjectVolatile(this, j3) == null);
        }
    }

    public final Object d() {
        ww0 ww0VarC = this;
        while (true) {
            Unsafe unsafe = lf.a;
            long j = g;
            long longVolatile = unsafe.getLongVolatile(ww0VarC, j);
            if ((longVolatile & 1152921504606846976L) != 0) {
                return e;
            }
            int i = (int) (longVolatile & 1073741823);
            int i2 = ww0VarC.c;
            int i3 = ((int) ((1152921503533105152L & longVolatile) >> 30)) & i2;
            int i4 = i2 & i;
            if (i3 != i4) {
                AtomicReferenceArray atomicReferenceArray = ww0VarC.d;
                Object obj = atomicReferenceArray.get(i4);
                boolean z = ww0VarC.b;
                if (obj == null) {
                    if (z) {
                    }
                } else if (!(obj instanceof vw0)) {
                    long j2 = (i + 1) & 1073741823;
                    if (unsafe.compareAndSwapLong(ww0VarC, j, longVolatile, (longVolatile & (-1073741824)) | j2)) {
                        atomicReferenceArray.set(i4, null);
                        return obj;
                    }
                    ww0VarC = this;
                    if (z) {
                        while (true) {
                            Unsafe unsafe2 = lf.a;
                            long j3 = g;
                            long longVolatile2 = unsafe2.getLongVolatile(ww0VarC, j3);
                            int i5 = (int) (longVolatile2 & 1073741823);
                            if ((longVolatile2 & 1152921504606846976L) != 0) {
                                ww0VarC = ww0VarC.c();
                            } else {
                                if (unsafe2.compareAndSwapLong(ww0VarC, j3, longVolatile2, (longVolatile2 & (-1073741824)) | j2)) {
                                    ww0VarC.d.set(ww0VarC.c & i5, null);
                                    ww0VarC = null;
                                } else {
                                    continue;
                                }
                            }
                            if (ww0VarC == null) {
                                return obj;
                            }
                        }
                    }
                }
            }
            return null;
        }
    }
}
