package defpackage;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import es.uma.seguridad.appbase.MainActivity;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class cq implements zc0 {
    public final /* synthetic */ byte f;
    public final /* synthetic */ MainActivity g;

    public /* synthetic */ cq(MainActivity mainActivity, byte b) {
        this.f = b;
        this.g = mainActivity;
    }

    @Override // defpackage.zc0
    public final Object a() {
        byte b = this.f;
        byte b2 = 0;
        MainActivity mainActivity = this.g;
        switch (b) {
            case 0:
                mainActivity.reportFullyDrawn();
                return nc2.a;
            case 1:
                return new yc0(mainActivity.k, new cq(mainActivity, b2));
            case 2:
                d10 d10Var = new d10();
                mainActivity.a().e(d10Var);
                return d10Var;
            case 3:
                return new pq1(mainActivity.getApplication(), mainActivity, mainActivity.getIntent() != null ? mainActivity.getIntent().getExtras() : null);
            default:
                u81 u81Var = new u81(new bq(mainActivity, b2));
                if (Build.VERSION.SDK_INT >= 33) {
                    if (sm.d(Looper.myLooper(), Looper.getMainLooper())) {
                        mainActivity.f.a(new dq(u81Var, mainActivity));
                    } else {
                        new Handler(Looper.getMainLooper()).post(new t5(mainActivity, u81Var, (byte) 1));
                    }
                }
                return u81Var;
        }
    }
}
