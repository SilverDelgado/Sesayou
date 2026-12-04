package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public class ly0 implements Map.Entry, cp0 {
    public final /* synthetic */ byte f;
    public final Object g;
    public final Object h;

    public /* synthetic */ ly0(Object obj, Object obj2, byte b) {
        this.f = b;
        this.g = obj;
        this.h = obj2;
    }

    @Override // java.util.Map.Entry
    public boolean equals(Object obj) {
        switch (this.f) {
            case 0:
                Map.Entry entry = obj instanceof Map.Entry ? (Map.Entry) obj : null;
                return entry != null && sm.d(entry.getKey(), this.g) && sm.d(entry.getValue(), getValue());
            default:
                return super.equals(obj);
        }
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        switch (this.f) {
            case 0:
                break;
        }
        return this.g;
    }

    @Override // java.util.Map.Entry
    public Object getValue() {
        switch (this.f) {
            case 0:
                break;
        }
        return this.h;
    }

    @Override // java.util.Map.Entry
    public int hashCode() {
        switch (this.f) {
            case 0:
                Object obj = this.g;
                int iHashCode = obj != null ? obj.hashCode() : 0;
                Object value = getValue();
                return iHashCode ^ (value != null ? value.hashCode() : 0);
            default:
                return super.hashCode();
        }
    }

    @Override // java.util.Map.Entry
    public Object setValue(Object obj) {
        switch (this.f) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public String toString() {
        switch (this.f) {
            case 0:
                StringBuilder sb = new StringBuilder();
                sb.append(this.g);
                sb.append('=');
                sb.append(getValue());
                return sb.toString();
            default:
                return super.toString();
        }
    }
}
