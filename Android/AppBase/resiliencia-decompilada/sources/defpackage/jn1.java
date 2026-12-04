package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.Log;
import android.util.TypedValue;
import es.uma.seguridad.appbase.R;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class jn1 {
    public static jn1 g;
    public WeakHashMap a;
    public final WeakHashMap b = new WeakHashMap(0);
    public TypedValue c;
    public boolean d;
    public ed e;
    public static final PorterDuff.Mode f = PorterDuff.Mode.SRC_IN;
    public static final in1 h = new in1(6);

    public static synchronized jn1 c() {
        jn1 jn1Var;
        jn1Var = g;
        if (jn1Var == null) {
            jn1Var = new jn1();
            g = jn1Var;
        }
        return jn1Var;
    }

    public static synchronized PorterDuffColorFilter f(int i, PorterDuff.Mode mode) {
        PorterDuffColorFilter porterDuffColorFilter;
        in1 in1Var = h;
        in1Var.getClass();
        int i2 = (31 + i) * 31;
        porterDuffColorFilter = (PorterDuffColorFilter) in1Var.c(Integer.valueOf(mode.hashCode() + i2));
        if (porterDuffColorFilter == null) {
            porterDuffColorFilter = new PorterDuffColorFilter(i, mode);
        }
        return porterDuffColorFilter;
    }

    public static void i(Drawable drawable, nt ntVar, int[] iArr) {
        if (c40.a(drawable) && drawable.mutate() != drawable) {
            Log.d("ResourceManagerInternal", "Mutated drawable is not the same instance as the input.");
            return;
        }
        boolean z = ntVar.b;
        if (!z && !ntVar.a) {
            drawable.clearColorFilter();
            return;
        }
        PorterDuffColorFilter porterDuffColorFilterF = null;
        ColorStateList colorStateList = z ? (ColorStateList) ntVar.c : null;
        PorterDuff.Mode mode = ntVar.a ? (PorterDuff.Mode) ntVar.d : f;
        if (colorStateList != null && mode != null) {
            porterDuffColorFilterF = f(colorStateList.getColorForState(iArr, 0), mode);
        }
        drawable.setColorFilter(porterDuffColorFilterF);
    }

    public final void a(Context context, int i, ColorStateList colorStateList) {
        WeakHashMap weakHashMap = this.a;
        if (weakHashMap == null) {
            weakHashMap = new WeakHashMap();
            this.a = weakHashMap;
        }
        ez1 ez1Var = (ez1) weakHashMap.get(context);
        if (ez1Var == null) {
            ez1Var = new ez1(0);
            this.a.put(context, ez1Var);
        }
        int i2 = ez1Var.i;
        if (i2 != 0 && i <= ez1Var.g[i2 - 1]) {
            ez1Var.e(i, colorStateList);
            return;
        }
        if (ez1Var.f && i2 >= ez1Var.g.length) {
            np0.r(ez1Var);
        }
        int i3 = ez1Var.i;
        if (i3 >= ez1Var.g.length) {
            int i4 = (i3 + 1) * 4;
            for (int i5 = 4; i5 < 32; i5++) {
                int i6 = (1 << i5) - 12;
                if (i4 <= i6) {
                    i4 = i6;
                    break;
                }
            }
            int i7 = i4 / 4;
            ez1Var.g = Arrays.copyOf(ez1Var.g, i7);
            ez1Var.h = Arrays.copyOf(ez1Var.h, i7);
        }
        ez1Var.g[i3] = i;
        ez1Var.h[i3] = colorStateList;
        ez1Var.i = i3 + 1;
    }

    public final Drawable b(Context context, int i) {
        Object obj;
        WeakReference weakReference;
        Drawable drawableNewDrawable;
        TypedValue typedValue = this.c;
        if (typedValue == null) {
            typedValue = new TypedValue();
            this.c = typedValue;
        }
        context.getResources().getValue(i, typedValue, true);
        long j = (((long) typedValue.assetCookie) << 32) | ((long) typedValue.data);
        synchronized (this) {
            kx0 kx0Var = (kx0) this.b.get(context);
            obj = null;
            if (kx0Var != null && (weakReference = (WeakReference) kx0Var.c(j)) != null) {
                Drawable.ConstantState constantState = (Drawable.ConstantState) weakReference.get();
                if (constantState != null) {
                    drawableNewDrawable = constantState.newDrawable(context.getResources());
                } else {
                    kx0Var.g(j);
                }
            }
            drawableNewDrawable = null;
        }
        if (drawableNewDrawable != null) {
            return drawableNewDrawable;
        }
        LayerDrawable layerDrawable = (this.e != null && i == R.drawable.abc_cab_background_top_material) ? new LayerDrawable(new Drawable[]{d(context, R.drawable.abc_cab_background_internal_bg), d(context, R.drawable.abc_cab_background_top_mtrl_alpha)}) : null;
        if (layerDrawable == null) {
            return layerDrawable;
        }
        layerDrawable.setChangingConfigurations(typedValue.changingConfigurations);
        synchronized (this) {
            try {
                Drawable.ConstantState constantState2 = layerDrawable.getConstantState();
                if (constantState2 == null) {
                    return layerDrawable;
                }
                kx0 kx0Var2 = (kx0) this.b.get(context);
                if (kx0Var2 == null) {
                    kx0Var2 = new kx0(obj);
                    this.b.put(context, kx0Var2);
                }
                kx0Var2.f(j, new WeakReference(constantState2));
                return layerDrawable;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final synchronized Drawable d(Context context, int i) {
        return e(context, i, false);
    }

    public final synchronized Drawable e(Context context, int i, boolean z) {
        Drawable drawableB;
        try {
            if (!this.d) {
                this.d = true;
                Drawable drawableD = d(context, R.drawable.abc_vector_test);
                if (drawableD == null || !"android.graphics.drawable.VectorDrawable".equals(drawableD.getClass().getName())) {
                    this.d = false;
                    throw new IllegalStateException("This app has been built with an incorrect configuration. Please configure your build for VectorDrawableCompat.");
                }
            }
            drawableB = b(context, i);
            if (drawableB == null) {
                drawableB = context.getDrawable(i);
            }
            if (drawableB != null) {
                drawableB = h(context, i, z, drawableB);
            }
            if (drawableB != null) {
                int i2 = c40.a;
            }
        } catch (Throwable th) {
            throw th;
        }
        return drawableB;
    }

    public final synchronized ColorStateList g(Context context, int i) {
        ColorStateList colorStateList;
        ez1 ez1Var;
        WeakHashMap weakHashMap = this.a;
        ColorStateList colorStateListC = null;
        colorStateList = (weakHashMap == null || (ez1Var = (ez1) weakHashMap.get(context)) == null) ? null : (ColorStateList) np0.m(ez1Var, i);
        if (colorStateList == null) {
            ed edVar = this.e;
            if (edVar != null) {
                colorStateListC = edVar.c(context, i);
            }
            if (colorStateListC != null) {
                a(context, i, colorStateListC);
            }
            colorStateList = colorStateListC;
        }
        return colorStateList;
    }

    public final Drawable h(Context context, int i, boolean z, Drawable drawable) {
        boolean z2;
        int iRound;
        PorterDuffColorFilter porterDuffColorFilterF;
        ColorStateList colorStateListG = g(context, i);
        PorterDuff.Mode mode = null;
        if (colorStateListG != null) {
            if (c40.a(drawable)) {
                drawable = drawable.mutate();
            }
            drawable.setTintList(colorStateListG);
            if (this.e != null && i == R.drawable.abc_switch_thumb_material) {
                mode = PorterDuff.Mode.MULTIPLY;
            }
            if (mode != null) {
                drawable.setTintMode(mode);
            }
            return drawable;
        }
        ed edVar = this.e;
        int i2 = R.attr.colorControlNormal;
        if (edVar != null) {
            if (i == R.drawable.abc_seekbar_track_material) {
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                Drawable drawableFindDrawableByLayerId = layerDrawable.findDrawableByLayerId(android.R.id.background);
                int iC = s72.c(context, R.attr.colorControlNormal);
                PorterDuff.Mode mode2 = fd.b;
                ed.e(drawableFindDrawableByLayerId, iC, mode2);
                ed.e(layerDrawable.findDrawableByLayerId(android.R.id.secondaryProgress), s72.c(context, R.attr.colorControlNormal), mode2);
                ed.e(layerDrawable.findDrawableByLayerId(android.R.id.progress), s72.c(context, R.attr.colorControlActivated), mode2);
                return drawable;
            }
            if (i == R.drawable.abc_ratingbar_material || i == R.drawable.abc_ratingbar_indicator_material || i == R.drawable.abc_ratingbar_small_material) {
                LayerDrawable layerDrawable2 = (LayerDrawable) drawable;
                Drawable drawableFindDrawableByLayerId2 = layerDrawable2.findDrawableByLayerId(android.R.id.background);
                int iB = s72.b(context, R.attr.colorControlNormal);
                PorterDuff.Mode mode3 = fd.b;
                ed.e(drawableFindDrawableByLayerId2, iB, mode3);
                ed.e(layerDrawable2.findDrawableByLayerId(android.R.id.secondaryProgress), s72.c(context, R.attr.colorControlActivated), mode3);
                ed.e(layerDrawable2.findDrawableByLayerId(android.R.id.progress), s72.c(context, R.attr.colorControlActivated), mode3);
                return drawable;
            }
        }
        ed edVar2 = this.e;
        boolean z3 = false;
        if (edVar2 != null) {
            PorterDuff.Mode mode4 = fd.b;
            if (ed.a((int[]) edVar2.b, i)) {
                z2 = true;
                iRound = -1;
            } else {
                if (ed.a((int[]) edVar2.d, i)) {
                    i2 = R.attr.colorControlActivated;
                } else {
                    boolean zA = ed.a((int[]) edVar2.e, i);
                    i2 = android.R.attr.colorBackground;
                    if (zA) {
                        mode4 = PorterDuff.Mode.MULTIPLY;
                    } else if (i == R.drawable.abc_list_divider_mtrl_alpha) {
                        iRound = Math.round(40.8f);
                        i2 = android.R.attr.colorForeground;
                        z2 = true;
                    } else {
                        if (i != R.drawable.abc_dialog_material_background) {
                            z2 = false;
                            i2 = 0;
                        }
                        iRound = -1;
                    }
                }
                z2 = true;
                iRound = -1;
            }
            if (z2) {
                Drawable drawableMutate = c40.a(drawable) ? drawable.mutate() : drawable;
                int iC2 = s72.c(context, i2);
                synchronized (fd.class) {
                    porterDuffColorFilterF = f(iC2, mode4);
                }
                drawableMutate.setColorFilter(porterDuffColorFilterF);
                if (iRound != -1) {
                    drawableMutate.setAlpha(iRound);
                }
                z3 = true;
            }
        }
        if (z3 || !z) {
            return drawable;
        }
        return null;
    }
}
