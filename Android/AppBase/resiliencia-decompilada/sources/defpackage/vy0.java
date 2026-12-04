package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.KeyEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.inputmethod.ExtractedText;
import es.uma.seguridad.appbase.R;
import java.lang.annotation.Annotation;
import java.lang.invoke.MethodHandles;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: loaded from: classes.dex */
public abstract class vy0 {
    public static final kb2 a = kb2.f;
    public static final q2 b = new q2(14);
    public static final q2 c = new q2(15);
    public static final re d = new re(9);
    public static final re e = new re(10);
    public static final bp f = bp.n;
    public static final lw1 g = lw1.h;
    public static final bp h = bp.o;
    public static final float i = 0.38f;
    public static final float j = 6.0f;
    public static final float k = 1.0f;
    public static final wg l = new wg(13);
    public static final Object m = new Object();
    public static final StackTraceElement[] n = new StackTraceElement[0];
    public static final sw0 o = new sw0(18);
    public static final sw0 p = new sw0(19);
    public static final sw0 q = new sw0(20);
    public static final l50 r = new l50("NONE", (byte) 1);
    public static final l50 s = new l50("PENDING", (byte) 1);
    public static final Type[] t = new Type[0];
    public static boolean u = true;
    public static Method v;
    public static Method w;
    public static boolean x;
    public static Constructor y;

    public static final jq1 A(lf2 lf2Var) {
        hq1 hq1Var = new hq1();
        yw ywVarI = t61.i(lf2Var);
        ywVarI.getClass();
        kf2 kf2VarF = lf2Var.f();
        kf2VarF.getClass();
        return (jq1) new a4(kf2VarF, hq1Var, ywVarI).w(bm1.a(jq1.class), "androidx.lifecycle.internal.SavedStateHandlesVM");
    }

    public static Type B(Type type, Class cls) {
        if (Map.class.isAssignableFrom(cls)) {
            return O(type, cls, v(type, cls, Map.class));
        }
        throw new IllegalArgumentException();
    }

    public static boolean C(Type type) {
        if (type instanceof Class) {
            return false;
        }
        if (!(type instanceof ParameterizedType)) {
            if (type instanceof GenericArrayType) {
                return C(((GenericArrayType) type).getGenericComponentType());
            }
            if ((type instanceof TypeVariable) || (type instanceof WildcardType)) {
                return true;
            }
            h81.j("Expected a Class, ParameterizedType, or GenericArrayType, but <", type, "> is of type ", type == null ? "null" : type.getClass().getName());
            return false;
        }
        for (Type type2 : ((ParameterizedType) type).getActualTypeArguments()) {
            if (C(type2)) {
                return true;
            }
        }
        return false;
    }

    public static final boolean D(mo0 mo0Var, SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        if (mo0Var.a.a) {
            return true;
        }
        List annotations = serialDescriptor.getAnnotations();
        if (annotations != null && annotations.isEmpty()) {
            return false;
        }
        Iterator it = annotations.iterator();
        while (it.hasNext()) {
            if (((Annotation) it.next()) instanceof lo0) {
                return true;
            }
        }
        return false;
    }

