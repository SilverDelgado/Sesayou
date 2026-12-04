package defpackage;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class vn {
    public final HashMap a = new HashMap();
    public final HashMap b;

    public vn(HashMap map) {
        this.b = map;
        for (Map.Entry entry : map.entrySet()) {
            hu0 hu0Var = (hu0) entry.getValue();
            List arrayList = (List) this.a.get(hu0Var);
            if (arrayList == null) {
                arrayList = new ArrayList();
                this.a.put(hu0Var, arrayList);
            }
            arrayList.add((wn) entry.getKey());
        }
    }

    public static void a(List list, pu0 pu0Var, hu0 hu0Var, ou0 ou0Var) {
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                wn wnVar = (wn) list.get(size);
                Method method = wnVar.b;
                try {
                    int i = wnVar.a;
                    if (i == 0) {
                        method.invoke(ou0Var, null);
                    } else if (i == 1) {
                        method.invoke(ou0Var, pu0Var);
                    } else if (i == 2) {
                        method.invoke(ou0Var, pu0Var, hu0Var);
                    }
                } catch (IllegalAccessException e) {
                    throw new RuntimeException(e);
                } catch (InvocationTargetException e2) {
                    throw new RuntimeException("Failed to call observer method", e2.getCause());
                }
            }
        }
    }
}
