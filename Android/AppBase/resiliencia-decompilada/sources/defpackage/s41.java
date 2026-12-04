package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
@u51("navigation")
public class s41 extends v51 {
    public final w51 c;

    public s41(w51 w51Var) {
        w51Var.getClass();
        this.c = w51Var;
    }

    @Override // defpackage.v51
    public final void d(List list, i51 i51Var) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            w31 w31Var = (w31) it.next();
            k41 k41Var = w31Var.g;
            k41Var.getClass();
            n41 n41Var = (n41) k41Var;
            oc ocVar = n41Var.g;
            yl1 yl1Var = new yl1();
            yl1Var.f = w31Var.a();
            q41 q41Var = n41Var.k;
            int i = q41Var.c;
            String str = q41Var.e;
            if (i == 0 && str == null) {
                ocVar.getClass();
                String strValueOf = String.valueOf(ocVar.b);
                strValueOf.getClass();
                if (q41Var.a.g.b == 0) {
                    strValueOf = "the root navigation";
                }
                h81.e("no start destination defined via app:startDestination for ".concat(strValueOf));
                return;
            }
            byte b = 0;
            k41 k41VarB = str != null ? q41Var.b(str, false) : (k41) np0.m(q41Var.b, i);
            if (k41VarB == null) {
                String strValueOf2 = q41Var.d;
                if (strValueOf2 == null) {
                    strValueOf2 = q41Var.e;
                    if (strValueOf2 == null) {
                        strValueOf2 = String.valueOf(q41Var.c);
                    }
                    q41Var.d = strValueOf2;
                }
                strValueOf2.getClass();
                dk.i(hz1.m("navigation destination ", strValueOf2, " is not a direct child of this NavGraph"));
                return;
            }
            oc ocVar2 = k41VarB.g;
            if (str != null) {
                if (!str.equals((String) ocVar2.f)) {
                    j41 j41VarS = ocVar2.s(str);
                    Bundle bundle = j41VarS != null ? j41VarS.g : null;
                    if (bundle != null && !bundle.isEmpty()) {
                        Bundle bundleM = p5.m((ic1[]) Arrays.copyOf(new ic1[0], 0));
                        bundleM.putAll(bundle);
                        Bundle bundle2 = (Bundle) yl1Var.f;
                        if (bundle2 != null) {
                            bundleM.putAll(bundle2);
                        }
                        yl1Var.f = bundleM;
                    }
                }
                if (qy0.L((LinkedHashMap) ocVar2.e).isEmpty()) {
                    continue;
                } else {
                    ArrayList arrayListW = wi2.w(qy0.L((LinkedHashMap) ocVar2.e), new r41(yl1Var, b));
                    if (!arrayListW.isEmpty()) {
                        dk.u("Cannot navigate to startDestination ", k41VarB, ". Missing required arguments [", arrayListW, "]");
                        return;
                    }
                }
            }
            this.c.b(k41VarB.f).d(d91.C(b().b(k41VarB, k41VarB.a((Bundle) yl1Var.f))), i51Var);
        }
    }

    @Override // defpackage.v51
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public n41 a() {
        return new n41(this);
    }
}
