package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.util.Log;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import android.widget.TextView;
import es.uma.seguridad.appbase.R;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class qm extends uz0 implements View.OnKeyListener, PopupWindow.OnDismissListener {
    public boolean A;
    public zz0 B;
    public ViewTreeObserver C;
    public PopupWindow.OnDismissListener D;
    public boolean E;
    public final Context g;
    public final int h;
    public final int i;
    public final boolean j;
    public final Handler k;
    public View s;
    public View t;
    public int u;
    public boolean v;
    public boolean w;
    public int x;
    public int y;
    public final ArrayList l = new ArrayList();
    public final ArrayList m = new ArrayList();
    public final rd n = new rd(this, 2);
    public final b7 o = new b7(this, 1);
    public final p1 p = new p1((Object) this, (byte) 6);
    public int q = 0;
    public int r = 0;
    public boolean z = false;

    public qm(Context context, View view, int i, boolean z) {
        this.g = context;
        this.s = view;
        this.i = i;
        this.j = z;
        WeakHashMap weakHashMap = we2.a;
        this.u = view.getLayoutDirection() == 1 ? (byte) 0 : (byte) 1;
        Resources resources = context.getResources();
        this.h = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.k = new Handler();
    }

    @Override // defpackage.zw1
    public final boolean a() {
        ArrayList arrayList = this.m;
        return arrayList.size() > 0 && ((pm) arrayList.get(0)).a.D.isShowing();
    }

    @Override // defpackage.a01
    public final void b(mz0 mz0Var, boolean z) {
        ArrayList arrayList = this.m;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                i = -1;
                break;
            } else if (mz0Var == ((pm) arrayList.get(i)).b) {
                break;
            } else {
                i++;
            }
        }
        if (i < 0) {
            return;
        }
        int i2 = i + 1;
        if (i2 < arrayList.size()) {
            ((pm) arrayList.get(i2)).b.c(false);
        }
        pm pmVar = (pm) arrayList.remove(i);
        mz0 mz0Var2 = pmVar.b;
        yz0 yz0Var = pmVar.a;
        kd kdVar = yz0Var.D;
        mz0Var2.r(this);
        if (this.E) {
            kdVar.setExitTransition(null);
            kdVar.setAnimationStyle(0);
        }
        yz0Var.dismiss();
        int size2 = arrayList.size();
        if (size2 > 0) {
            this.u = ((pm) arrayList.get(size2 - 1)).c;
        } else {
            View view = this.s;
            WeakHashMap weakHashMap = we2.a;
            this.u = view.getLayoutDirection() == 1 ? 0 : 1;
        }
        if (size2 != 0) {
            if (z) {
                ((pm) arrayList.get(0)).b.c(false);
                return;
            }
            return;
        }
        dismiss();
        zz0 zz0Var = this.B;
        if (zz0Var != null) {
            zz0Var.b(mz0Var, true);
        }
        ViewTreeObserver viewTreeObserver = this.C;
        if (viewTreeObserver != null) {
            if (viewTreeObserver.isAlive()) {
                this.C.removeGlobalOnLayoutListener(this.n);
            }
            this.C = null;
        }
        this.t.removeOnAttachStateChangeListener(this.o);
        this.D.onDismiss();
    }

    @Override // defpackage.zw1
    public final void c() {
        if (a()) {
            return;
        }
        ArrayList arrayList = this.l;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            u((mz0) obj);
        }
        arrayList.clear();
        View view = this.s;
        this.t = view;
        if (view != null) {
            boolean z = this.C == null;
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            this.C = viewTreeObserver;
            if (z) {
                viewTreeObserver.addOnGlobalLayoutListener(this.n);
            }
            this.t.addOnAttachStateChangeListener(this.o);
        }
    }

    @Override // defpackage.zw1
    public final void dismiss() {
        ArrayList arrayList = this.m;
        int size = arrayList.size();
        if (size > 0) {
            pm[] pmVarArr = (pm[]) arrayList.toArray(new pm[size]);
            for (int i = size - 1; i >= 0; i--) {
                pm pmVar = pmVarArr[i];
                if (pmVar.a.D.isShowing()) {
                    pmVar.a.dismiss();
                }
            }
        }
    }

    @Override // defpackage.a01
    public final void e(zz0 zz0Var) {
        this.B = zz0Var;
    }

    @Override // defpackage.a01
    public final void g() {
        ArrayList arrayList = this.m;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ListAdapter adapter = ((pm) obj).a.h.getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                adapter = ((HeaderViewListAdapter) adapter).getWrappedAdapter();
            }
            ((jz0) adapter).notifyDataSetChanged();
        }
    }

    @Override // defpackage.zw1
    public final e40 h() {
        ArrayList arrayList = this.m;
        if (arrayList.isEmpty()) {
            return null;
        }
        return ((pm) arrayList.get(arrayList.size() - 1)).a.h;
    }

    @Override // defpackage.a01
    public final boolean j(f12 f12Var) {
        ArrayList arrayList = this.m;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            pm pmVar = (pm) obj;
            if (f12Var == pmVar.b) {
                pmVar.a.h.requestFocus();
                return true;
            }
        }
        if (!f12Var.hasVisibleItems()) {
            return false;
        }
        l(f12Var);
        zz0 zz0Var = this.B;
        if (zz0Var != null) {
            zz0Var.l(f12Var);
        }
        return true;
    }

    @Override // defpackage.a01
    public final boolean k() {
        return false;
    }

    @Override // defpackage.uz0
    public final void l(mz0 mz0Var) {
        mz0Var.b(this, this.g);
        if (a()) {
            u(mz0Var);
        } else {
            this.l.add(mz0Var);
        }
    }

    @Override // defpackage.uz0
    public final void n(View view) {
        if (this.s != view) {
            this.s = view;
            int i = this.q;
            WeakHashMap weakHashMap = we2.a;
            this.r = Gravity.getAbsoluteGravity(i, view.getLayoutDirection());
        }
    }

    @Override // defpackage.uz0
    public final void o(boolean z) {
        this.z = z;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        pm pmVar;
        ArrayList arrayList = this.m;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                pmVar = null;
                break;
            }
            pmVar = (pm) arrayList.get(i);
            if (!pmVar.a.D.isShowing()) {
                break;
            } else {
                i++;
            }
        }
        if (pmVar != null) {
            pmVar.b.c(false);
        }
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    @Override // defpackage.uz0
    public final void p(int i) {
        if (this.q != i) {
            this.q = i;
            View view = this.s;
            WeakHashMap weakHashMap = we2.a;
            this.r = Gravity.getAbsoluteGravity(i, view.getLayoutDirection());
        }
    }

    @Override // defpackage.uz0
    public final void q(int i) {
        this.v = true;
        this.x = i;
    }

    @Override // defpackage.uz0
    public final void r(PopupWindow.OnDismissListener onDismissListener) {
        this.D = onDismissListener;
    }

    @Override // defpackage.uz0
    public final void s(boolean z) {
        this.A = z;
    }

    @Override // defpackage.uz0
    public final void t(int i) {
        this.w = true;
        this.y = i;
    }

    /* JADX WARN: Code duplicated, block: B:68:0x0162  */
    /* JADX WARN: Code duplicated, block: B:70:0x0166  */
    public final void u(mz0 mz0Var) {
        boolean z;
        int i;
        View childAt;
        pm pmVar;
        int i2;
        MenuItem item;
        jz0 jz0Var;
        int headersCount;
        int firstVisiblePosition;
        Context context = this.g;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        jz0 jz0Var2 = new jz0(mz0Var, layoutInflaterFrom, this.j, R.layout.abc_cascading_menu_item_layout);
        if (!a() && this.z) {
            jz0Var2.h = true;
        } else if (a()) {
            int size = mz0Var.f.size();
            int i3 = 0;
            while (true) {
                if (i3 >= size) {
                    z = false;
                    break;
                }
                MenuItem item2 = mz0Var.getItem(i3);
                if (item2.isVisible() && item2.getIcon() != null) {
                    z = true;
                    break;
                }
                i3++;
            }
            jz0Var2.h = z;
        }
        int iM = uz0.m(jz0Var2, context, this.h);
        yz0 yz0Var = new yz0(context, null, this.i);
        yz0Var.G = this.p;
        yz0Var.u = this;
        kd kdVar = yz0Var.D;
        kdVar.setOnDismissListener(this);
        yz0Var.t = this.s;
        yz0Var.q = this.r;
        yz0Var.C = true;
        kdVar.setFocusable(true);
        kdVar.setInputMethodMode(2);
        yz0Var.p(jz0Var2);
        yz0Var.r(iM);
        yz0Var.q = this.r;
        ArrayList arrayList = this.m;
        if (arrayList.size() > 0) {
            pmVar = (pm) arrayList.get(arrayList.size() - 1);
            mz0 mz0Var2 = pmVar.b;
            int size2 = mz0Var2.f.size();
            int i4 = 0;
            while (true) {
                if (i4 >= size2) {
                    i = 0;
                    item = null;
                    break;
                }
                item = mz0Var2.getItem(i4);
                if (item.hasSubMenu()) {
                    i = 0;
                    if (mz0Var == item.getSubMenu()) {
                        break;
                    }
                }
                i4++;
            }
            if (item == null) {
                childAt = null;
            } else {
                e40 e40Var = pmVar.a.h;
                ListAdapter adapter = e40Var.getAdapter();
                if (adapter instanceof HeaderViewListAdapter) {
                    HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                    headersCount = headerViewListAdapter.getHeadersCount();
                    jz0Var = (jz0) headerViewListAdapter.getWrappedAdapter();
                } else {
                    jz0Var = (jz0) adapter;
                    headersCount = i;
                }
                int count = jz0Var.getCount();
                int i5 = i;
                while (true) {
                    if (i5 >= count) {
                        i5 = -1;
                        break;
                    } else if (item == jz0Var.getItem(i5)) {
                        break;
                    } else {
                        i5++;
                    }
                }
                childAt = (i5 != -1 && (firstVisiblePosition = (i5 + headersCount) - e40Var.getFirstVisiblePosition()) >= 0 && firstVisiblePosition < e40Var.getChildCount()) ? e40Var.getChildAt(firstVisiblePosition) : null;
            }
        } else {
            i = 0;
            childAt = null;
            pmVar = null;
        }
        if (childAt != null) {
            if (Build.VERSION.SDK_INT <= 28) {
                Method method = yz0.H;
                if (method != null) {
                    try {
                        Object[] objArr = new Object[1];
                        objArr[i] = Boolean.FALSE;
                        method.invoke(kdVar, objArr);
                    } catch (Exception unused) {
                        Log.i("MenuPopupWindow", "Could not invoke setTouchModal() on PopupWindow. Oh well.");
                    }
                }
            } else {
                kdVar.setTouchModal(false);
            }
            kdVar.setEnterTransition(null);
            e40 e40Var2 = ((pm) arrayList.get(arrayList.size() - 1)).a.h;
            int[] iArr = new int[2];
            e40Var2.getLocationOnScreen(iArr);
            Rect rect = new Rect();
            this.t.getWindowVisibleDisplayFrame(rect);
            if (this.u == 1) {
                if (e40Var2.getWidth() + iArr[i] + iM > rect.right) {
                    i2 = i;
                } else {
                    i2 = 1;
                }
            } else if (iArr[i] - iM < 0) {
                i2 = 1;
            } else {
                i2 = i;
            }
            int i6 = i2 == 1 ? 1 : i;
            this.u = i2;
            yz0Var.t = childAt;
            if ((this.r & 5) != 5) {
                iM = i6 != 0 ? childAt.getWidth() : 0 - iM;
            } else if (i6 == 0) {
                iM = 0 - childAt.getWidth();
            }
            yz0Var.k = iM;
            yz0Var.p = true;
            yz0Var.o = true;
            yz0Var.j(i);
        } else {
            if (this.v) {
                yz0Var.k = this.x;
            }
            if (this.w) {
                yz0Var.j(this.y);
            }
            Rect rect2 = this.f;
            yz0Var.B = rect2 != null ? new Rect(rect2) : null;
        }
        arrayList.add(new pm(yz0Var, mz0Var, this.u));
        yz0Var.c();
        e40 e40Var3 = yz0Var.h;
        e40Var3.setOnKeyListener(this);
        if (pmVar == null && this.A && mz0Var.m != null) {
            FrameLayout frameLayout = (FrameLayout) layoutInflaterFrom.inflate(R.layout.abc_popup_menu_header_item_layout, (ViewGroup) e40Var3, false);
            TextView textView = (TextView) frameLayout.findViewById(android.R.id.title);
            frameLayout.setEnabled(false);
            textView.setText(mz0Var.m);
            e40Var3.addHeaderView(frameLayout, null, false);
            yz0Var.c();
        }
    }
}
