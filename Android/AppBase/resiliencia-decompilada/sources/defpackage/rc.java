package defpackage;

import android.R;
import android.content.Context;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.CheckedTextView;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class rc extends CheckedTextView {
    public static final int[] g = {R.attr.checkMark};
    public final be f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rc(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.checkedTextViewStyle);
        i82.a(context);
        s72.a(this, getContext());
        be beVar = new be(this);
        this.f = beVar;
        beVar.d(attributeSet, R.attr.checkedTextViewStyle);
        beVar.b();
        ke keVarV = ke.v(getContext(), attributeSet, g, R.attr.checkedTextViewStyle);
        setCheckMarkDrawable(keVarV.k(0));
        keVarV.x();
    }

    @Override // android.widget.CheckedTextView, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        be beVar = this.f;
        if (beVar != null) {
            beVar.b();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        sm.C(inputConnectionOnCreateInputConnection, editorInfo, this);
        return inputConnectionOnCreateInputConnection;
    }

    @Override // android.widget.CheckedTextView
    public void setCheckMarkDrawable(int i) {
        setCheckMarkDrawable(nd.a(getContext(), i));
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(ab1.s(callback, this));
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        be beVar = this.f;
        if (beVar != null) {
            beVar.e(context, i);
        }
    }
}
