package defpackage;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import es.uma.seguridad.appbase.MainActivity;
import es.uma.seguridad.appbase.R;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public class w70 extends q00 {
    public final Handler p0 = new Handler(Looper.getMainLooper());
    public final y4 q0 = new y4(this, 5);
    public gi r0;
    public int s0;
    public int t0;
    public ImageView u0;
    public TextView v0;

    @Override // defpackage.ob0
    public final void A() {
        this.J = true;
        gi giVar = this.r0;
        giVar.w = 0;
        giVar.f(1);
        gi giVar2 = this.r0;
        String strM = m(R.string.fingerprint_dialog_touch_sensor);
        g21 g21Var = giVar2.y;
        if (g21Var == null) {
            g21Var = new g21();
            giVar2.y = g21Var;
        }
        gi.h(g21Var, strM);
    }

    @Override // defpackage.q00
    public final Dialog I() {
        m3 m3Var = new m3(F());
        ci ciVar = this.r0.d;
        String strM = null;
        String str = ciVar != null ? ciVar.a : null;
        i3 i3Var = (i3) m3Var.c;
        i3Var.d = str;
        View viewInflate = LayoutInflater.from(i3Var.a).inflate(R.layout.fingerprint_dialog_layout, (ViewGroup) null);
        TextView textView = (TextView) viewInflate.findViewById(R.id.fingerprint_subtitle);
        if (textView != null) {
            ci ciVar2 = this.r0.d;
            String str2 = ciVar2 != null ? ciVar2.b : null;
            if (TextUtils.isEmpty(str2)) {
                textView.setVisibility(8);
            } else {
                textView.setVisibility(0);
                textView.setText(str2);
            }
        }
        TextView textView2 = (TextView) viewInflate.findViewById(R.id.fingerprint_description);
        if (textView2 != null) {
            this.r0.getClass();
            if (TextUtils.isEmpty(null)) {
                textView2.setVisibility(8);
            } else {
                textView2.setVisibility(0);
                textView2.setText((CharSequence) null);
            }
        }
        this.u0 = (ImageView) viewInflate.findViewById(R.id.fingerprint_icon);
        this.v0 = (TextView) viewInflate.findViewById(R.id.fingerprint_error);
        if (wa2.u(this.r0.e())) {
            strM = m(R.string.confirm_device_credential_password);
        } else {
            gi giVar = this.r0;
            String str3 = giVar.i;
            if (str3 != null) {
                strM = str3;
            } else if (giVar.d != null) {
                strM = "Cancelar";
            }
        }
        fi fiVar = new fi(this);
        i3Var.f = strM;
        i3Var.g = fiVar;
        i3Var.k = viewInflate;
        n3 n3VarC = m3Var.c();
        n3VarC.setCanceledOnTouchOutside(false);
        return n3VarC;
    }

    public final int J(int i) {
        Context contextJ = j();
        MainActivity mainActivityH = h();
        if (contextJ == null || mainActivityH == null) {
            Log.w("FingerprintFragment", "Unable to get themed color. Context or activity is null.");
            return 0;
        }
        TypedValue typedValue = new TypedValue();
        contextJ.getTheme().resolveAttribute(i, typedValue, true);
        TypedArray typedArrayObtainStyledAttributes = mainActivityH.obtainStyledAttributes(typedValue.data, new int[]{i});
        int color = typedArrayObtainStyledAttributes.getColor(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        return color;
    }

    @Override // defpackage.q00, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        gi giVar = this.r0;
        g21 g21Var = giVar.v;
        if (g21Var == null) {
            g21Var = new g21();
            giVar.v = g21Var;
        }
        gi.h(g21Var, Boolean.TRUE);
    }

    @Override // defpackage.q00, defpackage.ob0
    public final void v(Bundle bundle) {
        super.v(bundle);
        MainActivity mainActivityH = h();
        if (mainActivityH != null) {
            kf2 kf2VarF = mainActivityH.f();
            if2 if2VarJ = t61.j(mainActivityH);
            yw ywVarI = t61.i(mainActivityH);
            if2VarJ.getClass();
            ywVarI.getClass();
            a4 a4Var = new a4(kf2VarF, if2VarJ, ywVarI);
            tn tnVarA = bm1.a(gi.class);
            String strB = tnVarA.b();
            if (strB == null) {
                dk.i("Local and anonymous classes can not be ViewModels");
                return;
            }
            gi giVar = (gi) a4Var.w(tnVarA, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strB));
            this.r0 = giVar;
            g21 g21Var = giVar.x;
            if (g21Var == null) {
                g21Var = new g21();
                giVar.x = g21Var;
            }
            g21Var.d(this, new t70(this, (byte) 0));
            gi giVar2 = this.r0;
            g21 g21Var2 = giVar2.y;
            if (g21Var2 == null) {
                g21Var2 = new g21();
                giVar2.y = g21Var2;
            }
            g21Var2.d(this, new t70(this, (byte) 1));
        }
        this.s0 = J(v70.a());
        this.t0 = J(android.R.attr.textColorSecondary);
    }

    @Override // defpackage.ob0
    public final void z() {
        this.J = true;
        this.p0.removeCallbacksAndMessages(null);
    }
}
