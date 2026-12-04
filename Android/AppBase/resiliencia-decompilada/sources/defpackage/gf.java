package defpackage;

import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class gf extends ax1 implements Map {
    public bf i;
    public df j;
    public ff k;

    @Override // java.util.Map
    public final Set entrySet() {
        bf bfVar = this.i;
        if (bfVar != null) {
            return bfVar;
        }
        bf bfVar2 = new bf(this);
        this.i = bfVar2;
        return bfVar2;
    }

    public final boolean i(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!super.containsKey(it.next())) {
                return false;
            }
        }
        return true;
    }

    public final boolean j(Collection collection) {
        int i = this.h;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            super.remove(it.next());
        }
        return i != this.h;
    }

    @Override // java.util.Map
    public final Set keySet() {
        df dfVar = this.j;
        if (dfVar != null) {
            return dfVar;
        }
        df dfVar2 = new df(this);
        this.j = dfVar2;
        return dfVar2;
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        int size = map.size() + this.h;
        int i = this.h;
        int[] iArr = this.f;
        if (iArr.length < size) {
            this.f = Arrays.copyOf(iArr, size);
            this.g = Arrays.copyOf(this.g, size * 2);
        }
        if (this.h != i) {
            throw new ConcurrentModificationException();
        }
        for (Map.Entry entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map
    public final Collection values() {
        ff ffVar = this.k;
        if (ffVar != null) {
            return ffVar;
        }
        ff ffVar2 = new ff(this);
        this.k = ffVar2;
        return ffVar2;
    }
}
