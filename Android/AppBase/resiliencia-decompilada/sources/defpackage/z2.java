package defpackage;

import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteTransactionListener;
import android.os.CancellationSignal;
import es.uma.seguridad.appbase.modelo.EstadoUi;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class z2 implements zc0 {
    public final /* synthetic */ byte f;

    public /* synthetic */ z2(byte b) {
        this.f = b;
    }

    @Override // defpackage.zc0
    public final Object a() {
        Class<?> returnType;
        byte b = this.f;
        nc2 nc2Var = nc2.a;
        switch (b) {
            case 0:
                i0 i0Var = mk1.f;
                return Integer.valueOf(mk1.f.a().nextInt(2147418112) + 65536);
            case 1:
                k40 k40Var = mc.a;
                return az.a;
            case 2:
                k40 k40Var2 = mc.a;
                return o3.H;
            case 3:
                return new xy1(to1.b(1308617531));
            case 4:
                return null;
            case 5:
                return cp.d(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, -1, 65535);
            case 6:
                return null;
            case 7:
                ks.b("Unexpected call to default provider");
                throw new aq();
            case EstadoUi.Error.$stable /* 8 */:
                return Float.valueOf(1.0f);
            case 9:
                return Boolean.TRUE;
            case 10:
                try {
                    Method declaredMethod = SQLiteDatabase.class.getDeclaredMethod("getThreadSession", null);
                    declaredMethod.setAccessible(true);
                    return declaredMethod;
                } catch (Throwable unused) {
                    return null;
                }
            case 11:
                try {
                    Method method = (Method) qc0.h.getValue();
                    if (method == null || (returnType = method.getReturnType()) == null) {
                        return null;
                    }
                    Class cls = Integer.TYPE;
                    return returnType.getDeclaredMethod("beginTransaction", cls, SQLiteTransactionListener.class, cls, CancellationSignal.class);
                } catch (Throwable unused2) {
                    return null;
                }
            case 12:
                throw new IllegalStateException("CompositionLocal LocalHostDefaultProvider not present");
            case 13:
                k40 k40Var3 = gj0.a;
                return ey.a;
            case 14:
                return null;
            case ab1.f /* 15 */:
                return new h20(48.0f);
            case 16:
            case 17:
                return nc2Var;
            case 18:
                return yo0.b;
            case 19:
                return ro0.b;
            case 20:
                return oo0.b;
            case 21:
                return vo0.b;
            case 22:
                return ao0.b;
            case 23:
                return new mt0(0, 0);
            case 24:
                throw new IllegalStateException("CompositionLocal LocalLifecycleOwner not present");
            case 25:
                k40 k40Var4 = kw0.a;
                return o3.S;
            case 26:
                throw new IllegalStateException("CompositionLocal LocalSavedStateRegistryOwner not present");
            case 27:
                return Boolean.FALSE;
            case 28:
                return c11.a;
            default:
                return new pq1();
        }
    }
}
