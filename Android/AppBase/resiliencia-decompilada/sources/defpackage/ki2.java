package defpackage;

import android.view.View;
import es.uma.seguridad.appbase.R;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ki2 {
    public static final x21 a;

    static {
        long[] jArr = ir1.a;
        a = new x21();
    }

    public static final ns a(View view) {
        Object tag = view.getTag(R.id.androidx_compose_ui_view_composition_context);
        if (tag instanceof ns) {
            return (ns) tag;
        }
        return null;
    }
}
