package defpackage;

import java.lang.ref.Reference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class al1 {
    public final long a;
    public final r32 b;
    public final rh0 c;
    public final ConcurrentLinkedQueue d;

    public al1(s32 s32Var) {
        s32Var.getClass();
        TimeUnit.MINUTES.getClass();
        this.a = 300000000000L;
        this.b = s32Var.d();
        this.c = new rh0(this, hz1.p(new StringBuilder(), cd2.f, " ConnectionPool"));
        this.d = new ConcurrentLinkedQueue();
    }

    /* JADX WARN: Code duplicated, block: B:29:0x002a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:31:0x002f A[SYNTHETIC] */
    public final boolean a(g3 g3Var, wk1 wk1Var, ArrayList arrayList, boolean z) {
        Iterator it = this.d.iterator();
        while (true) {
            if (!it.hasNext()) {
                return false;
            }
            zk1 zk1Var = (zk1) it.next();
            zk1Var.getClass();
            synchronized (zk1Var) {
                if (z) {
                    try {
                        if (!(zk1Var.g != null)) {
                            continue;
                        } else if (zk1Var.h(g3Var, arrayList)) {
                            wk1Var.a(zk1Var);
                            return true;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                } else if (zk1Var.h(g3Var, arrayList)) {
                    wk1Var.a(zk1Var);
                    return true;
                }
            }
        }
    }

    public final int b(zk1 zk1Var, long j) {
        byte[] bArr = cd2.a;
        ArrayList arrayList = zk1Var.p;
        int i = 0;
        while (i < arrayList.size()) {
            Reference reference = (Reference) arrayList.get(i);
            if (reference.get() != null) {
                i++;
            } else {
                String str = "A connection to " + zk1Var.b.a.f + " was leaked. Did you forget to close a response body?";
                uf1 uf1Var = uf1.a;
                uf1.a.j(((uk1) reference).a, str);
                arrayList.remove(i);
                zk1Var.j = true;
                if (arrayList.isEmpty()) {
                    zk1Var.q = j - this.a;
                    return 0;
                }
            }
        }
        return arrayList.size();
    }
}
