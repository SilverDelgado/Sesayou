package defpackage;

import android.os.Bundle;
import es.uma.seguridad.appbase.MainActivity;
import java.util.ArrayList;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class fq implements lq1 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ MainActivity b;

    public /* synthetic */ fq(MainActivity mainActivity, byte b) {
        this.a = b;
        this.b = mainActivity;
    }

    @Override // defpackage.lq1
    public final Bundle a() {
        byte b = this.a;
        MainActivity mainActivity = this.b;
        switch (b) {
            case 0:
                Bundle bundle = new Bundle();
                kq kqVar = mainActivity.m;
                kqVar.getClass();
                LinkedHashMap linkedHashMap = kqVar.b;
                bundle.putIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS", new ArrayList<>(linkedHashMap.values()));
                bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS", new ArrayList<>(linkedHashMap.keySet()));
                bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS", new ArrayList<>(kqVar.d));
                bundle.putBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT", new Bundle(kqVar.g));
                return bundle;
        }
        while (MainActivity.k(((qb0) mainActivity.z.g).I)) {
        }
        mainActivity.A.d(hu0.ON_STOP);
        return new Bundle();
    }
}
