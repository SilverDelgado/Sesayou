package defpackage;

import android.app.Activity;
import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
@u51("activity")
public class s2 extends v51 {
    public final Activity c;

    public s2(Context context) {
        context.getClass();
        for (Object obj : pv1.u(context, new q2((byte) 0))) {
            if (((Context) obj) instanceof Activity) {
                this.c = (Activity) obj;
            }
        }
        obj = null;
        this.c = (Activity) obj;
    }

    @Override // defpackage.v51
    public final k41 c(k41 k41Var) {
        throw new IllegalStateException(hz1.j(((r2) k41Var).g.b, "Destination ", " does not have an Intent set.").toString());
    }

    @Override // defpackage.v51
    public final boolean f() {
        Activity activity = this.c;
        if (activity == null) {
            return false;
        }
        activity.finish();
        return true;
    }
}
