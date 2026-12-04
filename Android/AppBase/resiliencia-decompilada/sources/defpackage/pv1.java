package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class pv1 extends qv1 {
    public static nv1 t(Iterator it) {
        it.getClass();
        return new cu(new uo(it, (byte) 1));
    }

    public static nv1 u(Object obj, kd0 kd0Var) {
        if (obj == null) {
            return w50.a;
        }
        byte b = 1;
        return new s70(new ht1(obj, b), kd0Var, b);
    }

    public static List v(nv1 nv1Var) {
        Iterator it = nv1Var.iterator();
        if (!it.hasNext()) {
            return t50.f;
        }
        Object next = it.next();
        if (!it.hasNext()) {
            return d91.C(next);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(next);
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }
}
