package defpackage;

import android.view.autofill.AutofillValue;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class dw implements kd0 {
    public final /* synthetic */ byte f;
    public final /* synthetic */ ew g;

    public /* synthetic */ dw(ew ewVar, bv1 bv1Var) {
        this.f = (byte) 3;
        this.g = ewVar;
    }

    @Override // defpackage.kd0
    public final Object k(Object obj) {
        byte b = this.f;
        StringBuilder sb = null;
        boolean z = true;
        ew ewVar = this.g;
        switch (b) {
            case 0:
                jd1 jd1Var = ewVar.x.t;
                Boolean bool = Boolean.TRUE;
                jd1Var.setValue(bool);
                ewVar.x.s.setValue(bool);
                bu0 bu0Var = ewVar.x;
                AutofillValue autofillValue = ((w6) obj).a;
                CharSequence textValue = autofillValue.isText() ? autofillValue.getTextValue() : null;
                textValue.getClass();
                ew.H0(bu0Var, (String) textValue, ewVar.y);
                return bool;
            case 1:
                List list = (List) obj;
                if (ewVar.x.d() != null) {
                    x62 x62VarD = ewVar.x.d();
                    x62VarD.getClass();
                    list.add(x62VarD.a);
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 2:
                ew.H0(ewVar.x, ((xb) obj).g, ewVar.y);
                return Boolean.TRUE;
            default:
                xb xbVar = (xb) obj;
                if (ewVar.y) {
                    r62 r62Var = ewVar.x.e;
                    if (r62Var != null) {
                        List listD = d91.D(new x70(), new pp(xbVar, 1));
                        bu0 bu0Var2 = ewVar.x;
                        sk0 sk0Var = bu0Var2.d;
                        rv rvVar = bu0Var2.v;
                        i62 i62VarN = sk0Var.n(listD);
                        r62Var.a(null, i62VarN);
                        rvVar.k(i62VarN);
                    } else {
                        i62 i62Var = ewVar.w;
                        String str = i62Var.a.g;
                        long j = i62Var.b;
                        int i = d72.c;
                        int i2 = (int) (j >> 32);
                        int i3 = (int) (j & 4294967295L);
                        str.getClass();
                        xbVar.getClass();
                        if (i3 >= i2) {
                            sb = new StringBuilder();
                            sb.append((CharSequence) str, 0, i2);
                            sb.append((CharSequence) xbVar);
                            sb.append((CharSequence) str, i3, str.length());
                        } else {
                            h81.d(i3, i2, ") is less than start index (", "End index (");
                        }
                        String string = sb.toString();
                        int length = xbVar.g.length() + ((int) (ewVar.w.b >> 32));
                        ewVar.x.v.k(new i62(string, qa1.c(length, length), 4));
                    }
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
        }
    }

    public /* synthetic */ dw(ew ewVar, byte b) {
        this.f = b;
        this.g = ewVar;
    }
}
