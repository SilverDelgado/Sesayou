package defpackage;

import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.function.BiFunction;
import java.util.function.Function;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
@vv1(with = vo0.class)
public final class to0 extends go0 implements Map<String, go0>, cp0 {
    public static final so0 Companion = new so0();
    public final Map f;

    public to0(Map map) {
        map.getClass();
        this.f = map;
    }

    @Override // java.util.Map
    public final void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ go0 compute(String str, BiFunction<? super String, ? super go0, ? extends go0> biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ go0 computeIfAbsent(String str, Function<? super String, ? extends go0> function) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ go0 computeIfPresent(String str, BiFunction<? super String, ? super go0, ? extends go0> biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        if (!(obj instanceof String)) {
            return false;
        }
        return this.f.containsKey((String) obj);
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        if (!(obj instanceof go0)) {
            return false;
        }
        return this.f.containsValue((go0) obj);
    }

    @Override // java.util.Map
    public final Set<Map.Entry<String, go0>> entrySet() {
        return this.f.entrySet();
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        return sm.d(this.f, obj);
    }

    @Override // java.util.Map
    public final go0 get(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        return (go0) this.f.get((String) obj);
    }

    @Override // java.util.Map
    public final int hashCode() {
        return this.f.hashCode();
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return this.f.isEmpty();
    }

    @Override // java.util.Map
    public final Set<String> keySet() {
        return this.f.keySet();
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ go0 merge(String str, go0 go0Var, BiFunction<? super go0, ? super go0, ? extends go0> biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ go0 put(String str, go0 go0Var) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final void putAll(Map<? extends String, ? extends go0> map) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ go0 putIfAbsent(String str, go0 go0Var) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final go0 remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ go0 replace(String str, go0 go0Var) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final void replaceAll(BiFunction<? super String, ? super go0, ? extends go0> biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final int size() {
        return this.f.size();
    }

    public final String toString() {
        return oo.l0(this.f.entrySet(), ",", "{", "}", new q2((byte) 26), 24);
    }

    @Override // java.util.Map
    public final Collection<go0> values() {
        return this.f.values();
    }

    @Override // java.util.Map
    public final boolean remove(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ boolean replace(String str, go0 go0Var, go0 go0Var2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
