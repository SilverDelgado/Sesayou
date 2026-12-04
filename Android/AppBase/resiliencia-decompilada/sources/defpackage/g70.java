package defpackage;

import java.lang.annotation.Annotation;
import java.lang.reflect.Type;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class g70 extends iv {
    public final iz0 a;
    public final gh1 b;

    public g70(iz0 iz0Var, gh1 gh1Var) {
        this.a = iz0Var;
        this.b = gh1Var;
    }

    @Override // defpackage.iv
    public final jv a(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, mg mgVar) {
        type.getClass();
        annotationArr2.getClass();
        gh1 gh1Var = this.b;
        return new ke((Object) this.a, (Object) u71.r(((mo0) gh1Var.g).b, type), (Object) gh1Var, (byte) 18);
    }

    @Override // defpackage.iv
    public final jv b(Type type, Annotation[] annotationArr, mg mgVar) {
        annotationArr.getClass();
        gh1 gh1Var = this.b;
        return new sk0(u71.r(((mo0) gh1Var.g).b, type), gh1Var, (byte) 14);
    }
}
