package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class b50 implements Runnable {
    public final ArrayList f;
    public final byte g;

    /* JADX WARN: Multi-variable type inference failed */
    public b50(List list, int i, Throwable th) {
        u71.i(list, "initCallbacks cannot be null");
        this.f = new ArrayList(list);
        this.g = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList = this.f;
        int size = arrayList.size();
        int i = 0;
        if (this.g != 1) {
            while (i < size) {
                ((my) arrayList.get(i)).b.g = tx.j;
                i++;
            }
            return;
        }
        while (i < size) {
            my myVar = (my) arrayList.get(i);
            myVar.a.setValue(Boolean.TRUE);
            myVar.b.g = new xi0(true);
            i++;
        }
    }
}
