package defpackage;

import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class ay extends nl {
    public final Executor a;

    public ay(Executor executor) {
        this.a = executor;
    }

    @Override // defpackage.nl
    public final ol a(Type type, Annotation[] annotationArr) {
        if (vy0.z(type) != ml.class) {
            return null;
        }
        if (type instanceof ParameterizedType) {
            return new sk0(vy0.y(0, (ParameterizedType) type), vy0.G(annotationArr, mx1.class) ? null : this.a, (byte) 12);
        }
        dk.i("Call return type must be parameterized as Call<Foo> or Call<? extends Foo>");
        return null;
    }
}
