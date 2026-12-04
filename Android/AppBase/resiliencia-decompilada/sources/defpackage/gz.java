package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.util.Xml;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class gz {
    public static final hi1 a = new hi1(true, gt1.f, true, 0);

    public static final void a(ch chVar, a42 a42Var, he0 he0Var, int i) {
        he0 he0Var2;
        Context context;
        he0Var.X(1904307118);
        byte b = 4;
        int i2 = (he0Var.f(chVar) ? 4 : 2) | i | (he0Var.h(a42Var) ? 32 : 16);
        if (he0Var.O(i2 & 1, (i2 & 19) != 18)) {
            if (Build.VERSION.SDK_INT >= 28) {
                he0Var.W(-1009482584);
                context = (Context) he0Var.j(r5.b);
                he0Var.p(false);
            } else {
                he0Var.W(-1009433480);
                he0Var.p(false);
                context = null;
            }
            boolean zH = he0Var.h(a42Var) | ((i2 & 14) == 4) | he0Var.h(context);
            Object objL = he0Var.L();
            if (zH || objL == fs.a) {
                objL = new ia(a42Var, context, chVar, b);
                he0Var.g0(objL);
            }
            he0Var2 = he0Var;
            dv.b(null, null, (kd0) objL, he0Var2, 0, 3);
        } else {
            he0Var2 = he0Var;
            he0Var2.R();
        }
        el1 el1VarR = he0Var2.r();
        if (el1VarR != null) {
            el1VarR.d = new jm(b, i, chVar, a42Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0220  */
    /* JADX WARN: Code duplicated, block: B:103:0x0229  */
    /* JADX WARN: Code duplicated, block: B:113:0x024e  */
    /* JADX WARN: Code duplicated, block: B:192:0x047e  */
    /* JADX WARN: Code duplicated, block: B:211:0x04f8  */
    /* JADX WARN: Code duplicated, block: B:212:0x04fd  */
    /* JADX WARN: Code duplicated, block: B:217:0x0519 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:218:0x051b  */
    /* JADX WARN: Code duplicated, block: B:219:0x0523  */
    /* JADX WARN: Code duplicated, block: B:225:0x053c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:226:0x053e  */
    /* JADX WARN: Code duplicated, block: B:227:0x0546  */
    /* JADX WARN: Code duplicated, block: B:230:0x0556  */
    /* JADX WARN: Code duplicated, block: B:231:0x0559  */
    public static final void b(final int i, long j, he0 he0Var, final int i2) throws XmlPullParserException, IOException {
        TypedValue typedValue;
        int i3;
        int i4;
        Object obj;
        Object d7Var;
        fc1 hiVar;
        Object iiVar;
        TypedArray typedArray;
        boolean z;
        long jB;
        int i5;
        int i6;
        int i7;
        TypedArray typedArrayObtainStyledAttributes;
        int i8;
        TypedArray typedArrayObtainStyledAttributes2;
        int i9;
        int i10;
        char c;
        int i11;
        Shader shader;
        int i12;
        ak xy1Var;
        Shader shader2;
        int i13;
        ak xy1Var2;
        int i14;
        ColorStateList colorStateListA;
        final long j2 = j;
        he0Var.X(-1240244237);
        int i15 = (i2 & 6) == 0 ? i2 | (he0Var.d(i) ? 4 : 2) : i2;
        if ((i2 & 48) == 0) {
            i15 |= he0Var.e(j2) ? 32 : 16;
        }
        int i16 = i15;
        if (he0Var.O(i16 & 1, (i16 & 19) != 18)) {
            ak1 ak1Var = r5.b;
            Context context = (Context) he0Var.j(ak1Var);
            boolean zF = he0Var.f(context) | ((i16 & 14) == 4);
            Object objL = he0Var.L();
            if (zF || objL == fs.a) {
                objL = Integer.valueOf(context.obtainStyledAttributes(new int[]{i}).getResourceId(0, -1));
                he0Var.g0(objL);
            }
            int iIntValue = ((Number) objL).intValue();
            if (iIntValue == -1) {
                el1 el1VarR = he0Var.r();
                if (el1VarR != null) {
                    final byte b = 1;
                    el1VarR.d = new od0() { // from class: ez
                        @Override // defpackage.od0
                        public final Object g(Object obj2, Object obj3) throws XmlPullParserException, IOException {
                            byte b2 = b;
                            nc2 nc2Var = nc2.a;
                            int i17 = i2;
                            long j3 = j2;
                            int i18 = i;
                            he0 he0Var2 = (he0) obj2;
                            ((Integer) obj3).getClass();
                            switch (b2) {
                                case 0:
                                    gz.b(i18, j3, he0Var2, ib1.v(i17 | 1));
                                    break;
                                default:
                                    gz.b(i18, j3, he0Var2, ib1.v(i17 | 1));
                                    break;
                            }
                            return nc2Var;
                        }
                    };
                    return;
                }
                return;
            }
            Context context2 = (Context) he0Var.j(ak1Var);
            Resources resources = (Resources) he0Var.j(r5.c);
            hn1 hn1Var = (hn1) he0Var.j(r5.e);
            synchronized (hn1Var) {
                typedValue = (TypedValue) hn1Var.a.b(iIntValue);
                if (typedValue == null) {
                    typedValue = new TypedValue();
                    resources.getValue(iIntValue, typedValue, true);
                    d21 d21Var = hn1Var.a;
                    int iD = d21Var.d(iIntValue);
                    i3 = 32;
                    Object[] objArr = d21Var.c;
                    Object obj2 = objArr[iD];
                    d21Var.b[iD] = iIntValue;
                    objArr[iD] = typedValue;
                } else {
                    i3 = 32;
                }
            }
            CharSequence charSequence = typedValue.string;
            if (charSequence == null || !p02.K(charSequence, ".xml")) {
                i4 = i16;
                he0Var.W(-1771643000);
                boolean zF2 = he0Var.f(context2.getTheme()) | he0Var.f(charSequence) | he0Var.d(iIntValue);
                Object objL2 = he0Var.L();
                if (zF2 || objL2 == fs.a) {
                    obj = null;
                    try {
                        Drawable drawable = resources.getDrawable(iIntValue, null);
                        drawable.getClass();
                        d7Var = new d7(((BitmapDrawable) drawable).getBitmap());
                        he0Var.g0(d7Var);
                    } catch (Exception e) {
                        throw new aq("Error attempting to load resource: " + ((Object) charSequence), e);
                    }
                } else {
                    d7Var = objL2;
                    obj = null;
                }
                hiVar = new hi((d7) d7Var);
                he0Var.p(false);
            } else {
                he0Var.W(-1771798434);
                Resources.Theme theme = context2.getTheme();
                int i17 = typedValue.changingConfigurations;
                ui0 ui0Var = (ui0) he0Var.j(r5.d);
                ti0 ti0Var = new ti0(theme, iIntValue);
                WeakReference weakReference = (WeakReference) ui0Var.a.get(ti0Var);
                si0 si0Var = weakReference != null ? (si0) weakReference.get() : null;
                if (si0Var == null) {
                    XmlResourceParser xml = resources.getXml(iIntValue);
                    int next = xml.next();
                    while (next != 2 && next != 1) {
                        next = xml.next();
                    }
                    if (next != 2) {
                        throw new XmlPullParserException("No start tag found");
                    }
                    if (!sm.d(xml.getName(), "vector")) {
                        dk.i("Only VectorDrawables and rasterized asset types are supported ex. PNG, JPG, WEBP");
                        return;
                    }
                    AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
                    da daVar = new da(xml);
                    int[] iArr = tx.a;
                    TypedArray typedArrayObtainAttributes = theme == null ? resources.obtainAttributes(attributeSetAsAttributeSet, iArr) : theme.obtainStyledAttributes(attributeSetAsAttributeSet, iArr, 0, 0);
                    daVar.c(typedArrayObtainAttributes.getChangingConfigurations());
                    if (xml.getAttributeValue("http://schemas.android.com/apk/res/android", "autoMirrored") != null) {
                        typedArray = typedArrayObtainAttributes;
                        z = typedArray.getBoolean(5, false);
                    } else {
                        typedArray = typedArrayObtainAttributes;
                        z = false;
                    }
                    daVar.c(typedArray.getChangingConfigurations());
                    float fB = daVar.b(typedArray, "viewportWidth", 7, 0.0f);
                    float fB2 = daVar.b(typedArray, "viewportHeight", 8, 0.0f);
                    if (fB <= 0.0f) {
                        throw new XmlPullParserException(typedArray.getPositionDescription() + "<VectorGraphic> tag requires viewportWidth > 0");
                    }
                    if (fB2 <= 0.0f) {
                        throw new XmlPullParserException(typedArray.getPositionDescription() + "<VectorGraphic> tag requires viewportHeight > 0");
                    }
                    float dimension = typedArray.getDimension(3, 0.0f);
                    daVar.c(typedArray.getChangingConfigurations());
                    float dimension2 = typedArray.getDimension(2, 0.0f);
                    daVar.c(typedArray.getChangingConfigurations());
                    if (typedArray.hasValue(1)) {
                        TypedValue typedValue2 = new TypedValue();
                        typedArray.getValue(1, typedValue2);
                        if (typedValue2.type == 2) {
                            jB = vo.g;
                            i4 = i16;
                        } else {
                            if (xml.getAttributeValue("http://schemas.android.com/apk/res/android", "tint") != null) {
                                TypedValue typedValue3 = new TypedValue();
                                typedArray.getValue(1, typedValue3);
                                int i18 = typedValue3.type;
                                if (i18 == 2) {
                                    throw new UnsupportedOperationException("Failed to resolve attribute at index 1: " + typedValue3);
                                }
                                if (i18 < 28 || i18 > 31) {
                                    Resources resources2 = typedArray.getResources();
                                    i4 = i16;
                                    int resourceId = typedArray.getResourceId(1, 0);
                                    ThreadLocal threadLocal = gp.a;
                                    try {
                                        colorStateListA = gp.a(resources2, resources2.getXml(resourceId), theme);
                                    } catch (Exception e2) {
                                        Log.e("CSLCompat", "Failed to inflate ColorStateList.", e2);
                                        colorStateListA = null;
                                    }
                                } else {
                                    colorStateListA = ColorStateList.valueOf(typedValue3.data);
                                    i4 = i16;
                                }
                                daVar.c(typedArray.getChangingConfigurations());
                                if (colorStateListA != null) {
                                    jB = to1.b(colorStateListA.getDefaultColor());
                                } else {
                                    jB = vo.g;
                                }
                            } else {
                                i4 = i16;
                            }
                            colorStateListA = null;
                            daVar.c(typedArray.getChangingConfigurations());
                            if (colorStateListA != null) {
                                jB = to1.b(colorStateListA.getDefaultColor());
                            } else {
                                jB = vo.g;
                            }
                        }
                    } else {
                        i4 = i16;
                        jB = vo.g;
                    }
                    int i19 = typedArray.getInt(6, -1);
                    daVar.c(typedArray.getChangingConfigurations());
                    if (i19 == -1) {
                        i5 = 5;
                    } else if (i19 == 3) {
                        i5 = 3;
                    } else if (i19 == 5) {
                        i5 = 5;
                    } else if (i19 != 9) {
                        switch (i19) {
                            case 14:
                                i5 = 13;
                                break;
                            case ab1.f /* 15 */:
                                i5 = 14;
                                break;
                            case 16:
                                i5 = 12;
                                break;
                            default:
                                i5 = 5;
                                break;
                        }
                    } else {
                        i5 = 9;
                    }
                    float f = dimension / resources.getDisplayMetrics().density;
                    float f2 = dimension2 / resources.getDisplayMetrics().density;
                    typedArray.recycle();
                    ArrayList arrayList = new ArrayList();
                    qi0 qi0Var = new qi0(null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, 1023);
                    arrayList.add(qi0Var);
                    int i20 = 0;
                    while (true) {
                        i6 = i5;
                        if (xml.getEventType() == 1 || (xml.getDepth() < 1 && xml.getEventType() == 3)) {
                        }
                        List listA = t50.f;
                        XmlPullParser xmlPullParser = daVar.a;
                        long j3 = jB;
                        b3 b3Var = daVar.c;
                        int eventType = xmlPullParser.getEventType();
                        int i21 = i17;
                        if (eventType == 2) {
                            String name = xmlPullParser.getName();
                            if (name != null) {
                                int iHashCode = name.hashCode();
                                if (iHashCode != -1649314686) {
                                    if (iHashCode != 3433509) {
                                        if (iHashCode == 98629247 && name.equals("group")) {
                                            int[] iArr2 = tx.b;
                                            TypedArray typedArrayObtainAttributes2 = theme == null ? resources.obtainAttributes(attributeSetAsAttributeSet, iArr2) : theme.obtainStyledAttributes(attributeSetAsAttributeSet, iArr2, 0, 0);
                                            daVar.c(typedArrayObtainAttributes2.getChangingConfigurations());
                                            float fB3 = daVar.b(typedArrayObtainAttributes2, "rotation", 5, 0.0f);
                                            float f3 = typedArrayObtainAttributes2.getFloat(1, 0.0f);
                                            daVar.c(typedArrayObtainAttributes2.getChangingConfigurations());
                                            float f4 = typedArrayObtainAttributes2.getFloat(2, 0.0f);
                                            daVar.c(typedArrayObtainAttributes2.getChangingConfigurations());
                                            float fB4 = daVar.b(typedArrayObtainAttributes2, "scaleX", 3, 1.0f);
                                            float fB5 = daVar.b(typedArrayObtainAttributes2, "scaleY", 4, 1.0f);
                                            float fB6 = daVar.b(typedArrayObtainAttributes2, "translateX", 6, 0.0f);
                                            float fB7 = daVar.b(typedArrayObtainAttributes2, "translateY", 7, 0.0f);
                                            String string = typedArrayObtainAttributes2.getString(0);
                                            daVar.c(typedArrayObtainAttributes2.getChangingConfigurations());
                                            String str = string == null ? "" : string;
                                            typedArrayObtainAttributes2.recycle();
                                            int i22 = rd2.a;
                                            arrayList.add(new qi0(str, fB3, f3, f4, fB4, fB5, fB6, fB7, listA, 512));
                                        }
                                    } else if (name.equals("path")) {
                                        int[] iArr3 = tx.c;
                                        if (theme == null) {
                                            typedArrayObtainStyledAttributes2 = resources.obtainAttributes(attributeSetAsAttributeSet, iArr3);
                                            i8 = 0;
                                        } else {
                                            i8 = 0;
                                            typedArrayObtainStyledAttributes2 = theme.obtainStyledAttributes(attributeSetAsAttributeSet, iArr3, 0, 0);
                                        }
                                        daVar.c(typedArrayObtainStyledAttributes2.getChangingConfigurations());
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "pathData") == null) {
                                            dk.i("No path data available");
                                            return;
                                        }
                                        String string2 = typedArrayObtainStyledAttributes2.getString(i8);
                                        daVar.c(typedArrayObtainStyledAttributes2.getChangingConfigurations());
                                        String str2 = string2 == null ? "" : string2;
                                        String string3 = typedArrayObtainStyledAttributes2.getString(2);
                                        daVar.c(typedArrayObtainStyledAttributes2.getChangingConfigurations());
                                        if (string3 == null) {
                                            int i23 = rd2.a;
                                        } else {
                                            listA = b3.a(b3Var, string3);
                                        }
                                        List list = listA;
                                        m3 m3VarA = daVar.a(typedArrayObtainStyledAttributes2, theme, "fillColor", 1);
                                        float fB8 = daVar.b(typedArrayObtainStyledAttributes2, "fillAlpha", 12, 1.0f);
                                        int i24 = !ab1.l(daVar.a, "strokeLineCap") ? -1 : typedArrayObtainStyledAttributes2.getInt(8, -1);
                                        daVar.c(typedArrayObtainStyledAttributes2.getChangingConfigurations());
                                        if (i24 == 0) {
                                            i9 = 0;
                                        } else if (i24 == 1) {
                                            i9 = 1;
                                        } else if (i24 != 2) {
                                            i9 = 0;
                                        } else {
                                            i9 = 2;
                                        }
                                        int i25 = !ab1.l(daVar.a, "strokeLineJoin") ? -1 : typedArrayObtainStyledAttributes2.getInt(9, -1);
                                        daVar.c(typedArrayObtainStyledAttributes2.getChangingConfigurations());
                                        if (i25 != 0) {
                                            if (i25 == 1) {
                                                i10 = 1;
                                            } else if (i25 == 2) {
                                                i10 = 2;
                                            }
                                            float fB9 = daVar.b(typedArrayObtainStyledAttributes2, "strokeMiterLimit", 10, 4.0f);
                                            m3 m3VarA2 = daVar.a(typedArrayObtainStyledAttributes2, theme, "strokeColor", 3);
                                            float fB10 = daVar.b(typedArrayObtainStyledAttributes2, "strokeAlpha", 11, 1.0f);
                                            float fB11 = daVar.b(typedArrayObtainStyledAttributes2, "strokeWidth", 4, 1.0f);
                                            float fB12 = daVar.b(typedArrayObtainStyledAttributes2, "trimPathEnd", 6, 1.0f);
                                            float fB13 = daVar.b(typedArrayObtainStyledAttributes2, "trimPathOffset", 7, 0.0f);
                                            float fB14 = daVar.b(typedArrayObtainStyledAttributes2, "trimPathStart", 5, 0.0f);
                                            if (ab1.l(daVar.a, "fillType")) {
                                                c = '\r';
                                                i11 = typedArrayObtainStyledAttributes2.getInt(13, 0);
                                            } else {
                                                c = '\r';
                                                i11 = 0;
                                            }
                                            daVar.c(typedArrayObtainStyledAttributes2.getChangingConfigurations());
                                            typedArrayObtainStyledAttributes2.recycle();
                                            shader = (Shader) m3VarA.c;
                                            i12 = m3VarA.b;
                                            if (shader == null && i12 == 0) {
                                                xy1Var = null;
                                            } else if (shader != null) {
                                                xy1Var = new bk(shader);
                                            } else {
                                                xy1Var = new xy1(to1.b(i12));
                                            }
                                            shader2 = (Shader) m3VarA2.c;
                                            i13 = m3VarA2.b;
                                            if (shader2 == null && i13 == 0) {
                                                xy1Var2 = null;
                                            } else if (shader2 != null) {
                                                xy1Var2 = new bk(shader2);
                                            } else {
                                                xy1Var2 = new xy1(to1.b(i13));
                                            }
                                            if (i11 == 0) {
                                                i14 = 0;
                                            } else {
                                                i14 = 1;
                                            }
                                            ((qi0) arrayList.get(arrayList.size() - 1)).j.add(new ud2(str2, list, i14, xy1Var, fB8, xy1Var2, fB10, fB11, i9, i10, fB9, fB14, fB12, fB13));
                                        }
                                        i10 = 0;
                                        float fB15 = daVar.b(typedArrayObtainStyledAttributes2, "strokeMiterLimit", 10, 4.0f);
                                        m3 m3VarA3 = daVar.a(typedArrayObtainStyledAttributes2, theme, "strokeColor", 3);
                                        float fB16 = daVar.b(typedArrayObtainStyledAttributes2, "strokeAlpha", 11, 1.0f);
                                        float fB17 = daVar.b(typedArrayObtainStyledAttributes2, "strokeWidth", 4, 1.0f);
                                        float fB18 = daVar.b(typedArrayObtainStyledAttributes2, "trimPathEnd", 6, 1.0f);
                                        float fB19 = daVar.b(typedArrayObtainStyledAttributes2, "trimPathOffset", 7, 0.0f);
                                        float fB110 = daVar.b(typedArrayObtainStyledAttributes2, "trimPathStart", 5, 0.0f);
                                        if (ab1.l(daVar.a, "fillType")) {
                                            c = '\r';
                                            i11 = 0;
                                        } else {
                                            c = '\r';
                                            i11 = typedArrayObtainStyledAttributes2.getInt(13, 0);
                                        }
                                        daVar.c(typedArrayObtainStyledAttributes2.getChangingConfigurations());
                                        typedArrayObtainStyledAttributes2.recycle();
                                        shader = (Shader) m3VarA.c;
                                        i12 = m3VarA.b;
                                        if (shader == null) {
                                            xy1Var = null;
                                        } else if (shader != null) {
                                            xy1Var = new bk(shader);
                                        } else {
                                            xy1Var = new xy1(to1.b(i12));
                                        }
                                        shader2 = (Shader) m3VarA3.c;
                                        i13 = m3VarA3.b;
                                        if (shader2 == null) {
                                            xy1Var2 = null;
                                        } else if (shader2 != null) {
                                            xy1Var2 = new bk(shader2);
                                        } else {
                                            xy1Var2 = new xy1(to1.b(i13));
                                        }
                                        if (i11 == 0) {
                                            i14 = 0;
                                        } else {
                                            i14 = 1;
                                        }
                                        ((qi0) arrayList.get(arrayList.size() - 1)).j.add(new ud2(str2, list, i14, xy1Var, fB8, xy1Var2, fB16, fB17, i9, i10, fB15, fB110, fB18, fB19));
                                    }
                                } else if (name.equals("clip-path")) {
                                    int[] iArr4 = tx.d;
                                    if (theme == null) {
                                        typedArrayObtainStyledAttributes = resources.obtainAttributes(attributeSetAsAttributeSet, iArr4);
                                        i7 = 0;
                                    } else {
                                        i7 = 0;
                                        typedArrayObtainStyledAttributes = theme.obtainStyledAttributes(attributeSetAsAttributeSet, iArr4, 0, 0);
                                    }
                                    daVar.c(typedArrayObtainStyledAttributes.getChangingConfigurations());
                                    String string4 = typedArrayObtainStyledAttributes.getString(i7);
                                    daVar.c(typedArrayObtainStyledAttributes.getChangingConfigurations());
                                    String str3 = string4 == null ? "" : string4;
                                    String string5 = typedArrayObtainStyledAttributes.getString(1);
                                    daVar.c(typedArrayObtainStyledAttributes.getChangingConfigurations());
                                    if (string5 == null) {
                                        int i26 = rd2.a;
                                    } else {
                                        listA = b3.a(b3Var, string5);
                                    }
                                    List list2 = listA;
                                    typedArrayObtainStyledAttributes.recycle();
                                    arrayList.add(new qi0(str3, 0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 0.0f, 0.0f, list2, 512));
                                    i20++;
                                }
                            }
                        } else if (eventType == 3 && "group".equals(xmlPullParser.getName())) {
                            int i27 = 0;
                            for (int i28 = i20 + 1; i27 < i28; i28 = i28) {
                                qi0 qi0Var2 = (qi0) arrayList.remove(arrayList.size() - 1);
                                ((qi0) arrayList.get(arrayList.size() - 1)).j.add(new qd2(qi0Var2.a, qi0Var2.b, qi0Var2.c, qi0Var2.d, qi0Var2.e, qi0Var2.f, qi0Var2.g, qi0Var2.h, qi0Var2.i, qi0Var2.j));
                                i27++;
                            }
                            i20 = 0;
                        }
                        xml.next();
                        i5 = i6;
                        jB = j3;
                        i17 = i21;
                    }
                    long j4 = jB;
                    int i29 = i17 | daVar.b;
                    while (arrayList.size() > 1) {
                        qi0 qi0Var3 = (qi0) arrayList.remove(arrayList.size() - 1);
                        ((qi0) arrayList.get(arrayList.size() - 1)).j.add(new qd2(qi0Var3.a, qi0Var3.b, qi0Var3.c, qi0Var3.d, qi0Var3.e, qi0Var3.f, qi0Var3.g, qi0Var3.h, qi0Var3.i, qi0Var3.j));
                        arrayList = arrayList;
                    }
                    si0 si0Var2 = new si0(new ri0(f, f2, fB, fB2, new qd2(qi0Var.a, qi0Var.b, qi0Var.c, qi0Var.d, qi0Var.e, qi0Var.f, qi0Var.g, qi0Var.h, qi0Var.i, qi0Var.j), j4, i6, z), i29);
                    ui0Var.a.put(ti0Var, new WeakReference(si0Var2));
                    si0Var = si0Var2;
                } else {
                    i4 = i16;
                }
                ri0 ri0Var = si0Var.a;
                yz yzVar = (yz) he0Var.j(xs.h);
                boolean zE = he0Var.e((((long) Float.floatToRawIntBits(yzVar.b())) & 4294967295L) | (((long) Float.floatToRawIntBits(ri0Var.i)) << i3));
                Object objL3 = he0Var.L();
                if (zE || objL3 == fs.a) {
                    lf0 lf0Var = new lf0();
                    ra1.d(lf0Var, ri0Var.e);
                    long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(yzVar.y(ri0Var.a))) << i3) | (((long) Float.floatToRawIntBits(yzVar.y(ri0Var.b))) & 4294967295L);
                    float fIntBitsToFloat = ri0Var.c;
                    float fIntBitsToFloat2 = ri0Var.d;
                    if (Float.isNaN(fIntBitsToFloat)) {
                        fIntBitsToFloat = Float.intBitsToFloat((int) (jFloatToRawIntBits >> i3));
                    }
                    if (Float.isNaN(fIntBitsToFloat2)) {
                        fIntBitsToFloat2 = Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L));
                    }
                    long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << i3);
                    td2 td2Var = new td2(lf0Var);
                    long j5 = ri0Var.f;
                    ii iiVar2 = j5 != 16 ? new ii(ri0Var.g, j5) : null;
                    boolean z2 = ri0Var.h;
                    td2Var.e.setValue(new hx1(jFloatToRawIntBits));
                    td2Var.f.setValue(Boolean.valueOf(z2));
                    nd2 nd2Var = td2Var.g;
                    nd2Var.f.setValue(iiVar2);
                    nd2Var.h.setValue(new hx1(jFloatToRawIntBits2));
                    he0Var.g0(td2Var);
                    objL3 = td2Var;
                }
                hiVar = (td2) objL3;
                he0Var.p(false);
                obj = null;
            }
            boolean z3 = (i4 & 112) == i3;
            Object objL4 = he0Var.L();
            if (z3 || objL4 == fs.a) {
                if (j == 16) {
                    iiVar = obj;
                    j2 = j;
                } else {
                    j2 = j;
                    iiVar = new ii(5, j2);
                }
                he0Var.g0(iiVar);
                objL4 = iiVar;
            } else {
                j2 = j;
            }
            gj.a(tx.i0(jx1.e(m01.a, zu.e), hiVar, (ii) objL4), he0Var, 0);
        } else {
            he0Var.R();
        }
        el1 el1VarR2 = he0Var.r();
        if (el1VarR2 != null) {
            final byte b2 = 0;
            el1VarR2.d = new od0() { // from class: ez
                @Override // defpackage.od0
                public final Object g(Object obj3, Object obj4) throws XmlPullParserException, IOException {
                    byte b3 = b2;
                    nc2 nc2Var = nc2.a;
                    int i110 = i2;
                    long j6 = j2;
                    int i111 = i;
                    he0 he0Var2 = (he0) obj3;
                    ((Integer) obj4).getClass();
                    switch (b3) {
                        case 0:
                            gz.b(i111, j6, he0Var2, ib1.v(i110 | 1));
                            break;
                        default:
                            gz.b(i111, j6, he0Var2, ib1.v(i110 | 1));
                            break;
                    }
                    return nc2Var;
                }
            };
        }
    }

    public static final void c(ch chVar, b42 b42Var, zc0 zc0Var, he0 he0Var, int i) {
        int i2;
        he0Var.X(-2040393164);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? he0Var.f(chVar) : he0Var.h(chVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? he0Var.f(b42Var) : he0Var.h(b42Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= he0Var.h(zc0Var) ? 256 : 128;
        }
        boolean z = false;
        if (he0Var.O(i2 & 1, (i2 & 147) != 146)) {
            boolean z2 = (i2 & 112) == 32 || ((i2 & 64) != 0 && he0Var.f(b42Var));
            Object objL = he0Var.L();
            byte b = 9;
            wg wgVar = fs.a;
            if (z2 || objL == wgVar) {
                objL = new dy0(new p1(new k9((Object) b42Var, (Object) zc0Var, (byte) 5), b));
                he0Var.g0(objL);
            }
            dy0 dy0Var = (dy0) objL;
            if ((i2 & 14) == 4 || ((i2 & 8) != 0 && he0Var.h(chVar))) {
                z = true;
            }
            Object objL2 = he0Var.L();
            if (z || objL2 == wgVar) {
                objL2 = new v8(chVar, b);
                he0Var.g0(objL2);
            }
            r8.a(dy0Var, (zc0) objL2, a, tm0.R(1315155414, new jm(b42Var, chVar, (byte) 3), he0Var), he0Var, 3456, 0);
        } else {
            he0Var.R();
        }
        el1 el1VarR = he0Var.r();
        if (el1VarR != null) {
            el1VarR.d = new x8((Object) chVar, (Object) b42Var, (wd0) zc0Var, i, (byte) 4);
        }
    }

    public static final void d(p01 p01Var, uq uqVar, he0 he0Var, int i) {
        int i2;
        he0Var.X(1392105195);
        byte b = 2;
        if ((i & 6) == 0) {
            i2 = (he0Var.f(p01Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= he0Var.h(uqVar) ? 32 : 16;
        }
        if (he0Var.O(i2 & 1, (i2 & 19) != 18)) {
            yi.d(p01Var, l42.a, uqVar, he0Var, ((i2 << 6) & 7168) | (i2 & 14) | 432);
        } else {
            he0Var.R();
        }
        el1 el1VarR = he0Var.r();
        if (el1VarR != null) {
            el1VarR.d = new r9(p01Var, uqVar, i, b);
        }
    }
}
