package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import es.uma.seguridad.appbase.R;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class pd extends sk0 {
    public final od j;
    public Drawable k;
    public ColorStateList l;
    public PorterDuff.Mode m;
    public boolean n;
    public boolean o;

    public pd(od odVar) {
        super((Object) odVar, (byte) 1);
        this.l = null;
        this.m = null;
        this.n = false;
        this.o = false;
        this.j = odVar;
    }

    @Override // defpackage.sk0
    public final void G(AttributeSet attributeSet, int i) {
        super.G(attributeSet, R.attr.seekBarStyle);
        od odVar = this.j;
        Context context = odVar.getContext();
        int[] iArr = kk1.g;
        ke keVarV = ke.v(context, attributeSet, iArr, R.attr.seekBarStyle);
        TypedArray typedArray = (TypedArray) keVarV.g;
        we2.e(odVar, odVar.getContext(), iArr, attributeSet, (TypedArray) keVarV.g, R.attr.seekBarStyle);
        Drawable drawableL = keVarV.l(0);
        if (drawableL != null) {
            odVar.setThumb(drawableL);
        }
        Drawable drawableK = keVarV.k(1);
        Drawable drawable = this.k;
        if (drawable != null) {
            drawable.setCallback(null);
        }
        this.k = drawableK;
        if (drawableK != null) {
            drawableK.setCallback(odVar);
            drawableK.setLayoutDirection(odVar.getLayoutDirection());
            if (drawableK.isStateful()) {
                drawableK.setState(odVar.getDrawableState());
            }
            O();
        }
        odVar.invalidate();
        if (typedArray.hasValue(3)) {
            this.m = c40.b(typedArray.getInt(3, -1), this.m);
            this.o = true;
        }
        if (typedArray.hasValue(2)) {
            this.l = keVarV.i(2);
            this.n = true;
        }
        keVarV.x();
        O();
    }

    public final void O() {
        Drawable drawable = this.k;
        if (drawable != null) {
            if (this.n || this.o) {
                Drawable drawableMutate = drawable.mutate();
                this.k = drawableMutate;
                if (this.n) {
                    drawableMutate.setTintList(this.l);
                }
                if (this.o) {
                    this.k.setTintMode(this.m);
                }
                if (this.k.isStateful()) {
                    this.k.setState(this.j.getDrawableState());
                }
            }
        }
    }

    public final void P(Canvas canvas) {
        if (this.k != null) {
            od odVar = this.j;
            int max = odVar.getMax();
            if (max > 1) {
                int intrinsicWidth = this.k.getIntrinsicWidth();
                int intrinsicHeight = this.k.getIntrinsicHeight();
                int i = intrinsicWidth >= 0 ? intrinsicWidth / 2 : 1;
                int i2 = intrinsicHeight >= 0 ? intrinsicHeight / 2 : 1;
                this.k.setBounds(-i, -i2, i, i2);
                float width = ((odVar.getWidth() - odVar.getPaddingLeft()) - odVar.getPaddingRight()) / max;
                int iSave = canvas.save();
                canvas.translate(odVar.getPaddingLeft(), odVar.getHeight() / 2);
                for (int i3 = 0; i3 <= max; i3++) {
                    this.k.draw(canvas);
                    canvas.translate(width, 0.0f);
                }
                canvas.restoreToCount(iSave);
            }
        }
    }
}
