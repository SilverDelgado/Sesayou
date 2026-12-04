package defpackage;

import es.uma.seguridad.appbase.MainActivity;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class bq implements Runnable {
    public final /* synthetic */ byte f;
    public final /* synthetic */ MainActivity g;

    public /* synthetic */ bq(MainActivity mainActivity, byte b) {
        this.f = b;
        this.g = mainActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.f;
        MainActivity mainActivity = this.g;
        switch (b) {
            case 0:
                mq.j(mainActivity);
                break;
            default:
                mainActivity.invalidateOptionsMenu();
                break;
        }
    }
}
