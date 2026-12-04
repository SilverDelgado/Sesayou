package defpackage;

import android.content.DialogInterface;
import android.view.View;
import android.widget.AdapterView;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class h3 implements AdapterView.OnItemClickListener {
    public final /* synthetic */ l3 f;
    public final /* synthetic */ i3 g;

    public h3(i3 i3Var, l3 l3Var) {
        this.g = i3Var;
        this.f = l3Var;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        i3 i3Var = this.g;
        DialogInterface.OnClickListener onClickListener = i3Var.j;
        l3 l3Var = this.f;
        onClickListener.onClick(l3Var.b, i);
        if (i3Var.l) {
            return;
        }
        l3Var.b.dismiss();
    }
}
