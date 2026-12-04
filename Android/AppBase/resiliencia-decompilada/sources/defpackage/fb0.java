package defpackage;

import java.io.EOFException;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class fb0 extends xm1 {
    public static final iz0 c;
    public final List a;
    public final List b;

    static {
        Pattern pattern = iz0.d;
        c = qk.B("application/x-www-form-urlencoded");
    }

    public fb0(ArrayList arrayList, ArrayList arrayList2) {
        this.a = cd2.s(arrayList);
        this.b = cd2.s(arrayList2);
    }

    @Override // defpackage.xm1
    public final long a() {
        return d(null, true);
    }

    @Override // defpackage.xm1
    public final void c(lk lkVar) throws EOFException {
        d(lkVar, false);
    }

    public final long d(lk lkVar, boolean z) throws EOFException {
        ek ekVarR;
        if (z) {
            ekVarR = new ek();
        } else {
            lkVar.getClass();
            ekVarR = lkVar.r();
        }
        List list = this.a;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (i > 0) {
                ekVarR.W(38);
            }
            ekVarR.c0((String) list.get(i));
            ekVarR.W(61);
            ekVarR.c0((String) this.b.get(i));
        }
        if (!z) {
            return 0L;
        }
        long j = ekVarR.g;
        ekVarR.p();
        return j;
    }
}