    public static final int E(jf jfVar, Object obj, int i2) {
        int i3 = jfVar.h;
        if (i3 == 0) {
            return -1;
        }
        try {
            int iG = sm.g(i3, i2, jfVar.f);
            if (iG < 0 || sm.d(obj, jfVar.g[iG])) {
                return iG;
            }
            int i4 = iG + 1;
            while (i4 < i3 && jfVar.f[i4] == i2) {
                if (sm.d(obj, jfVar.g[i4])) {
                    return i4;
                }
                i4++;
            }
            for (int i5 = iG - 1; i5 >= 0 && jfVar.f[i5] == i2; i5--) {
                if (sm.d(obj, jfVar.g[i5])) {
                    return i5;
                }
            }
            return ~i4;
        } catch (IndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }

    public static Object F(Object obj, Method method, Object[] objArr) throws NoSuchMethodException {
        Constructor declaredConstructor = y;
        if (declaredConstructor == null) {
            declaredConstructor = MethodHandles.Lookup.class.getDeclaredConstructor(Class.class, Integer.TYPE);
            declaredConstructor.setAccessible(true);
            y = declaredConstructor;
        }
        return ((MethodHandles.Lookup) declaredConstructor.newInstance(hc.class, -1)).unreflectSpecial(method, hc.class).bindTo(obj).invokeWithArguments(objArr);
    }

    public static boolean G(Annotation[] annotationArr, Class cls) {
        for (Annotation annotation : annotationArr) {
            if (cls.isInstance(annotation)) {
                return true;
            }
        }
        return false;
    }

    public static final boolean H(KeyEvent keyEvent) {
        long jT = np0.t(keyEvent);
        int i2 = jp0.F;
        return jp0.a(jT, jp0.h) || jp0.a(jT, jp0.r) || jp0.a(jT, jp0.E) || jp0.a(jT, jp0.q);
    }

    public static IllegalArgumentException I(Method method, Exception exc, String str, Object... objArr) {
        return new IllegalArgumentException(String.format(str, objArr) + "\n    for method " + method.getDeclaringClass().getSimpleName() + "." + method.getName(), exc);
    }

    public static final void J(mo0 mo0Var, SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        sm.d(serialDescriptor.c(), y02.b);
    }

    public static IllegalArgumentException K(Method method, int i2, String str, Object... objArr) {
        return I(method, null, str + " (" + tf1.b.p(method, i2) + ")", objArr);
    }

    public static IllegalArgumentException L(Method method, Exception exc, int i2, String str, Object... objArr) {
        return I(method, exc, str + " (" + tf1.b.p(method, i2) + ")", objArr);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x003e  */
    public static Type O(Type type, Class cls, Type type2) {
        Type type3;
        WildcardType wildcardType;
        Type typeO;
        Type type4;
        Type type5 = type2;
        while (true) {
            int i2 = 0;
            if (!(type5 instanceof TypeVariable)) {
                if (type5 instanceof Class) {
                    Class cls2 = (Class) type5;
                    if (cls2.isArray()) {
                        Class<?> componentType = cls2.getComponentType();
                        Type typeO2 = O(type, cls, componentType);
                        return componentType == typeO2 ? cls2 : new dd2(typeO2);
                    }
                }
                if (type5 instanceof GenericArrayType) {
                    GenericArrayType genericArrayType = (GenericArrayType) type5;
                    Type genericComponentType = genericArrayType.getGenericComponentType();
                    Type typeO3 = O(type, cls, genericComponentType);
                    return genericComponentType == typeO3 ? genericArrayType : new dd2(typeO3);
                }
                if (type5 instanceof ParameterizedType) {
                    ParameterizedType parameterizedType = (ParameterizedType) type5;
                    Type ownerType = parameterizedType.getOwnerType();
                    Type typeO4 = O(type, cls, ownerType);
                    boolean z = typeO4 != ownerType;
                    Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
                    int length = actualTypeArguments.length;
                    while (i2 < length) {
                        Type typeO5 = O(type, cls, actualTypeArguments[i2]);
                        if (typeO5 != actualTypeArguments[i2]) {
                            if (!z) {
                                actualTypeArguments = (Type[]) actualTypeArguments.clone();
                                z = true;
                            }
                            actualTypeArguments[i2] = typeO5;
                        }
                        i2++;
                    }
                    return z ? new ed2(typeO4, parameterizedType.getRawType(), actualTypeArguments) : parameterizedType;
                }
                if (type5 instanceof WildcardType) {
                    wildcardType = (WildcardType) type5;
                    Type[] lowerBounds = wildcardType.getLowerBounds();
                    Type[] upperBounds = wildcardType.getUpperBounds();
                    if (lowerBounds.length == 1) {
                        Type typeO6 = O(type, cls, lowerBounds[0]);
                        if (typeO6 != lowerBounds[0]) {
                            type3 = type5;
                            type3 = wildcardType;
                            return new fd2(new Type[]{Object.class}, new Type[]{typeO6});
                        }
                    } else if (upperBounds.length == 1 && (typeO = O(type, cls, upperBounds[0])) != upperBounds[0]) {
                        type3 = type5;
                        type3 = wildcardType;
                        type3 = wildcardType;
                        return new fd2(new Type[]{typeO}, t);
                    }
                }
                type3 = type5;
                type3 = wildcardType;
                type3 = wildcardType;
                type3 = type5;
                type3 = wildcardType;
                type3 = type5;
                type3 = wildcardType;
                type3 = type5;
                return type3;
            }
            TypeVariable typeVariable = (TypeVariable) type5;
            GenericDeclaration genericDeclaration = typeVariable.getGenericDeclaration();
            Class cls3 = genericDeclaration instanceof Class ? (Class) genericDeclaration : null;
            if (cls3 == null) {
                type4 = typeVariable;
            } else {
                Type typeV = v(type, cls, cls3);
                if (typeV instanceof ParameterizedType) {
                    TypeVariable[] typeParameters = cls3.getTypeParameters();
                    while (true) {
                        if (i2 >= typeParameters.length) {
                            h81.b();
                            return null;
                        }
                        if (typeVariable.equals(typeParameters[i2])) {
                            type4 = ((ParameterizedType) typeV).getActualTypeArguments()[i2];
                            break;
                        }
                        i2++;
                    }
                } else {
                    type4 = typeVariable;
                }
            }
            if (type4 == typeVariable) {
                return type4;
            }
            type5 = type4;
        }
    }

    public static int P(float f2) {
        if (!Float.isNaN(f2)) {
            return Math.round(f2);
        }
        dk.i("Cannot round NaN value.");
        return 0;
    }

    public static long Q(double d2) {
        if (!Double.isNaN(d2)) {
            return Math.round(d2);
        }
        dk.i("Cannot round NaN value.");
        return 0L;
    }

    public static final void R(tu1 tu1Var, n1 n1Var) {
        AccessibilityNodeInfo accessibilityNodeInfo = n1Var.a;
        Object objG = tu1Var.k().f.g(xu1.f);
        if (objG == null) {
            objG = null;
        }
        mo moVar = (mo) objG;
        if (moVar != null) {
            accessibilityNodeInfo.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(moVar.a, moVar.b, false, 0));
            return;
        }
        ArrayList arrayList = new ArrayList();
        Object objG2 = tu1Var.k().f.g(xu1.e);
        if ((objG2 != null ? objG2 : null) != null) {
            List listJ = tu1.j(4, tu1Var);
            int size = listJ.size();
            for (int i2 = 0; i2 < size; i2++) {
                tu1 tu1Var2 = (tu1) listJ.get(i2);
                if (tu1Var2.k().f.c(xu1.J)) {
                    arrayList.add(tu1Var2);
                }
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        boolean zE = e(arrayList);
        accessibilityNodeInfo.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(zE ? 1 : arrayList.size(), zE ? arrayList.size() : 1, false, 0));
    }

    public static void S(Throwable th) {
        if (th instanceof VirtualMachineError) {
            throw ((VirtualMachineError) th);
        }
        if (th instanceof ThreadDeath) {
            throw ((ThreadDeath) th);
        }
        if (th instanceof LinkageError) {
            throw ((LinkageError) th);
        }
    }

    public static final ExtractedText T(i62 i62Var) {
        ExtractedText extractedText = new ExtractedText();
        String str = i62Var.a.g;
        extractedText.text = str;
        extractedText.startOffset = 0;
        extractedText.partialEndOffset = str.length();
        extractedText.partialStartOffset = -1;
        long j2 = i62Var.b;
        extractedText.selectionStart = d72.f(j2);
        extractedText.selectionEnd = d72.e(j2);
        extractedText.flags = !p02.I(i62Var.a.g, '\n') ? 1 : 0;
        return extractedText;
    }

    public static String U(int i2) {
        if (i2 == 0) {
            return "Clear";
        }
        if (i2 == 1) {
            return "Src";
        }
        if (i2 == 2) {
            return "Dst";
        }
        if (i2 == 3) {
            return "SrcOver";
        }
        if (i2 == 4) {
            return "DstOver";
        }
        if (i2 == 5) {
            return "SrcIn";
        }
        if (i2 == 6) {
            return "DstIn";
        }
        if (i2 == 7) {
            return "SrcOut";
        }
        if (i2 == 8) {
            return "DstOut";
        }
        if (i2 == 9) {
            return "SrcAtop";
        }
        if (i2 == 10) {
            return "DstAtop";
        }
        if (i2 == 11) {
            return "Xor";
        }
        if (i2 == 12) {
            return "Plus";
        }
        if (i2 == 13) {
            return "Modulate";
        }
        if (i2 == 14) {
            return "Screen";
        }
        if (i2 == 15) {
            return "Overlay";
        }
        if (i2 == 16) {
            return "Darken";
        }
        if (i2 == 17) {
            return "Lighten";
        }
        if (i2 == 18) {
            return "ColorDodge";
        }
        if (i2 == 19) {
            return "ColorBurn";
        }
        if (i2 == 20) {
            return "HardLight";
        }
        if (i2 == 21) {
            return "Softlight";
        }
        if (i2 == 22) {
            return "Difference";
        }
        if (i2 == 23) {
            return "Exclusion";
        }
        if (i2 == 24) {
            return "Multiply";
        }
        if (i2 == 25) {
            return "Hue";
        }
        if (i2 == 26) {
            return "Saturation";
        }
        if (i2 == 27) {
            return "Color";
        }
        return i2 == 28 ? "Luminosity" : "Unknown";
    }

    public static String V(long j2) {
        int i2 = (int) (j2 >> 32);
        int i3 = (int) (j2 & 4294967295L);
        if (Float.intBitsToFloat(i2) == Float.intBitsToFloat(i3)) {
            return "CornerRadius.circular(" + wa2.I(Float.intBitsToFloat(i2)) + ')';
        }
        return "CornerRadius.elliptical(" + wa2.I(Float.intBitsToFloat(i2)) + ", " + wa2.I(Float.intBitsToFloat(i3)) + ')';
    }

    public static final boolean W(Throwable th, zc0 zc0Var) throws IllegalAccessException, InvocationTargetException {
        List listAsList;
        Object objInvoke;
        th.getClass();
        Integer num = hn0.a;
        l00 l00Var = null;
        if (num == null || num.intValue() >= 19) {
            Throwable[] suppressed = th.getSuppressed();
            suppressed.getClass();
            listAsList = Arrays.asList(suppressed);
            listAsList.getClass();
        } else {
            Method method = wf1.b;
            if (method == null || (objInvoke = method.invoke(th, null)) == null) {
                listAsList = t50.f;
            } else {
                listAsList = Arrays.asList((Throwable[]) objInvoke);
                listAsList.getClass();
            }
        }
        int size = listAsList.size();
        boolean z = false;
        for (int i2 = 0; i2 < size; i2++) {
            if (((Throwable) listAsList.get(i2)) instanceof l00) {
                return false;
            }
        }
        try {
            vr vrVar = (vr) zc0Var.a();
            if (vrVar != null) {
                boolean z2 = vrVar.b;
                List list = vrVar.a;
                if (z2) {
                    int size2 = list.size();
                    for (int i3 = 0; i3 < size2; i3++) {
                        ((xr) list.get(i3)).getClass();
                    }
                } else if (!list.isEmpty()) {
                    z = true;
                }
            }
            if (z) {
                vrVar.getClass();
                l00Var = new l00(vrVar);
            }
        } catch (Throwable th2) {
            l00Var = th2;
        }
        if (l00Var != null) {
            d91.i(th, l00Var);
        }
        return z;
    }

    public static String X(Type type) {
        return type instanceof Class ? ((Class) type).getName() : type.toString();
    }

    public static final void Y(int i2, int i3) {
        if (i2 <= 0 || i3 <= 0) {
            nk0.a("both minLines " + i2 + " and maxLines " + i3 + " must be greater than zero");
        }
        if (i2 <= i3) {
            return;
        }
        nk0.a("minLines " + i2 + " must be less than or equal to maxLines " + i3);
    }

    public static final zz1 a(Object obj) {
        if (obj == null) {
            obj = wa2.g;
        }
        return new zz1(obj);
    }

    public static final void b(bg2 bg2Var, boolean z, he0 he0Var, int i2) {
        bg2 bg2Var2 = bg2Var;
        bg2Var2.getClass();
        he0Var.X(1259725882);
        byte b2 = 2;
        int i3 = (he0Var.h(bg2Var2) ? 4 : 2) | i2 | (he0Var.g(z) ? 32 : 16);
        byte b3 = 0;
        if (he0Var.O(i3 & 1, (i3 & 19) != 18)) {
            Context context = (Context) he0Var.j(r5.b);
            Object[] objArrCopyOf = Arrays.copyOf(new v51[0], 0);
            c81 c81Var = new c81(new re((byte) 14), new u41(context, b3), (byte) 8);
            boolean zH = he0Var.h(context);
            Object objL = he0Var.L();
            Object obj = fs.a;
            if (zH || objL == obj) {
                objL = new v8((Object) context, (byte) 19);
                he0Var.g0(objL);
            }
            t41 t41Var = (t41) na1.q(objArrCopyOf, c81Var, (zc0) objL, he0Var, 0);
            Object objD = t61.d(bg2Var2.d, he0Var);
            Object objD2 = t61.d(bg2Var2.f, he0Var);
            String str = z ? "lista" : "login";
            boolean zF = he0Var.f(objD) | he0Var.h(bg2Var2) | he0Var.h(t41Var) | ((i3 & 112) == 32) | he0Var.f(objD2);
            Object objL2 = he0Var.L();
            if (zF || objL2 == obj) {
                Object mvVar = new mv(bg2Var2, t41Var, objD, z, objD2, (byte) 2);
                he0Var.g0(mvVar);
                objL2 = mvVar;
            }
            tm0.c(t41Var, str, null, null, null, null, null, null, null, null, (kd0) objL2, he0Var, 0);
        } else {
            bg2Var2 = bg2Var2;
            he0Var.R();
        }
        el1 el1VarR = he0Var.r();
        if (el1VarR != null) {
            el1VarR.d = new c6(bg2Var2, z, i2, b2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0068  */
    /* JADX WARN: Code duplicated, block: B:26:0x0073 A[LOOP:0: B:22:0x0066->B:26:0x0073, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:30:0x0079 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:31:0x004e A[EDGE_INSN: B:31:0x004e->B:18:0x004e BREAK  A[LOOP:0: B:22:0x0066->B:26:0x0073], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x005a -> B:21:0x005d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object c(defpackage.s22 r7, defpackage.yg1 r8, defpackage.vg r9) {
        /*
            boolean r0 = r9 instanceof defpackage.bb0
            if (r0 == 0) goto L13
            r0 = r9
            bb0 r0 = (defpackage.bb0) r0
            int r1 = r0.l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.l = r1
            goto L18
        L13:
            bb0 r0 = new bb0
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.k
            int r1 = r0.l
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L34
            if (r1 != r3) goto L2d
            yg1 r7 = r0.j
            s22 r8 = r0.i
            defpackage.oa1.s(r9)
            r6 = r8
            r8 = r7
            r7 = r6
            goto L5d
        L2d:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.dk.t(r7)
            r7 = 0
            return r7
        L34:
            defpackage.oa1.s(r9)
            t22 r9 = r7.j
            xg1 r9 = r9.x
            java.util.List r9 = r9.a
            int r1 = r9.size()
            r4 = r2
        L42:
            if (r4 >= r1) goto L79
            java.lang.Object r5 = r9.get(r4)
            eh1 r5 = (defpackage.eh1) r5
            boolean r5 = r5.d
            if (r5 == 0) goto L76
        L4e:
            r0.i = r7
            r0.j = r8
            r0.l = r3
            java.lang.Object r9 = r7.a(r8, r0)
            sw r1 = defpackage.sw.f
            if (r9 != r1) goto L5d
            return r1
        L5d:
            xg1 r9 = (defpackage.xg1) r9
            java.util.List r9 = r9.a
            int r1 = r9.size()
            r4 = r2
        L66:
            if (r4 >= r1) goto L79
            java.lang.Object r5 = r9.get(r4)
            eh1 r5 = (defpackage.eh1) r5
            boolean r5 = r5.d
            if (r5 == 0) goto L73
            goto L4e
        L73:
            int r4 = r4 + 1
            goto L66
        L76:
            int r4 = r4 + 1
            goto L42
        L79:
            nc2 r7 = defpackage.nc2.a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vy0.c(s22, yg1, vg):java.lang.Object");
    }

    public static final Object d(jh1 jh1Var, od0 od0Var, gv gvVar) {
        Object objE0 = ((t22) jh1Var).E0(new cb0(gvVar.f(), od0Var, null), gvVar);
        return objE0 == sw.f ? objE0 : nc2.a;
    }

    public static final boolean e(ArrayList arrayList) {
        List list;
        long j2;
        if (arrayList.size() >= 2) {
            if (arrayList.size() <= 1) {
                list = t50.f;
            } else {
                ArrayList arrayList2 = new ArrayList();
                Object obj = arrayList.get(0);
                int size = arrayList.size() - 1;
                int i2 = 0;
                while (i2 < size) {
                    i2++;
                    Object obj2 = arrayList.get(i2);
                    tu1 tu1Var = (tu1) obj2;
                    tu1 tu1Var2 = (tu1) obj;
                    arrayList2.add(new x71((((long) Float.floatToRawIntBits(Math.abs(Float.intBitsToFloat((int) (tu1Var2.g().b() >> 32)) - Float.intBitsToFloat((int) (tu1Var.g().b() >> 32))))) << 32) | (((long) Float.floatToRawIntBits(Math.abs(Float.intBitsToFloat((int) (tu1Var2.g().b() & 4294967295L)) - Float.intBitsToFloat((int) (tu1Var.g().b() & 4294967295L))))) & 4294967295L)));
                    obj = obj2;
                }
                list = arrayList2;
            }
            if (list.size() == 1) {
                j2 = ((x71) oo.g0(list)).a;
            } else {
                if (list.isEmpty()) {
                    cw0.c("Empty collection can't be reduced.");
                }
                Object objG0 = oo.g0(list);
                int size2 = list.size() - 1;
                if (1 <= size2) {
                    int i3 = 1;
                    while (true) {
                        objG0 = new x71(x71.e(((x71) objG0).a, ((x71) list.get(i3)).a));
                        if (i3 == size2) {
                            break;
                        }
                        i3++;
                    }
                }
                j2 = ((x71) objG0).a;
            }
            if (Float.intBitsToFloat((int) (4294967295L & j2)) >= Float.intBitsToFloat((int) (j2 >> 32))) {
                return false;
            }
        }
        return true;
    }

    public static void i(Type type) {
        if ((type instanceof Class) && ((Class) type).isPrimitive()) {
            throw new IllegalArgumentException();
        }
    }

    public static final void j(int i2) {
        if (i2 >= 1) {
            return;
        }
        dk.e(hz1.k("Expected positive parallelism level, but got ", i2));
    }

    public static p01 k(p01 p01Var, f21 f21Var, no1 no1Var, boolean z, zc0 zc0Var) {
        p01 p01VarT;
        if (no1Var != null) {
            p01VarT = new yn(f21Var, no1Var, false, z, null, zc0Var);
        } else if (no1Var == null) {
            p01VarT = new yn(f21Var, null, false, z, null, zc0Var);
        } else if (f21Var != null) {
            k40 k40Var = gj0.a;
            p01VarT = new hj0(f21Var, no1Var).c(new yn(f21Var, null, false, z, null, zc0Var));
        } else {
            p01VarT = to1.t(m01.a, new zn(no1Var, z, zc0Var));
        }
        return p01Var.c(p01VarT);
    }

    public static p01 l(p01 p01Var, boolean z, String str, zc0 zc0Var) {
        return p01Var.c(new yn(null, null, true, z, str, zc0Var));
    }

    public static final eq1 m(yw ywVar) {
        eq1 eq1Var;
        ywVar.getClass();
        nq1 nq1Var = (nq1) ywVar.a(o);
        Bundle bundle = null;
        if (nq1Var == null) {
            dk.i("CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`");
            return null;
        }
        lf2 lf2Var = (lf2) ywVar.a(p);
        if (lf2Var == null) {
            dk.i("CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`");
            return null;
        }
        Bundle bundle2 = (Bundle) ywVar.a(q);
        String str = (String) ywVar.a(wa2.k);
        if (str == null) {
            dk.i("CreationExtras must have a value by `VIEW_MODEL_KEY`");
            return null;
        }
        lq1 lq1VarM = nq1Var.b().m("androidx.lifecycle.internal.SavedStateHandlesProvider");
        iq1 iq1Var = lq1VarM instanceof iq1 ? (iq1) lq1VarM : null;
        if (iq1Var == null) {
            dk.t("enableSavedStateHandles() wasn't called prior to createSavedStateHandle() call");
            return null;
        }
        LinkedHashMap linkedHashMap = A(lf2Var).b;
        eq1 eq1Var2 = (eq1) linkedHashMap.get(str);
        if (eq1Var2 != null) {
            return eq1Var2;
        }
        iq1Var.b();
        Bundle bundle3 = iq1Var.c;
        if (bundle3 != null && bundle3.containsKey(str)) {
            Bundle bundle4 = bundle3.getBundle(str);
            if (bundle4 == null) {
                bundle4 = p5.m((ic1[]) Arrays.copyOf(new ic1[0], 0));
            }
            bundle3.remove(str);
            if (bundle3.isEmpty()) {
                iq1Var.c = null;
            }
            bundle = bundle4;
        }
        if (bundle != null) {
            bundle2 = bundle;
        }
        if (bundle2 == null) {
            eq1Var = new eq1();
        } else {
            ClassLoader classLoader = eq1.class.getClassLoader();
            classLoader.getClass();
            bundle2.setClassLoader(classLoader);
            iy0 iy0Var = new iy0(bundle2.size());
            for (String str2 : bundle2.keySet()) {
                str2.getClass();
                iy0Var.put(str2, bundle2.get(str2));
            }
            eq1Var = new eq1(iy0Var.b());
        }
        linkedHashMap.put(str, eq1Var);
        return eq1Var;
    }

    public static ef2 n(Class cls) throws InvocationTargetException {
        try {
            Constructor declaredConstructor = cls.getDeclaredConstructor(null);
            if (!Modifier.isPublic(declaredConstructor.getModifiers())) {
                throw new RuntimeException("Cannot create an instance of " + cls);
            }
            try {
                Object objNewInstance = declaredConstructor.newInstance(null);
                objNewInstance.getClass();
                return (ef2) objNewInstance;
            } catch (IllegalAccessException e2) {
                h81.k("Cannot create an instance of ", cls, e2);
                return null;
            } catch (InstantiationException e3) {
                h81.k("Cannot create an instance of ", cls, e3);
                return null;
            }
        } catch (NoSuchMethodException e4) {
            h81.k("Cannot create an instance of ", cls, e4);
            return null;
        }
    }

    public static final void o(p11 p11Var, fm fmVar, ak akVar, float f2, gw1 gw1Var, r42 r42Var, x30 x30Var) {
        ArrayList arrayList = p11Var.h;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            oc1 oc1Var = (oc1) arrayList.get(i2);
            oc1Var.a.g(fmVar, akVar, f2, gw1Var, r42Var, x30Var);
            fmVar.g(0.0f, oc1Var.a.b());
        }
    }

    public static final void p(nq1 nq1Var) {
        iu0 iu0Var = nq1Var.g().h;
        if (iu0Var != iu0.g && iu0Var != iu0.h) {
            dk.u("Failed to enable `SavedStateHandle` for `", nq1Var, "`. The `Lifecycle.State` must be `INITIALIZED` or `CREATED`, but was `", iu0Var, "`. You must call `enableSavedStateHandles()` before the `Lifecycle.State` moves to `STARTED`.");
        } else if (nq1Var.b().m("androidx.lifecycle.internal.SavedStateHandlesProvider") == null) {
            iq1 iq1Var = new iq1(nq1Var.b(), (lf2) nq1Var);
            nq1Var.b().r("androidx.lifecycle.internal.SavedStateHandlesProvider", iq1Var);
            nq1Var.g().a(new ql1(iq1Var, (byte) 3));
        }
    }

    public static void q(Canvas canvas, boolean z) {
        Method method;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 29) {
            if (z) {
                canvas.enableZ();
                return;
            } else {
                canvas.disableZ();
                return;
            }
        }
        if (!x) {
            try {
                if (i2 == 28) {
                    Method declaredMethod = Class.class.getDeclaredMethod("getDeclaredMethod", String.class, new Class[0].getClass());
                    v = (Method) declaredMethod.invoke(Canvas.class, "insertReorderBarrier", new Class[0]);
                    w = (Method) declaredMethod.invoke(Canvas.class, "insertInorderBarrier", new Class[0]);
                } else {
                    v = Canvas.class.getDeclaredMethod("insertReorderBarrier", null);
                    w = Canvas.class.getDeclaredMethod("insertInorderBarrier", null);
                }
                Method method2 = v;
                if (method2 != null) {
                    method2.setAccessible(true);
                }
                Method method3 = w;
                if (method3 != null) {
                    method3.setAccessible(true);
                }
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            }
            x = true;
        }
        if (z) {
            try {
                Method method4 = v;
                if (method4 != null) {
                    method4.invoke(canvas, null);
                }
            } catch (IllegalAccessException | InvocationTargetException unused2) {
                return;
            }
        }
        if (z || (method = w) == null) {
            return;
        }
        method.invoke(canvas, null);
    }

    public static boolean r(Type type, Type type2) {
        if (type == type2) {
            return true;
        }
        if (type instanceof Class) {
            return type.equals(type2);
        }
        if (type instanceof ParameterizedType) {
            if (!(type2 instanceof ParameterizedType)) {
                return false;
            }
            ParameterizedType parameterizedType = (ParameterizedType) type;
            ParameterizedType parameterizedType2 = (ParameterizedType) type2;
            Type ownerType = parameterizedType.getOwnerType();
            Type ownerType2 = parameterizedType2.getOwnerType();
            return (ownerType == ownerType2 || (ownerType != null && ownerType.equals(ownerType2))) && parameterizedType.getRawType().equals(parameterizedType2.getRawType()) && Arrays.equals(parameterizedType.getActualTypeArguments(), parameterizedType2.getActualTypeArguments());
        }
        if (type instanceof GenericArrayType) {
            if (type2 instanceof GenericArrayType) {
                return r(((GenericArrayType) type).getGenericComponentType(), ((GenericArrayType) type2).getGenericComponentType());
            }
            return false;
        }
        if (type instanceof WildcardType) {
            if (!(type2 instanceof WildcardType)) {
                return false;
            }
            WildcardType wildcardType = (WildcardType) type;
            WildcardType wildcardType2 = (WildcardType) type2;
            return Arrays.equals(wildcardType.getUpperBounds(), wildcardType2.getUpperBounds()) && Arrays.equals(wildcardType.getLowerBounds(), wildcardType2.getLowerBounds());
        }
        if (!(type instanceof TypeVariable) || !(type2 instanceof TypeVariable)) {
            return false;
        }
        TypeVariable typeVariable = (TypeVariable) type;
        TypeVariable typeVariable2 = (TypeVariable) type2;
        return typeVariable.getGenericDeclaration() == typeVariable2.getGenericDeclaration() && typeVariable.getName().equals(typeVariable2.getName());
    }

    public static final boolean s(long j2, long j3) {
        return j2 == j3;
    }

    public static final long t(long j2, boolean z, int i2, float f2) {
        int iH = ((z || i2 == 2 || i2 == 4 || i2 == 5) && du.d(j2)) ? du.h(j2) : Integer.MAX_VALUE;
        if (du.j(j2) != iH) {
            iH = za1.m(ab1.d(f2), du.j(j2), iH);
        }
        return yi.r(0, iH, 0, du.g(j2));
    }

    public static String u(Context context, int i2) {
        if (context == null) {
            return "";
        }
        if (i2 == 1) {
            return context.getString(R.string.fingerprint_error_hw_not_available);
        }
        if (i2 != 7) {
            switch (i2) {
                case 9:
                    break;
                case 10:
                    return context.getString(R.string.fingerprint_error_user_canceled);
                case 11:
                    return context.getString(R.string.fingerprint_error_no_fingerprints);
                case 12:
                    return context.getString(R.string.fingerprint_error_hw_not_present);
                default:
                    Log.e("BiometricUtils", "Unknown error code: " + i2);
                    return context.getString(R.string.default_error_msg);
            }
        }
        return context.getString(R.string.fingerprint_error_lockout);
    }

    public static Type v(Type type, Class cls, Class cls2) {
        if (cls2 == cls) {
            return type;
        }
        if (cls2.isInterface()) {
            Class<?>[] interfaces = cls.getInterfaces();
            int length = interfaces.length;
            for (int i2 = 0; i2 < length; i2++) {
                Class<?> cls3 = interfaces[i2];
                if (cls3 == cls2) {
                    return cls.getGenericInterfaces()[i2];
                }
                if (cls2.isAssignableFrom(cls3)) {
                    return v(cls.getGenericInterfaces()[i2], interfaces[i2], cls2);
                }
            }
        }
        if (!cls.isInterface()) {
            while (cls != Object.class) {
                Class<?> superclass = cls.getSuperclass();
                if (superclass == cls2) {
                    return cls.getGenericSuperclass();
                }
                if (cls2.isAssignableFrom(superclass)) {
                    return v(cls.getGenericSuperclass(), superclass, cls2);
                }
                cls = superclass;
            }
        }
        return cls2;
    }

    public static final int w(SerialDescriptor serialDescriptor, mo0 mo0Var, String str) {
        serialDescriptor.getClass();
        str.getClass();
        J(mo0Var, serialDescriptor);
        int iA = serialDescriptor.a(str);
        if (iA != -3) {
            return iA;
        }
        p1 p1Var = mo0Var.c;
        k9 k9Var = new k9((Object) serialDescriptor, (Object) mo0Var, (byte) 10);
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) p1Var.g;
        Map map = (Map) concurrentHashMap.get(serialDescriptor);
        wg wgVar = l;
        Object obj = map != null ? map.get(wgVar) : null;
        Object objA = obj != null ? obj : null;
        if (objA == null) {
            objA = k9Var.a();
            Object concurrentHashMap2 = concurrentHashMap.get(serialDescriptor);
            if (concurrentHashMap2 == null) {
                concurrentHashMap2 = new ConcurrentHashMap(2);
                concurrentHashMap.put(serialDescriptor, concurrentHashMap2);
            }
            ((Map) concurrentHashMap2).put(wgVar, objA);
        }
        Integer num = (Integer) ((Map) objA).get(str);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    public static final ca x(iw iwVar) {
        ca caVar = (ca) iwVar.u(o3.Y);
        if (caVar != null) {
            return caVar;
        }
        dk.t("A MonotonicFrameClock is not available in this CoroutineContext. Callers should supply an appropriate MonotonicFrameClock using withContext.");
        return null;
    }

    public static Type y(int i2, ParameterizedType parameterizedType) {
        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
        if (i2 >= 0 && i2 < actualTypeArguments.length) {
            Type type = actualTypeArguments[i2];
            return type instanceof WildcardType ? ((WildcardType) type).getUpperBounds()[0] : type;
        }
        StringBuilder sbQ = hz1.q(i2, "Index ", " not in range [0,");
        sbQ.append(actualTypeArguments.length);
        sbQ.append(") for ");
        sbQ.append(parameterizedType);
        throw new IllegalArgumentException(sbQ.toString());
    }

    public static Class z(Type type) {
        Objects.requireNonNull(type, "type == null");
        if (type instanceof Class) {
            return (Class) type;
        }
        if (type instanceof ParameterizedType) {
            Type rawType = ((ParameterizedType) type).getRawType();
            if (rawType instanceof Class) {
                return (Class) rawType;
            }
            throw new IllegalArgumentException();
        }
        if (type instanceof GenericArrayType) {
            return Array.newInstance((Class<?>) z(((GenericArrayType) type).getGenericComponentType()), 0).getClass();
        }
        if (type instanceof TypeVariable) {
            return Object.class;
        }
        if (type instanceof WildcardType) {
            return z(((WildcardType) type).getUpperBounds()[0]);
        }
        StringBuilder sb = new StringBuilder("Expected a Class, ParameterizedType, or GenericArrayType, but <");
        sb.append(type);
        h81.l(sb, "> is of type ", type.getClass().getName());
        return null;
    }

    public void M(o0 o0Var, o0 o0Var2) {
        o0Var.b = o0Var2;
    }

    public void N(o0 o0Var, Thread thread) {
        o0Var.a = thread;
    }

    public boolean f(p0 p0Var, l0 l0Var) {
        l0 l0Var2 = l0.b;
        synchronized (p0Var) {
            try {
                if (p0Var.g != l0Var) {
                    return false;
                }
                p0Var.g = l0Var2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean g(p0 p0Var, Object obj, Object obj2) {
        synchronized (p0Var) {
            try {
                if (p0Var.f != obj) {
                    return false;
                }
                p0Var.f = obj2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean h(p0 p0Var, o0 o0Var, o0 o0Var2) {
        synchronized (p0Var) {
            try {
                if (p0Var.h != o0Var) {
                    return false;
                }
                p0Var.h = o0Var2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
