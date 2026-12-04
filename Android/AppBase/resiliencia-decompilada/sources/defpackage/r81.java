package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class r81 {
    public final /* synthetic */ Object a;

    public /* synthetic */ r81(Object obj) {
        this.a = obj;
    }

    public void a() {
        od0 od0Var = (od0) this.a;
        synchronized (dy1.c) {
            List list = dy1.h;
            list.getClass();
            ArrayList arrayList = new ArrayList(po.X(list, 10));
            boolean z = false;
            for (Object obj : list) {
                boolean z2 = true;
                if (!z && sm.d(obj, od0Var)) {
                    z = true;
                    z2 = false;
                }
                if (z2) {
                    arrayList.add(obj);
                }
            }
            dy1.h = arrayList;
        }
    }
}
