package defpackage;

import androidx.appcompat.widget.ActionBarContextView;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class d implements sf2 {
    public boolean a = false;
    public byte b;
    public final /* synthetic */ ActionBarContextView c;

    public d(ActionBarContextView actionBarContextView) {
        this.c = actionBarContextView;
    }

    @Override // defpackage.sf2
    public final void a() {
        if (this.a) {
            return;
        }
        ActionBarContextView actionBarContextView = this.c;
        actionBarContextView.k = null;
        super/*android.view.View*/.setVisibility(this.b);
    }

    @Override // defpackage.sf2
    public final void b() {
        this.a = true;
    }

    @Override // defpackage.sf2
    public final void c() {
        super/*android.view.View*/.setVisibility(0);
        this.a = false;
    }
}
