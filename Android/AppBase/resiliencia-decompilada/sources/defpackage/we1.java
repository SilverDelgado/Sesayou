package defpackage;

import java.util.AbstractMap;
import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class we1 extends AbstractMap implements Map, dp0 {
    public sw0 f = new sw0(1);
    public ea2 g;
    public Object h;
    public int i;
    public int j;
    public xe1 k;

    public we1(xe1 xe1Var) {
        this.g = xe1Var.f;
        this.j = xe1Var.g;
        this.k = xe1Var;
    }

    public final xe1 a() {
        ea2 ea2Var = this.g;
        xe1 xe1Var = this.k;
        if (ea2Var != xe1Var.f) {
            this.f = new sw0((byte) 1);
            xe1Var = new xe1(this.g, this.j);
        }
        this.k = xe1Var;
        return xe1Var;
    }

    public final boolean b(Object obj) {
        return this.g.d(obj != null ? obj.hashCode() : 0, 0, obj);
    }

    public final Object c(Object obj) {
        return this.g.g(obj != null ? obj.hashCode() : 0, 0, obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        this.g = ea2.e;
        e(0);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        if (obj instanceof ak1) {
            return b((ak1) obj);
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsValue(Object obj) {
        if (obj instanceof kd2) {
            return super.containsValue((kd2) obj);
        }
        return false;
    }

    public final Object d(Object obj) {
        this.h = null;
        ea2 ea2VarN = this.g.n(obj != null ? obj.hashCode() : 0, obj, 0, this);
        if (ea2VarN == null) {
            ea2VarN = ea2.e;
        }
        this.g = ea2VarN;
        return this.h;
    }

    public final void e(int i) {
        this.j = i;
        this.i++;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        return new bf1(this, (byte) 0);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ Object get(Object obj) {
        if (obj instanceof ak1) {
            return (kd2) c((ak1) obj);
        }
        return null;
    }

    @Override // java.util.Map
    public final /* bridge */ Object getOrDefault(Object obj, Object obj2) {
        return !(obj instanceof ak1) ? obj2 : (kd2) super.getOrDefault((ak1) obj, (kd2) obj2);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        return new bf1(this, (byte) 1);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        this.h = null;
        this.g = this.g.l(obj != null ? obj.hashCode() : 0, obj, obj2, 0, this);
        return this.h;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void putAll(Map map) {
        ye1 ye1VarA = null;
        ye1 ye1Var = map instanceof ye1 ? (ye1) map : null;
        if (ye1Var == null) {
            we1 we1Var = map instanceof we1 ? (we1) map : null;
            if (we1Var != null) {
                ye1VarA = we1Var.a();
            }
        } else {
            ye1VarA = ye1Var;
        }
        if (ye1VarA == null) {
            super.putAll(map);
            return;
        }
        xz xzVar = new xz();
        xzVar.a = 0;
        int i = this.j;
        ea2 ea2Var = this.g;
        ea2 ea2Var2 = ye1VarA.f;
        ea2Var2.getClass();
        this.g = ea2Var.m(ea2Var2, 0, xzVar, this);
        int i2 = (ye1VarA.g + i) - xzVar.a;
        if (i != i2) {
            e(i2);
        }
    }

    @Override // java.util.Map
    public final boolean remove(Object obj, Object obj2) {
        int i = this.j;
        ea2 ea2VarO = this.g.o(obj != null ? obj.hashCode() : 0, obj, obj2, 0, this);
        if (ea2VarO == null) {
            ea2VarO = ea2.e;
        }
        this.g = ea2VarO;
        return i != this.j;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.j;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        return new ky0(this, (byte) 1);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ Object remove(Object obj) {
        if (obj instanceof ak1) {
            return (kd2) d((ak1) obj);
        }
        return null;
    }
}
