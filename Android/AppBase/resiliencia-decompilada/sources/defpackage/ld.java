package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.RadioButton;
import es.uma.seguridad.appbase.R;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class ld extends RadioButton {
    public final sc f;
    public final oc g;
    public final be h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ld(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.radioButtonStyle);
        i82.a(context);
        s72.a(this, getContext());
        sc scVar = new sc(this);
        this.f = scVar;
        scVar.c(attributeSet, R.attr.radioButtonStyle);
        oc ocVar = new oc(this);
        this.g = ocVar;
        ocVar.r(attributeSet, R.attr.radioButtonStyle);
        be beVar = new be(this);
        this.h = beVar;
        beVar.d(attributeSet, R.attr.radioButtonStyle);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        oc ocVar = this.g;
        if (ocVar != null) {
            ocVar.b();
        }
        be beVar = this.h;
        if (beVar != null) {
            beVar.b();
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingLeft() {
        int compoundPaddingLeft = super.getCompoundPaddingLeft();
        sc scVar = this.f;
        if (scVar != null) {
            scVar.getClass();
        }
        return compoundPaddingLeft;
    }

    public ColorStateList getSupportBackgroundTintList() {
        oc ocVar = this.g;
        if (ocVar != null) {
            return ocVar.o();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        oc ocVar = this.g;
        if (ocVar != null) {
            return ocVar.p();
        }
        return null;
    }

    public ColorStateList getSupportButtonTintList() {
        sc scVar = this.f;
        if (scVar != null) {
            return (ColorStateList) scVar.e;
        }
        return null;
    }

    public PorterDuff.Mode getSupportButtonTintMode() {
        sc scVar = this.f;
        if (scVar != null) {
            return (PorterDuff.Mode) scVar.f;
        }
        return null;
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        oc ocVar = this.g;
        if (ocVar != null) {
            ocVar.t();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        oc ocVar = this.g;
        if (ocVar != null) {
            ocVar.u(i);
        }
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(Drawable drawable) {
        super.setButtonDrawable(drawable);
        sc scVar = this.f;
        if (scVar != null) {
            if (scVar.c) {
                scVar.c = false;
            } else {
                scVar.c = true;
                scVar.a();
            }
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        oc ocVar = this.g;
        if (ocVar != null) {
            ocVar.A(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        oc ocVar = this.g;
        if (ocVar != null) {
            ocVar.B(mode);
        }
    }

    public void setSupportButtonTintList(ColorStateList colorStateList) {
        sc scVar = this.f;
        if (scVar != null) {
            scVar.e = colorStateList;
            scVar.a = true;
            scVar.a();
        }
    }

    public void setSupportButtonTintMode(PorterDuff.Mode mode) {
        sc scVar = this.f;
        if (scVar != null) {
            scVar.f = mode;
            scVar.b = true;
            scVar.a();
        }
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(int i) {
        setButtonDrawable(nd.a(getContext(), i));
    }
}
