package defpackage;

import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.LocaleList;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class cu0 {
    public final View a;
    public final sk0 b;
    public bu0 e;
    public a62 f;
    public ye2 g;
    public Rect l;
    public final wt0 m;
    public kd0 c = new au0((byte) 1);
    public kd0 d = new au0((byte) 2);
    public i62 h = new i62("", d72.b, 4);
    public wi0 i = wi0.g;
    public final ArrayList j = new ArrayList();
    public final Lazy k = to1.F(rt0.g, new v8((Object) this, (byte) 15));

    public cu0(View view, k7 k7Var, sk0 sk0Var) {
        this.a = view;
        this.b = sk0Var;
        this.m = new wt0(k7Var, sk0Var);
    }

    public final ol1 a(EditorInfo editorInfo) {
        int i;
        int i2;
        i62 i62Var = this.h;
        String str = i62Var.a.g;
        long j = i62Var.b;
        wi0 wi0Var = this.i;
        int i3 = wi0Var.e;
        int i4 = wi0Var.d;
        boolean z = wi0Var.a;
        if (i3 == 1) {
            i = z ? 6 : 0;
        } else if (i3 == 0) {
            i = 1;
        } else if (i3 == 2) {
            i = 2;
        } else if (i3 == 6) {
            i = 5;
        } else if (i3 == 5) {
            i = 7;
        } else if (i3 == 3) {
            i = 3;
        } else if (i3 == 4) {
            i = 4;
        } else {
            if (i3 != 7) {
                dk.t("invalid ImeAction");
                return null;
            }
        }
        editorInfo.imeOptions = i;
        ow0 ow0Var = wi0Var.f;
        if (sm.d(ow0Var, ow0.h)) {
            editorInfo.hintLocales = null;
        } else {
            ArrayList arrayList = new ArrayList(po.X(ow0Var, 10));
            Iterator it = ow0Var.f.iterator();
            while (it.hasNext()) {
                arrayList.add(((nw0) it.next()).a);
            }
            Locale[] localeArr = (Locale[]) arrayList.toArray(new Locale[0]);
            editorInfo.hintLocales = new LocaleList((Locale[]) Arrays.copyOf(localeArr, localeArr.length));
        }
        if (i4 == 1) {
            i2 = 1;
        } else if (i4 == 2) {
            editorInfo.imeOptions |= Integer.MIN_VALUE;
            i2 = 1;
        } else if (i4 == 3) {
            i2 = 2;
        } else if (i4 == 4) {
            i2 = 3;
        } else if (i4 == 5) {
            i2 = 17;
        } else if (i4 == 6) {
            i2 = 33;
        } else if (i4 == 7) {
            i2 = 129;
        } else if (i4 == 8) {
            i2 = 18;
        } else {
            if (i4 != 9) {
                dk.t("Invalid Keyboard Type");
                return null;
            }
            i2 = 8194;
        }
        editorInfo.inputType = i2;
        if (!z && (i2 & 1) == 1) {
            i2 |= 131072;
            editorInfo.inputType = i2;
            if (wi0Var.e == 1) {
                editorInfo.imeOptions |= 1073741824;
            }
        }
        if ((i2 & 1) == 1) {
            int i5 = wi0Var.b;
            if (i5 == 1) {
                i2 |= 4096;
                editorInfo.inputType = i2;
            } else if (i5 == 2) {
                i2 |= 8192;
                editorInfo.inputType = i2;
            } else if (i5 == 3) {
                i2 |= 16384;
                editorInfo.inputType = i2;
            }
            if (wi0Var.c) {
                editorInfo.inputType = 32768 | i2;
            }
        }
        int i6 = d72.c;
        editorInfo.initialSelStart = (int) (j >> 32);
        editorInfo.initialSelEnd = (int) (j & 4294967295L);
        tx.n0(editorInfo, str);
        editorInfo.imeOptions |= 33554432;
        if (!b12.a || i4 == 7 || i4 == 8) {
            if (Build.VERSION.SDK_INT >= 35) {
                t40.b(editorInfo, false);
            }
            Bundle bundle = editorInfo.extras;
            if (bundle == null) {
                bundle = new Bundle();
                editorInfo.extras = bundle;
            }
            bundle.putBoolean("androidx.core.view.inputmethod.EditorInfoCompat.STYLUS_HANDWRITING_ENABLED", false);
        } else {
            if (Build.VERSION.SDK_INT >= 35) {
                t40.b(editorInfo, true);
            }
            Bundle bundle2 = editorInfo.extras;
            if (bundle2 == null) {
                bundle2 = new Bundle();
                editorInfo.extras = bundle2;
            }
            bundle2.putBoolean("androidx.core.view.inputmethod.EditorInfoCompat.STYLUS_HANDWRITING_ENABLED", true);
            editorInfo.setSupportedHandwritingGestures(d91.D(f7.m(), f7.y(), f7.u(), f7.w(), f7.z(), f7.A(), f7.B()));
            editorInfo.setSupportedHandwritingGesturePreviews(kf.p0(new Class[]{f7.m(), f7.y(), f7.u(), f7.w()}));
        }
        xt0 xt0Var = yt0.a;
        if (d50.d()) {
            d50.a().g(editorInfo);
        }
        ol1 ol1Var = new ol1(this.h, new p1((Object) this, (byte) 21), this.i.c, this.e, this.f, this.g);
        this.j.add(new WeakReference(ol1Var));
        return ol1Var;
    }
}
