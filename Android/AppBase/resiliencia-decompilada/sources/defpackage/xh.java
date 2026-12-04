package defpackage;

import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class xh implements Runnable {
    public final /* synthetic */ byte f;
    public final WeakReference g;

    public xh(gi giVar, byte b) {
        this.f = b;
        switch (b) {
            case 2:
                this.g = new WeakReference(giVar);
                break;
            default:
                this.g = new WeakReference(giVar);
                break;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.f;
        WeakReference weakReference = this.g;
        switch (b) {
            case 0:
                if (weakReference.get() != null) {
                    ((yh) weakReference.get()).R();
                }
                break;
            case 1:
                if (weakReference.get() != null) {
                    ((gi) weakReference.get()).n = false;
                }
                break;
            default:
                if (weakReference.get() != null) {
                    ((gi) weakReference.get()).o = false;
                }
                break;
        }
    }

    public xh(yh yhVar) {
        this.f = (byte) 0;
        this.g = new WeakReference(yhVar);
    }
}
