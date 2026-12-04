package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Build;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowInsets;
import es.uma.seguridad.appbase.R;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class we2 {
    public static WeakHashMap a = null;
    public static Field b = null;
    public static boolean c = false;

    static {
        new WeakHashMap();
    }

    public static pf2 a(View view) {
        WeakHashMap weakHashMap = a;
        if (weakHashMap == null) {
            weakHashMap = new WeakHashMap();
            a = weakHashMap;
        }
        pf2 pf2Var = (pf2) weakHashMap.get(view);
        if (pf2Var != null) {
            return pf2Var;
        }
        pf2 pf2Var2 = new pf2(view);
        a.put(view, pf2Var2);
        return pf2Var2;
    }

    public static void b(View view, th2 th2Var) {
        WindowInsets windowInsetsB = th2Var.b();
        if (windowInsetsB != null) {
            WindowInsets windowInsetsA = Build.VERSION.SDK_INT >= 30 ? ue2.a(view, windowInsetsB) : oe2.a(view, windowInsetsB);
            if (windowInsetsA.equals(windowInsetsB)) {
                return;
            }
            th2.c(windowInsetsA, view);
        }
    }

    public static boolean c(View view, KeyEvent keyEvent) {
        if (Build.VERSION.SDK_INT >= 28) {
            return false;
        }
        ArrayList arrayList = ve2.d;
        ve2 ve2Var = (ve2) view.getTag(R.id.tag_unhandled_key_event_manager);
        if (ve2Var == null) {
            ve2Var = new ve2();
            ve2Var.a = null;
            ve2Var.b = null;
            ve2Var.c = null;
            view.setTag(R.id.tag_unhandled_key_event_manager, ve2Var);
        }
        if (keyEvent.getAction() == 0) {
            WeakHashMap weakHashMap = ve2Var.a;
            if (weakHashMap != null) {
                weakHashMap.clear();
            }
            ArrayList arrayList2 = ve2.d;
            if (!arrayList2.isEmpty()) {
                synchronized (arrayList2) {
                    try {
                        if (ve2Var.a == null) {
                            ve2Var.a = new WeakHashMap();
                        }
                        for (int size = arrayList2.size() - 1; size >= 0; size--) {
                            ArrayList arrayList3 = ve2.d;
                            View view2 = (View) ((WeakReference) arrayList3.get(size)).get();
                            if (view2 == null) {
                                arrayList3.remove(size);
                            } else {
                                ve2Var.a.put(view2, Boolean.TRUE);
                                for (ViewParent parent = view2.getParent(); parent instanceof View; parent = parent.getParent()) {
                                    ve2Var.a.put((View) parent, Boolean.TRUE);
                                }
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
        View viewA = ve2Var.a(view);
        if (keyEvent.getAction() == 0) {
            int keyCode = keyEvent.getKeyCode();
            if (viewA != null && !KeyEvent.isModifierKey(keyCode)) {
                SparseArray sparseArray = ve2Var.b;
                if (sparseArray == null) {
                    sparseArray = new SparseArray();
                    ve2Var.b = sparseArray;
                }
                sparseArray.put(keyCode, new WeakReference(viewA));
            }
        }
        return viewA != null;
    }

    public static boolean d(View view, KeyEvent keyEvent) {
        ArrayList arrayList;
        int size;
        int iIndexOfKey;
        if (Build.VERSION.SDK_INT < 28) {
            ArrayList arrayList2 = ve2.d;
            ve2 ve2Var = (ve2) view.getTag(R.id.tag_unhandled_key_event_manager);
            WeakReference weakReference = null;
            if (ve2Var == null) {
                ve2Var = new ve2();
                ve2Var.a = null;
                ve2Var.b = null;
                ve2Var.c = null;
                view.setTag(R.id.tag_unhandled_key_event_manager, ve2Var);
            }
            WeakReference weakReference2 = ve2Var.c;
            if (weakReference2 == null || weakReference2.get() != keyEvent) {
                ve2Var.c = new WeakReference(keyEvent);
                SparseArray sparseArray = ve2Var.b;
                if (sparseArray == null) {
                    sparseArray = new SparseArray();
                    ve2Var.b = sparseArray;
                }
                if (keyEvent.getAction() == 1 && (iIndexOfKey = sparseArray.indexOfKey(keyEvent.getKeyCode())) >= 0) {
                    weakReference = (WeakReference) sparseArray.valueAt(iIndexOfKey);
                    sparseArray.removeAt(iIndexOfKey);
                }
                if (weakReference == null) {
                    weakReference = (WeakReference) sparseArray.get(keyEvent.getKeyCode());
                }
                if (weakReference != null) {
                    View view2 = (View) weakReference.get();
                    if (view2 == null || !view2.isAttachedToWindow() || (arrayList = (ArrayList) view2.getTag(R.id.tag_unhandled_key_listeners)) == null || (size = arrayList.size() - 1) < 0) {
                        return true;
                    }
                    arrayList.get(size).getClass();
                    h81.m();
                    return false;
                }
            }
        }
        return false;
    }

    public static void e(View view, Context context, int[] iArr, AttributeSet attributeSet, TypedArray typedArray, int i) {
        if (Build.VERSION.SDK_INT >= 29) {
            te2.b(view, context, iArr, attributeSet, typedArray, i, 0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0033 A[Catch: all -> 0x0036, TRY_LEAVE, TryCatch #0 {all -> 0x0036, blocks: (B:15:0x0029, B:17:0x0033), top: B:32:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:20:0x0038  */
    public static void f(ViewGroup viewGroup, w0 w0Var) {
        View.AccessibilityDelegate accessibilityDelegateA;
        Object obj;
        if (w0Var == null) {
            if (Build.VERSION.SDK_INT >= 29) {
                accessibilityDelegateA = te2.a(viewGroup);
            } else if (c) {
                accessibilityDelegateA = null;
            } else if (b == null) {
                try {
                    Field declaredField = View.class.getDeclaredField("mAccessibilityDelegate");
                    b = declaredField;
                    declaredField.setAccessible(true);
                    try {
                        obj = b.get(viewGroup);
                        if (obj instanceof View.AccessibilityDelegate) {
                            accessibilityDelegateA = (View.AccessibilityDelegate) obj;
                        } else {
                            accessibilityDelegateA = null;
                        }
                    } catch (Throwable unused) {
                        c = true;
                    }
                } catch (Throwable unused2) {
                    c = true;
                }
            } else {
                obj = b.get(viewGroup);
                if (obj instanceof View.AccessibilityDelegate) {
                    accessibilityDelegateA = (View.AccessibilityDelegate) obj;
                } else {
                    accessibilityDelegateA = null;
                }
            }
            if (accessibilityDelegateA instanceof v0) {
                w0Var = new w0();
            }
        }
        if (viewGroup.getImportantForAccessibility() == 0) {
            viewGroup.setImportantForAccessibility(1);
        }
        viewGroup.setAccessibilityDelegate(w0Var != null ? w0Var.g : null);
    }
}
