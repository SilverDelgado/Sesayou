package defpackage;

import java.lang.reflect.Method;
import java.lang.reflect.Parameter;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class am1 extends sw0 {
    public final /* synthetic */ byte g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ am1(byte b) {
        super((byte) 17);
        this.g = b;
    }

    @Override // defpackage.sw0
    public String p(Method method, int i) {
        switch (this.g) {
            case 1:
                Parameter parameter = method.getParameters()[i];
                if (!parameter.isNamePresent()) {
                    return super.p(method, i);
                }
                return "parameter '" + parameter.getName() + '\'';
            default:
                return super.p(method, i);
        }
    }

    @Override // defpackage.sw0
    public final Object s(Object obj, Method method, Object[] objArr) {
        switch (this.g) {
            case 0:
                break;
        }
        return vy0.F(obj, method, objArr);
    }

    @Override // defpackage.sw0
    public final boolean u(Method method) {
        switch (this.g) {
            case 0:
                break;
        }
        return method.isDefault();
    }
}
