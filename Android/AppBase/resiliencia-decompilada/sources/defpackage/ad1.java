package defpackage;

import java.io.IOException;
import java.lang.reflect.Method;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class ad1 extends t61 {
    public final /* synthetic */ byte b = 0;
    public final Method c;
    public final int d;
    public final jv e;
    public final Object f;

    public ad1(Method method, int i, gg0 gg0Var, jv jvVar) {
        super((byte) 1);
        this.c = method;
        this.d = i;
        this.f = gg0Var;
        this.e = jvVar;
    }

    @Override // defpackage.t61
    public final void c(zm1 zm1Var, Object obj) {
        byte b = this.b;
        jv jvVar = this.e;
        Object obj2 = this.f;
        Method method = this.c;
        int i = this.d;
        switch (b) {
            case 0:
                if (obj == null) {
                    return;
                }
                try {
                    zm1Var.c((gg0) obj2, (xm1) jvVar.g(obj));
                    return;
                } catch (IOException e) {
                    throw vy0.K(method, i, "Unable to convert " + obj + " to RequestBody", e);
                }
            default:
                Map map = (Map) obj;
                if (map == null) {
                    throw vy0.K(method, i, "Part map was null.", new Object[0]);
                }
                for (Map.Entry entry : map.entrySet()) {
                    String str = (String) entry.getKey();
                    if (str == null) {
                        throw vy0.K(method, i, "Part map contained null key.", new Object[0]);
                    }
                    Object value = entry.getValue();
                    if (value == null) {
                        throw vy0.K(method, i, hz1.m("Part map contained null value for key '", str, "'."), new Object[0]);
                    }
                    zm1Var.c(np0.C("Content-Disposition", hz1.m("form-data; name=\"", str, "\""), "Content-Transfer-Encoding", (String) obj2), (xm1) jvVar.g(value));
                }
                return;
        }
    }

    public ad1(Method method, int i, jv jvVar, String str) {
        super((byte) 1);
        this.c = method;
        this.d = i;
        this.e = jvVar;
        this.f = str;
    }
}
