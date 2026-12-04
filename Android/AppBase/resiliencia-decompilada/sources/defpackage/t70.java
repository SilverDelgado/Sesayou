package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.util.Log;
import android.widget.TextView;
import es.uma.seguridad.appbase.R;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class t70 implements s71 {
    public final /* synthetic */ byte f;
    public final /* synthetic */ w70 g;

    public /* synthetic */ t70(w70 w70Var, byte b) {
        this.f = b;
        this.g = w70Var;
    }

    @Override // defpackage.s71
    public final void c(Object obj) {
        byte b = this.f;
        w70 w70Var = this.g;
        switch (b) {
            case 0:
                Integer num = (Integer) obj;
                Handler handler = w70Var.p0;
                y4 y4Var = w70Var.q0;
                handler.removeCallbacks(y4Var);
                int iIntValue = num.intValue();
                if (w70Var.u0 != null) {
                    int i = w70Var.r0.w;
                    Context contextJ = w70Var.j();
                    Drawable drawable = null;
                    if (contextJ == null) {
                        Log.w("FingerprintFragment", "Unable to get asset. Context is null.");
                    } else {
                        int i2 = R.drawable.fingerprint_dialog_fp_icon;
                        if (i == 0 && iIntValue == 1) {
                            drawable = contextJ.getDrawable(i2);
                        } else {
                            if (i == 1 && iIntValue == 2) {
                                i2 = R.drawable.fingerprint_dialog_error;
                            } else if ((i == 2 && iIntValue == 1) || (i == 1 && iIntValue == 3)) {
                            }
                            drawable = contextJ.getDrawable(i2);
                        }
                    }
                    if (drawable != null) {
                        w70Var.u0.setImageDrawable(drawable);
                        if ((i != 0 || iIntValue != 1) && ((i == 1 && iIntValue == 2) || (i == 2 && iIntValue == 1))) {
                            u70.a(drawable);
                        }
                        w70Var.r0.w = iIntValue;
                    }
                }
                int iIntValue2 = num.intValue();
                TextView textView = w70Var.v0;
                if (textView != null) {
                    textView.setTextColor(iIntValue2 == 2 ? w70Var.s0 : w70Var.t0);
                }
                handler.postDelayed(y4Var, 2000L);
                break;
            default:
                CharSequence charSequence = (CharSequence) obj;
                Handler handler2 = w70Var.p0;
                y4 y4Var2 = w70Var.q0;
                handler2.removeCallbacks(y4Var2);
                TextView textView2 = w70Var.v0;
                if (textView2 != null) {
                    textView2.setText(charSequence);
                }
                handler2.postDelayed(y4Var2, 2000L);
                break;
        }
    }
}
