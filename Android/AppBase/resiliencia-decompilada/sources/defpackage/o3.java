package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.Rect;
import android.util.Log;
import android.view.Display;
import android.view.DisplayCutout;
import es.uma.seguridad.appbase.modelo.EstadoUi;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class o3 implements ej, jv, hw, zz, ps0, pk, vn1 {
    public final /* synthetic */ byte f;
    public static final ph g = new ph(-1.0f, -1.0f);
    public static final ph h = new ph(0.0f, -1.0f);
    public static final ph i = new ph(1.0f, -1.0f);
    public static final ph j = new ph(-1.0f, 0.0f);
    public static final ph k = new ph(0.0f, 0.0f);
    public static final ph l = new ph(1.0f, 0.0f);
    public static final ph m = new ph(-1.0f, 1.0f);
    public static final ph n = new ph(0.0f, 1.0f);
    public static final ph o = new ph(1.0f, 1.0f);
    public static final oh p = new oh(-1.0f);
    public static final oh q = new oh(0.0f);
    public static final nh r = new nh(-1.0f);
    public static final nh s = new nh(0.0f);
    public static final o3 t = new o3(1);
    public static final o3 u = new o3(2);
    public static final o3 v = new o3(3);
    public static final o3 w = new o3(4);
    public static final o3 x = new o3(5);
    public static final o3 y = new o3(6);
    public static final o3 z = new o3(7);
    public static final o3 A = new o3(8);
    public static final o3 B = new o3(9);
    public static final dk C = new dk((byte) 6);
    public static final y5 D = new y5(1);
    public static final y5 E = new y5(2);
    public static final /* synthetic */ o3 F = new o3(12);
    public static final /* synthetic */ o3 G = new o3(13);
    public static final o3 H = new o3(14);
    public static final o3 I = new o3(15);
    public static final o3 J = new o3(16);
    public static final o3 K = new o3(17);
    public static final o3 L = new o3(18);
    public static final o3 M = new o3(19);
    public static final mq0 N = mq0.f;
    public static final b00 O = new b00(1.0f, 1.0f);
    public static final o3 P = new o3(20);
    public static final o3 Q = new o3(21);
    public static final rl1 R = new rl1(Float.NaN, Float.NaN, Float.NaN, Float.NaN);
    public static final o3 S = new o3(23);
    public static final /* synthetic */ o3 T = new o3(24);
    public static final /* synthetic */ o3 U = new o3(25);
    public static final /* synthetic */ o3 V = new o3(26);
    public static final o3 W = new o3(27);
    public static final o3 X = new o3(28);
    public static final /* synthetic */ o3 Y = new o3(29);

    public /* synthetic */ o3(byte b) {
        this.f = b;
    }

    @Override // defpackage.pk
    public yz b() {
        return O;
    }

    @Override // defpackage.ej
    public Rect c(Activity activity) throws Exception {
        byte b = this.f;
        dj djVar = ej.b;
        DisplayCutout displayCutoutH = null;
        switch (b) {
            case 2:
                Rect rect = new Rect();
                Display defaultDisplay = activity.getWindowManager().getDefaultDisplay();
                defaultDisplay.getRectSize(rect);
                if (!activity.isInMultiWindowMode()) {
                    Point point = new Point();
                    defaultDisplay.getRealSize(point);
                    Resources resources = activity.getResources();
                    int identifier = resources.getIdentifier("navigation_bar_height", "dimen", "android");
                    int dimensionPixelSize = identifier > 0 ? resources.getDimensionPixelSize(identifier) : 0;
                    int i2 = rect.bottom + dimensionPixelSize;
                    if (i2 == point.y) {
                        rect.bottom = i2;
                    } else {
                        int i3 = rect.right + dimensionPixelSize;
                        if (i3 == point.x) {
                            rect.right = i3;
                        }
                    }
                }
                return rect;
            case 3:
                Rect rect2 = new Rect();
                Configuration configuration = activity.getResources().getConfiguration();
                try {
                    Field declaredField = Configuration.class.getDeclaredField("windowConfiguration");
                    declaredField.setAccessible(true);
                    Object obj = declaredField.get(configuration);
                    if (activity.isInMultiWindowMode()) {
                        Object objInvoke = obj.getClass().getDeclaredMethod("getBounds", null).invoke(obj, null);
                        objInvoke.getClass();
                        rect2.set((Rect) objInvoke);
                    } else {
                        Object objInvoke2 = obj.getClass().getDeclaredMethod("getAppBounds", null).invoke(obj, null);
                        objInvoke2.getClass();
                        rect2.set((Rect) objInvoke2);
                    }
                    break;
                } catch (Exception e) {
                    if (!(e instanceof NoSuchFieldException) && !(e instanceof NoSuchMethodException) && !(e instanceof IllegalAccessException) && !(e instanceof InvocationTargetException)) {
                        throw e;
                    }
                    djVar.getClass();
                    Log.w(dj.b, e);
                    activity.getWindowManager().getDefaultDisplay().getRectSize(rect2);
                }
                Display defaultDisplay2 = activity.getWindowManager().getDefaultDisplay();
                Point point2 = new Point();
                defaultDisplay2.getRealSize(point2);
                if (!activity.isInMultiWindowMode()) {
                    Resources resources2 = activity.getResources();
                    int identifier2 = resources2.getIdentifier("navigation_bar_height", "dimen", "android");
                    int dimensionPixelSize2 = identifier2 > 0 ? resources2.getDimensionPixelSize(identifier2) : 0;
                    int i4 = rect2.bottom + dimensionPixelSize2;
                    if (i4 == point2.y) {
                        rect2.bottom = i4;
                    } else {
                        int i5 = rect2.right + dimensionPixelSize2;
                        if (i5 == point2.x) {
                            rect2.right = i5;
                        } else if (rect2.left == dimensionPixelSize2) {
                            rect2.left = 0;
                        }
                    }
                }
                if ((rect2.width() < point2.x || rect2.height() < point2.y) && !activity.isInMultiWindowMode()) {
                    try {
                        Constructor<?> constructor = Class.forName("android.view.DisplayInfo").getConstructor(null);
                        constructor.setAccessible(true);
                        Object objNewInstance = constructor.newInstance(null);
                        Method declaredMethod = defaultDisplay2.getClass().getDeclaredMethod("getDisplayInfo", objNewInstance.getClass());
                        declaredMethod.setAccessible(true);
                        declaredMethod.invoke(defaultDisplay2, objNewInstance);
                        Field declaredField2 = objNewInstance.getClass().getDeclaredField("displayCutout");
                        declaredField2.setAccessible(true);
                        Object obj2 = declaredField2.get(objNewInstance);
                        if (d1.q(obj2)) {
                            displayCutoutH = d1.h(obj2);
                        }
                    } catch (Exception e2) {
                        if (!(e2 instanceof ClassNotFoundException) && !(e2 instanceof NoSuchMethodException) && !(e2 instanceof NoSuchFieldException) && !(e2 instanceof IllegalAccessException) && !(e2 instanceof InvocationTargetException) && !(e2 instanceof InstantiationException)) {
                            throw e2;
                        }
                        djVar.getClass();
                        Log.w(dj.b, e2);
                    }
                    if (displayCutoutH != null) {
                        if (rect2.left == displayCutoutH.getSafeInsetLeft()) {
                            rect2.left = 0;
                        }
                        if (point2.x - rect2.right == displayCutoutH.getSafeInsetRight()) {
                            rect2.right = displayCutoutH.getSafeInsetRight() + rect2.right;
                        }
                        if (rect2.top == displayCutoutH.getSafeInsetTop()) {
                            rect2.top = 0;
                        }
                        if (point2.y - rect2.bottom == displayCutoutH.getSafeInsetBottom()) {
                            rect2.bottom = displayCutoutH.getSafeInsetBottom() + rect2.bottom;
                        }
                    }
                    break;
                }
                return rect2;
            default:
                Configuration configuration2 = activity.getResources().getConfiguration();
                try {
                    Field declaredField3 = Configuration.class.getDeclaredField("windowConfiguration");
                    declaredField3.setAccessible(true);
                    Object obj3 = declaredField3.get(configuration2);
                    Object objInvoke3 = obj3.getClass().getDeclaredMethod("getBounds", null).invoke(obj3, null);
                    objInvoke3.getClass();
                    return new Rect((Rect) objInvoke3);
                } catch (Exception e3) {
                    if (!(e3 instanceof NoSuchFieldException) && !(e3 instanceof NoSuchMethodException) && !(e3 instanceof IllegalAccessException) && !(e3 instanceof InvocationTargetException)) {
                        throw e3;
                    }
                    djVar.getClass();
                    Log.w(dj.b, e3);
                    return v.c(activity);
                }
        }
    }

    @Override // defpackage.pk
    public long d() {
        return 9205357640488583168L;
    }

    @Override // defpackage.zz
    public float e(Context context) {
        return context.getResources().getDisplayMetrics().density;
    }

    @Override // defpackage.jv
    public Object g(Object obj) {
        switch (this.f) {
            case 5:
                on1 on1Var = (on1) obj;
                try {
                    ek ekVar = new ek();
                    on1Var.k().l(ekVar);
                    return new cl1(on1Var.d(), on1Var.b(), ekVar, (byte) 1);
                } finally {
                    on1Var.close();
                }
            case 6:
                return (xm1) obj;
            case 7:
                return (on1) obj;
            case EstadoUi.Error.$stable /* 8 */:
                ((on1) obj).close();
                return nc2.a;
            default:
                ((on1) obj).close();
                return null;
        }
    }

    @Override // defpackage.pk
    public mq0 getLayoutDirection() {
        return N;
    }

    @Override // defpackage.ps0
    public void a() {
    }

    @Override // defpackage.ps0
    public void cancel() {
    }
}
