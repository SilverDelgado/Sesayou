package defpackage;

import android.content.Context;
import android.graphics.Path;
import android.util.LongSparseArray;
import android.view.DisplayCutout;
import android.view.translation.TranslationRequestValue;
import android.view.translation.TranslationResponseValue;
import android.view.translation.ViewTranslationRequest;
import android.view.translation.ViewTranslationResponse;
import android.widget.EdgeEffect;
import java.util.List;
import java.util.function.Consumer;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class u5 {
    public static EdgeEffect a(Context context) {
        try {
            return new EdgeEffect(context, null);
        } catch (Throwable unused) {
            return new EdgeEffect(context);
        }
    }

    public static void b(x5 x5Var, LongSparseArray longSparseArray) {
        TranslationResponseValue value;
        CharSequence text;
        vu1 vu1Var;
        tu1 tu1Var;
        kd0 kd0Var;
        int size = longSparseArray.size();
        for (int i = 0; i < size; i++) {
            long jKeyAt = longSparseArray.keyAt(i);
            ViewTranslationResponse viewTranslationResponseM = l5.m(longSparseArray.get(jKeyAt));
            if (viewTranslationResponseM != null && (value = viewTranslationResponseM.getValue("android:text")) != null && (text = value.getText()) != null && (vu1Var = (vu1) x5Var.e().b((int) jKeyAt)) != null && (tu1Var = vu1Var.a) != null) {
                Object objG = tu1Var.d.f.g(ou1.l);
                if (objG == null) {
                    objG = null;
                }
                t0 t0Var = (t0) objG;
                if (t0Var != null && (kd0Var = (kd0) t0Var.b) != null) {
                }
            }
        }
    }

    public static Path c(DisplayCutout displayCutout) {
        return displayCutout.getCutoutPath();
    }

    public static float d(EdgeEffect edgeEffect) {
        try {
            return edgeEffect.getDistance();
        } catch (Throwable unused) {
            return 0.0f;
        }
    }

    public static void e(x5 x5Var, long[] jArr, Consumer consumer) {
        tu1 tu1Var;
        for (long j : jArr) {
            vu1 vu1Var = (vu1) x5Var.e().b((int) j);
            if (vu1Var != null && (tu1Var = vu1Var.a) != null) {
                ViewTranslationRequest.Builder builder = new ViewTranslationRequest.Builder(x5Var.f.getAutofillId(), tu1Var.f);
                Object objG = tu1Var.d.f.g(xu1.C);
                if (objG == null) {
                    objG = null;
                }
                List list = (List) objG;
                if (list != null) {
                    builder.setValue("android:text", TranslationRequestValue.forText(new xb(cw0.a(list, "\n", null, 62))));
                    consumer.accept(builder.build());
                }
            }
        }
    }

    public static float f(EdgeEffect edgeEffect, float f, float f2) {
        try {
            return edgeEffect.onPullDistance(f, f2);
        } catch (Throwable unused) {
            edgeEffect.onPull(f, f2);
            return 0.0f;
        }
    }
}
