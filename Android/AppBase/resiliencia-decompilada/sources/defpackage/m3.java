package defpackage;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.LinearGradient;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.SweepGradient;
import android.graphics.drawable.Drawable;
import android.os.Message;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.appcompat.app.AlertController$RecycleListView;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class m3 {
    public final /* synthetic */ byte a;
    public int b;
    public Object c;

    public m3(Context context) {
        this.a = (byte) 0;
        int iC = n3.c(context, 0);
        this.c = new i3(new ContextThemeWrapper(context, n3.c(context, iC)));
        this.b = iC;
    }

    public static m3 d(Resources resources, int i, Resources.Theme theme) throws XmlPullParserException, IOException {
        int next;
        int i2;
        int color;
        float f;
        float f2;
        Shader.TileMode tileMode;
        Shader radialGradient;
        Shader.TileMode tileMode2;
        int i3;
        TypedArray typedArrayObtainStyledAttributes;
        XmlResourceParser xml = resources.getXml(i);
        AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
        do {
            next = xml.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next != 2) {
            throw new XmlPullParserException("No start tag found");
        }
        String name = xml.getName();
        name.getClass();
        if (!name.equals("gradient")) {
            if (name.equals("selector")) {
                return new m3((Shader) null, gp.b(resources, xml, attributeSetAsAttributeSet, theme).getDefaultColor());
            }
            throw new XmlPullParserException(xml.getPositionDescription() + ": unsupported complex color tag " + name);
        }
        String name2 = xml.getName();
        if (!name2.equals("gradient")) {
            throw new XmlPullParserException(xml.getPositionDescription() + ": invalid gradient color tag " + name2);
        }
        int[] iArr = ik1.e;
        TypedArray typedArrayObtainAttributes = theme == null ? resources.obtainAttributes(attributeSetAsAttributeSet, iArr) : theme.obtainStyledAttributes(attributeSetAsAttributeSet, iArr, 0, 0);
        float f3 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "startX") != null ? typedArrayObtainAttributes.getFloat(8, 0.0f) : 0.0f;
        float f4 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "startY") != null ? typedArrayObtainAttributes.getFloat(9, 0.0f) : 0.0f;
        float f5 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "endX") != null ? typedArrayObtainAttributes.getFloat(10, 0.0f) : 0.0f;
        float f6 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "endY") != null ? typedArrayObtainAttributes.getFloat(11, 0.0f) : 0.0f;
        float f7 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "centerX") != null ? typedArrayObtainAttributes.getFloat(3, 0.0f) : 0.0f;
        float f8 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "centerY") != null ? typedArrayObtainAttributes.getFloat(4, 0.0f) : 0.0f;
        int i4 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "type") != null ? typedArrayObtainAttributes.getInt(2, 0) : 0;
        int color2 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "startColor") != null ? typedArrayObtainAttributes.getColor(0, 0) : 0;
        boolean z = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "centerColor") != null;
        int color3 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "centerColor") != null ? typedArrayObtainAttributes.getColor(7, 0) : 0;
        if (xml.getAttributeValue("http://schemas.android.com/apk/res/android", "endColor") != null) {
            i2 = 0;
            color = typedArrayObtainAttributes.getColor(1, 0);
        } else {
            i2 = 0;
            color = 0;
        }
        int i5 = 1;
        int i6 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "tileMode") != null ? typedArrayObtainAttributes.getInt(6, i2) : 0;
        float f9 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "gradientRadius") != null ? typedArrayObtainAttributes.getFloat(5, 0.0f) : 0.0f;
        typedArrayObtainAttributes.recycle();
        int depth = xml.getDepth() + 1;
        ArrayList arrayList = new ArrayList(20);
        float f10 = f9;
        ArrayList arrayList2 = new ArrayList(20);
        while (true) {
            int next2 = xml.next();
            f = f3;
            if (next2 == i5) {
                f2 = f4;
                break;
            }
            int depth2 = xml.getDepth();
            f2 = f4;
            if (depth2 < depth && next2 == 3) {
                break;
            }
            if (next2 == 2 && depth2 <= depth && xml.getName().equals("item")) {
                int[] iArr2 = ik1.f;
                if (theme == null) {
                    typedArrayObtainStyledAttributes = resources.obtainAttributes(attributeSetAsAttributeSet, iArr2);
                    i3 = 0;
                } else {
                    i3 = 0;
                    typedArrayObtainStyledAttributes = theme.obtainStyledAttributes(attributeSetAsAttributeSet, iArr2, 0, 0);
                }
                boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(i3);
                boolean zHasValue2 = typedArrayObtainStyledAttributes.hasValue(1);
                if (!zHasValue || !zHasValue2) {
                    throw new XmlPullParserException(xml.getPositionDescription() + ": <item> tag requires a 'color' attribute and a 'offset' attribute!");
                }
                int color4 = typedArrayObtainStyledAttributes.getColor(0, 0);
                float f11 = typedArrayObtainStyledAttributes.getFloat(1, 0.0f);
                typedArrayObtainStyledAttributes.recycle();
                arrayList2.add(Integer.valueOf(color4));
                arrayList.add(Float.valueOf(f11));
            }
            f3 = f;
            f4 = f2;
            i5 = 1;
        }
        kl klVar = arrayList2.size() > 0 ? new kl(arrayList2, arrayList) : null;
        if (klVar == null) {
            klVar = z ? new kl(color2, color3, color) : new kl(color2, color);
        }
        if (i4 != 1) {
            if (i4 != 2) {
                int[] iArr3 = klVar.a;
                float[] fArr = klVar.b;
                if (i6 != 1) {
                    tileMode2 = i6 != 2 ? Shader.TileMode.CLAMP : Shader.TileMode.MIRROR;
                } else {
                    tileMode2 = Shader.TileMode.REPEAT;
                }
                radialGradient = new LinearGradient(f, f2, f5, f6, iArr3, fArr, tileMode2);
            } else {
                radialGradient = new SweepGradient(f7, f8, klVar.a, klVar.b);
            }
        } else {
            if (f10 <= 0.0f) {
                throw new XmlPullParserException("<gradient> tag requires 'gradientRadius' attribute with radial type");
            }
            int[] iArr4 = klVar.a;
            float[] fArr2 = klVar.b;
            if (i6 != 1) {
                tileMode = i6 != 2 ? Shader.TileMode.CLAMP : Shader.TileMode.MIRROR;
            } else {
                tileMode = Shader.TileMode.REPEAT;
            }
            radialGradient = new RadialGradient(f7, f8, f10, iArr4, fArr2, tileMode);
        }
        return new m3(radialGradient, 0);
    }

    public static void e(String str) {
        if (str.equalsIgnoreCase(":memory:")) {
            return;
        }
        int length = str.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean z2 = sm.j(str.charAt(!z ? i : length), 32) <= 0;
            if (z) {
                if (!z2) {
                    break;
                } else {
                    length--;
                }
            } else if (z2) {
                i++;
            } else {
                z = true;
            }
        }
        if (str.subSequence(i, length + 1).toString().length() == 0) {
            return;
        }
        Log.w("SupportSQLite", "deleting the database file: ".concat(str));
        try {
            SQLiteDatabase.deleteDatabase(new File(str));
        } catch (Exception e) {
            Log.w("SupportSQLite", "delete failed: ", e);
        }
    }

    public void a(long j) {
        if (b(j)) {
            return;
        }
        int i = this.b;
        long[] jArrCopyOf = (long[]) this.c;
        if (i >= jArrCopyOf.length) {
            jArrCopyOf = Arrays.copyOf(jArrCopyOf, Math.max(i + 1, jArrCopyOf.length * 2));
            this.c = jArrCopyOf;
        }
        jArrCopyOf[i] = j;
        if (i >= this.b) {
            this.b = i + 1;
        }
    }

    public boolean b(long j) {
        int i = this.b;
        for (int i2 = 0; i2 < i; i2++) {
            if (((long[]) this.c)[i2] == j) {
                return true;
            }
        }
        return false;
    }

    public n3 c() {
        i3 i3Var = (i3) this.c;
        ContextThemeWrapper contextThemeWrapper = i3Var.a;
        n3 n3Var = new n3(contextThemeWrapper, this.b);
        View view = i3Var.e;
        l3 l3Var = n3Var.h;
        if (view != null) {
            l3Var.r = view;
        } else {
            CharSequence charSequence = i3Var.d;
            if (charSequence != null) {
                l3Var.d = charSequence;
                TextView textView = l3Var.p;
                if (textView != null) {
                    textView.setText(charSequence);
                }
            }
            Drawable drawable = i3Var.c;
            if (drawable != null) {
                l3Var.n = drawable;
                ImageView imageView = l3Var.o;
                if (imageView != null) {
                    imageView.setVisibility(0);
                    l3Var.o.setImageDrawable(drawable);
                }
            }
        }
        CharSequence charSequence2 = i3Var.f;
        if (charSequence2 != null) {
            fi fiVar = i3Var.g;
            l3Var.getClass();
            Message messageObtainMessage = fiVar != null ? l3Var.z.obtainMessage(-2, fiVar) : null;
            l3Var.j = charSequence2;
            l3Var.k = messageObtainMessage;
        }
        if (i3Var.i != null) {
            AlertController$RecycleListView alertController$RecycleListView = (AlertController$RecycleListView) i3Var.b.inflate(l3Var.v, (ViewGroup) null);
            int i = i3Var.l ? l3Var.w : l3Var.x;
            ListAdapter k3Var = i3Var.i;
            if (k3Var == null) {
                k3Var = new k3(contextThemeWrapper, i, R.id.text1, null);
            }
            l3Var.s = k3Var;
            l3Var.t = i3Var.m;
            if (i3Var.j != null) {
                alertController$RecycleListView.setOnItemClickListener(new h3(i3Var, l3Var));
            }
            if (i3Var.l) {
                alertController$RecycleListView.setChoiceMode(1);
            }
            l3Var.e = alertController$RecycleListView;
        }
        View view2 = i3Var.k;
        if (view2 != null) {
            l3Var.f = view2;
            l3Var.g = false;
        }
        n3Var.setCancelable(true);
        n3Var.setCanceledOnTouchOutside(true);
        n3Var.setOnCancelListener(null);
        n3Var.setOnDismissListener(null);
        nz0 nz0Var = i3Var.h;
        if (nz0Var != null) {
            n3Var.setOnKeyListener(nz0Var);
        }
        return n3Var;
    }

    public void f(int i, int i2) {
        int i3 = i2 + i;
        char[] cArr = (char[]) this.c;
        if (cArr.length <= i3) {
            int i4 = i * 2;
            if (i3 < i4) {
                i3 = i4;
            }
            this.c = Arrays.copyOf(cArr, i3);
        }
    }

    public void g(qc0 qc0Var, int i, int i2) {
        ((zy0) this.c).q(new y12(qc0Var), i, i2);
    }

    public go0 h() {
        go0 to0Var;
        Object obj;
        oc ocVar = (oc) this.c;
        byte bW = ocVar.w();
        if (bW == 1) {
            return k(true);
        }
        if (bW == 0) {
            return k(false);
        }
        if (bW != 6) {
            if (bW == 8) {
                return i();
            }
            oc.m(ocVar, "Cannot read Json element because of unexpected ".concat(tm0.T(bW)), 0, null, 6);
            throw null;
        }
        int i = this.b + 1;
        this.b = i;
        if (i == 200) {
            zo0 zo0Var = new zo0(this, null);
            yx yxVar = new yx();
            yxVar.f = zo0Var;
            yxVar.g = yxVar;
            sw swVar = np0.b;
            yxVar.h = swVar;
            while (true) {
                obj = yxVar.h;
                gv gvVar = yxVar.g;
                if (gvVar == null) {
                    break;
                }
                if (sm.d(swVar, obj)) {
                    try {
                        zo0 zo0Var2 = yxVar.f;
                        wa2.f(3, zo0Var2);
                        zo0 zo0Var3 = new zo0(zo0Var2.j, gvVar);
                        zo0Var3.i = yxVar;
                        Object objS = zo0Var3.s(nc2.a);
                        if (objS != sw.f) {
                            gvVar.h(objS);
                        }
                    } catch (Throwable th) {
                        gvVar.h(new rn1(th));
                    }
                } else {
                    yxVar.h = swVar;
                    gvVar.h(obj);
                }
            }
            oa1.s(obj);
            to0Var = (go0) obj;
        } else {
            byte bG = ocVar.g((byte) 6);
            if (ocVar.w() == 4) {
                oc.m(ocVar, "Unexpected leading comma", 0, null, 6);
                throw null;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            while (ocVar.c()) {
                String strJ = ocVar.j();
                ocVar.g((byte) 5);
                linkedHashMap.put(strJ, h());
                bG = ocVar.f();
                if (bG != 4) {
                    if (bG == 7) {
                        break;
                    }
                    oc.m(ocVar, "Expected end of the object or comma", 0, null, 6);
                    throw null;
                }
            }
            if (bG == 6) {
                ocVar.g((byte) 7);
            } else if (bG == 4) {
                tm0.C(ocVar, "object");
                throw null;
            }
            to0Var = new to0(linkedHashMap);
        }
        this.b--;
        return to0Var;
    }

    public yn0 i() {
        oc ocVar = (oc) this.c;
        byte bF = ocVar.f();
        if (ocVar.w() == 4) {
            oc.m(ocVar, "Unexpected leading comma", 0, null, 6);
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        while (ocVar.c()) {
            arrayList.add(h());
            bF = ocVar.f();
            if (bF != 4) {
                boolean z = bF == 9;
                int i = ocVar.b;
                if (!z) {
                    oc.m(ocVar, "Expected end of the array or comma", i, null, 4);
                    throw null;
                }
            }
        }
        if (bF == 8) {
            ocVar.g((byte) 9);
        } else if (bF == 4) {
            tm0.C(ocVar, "array");
            throw null;
        }
        return new yn0(arrayList);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x009d  */
    /* JADX WARN: Code duplicated, block: B:31:0x00a1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:34:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public Object j(yx yxVar, vg vgVar) {
        ap0 ap0Var;
        LinkedHashMap linkedHashMap;
        yx yxVar2;
        byte bF;
        m3 m3Var;
        oc ocVar;
        oc ocVar2 = (oc) this.c;
        if (vgVar instanceof ap0) {
            ap0Var = (ap0) vgVar;
            int i = ap0Var.p;
            if ((i & Integer.MIN_VALUE) != 0) {
                ap0Var.p = i - Integer.MIN_VALUE;
            } else {
                ap0Var = new ap0(this, vgVar);
            }
        } else {
            ap0Var = new ap0(this, vgVar);
        }
        Object obj = ap0Var.n;
        int i2 = ap0Var.p;
        int i3 = 0;
        if (i2 != 0) {
            if (i2 != 1) {
                dk.t("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            int i4 = ap0Var.m;
            String str = ap0Var.l;
            linkedHashMap = ap0Var.k;
            m3Var = ap0Var.j;
            yxVar2 = ap0Var.i;
            oa1.s(obj);
            linkedHashMap.put(str, (go0) obj);
            bF = ((oc) m3Var.c).f();
            if (bF == 4) {
                i3 = i4;
                this = m3Var;
            } else if (bF != 7) {
                oc.m((oc) m3Var.c, "Expected end of the object or comma", 0, null, 6);
                throw null;
            }
            ocVar = (oc) m3Var.c;
            if (bF == 6) {
                ocVar.g((byte) 7);
            } else if (bF == 4) {
                tm0.C(ocVar, "object");
                throw null;
            }
            return new to0(linkedHashMap);
        }
        oa1.s(obj);
        byte bG = ocVar2.g((byte) 6);
        if (ocVar2.w() == 4) {
            oc.m(ocVar2, "Unexpected leading comma", 0, null, 6);
            throw null;
        }
        linkedHashMap = new LinkedHashMap();
        yxVar2 = yxVar;
        bF = bG;
        oc ocVar3 = (oc) this.c;
        if (!ocVar3.c()) {
            m3Var = this;
            ocVar = (oc) m3Var.c;
            if (bF == 6) {
                ocVar.g((byte) 7);
            } else if (bF == 4) {
                tm0.C(ocVar, "object");
                throw null;
            }
            return new to0(linkedHashMap);
        }
        String strJ = ocVar3.j();
        ocVar3.g((byte) 5);
        ap0Var.i = yxVar2;
        ap0Var.j = this;
        ap0Var.k = linkedHashMap;
        ap0Var.l = strJ;
        ap0Var.m = i3;
        ap0Var.p = 1;
        yxVar2.getClass();
        yxVar2.g = ap0Var;
        return sw.f;
    }

    public xo0 k(boolean z) {
        oc ocVar = (oc) this.c;
        String strK = !z ? ocVar.k() : ocVar.j();
        return (z || !sm.d(strK, "null")) ? new no0(strK, z) : qo0.INSTANCE;
    }

    public void l() {
        dn dnVar = dn.c;
        char[] cArr = (char[]) this.c;
        dnVar.getClass();
        cArr.getClass();
        synchronized (dnVar) {
            int i = dnVar.b;
            if (cArr.length + i < hf.a) {
                dnVar.b = i + cArr.length;
                dnVar.a.addLast(cArr);
            }
        }
    }

    public void m(long j) {
        int i = this.b;
        int i2 = 0;
        while (i2 < i) {
            if (j == ((long[]) this.c)[i2]) {
                int i3 = this.b - 1;
                while (i2 < i3) {
                    long[] jArr = (long[]) this.c;
                    int i4 = i2 + 1;
                    jArr[i2] = jArr[i4];
                    i2 = i4;
                }
                this.b--;
                return;
            }
            i2++;
        }
    }

    public void n(String str) {
        str.getClass();
        int length = str.length();
        if (length == 0) {
            return;
        }
        f(this.b, length);
        str.getChars(0, str.length(), (char[]) this.c, this.b);
        this.b += length;
    }

    public String toString() {
        switch (this.a) {
            case 2:
                return new String((char[]) this.c, 0, this.b);
            default:
                return super.toString();
        }
    }

    public m3(co0 co0Var, oc ocVar) {
        this.a = (byte) 3;
        this.c = ocVar;
    }

    public m3(Shader shader, int i) {
        this.a = (byte) 1;
        this.c = shader;
        this.b = i;
    }

    public m3(zy0 zy0Var, int i) {
        this.a = (byte) 5;
        this.c = zy0Var;
        this.a = (byte) 5;
        this.b = i;
    }

    public /* synthetic */ m3(byte b) {
        this.a = b;
    }
}
