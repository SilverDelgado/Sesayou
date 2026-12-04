package defpackage;

import java.lang.reflect.Method;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class yc1 extends t61 {
    public final /* synthetic */ byte b;
    public final Method c;
    public final int d;
    public final boolean e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yc1(Method method, int i, boolean z, byte b) {
        super((byte) 1);
        this.b = b;
        this.c = method;
        this.d = i;
        this.e = z;
    }

    @Override // defpackage.t61
    public final void c(zm1 zm1Var, Object obj) {
        byte b = this.b;
        boolean z = this.e;
        Method method = this.c;
        int i = this.d;
        switch (b) {
            case 0:
                Map map = (Map) obj;
                if (map == null) {
                    throw vy0.K(method, i, "Field map was null.", new Object[0]);
                }
                for (Map.Entry entry : map.entrySet()) {
                    String str = (String) entry.getKey();
                    if (str == null) {
                        throw vy0.K(method, i, "Field map contained null key.", new Object[0]);
                    }
                    Object value = entry.getValue();
                    if (value == null) {
                        throw vy0.K(method, i, hz1.m("Field map contained null value for key '", str, "'."), new Object[0]);
                    }
                    String string = value.toString();
                    if (string == null) {
                        throw vy0.K(method, i, "Field map value '" + value + "' converted to null by " + qk.class.getName() + " for key '" + str + "'.", new Object[0]);
                    }
                    zm1Var.a(str, string, z);
                }
                return;
            case 1:
                Map map2 = (Map) obj;
                if (map2 == null) {
                    throw vy0.K(method, i, "Header map was null.", new Object[0]);
                }
                for (Map.Entry entry2 : map2.entrySet()) {
                    String str2 = (String) entry2.getKey();
                    if (str2 == null) {
                        throw vy0.K(method, i, "Header map contained null key.", new Object[0]);
                    }
                    Object value2 = entry2.getValue();
                    if (value2 == null) {
                        throw vy0.K(method, i, hz1.m("Header map contained null value for key '", str2, "'."), new Object[0]);
                    }
                    zm1Var.b(str2, value2.toString(), z);
                }
                return;
            default:
                Map map3 = (Map) obj;
                if (map3 == null) {
                    throw vy0.K(method, i, "Query map was null", new Object[0]);
                }
                for (Map.Entry entry3 : map3.entrySet()) {
                    String str3 = (String) entry3.getKey();
                    if (str3 == null) {
                        throw vy0.K(method, i, "Query map contained null key.", new Object[0]);
                    }
                    Object value3 = entry3.getValue();
                    if (value3 == null) {
                        throw vy0.K(method, i, hz1.m("Query map contained null value for key '", str3, "'."), new Object[0]);
                    }
                    String string2 = value3.toString();
                    if (string2 == null) {
                        throw vy0.K(method, i, "Query map value '" + value3 + "' converted to null by " + qk.class.getName() + " for key '" + str3 + "'.", new Object[0]);
                    }
                    zm1Var.d(str3, string2, z);
                }
                return;
        }
    }
}
