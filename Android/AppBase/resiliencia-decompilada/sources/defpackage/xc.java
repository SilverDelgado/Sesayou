package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ActionMode;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.SearchEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityEvent;
import android.widget.PopupWindow;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ViewStubCompat;
import es.uma.seguridad.appbase.R;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class xc implements Window.Callback {
    public final Window.Callback f;
    public final /* synthetic */ cd g;

    public xc(cd cdVar, Window.Callback callback) {
        this.g = cdVar;
        if (callback != null) {
            this.f = callback;
        } else {
            dk.i("Window callback may not be null");
            throw null;
        }
    }

    public final boolean a(int i, Menu menu) {
        return this.f.onMenuOpened(i, menu);
    }

    public final void b(int i, Menu menu) {
        this.f.onPanelClosed(i, menu);
    }

    public final void c(List list, Menu menu, int i) {
        this.f.onProvideKeyboardShortcuts(list, menu, i);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        return this.f.dispatchGenericMotionEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return this.g.k(keyEvent) || this.f.dispatchKeyEvent(keyEvent);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x003b  */
    /* JADX WARN: Code duplicated, block: B:26:0x0050  */
    /* JADX WARN: Code duplicated, block: B:28:0x0054  */
    @Override // android.view.Window.Callback
    public final boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
        bd bdVar;
        boolean zU;
        mz0 mz0Var;
        boolean zPerformShortcut;
        if (!this.f.dispatchKeyShortcutEvent(keyEvent)) {
            int keyCode = keyEvent.getKeyCode();
            cd cdVar = this.g;
            lg2 lg2VarR = cdVar.r();
            if (lg2VarR == null) {
                bdVar = cdVar.J;
                if (bdVar != null || !cdVar.u(bdVar, keyEvent.getKeyCode(), keyEvent)) {
                    if (cdVar.J == null) {
                        bd bdVarQ = cdVar.q(0);
                        cdVar.v(bdVarQ, keyEvent);
                        zU = cdVar.u(bdVarQ, keyEvent.getKeyCode(), keyEvent);
                        bdVarQ.k = false;
                        if (zU) {
                        }
                    }
                    return false;
                }
                bd bdVar2 = cdVar.J;
                if (bdVar2 != null) {
                    bdVar2.l = true;
                    return true;
                }
            } else {
                kg2 kg2Var = lg2VarR.i;
                if (kg2Var == null || (mz0Var = kg2Var.i) == null) {
                    zPerformShortcut = false;
                } else {
                    mz0Var.setQwertyMode(KeyCharacterMap.load(keyEvent.getDeviceId()).getKeyboardType() != 1);
                    zPerformShortcut = mz0Var.performShortcut(keyCode, keyEvent, 0);
                }
                if (!zPerformShortcut) {
                    bdVar = cdVar.J;
                    if (bdVar != null) {
                        if (cdVar.J == null) {
                            bd bdVarQ2 = cdVar.q(0);
                            cdVar.v(bdVarQ2, keyEvent);
                            zU = cdVar.u(bdVarQ2, keyEvent.getKeyCode(), keyEvent);
                            bdVarQ2.k = false;
                            if (zU) {
                            }
                        }
                        return false;
                    }
                    if (cdVar.J == null) {
                        bd bdVarQ3 = cdVar.q(0);
                        cdVar.v(bdVarQ3, keyEvent);
                        zU = cdVar.u(bdVarQ3, keyEvent.getKeyCode(), keyEvent);
                        bdVarQ3.k = false;
                        if (zU) {
                        }
                    }
                    return false;
                }
            }
        }
        return true;
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return this.f.dispatchPopulateAccessibilityEvent(accessibilityEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return this.f.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchTrackballEvent(MotionEvent motionEvent) {
        return this.f.dispatchTrackballEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public final void onActionModeFinished(ActionMode actionMode) {
        this.f.onActionModeFinished(actionMode);
    }

    @Override // android.view.Window.Callback
    public final void onActionModeStarted(ActionMode actionMode) {
        this.f.onActionModeStarted(actionMode);
    }

    @Override // android.view.Window.Callback
    public final void onAttachedToWindow() {
        this.f.onAttachedToWindow();
    }

    @Override // android.view.Window.Callback
    public final boolean onCreatePanelMenu(int i, Menu menu) {
        if (i != 0 || (menu instanceof mz0)) {
            return this.f.onCreatePanelMenu(i, menu);
        }
        return false;
    }

    @Override // android.view.Window.Callback
    public final View onCreatePanelView(int i) {
        return this.f.onCreatePanelView(i);
    }

    @Override // android.view.Window.Callback
    public final void onDetachedFromWindow() {
        this.f.onDetachedFromWindow();
    }

    @Override // android.view.Window.Callback
    public final boolean onMenuItemSelected(int i, MenuItem menuItem) {
        return this.f.onMenuItemSelected(i, menuItem);
    }

    @Override // android.view.Window.Callback
    public final boolean onMenuOpened(int i, Menu menu) {
        lg2 lg2VarR;
        a(i, menu);
        if (i == 108 && (lg2VarR = this.g.r()) != null) {
            ArrayList arrayList = lg2VarR.m;
            if (true != lg2VarR.l) {
                lg2VarR.l = true;
                if (arrayList.size() > 0) {
                    arrayList.get(0).getClass();
                    h81.m();
                    return false;
                }
            }
        }
        return true;
    }

    @Override // android.view.Window.Callback
    public final void onPanelClosed(int i, Menu menu) {
        b(i, menu);
        cd cdVar = this.g;
        if (i != 108) {
            if (i == 0) {
                bd bdVarQ = cdVar.q(i);
                if (bdVarQ.m) {
                    cdVar.j(bdVarQ, false);
                    return;
                }
                return;
            }
            return;
        }
        lg2 lg2VarR = cdVar.r();
        if (lg2VarR != null) {
            ArrayList arrayList = lg2VarR.m;
            if (lg2VarR.l) {
                lg2VarR.l = false;
                if (arrayList.size() <= 0) {
                    return;
                }
                arrayList.get(0).getClass();
                h81.m();
            }
        }
    }

    @Override // android.view.Window.Callback
    public final void onPointerCaptureChanged(boolean z) {
        this.f.onPointerCaptureChanged(z);
    }

    @Override // android.view.Window.Callback
    public final boolean onPreparePanel(int i, View view, Menu menu) {
        mz0 mz0Var = menu instanceof mz0 ? (mz0) menu : null;
        if (i == 0 && mz0Var == null) {
            return false;
        }
        if (mz0Var != null) {
            mz0Var.x = true;
        }
        boolean zOnPreparePanel = this.f.onPreparePanel(i, view, menu);
        if (mz0Var != null) {
            mz0Var.x = false;
        }
        return zOnPreparePanel;
    }

    @Override // android.view.Window.Callback
    public final void onProvideKeyboardShortcuts(List list, Menu menu, int i) {
        mz0 mz0Var = this.g.q(0).h;
        if (mz0Var != null) {
            c(list, mz0Var, i);
        } else {
            c(list, menu, i);
        }
    }

    @Override // android.view.Window.Callback
    public final boolean onSearchRequested(SearchEvent searchEvent) {
        return this.f.onSearchRequested(searchEvent);
    }

    @Override // android.view.Window.Callback
    public final void onWindowAttributesChanged(WindowManager.LayoutParams layoutParams) {
        this.f.onWindowAttributesChanged(layoutParams);
    }

    @Override // android.view.Window.Callback
    public final void onWindowFocusChanged(boolean z) {
        this.f.onWindowFocusChanged(z);
    }

    /* JADX WARN: Code duplicated, block: B:57:0x019a  */
    @Override // android.view.Window.Callback
    public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i) {
        boolean z;
        ViewGroup viewGroup;
        cd cdVar = this.g;
        Context context = cdVar.i;
        if (!cdVar.v || i != 0) {
            return this.f.onWindowStartingActionMode(callback, i);
        }
        a4 a4Var = new a4();
        a4Var.g = context;
        a4Var.f = callback;
        a4Var.h = new ArrayList();
        boolean z2 = false;
        a4Var.i = new ax1(0);
        o2 o2Var = cdVar.q;
        if (o2Var != null) {
            o2Var.a();
        }
        sk0 sk0Var = new sk0(cdVar, a4Var, (byte) 4, z2);
        lg2 lg2VarR = cdVar.r();
        byte b = 1;
        if (lg2VarR != null) {
            kg2 kg2Var = lg2VarR.i;
            if (kg2Var != null) {
                kg2Var.a();
            }
            lg2VarR.c.setHideOnContentScrollEnabled(false);
            ActionBarContextView actionBarContextView = lg2VarR.f;
            actionBarContextView.removeAllViews();
            actionBarContextView.q = null;
            actionBarContextView.h = null;
            kg2 kg2Var2 = new kg2(lg2VarR, lg2VarR.f.getContext(), sk0Var);
            mz0 mz0Var = kg2Var2.i;
            mz0Var.w();
            try {
                boolean zA = ((a4) kg2Var2.j.g).A(kg2Var2, mz0Var);
                mz0Var.v();
                if (zA) {
                    lg2VarR.i = kg2Var2;
                    kg2Var2.h();
                    lg2VarR.f.c(kg2Var2);
                    lg2VarR.a(true);
                    lg2VarR.f.sendAccessibilityEvent(32);
                } else {
                    kg2Var2 = null;
                }
                cdVar.q = kg2Var2;
            } catch (Throwable th) {
                mz0Var.v();
                throw th;
            }
        }
        o2 o2Var2 = cdVar.q;
        if (o2Var2 == null) {
            pf2 pf2Var = cdVar.u;
            if (pf2Var != null) {
                pf2Var.b();
            }
            o2 o2Var3 = cdVar.q;
            if (o2Var3 != null) {
                o2Var3.a();
            }
            if (cdVar.r == null) {
                if (cdVar.F) {
                    TypedValue typedValue = new TypedValue();
                    Resources.Theme theme = context.getTheme();
                    theme.resolveAttribute(R.attr.actionBarTheme, typedValue, true);
                    if (typedValue.resourceId != 0) {
                        Resources.Theme themeNewTheme = context.getResources().newTheme();
                        themeNewTheme.setTo(theme);
                        themeNewTheme.applyStyle(typedValue.resourceId, true);
                        fv fvVar = new fv(context, 0);
                        fvVar.getTheme().setTo(themeNewTheme);
                        context = fvVar;
                    }
                    cdVar.r = new ActionBarContextView(context);
                    PopupWindow popupWindow = new PopupWindow(context, (AttributeSet) null, R.attr.actionModePopupWindowStyle);
                    cdVar.s = popupWindow;
                    popupWindow.setWindowLayoutType(2);
                    cdVar.s.setContentView(cdVar.r);
                    cdVar.s.setWidth(-1);
                    context.getTheme().resolveAttribute(R.attr.actionBarSize, typedValue, true);
                    cdVar.r.setContentHeight(TypedValue.complexToDimensionPixelSize(typedValue.data, context.getResources().getDisplayMetrics()));
                    cdVar.s.setHeight(-2);
                    cdVar.t = new uc(cdVar, b);
                } else {
                    ViewStubCompat viewStubCompat = (ViewStubCompat) cdVar.x.findViewById(R.id.action_mode_bar_stub);
                    if (viewStubCompat != null) {
                        viewStubCompat.setLayoutInflater(LayoutInflater.from(cdVar.o()));
                        cdVar.r = (ActionBarContextView) viewStubCompat.a();
                    }
                }
            }
            if (cdVar.r != null) {
                pf2 pf2Var2 = cdVar.u;
                if (pf2Var2 != null) {
                    pf2Var2.b();
                }
                ActionBarContextView actionBarContextView2 = cdVar.r;
                actionBarContextView2.removeAllViews();
                actionBarContextView2.q = null;
                actionBarContextView2.h = null;
                Context context2 = cdVar.r.getContext();
                ActionBarContextView actionBarContextView3 = cdVar.r;
                oz1 oz1Var = new oz1();
                oz1Var.h = context2;
                oz1Var.i = actionBarContextView3;
                oz1Var.j = sk0Var;
                mz0 mz0Var2 = new mz0(actionBarContextView3.getContext());
                mz0Var2.l = true;
                oz1Var.m = mz0Var2;
                mz0Var2.e = oz1Var;
                if (a4Var.A(oz1Var, mz0Var2)) {
                    oz1Var.h();
                    cdVar.r.c(oz1Var);
                    cdVar.q = oz1Var;
                    if (!cdVar.w || (viewGroup = cdVar.x) == null) {
                        z = false;
                    } else {
                        WeakHashMap weakHashMap = we2.a;
                        if (viewGroup.isLaidOut()) {
                            z = true;
                        } else {
                            z = false;
                        }
                    }
                    ActionBarContextView actionBarContextView4 = cdVar.r;
                    if (z) {
                        actionBarContextView4.setAlpha(0.0f);
                        pf2 pf2VarA = we2.a(cdVar.r);
                        pf2VarA.a(1.0f);
                        cdVar.u = pf2VarA;
                        pf2VarA.d(new wc(cdVar, b));
                    } else {
                        actionBarContextView4.setAlpha(1.0f);
                        cdVar.r.setVisibility(0);
                        cdVar.r.sendAccessibilityEvent(32);
                        if (cdVar.r.getParent() instanceof View) {
                            View view = (View) cdVar.r.getParent();
                            WeakHashMap weakHashMap2 = we2.a;
                            view.requestApplyInsets();
                        }
                    }
                    if (cdVar.s != null) {
                        cdVar.j.getDecorView().post(cdVar.t);
                    }
                } else {
                    cdVar.q = null;
                }
            }
            o2Var2 = cdVar.q;
            cdVar.q = o2Var2;
        }
        if (o2Var2 != null) {
            return a4Var.r(o2Var2);
        }
        return null;
    }

    @Override // android.view.Window.Callback
    public final boolean onSearchRequested() {
        return this.f.onSearchRequested();
    }

    @Override // android.view.Window.Callback
    public final void onContentChanged() {
    }

    @Override // android.view.Window.Callback
    public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
        return null;
    }
}
