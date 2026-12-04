package defpackage;

import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.widget.ListAdapter;
import androidx.appcompat.app.AlertController$RecycleListView;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class sd implements yd, DialogInterface.OnClickListener {
    public n3 f;
    public td g;
    public CharSequence h;
    public final /* synthetic */ zd i;

    public sd(zd zdVar) {
        this.i = zdVar;
    }

    @Override // defpackage.yd
    public final boolean a() {
        n3 n3Var = this.f;
        if (n3Var != null) {
            return n3Var.isShowing();
        }
        return false;
    }

    @Override // defpackage.yd
    public final int b() {
        return 0;
    }

    @Override // defpackage.yd
    public final Drawable d() {
        return null;
    }

    @Override // defpackage.yd
    public final void dismiss() {
        n3 n3Var = this.f;
        if (n3Var != null) {
            n3Var.dismiss();
            this.f = null;
        }
    }

    @Override // defpackage.yd
    public final void f(CharSequence charSequence) {
        this.h = charSequence;
    }

    @Override // defpackage.yd
    public final void g(Drawable drawable) {
        Log.e("AppCompatSpinner", "Cannot set popup background for MODE_DIALOG, ignoring");
    }

    @Override // defpackage.yd
    public final void j(int i) {
        Log.e("AppCompatSpinner", "Cannot set vertical offset for MODE_DIALOG, ignoring");
    }

    @Override // defpackage.yd
    public final void k(int i) {
        Log.e("AppCompatSpinner", "Cannot set horizontal (original) offset for MODE_DIALOG, ignoring");
    }

    @Override // defpackage.yd
    public final void l(int i) {
        Log.e("AppCompatSpinner", "Cannot set horizontal offset for MODE_DIALOG, ignoring");
    }

    @Override // defpackage.yd
    public final void m(int i, int i2) {
        if (this.g == null) {
            return;
        }
        zd zdVar = this.i;
        m3 m3Var = new m3(zdVar.getPopupContext());
        i3 i3Var = (i3) m3Var.c;
        CharSequence charSequence = this.h;
        if (charSequence != null) {
            i3Var.d = charSequence;
        }
        td tdVar = this.g;
        int selectedItemPosition = zdVar.getSelectedItemPosition();
        i3Var.i = tdVar;
        i3Var.j = this;
        i3Var.m = selectedItemPosition;
        i3Var.l = true;
        n3 n3VarC = m3Var.c();
        this.f = n3VarC;
        AlertController$RecycleListView alertController$RecycleListView = n3VarC.h.e;
        alertController$RecycleListView.setTextDirection(i);
        alertController$RecycleListView.setTextAlignment(i2);
        this.f.show();
    }

    @Override // defpackage.yd
    public final int n() {
        return 0;
    }

    @Override // defpackage.yd
    public final CharSequence o() {
        return this.h;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        zd zdVar = this.i;
        zdVar.setSelection(i);
        if (zdVar.getOnItemClickListener() != null) {
            zdVar.performItemClick(null, i, this.g.getItemId(i));
        }
        dismiss();
    }

    @Override // defpackage.yd
    public final void p(ListAdapter listAdapter) {
        this.g = (td) listAdapter;
    }
}
