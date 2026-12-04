package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import androidx.appcompat.widget.ActionBarContextView;
import es.uma.seguridad.appbase.R;
import java.lang.reflect.Method;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class vc implements l81, lu, zz0 {
    public final /* synthetic */ byte f;
    public final /* synthetic */ cd g;

    public /* synthetic */ vc(cd cdVar, byte b) {
        this.f = b;
        this.g = cdVar;
    }

    @Override // defpackage.l81
    public th2 a(View view, th2 th2Var) {
        boolean z;
        th2 th2VarB;
        gh2 ah2Var;
        boolean z2;
        qh2 qh2Var = th2Var.a;
        int i = qh2Var.m().b;
        cd cdVar = this.g;
        Context context = cdVar.i;
        int i2 = qh2Var.m().b;
        ActionBarContextView actionBarContextView = cdVar.r;
        if (actionBarContextView == null || !(actionBarContextView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            z = false;
        } else {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) cdVar.r.getLayoutParams();
            if (cdVar.r.isShown()) {
                if (cdVar.Y == null) {
                    cdVar.Y = new Rect();
                    cdVar.Z = new Rect();
                }
                Rect rect = cdVar.Y;
                Rect rect2 = cdVar.Z;
                rect.set(qh2Var.m().a, qh2Var.m().b, qh2Var.m().c, qh2Var.m().d);
                ViewGroup viewGroup = cdVar.x;
                Method method = vf2.a;
                if (method != null) {
                    try {
                        method.invoke(viewGroup, rect, rect2);
                    } catch (Exception e) {
                        Log.d("ViewUtils", "Could not invoke computeFitSystemWindows", e);
                    }
                }
                int i3 = rect.top;
                int i4 = rect.left;
                int i5 = rect.right;
                ViewGroup viewGroup2 = cdVar.x;
                WeakHashMap weakHashMap = we2.a;
                th2 th2VarA = re2.a(viewGroup2);
                int i6 = th2VarA == null ? 0 : th2VarA.a.m().a;
                int i7 = th2VarA == null ? 0 : th2VarA.a.m().c;
                if (marginLayoutParams.topMargin == i3 && marginLayoutParams.leftMargin == i4 && marginLayoutParams.rightMargin == i5) {
                    z2 = false;
                } else {
                    marginLayoutParams.topMargin = i3;
                    marginLayoutParams.leftMargin = i4;
                    marginLayoutParams.rightMargin = i5;
                    z2 = true;
                }
                if (i3 <= 0 || cdVar.z != null) {
                    View view2 = cdVar.z;
                    if (view2 != null) {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view2.getLayoutParams();
                        int i8 = marginLayoutParams2.height;
                        int i9 = marginLayoutParams.topMargin;
                        if (i8 != i9 || marginLayoutParams2.leftMargin != i6 || marginLayoutParams2.rightMargin != i7) {
                            marginLayoutParams2.height = i9;
                            marginLayoutParams2.leftMargin = i6;
                            marginLayoutParams2.rightMargin = i7;
                            cdVar.z.setLayoutParams(marginLayoutParams2);
                        }
                    }
                } else {
                    View view3 = new View(context);
                    cdVar.z = view3;
                    view3.setVisibility(8);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, marginLayoutParams.topMargin, 51);
                    layoutParams.leftMargin = i6;
                    layoutParams.rightMargin = i7;
                    cdVar.x.addView(cdVar.z, -1, layoutParams);
                }
                View view4 = cdVar.z;
                z = view4 != null;
                if (z && view4.getVisibility() != 0) {
                    View view5 = cdVar.z;
                    view5.setBackgroundColor((view5.getWindowSystemUiVisibility() & 8192) != 0 ? context.getColor(R.color.abc_decor_view_status_guard_light) : context.getColor(R.color.abc_decor_view_status_guard));
                }
                if (!cdVar.E && z) {
                    i2 = 0;
                }
            } else if (marginLayoutParams.topMargin != 0) {
                marginLayoutParams.topMargin = 0;
                z = false;
                z2 = true;
            } else {
                z = false;
                z2 = false;
            }
            if (z2) {
                cdVar.r.setLayoutParams(marginLayoutParams);
            }
        }
        View view6 = cdVar.z;
        if (view6 != null) {
            view6.setVisibility(z ? 0 : 8);
        }
        if (i != i2) {
            int i10 = qh2Var.m().a;
            int i11 = qh2Var.m().c;
            int i12 = qh2Var.m().d;
            int i13 = Build.VERSION.SDK_INT;
            if (i13 >= 36) {
                ah2Var = new fh2(th2Var);
            } else if (i13 >= 35) {
                ah2Var = new eh2(th2Var);
            } else if (i13 >= 34) {
                ah2Var = new dh2(th2Var);
            } else if (i13 >= 31) {
                ah2Var = new ch2(th2Var);
            } else if (i13 >= 30) {
                ah2Var = new bh2(th2Var);
            } else {
                ah2Var = i13 >= 29 ? new ah2(th2Var) : new yg2(th2Var);
            }
            ah2Var.h(zk0.b(i10, i2, i11, i12));
            th2VarB = ah2Var.b();
        } else {
            th2VarB = th2Var;
        }
        WeakHashMap weakHashMap2 = we2.a;
        WindowInsets windowInsetsB = th2VarB.b();
        if (windowInsetsB == null) {
            return th2VarB;
        }
        WindowInsets windowInsetsOnApplyWindowInsets = view.onApplyWindowInsets(windowInsetsB);
        return !windowInsetsOnApplyWindowInsets.equals(windowInsetsB) ? th2.c(windowInsetsOnApplyWindowInsets, view) : th2VarB;
    }

    @Override // defpackage.zz0
    public void b(mz0 mz0Var, boolean z) {
        bd bdVar;
        byte b = this.f;
        cd cdVar = this.g;
        switch (b) {
            case 2:
                cdVar.h(mz0Var);
                break;
            default:
                mz0 mz0VarK = mz0Var.k();
                int i = 0;
                boolean z2 = mz0VarK != mz0Var;
                if (z2) {
                    mz0Var = mz0VarK;
                }
                bd[] bdVarArr = cdVar.I;
                int length = bdVarArr != null ? bdVarArr.length : 0;
                while (true) {
                    if (i >= length) {
                        bdVar = null;
                    } else {
                        bdVar = bdVarArr[i];
                        if (bdVar == null || bdVar.h != mz0Var) {
                            i++;
                        }
                    }
                }
                if (bdVar != null) {
                    if (!z2) {
                        cdVar.j(bdVar, z);
                    } else {
                        cdVar.f(bdVar.a, bdVar, mz0VarK);
                        cdVar.j(bdVar, true);
                    }
                }
                break;
        }
    }

    @Override // defpackage.zz0
    public boolean l(mz0 mz0Var) {
        Window.Callback callback;
        byte b = this.f;
        cd cdVar = this.g;
        switch (b) {
            case 2:
                Window.Callback callback2 = cdVar.j.getCallback();
                if (callback2 != null) {
                    callback2.onMenuOpened(108, mz0Var);
                }
                break;
            default:
                if (mz0Var == mz0Var.k() && cdVar.C && (callback = cdVar.j.getCallback()) != null && !cdVar.N) {
                    callback.onMenuOpened(108, mz0Var);
                }
                break;
        }
        return true;
    }
}
