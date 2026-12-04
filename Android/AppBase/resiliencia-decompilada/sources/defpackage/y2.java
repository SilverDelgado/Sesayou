package defpackage;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import es.uma.seguridad.appbase.MainActivity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class y2 extends to1 {
    public final /* synthetic */ byte o;

    public /* synthetic */ y2(byte b) {
        this.o = b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.to1
    public x2 A(MainActivity mainActivity, Intent intent) {
        switch (this.o) {
            case 0:
                String[] strArr = (String[]) intent;
                if (strArr.length == 0) {
                    return new x2(u50.f);
                }
                for (String str : strArr) {
                    if (str == null) {
                        throw new NullPointerException("permission must be non-null");
                    }
                    if (((Build.VERSION.SDK_INT >= 33 || !TextUtils.equals("android.permission.POST_NOTIFICATIONS", str)) ? mainActivity.checkPermission(str, Process.myPid(), Process.myUid()) : new g71(mainActivity).a.areNotificationsEnabled() ? 0 : -1) != 0) {
                        return null;
                    }
                }
                int iJ = qy0.J(strArr.length);
                if (iJ < 16) {
                    iJ = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(iJ);
                for (String str2 : strArr) {
                    linkedHashMap.put(str2, Boolean.TRUE);
                }
                return new x2(linkedHashMap);
            default:
                return super.A(mainActivity, intent);
        }
    }

    @Override // defpackage.to1
    public final Object L(Intent intent, int i) {
        switch (this.o) {
            case 0:
                if (i == -1 && intent != null) {
                    String[] stringArrayExtra = intent.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
                    int[] intArrayExtra = intent.getIntArrayExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS");
                    if (intArrayExtra != null && stringArrayExtra != null) {
                        ArrayList arrayList = new ArrayList(intArrayExtra.length);
                        for (int i2 : intArrayExtra) {
                            arrayList.add(Boolean.valueOf(i2 == 0));
                        }
                        ArrayList arrayListJ0 = kf.j0(stringArrayExtra);
                        Iterator it = arrayListJ0.iterator();
                        Iterator it2 = arrayList.iterator();
                        ArrayList arrayList2 = new ArrayList(Math.min(po.X(arrayListJ0, 10), po.X(arrayList, 10)));
                        while (it.hasNext() && it2.hasNext()) {
                            arrayList2.add(new ic1(it.next(), it2.next()));
                        }
                        return qy0.K(arrayList2);
                    }
                }
                return u50.f;
            case 1:
                return new w2(intent, i);
            default:
                return new w2(intent, i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.to1
    public final Intent v(MainActivity mainActivity, Intent intent) {
        Bundle bundleExtra;
        switch (this.o) {
            case 0:
                Intent intentPutExtra = new Intent("androidx.activity.result.contract.action.REQUEST_PERMISSIONS").putExtra("androidx.activity.result.contract.extra.PERMISSIONS", (String[]) intent);
                intentPutExtra.getClass();
                return intentPutExtra;
            case 1:
                return intent;
            default:
                hm0 hm0Var = (hm0) intent;
                Intent intent2 = new Intent("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST");
                Intent intent3 = hm0Var.g;
                if (intent3 != null && (bundleExtra = intent3.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) != null) {
                    intent2.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundleExtra);
                    intent3.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
                    if (intent3.getBooleanExtra("androidx.fragment.extra.ACTIVITY_OPTIONS_BUNDLE", false)) {
                        hm0Var = new hm0(hm0Var.f, null, hm0Var.h, hm0Var.i);
                    }
                }
                intent2.putExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST", hm0Var);
                if (dc0.J(2)) {
                    Log.v("FragmentManager", "CreateIntent created the following intent: " + intent2);
                }
                return intent2;
        }
    }
}
