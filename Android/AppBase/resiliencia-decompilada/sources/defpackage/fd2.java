package defpackage;

import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class fd2 implements WildcardType {
    public final Type f;
    public final Type g;

    public fd2(Type[] typeArr, Type[] typeArr2) {
        if (typeArr2.length > 1) {
            throw new IllegalArgumentException();
        }
        if (typeArr.length != 1) {
            throw new IllegalArgumentException();
        }
        if (typeArr2.length != 1) {
            typeArr[0].getClass();
            vy0.i(typeArr[0]);
            this.g = null;
            this.f = typeArr[0];
            return;
        }
        typeArr2[0].getClass();
        vy0.i(typeArr2[0]);
        if (typeArr[0] != Object.class) {
            throw new IllegalArgumentException();
        }
        this.g = typeArr2[0];
        this.f = Object.class;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof WildcardType) && vy0.r(this, (WildcardType) obj);
    }

    @Override // java.lang.reflect.WildcardType
    public final Type[] getLowerBounds() {
        Type type = this.g;
        return type != null ? new Type[]{type} : vy0.t;
    }

    @Override // java.lang.reflect.WildcardType
    public final Type[] getUpperBounds() {
        return new Type[]{this.f};
    }

    public final int hashCode() {
        Type type = this.g;
        return (this.f.hashCode() + 31) ^ (type != null ? type.hashCode() + 31 : 1);
    }

    public final String toString() {
        Type type = this.g;
        if (type != null) {
            return "? super " + vy0.X(type);
        }
        Type type2 = this.f;
        if (type2 == Object.class) {
            return "?";
        }
        return "? extends " + vy0.X(type2);
    }
}
