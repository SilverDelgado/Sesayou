package defpackage;

import android.text.style.ClickableSpan;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class hr extends ClickableSpan {
    public final nv0 f;

    public hr(nv0 nv0Var) {
        this.f = nv0Var;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        this.f.getClass();
    }
}
