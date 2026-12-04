package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.os.Looper;
import android.provider.Settings;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class x01 implements w01 {
    public final Context f;
    public ev g;
    public final fd1 h = new fd1(1.0f);
    public pz1 i;

    public x01(Context context) {
        this.f = context;
    }

    @Override // defpackage.iw
    public final iw F(hw hwVar) {
        return d91.E(this, hwVar);
    }

    @Override // defpackage.w01
    public final float G() {
        gv gvVar;
        xz1 xz1Var;
        if (this.i == null) {
            Context context = this.f;
            x21 x21Var = ki2.a;
            synchronized (x21Var) {
                try {
                    Object objG = x21Var.g(context);
                    gvVar = null;
                    if (objG == null) {
                        ContentResolver contentResolver = context.getContentResolver();
                        Uri uriFor = Settings.Global.getUriFor("animator_duration_scale");
                        ik ikVarA = p5.a(-1, 6, null);
                        gh1 gh1Var = new gh1(new ji2(contentResolver, uriFor, new dx(ikVarA, qk.x(Looper.getMainLooper())), ikVarA, context, null), (byte) 4);
                        s12 s12Var = new s12(null);
                        uy uyVar = l10.a;
                        objG = p5.Y(gh1Var, new ev(d91.M(s12Var, cy0.a)), new vz1(), Float.valueOf(Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f)));
                        x21Var.n(context, objG);
                    }
                    xz1Var = (xz1) objG;
                } catch (Throwable th) {
                    throw th;
                }
            }
            this.h.h(((Number) xz1Var.getValue()).floatValue());
            ev evVar = this.g;
            if (evVar == null) {
                dk.t("MotionDurationScale scale factor requested before recomposer loop start");
                return 0.0f;
            }
            this.i = wi2.v(evVar, null, new i(xz1Var, this, gvVar, (byte) 14), 3);
        }
        return this.h.g();
    }

    @Override // defpackage.iw
    public final iw q(iw iwVar) {
        return d91.M(this, iwVar);
    }

    @Override // defpackage.iw
    public final gw u(hw hwVar) {
        return d91.w(this, hwVar);
    }

    @Override // defpackage.iw
    public final Object y(od0 od0Var, Object obj) {
        return od0Var.g(obj, this);
    }
}
