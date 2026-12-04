package defpackage;

import android.R;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.res.TypedArray;
import android.view.KeyEvent;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import androidx.appcompat.widget.ActionBarContainer;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.Toolbar;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class lg2 implements b2 {
    public static final AccelerateInterpolator x = new AccelerateInterpolator();
    public static final DecelerateInterpolator y = new DecelerateInterpolator();
    public Context a;
    public Context b;
    public ActionBarOverlayLayout c;
    public ActionBarContainer d;
    public xx e;
    public ActionBarContextView f;
    public final View g;
    public boolean h;
    public kg2 i;
    public kg2 j;
    public sk0 k;
    public boolean l;
    public final ArrayList m;
    public int n;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public rf2 s;
    public boolean t;
    public final jg2 u;
    public final jg2 v;
    public final gh1 w;

    public lg2(Activity activity, boolean z) {
        new ArrayList();
        this.m = new ArrayList();
        this.n = 0;
        this.o = true;
        this.r = true;
        this.u = new jg2(this, (byte) 0);
        this.v = new jg2(this, (byte) 1);
        this.w = new gh1((Object) this, (byte) 24);
        View decorView = activity.getWindow().getDecorView();
        b(decorView);
        if (z) {
            return;
        }
        this.g = decorView.findViewById(R.id.content);
    }

    public final void a(boolean z) {
        pf2 pf2VarH;
        pf2 pf2VarH2;
        boolean z2 = this.q;
        if (z) {
            if (!z2) {
                this.q = true;
                ActionBarOverlayLayout actionBarOverlayLayout = this.c;
                if (actionBarOverlayLayout != null) {
                    actionBarOverlayLayout.setShowingForActionMode(true);
                }
                d(false);
            }
        } else if (z2) {
            this.q = false;
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.c;
            if (actionBarOverlayLayout2 != null) {
                actionBarOverlayLayout2.setShowingForActionMode(false);
            }
            d(false);
        }
        ActionBarContainer actionBarContainer = this.d;
        WeakHashMap weakHashMap = we2.a;
        boolean zIsLaidOut = actionBarContainer.isLaidOut();
        xx xxVar = this.e;
        if (!zIsLaidOut) {
            if (z) {
                ((u82) xxVar).a.setVisibility(4);
                this.f.setVisibility(0);
                return;
            } else {
                ((u82) xxVar).a.setVisibility(0);
                this.f.setVisibility(8);
                return;
            }
        }
        if (z) {
            u82 u82Var = (u82) xxVar;
            pf2VarH = we2.a(u82Var.a);
            pf2VarH.a(0.0f);
            pf2VarH.c(100L);
            pf2VarH.d(new t82(u82Var, 4));
            pf2VarH2 = this.f.h(0, 200L);
        } else {
            u82 u82Var2 = (u82) xxVar;
            pf2 pf2VarA = we2.a(u82Var2.a);
            pf2VarA.a(1.0f);
            pf2VarA.c(200L);
            pf2VarA.d(new t82(u82Var2, 0));
            pf2VarH = this.f.h(8, 100L);
            pf2VarH2 = pf2VarA;
        }
        rf2 rf2Var = new rf2();
        ArrayList arrayList = rf2Var.a;
        arrayList.add(pf2VarH);
        View view = (View) pf2VarH.a.get();
        long duration = view != null ? view.animate().getDuration() : 0L;
        View view2 = (View) pf2VarH2.a.get();
        if (view2 != null) {
            view2.animate().setStartDelay(duration);
        }
        arrayList.add(pf2VarH2);
        rf2Var.b();
    }

    public final void b(View view) {
        xx wrapper;
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) view.findViewById(es.uma.seguridad.appbase.R.id.decor_content_parent);
        this.c = actionBarOverlayLayout;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setActionBarVisibilityCallback(this);
        }
        KeyEvent.Callback callbackFindViewById = view.findViewById(es.uma.seguridad.appbase.R.id.action_bar);
        if (callbackFindViewById instanceof xx) {
            wrapper = (xx) callbackFindViewById;
        } else {
            if (!(callbackFindViewById instanceof Toolbar)) {
                throw new IllegalStateException("Can't make a decor toolbar out of ".concat(callbackFindViewById != null ? callbackFindViewById.getClass().getSimpleName() : "null"));
            }
            wrapper = ((Toolbar) callbackFindViewById).getWrapper();
        }
        this.e = wrapper;
        this.f = (ActionBarContextView) view.findViewById(es.uma.seguridad.appbase.R.id.action_context_bar);
        ActionBarContainer actionBarContainer = (ActionBarContainer) view.findViewById(es.uma.seguridad.appbase.R.id.action_bar_container);
        this.d = actionBarContainer;
        xx xxVar = this.e;
        if (xxVar == null || this.f == null || actionBarContainer == null) {
            dk.t(lg2.class.getSimpleName().concat(" can only be used with a compatible window decor layout"));
            return;
        }
        Context context = ((u82) xxVar).a.getContext();
        this.a = context;
        if ((((u82) this.e).b & 4) != 0) {
            this.h = true;
        }
        int i = context.getApplicationInfo().targetSdkVersion;
        this.e.getClass();
        if (context.getResources().getBoolean(es.uma.seguridad.appbase.R.bool.abc_action_bar_embed_tabs)) {
            this.d.setTabContainer(null);
            ((u82) this.e).getClass();
        } else {
            ((u82) this.e).getClass();
            this.d.setTabContainer(null);
        }
        this.e.getClass();
        ((u82) this.e).a.setCollapsible(false);
        this.c.setHasNonEmbeddedTabs(false);
        TypedArray typedArrayObtainStyledAttributes = this.a.obtainStyledAttributes(null, kk1.a, es.uma.seguridad.appbase.R.attr.actionBarStyle, 0);
        if (typedArrayObtainStyledAttributes.getBoolean(14, false)) {
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.c;
            if (!actionBarOverlayLayout2.m) {
                dk.t("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
                return;
            } else {
                this.t = true;
                actionBarOverlayLayout2.setHideOnContentScrollEnabled(true);
            }
        }
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(12, 0);
        if (dimensionPixelSize != 0) {
            ActionBarContainer actionBarContainer2 = this.d;
            WeakHashMap weakHashMap = we2.a;
            actionBarContainer2.setElevation(dimensionPixelSize);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void c(boolean z) {
        if (this.h) {
            return;
        }
        int i = z ? 4 : 0;
        u82 u82Var = (u82) this.e;
        int i2 = u82Var.b;
        this.h = true;
        u82Var.a((i & 4) | (i2 & (-5)));
    }

    public final void d(boolean z) {
        boolean z2 = this.q || !this.p;
        boolean z3 = this.r;
        final gh1 gh1Var = this.w;
        View view = this.g;
        if (!z2) {
            if (z3) {
                this.r = false;
                rf2 rf2Var = this.s;
                if (rf2Var != null) {
                    rf2Var.a();
                }
                int i = this.n;
                jg2 jg2Var = this.u;
                if (i != 0 || !z) {
                    jg2Var.a();
                    return;
                }
                this.d.setAlpha(1.0f);
                this.d.setTransitioning(true);
                rf2 rf2Var2 = new rf2();
                float f = -this.d.getHeight();
                if (z) {
                    int[] iArr = {0, 0};
                    this.d.getLocationInWindow(iArr);
                    f -= iArr[1];
                }
                pf2 pf2VarA = we2.a(this.d);
                pf2VarA.e(f);
                final View view2 = (View) pf2VarA.a.get();
                if (view2 != null) {
                    view2.animate().setUpdateListener(gh1Var != null ? new ValueAnimator.AnimatorUpdateListener(view2) { // from class: of2
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            ((View) ((lg2) this.a.g).d.getParent()).invalidate();
                        }
                    } : null);
                }
                boolean z4 = rf2Var2.e;
                ArrayList arrayList = rf2Var2.a;
                if (!z4) {
                    arrayList.add(pf2VarA);
                }
                if (this.o && view != null) {
                    pf2 pf2VarA2 = we2.a(view);
                    pf2VarA2.e(f);
                    if (!rf2Var2.e) {
                        arrayList.add(pf2VarA2);
                    }
                }
                boolean z5 = rf2Var2.e;
                if (!z5) {
                    rf2Var2.c = x;
                }
                if (!z5) {
                    rf2Var2.b = 250L;
                }
                if (!z5) {
                    rf2Var2.d = jg2Var;
                }
                this.s = rf2Var2;
                rf2Var2.b();
                return;
            }
            return;
        }
        if (z3) {
            return;
        }
        this.r = true;
        rf2 rf2Var3 = this.s;
        if (rf2Var3 != null) {
            rf2Var3.a();
        }
        this.d.setVisibility(0);
        int i2 = this.n;
        jg2 jg2Var2 = this.v;
        if (i2 == 0 && z) {
            this.d.setTranslationY(0.0f);
            float f2 = -this.d.getHeight();
            if (z) {
                int[] iArr2 = {0, 0};
                this.d.getLocationInWindow(iArr2);
                f2 -= iArr2[1];
            }
            this.d.setTranslationY(f2);
            rf2 rf2Var4 = new rf2();
            pf2 pf2VarA3 = we2.a(this.d);
            pf2VarA3.e(0.0f);
            final View view3 = (View) pf2VarA3.a.get();
            if (view3 != null) {
                view3.animate().setUpdateListener(gh1Var != null ? new ValueAnimator.AnimatorUpdateListener(view3) { // from class: of2
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        ((View) ((lg2) this.a.g).d.getParent()).invalidate();
                    }
                } : null);
            }
            boolean z6 = rf2Var4.e;
            ArrayList arrayList2 = rf2Var4.a;
            if (!z6) {
                arrayList2.add(pf2VarA3);
            }
            if (this.o && view != null) {
                view.setTranslationY(f2);
                pf2 pf2VarA4 = we2.a(view);
                pf2VarA4.e(0.0f);
                if (!rf2Var4.e) {
                    arrayList2.add(pf2VarA4);
                }
            }
            boolean z7 = rf2Var4.e;
            if (!z7) {
                rf2Var4.c = y;
            }
            if (!z7) {
                rf2Var4.b = 250L;
            }
            if (!z7) {
                rf2Var4.d = jg2Var2;
            }
            this.s = rf2Var4;
            rf2Var4.b();
        } else {
            this.d.setAlpha(1.0f);
            this.d.setTranslationY(0.0f);
            if (this.o && view != null) {
                view.setTranslationY(0.0f);
            }
            jg2Var2.a();
        }
        ActionBarOverlayLayout actionBarOverlayLayout = this.c;
        if (actionBarOverlayLayout != null) {
            WeakHashMap weakHashMap = we2.a;
            actionBarOverlayLayout.requestApplyInsets();
        }
    }

    public lg2(n3 n3Var) {
        new ArrayList();
        this.m = new ArrayList();
        this.n = 0;
        this.o = true;
        this.r = true;
        this.u = new jg2(this, (byte) 0);
        this.v = new jg2(this, (byte) 1);
        this.w = new gh1((Object) this, (byte) 24);
        b(n3Var.getWindow().getDecorView());
    }
}
