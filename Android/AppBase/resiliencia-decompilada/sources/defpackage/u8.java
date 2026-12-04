package defpackage;

import android.os.Trace;
import android.view.Choreographer;
import android.view.Display;
import android.view.View;
import java.util.PriorityQueue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class u8 implements ri1, View.OnAttachStateChangeListener, Runnable, Choreographer.FrameCallback {
    public static long m;
    public final View f;
    public boolean h;
    public boolean k;
    public long l;
    public final PriorityQueue g = new PriorityQueue(11, new s8(0));
    public final Choreographer i = Choreographer.getInstance();
    public final t8 j = new t8();

    /* JADX WARN: Code duplicated, block: B:10:0x0040  */
    public u8(View view) {
        float refreshRate;
        this.f = view;
        if (m == 0) {
            Display display = view.getDisplay();
            if (!view.isInEditMode() && display != null) {
                refreshRate = display.getRefreshRate();
                refreshRate = refreshRate < 30.0f ? 60.0f : refreshRate;
            }
            m = (long) (1.0E9f / refreshRate);
        }
        view.addOnAttachStateChangeListener(this);
        if (view.isAttachedToWindow()) {
            this.k = true;
        }
    }

    @Override // defpackage.ri1
    public final void a(qi1 qi1Var) {
        this.g.add(new hj1(1, qi1Var));
        if (this.h) {
            return;
        }
        this.h = true;
        this.f.post(this);
    }

    public final boolean b() {
        t8 t8Var = this.j;
        long jA = t8Var.a();
        yi.S("compose:lazy:prefetch:available_time_nanos", jA);
        boolean z = true;
        if (jA > 0) {
            PriorityQueue priorityQueue = this.g;
            Object objPeek = priorityQueue.peek();
            objPeek.getClass();
            if (!((hj1) objPeek).b.c(t8Var)) {
                priorityQueue.poll();
                z = false;
            }
            t8Var.a = false;
        }
        return z;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        if (this.k) {
            this.l = j;
            this.f.post(this);
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        this.k = true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.k = false;
        this.f.removeCallbacks(this);
        this.i.removeFrameCallback(this);
    }

    @Override // java.lang.Runnable
    public final void run() {
        PriorityQueue priorityQueue = this.g;
        if (!priorityQueue.isEmpty() && this.h && this.k) {
            View view = this.f;
            if (view.getWindowVisibility() == 0) {
                long nanos = TimeUnit.MILLISECONDS.toNanos(view.getDrawingTime());
                boolean z = System.nanoTime() > (2 * m) + nanos;
                t8 t8Var = this.j;
                t8Var.a = z;
                t8Var.b = Math.max(this.l, nanos) + m;
                boolean zB = false;
                while (!priorityQueue.isEmpty() && !zB) {
                    if (t8Var.a) {
                        Trace.beginSection("compose:lazy:prefetch:idle_frame");
                        try {
                            zB = b();
                            Trace.endSection();
                        } catch (Throwable th) {
                            Trace.endSection();
                            throw th;
                        }
                    } else {
                        zB = b();
                    }
                }
                if (zB) {
                    this.i.postFrameCallback(this);
                } else {
                    this.h = false;
                }
                yi.S("compose:lazy:prefetch:available_time_nanos", 0L);
                return;
            }
        }
        this.h = false;
    }
}
