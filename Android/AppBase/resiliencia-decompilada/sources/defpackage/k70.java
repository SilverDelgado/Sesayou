package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class k70 implements Map.Entry, cp0 {
    public final ou0 f;
    public final ru0 g;
    public k70 h;
    public k70 i;
    public boolean j;

    public k70(ou0 ou0Var, ru0 ru0Var) {
        this.f = ou0Var;
        this.g = ru0Var;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof k70) {
            k70 k70Var = (k70) obj;
            return this.f.equals(k70Var.f) && this.g == k70Var.g;
        }
        return false;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.g;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        return this.g.hashCode() + (this.f.hashCode() * 31);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final String toString() {
        return "Entry(key=" + this.f + ", value=" + this.g + ")";
    }
}
