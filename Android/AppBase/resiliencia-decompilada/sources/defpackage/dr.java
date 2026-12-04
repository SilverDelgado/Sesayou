package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class dr implements rd0 {
    public final /* synthetic */ byte f;

    public /* synthetic */ dr(byte b) {
        this.f = b;
    }

    @Override // defpackage.rd0
    public final Object l(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        byte b = this.f;
        nc2 nc2Var = nc2.a;
        switch (b) {
            case 0:
                n42 n42Var = (n42) obj;
                b42 b42Var = (b42) obj2;
                zc0 zc0Var = (zc0) obj3;
                he0 he0Var = (he0) obj4;
                int iIntValue = ((Integer) obj5).intValue();
                int i = (iIntValue & 6) == 0 ? iIntValue | ((iIntValue & 8) == 0 ? he0Var.f(n42Var) : he0Var.h(n42Var) ? 4 : 2) : iIntValue;
                if ((iIntValue & 48) == 0) {
                    i |= (iIntValue & 64) == 0 ? he0Var.f(b42Var) : he0Var.h(b42Var) ? 32 : 16;
                }
                if ((iIntValue & 384) == 0) {
                    i |= he0Var.h(zc0Var) ? 256 : 128;
                }
                if (!he0Var.O(i & 1, (i & 1171) != 1170)) {
                    he0Var.R();
                } else {
                    gz.c((ch) n42Var, b42Var, zc0Var, he0Var, i & 1022);
                }
                break;
            case 1:
                n42 n42Var2 = (n42) obj;
                b42 b42Var2 = (b42) obj2;
                zc0 zc0Var2 = (zc0) obj3;
                he0 he0Var2 = (he0) obj4;
                int iIntValue2 = ((Integer) obj5).intValue();
                int i2 = (iIntValue2 & 6) == 0 ? iIntValue2 | ((iIntValue2 & 8) == 0 ? he0Var2.f(n42Var2) : he0Var2.h(n42Var2) ? 4 : 2) : iIntValue2;
                if ((iIntValue2 & 48) == 0) {
                    i2 |= (iIntValue2 & 64) == 0 ? he0Var2.f(b42Var2) : he0Var2.h(b42Var2) ? 32 : 16;
                }
                if ((iIntValue2 & 384) == 0) {
                    i2 |= he0Var2.h(zc0Var2) ? 256 : 128;
                }
                if (!he0Var2.O(i2 & 1, (i2 & 1171) != 1170)) {
                    he0Var2.R();
                } else {
                    gz.c((ch) n42Var2, b42Var2, zc0Var2, he0Var2, i2 & 1022);
                }
                break;
            default:
                boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                long j = ((d72) obj5).a;
                String string = ((CharSequence) obj4).subSequence(d72.f(j), d72.e(j)).toString();
                Intent intentPutExtra = new Intent().setAction("android.intent.action.PROCESS_TEXT").setType("text/plain").putExtra("android.intent.extra.PROCESS_TEXT_READONLY", zBooleanValue);
                ActivityInfo activityInfo = ((ResolveInfo) obj2).activityInfo;
                Intent className = intentPutExtra.setClassName(activityInfo.packageName, activityInfo.name);
                className.putExtra("android.intent.extra.PROCESS_TEXT", string);
                ((Context) obj).startActivity(className);
                break;
        }
        return nc2Var;
    }
}
