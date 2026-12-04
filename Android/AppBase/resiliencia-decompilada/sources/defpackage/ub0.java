package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class ub0 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dc0 b;

    public /* synthetic */ ub0(dc0 dc0Var, byte b) {
        this.a = b;
        this.b = dc0Var;
    }

    public final void a(Object obj) {
        byte b = this.a;
        dc0 dc0Var = this.b;
        switch (b) {
            case 0:
                Map map = (Map) obj;
                ArrayList arrayList = new ArrayList(map.values());
                int[] iArr = new int[arrayList.size()];
                for (int i = 0; i < arrayList.size(); i++) {
                    iArr[i] = ((Boolean) arrayList.get(i)).booleanValue() ? 0 : -1;
                }
                zb0 zb0Var = (zb0) dc0Var.F.pollFirst();
                if (zb0Var == null) {
                    Log.w("FragmentManager", "No permissions were requested for " + this);
                } else {
                    String str = zb0Var.f;
                    if (dc0Var.c.m(str) == null) {
                        Log.w("FragmentManager", "Permission request result delivered for unknown Fragment " + str);
                    }
                }
                break;
            case 1:
                w2 w2Var = (w2) obj;
                zb0 zb0Var2 = (zb0) dc0Var.F.pollLast();
                if (zb0Var2 == null) {
                    Log.w("FragmentManager", "No Activities were started for result for " + this);
                } else {
                    String str2 = zb0Var2.f;
                    int i2 = zb0Var2.g;
                    ob0 ob0VarM = dc0Var.c.m(str2);
                    if (ob0VarM == null) {
                        Log.w("FragmentManager", "Activity result delivered for unknown Fragment " + str2);
                    } else {
                        ob0VarM.t(i2, w2Var.f, w2Var.g);
                    }
                }
                break;
            default:
                w2 w2Var2 = (w2) obj;
                zb0 zb0Var3 = (zb0) dc0Var.F.pollFirst();
                if (zb0Var3 == null) {
                    Log.w("FragmentManager", "No IntentSenders were started for " + this);
                } else {
                    String str3 = zb0Var3.f;
                    int i3 = zb0Var3.g;
                    ob0 ob0VarM2 = dc0Var.c.m(str3);
                    if (ob0VarM2 == null) {
                        Log.w("FragmentManager", "Intent Sender result delivered for unknown Fragment " + str3);
                    } else {
                        ob0VarM2.t(i3, w2Var2.f, w2Var2.g);
                    }
                }
                break;
        }
    }
}
