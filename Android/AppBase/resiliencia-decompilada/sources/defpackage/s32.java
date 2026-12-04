package defpackage;

import java.util.ArrayList;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class s32 {
    public static final s32 h = new s32(new gh1(new bd2(hz1.p(new StringBuilder(), cd2.f, " TaskRunner"), true)));
    public static final Logger i;
    public final gh1 a;
    public boolean c;
    public long d;
    public int b = 10000;
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public final y4 g = new y4(this, 9);

    static {
        Logger logger = Logger.getLogger(s32.class.getName());
        logger.getClass();
        i = logger;
    }

    public s32(gh1 gh1Var) {
        this.a = gh1Var;
    }

    public final void a(o32 o32Var, long j) {
        byte[] bArr = cd2.a;
        r32 r32Var = o32Var.c;
        r32Var.getClass();
        if (r32Var.d != o32Var) {
            dk.t("Check failed.");
            return;
        }
        boolean z = r32Var.f;
        r32Var.f = false;
        r32Var.d = null;
        this.e.remove(r32Var);
        if (j != -1 && !z && !r32Var.c) {
            r32Var.d(o32Var, j, true);
        }
        if (r32Var.e.isEmpty()) {
            return;
        }
        this.f.add(r32Var);
    }

    public final o32 b() {
        long j;
        o32 o32Var;
        boolean z;
        byte[] bArr = cd2.a;
        while (true) {
            ArrayList arrayList = this.f;
            if (arrayList.isEmpty()) {
                return null;
            }
            long jNanoTime = System.nanoTime();
            int size = arrayList.size();
            long jMin = Long.MAX_VALUE;
            int i2 = 0;
            o32 o32Var2 = null;
            while (true) {
                if (i2 >= size) {
                    j = jNanoTime;
                    o32Var = null;
                    z = false;
                    break;
                }
                Object obj = arrayList.get(i2);
                i2++;
                o32 o32Var3 = (o32) ((r32) obj).e.get(0);
                j = jNanoTime;
                o32Var = null;
                long jMax = Math.max(0L, o32Var3.d - j);
                if (jMax > 0) {
                    jMin = Math.min(jMax, jMin);
                } else {
                    if (o32Var2 != null) {
                        z = true;
                        break;
                    }
                    o32Var2 = o32Var3;
                }
                jNanoTime = j;
            }
            ArrayList arrayList2 = this.e;
            if (o32Var2 != null) {
                byte[] bArr2 = cd2.a;
                o32Var2.d = -1L;
                r32 r32Var = o32Var2.c;
                r32Var.getClass();
                r32Var.e.remove(o32Var2);
                arrayList.remove(r32Var);
                r32Var.d = o32Var2;
                arrayList2.add(r32Var);
                if (z || (!this.c && !arrayList.isEmpty())) {
                    ((ThreadPoolExecutor) this.a.g).execute(this.g);
                }
                return o32Var2;
            }
            if (this.c) {
                if (jMin >= this.d - j) {
                    return o32Var;
                }
                notify();
                return o32Var;
            }
            this.c = true;
            this.d = j + jMin;
            try {
                try {
                    long j2 = jMin / 1000000;
                    long j3 = jMin - (1000000 * j2);
                    if (j2 > 0 || jMin > 0) {
                        wait(j2, (int) j3);
                    }
                } catch (InterruptedException unused) {
                    for (int size2 = arrayList2.size() - 1; -1 < size2; size2--) {
                        ((r32) arrayList2.get(size2)).b();
                    }
                    for (int size3 = arrayList.size() - 1; -1 < size3; size3--) {
                        r32 r32Var2 = (r32) arrayList.get(size3);
                        r32Var2.b();
                        if (r32Var2.e.isEmpty()) {
                            arrayList.remove(size3);
                        }
                    }
                }
                this.c = false;
            } catch (Throwable th) {
                this.c = false;
                throw th;
            }
        }
    }

    public final void c(r32 r32Var) {
        r32Var.getClass();
        byte[] bArr = cd2.a;
        if (r32Var.d == null) {
            boolean zIsEmpty = r32Var.e.isEmpty();
            ArrayList arrayList = this.f;
            if (zIsEmpty) {
                arrayList.remove(r32Var);
            } else if (!arrayList.contains(r32Var)) {
                arrayList.add(r32Var);
            }
        }
        if (this.c) {
            notify();
        } else {
            ((ThreadPoolExecutor) this.a.g).execute(this.g);
        }
    }

    public final r32 d() {
        int i2;
        synchronized (this) {
            i2 = this.b;
            this.b = i2 + 1;
        }
        return new r32(this, hz1.k("Q", i2));
    }

    public final void e(o32 o32Var) {
        byte[] bArr = cd2.a;
        Thread threadCurrentThread = Thread.currentThread();
        String name = threadCurrentThread.getName();
        threadCurrentThread.setName(o32Var.a);
        try {
            long jA = o32Var.a();
            synchronized (this) {
                a(o32Var, jA);
            }
        } finally {
            synchronized (this) {
                a(o32Var, -1L);
                threadCurrentThread.setName(name);
            }
        }
    }
}
