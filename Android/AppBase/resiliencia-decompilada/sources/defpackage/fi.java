package defpackage;

import android.content.DialogInterface;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class fi implements DialogInterface.OnClickListener {
    public final /* synthetic */ byte f = 0;
    public final Object g;

    public fi(gi giVar) {
        this.g = new WeakReference(giVar);
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        byte b = this.f;
        Object obj = this.g;
        switch (b) {
            case 0:
                WeakReference weakReference = (WeakReference) obj;
                if (weakReference.get() != null) {
                    ((gi) weakReference.get()).g(true);
                }
                break;
            default:
                ((w70) obj).r0.g(true);
                break;
        }
    }

    public fi(w70 w70Var) {
        this.g = w70Var;
    }
}
