package defpackage;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import es.uma.seguridad.appbase.MainActivity;
import es.uma.seguridad.appbase.R;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public class q00 extends ob0 implements DialogInterface.OnCancelListener, DialogInterface.OnDismissListener {
    public Handler Z;
    public boolean i0;
    public Dialog k0;
    public boolean l0;
    public boolean m0;
    public boolean n0;
    public final y4 a0 = new y4(this, 3);
    public final n00 b0 = new n00(this);
    public final o00 c0 = new o00(this);
    public int d0 = 0;
    public int e0 = 0;
    public boolean f0 = true;
    public boolean g0 = true;
    public int h0 = -1;
    public final p1 j0 = new p1((Object) this, (byte) 13);
    public boolean o0 = false;

    @Override // defpackage.ob0
    public final void B(Bundle bundle) {
        Dialog dialog = this.k0;
        if (dialog != null) {
            Bundle bundleOnSaveInstanceState = dialog.onSaveInstanceState();
            bundleOnSaveInstanceState.putBoolean("android:dialogShowing", false);
            bundle.putBundle("android:savedDialogState", bundleOnSaveInstanceState);
        }
        int i = this.d0;
        if (i != 0) {
            bundle.putInt("android:style", i);
        }
        int i2 = this.e0;
        if (i2 != 0) {
            bundle.putInt("android:theme", i2);
        }
        boolean z = this.f0;
        if (!z) {
            bundle.putBoolean("android:cancelable", z);
        }
        boolean z2 = this.g0;
        if (!z2) {
            bundle.putBoolean("android:showsDialog", z2);
        }
        int i3 = this.h0;
        if (i3 != -1) {
            bundle.putInt("android:backStackId", i3);
        }
    }

    @Override // defpackage.ob0
    public final void C() {
        this.J = true;
        Dialog dialog = this.k0;
        if (dialog != null) {
            this.l0 = false;
            dialog.show();
            View decorView = this.k0.getWindow().getDecorView();
            decorView.getClass();
            decorView.setTag(R.id.view_tree_lifecycle_owner, this);
            decorView.setTag(R.id.view_tree_view_model_store_owner, this);
            decorView.setTag(R.id.view_tree_saved_state_registry_owner, this);
        }
    }

    @Override // defpackage.ob0
    public final void D() {
        this.J = true;
        Dialog dialog = this.k0;
        if (dialog != null) {
            dialog.hide();
        }
    }

    @Override // defpackage.ob0
    public final void E(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Bundle bundle2;
        super.E(layoutInflater, viewGroup, bundle);
        if (this.k0 == null || bundle == null || (bundle2 = bundle.getBundle("android:savedDialogState")) == null) {
            return;
        }
        this.k0.onRestoreInstanceState(bundle2);
    }

    public final void H(boolean z) {
        if (this.m0) {
            return;
        }
        this.m0 = true;
        this.n0 = false;
        Dialog dialog = this.k0;
        if (dialog != null) {
            dialog.setOnDismissListener(null);
            this.k0.dismiss();
            if (!z) {
                if (Looper.myLooper() == this.Z.getLooper()) {
                    onDismiss(this.k0);
                } else {
                    this.Z.post(this.a0);
                }
            }
        }
        this.l0 = true;
        if (this.h0 < 0) {
            pg pgVar = new pg(l());
            pgVar.o = true;
            pgVar.h(this);
            pgVar.e(true, true);
            return;
        }
        dc0 dc0VarL = l();
        int i = this.h0;
        if (i < 0) {
            dk.i(hz1.k("Bad id: ", i));
        } else {
            dc0VarL.x(new bc0(dc0VarL, i), true);
            this.h0 = -1;
        }
    }

    public Dialog I() {
        if (dc0.J(3)) {
            Log.d("FragmentManager", "onCreateDialog called for DialogFragment " + this);
        }
        return new pq(F(), this.e0);
    }

    @Override // defpackage.ob0
    public final d91 a() {
        return new p00(this, new p00(this));
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        if (this.l0) {
            return;
        }
        if (dc0.J(3)) {
            Log.d("FragmentManager", "onDismiss called for DialogFragment " + this);
        }
        H(true);
    }

    @Override // defpackage.ob0
    public final void s() {
        this.J = true;
    }

    @Override // defpackage.ob0
    public final void u(MainActivity mainActivity) {
        super.u(mainActivity);
        g21 g21Var = this.T;
        g21Var.getClass();
        g21.a("observeForever");
        p1 p1Var = this.j0;
        ew0 ew0Var = new ew0(g21Var, p1Var);
        gw0 gw0Var = (gw0) g21Var.b.a(p1Var, ew0Var);
        if (gw0Var instanceof fw0) {
            dk.i("Cannot add the same observer with different lifecycles");
            return;
        }
        if (gw0Var == null) {
            ew0Var.a(true);
        }
        if (this.n0) {
            return;
        }
        this.m0 = false;
    }

    @Override // defpackage.ob0
    public void v(Bundle bundle) {
        Bundle bundle2;
        this.J = true;
        Bundle bundle3 = this.g;
        if (bundle3 != null && (bundle2 = bundle3.getBundle("childFragmentManager")) != null) {
            this.A.W(bundle2);
            dc0 dc0Var = this.A;
            dc0Var.H = false;
            dc0Var.I = false;
            dc0Var.O.g = false;
            dc0Var.u(1);
        }
        dc0 dc0Var2 = this.A;
        if (dc0Var2.v < 1) {
            dc0Var2.H = false;
            dc0Var2.I = false;
            dc0Var2.O.g = false;
            dc0Var2.u(1);
        }
        this.Z = new Handler();
        this.g0 = this.D == 0;
        if (bundle != null) {
            this.d0 = bundle.getInt("android:style", 0);
            this.e0 = bundle.getInt("android:theme", 0);
            this.f0 = bundle.getBoolean("android:cancelable", true);
            this.g0 = bundle.getBoolean("android:showsDialog", this.g0);
            this.h0 = bundle.getInt("android:backStackId", -1);
        }
    }

    @Override // defpackage.ob0
    public final void w() {
        this.J = true;
        Dialog dialog = this.k0;
        if (dialog != null) {
            this.l0 = true;
            dialog.setOnDismissListener(null);
            this.k0.dismiss();
            if (!this.m0) {
                onDismiss(this.k0);
            }
            this.k0 = null;
            this.o0 = false;
        }
    }

    @Override // defpackage.ob0
    public final void x() {
        this.J = true;
        if (!this.n0 && !this.m0) {
            this.m0 = true;
        }
        this.T.e(this.j0);
    }

    @Override // defpackage.ob0
    public final LayoutInflater y(Bundle bundle) {
        LayoutInflater layoutInflaterY = super.y(bundle);
        boolean z = this.g0;
        if (z && !this.i0) {
            if (z && !this.o0) {
                try {
                    this.i0 = true;
                    Dialog dialogI = I();
                    this.k0 = dialogI;
                    if (this.g0) {
                        int i = this.d0;
                        if (i == 1 || i == 2) {
                            dialogI.requestWindowFeature(1);
                        } else if (i == 3) {
                            Window window = dialogI.getWindow();
                            if (window != null) {
                                window.addFlags(24);
                            }
                            dialogI.requestWindowFeature(1);
                        }
                        Context contextJ = j();
                        if (contextJ != null) {
                            this.k0.setOwnerActivity((Activity) contextJ);
                        }
                        this.k0.setCancelable(this.f0);
                        this.k0.setOnCancelListener(this.b0);
                        this.k0.setOnDismissListener(this.c0);
                        this.o0 = true;
                    } else {
                        this.k0 = null;
                    }
                    this.i0 = false;
                } catch (Throwable th) {
                    this.i0 = false;
                    throw th;
                }
            }
            if (dc0.J(2)) {
                Log.d("FragmentManager", "get layout inflater for DialogFragment " + this + " from dialog context");
            }
            Dialog dialog = this.k0;
            if (dialog != null) {
                return layoutInflaterY.cloneInContext(dialog.getContext());
            }
        } else if (dc0.J(2)) {
            String str = "getting layout inflater for DialogFragment " + this;
            if (!this.g0) {
                Log.d("FragmentManager", "mShowsDialog = false: ".concat(str));
                return layoutInflaterY;
            }
            Log.d("FragmentManager", "mCreatingDialog = true: ".concat(str));
        }
        return layoutInflaterY;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
    }
}
