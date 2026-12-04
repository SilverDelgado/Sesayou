package defpackage;

import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class p0 implements Future {
    public static final boolean i = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
    public static final Logger j = Logger.getLogger(p0.class.getName());
    public static final vy0 k;
    public static final Object l;
    public volatile Object f;
    public volatile l0 g;
    public volatile o0 h;

    static {
        vy0 n0Var;
        try {
            n0Var = new m0(AtomicReferenceFieldUpdater.newUpdater(o0.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(o0.class, o0.class, "b"), AtomicReferenceFieldUpdater.newUpdater(p0.class, o0.class, "h"), AtomicReferenceFieldUpdater.newUpdater(p0.class, l0.class, "g"), AtomicReferenceFieldUpdater.newUpdater(p0.class, Object.class, "f"));
            th = null;
        } catch (Throwable th) {
            th = th;
            n0Var = new n0();
        }
        k = n0Var;
        if (th != null) {
            j.log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
        l = new Object();
    }

    public static void b(p0 p0Var) {
        o0 o0Var;
        l0 l0Var;
        do {
            o0Var = p0Var.h;
        } while (!k.h(p0Var, o0Var, o0.c));
        while (o0Var != null) {
            Thread thread = o0Var.a;
            if (thread != null) {
                o0Var.a = null;
                LockSupport.unpark(thread);
            }
            o0Var = o0Var.b;
        }
        do {
            l0Var = p0Var.g;
        } while (!k.f(p0Var, l0Var));
        l0 l0Var2 = null;
        while (l0Var != null) {
            l0 l0Var3 = l0Var.a;
            l0Var.a = l0Var2;
            l0Var2 = l0Var;
            l0Var = l0Var3;
        }
        while (l0Var2 != null) {
            l0Var2 = l0Var2.a;
            try {
                throw null;
            } catch (RuntimeException e) {
                j.log(Level.SEVERE, "RuntimeException while executing runnable null with executor null", (Throwable) e);
            }
        }
    }

    public static Object c(Object obj) throws ExecutionException {
        if (obj instanceof j0) {
            Throwable th = ((j0) obj).a;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(th);
            throw cancellationException;
        }
        if (obj instanceof k0) {
            throw new ExecutionException((Throwable) null);
        }
        if (obj == l) {
            return null;
        }
        return obj;
    }

    public static Object d(p0 p0Var) {
        Object obj;
        boolean z = false;
        while (true) {
            try {
                obj = p0Var.get();
                break;
            } catch (InterruptedException unused) {
                z = true;
            } catch (Throwable th) {
                if (z) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        return obj;
    }

    public final void a(StringBuilder sb) {
        try {
            Object objD = d(this);
            sb.append("SUCCESS, result=[");
            sb.append(objD == this ? "this future" : String.valueOf(objD));
            sb.append("]");
        } catch (CancellationException unused) {
            sb.append("CANCELLED");
        } catch (RuntimeException e) {
            sb.append("UNKNOWN, cause=[");
            sb.append(e.getClass());
            sb.append(" thrown from get()]");
        } catch (ExecutionException e2) {
            sb.append("FAILURE, cause=[");
            sb.append(e2.getCause());
            sb.append("]");
        }
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        j0 j0Var;
        Object obj = this.f;
        if (obj != null) {
            return false;
        }
        if (i) {
            j0Var = new j0(new CancellationException("Future.cancel() was called."), z);
        } else {
            j0Var = z ? j0.b : j0.c;
        }
        if (!k.g(this, obj, j0Var)) {
            return false;
        }
        b(this);
        return true;
    }

    public final void e(o0 o0Var) {
        o0Var.a = null;
        while (true) {
            o0 o0Var2 = this.h;
            if (o0Var2 == o0.c) {
                return;
            }
            o0 o0Var3 = null;
            while (o0Var2 != null) {
                o0 o0Var4 = o0Var2.b;
                if (o0Var2.a != null) {
                    o0Var3 = o0Var2;
                } else if (o0Var3 != null) {
                    o0Var3.b = o0Var4;
                    if (o0Var3.a == null) {
                    }
                } else if (!k.h(this, o0Var2, o0Var4)) {
                }
                o0Var2 = o0Var4;
            }
            return;
        }
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j2, TimeUnit timeUnit) throws InterruptedException, TimeoutException {
        o0 o0Var = o0.c;
        long nanos = timeUnit.toNanos(j2);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.f;
        if (obj != null) {
            return c(obj);
        }
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            o0 o0Var2 = this.h;
            if (o0Var2 != o0Var) {
                o0 o0Var3 = new o0();
                while (true) {
                    vy0 vy0Var = k;
                    vy0Var.M(o0Var3, o0Var2);
                    if (vy0Var.h(this, o0Var2, o0Var3)) {
                        do {
                            LockSupport.parkNanos(this, nanos);
                            if (Thread.interrupted()) {
                                e(o0Var3);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.f;
                            if (obj2 != null) {
                                return c(obj2);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        e(o0Var3);
                        break;
                    }
                    o0Var2 = this.h;
                    if (o0Var2 == o0Var) {
                    }
                }
            }
            return c(this.f);
        }
        while (nanos > 0) {
            Object obj3 = this.f;
            if (obj3 != null) {
                return c(obj3);
            }
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
            nanos = jNanoTime - System.nanoTime();
        }
        String string = toString();
        String string2 = timeUnit.toString();
        Locale locale = Locale.ROOT;
        String lowerCase = string2.toLowerCase(locale);
        String strConcat = "Waited " + j2 + " " + timeUnit.toString().toLowerCase(locale);
        if (nanos + 1000 < 0) {
            String strConcat2 = strConcat.concat(" (plus ");
            long j3 = -nanos;
            long jConvert = timeUnit.convert(j3, TimeUnit.NANOSECONDS);
            long nanos2 = j3 - timeUnit.toNanos(jConvert);
            boolean z = jConvert == 0 || nanos2 > 1000;
            if (jConvert > 0) {
                String strConcat3 = strConcat2 + jConvert + " " + lowerCase;
                if (z) {
                    strConcat3 = strConcat3.concat(",");
                }
                strConcat2 = strConcat3.concat(" ");
            }
            if (z) {
                strConcat2 = strConcat2 + nanos2 + " nanoseconds ";
            }
            strConcat = strConcat2.concat("delay)");
        }
        if (isDone()) {
            throw new TimeoutException(strConcat.concat(" but future completed as timeout expired"));
        }
        throw new TimeoutException(hz1.m(strConcat, " for ", string));
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f instanceof j0;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.f != null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("[status=");
        if (this.f instanceof j0) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            a(sb);
        } else {
            try {
                if (this instanceof ScheduledFuture) {
                    str = "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
                } else {
                    str = null;
                }
            } catch (RuntimeException e) {
                str = "Exception thrown from implementation: " + e.getClass();
            }
            if (str != null && !str.isEmpty()) {
                sb.append("PENDING, info=[");
                sb.append(str);
                sb.append("]");
            } else if (isDone()) {
                a(sb);
            } else {
                sb.append("PENDING");
            }
        }
        sb.append("]");
        return sb.toString();
    }

    @Override // java.util.concurrent.Future
    public final Object get() throws InterruptedException {
        Object obj;
        o0 o0Var = o0.c;
        if (!Thread.interrupted()) {
            Object obj2 = this.f;
            if (obj2 != null) {
                return c(obj2);
            }
            o0 o0Var2 = this.h;
            if (o0Var2 != o0Var) {
                o0 o0Var3 = new o0();
                do {
                    vy0 vy0Var = k;
                    vy0Var.M(o0Var3, o0Var2);
                    if (vy0Var.h(this, o0Var2, o0Var3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.f;
                            } else {
                                e(o0Var3);
                                throw new InterruptedException();
                            }
                        } while (obj == null);
                        return c(obj);
                    }
                    o0Var2 = this.h;
                } while (o0Var2 != o0Var);
            }
            return c(this.f);
        }
        throw new InterruptedException();
    }
}
