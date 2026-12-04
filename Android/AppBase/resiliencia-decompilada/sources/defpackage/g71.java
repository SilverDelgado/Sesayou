package defpackage;

import android.app.NotificationManager;
import es.uma.seguridad.appbase.MainActivity;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class g71 {
    public final NotificationManager a;

    static {
        new HashSet();
    }

    public g71(MainActivity mainActivity) {
        this.a = (NotificationManager) mainActivity.getSystemService("notification");
    }
}
