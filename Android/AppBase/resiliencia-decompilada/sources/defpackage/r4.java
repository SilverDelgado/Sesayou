package defpackage;

import android.os.LocaleList;
import android.os.SystemClock;
import android.view.MotionEvent;
import java.util.ArrayList;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class r4 extends fq0 implements zc0 {
    public final /* synthetic */ byte g;
    public final /* synthetic */ b5 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r4(b5 b5Var, byte b) {
        super(0);
        this.g = b;
        this.h = b5Var;
    }

    @Override // defpackage.zc0
    public final Object a() {
        int actionMasked;
        byte b = this.g;
        b5 b5Var = this.h;
        switch (b) {
            case 0:
                Boolean bool = (Boolean) b5Var.v.getValue();
                bool.getClass();
                return bool;
            case 1:
                LocaleList locales = b5Var.getConfiguration().getLocales();
                pw0 pw0Var = new pw0(new qw0(locales));
                if (locales.isEmpty()) {
                    pw0Var = new pw0(new qw0(LocaleList.getDefault()));
                }
                LocaleList localeList = pw0Var.a.a;
                int size = localeList.size();
                ArrayList arrayList = new ArrayList(size);
                for (int i = 0; i < size; i++) {
                    Locale locale = localeList.get(i);
                    locale.getClass();
                    arrayList.add(new nw0(locale));
                }
                return new ow0(arrayList);
            case 2:
                MotionEvent motionEvent = b5Var.A0;
                if (motionEvent != null && ((actionMasked = motionEvent.getActionMasked()) == 7 || actionMasked == 9)) {
                    b5Var.B0 = SystemClock.uptimeMillis();
                    b5Var.post(b5Var.G0);
                }
                return nc2.a;
            default:
                b5Var.get_viewTreeOwners();
                return null;
        }
    }
}
