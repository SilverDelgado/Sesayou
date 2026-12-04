package defpackage;

import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class tc {
    public static final jf f = new jf(0);
    public static final Object g = new Object();

    public static void b(cd cdVar) {
        synchronized (g) {
            try {
                jf jfVar = f;
                jfVar.getClass();
                cf cfVar = new cf(jfVar);
                while (cfVar.hasNext()) {
                    tc tcVar = (tc) ((WeakReference) cfVar.next()).get();
                    if (tcVar == cdVar || tcVar == null) {
                        cfVar.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public abstract void a();

    public abstract boolean c(int i);
}
