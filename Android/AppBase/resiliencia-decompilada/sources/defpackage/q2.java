package defpackage;

import android.content.Context;
import android.content.ContextWrapper;
import es.uma.seguridad.appbase.modelo.EstadoUi;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class q2 implements kd0 {
    public final /* synthetic */ byte f;

    public /* synthetic */ q2(int i, gt0 gt0Var) {
        this.f = (byte) 29;
    }

    @Override // defpackage.kd0
    public final Object k(Object obj) {
        z = false;
        boolean z = false;
        switch (this.f) {
            case 0:
                Context context = (Context) obj;
                context.getClass();
                if (context instanceof ContextWrapper) {
                    return ((ContextWrapper) context).getBaseContext();
                }
                return null;
            case 1:
                ((Long) obj).getClass();
                return nc2.a;
            case 2:
                return Boolean.valueOf(!(((tb) obj) instanceof tc1));
            case 3:
                return nc2.a;
            case 4:
                ((fr0) obj).a();
                return nc2.a;
            case 5:
                return nc2.a;
            case 6:
                return nc2.a;
            case 7:
                xe1 xe1Var = (xe1) obj;
                k40 k40Var = r5.b;
                xe1Var.getClass();
                if (((Context) p5.T(xe1Var, k40Var)).getPackageManager().hasSystemFeature("android.software.leanback")) {
                    return xj.b;
                }
                vj.a.getClass();
                return uj.c;
            case EstadoUi.Error.$stable /* 8 */:
                zu1.b((bv1) obj);
                return nc2.a;
            case 9:
                return nc2.a;
            case 10:
                ((aa2) obj).getClass();
                throw new ClassCastException();
            case 11:
                ((aa2) obj).getClass();
                throw new ClassCastException();
            case 12:
                return nc2.a;
            case 13:
                gw gwVar = (gw) obj;
                if (gwVar instanceof kw) {
                    return (kw) gwVar;
                }
                return null;
            case 14:
                return d60.a(qk.U(700, 6, null));
            case ab1.f /* 15 */:
                return d60.b(qk.U(700, 6, null));
            case 16:
                zu1.d((bv1) obj);
                return nc2.a;
            case 17:
                return nc2.a;
            case 18:
                synchronized (dy1.c) {
                    List list = dy1.i;
                    int size = list.size();
                    for (int i = 0; i < size; i++) {
                        ((kd0) list.get(i)).k(obj);
                    }
                }
                return nc2.a;
            case 19:
                return Boolean.valueOf(((Character) obj).charValue() == '-');
            case 20:
                return Boolean.valueOf(((Character) obj).charValue() == '-');
            case 21:
                char cCharValue = ((Character) obj).charValue();
                return Boolean.valueOf(cCharValue == 'T' || cCharValue == 't');
            case 22:
                return Boolean.valueOf(((Character) obj).charValue() == ':');
            case 23:
                return Boolean.valueOf(((Character) obj).charValue() == ':');
            case 24:
                char cCharValue2 = ((Character) obj).charValue();
                if ('0' <= cCharValue2 && cCharValue2 < ':') {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 25:
                un unVar = (un) obj;
                unVar.getClass();
                un.a(unVar, "JsonPrimitive", new ko0(new z2((byte) 18)));
                un.a(unVar, "JsonNull", new ko0(new z2((byte) 19)));
                un.a(unVar, "JsonLiteral", new ko0(new z2((byte) 20)));
                un.a(unVar, "JsonObject", new ko0(new z2((byte) 21)));
                un.a(unVar, "JsonArray", new ko0(new z2((byte) 22)));
                return nc2.a;
            case 26:
                Map.Entry entry = (Map.Entry) obj;
                entry.getClass();
                String str = (String) entry.getKey();
                go0 go0Var = (go0) entry.getValue();
                StringBuilder sb = new StringBuilder();
                n02.a(sb, str);
                sb.append(':');
                sb.append(go0Var);
                return sb.toString();
            case 27:
                return nc2.a;
            case 28:
                List list2 = (List) obj;
                return new mt0(((Number) list2.get(0)).intValue(), ((Number) list2.get(1)).intValue());
            default:
                return nc2.a;
        }
    }

    public /* synthetic */ q2(byte b) {
        this.f = b;
    }
}
