package defpackage;

import android.graphics.Rect;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class g90 {
    public static final int[] a = new int[2];
    public static final Rect b = new Rect();

    public static final rl1 a(View view, b5 b5Var) {
        int[] iArr = a;
        view.getLocationInWindow(iArr);
        int i = iArr[0];
        int i2 = iArr[1];
        b5Var.getLocationInWindow(iArr);
        int i3 = iArr[0];
        float f = i2 - iArr[1];
        Rect rect = b;
        view.getFocusedRect(rect);
        float f2 = (i - i3) + rect.left;
        return new rl1(f2, rect.top + f, rect.width() + f2, f + rect.top + rect.height());
    }

    public static final c90 b(int i) {
        if (i == 1) {
            return new c90(2);
        }
        if (i == 2) {
            return new c90(1);
        }
        if (i == 17) {
            return new c90(3);
        }
        if (i == 33) {
            return new c90(5);
        }
        if (i == 66) {
            return new c90(4);
        }
        if (i != 130) {
            return null;
        }
        return new c90(6);
    }
}
