package defpackage;

import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Optional;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class rk extends iv {
    public final /* synthetic */ byte a;

    public /* synthetic */ rk(byte b) {
        this.a = b;
    }

    @Override // defpackage.iv
    public jv a(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, mg mgVar) {
        switch (this.a) {
            case 0:
                if (xm1.class.isAssignableFrom(vy0.z(type))) {
                    return o3.y;
                }
                return null;
            default:
                return super.a(type, annotationArr, annotationArr2, mgVar);
        }
    }

    @Override // defpackage.iv
    public final jv b(Type type, Annotation[] annotationArr, mg mgVar) {
        switch (this.a) {
            case 0:
                if (type == on1.class) {
                    return vy0.G(annotationArr, i02.class) ? o3.z : o3.x;
                }
                if (type == Void.class) {
                    return o3.B;
                }
                if (vy0.u && type == nc2.class) {
                    return o3.A;
                }
                return null;
            default:
                if (vy0.z(type) != Optional.class) {
                    return null;
                }
                return new p1((Object) mgVar.u(vy0.y(0, (ParameterizedType) type), annotationArr), (byte) 27);
        }
    }
}
