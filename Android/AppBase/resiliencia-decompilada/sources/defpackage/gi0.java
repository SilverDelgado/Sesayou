package defpackage;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.net.URI;
import java.util.Map;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class gi0 {
    public final dn1 a;
    public final i81 b;
    public final jv c;

    public gi0(dn1 dn1Var, i81 i81Var, jv jvVar) {
        this.a = dn1Var;
        this.b = i81Var;
        this.c = jvVar;
    }

    /* JADX WARN: Code duplicated, block: B:386:0x08e1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:387:0x08e3  */
    /* JADX WARN: Code duplicated, block: B:589:0x08fa A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:596:0x08e5 A[SYNTHETIC] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static gi0 b(mg mgVar, Method method) {
        Type genericReturnType;
        boolean z;
        boolean z2;
        boolean z3;
        t61 t61Var;
        int i;
        int i2;
        t61[] t61VarArr;
        int i3;
        int i4;
        t61 ed1Var;
        t61 ad1Var;
        vc1 vc1Var;
        vc1 vc1Var2;
        cn1 cn1Var = new cn1(mgVar, method);
        Annotation[] annotationArr = cn1Var.c;
        int length = annotationArr.length;
        int i5 = 0;
        int i6 = 0;
        while (true) {
            String str = "HEAD";
            boolean z4 = true;
            t61 t61Var2 = null;
            if (i6 >= length) {
                if (cn1Var.n == null) {
                    throw vy0.I(method, null, "HTTP method annotation is required (e.g., @GET, @POST, etc.).", new Object[0]);
                }
                if (!cn1Var.o) {
                    if (cn1Var.q) {
                        throw vy0.I(method, null, "Multipart can only be specified on HTTP methods with request body (e.g., @POST).", new Object[0]);
                    }
                    if (cn1Var.p) {
                        throw vy0.I(method, null, "FormUrlEncoded can only be specified on HTTP methods with request body (e.g., @POST).", new Object[0]);
                    }
                }
                Annotation[][] annotationArr2 = cn1Var.d;
                int length2 = annotationArr2.length;
                cn1Var.v = new t61[length2];
                int i7 = length2 - 1;
                int i8 = 0;
                while (i8 < length2) {
                    t61[] t61VarArr2 = cn1Var.v;
                    Type type = cn1Var.e[i8];
                    Annotation[] annotationArr3 = annotationArr2[i8];
                    int i9 = i8 == i7 ? 1 : i5;
                    if (annotationArr3 != null) {
                        int length3 = annotationArr3.length;
                        t61Var = t61Var2;
                        int i10 = i5;
                        while (i10 < length3) {
                            Annotation annotation = annotationArr3[i10];
                            Annotation[][] annotationArr4 = annotationArr2;
                            int i11 = length2;
                            if (annotation instanceof zc2) {
                                cn1Var.c(i8, type);
                                if (cn1Var.m) {
                                    throw vy0.K(method, i8, "Multiple @Url method annotations found.", new Object[0]);
                                }
                                if (cn1Var.i) {
                                    throw vy0.K(method, i8, "@Path parameters may not be used with @Url.", new Object[0]);
                                }
                                if (cn1Var.j) {
                                    throw vy0.K(method, i8, "A @Url parameter must not come after a @Query.", new Object[0]);
                                }
                                if (cn1Var.k) {
                                    throw vy0.K(method, i8, "A @Url parameter must not come after a @QueryName.", new Object[0]);
                                }
                                if (cn1Var.l) {
                                    throw vy0.K(method, i8, "A @Url parameter must not come after a @QueryMap.", new Object[0]);
                                }
                                if (cn1Var.r != null) {
                                    throw vy0.K(method, i8, "@Url cannot be used with @%s URL", cn1Var.n);
                                }
                                cn1Var.m = true;
                                if (type != ii0.class && type != String.class && type != URI.class && (!(type instanceof Class) || !"android.net.Uri".equals(((Class) type).getName()))) {
                                    throw vy0.K(method, i8, "@Url must be okhttp3.HttpUrl, String, java.net.URI, or android.net.Uri type.", new Object[0]);
                                }
                                ed1Var = new zc1(method, i8, (byte) 1);
                                i = i7;
                            } else {
                                i = i7;
                                boolean z5 = annotation instanceof vd1;
                                mg mgVar2 = cn1Var.a;
                                if (z5) {
                                    cn1Var.c(i8, type);
                                    if (cn1Var.j) {
                                        throw vy0.K(method, i8, "A @Path parameter must not come after a @Query.", new Object[0]);
                                    }
                                    if (cn1Var.k) {
                                        throw vy0.K(method, i8, "A @Path parameter must not come after a @QueryName.", new Object[0]);
                                    }
                                    if (cn1Var.l) {
                                        throw vy0.K(method, i8, "A @Path parameter must not come after a @QueryMap.", new Object[0]);
                                    }
                                    if (cn1Var.m) {
                                        throw vy0.K(method, i8, "@Path parameters may not be used with @Url.", new Object[0]);
                                    }
                                    if (cn1Var.r == null) {
                                        throw vy0.K(method, i8, "@Path can only be used with relative url on @%s", cn1Var.n);
                                    }
                                    cn1Var.i = true;
                                    vd1 vd1Var = (vd1) annotation;
                                    String strValue = vd1Var.value();
                                    if (!cn1.y.matcher(strValue).matches()) {
                                        throw vy0.K(method, i8, "@Path parameter name must match %s. Found: %s", cn1.x.pattern(), strValue);
                                    }
                                    if (!cn1Var.u.contains(strValue)) {
                                        throw vy0.K(method, i8, "URL \"%s\" does not contain \"{%s}\".", cn1Var.r, strValue);
                                    }
                                    mgVar2.w(type, annotationArr3);
                                    ed1Var = new bd1(cn1Var.b, i8, strValue, vd1Var.encoded());
                                } else {
                                    i2 = i10;
                                    t61VarArr = t61VarArr2;
                                    if (annotation instanceof fk1) {
                                        cn1Var.c(i8, type);
                                        fk1 fk1Var = (fk1) annotation;
                                        String strValue2 = fk1Var.value();
                                        boolean zEncoded = fk1Var.encoded();
                                        i3 = i9;
                                        Class clsZ = vy0.z(type);
                                        i4 = length3;
                                        cn1Var.j = true;
                                        if (!Iterable.class.isAssignableFrom(clsZ)) {
                                            if (clsZ.isArray()) {
                                                mgVar2.w(cn1.a(clsZ.getComponentType()), annotationArr3);
                                                vc1Var2 = new vc1(new xc1(strValue2, zEncoded, (byte) 2), (byte) 1);
                                            } else {
                                                mgVar2.w(type, annotationArr3);
                                                ed1Var = new xc1(strValue2, zEncoded, (byte) 2);
                                            }
                                            str = str;
                                        } else {
                                            if (!(type instanceof ParameterizedType)) {
                                                throw vy0.K(method, i8, clsZ.getSimpleName() + " must include generic type (e.g., " + clsZ.getSimpleName() + "<String>)", new Object[0]);
                                            }
                                            mgVar2.w(vy0.y(0, (ParameterizedType) type), annotationArr3);
                                            vc1Var2 = new vc1(new xc1(strValue2, zEncoded, (byte) 2), (byte) 0);
                                        }
                                        ed1Var = vc1Var2;
                                        str = str;
                                    } else {
                                        i3 = i9;
                                        i4 = length3;
                                        if (annotation instanceof hk1) {
                                            cn1Var.c(i8, type);
                                            boolean zEncoded2 = ((hk1) annotation).encoded();
                                            Class clsZ2 = vy0.z(type);
                                            cn1Var.k = true;
                                            if (Iterable.class.isAssignableFrom(clsZ2)) {
                                                if (!(type instanceof ParameterizedType)) {
                                                    throw vy0.K(method, i8, clsZ2.getSimpleName() + " must include generic type (e.g., " + clsZ2.getSimpleName() + "<String>)", new Object[0]);
                                                }
                                                mgVar2.w(vy0.y(0, (ParameterizedType) type), annotationArr3);
                                                vc1Var2 = new vc1(new cd1(zEncoded2), (byte) 0);
                                            } else if (clsZ2.isArray()) {
                                                mgVar2.w(cn1.a(clsZ2.getComponentType()), annotationArr3);
                                                vc1Var2 = new vc1(new cd1(zEncoded2), (byte) 1);
                                            } else {
                                                mgVar2.w(type, annotationArr3);
                                                ed1Var = new cd1(zEncoded2);
                                            }
                                            ed1Var = vc1Var2;
                                        } else if (annotation instanceof gk1) {
                                            cn1Var.c(i8, type);
                                            Class clsZ3 = vy0.z(type);
                                            cn1Var.l = true;
                                            if (!Map.class.isAssignableFrom(clsZ3)) {
                                                throw vy0.K(method, i8, "@QueryMap parameter type must be Map.", new Object[0]);
                                            }
                                            Type typeB = vy0.B(type, clsZ3);
                                            if (!(typeB instanceof ParameterizedType)) {
                                                throw vy0.K(method, i8, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                                            }
                                            ParameterizedType parameterizedType = (ParameterizedType) typeB;
                                            Type typeY = vy0.y(0, parameterizedType);
                                            if (String.class != typeY) {
                                                throw vy0.K(method, i8, "@QueryMap keys must be of type String: " + typeY, new Object[0]);
                                            }
                                            mgVar2.w(vy0.y(1, parameterizedType), annotationArr3);
                                            ed1Var = new yc1(method, i8, ((gk1) annotation).encoded(), (byte) 2);
                                        } else {
                                            str = str;
                                            if (annotation instanceof cg0) {
                                                cn1Var.c(i8, type);
                                                cg0 cg0Var = (cg0) annotation;
                                                String strValue3 = cg0Var.value();
                                                Class clsZ4 = vy0.z(type);
                                                if (Iterable.class.isAssignableFrom(clsZ4)) {
                                                    if (!(type instanceof ParameterizedType)) {
                                                        throw vy0.K(method, i8, clsZ4.getSimpleName() + " must include generic type (e.g., " + clsZ4.getSimpleName() + "<String>)", new Object[0]);
                                                    }
                                                    mgVar2.w(vy0.y(0, (ParameterizedType) type), annotationArr3);
                                                    ad1Var = new vc1(new xc1(strValue3, cg0Var.allowUnsafeNonAsciiValues(), (byte) 1), (byte) 0);
                                                } else if (clsZ4.isArray()) {
                                                    mgVar2.w(cn1.a(clsZ4.getComponentType()), annotationArr3);
                                                    ad1Var = new vc1(new xc1(strValue3, cg0Var.allowUnsafeNonAsciiValues(), (byte) 1), (byte) 1);
                                                } else {
                                                    mgVar2.w(type, annotationArr3);
                                                    ed1Var = new xc1(strValue3, cg0Var.allowUnsafeNonAsciiValues(), (byte) 1);
                                                }
                                                ed1Var = ad1Var;
                                            } else if (annotation instanceof eg0) {
                                                if (type == gg0.class) {
                                                    ed1Var = new zc1(method, i8, (byte) 0);
                                                } else {
                                                    cn1Var.c(i8, type);
                                                    Class clsZ5 = vy0.z(type);
                                                    if (!Map.class.isAssignableFrom(clsZ5)) {
                                                        throw vy0.K(method, i8, "@HeaderMap parameter type must be Map or Headers.", new Object[0]);
                                                    }
                                                    Type typeB2 = vy0.B(type, clsZ5);
                                                    if (!(typeB2 instanceof ParameterizedType)) {
                                                        throw vy0.K(method, i8, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                                                    }
                                                    ParameterizedType parameterizedType2 = (ParameterizedType) typeB2;
                                                    Type typeY2 = vy0.y(0, parameterizedType2);
                                                    if (String.class != typeY2) {
                                                        throw vy0.K(method, i8, "@HeaderMap keys must be of type String: " + typeY2, new Object[0]);
                                                    }
                                                    mgVar2.w(vy0.y(1, parameterizedType2), annotationArr3);
                                                    ed1Var = new yc1(method, i8, ((eg0) annotation).allowUnsafeNonAsciiValues(), (byte) 1);
                                                }
                                            } else if (annotation instanceof l70) {
                                                cn1Var.c(i8, type);
                                                if (!cn1Var.p) {
                                                    throw vy0.K(method, i8, "@Field parameters can only be used with form encoding.", new Object[0]);
                                                }
                                                l70 l70Var = (l70) annotation;
                                                String strValue4 = l70Var.value();
                                                boolean zEncoded3 = l70Var.encoded();
                                                cn1Var.f = true;
                                                Class clsZ6 = vy0.z(type);
                                                if (Iterable.class.isAssignableFrom(clsZ6)) {
                                                    if (!(type instanceof ParameterizedType)) {
                                                        throw vy0.K(method, i8, clsZ6.getSimpleName() + " must include generic type (e.g., " + clsZ6.getSimpleName() + "<String>)", new Object[0]);
                                                    }
                                                    mgVar2.w(vy0.y(0, (ParameterizedType) type), annotationArr3);
                                                    ad1Var = new vc1(new xc1(strValue4, zEncoded3, (byte) 0), (byte) 0);
                                                } else if (clsZ6.isArray()) {
                                                    mgVar2.w(cn1.a(clsZ6.getComponentType()), annotationArr3);
                                                    ad1Var = new vc1(new xc1(strValue4, zEncoded3, (byte) 0), (byte) 1);
                                                } else {
                                                    mgVar2.w(type, annotationArr3);
                                                    ed1Var = new xc1(strValue4, zEncoded3, (byte) 0);
                                                }
                                                ed1Var = ad1Var;
                                            } else if (annotation instanceof m70) {
                                                cn1Var.c(i8, type);
                                                if (!cn1Var.p) {
                                                    throw vy0.K(method, i8, "@FieldMap parameters can only be used with form encoding.", new Object[0]);
                                                }
                                                Class clsZ7 = vy0.z(type);
                                                if (!Map.class.isAssignableFrom(clsZ7)) {
                                                    throw vy0.K(method, i8, "@FieldMap parameter type must be Map.", new Object[0]);
                                                }
                                                Type typeB3 = vy0.B(type, clsZ7);
                                                if (!(typeB3 instanceof ParameterizedType)) {
                                                    throw vy0.K(method, i8, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                                                }
                                                ParameterizedType parameterizedType3 = (ParameterizedType) typeB3;
                                                byte b = 0;
                                                Type typeY3 = vy0.y(0, parameterizedType3);
                                                if (String.class != typeY3) {
                                                    throw vy0.K(method, i8, "@FieldMap keys must be of type String: " + typeY3, new Object[0]);
                                                }
                                                mgVar2.w(vy0.y(1, parameterizedType3), annotationArr3);
                                                cn1Var.f = true;
                                                ed1Var = new yc1(method, i8, ((m70) annotation).encoded(), b);
                                            } else if (annotation instanceof ld1) {
                                                cn1Var.c(i8, type);
                                                if (!cn1Var.q) {
                                                    throw vy0.K(method, i8, "@Part parameters can only be used with multipart encoding.", new Object[0]);
                                                }
                                                ld1 ld1Var = (ld1) annotation;
                                                cn1Var.g = true;
                                                String strValue5 = ld1Var.value();
                                                Class clsZ8 = vy0.z(type);
                                                if (strValue5.isEmpty()) {
                                                    boolean zIsAssignableFrom = Iterable.class.isAssignableFrom(clsZ8);
                                                    dd1 dd1Var = dd1.b;
                                                    if (zIsAssignableFrom) {
                                                        if (!(type instanceof ParameterizedType)) {
                                                            throw vy0.K(method, i8, clsZ8.getSimpleName() + " must include generic type (e.g., " + clsZ8.getSimpleName() + "<String>)", new Object[0]);
                                                        }
                                                        if (!y11.class.isAssignableFrom(vy0.z(vy0.y(0, (ParameterizedType) type)))) {
                                                            throw vy0.K(method, i8, "@Part annotation must supply a name or use MultipartBody.Part parameter type.", new Object[0]);
                                                        }
                                                        ed1Var = new vc1(dd1Var, (byte) 0);
                                                    } else if (clsZ8.isArray()) {
                                                        if (!y11.class.isAssignableFrom(clsZ8.getComponentType())) {
                                                            throw vy0.K(method, i8, "@Part annotation must supply a name or use MultipartBody.Part parameter type.", new Object[0]);
                                                        }
                                                        ed1Var = new vc1(dd1Var, (byte) 1);
                                                    } else {
                                                        if (!y11.class.isAssignableFrom(clsZ8)) {
                                                            throw vy0.K(method, i8, "@Part annotation must supply a name or use MultipartBody.Part parameter type.", new Object[0]);
                                                        }
                                                        ed1Var = dd1Var;
                                                    }
                                                } else {
                                                    gg0 gg0VarC = np0.C("Content-Disposition", hz1.m("form-data; name=\"", strValue5, "\""), "Content-Transfer-Encoding", ld1Var.encoding());
                                                    if (Iterable.class.isAssignableFrom(clsZ8)) {
                                                        if (!(type instanceof ParameterizedType)) {
                                                            throw vy0.K(method, i8, clsZ8.getSimpleName() + " must include generic type (e.g., " + clsZ8.getSimpleName() + "<String>)", new Object[0]);
                                                        }
                                                        Type typeY4 = vy0.y(0, (ParameterizedType) type);
                                                        if (y11.class.isAssignableFrom(vy0.z(typeY4))) {
                                                            throw vy0.K(method, i8, "@Part parameters using the MultipartBody.Part must not include a part name in the annotation.", new Object[0]);
                                                        }
                                                        vc1Var = new vc1(new ad1(method, i8, gg0VarC, mgVar2.t(typeY4, annotationArr3, annotationArr)), (byte) 0);
                                                    } else if (clsZ8.isArray()) {
                                                        Class clsA = cn1.a(clsZ8.getComponentType());
                                                        if (y11.class.isAssignableFrom(clsA)) {
                                                            throw vy0.K(method, i8, "@Part parameters using the MultipartBody.Part must not include a part name in the annotation.", new Object[0]);
                                                        }
                                                        vc1Var = new vc1(new ad1(method, i8, gg0VarC, mgVar2.t(clsA, annotationArr3, annotationArr)), (byte) 1);
                                                    } else {
                                                        if (y11.class.isAssignableFrom(clsZ8)) {
                                                            throw vy0.K(method, i8, "@Part parameters using the MultipartBody.Part must not include a part name in the annotation.", new Object[0]);
                                                        }
                                                        ad1Var = new ad1(method, i8, gg0VarC, mgVar2.t(type, annotationArr3, annotationArr));
                                                        ed1Var = ad1Var;
                                                    }
                                                    ed1Var = vc1Var;
                                                }
                                            } else if (annotation instanceof md1) {
                                                cn1Var.c(i8, type);
                                                if (!cn1Var.q) {
                                                    throw vy0.K(method, i8, "@PartMap parameters can only be used with multipart encoding.", new Object[0]);
                                                }
                                                cn1Var.g = true;
                                                Class clsZ9 = vy0.z(type);
                                                if (!Map.class.isAssignableFrom(clsZ9)) {
                                                    throw vy0.K(method, i8, "@PartMap parameter type must be Map.", new Object[0]);
                                                }
                                                Type typeB4 = vy0.B(type, clsZ9);
                                                if (!(typeB4 instanceof ParameterizedType)) {
                                                    throw vy0.K(method, i8, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                                                }
                                                ParameterizedType parameterizedType4 = (ParameterizedType) typeB4;
                                                Type typeY5 = vy0.y(0, parameterizedType4);
                                                if (String.class != typeY5) {
                                                    throw vy0.K(method, i8, "@PartMap keys must be of type String: " + typeY5, new Object[0]);
                                                }
                                                Type typeY6 = vy0.y(1, parameterizedType4);
                                                if (y11.class.isAssignableFrom(vy0.z(typeY6))) {
                                                    throw vy0.K(method, i8, "@PartMap values cannot be MultipartBody.Part. Use @Part List<Part> or a different value type instead.", new Object[0]);
                                                }
                                                ed1Var = new ad1(method, i8, mgVar2.t(typeY6, annotationArr3, annotationArr), ((md1) annotation).encoding());
                                            } else if (annotation instanceof ni) {
                                                cn1Var.c(i8, type);
                                                if (cn1Var.p || cn1Var.q) {
                                                    throw vy0.K(method, i8, "@Body parameters cannot be used with form or multi-part encoding.", new Object[0]);
                                                }
                                                if (cn1Var.h) {
                                                    throw vy0.K(method, i8, "Multiple @Body method annotations found.", new Object[0]);
                                                }
                                                try {
                                                    jv jvVarT = mgVar2.t(type, annotationArr3, annotationArr);
                                                    cn1Var.h = true;
                                                    ed1Var = new wc1(method, i8, jvVarT);
                                                } catch (RuntimeException e) {
                                                    throw vy0.L(method, e, i8, "Unable to create @Body converter for %s", type);
                                                }
                                            } else if (annotation instanceof c32) {
                                                cn1Var.c(i8, type);
                                                Class clsZ10 = vy0.z(type);
                                                for (int i12 = i8 - 1; i12 >= 0; i12--) {
                                                    t61 t61Var3 = cn1Var.v[i12];
                                                    if ((t61Var3 instanceof ed1) && ((ed1) t61Var3).b.equals(clsZ10)) {
                                                        throw vy0.K(method, i8, "@Tag type " + clsZ10.getName() + " is duplicate of " + tf1.b.p(method, i12) + " and would always overwrite its value.", new Object[0]);
                                                    }
                                                }
                                                ed1Var = new ed1(clsZ10);
                                            } else {
                                                ed1Var = null;
                                            }
                                        }
                                        str = str;
                                    }
                                }
                                if (ed1Var != null) {
                                    if (t61Var == null) {
                                        throw vy0.K(method, i8, "Multiple Retrofit annotations found, only one allowed.", new Object[0]);
                                    }
                                    t61Var = ed1Var;
                                }
                                i10 = i2 + 1;
                                annotationArr2 = annotationArr4;
                                i7 = i;
                                length2 = i11;
                                i9 = i3;
                                str = str;
                                t61VarArr2 = t61VarArr;
                                length3 = i4;
                            }
                            i2 = i10;
                            t61VarArr = t61VarArr2;
                            i3 = i9;
                            i4 = length3;
                            if (ed1Var != null) {
                                if (t61Var == null) {
                                    throw vy0.K(method, i8, "Multiple Retrofit annotations found, only one allowed.", new Object[0]);
                                }
                                t61Var = ed1Var;
                            }
                            i10 = i2 + 1;
                            annotationArr2 = annotationArr4;
                            i7 = i;
                            length2 = i11;
                            i9 = i3;
                            str = str;
                            t61VarArr2 = t61VarArr;
                            length3 = i4;
                        }
                    } else {
                        t61Var = null;
                    }
                    Annotation[][] annotationArr5 = annotationArr2;
                    int i13 = length2;
                    String str2 = str;
                    int i14 = i7;
                    t61[] t61VarArr3 = t61VarArr2;
                    int i15 = i9;
                    if (t61Var == null) {
                        if (i15 != 0) {
                            try {
                                if (vy0.z(type) == gv.class) {
                                    cn1Var.w = true;
                                    t61Var = null;
                                }
                            } catch (NoClassDefFoundError unused) {
                            }
                        }
                        throw vy0.K(method, i8, "No Retrofit annotation found.", new Object[0]);
                    }
                    t61VarArr3[i8] = t61Var;
                    i8++;
                    annotationArr2 = annotationArr5;
                    i7 = i14;
                    length2 = i13;
                    str = str2;
                    i5 = 0;
                    t61Var2 = null;
                }
                String str3 = str;
                if (cn1Var.r == null && !cn1Var.m) {
                    throw vy0.I(method, null, "Missing either @%s URL or @Url parameter.", cn1Var.n);
                }
                boolean z6 = cn1Var.p;
                if (!z6 && !cn1Var.q && !cn1Var.o && cn1Var.h) {
                    throw vy0.I(method, null, "Non-body HTTP method cannot contain @Body.", new Object[0]);
                }
                if (z6 && !cn1Var.f) {
                    throw vy0.I(method, null, "Form-encoded method must contain at least one @Field.", new Object[0]);
                }
                if (cn1Var.q && !cn1Var.g) {
                    throw vy0.I(method, null, "Multipart method must contain at least one @Part.", new Object[0]);
                }
                dn1 dn1Var = new dn1(cn1Var);
                Type genericReturnType2 = method.getGenericReturnType();
                if (vy0.C(genericReturnType2)) {
                    throw vy0.I(method, null, "Method return type must not include a type variable or wildcard: %s", genericReturnType2);
                }
                if (genericReturnType2 == Void.TYPE) {
                    throw vy0.I(method, null, "Service methods cannot return void.", new Object[0]);
                }
                Annotation[] annotations = method.getAnnotations();
                boolean z7 = dn1Var.k;
                if (z7) {
                    Type[] genericParameterTypes = method.getGenericParameterTypes();
                    Type typeY7 = ((ParameterizedType) genericParameterTypes[genericParameterTypes.length - 1]).getActualTypeArguments()[0];
                    if (typeY7 instanceof WildcardType) {
                        typeY7 = ((WildcardType) typeY7).getLowerBounds()[0];
                    }
                    if (vy0.z(typeY7) == mn1.class && (typeY7 instanceof ParameterizedType)) {
                        typeY7 = vy0.y(0, (ParameterizedType) typeY7);
                        z2 = true;
                        z3 = false;
                    } else {
                        if (vy0.z(typeY7) == ml.class) {
                            throw vy0.I(method, null, "Suspend functions should not return Call, as they already execute asynchronously.\nChange its return type to %s", vy0.y(0, (ParameterizedType) typeY7));
                        }
                        z3 = vy0.u && typeY7 == nc2.class;
                        z2 = false;
                    }
                    genericReturnType = new ed2(null, ml.class, typeY7);
                    if (!vy0.G(annotations, mx1.class)) {
                        Annotation[] annotationArr6 = new Annotation[annotations.length + 1];
                        annotationArr6[0] = nx1.a;
                        System.arraycopy(annotations, 0, annotationArr6, 1, annotations.length);
                        annotations = annotationArr6;
                    }
                    z = z3;
                } else {
                    genericReturnType = method.getGenericReturnType();
                    z = false;
                    z2 = false;
                }
                try {
                    ol olVarG = mgVar.g(genericReturnType, annotations);
                    Type typeH = olVarG.h();
                    if (typeH == nn1.class) {
                        throw vy0.I(method, null, "'" + vy0.z(typeH).getName() + "' is not a valid response body type. Did you mean ResponseBody?", new Object[0]);
                    }
                    if (typeH == mn1.class) {
                        throw vy0.I(method, null, "Response must include generic type (e.g., Response<String>)", new Object[0]);
                    }
                    if (dn1Var.c.equals(str3) && !Void.class.equals(typeH) && (!vy0.u || typeH != nc2.class)) {
                        throw vy0.I(method, null, "HEAD method must use Void or Unit as response type.", new Object[0]);
                    }
                    try {
                        jv jvVarU = mgVar.u(typeH, method.getAnnotations());
                        i81 i81Var = (i81) mgVar.b;
                        if (z7) {
                            return z2 ? new ei0(dn1Var, i81Var, jvVarU, olVarG, (byte) 1) : new fi0(dn1Var, i81Var, jvVarU, olVarG, z);
                        }
                        return new ei0(dn1Var, i81Var, jvVarU, olVarG, (byte) 0);
                    } catch (RuntimeException e2) {
                        throw vy0.I(method, e2, "Unable to create converter for %s", typeH);
                    }
                } catch (RuntimeException e3) {
                    throw vy0.I(method, e3, "Unable to create call adapter for %s", genericReturnType);
                }
            }
            Annotation annotation2 = annotationArr[i6];
            if (annotation2 instanceof ox) {
                cn1Var.b("DELETE", ((ox) annotation2).value(), false);
            } else if (annotation2 instanceof ae0) {
                cn1Var.b("GET", ((ae0) annotation2).value(), false);
            } else if (annotation2 instanceof pf0) {
                cn1Var.b("HEAD", ((pf0) annotation2).value(), false);
            } else if (annotation2 instanceof tb1) {
                cn1Var.b("PATCH", ((tb1) annotation2).value(), true);
            } else if (annotation2 instanceof ub1) {
                cn1Var.b("POST", ((ub1) annotation2).value(), true);
            } else if (annotation2 instanceof vb1) {
                cn1Var.b("PUT", ((vb1) annotation2).value(), true);
            } else if (annotation2 instanceof k71) {
                cn1Var.b("OPTIONS", ((k71) annotation2).value(), false);
            } else if (annotation2 instanceof qf0) {
                qf0 qf0Var = (qf0) annotation2;
                cn1Var.b(qf0Var.method(), qf0Var.path(), qf0Var.hasBody());
            } else if (annotation2 instanceof fg0) {
                fg0 fg0Var = (fg0) annotation2;
                String[] strArrValue = fg0Var.value();
                if (strArrValue.length == 0) {
                    throw vy0.I(method, null, "@Headers annotation is empty.", new Object[0]);
                }
                boolean zAllowUnsafeNonAsciiValues = fg0Var.allowUnsafeNonAsciiValues();
                p1 p1Var = new p1((byte) 18);
                int length4 = strArrValue.length;
                int i16 = 0;
                while (i16 < length4) {
                    String str4 = strArrValue[i16];
                    int iIndexOf = str4.indexOf(58);
                    boolean z8 = z4;
                    if (iIndexOf == -1 || iIndexOf == 0 || iIndexOf == str4.length() - 1) {
                        throw vy0.I(method, null, "@Headers value must be in the form \"Name: Value\". Found: \"%s\"", str4);
                    }
                    String strSubstring = str4.substring(0, iIndexOf);
                    String strTrim = str4.substring(iIndexOf + 1).trim();
                    if ("Content-Type".equalsIgnoreCase(strSubstring)) {
                        try {
                            Pattern pattern = iz0.d;
                            cn1Var.t = qk.B(strTrim);
                        } catch (IllegalArgumentException e4) {
                            throw vy0.I(method, e4, "Malformed content type: %s", strTrim);
                        }
                    } else if (zAllowUnsafeNonAsciiValues) {
                        p1Var.k(strSubstring, strTrim);
                    } else {
                        p1Var.f(strSubstring, strTrim);
                    }
                    i16++;
                    z4 = z8;
                }
                cn1Var.s = p1Var.m();
            } else if (annotation2 instanceof x11) {
                if (cn1Var.p) {
                    throw vy0.I(method, null, "Only one encoding annotation is allowed.", new Object[0]);
                }
                cn1Var.q = true;
            } else if (!(annotation2 instanceof gb0)) {
                continue;
            } else {
                if (cn1Var.q) {
                    throw vy0.I(method, null, "Only one encoding annotation is allowed.", new Object[0]);
                }
                cn1Var.p = true;
            }
            i6++;
        }
    }

    public abstract Object a(g81 g81Var, Object[] objArr);
}
