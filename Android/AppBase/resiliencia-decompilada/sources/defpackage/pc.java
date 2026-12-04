package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import es.uma.seguridad.appbase.R;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class pc extends Button implements zf {
    public final oc f;
    public final be g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pc(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.buttonStyle);
        i82.a(context);
        s72.a(this, getContext());
        oc ocVar = new oc(this);
        this.f = ocVar;
        ocVar.r(attributeSet, R.attr.buttonStyle);
        be beVar = new be(this);
        this.g = beVar;
        beVar.d(attributeSet, R.attr.buttonStyle);
        beVar.b();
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

    @Override // android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(Button.class.getName());
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(Button.class.getName());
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
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(ab1.s(callback, this));
    }

    public void setSupportAllCaps(boolean z) {
        be beVar = this.g;
        if (beVar != null) {
            beVar.a.setAllCaps(z);
        }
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
}
