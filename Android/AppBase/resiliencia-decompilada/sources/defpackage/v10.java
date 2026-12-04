package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class v10 implements lq1 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ v10(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // defpackage.lq1
    public final Bundle a() {
        ic1[] ic1VarArr;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                Map mapD = ((bq1) obj).d();
                Bundle bundle = new Bundle();
                for (Map.Entry entry : mapD.entrySet()) {
                    String str = (String) entry.getKey();
                    List list = (List) entry.getValue();
                    bundle.putParcelableArrayList(str, list instanceof ArrayList ? (ArrayList) list : new ArrayList<>(list));
                }
                return bundle;
            case 1:
                return ((dc0) obj).X();
            default:
                mg mgVar = (mg) obj;
                for (Map.Entry entry2 : qy0.L((LinkedHashMap) mgVar.d).entrySet()) {
                    mgVar.v(((zz1) entry2.getValue()).getValue(), (String) entry2.getKey());
                }
                for (Map.Entry entry3 : qy0.L((LinkedHashMap) mgVar.b).entrySet()) {
                    mgVar.v(((lq1) entry3.getValue()).a(), (String) entry3.getKey());
                }
                LinkedHashMap linkedHashMap = (LinkedHashMap) mgVar.a;
                if (linkedHashMap.isEmpty()) {
                    ic1VarArr = new ic1[0];
                } else {
                    ArrayList arrayList = new ArrayList(linkedHashMap.size());
                    for (Map.Entry entry4 : linkedHashMap.entrySet()) {
                        arrayList.add(new ic1((String) entry4.getKey(), entry4.getValue()));
                    }
                    ic1VarArr = (ic1[]) arrayList.toArray(new ic1[0]);
                }
                return p5.m((ic1[]) Arrays.copyOf(ic1VarArr, ic1VarArr.length));
        }
    }
}
