package defpackage;

import android.R;
import android.app.UiModeManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.location.LocationManager;
import android.media.AudioManager;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.ContentFrameLayout;
import androidx.appcompat.widget.Toolbar;
import es.uma.seguridad.appbase.modelo.EstadoUi;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class cd extends tc implements kz0, LayoutInflater.Factory2 {
    public static final ax1 b0 = new ax1(0);
    public static final int[] c0 = {R.attr.windowBackground};
    public static final boolean d0 = !"robolectric".equals(Build.FINGERPRINT);
    public boolean A;
    public boolean B;
    public boolean C;
    public boolean D;
    public boolean E;
    public boolean F;
    public boolean G;
    public boolean H;
    public bd[] I;
    public bd J;
    public boolean K;
    public boolean L;
    public boolean M;
    public boolean N;
    public final int O;
    public int P;
    public boolean Q;
    public boolean R;
    public yc S;
    public yc T;
    public boolean U;
    public int V;
    public final uc W;
    public boolean X;
    public Rect Y;
    public Rect Z;
    public je a0;
    public final n3 h;
    public final Context i;
    public Window j;
    public xc k;
    public lg2 l;
    public CharSequence m;
    public ActionBarOverlayLayout n;
    public vc o;
    public vc p;
    public o2 q;
    public ActionBarContextView r;
    public PopupWindow s;
    public uc t;
    public pf2 u;
    public final boolean v;
    public boolean w;
    public ViewGroup x;
    public TextView y;
    public View z;

    public cd(n3 n3Var, n3 n3Var2) {
        Context context = n3Var.getContext();
        Window window = n3Var.getWindow();
        this.u = null;
        this.v = true;
        this.O = -100;
        this.W = new uc(this, (byte) 0);
        this.i = context;
        this.h = n3Var;
        while (context != null && (context instanceof ContextWrapper)) {
            context = ((ContextWrapper) context).getBaseContext();
        }
        if (this.O == -100) {
            String name = this.h.getClass().getName();
            ax1 ax1Var = b0;
            Integer num = (Integer) ax1Var.get(name);
            if (num != null) {
                this.O = num.intValue();
                ax1Var.remove(this.h.getClass().getName());
            }
        }
        if (window != null) {
            e(window);
        }
        fd.c();
    }

    @Override // defpackage.tc
    public final void a() {
        this.L = true;
        d(false);
        n();
        this.M = true;
    }

    @Override // defpackage.tc
    public final boolean c(int i) {
        if (i == 8) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR id when requesting this feature.");
            i = 108;
        } else if (i == 9) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY id when requesting this feature.");
            i = 109;
        }
        if (this.G && i == 108) {
            return false;
        }
        if (this.C && i == 1) {
            this.C = false;
        }
        if (i == 1) {
            w();
            this.G = true;
            return true;
        }
        if (i == 2) {
            w();
            this.A = true;
            return true;
        }
        if (i == 5) {
            w();
            this.B = true;
            return true;
        }
        if (i == 10) {
            w();
            this.E = true;
            return true;
        }
        if (i == 108) {
            w();
            this.C = true;
            return true;
        }
        if (i != 109) {
            return this.j.requestFeature(i);
        }
        w();
        this.D = true;
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0052  */
    public final boolean d(boolean z) {
        int i;
        boolean z2 = false;
        if (this.N) {
            return false;
        }
        int i2 = this.O;
        if (i2 == -100) {
            i2 = -100;
        }
        Context context = this.i;
        int iF = -1;
        if (i2 != -100) {
            if (i2 == -1) {
                iF = i2;
            } else if (i2 != 0) {
                if (i2 == 1 || i2 == 2) {
                    iF = i2;
                } else {
                    if (i2 != 3) {
                        dk.t("Unknown value set for night mode. Please use one of the MODE_NIGHT values from AppCompatDelegate.");
                        return false;
                    }
                    yc ycVar = this.T;
                    if (ycVar == null) {
                        ycVar = new yc(this, context);
                        this.T = ycVar;
                    }
                    iF = ycVar.f();
                }
            } else if (((UiModeManager) context.getApplicationContext().getSystemService(UiModeManager.class)).getNightMode() != 0) {
                iF = p(context).f();
            }
        }
        if (iF != 1) {
            i = iF != 2 ? context.getApplicationContext().getResources().getConfiguration().uiMode & 48 : 32;
        } else {
            i = 16;
        }
        Configuration configuration = new Configuration();
        configuration.fontScale = 0.0f;
        configuration.uiMode = i | (configuration.uiMode & (-49));
        this.R = true;
        boolean z3 = this.Q;
        int i3 = context.getResources().getConfiguration().uiMode & 48;
        int i4 = configuration.uiMode & 48;
        if (i3 != i4 && z && !z3 && this.L && !d0) {
            boolean z4 = this.M;
        }
        if (i3 != i4) {
            Resources resources = context.getResources();
            Configuration configuration2 = new Configuration(resources.getConfiguration());
            configuration2.uiMode = (resources.getConfiguration().uiMode & (-49)) | i4;
            resources.updateConfiguration(configuration2, null);
            int i5 = this.P;
            if (i5 != 0) {
                context.setTheme(i5);
                context.getTheme().applyStyle(this.P, true);
            }
            z2 = true;
        }
        if (i2 == 0) {
            p(context).l();
        } else {
            yc ycVar2 = this.S;
            if (ycVar2 != null) {
                ycVar2.c();
            }
        }
        yc ycVar3 = this.T;
        if (i2 == 3) {
            if (ycVar3 == null) {
                ycVar3 = new yc(this, context);
                this.T = ycVar3;
            }
            ycVar3.l();
        } else if (ycVar3 != null) {
            ycVar3.c();
        }
        return z2;
    }

    public final void e(Window window) {
        int resourceId;
        if (this.j != null) {
            dk.t("AppCompat has already installed itself into the Window");
            return;
        }
        Window.Callback callback = window.getCallback();
        if (callback instanceof xc) {
            dk.t("AppCompat has already installed itself into the Window");
            return;
        }
        xc xcVar = new xc(this, callback);
        this.k = xcVar;
        window.setCallback(xcVar);
        Context context = this.i;
        Drawable drawableE = null;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes((AttributeSet) null, c0);
        if (typedArrayObtainStyledAttributes.hasValue(0) && (resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0)) != 0) {
            fd fdVarA = fd.a();
            synchronized (fdVarA) {
                drawableE = fdVarA.a.e(context, resourceId, true);
            }
        }
        if (drawableE != null) {
            window.setBackgroundDrawable(drawableE);
        }
        typedArrayObtainStyledAttributes.recycle();
        this.j = window;
    }

    public final void f(int i, bd bdVar, mz0 mz0Var) {
        if (mz0Var == null) {
            if (bdVar == null && i >= 0) {
                bd[] bdVarArr = this.I;
                if (i < bdVarArr.length) {
                    bdVar = bdVarArr[i];
                }
            }
            if (bdVar != null) {
                mz0Var = bdVar.h;
            }
        }
        if ((bdVar == null || bdVar.m) && !this.N) {
            this.k.f.onPanelClosed(i, mz0Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x002a  */
    @Override // defpackage.kz0
    public final boolean g(mz0 mz0Var, MenuItem menuItem) {
        bd bdVar;
        Window.Callback callback = this.j.getCallback();
        if (callback != null && !this.N) {
            mz0 mz0VarK = mz0Var.k();
            bd[] bdVarArr = this.I;
            int length = bdVarArr != null ? bdVarArr.length : 0;
            for (int i = 0; i < length; i++) {
                bdVar = bdVarArr[i];
                if (bdVar != null && bdVar.h == mz0VarK) {
                    if (bdVar != null) {
                        return callback.onMenuItemSelected(bdVar.a, menuItem);
                    }
                }
            }
            bdVar = null;
            if (bdVar != null) {
                return callback.onMenuItemSelected(bdVar.a, menuItem);
            }
        }
        return false;
    }

    public final void h(mz0 mz0Var) {
        k2 k2Var;
        if (this.H) {
            return;
        }
        this.H = true;
        ActionBarOverlayLayout actionBarOverlayLayout = this.n;
        actionBarOverlayLayout.k();
        ActionMenuView actionMenuView = ((u82) actionBarOverlayLayout.j).a.f;
        if (actionMenuView != null && (k2Var = actionMenuView.y) != null) {
            k2Var.c();
            g2 g2Var = k2Var.y;
            if (g2Var != null && g2Var.b()) {
                g2Var.i.dismiss();
            }
        }
        Window.Callback callback = this.j.getCallback();
        if (callback != null && !this.N) {
            callback.onPanelClosed(108, mz0Var);
        }
        this.H = false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0044, code lost:
    
        if (r6.h() != false) goto L20;
     */
    @Override // defpackage.kz0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void i(defpackage.mz0 r6) {
        /*
            Method dump skipped, instruction units count: 231
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cd.i(mz0):void");
    }

    public final void j(bd bdVar, boolean z) {
        ad adVar;
        ActionBarOverlayLayout actionBarOverlayLayout;
        k2 k2Var;
        if (z && bdVar.a == 0 && (actionBarOverlayLayout = this.n) != null) {
            actionBarOverlayLayout.k();
            ActionMenuView actionMenuView = ((u82) actionBarOverlayLayout.j).a.f;
            if (actionMenuView != null && (k2Var = actionMenuView.y) != null && k2Var.h()) {
                h(bdVar.h);
                return;
            }
        }
        WindowManager windowManager = (WindowManager) this.i.getSystemService("window");
        if (windowManager != null && bdVar.m && (adVar = bdVar.e) != null) {
            windowManager.removeView(adVar);
            if (z) {
                f(bdVar.a, bdVar, null);
            }
        }
        bdVar.k = false;
        bdVar.l = false;
        bdVar.m = false;
        bdVar.f = null;
        bdVar.n = true;
        if (this.J == bdVar) {
            this.J = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:72:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:85:0x010a  */
    public final boolean k(KeyEvent keyEvent) {
        View decorView;
        xx xxVar;
        n82 n82Var;
        pz0 pz0Var;
        boolean z;
        boolean z2;
        boolean zV;
        ActionMenuView actionMenuView;
        k2 k2Var;
        k2 k2Var2;
        k2 k2Var3;
        n3 n3Var = this.h;
        if (((!(n3Var instanceof mp0) && n3Var == null) || (decorView = this.j.getDecorView()) == null || !we2.d(decorView, keyEvent)) && (keyEvent.getKeyCode() != 82 || !this.k.f.dispatchKeyEvent(keyEvent))) {
            int keyCode = keyEvent.getKeyCode();
            if (keyEvent.getAction() == 0) {
                if (keyCode == 4) {
                    this.K = (keyEvent.getFlags() & 128) != 0;
                    return false;
                }
                if (keyCode == 82) {
                    if (keyEvent.getRepeatCount() == 0) {
                        bd bdVarQ = q(0);
                        if (!bdVarQ.m) {
                            v(bdVarQ, keyEvent);
                            return true;
                        }
                    }
                }
                return false;
            }
            if (keyCode != 4) {
                if (keyCode == 82) {
                    if (this.q == null) {
                        bd bdVarQ2 = q(0);
                        ActionBarOverlayLayout actionBarOverlayLayout = this.n;
                        Context context = this.i;
                        if (actionBarOverlayLayout != null) {
                            actionBarOverlayLayout.k();
                            Toolbar toolbar = ((u82) actionBarOverlayLayout.j).a;
                            if (toolbar.getVisibility() != 0 || (actionMenuView = toolbar.f) == null || !actionMenuView.x || ViewConfiguration.get(context).hasPermanentMenuKey()) {
                                z = bdVarQ2.m;
                                if (!z || bdVarQ2.l) {
                                    j(bdVarQ2, true);
                                    z2 = z;
                                } else {
                                    if (bdVarQ2.k) {
                                        if (bdVarQ2.o) {
                                            bdVarQ2.k = false;
                                            zV = v(bdVarQ2, keyEvent);
                                        } else {
                                            zV = true;
                                        }
                                        if (zV) {
                                            t(bdVarQ2, keyEvent);
                                            z2 = true;
                                        }
                                    }
                                    z2 = false;
                                }
                            } else {
                                ActionBarOverlayLayout actionBarOverlayLayout2 = this.n;
                                actionBarOverlayLayout2.k();
                                ActionMenuView actionMenuView2 = ((u82) actionBarOverlayLayout2.j).a.f;
                                if (actionMenuView2 == null || (k2Var2 = actionMenuView2.y) == null || !k2Var2.h()) {
                                    if (!this.N && v(bdVarQ2, keyEvent)) {
                                        ActionBarOverlayLayout actionBarOverlayLayout3 = this.n;
                                        actionBarOverlayLayout3.k();
                                        ActionMenuView actionMenuView3 = ((u82) actionBarOverlayLayout3.j).a.f;
                                        if (actionMenuView3 != null && (k2Var = actionMenuView3.y) != null && k2Var.l()) {
                                            z2 = true;
                                        }
                                    }
                                    z2 = false;
                                } else {
                                    ActionBarOverlayLayout actionBarOverlayLayout4 = this.n;
                                    actionBarOverlayLayout4.k();
                                    ActionMenuView actionMenuView4 = ((u82) actionBarOverlayLayout4.j).a.f;
                                    if (actionMenuView4 == null || (k2Var3 = actionMenuView4.y) == null || !k2Var3.c()) {
                                        z2 = false;
                                    } else {
                                        z2 = true;
                                    }
                                }
                            }
                        } else {
                            z = bdVarQ2.m;
                            if (z) {
                            }
                            j(bdVarQ2, true);
                            z2 = z;
                        }
                        if (z2) {
                            AudioManager audioManager = (AudioManager) context.getApplicationContext().getSystemService("audio");
                            if (audioManager != null) {
                                audioManager.playSoundEffect(0);
                                return true;
                            }
                            Log.w("AppCompatDelegate", "Couldn't get audio manager");
                            return true;
                        }
                    }
                }
                return false;
            }
            boolean z3 = this.K;
            this.K = false;
            bd bdVarQ3 = q(0);
            if (!bdVarQ3.m) {
                o2 o2Var = this.q;
                if (o2Var != null) {
                    o2Var.a();
                    return true;
                }
                lg2 lg2VarR = r();
                if (lg2VarR != null && (xxVar = lg2VarR.e) != null && (n82Var = ((u82) xxVar).a.O) != null && (pz0Var = n82Var.g) != null) {
                    if (n82Var == null) {
                        pz0Var = null;
                    }
                    if (pz0Var != null) {
                        pz0Var.collapseActionView();
                    }
                }
                return false;
            }
            if (!z3) {
                j(bdVarQ3, true);
                return true;
            }
        }
        return true;
    }

    public final void l(int i) {
        bd bdVarQ = q(i);
        if (bdVarQ.h != null) {
            Bundle bundle = new Bundle();
            bdVarQ.h.t(bundle);
            if (bundle.size() > 0) {
                bdVarQ.p = bundle;
            }
            bdVarQ.h.w();
            bdVarQ.h.clear();
        }
        bdVarQ.o = true;
        bdVarQ.n = true;
        if ((i == 108 || i == 0) && this.n != null) {
            bd bdVarQ2 = q(0);
            bdVarQ2.k = false;
            v(bdVarQ2, null);
        }
    }

    public final void m() {
        ViewGroup viewGroup;
        if (this.w) {
            return;
        }
        Context context = this.i;
        int[] iArr = kk1.j;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(iArr);
        if (!typedArrayObtainStyledAttributes.hasValue(115)) {
            typedArrayObtainStyledAttributes.recycle();
            dk.t("You need to use a Theme.AppCompat theme (or descendant) with this activity.");
            return;
        }
        byte b = 0;
        byte b2 = 1;
        if (typedArrayObtainStyledAttributes.getBoolean(124, false)) {
            c(1);
        } else if (typedArrayObtainStyledAttributes.getBoolean(115, false)) {
            c(108);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(116, false)) {
            c(109);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(117, false)) {
            c(10);
        }
        this.F = typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.recycle();
        n();
        this.j.getDecorView();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        if (this.G) {
            viewGroup = this.E ? (ViewGroup) layoutInflaterFrom.inflate(es.uma.seguridad.appbase.R.layout.abc_screen_simple_overlay_action_mode, (ViewGroup) null) : (ViewGroup) layoutInflaterFrom.inflate(es.uma.seguridad.appbase.R.layout.abc_screen_simple, (ViewGroup) null);
        } else if (this.F) {
            viewGroup = (ViewGroup) layoutInflaterFrom.inflate(es.uma.seguridad.appbase.R.layout.abc_dialog_title_material, (ViewGroup) null);
            this.D = false;
            this.C = false;
        } else if (this.C) {
            TypedValue typedValue = new TypedValue();
            context.getTheme().resolveAttribute(es.uma.seguridad.appbase.R.attr.actionBarTheme, typedValue, true);
            viewGroup = (ViewGroup) LayoutInflater.from(typedValue.resourceId != 0 ? new fv(context, typedValue.resourceId) : context).inflate(es.uma.seguridad.appbase.R.layout.abc_screen_toolbar, (ViewGroup) null);
            ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) viewGroup.findViewById(es.uma.seguridad.appbase.R.id.decor_content_parent);
            this.n = actionBarOverlayLayout;
            actionBarOverlayLayout.setWindowCallback(this.j.getCallback());
            if (this.D) {
                this.n.j(109);
            }
            if (this.A) {
                this.n.j(2);
            }
            if (this.B) {
                this.n.j(5);
            }
        } else {
            viewGroup = null;
        }
        if (viewGroup == null) {
            throw new IllegalArgumentException("AppCompat does not support the current theme features: { windowActionBar: " + this.C + ", windowActionBarOverlay: " + this.D + ", android:windowIsFloating: " + this.F + ", windowActionModeOverlay: " + this.E + ", windowNoTitle: " + this.G + " }");
        }
        vc vcVar = new vc(this, b);
        WeakHashMap weakHashMap = we2.a;
        qe2.c(viewGroup, vcVar);
        if (this.n == null) {
            this.y = (TextView) viewGroup.findViewById(es.uma.seguridad.appbase.R.id.title);
        }
        Method method = vf2.a;
        try {
            Method method2 = viewGroup.getClass().getMethod("makeOptionalFitsSystemWindows", null);
            if (!method2.isAccessible()) {
                method2.setAccessible(true);
            }
            method2.invoke(viewGroup, null);
        } catch (IllegalAccessException e) {
            Log.d("ViewUtils", "Could not invoke makeOptionalFitsSystemWindows", e);
        } catch (NoSuchMethodException unused) {
            Log.d("ViewUtils", "Could not find method makeOptionalFitsSystemWindows. Oh well...");
        } catch (InvocationTargetException e2) {
            Log.d("ViewUtils", "Could not invoke makeOptionalFitsSystemWindows", e2);
        }
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) viewGroup.findViewById(es.uma.seguridad.appbase.R.id.action_bar_activity_content);
        ViewGroup viewGroup2 = (ViewGroup) this.j.findViewById(R.id.content);
        if (viewGroup2 != null) {
            while (viewGroup2.getChildCount() > 0) {
                View childAt = viewGroup2.getChildAt(0);
                viewGroup2.removeViewAt(0);
                contentFrameLayout.addView(childAt);
            }
            viewGroup2.setId(-1);
            contentFrameLayout.setId(R.id.content);
            if (viewGroup2 instanceof FrameLayout) {
                ((FrameLayout) viewGroup2).setForeground(null);
            }
        }
        this.j.setContentView(viewGroup);
        contentFrameLayout.setAttachListener(new vc(this, b2));
        this.x = viewGroup;
        CharSequence charSequence = this.m;
        if (!TextUtils.isEmpty(charSequence)) {
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.n;
            if (actionBarOverlayLayout2 != null) {
                actionBarOverlayLayout2.setWindowTitle(charSequence);
            } else {
                lg2 lg2Var = this.l;
                if (lg2Var != null) {
                    u82 u82Var = (u82) lg2Var.e;
                    if (!u82Var.g) {
                        u82Var.h = charSequence;
                        if ((u82Var.b & 8) != 0) {
                            u82Var.a.setTitle(charSequence);
                        }
                    }
                } else {
                    TextView textView = this.y;
                    if (textView != null) {
                        textView.setText(charSequence);
                    }
                }
            }
        }
        ContentFrameLayout contentFrameLayout2 = (ContentFrameLayout) this.x.findViewById(R.id.content);
        View decorView = this.j.getDecorView();
        contentFrameLayout2.l.set(decorView.getPaddingLeft(), decorView.getPaddingTop(), decorView.getPaddingRight(), decorView.getPaddingBottom());
        WeakHashMap weakHashMap2 = we2.a;
        if (contentFrameLayout2.isLaidOut()) {
            contentFrameLayout2.requestLayout();
        }
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(iArr);
        typedArrayObtainStyledAttributes2.getValue(122, contentFrameLayout2.getMinWidthMajor());
        typedArrayObtainStyledAttributes2.getValue(123, contentFrameLayout2.getMinWidthMinor());
        if (typedArrayObtainStyledAttributes2.hasValue(120)) {
            typedArrayObtainStyledAttributes2.getValue(120, contentFrameLayout2.getFixedWidthMajor());
        }
        if (typedArrayObtainStyledAttributes2.hasValue(121)) {
            typedArrayObtainStyledAttributes2.getValue(121, contentFrameLayout2.getFixedWidthMinor());
        }
        if (typedArrayObtainStyledAttributes2.hasValue(118)) {
            typedArrayObtainStyledAttributes2.getValue(118, contentFrameLayout2.getFixedHeightMajor());
        }
        if (typedArrayObtainStyledAttributes2.hasValue(119)) {
            typedArrayObtainStyledAttributes2.getValue(119, contentFrameLayout2.getFixedHeightMinor());
        }
        typedArrayObtainStyledAttributes2.recycle();
        contentFrameLayout2.requestLayout();
        this.w = true;
        bd bdVarQ = q(0);
        if (this.N || bdVarQ.h != null) {
            return;
        }
        s(108);
    }

    public final void n() {
        if (this.j != null) {
            return;
        }
        dk.t("We have not been given a Window");
    }

    public final Context o() {
        Context context;
        lg2 lg2VarR = r();
        if (lg2VarR != null) {
            context = lg2VarR.b;
            if (context == null) {
                TypedValue typedValue = new TypedValue();
                lg2VarR.a.getTheme().resolveAttribute(es.uma.seguridad.appbase.R.attr.actionBarWidgetTheme, typedValue, true);
                int i = typedValue.resourceId;
                if (i != 0) {
                    ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(lg2VarR.a, i);
                    lg2VarR.b = contextThemeWrapper;
                    context = contextThemeWrapper;
                } else {
                    context = lg2VarR.a;
                    lg2VarR.b = context;
                }
            }
        } else {
            context = null;
        }
        return context == null ? this.i : context;
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        View mdVar;
        je jeVar = this.a0;
        View view2 = null;
        if (jeVar == null) {
            String string = this.i.obtainStyledAttributes(kk1.j).getString(114);
            if (string == null) {
                jeVar = new je();
                this.a0 = jeVar;
            } else {
                try {
                    je jeVar2 = (je) Class.forName(string).getDeclaredConstructor(null).newInstance(null);
                    this.a0 = jeVar2;
                    jeVar = jeVar2;
                } catch (Throwable th) {
                    Log.i("AppCompatDelegate", "Failed to instantiate custom view inflater " + string + ". Falling back to default.", th);
                    jeVar = new je();
                    this.a0 = jeVar;
                }
            }
        }
        int i = pd2.a;
        jeVar.getClass();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, kk1.y, 0, 0);
        byte b = 4;
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(4, 0);
        if (resourceId != 0) {
            Log.i("AppCompatViewInflater", "app:theme is now deprecated. Please move to using android:theme instead.");
        }
        typedArrayObtainStyledAttributes.recycle();
        Context fvVar = (resourceId == 0 || ((context instanceof fv) && ((fv) context).a == resourceId)) ? context : new fv(context, resourceId);
        str.getClass();
        switch (str.hashCode()) {
            case -1946472170:
                b = !str.equals("RatingBar") ? (byte) -1 : (byte) 0;
                break;
            case -1455429095:
                b = !str.equals("CheckedTextView") ? (byte) -1 : (byte) 1;
                break;
            case -1346021293:
                b = !str.equals("MultiAutoCompleteTextView") ? (byte) -1 : (byte) 2;
                break;
            case -938935918:
                b = !str.equals("TextView") ? (byte) -1 : (byte) 3;
                break;
            case -937446323:
                if (!str.equals("ImageButton")) {
                    b = -1;
                }
                break;
            case -658531749:
                b = !str.equals("SeekBar") ? (byte) -1 : (byte) 5;
                break;
            case -339785223:
                b = !str.equals("Spinner") ? (byte) -1 : (byte) 6;
                break;
            case 776382189:
                b = !str.equals("RadioButton") ? (byte) -1 : (byte) 7;
                break;
            case 799298502:
                b = !str.equals("ToggleButton") ? (byte) -1 : (byte) 8;
                break;
            case 1125864064:
                b = !str.equals("ImageView") ? (byte) -1 : (byte) 9;
                break;
            case 1413872058:
                b = !str.equals("AutoCompleteTextView") ? (byte) -1 : (byte) 10;
                break;
            case 1601505219:
                b = !str.equals("CheckBox") ? (byte) -1 : (byte) 11;
                break;
            case 1666676343:
                b = !str.equals("EditText") ? (byte) -1 : (byte) 12;
                break;
            case 2001146706:
                b = !str.equals("Button") ? (byte) -1 : (byte) 13;
                break;
            default:
                b = -1;
                break;
        }
        switch (b) {
            case 0:
                mdVar = new md(fvVar, attributeSet);
                break;
            case 1:
                mdVar = new rc(fvVar, attributeSet);
                break;
            case 2:
                mdVar = new jd(fvVar, attributeSet);
                break;
            case 3:
                mdVar = new ce(fvVar, attributeSet);
                break;
            case 4:
                mdVar = new hd(fvVar, attributeSet, es.uma.seguridad.appbase.R.attr.imageButtonStyle);
                break;
            case 5:
                mdVar = new od(fvVar, attributeSet);
                break;
            case 6:
                mdVar = new zd(fvVar, attributeSet);
                break;
            case 7:
                mdVar = new ld(fvVar, attributeSet);
                break;
            case EstadoUi.Error.$stable /* 8 */:
                he heVar = new he(fvVar, attributeSet, R.attr.buttonStyleToggle);
                s72.a(heVar, heVar.getContext());
                new be(heVar).d(attributeSet, R.attr.buttonStyleToggle);
                mdVar = heVar;
                break;
            case 9:
                mdVar = new id(fvVar, attributeSet, 0);
                break;
            case 10:
                mdVar = new nc(fvVar, attributeSet);
                break;
            case 11:
                mdVar = new qc(fvVar, attributeSet);
                break;
            case 12:
                mdVar = new gd(fvVar, attributeSet);
                break;
            case 13:
                mdVar = new pc(fvVar, attributeSet);
                break;
            default:
                mdVar = null;
                break;
        }
        if (mdVar == null && context != fvVar) {
            Object[] objArr = jeVar.a;
            if (str.equals("view")) {
                str = attributeSet.getAttributeValue(null, "class");
            }
            try {
                objArr[0] = fvVar;
                objArr[1] = attributeSet;
                if (-1 == str.indexOf(46)) {
                    int i2 = 0;
                    while (true) {
                        String[] strArr = je.d;
                        if (i2 < 3) {
                            View viewA = jeVar.a(fvVar, str, strArr[i2]);
                            if (viewA != null) {
                                objArr[0] = null;
                                objArr[1] = null;
                                view2 = viewA;
                            } else {
                                i2++;
                            }
                        } else {
                            objArr[0] = null;
                            objArr[1] = null;
                        }
                    }
                } else {
                    View viewA2 = jeVar.a(fvVar, str, null);
                    objArr[0] = null;
                    objArr[1] = null;
                    view2 = viewA2;
                }
            } catch (Exception unused) {
                objArr[0] = null;
                objArr[1] = null;
            } catch (Throwable th2) {
                objArr[0] = null;
                objArr[1] = null;
                throw th2;
            }
            mdVar = view2;
        }
        if (mdVar != null) {
            Context context2 = mdVar.getContext();
            if (context2 instanceof ContextWrapper) {
                WeakHashMap weakHashMap = we2.a;
                if (mdVar.hasOnClickListeners()) {
                    TypedArray typedArrayObtainStyledAttributes2 = context2.obtainStyledAttributes(attributeSet, je.c);
                    String string2 = typedArrayObtainStyledAttributes2.getString(0);
                    if (string2 != null) {
                        mdVar.setOnClickListener(new ie(mdVar, string2));
                    }
                    typedArrayObtainStyledAttributes2.recycle();
                }
            }
        }
        return mdVar;
    }

    public final y0 p(Context context) {
        yc ycVar = this.S;
        if (ycVar == null) {
            ke keVar = ke.l;
            if (keVar == null) {
                Context applicationContext = context.getApplicationContext();
                keVar = new ke(applicationContext, (LocationManager) applicationContext.getSystemService("location"));
                ke.l = keVar;
            }
            ycVar = new yc(this, keVar);
            this.S = ycVar;
        }
        return ycVar;
    }

    public final bd q(int i) {
        bd[] bdVarArr = this.I;
        if (bdVarArr == null || bdVarArr.length <= i) {
            bd[] bdVarArr2 = new bd[i + 1];
            if (bdVarArr != null) {
                System.arraycopy(bdVarArr, 0, bdVarArr2, 0, bdVarArr.length);
            }
            this.I = bdVarArr2;
            bdVarArr = bdVarArr2;
        }
        bd bdVar = bdVarArr[i];
        if (bdVar != null) {
            return bdVar;
        }
        bd bdVar2 = new bd();
        bdVar2.a = i;
        bdVar2.n = false;
        bdVarArr[i] = bdVar2;
        return bdVar2;
    }

    public final lg2 r() {
        lg2 lg2Var;
        m();
        if (this.C && (lg2Var = this.l) == null) {
            n3 n3Var = this.h;
            if (n3Var != null) {
                lg2Var = new lg2(n3Var);
                this.l = lg2Var;
            }
            if (lg2Var != null) {
                lg2Var.c(this.X);
            }
        }
        return this.l;
    }

    public final void s(int i) {
        this.V = (1 << i) | this.V;
        if (this.U) {
            return;
        }
        View decorView = this.j.getDecorView();
        WeakHashMap weakHashMap = we2.a;
        decorView.postOnAnimation(this.W);
        this.U = true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:80:0x015e, code lost:
    
        if (r14.getCount() > 0) goto L81;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void t(defpackage.bd r13, android.view.KeyEvent r14) {
        /*
            Method dump skipped, instruction units count: 444
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cd.t(bd, android.view.KeyEvent):void");
    }

    public final boolean u(bd bdVar, int i, KeyEvent keyEvent) {
        mz0 mz0Var;
        if (keyEvent.isSystem()) {
            return false;
        }
        if ((bdVar.k || v(bdVar, keyEvent)) && (mz0Var = bdVar.h) != null) {
            return mz0Var.performShortcut(i, keyEvent, 1);
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:59:0x00ce A[PHI: r6
  0x00ce: PHI (r6v2 mz0) = (r6v1 mz0), (r6v8 mz0) binds: [B:31:0x004c, B:57:0x00cb] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:64:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:68:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:71:0x00f5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:72:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:79:0x010a  */
    public final boolean v(bd bdVar, KeyEvent keyEvent) {
        mz0 mz0Var;
        ActionBarOverlayLayout actionBarOverlayLayout;
        ActionBarOverlayLayout actionBarOverlayLayout2;
        vc vcVar;
        Resources.Theme themeNewTheme;
        ActionBarOverlayLayout actionBarOverlayLayout3;
        ActionBarOverlayLayout actionBarOverlayLayout4;
        if (!this.N) {
            boolean z = bdVar.k;
            int i = bdVar.a;
            if (z) {
                return true;
            }
            bd bdVar2 = this.J;
            if (bdVar2 != null && bdVar2 != bdVar) {
                j(bdVar2, false);
            }
            Window.Callback callback = this.j.getCallback();
            if (callback != null) {
                bdVar.g = callback.onCreatePanelView(i);
            }
            boolean z2 = i == 0 || i == 108;
            if (z2 && (actionBarOverlayLayout4 = this.n) != null) {
                actionBarOverlayLayout4.k();
                ((u82) actionBarOverlayLayout4.j).l = true;
            }
            if (bdVar.g == null) {
                mz0 mz0Var2 = bdVar.h;
                if (mz0Var2 == null || bdVar.o) {
                    if (mz0Var2 == null) {
                        Context context = this.i;
                        if ((i == 0 || i == 108) && this.n != null) {
                            TypedValue typedValue = new TypedValue();
                            Resources.Theme theme = context.getTheme();
                            theme.resolveAttribute(es.uma.seguridad.appbase.R.attr.actionBarTheme, typedValue, true);
                            if (typedValue.resourceId != 0) {
                                themeNewTheme = context.getResources().newTheme();
                                themeNewTheme.setTo(theme);
                                themeNewTheme.applyStyle(typedValue.resourceId, true);
                                themeNewTheme.resolveAttribute(es.uma.seguridad.appbase.R.attr.actionBarWidgetTheme, typedValue, true);
                            } else {
                                theme.resolveAttribute(es.uma.seguridad.appbase.R.attr.actionBarWidgetTheme, typedValue, true);
                                themeNewTheme = null;
                            }
                            if (typedValue.resourceId != 0) {
                                if (themeNewTheme == null) {
                                    themeNewTheme = context.getResources().newTheme();
                                    themeNewTheme.setTo(theme);
                                }
                                themeNewTheme.applyStyle(typedValue.resourceId, true);
                            }
                            if (themeNewTheme != null) {
                                fv fvVar = new fv(context, 0);
                                fvVar.getTheme().setTo(themeNewTheme);
                                context = fvVar;
                            }
                        }
                        mz0 mz0Var3 = new mz0(context);
                        mz0Var3.e = this;
                        mz0 mz0Var4 = bdVar.h;
                        if (mz0Var3 != mz0Var4) {
                            if (mz0Var4 != null) {
                                mz0Var4.r(bdVar.i);
                            }
                            bdVar.h = mz0Var3;
                            wv0 wv0Var = bdVar.i;
                            if (wv0Var != null) {
                                mz0Var3.b(wv0Var, mz0Var3.a);
                            }
                        }
                        mz0Var2 = bdVar.h;
                        if (mz0Var2 != null) {
                            if (z2 && (actionBarOverlayLayout2 = this.n) != null) {
                                vcVar = this.o;
                                if (vcVar == null) {
                                    vcVar = new vc(this, (byte) 2);
                                    this.o = vcVar;
                                }
                                actionBarOverlayLayout2.l(mz0Var2, vcVar);
                            }
                            bdVar.h.w();
                            if (callback.onCreatePanelMenu(i, bdVar.h)) {
                                bdVar.o = false;
                            } else {
                                mz0Var = bdVar.h;
                                if (mz0Var != null) {
                                    if (mz0Var != null) {
                                        mz0Var.r(bdVar.i);
                                    }
                                    bdVar.h = null;
                                }
                                if (z2 && (actionBarOverlayLayout = this.n) != null) {
                                    actionBarOverlayLayout.l(null, this.o);
                                }
                            }
                        }
                    } else {
                        if (z2) {
                            vcVar = this.o;
                            if (vcVar == null) {
                                vcVar = new vc(this, (byte) 2);
                                this.o = vcVar;
                            }
                            actionBarOverlayLayout2.l(mz0Var2, vcVar);
                        }
                        bdVar.h.w();
                        if (callback.onCreatePanelMenu(i, bdVar.h)) {
                            mz0Var = bdVar.h;
                            if (mz0Var != null) {
                                if (mz0Var != null) {
                                    mz0Var.r(bdVar.i);
                                }
                                bdVar.h = null;
                            }
                            if (z2) {
                                actionBarOverlayLayout.l(null, this.o);
                            }
                        } else {
                            bdVar.o = false;
                        }
                    }
                }
                bdVar.h.w();
                Bundle bundle = bdVar.p;
                if (bundle != null) {
                    bdVar.h.s(bundle);
                    bdVar.p = null;
                }
                if (!callback.onPreparePanel(0, bdVar.g, bdVar.h)) {
                    if (z2 && (actionBarOverlayLayout3 = this.n) != null) {
                        actionBarOverlayLayout3.l(null, this.o);
                    }
                    bdVar.h.v();
                    return false;
                }
                bdVar.h.setQwertyMode(KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1);
                bdVar.h.v();
            }
            bdVar.k = true;
            bdVar.l = false;
            this.J = bdVar;
            return true;
        }
        return false;
    }

    public final void w() {
        if (this.w) {
            throw new AndroidRuntimeException("Window feature must be requested before adding content");
        }
    }

    @Override // android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }
}
