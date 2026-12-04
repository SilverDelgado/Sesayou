package defpackage;

import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.concurrent.CompletableFuture;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class nl {
    public ol a(Type type, Annotation[] annotationArr) {
        if (vy0.z(type) != CompletableFuture.class) {
            return null;
        }
        if (!(type instanceof ParameterizedType)) {
            dk.t("CompletableFuture return type must be parameterized as CompletableFuture<Foo> or CompletableFuture<? extends Foo>");
            return null;
        }
        byte b = 0;
        Type typeY = vy0.y(0, (ParameterizedType) type);
        if (vy0.z(typeY) != mn1.class) {
            return new up(typeY, b);
        }
        if (typeY instanceof ParameterizedType) {
            return new up(vy0.y(0, (ParameterizedType) typeY), (byte) 1);
        }
        dk.t("Response must be parameterized as Response<Foo> or Response<? extends Foo>");
        return null;
    }
}
