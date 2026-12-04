package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import android.view.Window;
import java.util.ArrayList;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class u41 implements kd0 {
    public final /* synthetic */ byte f;
    public final /* synthetic */ Context g;

    public /* synthetic */ u41(Context context, byte b) {
        this.f = b;
        this.g = context;
    }

    @Override // defpackage.kd0
    public final Object k(Object obj) {
        Bundle bundle;
        Activity activity;
        byte b = this.f;
        Context baseContext = this.g;
        switch (b) {
            case 0:
                Bundle bundle2 = (Bundle) obj;
                t41 t41VarR = tx.R(baseContext);
                if (bundle2 != null) {
                    bundle2.setClassLoader(t41VarR.a.getClassLoader());
                }
                e41 e41Var = t41VarR.b;
                LinkedHashMap linkedHashMap = e41Var.m;
                if (bundle2 != null) {
                    if (bundle2.containsKey("android-support-nav:controller:navigatorState")) {
                        bundle = bundle2.getBundle("android-support-nav:controller:navigatorState");
                        if (bundle == null) {
                            oa1.p("android-support-nav:controller:navigatorState");
                            throw null;
                        }
                    } else {
                        bundle = null;
                    }
                    e41Var.d = bundle;
                    e41Var.e = bundle2.containsKey("android-support-nav:controller:backStack") ? (Bundle[]) na1.g("android-support-nav:controller:backStack", bundle2).toArray(new Bundle[0]) : null;
                    linkedHashMap.clear();
                    if (bundle2.containsKey("android-support-nav:controller:backStackDestIds") && bundle2.containsKey("android-support-nav:controller:backStackIds")) {
                        int[] intArray = bundle2.getIntArray("android-support-nav:controller:backStackDestIds");
                        if (intArray == null) {
                            oa1.p("android-support-nav:controller:backStackDestIds");
                            throw null;
                        }
                        ArrayList<String> stringArrayList = bundle2.getStringArrayList("android-support-nav:controller:backStackIds");
                        if (stringArrayList == null) {
                            oa1.p("android-support-nav:controller:backStackIds");
                            throw null;
                        }
                        int length = intArray.length;
                        int i = 0;
                        int i2 = 0;
                        while (i < length) {
                            int i3 = i2 + 1;
                            e41Var.l.put(Integer.valueOf(intArray[i]), !sm.d(stringArrayList.get(i2), "") ? stringArrayList.get(i2) : null);
                            i++;
                            i2 = i3;
                        }
                    }
                    if (bundle2.containsKey("android-support-nav:controller:backStackStates")) {
                        ArrayList<String> stringArrayList2 = bundle2.getStringArrayList("android-support-nav:controller:backStackStates");
                        if (stringArrayList2 == null) {
                            oa1.p("android-support-nav:controller:backStackStates");
                            throw null;
                        }
                        int size = stringArrayList2.size();
                        int i4 = 0;
                        while (i4 < size) {
                            String str = stringArrayList2.get(i4);
                            i4++;
                            String str2 = str;
                            if (bundle2.containsKey("android-support-nav:controller:backStackStates:" + str2)) {
                                ArrayList arrayListG = na1.g("android-support-nav:controller:backStackStates:" + str2, bundle2);
                                ze zeVar = new ze(arrayListG.size());
                                int size2 = arrayListG.size();
                                int i5 = 0;
                                while (i5 < size2) {
                                    Object obj2 = arrayListG.get(i5);
                                    i5++;
                                    zeVar.addLast(new z31((Bundle) obj2));
                                }
                                linkedHashMap.put(str2, zeVar);
                            }
                        }
                    }
                }
                if (bundle2 != null) {
                    boolean z = bundle2.getBoolean("android-support-nav:controller:deepLinkHandled", false);
                    Boolean boolValueOf = (z || !bundle2.getBoolean("android-support-nav:controller:deepLinkHandled", true)) ? Boolean.valueOf(z) : null;
                    t41VarR.e = boolValueOf != null ? boolValueOf.booleanValue() : false;
                }
                return t41VarR;
            default:
                ((r10) obj).getClass();
                while (true) {
                    if (!(baseContext instanceof ContextWrapper)) {
                        activity = null;
                    } else if (baseContext instanceof Activity) {
                        activity = (Activity) baseContext;
                    } else {
                        baseContext = ((ContextWrapper) baseContext).getBaseContext();
                        baseContext.getClass();
                    }
                }
                Window window = activity != null ? activity.getWindow() : null;
                if (window != null) {
                    window.setFlags(8192, 8192);
                }
                return new g6(window, (byte) 10);
        }
    }
}
