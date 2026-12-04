package defpackage;

import android.os.Bundle;
import es.uma.seguridad.appbase.MainActivity;
import java.util.ArrayList;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class gq {
    public final /* synthetic */ byte a;
    public final /* synthetic */ MainActivity b;

    public /* synthetic */ gq(MainActivity mainActivity, byte b) {
        this.a = b;
        this.b = mainActivity;
    }

    public final void a(mq mqVar) {
        byte b = this.a;
        MainActivity mainActivity = this.b;
        switch (b) {
            case 0:
                mqVar.getClass();
                Bundle bundleJ = ((c81) mainActivity.i.h).j("android:support:activity-result");
                if (bundleJ != null) {
                    kq kqVar = mainActivity.m;
                    LinkedHashMap linkedHashMap = kqVar.b;
                    LinkedHashMap linkedHashMap2 = kqVar.a;
                    Bundle bundle = kqVar.g;
                    ArrayList<Integer> integerArrayList = bundleJ.getIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS");
                    ArrayList<String> stringArrayList = bundleJ.getStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS");
                    if (stringArrayList != null && integerArrayList != null) {
                        ArrayList<String> stringArrayList2 = bundleJ.getStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS");
                        if (stringArrayList2 != null) {
                            kqVar.d.addAll(stringArrayList2);
                        }
                        Bundle bundle2 = bundleJ.getBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT");
                        if (bundle2 != null) {
                            bundle.putAll(bundle2);
                        }
                        int size = stringArrayList.size();
                        for (int i = 0; i < size; i++) {
                            String str = stringArrayList.get(i);
                            if (linkedHashMap.containsKey(str)) {
                                Integer num = (Integer) linkedHashMap.remove(str);
                                if (!bundle.containsKey(str)) {
                                    wa2.e(linkedHashMap2).remove(num);
                                }
                            }
                            Integer num2 = integerArrayList.get(i);
                            num2.getClass();
                            int iIntValue = num2.intValue();
                            String str2 = stringArrayList.get(i);
                            str2.getClass();
                            String str3 = str2;
                            linkedHashMap2.put(Integer.valueOf(iIntValue), str3);
                            kqVar.b.put(str3, Integer.valueOf(iIntValue));
                        }
                        break;
                    }
                }
                break;
            default:
                qb0 qb0Var = (qb0) mainActivity.z.g;
                qb0Var.I.b(qb0Var, qb0Var, null);
                break;
        }
    }
}
