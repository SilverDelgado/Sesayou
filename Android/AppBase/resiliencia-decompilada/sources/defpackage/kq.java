package defpackage;

import android.content.Intent;
import android.content.IntentSender;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.text.TextUtils;
import es.uma.seguridad.appbase.MainActivity;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class kq {
    public final LinkedHashMap a = new LinkedHashMap();
    public final LinkedHashMap b = new LinkedHashMap();
    public final LinkedHashMap c = new LinkedHashMap();
    public final ArrayList d = new ArrayList();
    public final transient LinkedHashMap e = new LinkedHashMap();
    public final LinkedHashMap f = new LinkedHashMap();
    public final Bundle g = new Bundle();
    public final /* synthetic */ MainActivity h;

    public kq(MainActivity mainActivity) {
        this.h = mainActivity;
    }

    public final boolean a(int i, int i2, Intent intent) {
        String str = (String) this.a.get(Integer.valueOf(i));
        if (str == null) {
            return false;
        }
        a3 a3Var = (a3) this.e.get(str);
        if ((a3Var != null ? a3Var.a : null) != null) {
            ArrayList arrayList = this.d;
            if (arrayList.contains(str)) {
                a3Var.a.a(a3Var.b.L(intent, i2));
                arrayList.remove(str);
                return true;
            }
        }
        this.f.remove(str);
        this.g.putParcelable(str, new w2(intent, i2));
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b(final int i, to1 to1Var, Intent intent) {
        Bundle bundleExtra;
        final int i2;
        MainActivity mainActivity = this.h;
        final x2 x2VarA = to1Var.A(mainActivity, intent);
        Object[] objArr = 0;
        if (x2VarA != null) {
            Handler handler = new Handler(Looper.getMainLooper());
            final Object[] objArr2 = objArr == true ? 1 : 0;
            handler.post(new Runnable(this) { // from class: jq
                public final /* synthetic */ kq g;

                {
                    this.g = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b = objArr2;
                    Object obj = x2VarA;
                    int i3 = i;
                    kq kqVar = this.g;
                    switch (b) {
                        case 0:
                            Object obj2 = ((x2) obj).a;
                            String str = (String) kqVar.a.get(Integer.valueOf(i3));
                            if (str != null) {
                                a3 a3Var = (a3) kqVar.e.get(str);
                                if ((a3Var != null ? a3Var.a : null) != null) {
                                    ub0 ub0Var = a3Var.a;
                                    if (kqVar.d.remove(str)) {
                                        ub0Var.a(obj2);
                                    }
                                } else {
                                    kqVar.g.remove(str);
                                    kqVar.f.put(str, obj2);
                                }
                                break;
                            }
                            break;
                        default:
                            kqVar.a(i3, 0, new Intent().setAction("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.SEND_INTENT_EXCEPTION", (IntentSender.SendIntentException) obj));
                            break;
                    }
                }
            });
            return;
        }
        Intent intentV = to1Var.v(mainActivity, intent);
        if (intentV.getExtras() != null) {
            Bundle extras = intentV.getExtras();
            extras.getClass();
            if (extras.getClassLoader() == null) {
                intentV.setExtrasClassLoader(mainActivity.getClassLoader());
            }
        }
        if (intentV.hasExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) {
            bundleExtra = intentV.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
            intentV.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
        } else {
            bundleExtra = null;
        }
        Bundle bundle = bundleExtra;
        if ("androidx.activity.result.contract.action.REQUEST_PERMISSIONS".equals(intentV.getAction())) {
            String[] stringArrayExtra = intentV.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
            if (stringArrayExtra == null) {
                stringArrayExtra = new String[0];
            }
            HashSet hashSet = new HashSet();
            for (int i3 = 0; i3 < stringArrayExtra.length; i3++) {
                if (TextUtils.isEmpty(stringArrayExtra[i3])) {
                    dk.i(hz1.p(new StringBuilder("Permission request for permissions "), Arrays.toString(stringArrayExtra), " must not contain null or empty values"));
                    return;
                }
                if (Build.VERSION.SDK_INT < 33 && TextUtils.equals(stringArrayExtra[i3], "android.permission.POST_NOTIFICATIONS")) {
                    hashSet.add(Integer.valueOf(i3));
                }
            }
            int size = hashSet.size();
            String[] strArr = size > 0 ? new String[stringArrayExtra.length - size] : stringArrayExtra;
            if (size > 0) {
                if (size == stringArrayExtra.length) {
                    return;
                }
                int i4 = 0;
                for (int i5 = 0; i5 < stringArrayExtra.length; i5++) {
                    if (!hashSet.contains(Integer.valueOf(i5))) {
                        strArr[i4] = stringArrayExtra[i5];
                        i4++;
                    }
                }
            }
            mainActivity.requestPermissions(stringArrayExtra, i);
            return;
        }
        if (!"androidx.activity.result.contract.action.INTENT_SENDER_REQUEST".equals(intentV.getAction())) {
            mainActivity.startActivityForResult(intentV, i, bundle);
            return;
        }
        hm0 hm0Var = (hm0) intentV.getParcelableExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST");
        try {
            hm0Var.getClass();
            i2 = i;
            try {
                mainActivity.startIntentSenderForResult(hm0Var.f, i2, hm0Var.g, hm0Var.h, hm0Var.i, 0, bundle);
            } catch (IntentSender.SendIntentException e) {
                e = e;
                final IntentSender.SendIntentException sendIntentException = e;
                final byte b = 1;
                new Handler(Looper.getMainLooper()).post(new Runnable(this) { // from class: jq
                    public final /* synthetic */ kq g;

                    {
                        this.g = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = b;
                        Object obj = sendIntentException;
                        int i6 = i2;
                        kq kqVar = this.g;
                        switch (b2) {
                            case 0:
                                Object obj2 = ((x2) obj).a;
                                String str = (String) kqVar.a.get(Integer.valueOf(i6));
                                if (str != null) {
                                    a3 a3Var = (a3) kqVar.e.get(str);
                                    if ((a3Var != null ? a3Var.a : null) != null) {
                                        ub0 ub0Var = a3Var.a;
                                        if (kqVar.d.remove(str)) {
                                            ub0Var.a(obj2);
                                        }
                                    } else {
                                        kqVar.g.remove(str);
                                        kqVar.f.put(str, obj2);
                                    }
                                    break;
                                }
                                break;
                            default:
                                kqVar.a(i6, 0, new Intent().setAction("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.SEND_INTENT_EXCEPTION", (IntentSender.SendIntentException) obj));
                                break;
                        }
                    }
                });
            }
        } catch (IntentSender.SendIntentException e2) {
            e = e2;
            i2 = i;
        }
    }

    public final ke c(String str, to1 to1Var, ub0 ub0Var) {
        Number number;
        Integer numValueOf;
        LinkedHashMap linkedHashMap;
        LinkedHashMap linkedHashMap2 = this.b;
        Object objB = null;
        byte b = 1;
        if (((Integer) linkedHashMap2.get(str)) == null) {
            z2 z2Var = new z2((byte) 0);
            Iterator it = new cu(new s70(z2Var, new rv1((Object) z2Var, (byte) 0), (byte) 1)).iterator();
            do {
                if (!it.hasNext()) {
                    h81.h("Sequence contains no element matching the predicate.");
                    return null;
                }
                number = (Number) it.next();
                numValueOf = Integer.valueOf(number.intValue());
                linkedHashMap = this.a;
            } while (linkedHashMap.containsKey(numValueOf));
            int iIntValue = number.intValue();
            linkedHashMap.put(Integer.valueOf(iIntValue), str);
            linkedHashMap2.put(str, Integer.valueOf(iIntValue));
        }
        this.e.put(str, new a3(ub0Var, to1Var));
        LinkedHashMap linkedHashMap3 = this.f;
        if (linkedHashMap3.containsKey(str)) {
            Object obj = linkedHashMap3.get(str);
            linkedHashMap3.remove(str);
            ub0Var.a(obj);
        }
        int i = Build.VERSION.SDK_INT;
        Bundle bundle = this.g;
        if (i >= 34) {
            objB = k1.b(str, bundle);
        } else {
            Parcelable parcelable = bundle.getParcelable(str);
            if (w2.class.isInstance(parcelable)) {
                objB = parcelable;
            }
        }
        w2 w2Var = (w2) objB;
        if (w2Var != null) {
            bundle.remove(str);
            ub0Var.a(to1Var.L(w2Var.g, w2Var.f));
        }
        return new ke(this, str, to1Var, b);
    }
}
