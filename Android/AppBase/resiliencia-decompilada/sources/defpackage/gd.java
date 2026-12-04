package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.Editable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.textclassifier.TextClassificationManager;
import android.view.textclassifier.TextClassifier;
import android.widget.EditText;
import android.widget.TextView;
import es.uma.seguridad.appbase.R;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class gd extends EditText {
    public final oc f;
    public final be g;
    public final sk0 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gd(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.editTextStyle);
        i82.a(context);
        s72.a(this, getContext());
        oc ocVar = new oc(this);
        this.f = ocVar;
        ocVar.r(attributeSet, R.attr.editTextStyle);
        be beVar = new be(this);
        this.g = beVar;
        beVar.d(attributeSet, R.attr.editTextStyle);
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

    @Override // android.widget.EditText, android.widget.TextView
    public Editable getText() {
        return Build.VERSION.SDK_INT >= 28 ? super.getText() : getEditableText();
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

    @Override // android.widget.TextView, android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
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

    @Override // android.widget.TextView
    public void setTextClassifier(TextClassifier textClassifier) {
        sk0 sk0Var;
        if (Build.VERSION.SDK_INT >= 28 || (sk0Var = this.h) == null) {
            super.setTextClassifier(textClassifier);
        } else {
            sk0Var.h = textClassifier;
        }
    }
}
