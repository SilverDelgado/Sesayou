package defpackage;

import android.app.Application;
import es.uma.seguridad.appbase.modelo.EstadoUi;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public class v22 implements n2, hw, xw {
    public static v22 g;
    public final /* synthetic */ byte f;

    public /* synthetic */ v22(byte b) {
        this.f = b;
    }

    public boolean a(CharSequence charSequence) {
        return false;
    }

    public String toString() {
        switch (this.f) {
            case 7:
                int iHashCode = hashCode();
                yi.i(16);
                String string = Integer.toString(iHashCode, 16);
                string.getClass();
                return "CreationExtras.Key@" + string + "<" + bm1.a(Application.class).c() + ">";
            case EstadoUi.Error.$stable /* 8 */:
                int iHashCode2 = hashCode();
                yi.i(16);
                String string2 = Integer.toString(iHashCode2, 16);
                string2.getClass();
                return "CreationExtras.Key@" + string2 + "<" + bm1.a(String.class).c() + ">";
            default:
                return super.toString();
        }
    }
}
