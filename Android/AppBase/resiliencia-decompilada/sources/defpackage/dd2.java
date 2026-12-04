package defpackage;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class dd2 implements GenericArrayType {
    public final Type f;

    public dd2(Type type) {
        this.f = type;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof GenericArrayType) && vy0.r(this, (GenericArrayType) obj);
    }

    @Override // java.lang.reflect.GenericArrayType
    public final Type getGenericComponentType() {
        return this.f;
    }

    public final int hashCode() {
        return this.f.hashCode();
    }

    public final String toString() {
        return vy0.X(this.f) + "[]";
    }
}
