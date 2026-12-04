package defpackage;

import java.util.ArrayList;
import java.util.concurrent.RejectedExecutionException;
import java.util.logging.Level;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class r32 {
    public final s32 a;
    public final String b;
    public boolean c;
    public o32 d;
    public final ArrayList e = new ArrayList();
    public boolean f;

    public r32(s32 s32Var, String str) {
        this.a = s32Var;
        this.b = str;
    }

    public final void a() {
        byte[] bArr = cd2.a;
        synchronized (this.a) {
            if (b()) {
                this.a.c(this);
            }
        }
    }

    public final boolean b() {
        o32 o32Var = this.d;
        if (o32Var != null && o32Var.b) {
            this.f = true;
        }
        ArrayList arrayList = this.e;
        boolean z = false;
        for (int size = arrayList.size() - 1; -1 < size; size--) {
            if (((o32) arrayList.get(size)).b) {
                o32 o32Var2 = (o32) arrayList.get(size);
                if (s32.i.isLoggable(Level.FINE)) {
                    ra1.l(o32Var2, this, "canceled");
                }
                arrayList.remove(size);
                z = true;
            }
        }
        return z;
    }

    public final void c(o32 o32Var, long j) {
        o32Var.getClass();
        synchronized (this.a) {
            if (!this.c) {
                if (d(o32Var, j, false)) {
                    this.a.c(this);
                }
            } else if (o32Var.b) {
                if (s32.i.isLoggable(Level.FINE)) {
                    ra1.l(o32Var, this, "schedule canceled (queue is shutdown)");
                }
            } else {
                if (s32.i.isLoggable(Level.FINE)) {
                    ra1.l(o32Var, this, "schedule failed (queue is shutdown)");
                }
                throw new RejectedExecutionException();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0041 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:19:0x0043  */
    /* JADX WARN: Code duplicated, block: B:20:0x004f  */
    /* JADX WARN: Code duplicated, block: B:24:0x0065  */
    /* JADX WARN: Code duplicated, block: B:27:0x0075 A[LOOP:0: B:23:0x0063->B:27:0x0075, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:30:0x007b  */
    /* JADX WARN: Code duplicated, block: B:33:0x0084 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:38:0x0078 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:39:0x0079 A[EDGE_INSN: B:39:0x0079->B:29:0x0079 BREAK  A[LOOP:0: B:23:0x0063->B:27:0x0075], SYNTHETIC] */
    public final boolean d(o32 o32Var, long j, boolean z) {
        int size;
        int size2;
        int i;
        Object obj;
        String strConcat;
        o32Var.getClass();
        r32 r32Var = o32Var.c;
        if (r32Var != this) {
            if (r32Var != null) {
                dk.t("task is in multiple queues");
                return false;
            }
            o32Var.c = this;
        }
        long jNanoTime = System.nanoTime();
        long j2 = jNanoTime + j;
        ArrayList arrayList = this.e;
        int iIndexOf = arrayList.indexOf(o32Var);
        if (iIndexOf == -1) {
            o32Var.d = j2;
            if (s32.i.isLoggable(Level.FINE)) {
                if (z) {
                    strConcat = "run again after ".concat(ra1.e(j2 - jNanoTime));
                } else {
                    strConcat = "scheduled after ".concat(ra1.e(j2 - jNanoTime));
                }
                ra1.l(o32Var, this, strConcat);
            }
            size = arrayList.size();
            size2 = 0;
            i = 0;
            while (true) {
                if (i < size) {
                    size2 = -1;
                    break;
                }
                obj = arrayList.get(i);
                i++;
                if (((o32) obj).d - jNanoTime > j) {
                    break;
                }
                size2++;
            }
            if (size2 == -1) {
                size2 = arrayList.size();
            }
            arrayList.add(size2, o32Var);
            if (size2 == 0) {
                return true;
            }
        } else if (o32Var.d > j2) {
            arrayList.remove(iIndexOf);
            o32Var.d = j2;
            if (s32.i.isLoggable(Level.FINE)) {
                if (z) {
                    strConcat = "run again after ".concat(ra1.e(j2 - jNanoTime));
                } else {
                    strConcat = "scheduled after ".concat(ra1.e(j2 - jNanoTime));
                }
                ra1.l(o32Var, this, strConcat);
            }
            size = arrayList.size();
            size2 = 0;
            i = 0;
            while (true) {
                if (i < size) {
                    size2 = -1;
                    break;
                }
                obj = arrayList.get(i);
                i++;
                if (((o32) obj).d - jNanoTime > j) {
                    break;
                    break;
                }
                size2++;
            }
            if (size2 == -1) {
                size2 = arrayList.size();
            }
            arrayList.add(size2, o32Var);
            if (size2 == 0) {
                return true;
            }
        } else if (s32.i.isLoggable(Level.FINE)) {
            ra1.l(o32Var, this, "already scheduled");
            return false;
        }
        return false;
    }

    public final void e() {
        byte[] bArr = cd2.a;
        synchronized (this.a) {
            this.c = true;
            if (b()) {
                this.a.c(this);
            }
        }
    }

    public final String toString() {
        return this.b;
    }
}
