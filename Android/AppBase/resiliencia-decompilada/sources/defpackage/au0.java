package defpackage;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import es.uma.seguridad.appbase.modelo.EstadoUi;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class au0 implements kd0 {
    public final /* synthetic */ byte f;

    public /* synthetic */ au0(so1 so1Var) {
        this.f = (byte) 24;
    }

    /* JADX WARN: Code duplicated, block: B:56:0x016e  */
    @Override // defpackage.kd0
    public final Object k(Object obj) {
        String str;
        byte b = this.f;
        cz1 cz1Var = null;
        cz1Var = null;
        nc2 nc2Var = nc2.a;
        switch (b) {
            case 0:
                return nc2Var;
            case 1:
                return nc2Var;
            case 2:
                return nc2Var;
            case 3:
                ((Long) obj).getClass();
                return nc2Var;
            case 4:
                ((Long) obj).getClass();
                return nc2Var;
            case 5:
                oc1 oc1Var = (oc1) obj;
                StringBuilder sb = new StringBuilder("[");
                sb.append(oc1Var.b);
                sb.append(", ");
                return hz1.o(sb, oc1Var.c, ')');
            case 6:
                yw ywVar = (yw) obj;
                ywVar.getClass();
                return new oq1(vy0.m(ywVar));
            case 7:
                return new og(vy0.m((yw) obj));
            case EstadoUi.Error.$stable /* 8 */:
                Context context = (Context) obj;
                context.getClass();
                if (context instanceof ContextWrapper) {
                    return ((ContextWrapper) context).getBaseContext();
                }
                return null;
            case 9:
                k41 k41Var = (k41) obj;
                k41Var.getClass();
                n41 n41Var = k41Var.h;
                if (n41Var == null || n41Var.k.c != k41Var.g.b) {
                    return null;
                }
                return n41Var;
            case 10:
                k41 k41Var2 = (k41) obj;
                k41Var2.getClass();
                n41 n41Var2 = k41Var2.h;
                if (n41Var2 == null || n41Var2.k.c != k41Var2.g.b) {
                    return null;
                }
                return n41Var2;
            case 11:
                k41 k41Var3 = (k41) obj;
                k41Var3.getClass();
                return Integer.valueOf(k41Var3.g.b);
            case 12:
                k41 k41Var4 = (k41) obj;
                k41Var4.getClass();
                return k41Var4.h;
            case 13:
                k41 k41Var5 = (k41) obj;
                k41Var5.getClass();
                if (!(k41Var5 instanceof n41)) {
                    return null;
                }
                q41 q41Var = ((n41) k41Var5).k;
                return q41Var.a(q41Var.c);
            case 14:
                k41 k41Var6 = ((w31) ((db) obj).c()).g;
                k41Var6.getClass();
                int i = k41.j;
                for (k41 k41Var7 : yi.w((kr) k41Var6)) {
                }
                return null;
            case ab1.f /* 15 */:
                return ((w31) obj).k;
            case 16:
                j51 j51Var = (j51) obj;
                j51Var.getClass();
                j51Var.a("login");
                j51Var.b = -1;
                j51Var.d = true;
                j51Var.e = false;
                return nc2Var;
            case 17:
                j51 j51Var2 = (j51) obj;
                j51Var2.getClass();
                j51Var2.a("lista");
                j51Var2.b = -1;
                j51Var2.d = true;
                j51Var2.e = false;
                return nc2Var;
            case 18:
                g8 g8Var = ((k61) obj).a;
                if (g8Var != null) {
                    g8Var.a();
                }
                return nc2Var;
            case 19:
                return nc2Var;
            case 20:
                xe1 xe1Var = (xe1) obj;
                int i2 = r7.a;
                k40 k40Var = r5.b;
                xe1Var.getClass();
                Context context2 = (Context) p5.T(xe1Var, k40Var);
                yz yzVar = (yz) p5.T(xe1Var, xs.h);
                lb1 lb1Var = (lb1) p5.T(xe1Var, mb1.a);
                if (lb1Var == null) {
                    return null;
                }
                return new u6(context2, yzVar, lb1Var.a, lb1Var.b);
            case 21:
                Context context3 = (Context) obj;
                List<ResolveInfo> listQueryIntentActivities = context3.getPackageManager().queryIntentActivities(new Intent().setAction("android.intent.action.PROCESS_TEXT").setType("text/plain"), 0);
                ArrayList arrayList = new ArrayList(listQueryIntentActivities.size());
                int size = listQueryIntentActivities.size();
                for (int i3 = 0; i3 < size; i3++) {
                    ResolveInfo resolveInfo = listQueryIntentActivities.get(i3);
                    ResolveInfo resolveInfo2 = resolveInfo;
                    if (context3.getPackageName().equals(resolveInfo2.activityInfo.packageName)) {
                        arrayList.add(resolveInfo);
                    } else {
                        ActivityInfo activityInfo = resolveInfo2.activityInfo;
                        if (activityInfo.exported && ((str = activityInfo.permission) == null || context3.checkSelfPermission(str) == 0)) {
                            arrayList.add(resolveInfo);
                        }
                    }
                }
                return arrayList;
            case 22:
                xp0 xp0Var = (xp0) obj;
                xp0Var.a = (short) 6000;
                Float fValueOf = Float.valueOf(90.0f);
                xp0Var.a(fValueOf, 300).b = e11.a;
                xp0Var.a(fValueOf, 1500);
                Float fValueOf2 = Float.valueOf(180.0f);
                xp0Var.a(fValueOf2, 1800);
                xp0Var.a(fValueOf2, 3000);
                Float fValueOf3 = Float.valueOf(270.0f);
                xp0Var.a(fValueOf3, 3300);
                xp0Var.a(fValueOf3, 4500);
                Float fValueOf4 = Float.valueOf(360.0f);
                xp0Var.a(fValueOf4, 4800);
                xp0Var.a(fValueOf4, 6000);
                return nc2Var;
            case 23:
                uj1 uj1Var = uj1.b;
                hp0[] hp0VarArr = zu1.a;
                av1 av1Var = xu1.c;
                hp0 hp0Var = zu1.a[1];
                ((bv1) obj).a(av1Var, uj1Var);
                return nc2Var;
            case 24:
                ((qx) obj).getClass();
                throw new d71(0);
            case 25:
                return new zp1((Map) obj);
            case 26:
                return obj;
            case 27:
                obj.getClass();
                List list = (List) obj;
                Object obj2 = list.get(0);
                kd0 kd0Var = (kd0) wq1.h.h;
                Boolean bool = Boolean.FALSE;
                cz1 cz1Var2 = (sm.d(obj2, bool) || obj2 == null) ? null : (cz1) kd0Var.k(obj2);
                Object obj3 = list.get(1);
                cz1 cz1Var3 = (sm.d(obj3, bool) || obj3 == null) ? null : (cz1) kd0Var.k(obj3);
                Object obj4 = list.get(2);
                cz1 cz1Var4 = (sm.d(obj4, bool) || obj4 == null) ? null : (cz1) kd0Var.k(obj4);
                Object obj5 = list.get(3);
                if (!sm.d(obj5, bool) && obj5 != null) {
                    cz1Var = (cz1) kd0Var.k(obj5);
                }
                return new z62(cz1Var2, cz1Var3, cz1Var4, cz1Var);
            case 28:
                obj.getClass();
                List list2 = (List) obj;
                Object obj6 = list2.get(1);
                List list3 = (sm.d(obj6, Boolean.FALSE) || obj6 == null) ? null : (List) ((kd0) wq1.a.h).k(obj6);
                Object obj7 = list2.get(0);
                String str2 = obj7 != null ? (String) obj7 : null;
                str2.getClass();
                return new xb(list3, str2);
            default:
                obj.getClass();
                return new r42(((Integer) obj).intValue());
        }
    }

    public /* synthetic */ au0(byte b) {
        this.f = b;
    }
}
