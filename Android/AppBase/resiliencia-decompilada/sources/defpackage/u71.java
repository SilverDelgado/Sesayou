package defpackage;

import android.graphics.Path;
import java.lang.reflect.Field;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.Arrays;
import java.util.List;
import kotlin.Lazy;
import kotlinx.serialization.KSerializer;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class u71 implements sf2 {
    public static final float a = 64.0f;

    public static final rl1 d(long j, long j2) {
        int i = (int) (j >> 32);
        int i2 = (int) (j & 4294967295L);
        return new rl1(Float.intBitsToFloat(i), Float.intBitsToFloat(i2), Float.intBitsToFloat((int) (j2 >> 32)) + Float.intBitsToFloat(i), Float.intBitsToFloat((int) (j2 & 4294967295L)) + Float.intBitsToFloat(i2));
    }

    public static final zt1 e(dx1 dx1Var, v01 v01Var) {
        zw zwVarA = dx1Var.a();
        ce0 ce0Var = (ce0) dx1Var.d;
        boolean z = zwVarA == zw.f;
        return new zt1(f(ce0Var, z, true, v01Var), f(ce0Var, z, false, v01Var), z);
    }

    public static final yt1 f(ce0 ce0Var, boolean z, boolean z2, v01 v01Var) {
        long jC;
        long j;
        int i = z2 ? ce0Var.b : ce0Var.c;
        switch (v01Var.f) {
            case 10:
                String str = ((w62) ce0Var.e).a.a.g;
                jC = qa1.c(ec1.g(i, str), ec1.f(i, str));
                break;
            default:
                jC = ((w62) ce0Var.e).i(i);
                break;
        }
        if (z ^ z2) {
            int i2 = d72.c;
            j = jC >> 32;
        } else {
            int i3 = d72.c;
            j = 4294967295L & jC;
        }
        return ce0Var.a((int) j);
    }

    public static void g(StringBuilder sb, Object obj, kd0 kd0Var) {
        if (kd0Var != null) {
            sb.append((CharSequence) kd0Var.k(obj));
            return;
        }
        if (obj == null ? true : obj instanceof CharSequence) {
            sb.append((CharSequence) obj);
        } else if (obj instanceof Character) {
            sb.append(((Character) obj).charValue());
        } else {
            sb.append((CharSequence) obj.toString());
        }
    }

    public static final yt1 h(yt1 yt1Var, ce0 ce0Var, int i) {
        return new yt1(((w62) ce0Var.e).a(i), i, yt1Var.c);
    }

    public static void i(Object obj, String str) {
        if (obj == null) {
            throw new NullPointerException(str);
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x003d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:21:0x003e A[RETURN] */
    public static final int j(mp1 mp1Var, String str) {
        mp1Var.getClass();
        int columnCount = mp1Var.getColumnCount();
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i2 >= columnCount) {
                i2 = -1;
                break;
            }
            if (str.equals(mp1Var.getColumnName(i2))) {
                break;
            }
            i2++;
        }
        if (i2 >= 0) {
            return i2;
        }
        String strL = hz1.l("`", str, '`');
        int columnCount2 = mp1Var.getColumnCount();
        while (i < columnCount2) {
            if (strL.equals(mp1Var.getColumnName(i))) {
                if (i >= 0) {
                    return i;
                }
                return -1;
            }
            i++;
        }
        i = -1;
        if (i >= 0) {
            return i;
        }
        return -1;
    }

    public static final void k(a8 a8Var, double d, double d2, double d3, double d4, double d5, double d6, double d7, boolean z, boolean z2) {
        double d8;
        double d9;
        double d10 = d5;
        double d11 = (d7 / 180.0d) * 3.141592653589793d;
        double dCos = Math.cos(d11);
        double dSin = Math.sin(d11);
        double d12 = ((d2 * dSin) + (d * dCos)) / d10;
        double d13 = ((d2 * dCos) + ((-d) * dSin)) / d6;
        double d14 = ((d4 * dSin) + (d3 * dCos)) / d10;
        double d15 = ((d4 * dCos) + ((-d3) * dSin)) / d6;
        double d16 = d12 - d14;
        double d17 = d13 - d15;
        double d18 = (d12 + d14) / 2.0d;
        double d19 = (d13 + d15) / 2.0d;
        double d20 = (d17 * d17) + (d16 * d16);
        if (d20 == 0.0d) {
            return;
        }
        double d21 = (1.0d / d20) - 0.25d;
        if (d21 < 0.0d) {
            double dSqrt = (float) (Math.sqrt(d20) / 1.99999d);
            k(a8Var, d, d2, d3, d4, d10 * dSqrt, d6 * dSqrt, d7, z, z2);
            return;
        }
        double dSqrt2 = Math.sqrt(d21);
        double d22 = d16 * dSqrt2;
        double d23 = dSqrt2 * d17;
        if (z == z2) {
            d8 = d18 - d23;
            d9 = d19 + d22;
        } else {
            d8 = d18 + d23;
            d9 = d19 - d22;
        }
        double dAtan2 = Math.atan2(d13 - d9, d12 - d8);
        double dAtan3 = Math.atan2(d15 - d9, d14 - d8) - dAtan2;
        if (z2 != (dAtan3 >= 0.0d)) {
            dAtan3 = dAtan3 > 0.0d ? dAtan3 - 6.283185307179586d : dAtan3 + 6.283185307179586d;
        }
        double d24 = d8 * d10;
        double d25 = d9 * d6;
        double d26 = (d24 * dCos) - (d25 * dSin);
        double d27 = (d25 * dCos) + (d24 * dSin);
        int iCeil = (int) Math.ceil(Math.abs((dAtan3 * 4.0d) / 3.141592653589793d));
        double dCos2 = Math.cos(d11);
        double dSin2 = Math.sin(d11);
        double dCos3 = Math.cos(dAtan2);
        double dSin3 = Math.sin(dAtan2);
        double d28 = -d10;
        double d29 = d28 * dCos2;
        double d30 = d6 * dSin2;
        double d31 = (d29 * dSin3) - (d30 * dCos3);
        double d32 = d28 * dSin2;
        double d33 = d6 * dCos2;
        double d34 = (dCos3 * d33) + (dSin3 * d32);
        double d35 = dAtan3 / ((double) iCeil);
        double d36 = dAtan2;
        double d37 = d31;
        int i = 0;
        double d38 = d34;
        double d39 = d2;
        while (i < iCeil) {
            double d40 = d36 + d35;
            double dSin4 = Math.sin(d40);
            double dCos4 = Math.cos(d40);
            int i2 = iCeil;
            double d41 = (((d10 * dCos2) * dCos4) + d26) - (d30 * dSin4);
            double d42 = (d33 * dSin4) + (d10 * dSin2 * dCos4) + d27;
            double d43 = (d29 * dSin4) - (d30 * dCos4);
            double d44 = (dCos4 * d33) + (dSin4 * d32);
            double d45 = d40 - d36;
            double dTan = Math.tan(d45 / 2.0d);
            double dSqrt3 = ((Math.sqrt(((dTan * 3.0d) * dTan) + 4.0d) - 1.0d) * Math.sin(d45)) / 3.0d;
            a8Var.a.cubicTo((float) ((d37 * dSqrt3) + d), (float) ((d38 * dSqrt3) + d39), (float) (d41 - (dSqrt3 * d43)), (float) (d42 - (dSqrt3 * d44)), (float) d41, (float) d42);
            d35 = d35;
            dSin2 = dSin2;
            d26 = d26;
            d = d41;
            i++;
            d32 = d32;
            d36 = d40;
            d38 = d44;
            d37 = d43;
            iCeil = i2;
            d39 = d42;
            d10 = d5;
        }
    }

    public static final rl1 l(of1 of1Var, int i, h92 h92Var, w62 w62Var, boolean z, int i2) {
        rl1 rl1VarC = w62Var != null ? w62Var.c(h92Var.b.r(i)) : rl1.e;
        int iP = of1Var.P(2.0f);
        float f = rl1VarC.a;
        return new rl1(z ? (i2 - f) - iP : f, rl1VarC.b, z ? i2 - f : iP + f, rl1VarC.d);
    }

    public static jd1 m(Object obj) {
        return new jd1(obj, v01.w);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void n(o01 o01Var, zc0 zc0Var) {
        v71 v71Var = o01Var.l;
        if (v71Var == null) {
            v71Var = new v71((t71) o01Var);
            o01Var.l = v71Var;
        }
        sb1 snapshotObserver = ((b5) to1.R(o01Var)).getSnapshotObserver();
        snapshotObserver.a.c(v71Var, u4.H, zc0Var);
    }

    public static final Class o(Type type) {
        if (type instanceof Class) {
            return (Class) type;
        }
        if (type instanceof ParameterizedType) {
            Type rawType = ((ParameterizedType) type).getRawType();
            rawType.getClass();
            return o(rawType);
        }
        if (type instanceof WildcardType) {
            Type[] upperBounds = ((WildcardType) type).getUpperBounds();
            upperBounds.getClass();
            Object objK0 = kf.k0(upperBounds);
            objK0.getClass();
            return o((Type) objK0);
        }
        if (type instanceof GenericArrayType) {
            Type genericComponentType = ((GenericArrayType) type).getGenericComponentType();
            genericComponentType.getClass();
            return o(genericComponentType);
        }
        StringBuilder sb = new StringBuilder("type should be an instance of Class<?>, GenericArrayType, ParametrizedType or WildcardType, but actual argument ");
        sb.append(type);
        h81.l(sb, " has type ", bm1.a(type.getClass()));
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00c1  */
    public static final KSerializer p(sw0 sw0Var, Class cls, List list) throws IllegalAccessException, InvocationTargetException {
        Object obj;
        KSerializer oh1Var;
        Field field;
        Object obj2;
        KSerializer kSerializerK;
        Field field2;
        KSerializer o60Var;
        vv1 vv1Var;
        KSerializer[] kSerializerArr = (KSerializer[]) list.toArray(new KSerializer[0]);
        KSerializer[] kSerializerArr2 = (KSerializer[]) Arrays.copyOf(kSerializerArr, kSerializerArr.length);
        if (cls.isEnum() && cls.getAnnotation(vv1.class) == null && cls.getAnnotation(mh1.class) == null) {
            Object[] enumConstants = cls.getEnumConstants();
            String canonicalName = cls.getCanonicalName();
            canonicalName.getClass();
            enumConstants.getClass();
            o60Var = new o60(canonicalName, (Enum[]) enumConstants);
        } else {
            KSerializer[] kSerializerArr3 = (KSerializer[]) Arrays.copyOf(kSerializerArr2, kSerializerArr2.length);
            try {
                Field declaredField = cls.getDeclaredField("Companion");
                declaredField.setAccessible(true);
                obj = declaredField.get(null);
            } catch (Throwable unused) {
                obj = null;
            }
            KSerializer kSerializerK2 = obj == null ? null : oa1.k(obj, (KSerializer[]) Arrays.copyOf(kSerializerArr3, kSerializerArr3.length));
            if (kSerializerK2 != null) {
                o60Var = kSerializerK2;
            } else {
                String canonicalName2 = cls.getCanonicalName();
                if (canonicalName2 == null || canonicalName2.startsWith("java.") || canonicalName2.startsWith("kotlin.")) {
                    oh1Var = null;
                } else {
                    Field[] declaredFields = cls.getDeclaredFields();
                    declaredFields.getClass();
                    int length = declaredFields.length;
                    int i = 0;
                    boolean z = false;
                    Field field3 = null;
                    while (true) {
                        if (i >= length) {
                            if (!z) {
                                break;
                            }
                            break;
                        }
                        Field field4 = declaredFields[i];
                        if (sm.d(field4.getName(), "INSTANCE") && sm.d(field4.getType(), cls) && Modifier.isStatic(field4.getModifiers())) {
                            if (!z) {
                                z = true;
                                field3 = field4;
                            }
                        }
                        i++;
                        field3 = null;
                        break;
                    }
                    if (field3 == null) {
                        oh1Var = null;
                    } else {
                        Object obj3 = field3.get(null);
                        Method[] methods = cls.getMethods();
                        methods.getClass();
                        int length2 = methods.length;
                        int i2 = 0;
                        boolean z2 = false;
                        Method method = null;
                        while (true) {
                            if (i2 >= length2) {
                                if (!z2) {
                                    break;
                                }
                                break;
                            }
                            Method method2 = methods[i2];
                            if (sm.d(method2.getName(), "serializer")) {
                                Class<?>[] parameterTypes = method2.getParameterTypes();
                                parameterTypes.getClass();
                                if (parameterTypes.length == 0 && sm.d(method2.getReturnType(), KSerializer.class)) {
                                    if (!z2) {
                                        z2 = true;
                                        method = method2;
                                    }
                                }
                            }
                            i2++;
                            method = null;
                            break;
                        }
                        if (method == null) {
                            oh1Var = null;
                        } else {
                            Object objInvoke = method.invoke(obj3, null);
                            if (objInvoke instanceof KSerializer) {
                                oh1Var = (KSerializer) objInvoke;
                            } else {
                                oh1Var = null;
                            }
                        }
                    }
                }
                if (oh1Var != null) {
                    o60Var = oh1Var;
                } else {
                    KSerializer[] kSerializerArr4 = (KSerializer[]) Arrays.copyOf(kSerializerArr2, kSerializerArr2.length);
                    Field[] declaredFields2 = cls.getDeclaredFields();
                    declaredFields2.getClass();
                    int length3 = declaredFields2.length;
                    int i3 = 0;
                    while (true) {
                        if (i3 >= length3) {
                            field = null;
                            break;
                        }
                        field = declaredFields2[i3];
                        if (Modifier.isStatic(field.getModifiers()) && field.getType().getAnnotation(t31.class) != null) {
                            break;
                        }
                        i3++;
                    }
                    if (field == null) {
                        obj2 = null;
                    } else {
                        try {
                            field.setAccessible(true);
                            obj2 = field.get(null);
                        } catch (Throwable unused2) {
                            obj2 = null;
                        }
                    }
                    if (obj2 == null || (kSerializerK = oa1.k(obj2, (KSerializer[]) Arrays.copyOf(kSerializerArr4, kSerializerArr4.length))) == null) {
                        try {
                            Class<?>[] declaredClasses = cls.getDeclaredClasses();
                            declaredClasses.getClass();
                            int length4 = declaredClasses.length;
                            Class<?> cls2 = null;
                            int i4 = 0;
                            boolean z3 = false;
                            while (true) {
                                if (i4 < length4) {
                                    Class<?> cls3 = declaredClasses[i4];
                                    if (cls3.getSimpleName().equals("$serializer")) {
                                        if (!z3) {
                                            z3 = true;
                                            cls2 = cls3;
                                        }
                                    }
                                    i4++;
                                } else if (!z3) {
                                }
                                cls2 = null;
                                break;
                            }
                            Object obj4 = (cls2 == null || (field2 = cls2.getField("INSTANCE")) == null) ? null : field2.get(null);
                            kSerializerK = obj4 instanceof KSerializer ? (KSerializer) obj4 : null;
                        } catch (NoSuchFieldException unused3) {
                        }
                    }
                    o60Var = kSerializerK;
                    if (o60Var == null) {
                        if (cls.getAnnotation(mh1.class) == null && ((vv1Var = (vv1) cls.getAnnotation(vv1.class)) == null || !bm1.a(vv1Var.with()).equals(bm1.a(oh1.class)))) {
                            o60Var = null;
                        } else {
                            oh1Var = new oh1(bm1.a(cls));
                            o60Var = oh1Var;
                        }
                    }
                }
            }
        }
        if (o60Var != null) {
            return o60Var;
        }
        KSerializer kSerializer = (KSerializer) gj1.a.get(bm1.a(cls));
        if (kSerializer != null) {
            return kSerializer;
        }
        if (cls.isInterface()) {
            return new oh1(bm1.a(cls));
        }
        return null;
    }

    public static final d31 q(Object obj, he0 he0Var) {
        Object objL = he0Var.L();
        if (objL == fs.a) {
            objL = m(obj);
            he0Var.g0(objL);
        }
        d31 d31Var = (d31) objL;
        d31Var.setValue(obj);
        return d31Var;
    }

    public static final KSerializer r(sw0 sw0Var, Type type) {
        sw0Var.getClass();
        type.getClass();
        KSerializer kSerializerS = s(sw0Var, type, true);
        if (kSerializerS != null) {
            return kSerializerS;
        }
        Class clsO = o(type);
        clsO.getClass();
        throw new wv1(d91.G(bm1.a(clsO)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r7v20 kotlinx.serialization.KSerializer, still in use, count: 2, list:
          (r7v20 kotlinx.serialization.KSerializer) from 0x002d: IF  (r7v20 kotlinx.serialization.KSerializer) == (null kotlinx.serialization.KSerializer)  -> B:50:0x00e5 A[HIDDEN] (LINE:46)
          (r7v20 kotlinx.serialization.KSerializer) from 0x0031: PHI (r7 I:??) = (r7v20 kotlinx.serialization.KSerializer) binds: [B:11:0x002d] A[DONT_GENERATE, DONT_INLINE]
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:133)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    public static final kotlinx.serialization.KSerializer s(defpackage.sw0 r7, java.lang.reflect.Type r8, boolean r9) {
        /*
            Method dump skipped, instruction units count: 518
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u71.s(sw0, java.lang.reflect.Type, boolean):kotlinx.serialization.KSerializer");
    }

    public static final void t(List list, a8 a8Var) {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        float f8;
        float f9;
        float f10;
        List list2 = list;
        Path path = a8Var.a;
        Path.FillType fillType = path.getFillType();
        Path.FillType fillType2 = Path.FillType.EVEN_ODD;
        boolean z = fillType == fillType2;
        path.rewind();
        if (!z) {
            fillType2 = Path.FillType.WINDING;
        }
        path.setFillType(fillType2);
        qe1 qe1Var = list2.isEmpty() ? yd1.c : (qe1) list2.get(0);
        int size = list2.size();
        float f11 = 0.0f;
        int i = 0;
        float f12 = 0.0f;
        float f13 = 0.0f;
        float f14 = 0.0f;
        float f15 = 0.0f;
        float f16 = 0.0f;
        float f17 = 0.0f;
        while (i < size) {
            qe1 qe1Var2 = (qe1) list2.get(i);
            if (qe1Var2 instanceof yd1) {
                path.close();
                path = path;
                size = size;
                f11 = f11;
                i = i;
                qe1Var2 = qe1Var2;
                f12 = f16;
                f14 = f12;
                f13 = f17;
                f15 = f13;
            } else {
                if (qe1Var2 instanceof ke1) {
                    ke1 ke1Var = (ke1) qe1Var2;
                    float f18 = ke1Var.c;
                    f14 += f18;
                    float f19 = ke1Var.d;
                    f15 += f19;
                    path.rMoveTo(f18, f19);
                    path = path;
                    f16 = f14;
                    f17 = f15;
                } else if (qe1Var2 instanceof ce1) {
                    ce1 ce1Var = (ce1) qe1Var2;
                    float f20 = ce1Var.c;
                    float f21 = ce1Var.d;
                    path.moveTo(f20, f21);
                    f15 = f21;
                    f17 = f15;
                    f14 = f20;
                    f16 = f14;
                } else if (qe1Var2 instanceof je1) {
                    je1 je1Var = (je1) qe1Var2;
                    float f22 = je1Var.d;
                    float f23 = je1Var.c;
                    path.rLineTo(f23, f22);
                    f14 += f23;
                    f15 += f22;
                } else if (qe1Var2 instanceof be1) {
                    be1 be1Var = (be1) qe1Var2;
                    float f24 = be1Var.d;
                    float f25 = be1Var.c;
                    path.lineTo(f25, f24);
                    f14 = f25;
                    f15 = f24;
                } else if (qe1Var2 instanceof ie1) {
                    float f26 = ((ie1) qe1Var2).c;
                    path.rLineTo(f26, f11);
                    f14 += f26;
                } else if (qe1Var2 instanceof ae1) {
                    float f27 = ((ae1) qe1Var2).c;
                    path.lineTo(f27, f15);
                    f14 = f27;
                } else if (qe1Var2 instanceof oe1) {
                    float f28 = ((oe1) qe1Var2).c;
                    path.rLineTo(f11, f28);
                    f15 += f28;
                } else if (qe1Var2 instanceof pe1) {
                    float f29 = ((pe1) qe1Var2).c;
                    path.lineTo(f14, f29);
                    f15 = f29;
                } else {
                    if (qe1Var2 instanceof he1) {
                        he1 he1Var = (he1) qe1Var2;
                        path.rCubicTo(he1Var.c, he1Var.d, he1Var.e, he1Var.f, he1Var.g, he1Var.h);
                        f3 = he1Var.e + f14;
                        f4 = he1Var.f + f15;
                        f14 += he1Var.g;
                        f10 = he1Var.h;
                    } else {
                        if (qe1Var2 instanceof zd1) {
                            zd1 zd1Var = (zd1) qe1Var2;
                            path.cubicTo(zd1Var.c, zd1Var.d, zd1Var.e, zd1Var.f, zd1Var.g, zd1Var.h);
                            f3 = zd1Var.e;
                            f5 = zd1Var.f;
                            f6 = zd1Var.g;
                            f7 = zd1Var.h;
                        } else if (qe1Var2 instanceof me1) {
                            if (qe1Var.a) {
                                f8 = f14 - f12;
                                f9 = f15 - f13;
                            } else {
                                f8 = f11;
                                f9 = f8;
                            }
                            me1 me1Var = (me1) qe1Var2;
                            path.rCubicTo(f8, f9, me1Var.c, me1Var.d, me1Var.e, me1Var.f);
                            f3 = me1Var.c + f14;
                            f4 = me1Var.d + f15;
                            f14 += me1Var.e;
                            f10 = me1Var.f;
                        } else if (qe1Var2 instanceof ee1) {
                            if (qe1Var.a) {
                                f14 = (f14 * 2.0f) - f12;
                                f15 = (2.0f * f15) - f13;
                            }
                            ee1 ee1Var = (ee1) qe1Var2;
                            path.cubicTo(f14, f15, ee1Var.c, ee1Var.d, ee1Var.e, ee1Var.f);
                            f3 = ee1Var.c;
                            f5 = ee1Var.d;
                            f6 = ee1Var.e;
                            f7 = ee1Var.f;
                        } else if (qe1Var2 instanceof le1) {
                            le1 le1Var = (le1) qe1Var2;
                            float f30 = le1Var.f;
                            float f31 = le1Var.e;
                            float f32 = le1Var.d;
                            float f33 = le1Var.c;
                            path.rQuadTo(f33, f32, f31, f30);
                            float f34 = f33 + f14;
                            float f35 = f32 + f15;
                            f14 += f31;
                            f15 += f30;
                            f12 = f34;
                            f13 = f35;
                        } else if (qe1Var2 instanceof de1) {
                            de1 de1Var = (de1) qe1Var2;
                            float f36 = de1Var.f;
                            float f37 = de1Var.e;
                            float f38 = de1Var.d;
                            f3 = de1Var.c;
                            path.quadTo(f3, f38, f37, f36);
                            f15 = f36;
                            f14 = f37;
                            f13 = f38;
                            f12 = f3;
                        } else if (qe1Var2 instanceof ne1) {
                            if (qe1Var.b) {
                                f = f14 - f12;
                                f2 = f15 - f13;
                            } else {
                                f = f11;
                                f2 = f;
                            }
                            ne1 ne1Var = (ne1) qe1Var2;
                            float f39 = ne1Var.d;
                            float f40 = ne1Var.c;
                            path.rQuadTo(f, f2, f40, f39);
                            f3 = f + f14;
                            f4 = f2 + f15;
                            f14 += f40;
                            f15 += f39;
                            f13 = f4;
                            f12 = f3;
                        } else if (qe1Var2 instanceof fe1) {
                            if (qe1Var.b) {
                                f14 = (f14 * 2.0f) - f12;
                                f15 = (2.0f * f15) - f13;
                            }
                            fe1 fe1Var = (fe1) qe1Var2;
                            float f41 = fe1Var.d;
                            float f42 = fe1Var.c;
                            path.quadTo(f14, f15, f42, f41);
                            path = path;
                            size = size;
                            f11 = f11;
                            i = i;
                            f13 = f15;
                            qe1Var2 = qe1Var2;
                            f15 = f41;
                            f12 = f14;
                            f14 = f42;
                        } else if (qe1Var2 instanceof ge1) {
                            ge1 ge1Var = (ge1) qe1Var2;
                            float f43 = ge1Var.h + f14;
                            float f44 = ge1Var.i + f15;
                            size = size;
                            f11 = 0.0f;
                            path = path;
                            i = i;
                            k(a8Var, f14, f15, f43, f44, ge1Var.c, ge1Var.d, ge1Var.e, ge1Var.f, ge1Var.g);
                            f12 = f43;
                            f14 = f12;
                            f13 = f44;
                            f15 = f13;
                            qe1Var2 = qe1Var2;
                        } else {
                            path = path;
                            size = size;
                            f11 = f11;
                            i = i;
                            if (!(qe1Var2 instanceof xd1)) {
                                dk.n();
                                return;
                            }
                            xd1 xd1Var = (xd1) qe1Var2;
                            float f45 = xd1Var.i;
                            float f46 = xd1Var.h;
                            qe1Var2 = qe1Var2;
                            k(a8Var, f14, f15, f46, f45, xd1Var.c, xd1Var.d, xd1Var.e, xd1Var.f, xd1Var.g);
                            f13 = f45;
                            f15 = f13;
                            f12 = f46;
                            f14 = f12;
                        }
                        path = path;
                        f14 = f6;
                        f15 = f7;
                        f13 = f5;
                        f12 = f3;
                    }
                    f15 += f10;
                    f13 = f4;
                    f12 = f3;
                }
                qe1Var2 = qe1Var2;
            }
            i++;
            list2 = list;
            size = size;
            path = path;
            qe1Var = qe1Var2;
            f11 = f11;
        }
    }

    public static final double u(long j) {
        return ((j >>> 11) * 2048.0d) + (j & 2047);
    }

    public static final yt1 v(final dx1 dx1Var, final ce0 ce0Var, yt1 yt1Var) {
        zw zwVar;
        int i = ce0Var.c;
        int i2 = ce0Var.b;
        boolean z = dx1Var.b;
        final int i3 = z ? i2 : i;
        w62 w62Var = (w62) ce0Var.e;
        int i4 = ce0Var.d;
        zc0 zc0Var = new zc0() { // from class: au1
            @Override // defpackage.zc0
            public final Object a() {
                return Integer.valueOf(((w62) ce0Var.e).b.d(i3));
            }
        };
        rt0 rt0Var = rt0.g;
        final Lazy lazyF = to1.F(rt0Var, zc0Var);
        final int i5 = z ? i : i2;
        Lazy lazyF2 = to1.F(rt0Var, new zc0() { // from class: bu1
            @Override // defpackage.zc0
            public final Object a() {
                ce0 ce0Var2 = ce0Var;
                w62 w62Var2 = (w62) ce0Var2.e;
                int iIntValue = ((Number) lazyF.getValue()).intValue();
                dx1 dx1Var2 = dx1Var;
                boolean z2 = dx1Var2.b;
                boolean z3 = dx1Var2.a() == zw.f;
                int i6 = i3;
                long jI = w62Var2.i(i6);
                p11 p11Var = w62Var2.b;
                int i7 = d72.c;
                int iF = (int) (jI >> 32);
                int i8 = p11Var.f;
                if (p11Var.d(iF) != iIntValue) {
                    iF = iIntValue >= i8 ? w62Var2.f(i8 - 1) : w62Var2.f(iIntValue);
                }
                int iC = (int) (jI & 4294967295L);
                if (p11Var.d(iC) != iIntValue) {
                    iC = iIntValue >= i8 ? p11Var.c(i8 - 1, false) : p11Var.c(iIntValue, false);
                }
                int i9 = i5;
                if (iF == i9) {
                    return ce0Var2.a(iC);
                }
                if (iC == i9) {
                    return ce0Var2.a(iF);
                }
                if (!(z2 ^ z3) ? i6 >= iF : i6 > iC) {
                    iF = iC;
                }
                return ce0Var2.a(iF);
            }
        });
        if (1 != yt1Var.c) {
            return (yt1) lazyF2.getValue();
        }
        if (i3 == i4) {
            return yt1Var;
        }
        if (((Number) lazyF.getValue()).intValue() != w62Var.b.d(i4)) {
            return (yt1) lazyF2.getValue();
        }
        int i6 = yt1Var.b;
        long jI = w62Var.i(i6);
        if (i4 != -1) {
            if (i3 != i4) {
                zw zwVar2 = zw.f;
                if (i2 < i) {
                    zwVar = zw.g;
                } else {
                    zwVar = i2 > i ? zwVar2 : zw.h;
                }
                if (!((zwVar == zwVar2) ^ z)) {
                }
            }
            return ce0Var.a(i3);
        }
        int i7 = d72.c;
        return (i6 == ((int) (jI >> 32)) || i6 == ((int) (4294967295L & jI))) ? (yt1) lazyF2.getValue() : ce0Var.a(i3);
    }

    @Override // defpackage.sf2
    public void b() {
    }

    @Override // defpackage.sf2
    public void c() {
    }
}
