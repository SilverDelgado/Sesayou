package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ef2 {
    public final ff2 a = new ff2();

    public final void a(String str, AutoCloseable autoCloseable) {
        AutoCloseable autoCloseable2;
        ff2 ff2Var = this.a;
        if (ff2Var.d) {
            ff2.a(autoCloseable);
            return;
        }
        synchronized (ff2Var.a) {
            autoCloseable2 = (AutoCloseable) ff2Var.b.put(str, autoCloseable);
        }
        ff2.a(autoCloseable2);
    }

    public final void b() {
        ff2 ff2Var = this.a;
        if (!ff2Var.d) {
            ff2Var.d = true;
            synchronized (ff2Var.a) {
                try {
                    Iterator it = ff2Var.b.values().iterator();
                    while (it.hasNext()) {
                        ff2.a((AutoCloseable) it.next());
                    }
                    Iterator it2 = ff2Var.c.iterator();
                    while (it2.hasNext()) {
                        ff2.a((AutoCloseable) it2.next());
                    }
                    ff2Var.c.clear();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        d();
    }

    public final AutoCloseable c(String str) {
        AutoCloseable autoCloseable;
        ff2 ff2Var = this.a;
        synchronized (ff2Var.a) {
            autoCloseable = (AutoCloseable) ff2Var.b.get(str);
        }
        return autoCloseable;
    }

    public void d() {
    }
}
