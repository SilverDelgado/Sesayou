package defpackage;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.textclassifier.TextClassificationManager;
import android.view.textclassifier.TextClassifier;
import android.widget.TextView;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public class ce extends TextView implements zf {
    public final oc f;
    public final be g;
    public final sk0 h;
    public Future i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ce(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        i82.a(context);
        s72.a(this, getContext());
        oc ocVar = new oc(this);
        this.f = ocVar;
        ocVar.r(attributeSet, i);
        be beVar = new be(this);
        this.g = beVar;
        beVar.d(attributeSet, i);
        beVar.b();
        sk0 sk0Var = new sk0((byte) 6, false);
        sk0Var.g = this;
        this.h = sk0Var;
    }

    @Override // android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        oc ocVar = this.f;
        if (ocVar != null) {
            ocVar.b();
        }
        be beVar = this.g;
        if (beVar != null) {
            beVar.b();
        }
    }

    @Override // android.widget.TextView
    public int getAutoSizeMaxTextSize() {
        if (zf.a) {
            return super.getAutoSizeMaxTextSize();
        }
        be beVar = this.g;
        if (beVar != null) {
            return Math.round(beVar.i.e);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeMinTextSize() {
        if (zf.a) {
            return super.getAutoSizeMinTextSize();
        }
        be beVar = this.g;
        if (beVar != null) {
            return Math.round(beVar.i.d);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeStepGranularity() {
        if (zf.a) {
            return super.getAutoSizeStepGranularity();
        }
        be beVar = this.g;
        if (beVar != null) {
            return Math.round(beVar.i.c);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int[] getAutoSizeTextAvailableSizes() {
        if (zf.a) {
            return super.getAutoSizeTextAvailableSizes();
        }
        be beVar = this.g;
        return beVar != null ? beVar.i.f : new int[0];
    }

    @Override // android.widget.TextView
    public int getAutoSizeTextType() {
        if (zf.a) {
            return super.getAutoSizeTextType() == 1 ? 1 : 0;
        }
        be beVar = this.g;
        if (beVar != null) {
            return beVar.i.a;
        }
        return 0;
    }

    @Override // android.widget.TextView
    public int getFirstBaselineToTopHeight() {
        return getPaddingTop() - getPaint().getFontMetricsInt().top;
    }

    @Override // android.widget.TextView
    public int getLastBaselineToBottomHeight() {
        return getPaddingBottom() + getPaint().getFontMetricsInt().bottom;
    }

    public ColorStateList getSupportBackgroundTintList() {
        oc ocVar = this.f;
        if (ocVar != null) {
            return ocVar.o();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        oc ocVar = this.f;
        if (ocVar != null) {
            return ocVar.p();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        nt ntVar = this.g.h;
        if (ntVar != null) {
            return (ColorStateList) ntVar.c;
        }
        return null;
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        nt ntVar = this.g.h;
        if (ntVar != null) {
            return (PorterDuff.Mode) ntVar.d;
        }
        return null;
    }

    @Override // android.widget.TextView
    public CharSequence getText() {
        Future future = this.i;
        if (future != null) {
            try {
                this.i = null;
                if (future.get() != null) {
                    throw new ClassCastException();
                }
                if (Build.VERSION.SDK_INT >= 29) {
                    throw null;
                }
                ab1.j(this);
                throw null;
            } catch (InterruptedException | ExecutionException unused) {
            }
        }
        return super.getText();
    }

    @Override // android.widget.TextView
    public TextClassifier getTextClassifier() {
        sk0 sk0Var;
        if (Build.VERSION.SDK_INT >= 28 || (sk0Var = this.h) == null) {
            return super.getTextClassifier();
        }
        TextClassifier textClassifier = (TextClassifier) sk0Var.h;
        if (textClassifier != null) {
            return textClassifier;
        }
        TextClassificationManager textClassificationManager = (TextClassificationManager) ((TextView) sk0Var.g).getContext().getSystemService(TextClassificationManager.class);
        return textClassificationManager != null ? textClassificationManager.getTextClassifier() : TextClassifier.NO_OP;
    }

    public ji1 getTextMetricsParamsCompat() {
        return ab1.j(this);
    }

    @Override // android.widget.TextView, android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        sm.C(inputConnectionOnCreateInputConnection, editorInfo, this);
        return inputConnectionOnCreateInputConnection;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        be beVar = this.g;
        if (beVar == null || zf.a) {
            return;
        }
        beVar.i.a();
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        Future future = this.i;
        if (future != null) {
            try {
                this.i = null;
                if (future.get() != null) {
                    throw new ClassCastException();
                }
                if (Build.VERSION.SDK_INT >= 29) {
                    throw null;
                }
                ab1.j(this);
                throw null;
            } catch (InterruptedException | ExecutionException unused) {
            }
        }
        super.onMeasure(i, i2);
    }

    @Override // android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        be beVar = this.g;
        if (beVar != null) {
            ge geVar = beVar.i;
            if (zf.a || !geVar.f()) {
                return;
            }
            geVar.a();
        }
    }

    @Override // android.widget.TextView
    public final void setAutoSizeTextTypeUniformWithConfiguration(int i, int i2, int i3, int i4) {
        if (zf.a) {
            super.setAutoSizeTextTypeUniformWithConfiguration(i, i2, i3, i4);
            return;
        }
        be beVar = this.g;
        if (beVar != null) {
            beVar.f(i, i2, i3, i4);
        }
    }

    @Override // android.widget.TextView
    public final void setAutoSizeTextTypeUniformWithPresetSizes(int[] iArr, int i) {
        if (zf.a) {
            super.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i);
            return;
        }
        be beVar = this.g;
        if (beVar != null) {
            beVar.g(iArr, i);
        }
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeWithDefaults(int i) {
        if (zf.a) {
            super.setAutoSizeTextTypeWithDefaults(i);
            return;
        }
        be beVar = this.g;
        if (beVar != null) {
            beVar.h(i);
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        oc ocVar = this.f;
        if (ocVar != null) {
            ocVar.t();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        oc ocVar = this.f;
        if (ocVar != null) {
            ocVar.u(i);
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        be beVar = this.g;
        if (beVar != null) {
            beVar.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        be beVar = this.g;
        if (beVar != null) {
            beVar.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(int i, int i2, int i3, int i4) {
        Context context = getContext();
        setCompoundDrawablesRelativeWithIntrinsicBounds(i != 0 ? nd.a(context, i) : null, i2 != 0 ? nd.a(context, i2) : null, i3 != 0 ? nd.a(context, i3) : null, i4 != 0 ? nd.a(context, i4) : null);
        be beVar = this.g;
        if (beVar != null) {
            beVar.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(int i, int i2, int i3, int i4) {
        Context context = getContext();
        setCompoundDrawablesWithIntrinsicBounds(i != 0 ? nd.a(context, i) : null, i2 != 0 ? nd.a(context, i2) : null, i3 != 0 ? nd.a(context, i3) : null, i4 != 0 ? nd.a(context, i4) : null);
        be beVar = this.g;
        if (beVar != null) {
            beVar.b();
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(ab1.s(callback, this));
    }

    @Override // android.widget.TextView
    public void setFirstBaselineToTopHeight(int i) {
        if (Build.VERSION.SDK_INT >= 28) {
            super.setFirstBaselineToTopHeight(i);
        } else {
            ab1.n(this, i);
        }
    }

    @Override // android.widget.TextView
    public void setLastBaselineToBottomHeight(int i) {
        if (Build.VERSION.SDK_INT >= 28) {
            super.setLastBaselineToBottomHeight(i);
        } else {
            ab1.o(this, i);
        }
    }

    @Override // android.widget.TextView
    public void setLineHeight(int i) {
        if (i < 0) {
            throw new IllegalArgumentException();
        }
        int fontMetricsInt = getPaint().getFontMetricsInt(null);
        if (i != fontMetricsInt) {
            setLineSpacing(i - fontMetricsInt, 1.0f);
        }
    }

    public void setPrecomputedText(ki1 ki1Var) {
        if (Build.VERSION.SDK_INT >= 29) {
            throw null;
        }
        ab1.j(this);
        throw null;
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        oc ocVar = this.f;
        if (ocVar != null) {
            ocVar.A(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        oc ocVar = this.f;
        if (ocVar != null) {
            ocVar.B(mode);
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        be beVar = this.g;
        nt ntVar = beVar.h;
        if (ntVar == null) {
            ntVar = new nt();
            beVar.h = ntVar;
        }
        nt ntVar2 = ntVar;
        ntVar.c = colorStateList;
        ntVar.b = colorStateList != null;
        beVar.b = ntVar2;
        beVar.c = ntVar2;
        beVar.d = ntVar2;
        beVar.e = ntVar2;
        beVar.f = ntVar2;
        beVar.g = ntVar2;
        beVar.b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        be beVar = this.g;
        nt ntVar = beVar.h;
        if (ntVar == null) {
            ntVar = new nt();
            beVar.h = ntVar;
        }
        nt ntVar2 = ntVar;
        ntVar.d = mode;
        ntVar.a = mode != null;
        beVar.b = ntVar2;
        beVar.c = ntVar2;
        beVar.d = ntVar2;
        beVar.e = ntVar2;
        beVar.f = ntVar2;
        beVar.g = ntVar2;
        beVar.b();
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        be beVar = this.g;
        if (beVar != null) {
            beVar.e(context, i);
        }
    }

    @Override // android.widget.TextView
    public void setTextClassifier(TextClassifier textClassifier) {
        sk0 sk0Var;
        if (Build.VERSION.SDK_INT >= 28 || (sk0Var = this.h) == null) {
            super.setTextClassifier(textClassifier);
        } else {
            sk0Var.h = textClassifier;
        }
    }

    public void setTextFuture(Future<ki1> future) {
        this.i = future;
        if (future != null) {
            requestLayout();
        }
    }

    public void setTextMetricsParamsCompat(ji1 ji1Var) {
        TextDirectionHeuristic textDirectionHeuristic;
        TextDirectionHeuristic textDirectionHeuristic2 = ji1Var.b;
        TextDirectionHeuristic textDirectionHeuristic3 = TextDirectionHeuristics.FIRSTSTRONG_RTL;
        int i = 1;
        if (textDirectionHeuristic2 != textDirectionHeuristic3 && textDirectionHeuristic2 != (textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_LTR)) {
            if (textDirectionHeuristic2 == TextDirectionHeuristics.ANYRTL_LTR) {
                i = 2;
            } else if (textDirectionHeuristic2 == TextDirectionHeuristics.LTR) {
                i = 3;
            } else if (textDirectionHeuristic2 == TextDirectionHeuristics.RTL) {
                i = 4;
            } else if (textDirectionHeuristic2 == TextDirectionHeuristics.LOCALE) {
                i = 5;
            } else if (textDirectionHeuristic2 == textDirectionHeuristic) {
                i = 6;
            } else if (textDirectionHeuristic2 == textDirectionHeuristic3) {
                i = 7;
            }
        }
        setTextDirection(i);
        getPaint().set(ji1Var.a);
        setBreakStrategy(ji1Var.c);
        setHyphenationFrequency(ji1Var.d);
    }

    @Override // android.widget.TextView
    public final void setTextSize(int i, float f) {
        boolean z = zf.a;
        if (z) {
            super.setTextSize(i, f);
            return;
        }
        be beVar = this.g;
        if (beVar != null) {
            ge geVar = beVar.i;
            if (z || geVar.f()) {
                return;
            }
            geVar.g(i, f);
        }
    }

    @Override // android.widget.TextView
    public final void setTypeface(Typeface typeface, int i) {
        Typeface typefaceCreate;
        if (typeface == null || i <= 0) {
            typefaceCreate = null;
        } else {
            Context context = getContext();
            ib1 ib1Var = za2.a;
            if (context == null) {
                dk.i("Context cannot be null");
                return;
            }
            typefaceCreate = Typeface.create(typeface, i);
        }
        if (typefaceCreate != null) {
            typeface = typefaceCreate;
        }
        super.setTypeface(typeface, i);
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        be beVar = this.g;
        if (beVar != null) {
            beVar.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        be beVar = this.g;
        if (beVar != null) {
            beVar.b();
        }
    }

    public ce(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.textViewStyle);
    }
}
