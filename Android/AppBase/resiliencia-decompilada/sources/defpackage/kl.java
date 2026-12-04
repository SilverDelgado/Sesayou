package defpackage;

import android.graphics.Matrix;
import android.view.View;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class kl implements jl {
    public final int[] a;
    public final float[] b;

    public kl(ArrayList arrayList, ArrayList arrayList2) {
        int size = arrayList.size();
        this.a = new int[size];
        this.b = new float[size];
        for (int i = 0; i < size; i++) {
            this.a[i] = ((Integer) arrayList.get(i)).intValue();
            this.b[i] = ((Float) arrayList2.get(i)).floatValue();
        }
    }

    @Override // defpackage.jl
    public void a(View view, float[] fArr) {
        wy0.d(fArr);
        b(view, fArr);
    }

    public void b(View view, float[] fArr) {
        Object parent = view.getParent();
        boolean z = parent instanceof View;
        float[] fArr2 = this.b;
        if (z) {
            b((View) parent, fArr);
            float f = -view.getScrollX();
            float f2 = -view.getScrollY();
            wy0.d(fArr2);
            wy0.f(fArr2, f, f2);
            p5.S(fArr, fArr2);
            float left = view.getLeft();
            float top = view.getTop();
            wy0.d(fArr2);
            wy0.f(fArr2, left, top);
            p5.S(fArr, fArr2);
        } else {
            int[] iArr = this.a;
            view.getLocationInWindow(iArr);
            float f3 = -view.getScrollX();
            float f4 = -view.getScrollY();
            wy0.d(fArr2);
            wy0.f(fArr2, f3, f4);
            p5.S(fArr, fArr2);
            float f5 = iArr[0];
            float f6 = iArr[1];
            wy0.d(fArr2);
            wy0.f(fArr2, f5, f6);
            p5.S(fArr, fArr2);
        }
        Matrix matrix = view.getMatrix();
        if (matrix.isIdentity()) {
            return;
        }
        np0.K(matrix, fArr2);
        p5.S(fArr, fArr2);
    }

    public kl(int i, int i2) {
        this.a = new int[]{i, i2};
        this.b = new float[]{0.0f, 1.0f};
    }

    public kl(int i, int i2, int i3) {
        this.a = new int[]{i, i2, i3};
        this.b = new float[]{0.0f, 0.5f, 1.0f};
    }

    public kl(float[] fArr) {
        this.b = fArr;
        this.a = new int[2];
    }
}
