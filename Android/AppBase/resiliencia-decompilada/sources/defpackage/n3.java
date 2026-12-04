package defpackage;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.appcompat.app.AlertController$RecycleListView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.core.widget.NestedScrollView;
import es.uma.seguridad.appbase.R;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class n3 extends Dialog implements DialogInterface {
    public cd f;
    public final dd g;
    public final l3 h;

    public n3(ContextThemeWrapper contextThemeWrapper, int i) {
        int i2;
        int iC = c(contextThemeWrapper, i);
        if (iC == 0) {
            TypedValue typedValue = new TypedValue();
            contextThemeWrapper.getTheme().resolveAttribute(R.attr.dialogTheme, typedValue, true);
            i2 = typedValue.resourceId;
        } else {
            i2 = iC;
        }
        super(contextThemeWrapper, i2);
        this.g = new dd(this);
        tc tcVarA = a();
        if (iC == 0) {
            TypedValue typedValue2 = new TypedValue();
            contextThemeWrapper.getTheme().resolveAttribute(R.attr.dialogTheme, typedValue2, true);
            iC = typedValue2.resourceId;
        }
        ((cd) tcVarA).P = iC;
        tcVarA.a();
        this.h = new l3(getContext(), this, getWindow());
    }

    public static int c(Context context, int i) {
        if (((i >>> 24) & 255) >= 1) {
            return i;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.alertDialogTheme, typedValue, true);
        return typedValue.resourceId;
    }

    public final tc a() {
        cd cdVar = this.f;
        if (cdVar != null) {
            return cdVar;
        }
        jf jfVar = tc.f;
        cd cdVar2 = new cd(this, this);
        this.f = cdVar2;
        return cdVar2;
    }

    @Override // android.app.Dialog
    public final void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        cd cdVar = (cd) a();
        cdVar.m();
        ((ViewGroup) cdVar.x.findViewById(android.R.id.content)).addView(view, layoutParams);
        cdVar.k.f.onContentChanged();
    }

    public final void b(Bundle bundle) {
        cd cdVar = (cd) a();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(cdVar.i);
        if (layoutInflaterFrom.getFactory() == null) {
            layoutInflaterFrom.setFactory2(cdVar);
        } else if (!(layoutInflaterFrom.getFactory2() instanceof cd)) {
            Log.i("AppCompatDelegate", "The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's");
        }
        super.onCreate(bundle);
        a().a();
    }

    public final void d(CharSequence charSequence) {
        super.setTitle(charSequence);
        cd cdVar = (cd) a();
        cdVar.m = charSequence;
        ActionBarOverlayLayout actionBarOverlayLayout = cdVar.n;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setWindowTitle(charSequence);
            return;
        }
        lg2 lg2Var = cdVar.l;
        if (lg2Var == null) {
            TextView textView = cdVar.y;
            if (textView != null) {
                textView.setText(charSequence);
                return;
            }
            return;
        }
        u82 u82Var = (u82) lg2Var.e;
        if (u82Var.g) {
            return;
        }
        u82Var.h = charSequence;
        if ((u82Var.b & 8) != 0) {
            u82Var.a.setTitle(charSequence);
        }
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        super.dismiss();
        cd cdVar = (cd) a();
        n3 n3Var = cdVar.h;
        if (cdVar.U) {
            cdVar.j.getDecorView().removeCallbacks(cdVar.W);
        }
        cdVar.N = true;
        if (cdVar.O != -100) {
            n3 n3Var2 = cdVar.h;
        }
        cd.b0.remove(cdVar.h.getClass().getName());
        yc ycVar = cdVar.S;
        if (ycVar != null) {
            ycVar.c();
        }
        yc ycVar2 = cdVar.T;
        if (ycVar2 != null) {
            ycVar2.c();
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return d91.s(this.g, getWindow().getDecorView(), this, keyEvent);
    }

    public final boolean e(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.app.Dialog
    public final View findViewById(int i) {
        cd cdVar = (cd) a();
        cdVar.m();
        return cdVar.j.findViewById(i);
    }

    @Override // android.app.Dialog
    public final void invalidateOptionsMenu() {
        cd cdVar = (cd) a();
        cdVar.r();
        cdVar.s(0);
    }

    @Override // android.app.Dialog
    public final void onCreate(Bundle bundle) {
        CharSequence charSequence;
        int i;
        ListAdapter listAdapter;
        View viewFindViewById;
        b(bundle);
        l3 l3Var = this.h;
        l3Var.b.setContentView(l3Var.u);
        Context context = l3Var.a;
        Window window = l3Var.c;
        View viewFindViewById2 = window.findViewById(R.id.parentPanel);
        View viewFindViewById3 = viewFindViewById2.findViewById(R.id.topPanel);
        View viewFindViewById4 = viewFindViewById2.findViewById(R.id.contentPanel);
        View viewFindViewById5 = viewFindViewById2.findViewById(R.id.buttonPanel);
        ViewGroup viewGroup = (ViewGroup) viewFindViewById2.findViewById(R.id.customPanel);
        View view = l3Var.f;
        if (view == null) {
            view = null;
        }
        boolean z = view != null;
        if (!z || !l3.a(view)) {
            window.setFlags(131072, 131072);
        }
        if (z) {
            FrameLayout frameLayout = (FrameLayout) window.findViewById(R.id.custom);
            charSequence = null;
            frameLayout.addView(view, new ViewGroup.LayoutParams(-1, -1));
            if (l3Var.g) {
                frameLayout.setPadding(0, 0, 0, 0);
            }
            if (l3Var.e != null) {
                ((iv0) viewGroup.getLayoutParams()).a = 0.0f;
            }
        } else {
            charSequence = null;
            viewGroup.setVisibility(8);
        }
        View viewFindViewById6 = viewGroup.findViewById(R.id.topPanel);
        View viewFindViewById7 = viewGroup.findViewById(R.id.contentPanel);
        View viewFindViewById8 = viewGroup.findViewById(R.id.buttonPanel);
        ViewGroup viewGroupB = l3.b(viewFindViewById6, viewFindViewById3);
        ViewGroup viewGroupB2 = l3.b(viewFindViewById7, viewFindViewById4);
        ViewGroup viewGroupB3 = l3.b(viewFindViewById8, viewFindViewById5);
        NestedScrollView nestedScrollView = (NestedScrollView) window.findViewById(R.id.scrollView);
        l3Var.m = nestedScrollView;
        nestedScrollView.setFocusable(false);
        l3Var.m.setNestedScrollingEnabled(false);
        TextView textView = (TextView) viewGroupB2.findViewById(android.R.id.message);
        l3Var.q = textView;
        if (textView != null) {
            textView.setVisibility(8);
            l3Var.m.removeView(l3Var.q);
            if (l3Var.e != null) {
                ViewGroup viewGroup2 = (ViewGroup) l3Var.m.getParent();
                int iIndexOfChild = viewGroup2.indexOfChild(l3Var.m);
                viewGroup2.removeViewAt(iIndexOfChild);
                viewGroup2.addView(l3Var.e, iIndexOfChild, new ViewGroup.LayoutParams(-1, -1));
            } else {
                viewGroupB2.setVisibility(8);
            }
        }
        Button button = (Button) viewGroupB3.findViewById(android.R.id.button1);
        l3Var.h = button;
        y1 y1Var = l3Var.A;
        button.setOnClickListener(y1Var);
        boolean zIsEmpty = TextUtils.isEmpty(charSequence);
        Button button2 = l3Var.h;
        if (zIsEmpty) {
            button2.setVisibility(8);
            i = 0;
        } else {
            button2.setText(charSequence);
            l3Var.h.setVisibility(0);
            i = 1;
        }
        Button button3 = (Button) viewGroupB3.findViewById(android.R.id.button2);
        l3Var.i = button3;
        button3.setOnClickListener(y1Var);
        boolean zIsEmpty2 = TextUtils.isEmpty(l3Var.j);
        Button button4 = l3Var.i;
        if (zIsEmpty2) {
            button4.setVisibility(8);
        } else {
            button4.setText(l3Var.j);
            l3Var.i.setVisibility(0);
            i |= 2;
        }
        Button button5 = (Button) viewGroupB3.findViewById(android.R.id.button3);
        l3Var.l = button5;
        button5.setOnClickListener(y1Var);
        boolean zIsEmpty3 = TextUtils.isEmpty(null);
        Button button6 = l3Var.l;
        if (zIsEmpty3) {
            button6.setVisibility(8);
        } else {
            button6.setText((CharSequence) null);
            l3Var.l.setVisibility(0);
            i |= 4;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.alertDialogCenterButtons, typedValue, true);
        if (typedValue.data != 0) {
            if (i == 1) {
                Button button7 = l3Var.h;
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) button7.getLayoutParams();
                layoutParams.gravity = 1;
                layoutParams.weight = 0.5f;
                button7.setLayoutParams(layoutParams);
            } else if (i == 2) {
                Button button8 = l3Var.i;
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) button8.getLayoutParams();
                layoutParams2.gravity = 1;
                layoutParams2.weight = 0.5f;
                button8.setLayoutParams(layoutParams2);
            } else if (i == 4) {
                Button button9 = l3Var.l;
                LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) button9.getLayoutParams();
                layoutParams3.gravity = 1;
                layoutParams3.weight = 0.5f;
                button9.setLayoutParams(layoutParams3);
            }
        }
        if (i == 0) {
            viewGroupB3.setVisibility(8);
        }
        if (l3Var.r != null) {
            viewGroupB.addView(l3Var.r, 0, new ViewGroup.LayoutParams(-1, -2));
            window.findViewById(R.id.title_template).setVisibility(8);
        } else {
            l3Var.o = (ImageView) window.findViewById(android.R.id.icon);
            if (TextUtils.isEmpty(l3Var.d) || !l3Var.y) {
                window.findViewById(R.id.title_template).setVisibility(8);
                l3Var.o.setVisibility(8);
                viewGroupB.setVisibility(8);
            } else {
                TextView textView2 = (TextView) window.findViewById(R.id.alertTitle);
                l3Var.p = textView2;
                textView2.setText(l3Var.d);
                Drawable drawable = l3Var.n;
                if (drawable != null) {
                    l3Var.o.setImageDrawable(drawable);
                } else {
                    l3Var.p.setPadding(l3Var.o.getPaddingLeft(), l3Var.o.getPaddingTop(), l3Var.o.getPaddingRight(), l3Var.o.getPaddingBottom());
                    l3Var.o.setVisibility(8);
                }
            }
        }
        boolean z2 = viewGroup.getVisibility() != 8;
        int i2 = (viewGroupB == null || viewGroupB.getVisibility() == 8) ? 0 : 1;
        boolean z3 = viewGroupB3.getVisibility() != 8;
        if (!z3 && (viewFindViewById = viewGroupB2.findViewById(R.id.textSpacerNoButtons)) != null) {
            viewFindViewById.setVisibility(0);
        }
        if (i2 != 0) {
            NestedScrollView nestedScrollView2 = l3Var.m;
            if (nestedScrollView2 != null) {
                nestedScrollView2.setClipToPadding(true);
            }
            View viewFindViewById9 = l3Var.e != null ? viewGroupB.findViewById(R.id.titleDividerNoCustom) : null;
            if (viewFindViewById9 != null) {
                viewFindViewById9.setVisibility(0);
            }
        } else {
            View viewFindViewById10 = viewGroupB2.findViewById(R.id.textSpacerNoTitle);
            if (viewFindViewById10 != null) {
                viewFindViewById10.setVisibility(0);
            }
        }
        AlertController$RecycleListView alertController$RecycleListView = l3Var.e;
        if (alertController$RecycleListView != null && (!z3 || i2 == 0)) {
            alertController$RecycleListView.setPadding(alertController$RecycleListView.getPaddingLeft(), i2 != 0 ? alertController$RecycleListView.getPaddingTop() : alertController$RecycleListView.f, alertController$RecycleListView.getPaddingRight(), z3 ? alertController$RecycleListView.getPaddingBottom() : alertController$RecycleListView.g);
        }
        if (!z2) {
            View view2 = l3Var.e;
            if (view2 == null) {
                view2 = l3Var.m;
            }
            if (view2 != null) {
                int i3 = z3 ? 2 : 0;
                View viewFindViewById11 = window.findViewById(R.id.scrollIndicatorUp);
                View viewFindViewById12 = window.findViewById(R.id.scrollIndicatorDown);
                WeakHashMap weakHashMap = we2.a;
                view2.setScrollIndicators(i2 | i3, 3);
                if (viewFindViewById11 != null) {
                    viewGroupB2.removeView(viewFindViewById11);
                }
                if (viewFindViewById12 != null) {
                    viewGroupB2.removeView(viewFindViewById12);
                }
            }
        }
        AlertController$RecycleListView alertController$RecycleListView2 = l3Var.e;
        if (alertController$RecycleListView2 == null || (listAdapter = l3Var.s) == null) {
            return;
        }
        alertController$RecycleListView2.setAdapter(listAdapter);
        int i4 = l3Var.t;
        if (i4 > -1) {
            alertController$RecycleListView2.setItemChecked(i4, true);
            alertController$RecycleListView2.setSelection(i4);
        }
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.h.m;
        if (nestedScrollView == null || !nestedScrollView.j(keyEvent)) {
            return super.onKeyDown(i, keyEvent);
        }
        return true;
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.h.m;
        if (nestedScrollView == null || !nestedScrollView.j(keyEvent)) {
            return super.onKeyUp(i, keyEvent);
        }
        return true;
    }

    @Override // android.app.Dialog
    public final void onStop() {
        rf2 rf2Var;
        super.onStop();
        lg2 lg2VarR = ((cd) a()).r();
        if (lg2VarR == null || (rf2Var = lg2VarR.s) == null) {
            return;
        }
        rf2Var.a();
    }

    @Override // android.app.Dialog
    public final void setContentView(int i) {
        cd cdVar = (cd) a();
        cdVar.m();
        ViewGroup viewGroup = (ViewGroup) cdVar.x.findViewById(android.R.id.content);
        viewGroup.removeAllViews();
        LayoutInflater.from(cdVar.i).inflate(i, viewGroup);
        cdVar.k.f.onContentChanged();
    }

    @Override // android.app.Dialog
    public final void setTitle(int i) {
        super.setTitle(i);
        tc tcVarA = a();
        String string = getContext().getString(i);
        cd cdVar = (cd) tcVarA;
        cdVar.m = string;
        ActionBarOverlayLayout actionBarOverlayLayout = cdVar.n;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setWindowTitle(string);
            return;
        }
        lg2 lg2Var = cdVar.l;
        if (lg2Var == null) {
            TextView textView = cdVar.y;
            if (textView != null) {
                textView.setText(string);
                return;
            }
            return;
        }
        u82 u82Var = (u82) lg2Var.e;
        if (u82Var.g) {
            return;
        }
        u82Var.h = string;
        if ((u82Var.b & 8) != 0) {
            u82Var.a.setTitle(string);
        }
    }

    @Override // android.app.Dialog
    public final void setContentView(View view) {
        cd cdVar = (cd) a();
        cdVar.m();
        ViewGroup viewGroup = (ViewGroup) cdVar.x.findViewById(android.R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view);
        cdVar.k.f.onContentChanged();
    }

    @Override // android.app.Dialog
    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        cd cdVar = (cd) a();
        cdVar.m();
        ViewGroup viewGroup = (ViewGroup) cdVar.x.findViewById(android.R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view, layoutParams);
        cdVar.k.f.onContentChanged();
    }

    @Override // android.app.Dialog
    public final void setTitle(CharSequence charSequence) {
        d(charSequence);
        l3 l3Var = this.h;
        l3Var.d = charSequence;
        TextView textView = l3Var.p;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }
}
