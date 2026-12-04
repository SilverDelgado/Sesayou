package defpackage;

import android.content.DialogInterface;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class nz0 implements DialogInterface.OnKeyListener, DialogInterface.OnClickListener, DialogInterface.OnDismissListener, zz0 {
    public mz0 f;
    public n3 g;
    public wv0 h;

    @Override // defpackage.zz0
    public final void b(mz0 mz0Var, boolean z) {
        n3 n3Var;
        if ((z || mz0Var == this.f) && (n3Var = this.g) != null) {
            n3Var.dismiss();
        }
    }

    @Override // defpackage.zz0
    public final boolean l(mz0 mz0Var) {
        return false;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        mz0 mz0Var = this.f;
        wv0 wv0Var = this.h;
        vv0 vv0Var = wv0Var.k;
        if (vv0Var == null) {
            vv0Var = new vv0(wv0Var);
            wv0Var.k = vv0Var;
        }
        mz0Var.q(vv0Var.getItem(i), null, 0);
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        this.h.b(this.f, true);
    }

    @Override // android.content.DialogInterface.OnKeyListener
    public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        Window window;
        View decorView;
        KeyEvent.DispatcherState keyDispatcherState;
        View decorView2;
        KeyEvent.DispatcherState keyDispatcherState2;
        mz0 mz0Var = this.f;
        if (i == 82 || i == 4) {
            if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                Window window2 = this.g.getWindow();
                if (window2 != null && (decorView2 = window2.getDecorView()) != null && (keyDispatcherState2 = decorView2.getKeyDispatcherState()) != null) {
                    keyDispatcherState2.startTracking(keyEvent, this);
                    return true;
                }
            } else if (keyEvent.getAction() == 1 && !keyEvent.isCanceled() && (window = this.g.getWindow()) != null && (decorView = window.getDecorView()) != null && (keyDispatcherState = decorView.getKeyDispatcherState()) != null && keyDispatcherState.isTracking(keyEvent)) {
                mz0Var.c(true);
                dialogInterface.dismiss();
                return true;
            }
        }
        return mz0Var.performShortcut(i, keyEvent, 0);
    }
}
