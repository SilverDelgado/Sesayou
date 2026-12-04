package defpackage;

import android.view.Choreographer;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class z9 implements Choreographer.FrameCallback, Runnable {
    public final /* synthetic */ aa f;

    public z9(aa aaVar) {
        this.f = aaVar;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        this.f.i.removeCallbacks(this);
        this.f.Y();
        aa aaVar = this.f;
        synchronized (aaVar.j) {
            if (aaVar.o) {
                aaVar.o = false;
                ArrayList arrayList = aaVar.l;
                aaVar.l = aaVar.m;
                aaVar.m = arrayList;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    ((Choreographer.FrameCallback) arrayList.get(i)).doFrame(j);
                }
                arrayList.clear();
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f.Y();
        aa aaVar = this.f;
        synchronized (aaVar.j) {
            if (aaVar.l.isEmpty()) {
                aaVar.h.removeFrameCallback(this);
                aaVar.o = false;
            }
        }
    }
}
