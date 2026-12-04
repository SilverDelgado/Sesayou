package defpackage;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.AutoCompleteTextView;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public class nc extends AutoCompleteTextView {
    public static final int[] h = {R.attr.popupBackground};
    public final oc f;
    public final be g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nc(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, es.uma.seguridad.appbase.R.attr.autoCompleteTextViewStyle);
        i82.a(context);
        s72.a(this, getContext());
        ke keVarV = ke.v(getContext(), attributeSet, h, es.uma.seguridad.appbase.R.attr.autoCompleteTextViewStyle);
        if (((TypedArray) keVarV.g).hasValue(0)) {
            setDropDownBackgroundDrawable(keVarV.k(0));
        }
        keVarV.x();
        oc ocVar = new oc(this);
        this.f = ocVar;
        ocVar.r(attributeSet, es.uma.seguridad.appbase.R.attr.autoCompleteTextViewStyle);
        be beVar = new be(this);
        this.g = beVar;
        beVar.d(attributeSet, es.uma.seguridad.appbase.R.attr.autoCompleteTextViewStyle);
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

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        sm.C(inputConnectionOnCreateInputConnection, editorInfo, this);
        return inputConnectionOnCreateInputConnection;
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

    @Override // android.widget.AutoCompleteTextView
    public void setDropDownBackgroundResource(int i) {
        setDropDownBackgroundDrawable(nd.a(getContext(), i));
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

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        be beVar = this.g;
        if (beVar != null) {
            beVar.e(context, i);
        }
    }
}
