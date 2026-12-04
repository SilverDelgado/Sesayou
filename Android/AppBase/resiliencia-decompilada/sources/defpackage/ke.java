package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.location.LocationManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.LocaleList;
import android.os.Looper;
import android.os.Trace;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import es.uma.seguridad.appbase.R;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.WeakHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlinx.serialization.KSerializer;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class ke implements jv {
    public static volatile ke j;
    public static final Object k = new Object();
    public static ke l;
    public final /* synthetic */ byte f;
    public Object g;
    public Object h;
    public Object i;

    public ke(byte b) {
        this.f = b;
        switch (b) {
            case 5:
                this.g = new p1((byte) 11);
                this.h = new p1((byte) 11);
                this.i = new p1((byte) 11);
                break;
            case 7:
                this.g = new x21();
                break;
            case 12:
                String string = UUID.randomUUID().toString();
                string.getClass();
                el elVar = el.i;
                this.g = wg.f(string);
                this.h = z11.e;
                this.i = new ArrayList();
                break;
            case ab1.f /* 15 */:
                long[] jArr = ir1.a;
                this.g = new x21();
                break;
            case 19:
                this.g = new AtomicReference(sm.k);
                this.h = new Object();
                break;
            case 23:
                this.g = new WeakHashMap();
                this.h = new WeakHashMap();
                this.i = new WeakHashMap();
                break;
            default:
                this.i = new v22((byte) 1);
                break;
        }
    }

    public static ke n(Context context) {
        if (j == null) {
            synchronized (k) {
                try {
                    if (j == null) {
                        j = new ke(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return j;
    }

    public static ke v(Context context, AttributeSet attributeSet, int[] iArr, int i) {
        return new ke(context, context.obtainStyledAttributes(attributeSet, iArr, i, 0));
    }

    public void A(fm fmVar) {
        ((hm) this.i).f.c = fmVar;
    }

    public void B(yz yzVar) {
        ((hm) this.i).f.a = yzVar;
    }

    public void C(mq0 mq0Var) {
        ((hm) this.i).f.b = mq0Var;
    }

    public void D(long j2) {
        ((hm) this.i).f.d = j2;
    }

    public void E() {
        synchronized (this) {
            ((AtomicInteger) this.g).decrementAndGet();
            if (((AtomicInteger) this.g).get() < 0) {
                throw new IllegalStateException("Unbalanced call to unblock() detected.");
            }
        }
    }

    public void F() {
        Object parcelable;
        Integer num;
        switch (this.f) {
            case 1:
                kq kqVar = (kq) this.g;
                String str = (String) this.h;
                Bundle bundle = kqVar.g;
                LinkedHashMap linkedHashMap = kqVar.f;
                if (!kqVar.d.contains(str) && (num = (Integer) kqVar.b.remove(str)) != null) {
                    kqVar.a.remove(num);
                }
                kqVar.e.remove(str);
                if (linkedHashMap.containsKey(str)) {
                    Log.w("ActivityResultRegistry", "Dropping pending result for request " + str + ": " + linkedHashMap.get(str));
                    linkedHashMap.remove(str);
                }
                if (bundle.containsKey(str)) {
                    if (Build.VERSION.SDK_INT >= 34) {
                        parcelable = k1.b(str, bundle);
                    } else {
                        parcelable = bundle.getParcelable(str);
                        if (!w2.class.isInstance(parcelable)) {
                            parcelable = null;
                        }
                    }
                    Log.w("ActivityResultRegistry", "Dropping pending result for request " + str + ": " + ((w2) parcelable));
                    bundle.remove(str);
                }
                if (kqVar.c.get(str) != null) {
                    h81.m();
                    break;
                }
                break;
            default:
                x21 x21Var = (x21) this.g;
                String str2 = (String) this.h;
                List list = (List) x21Var.l(str2);
                if (list != null) {
                    list.remove((zc0) this.i);
                }
                if (list != null && !list.isEmpty()) {
                    x21Var.n(str2, list);
                    break;
                }
                break;
        }
    }

    public void a(dr0 dr0Var, an0 an0Var) {
        p1 p1Var = (p1) this.g;
        p1 p1Var2 = (p1) this.h;
        p1 p1Var3 = (p1) this.i;
        int iOrdinal = an0Var.ordinal();
        if (iOrdinal == 0) {
            p1Var.d(dr0Var);
            p1Var3.d(dr0Var);
            return;
        }
        if (iOrdinal == 1) {
            p1Var2.d(dr0Var);
            p1Var3.d(dr0Var);
            return;
        }
        if (iOrdinal == 2) {
            if (dr0Var.m != null) {
                p1Var3.d(dr0Var);
                return;
            } else {
                p1Var.d(dr0Var);
                return;
            }
        }
        if (iOrdinal != 3) {
            dk.n();
        } else if (dr0Var.m != null) {
            p1Var3.d(dr0Var);
        } else {
            p1Var2.d(dr0Var);
        }
    }

    public boolean b() {
        synchronized (this) {
            if (((AtomicBoolean) this.h).get()) {
                return false;
            }
            ((AtomicInteger) this.g).incrementAndGet();
            return true;
        }
    }

    public boolean c(dr0 dr0Var) {
        return !(dr0Var.m == null) && (((yy1) ((p1) this.g).g).contains(dr0Var) || ((yy1) ((p1) this.h).g).contains(dr0Var));
    }

    public void d(Bundle bundle) {
        HashSet hashSet = (HashSet) this.h;
        String string = ((Context) this.i).getString(R.string.androidx_startup);
        if (bundle != null) {
            try {
                HashSet hashSet2 = new HashSet();
                for (String str : bundle.keySet()) {
                    if (string.equals(bundle.getString(str, null))) {
                        Class<?> cls = Class.forName(str);
                        if (dk0.class.isAssignableFrom(cls)) {
                            hashSet.add(cls);
                        }
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    e((Class) it.next(), hashSet2);
                }
            } catch (ClassNotFoundException e) {
                throw new aq(e);
            }
        }
    }

    public Object e(Class cls, HashSet hashSet) {
        Object objB;
        HashMap map = (HashMap) this.g;
        if (na1.l()) {
            try {
                na1.d(cls.getSimpleName());
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        }
        if (hashSet.contains(cls)) {
            throw new IllegalStateException("Cannot initialize " + cls.getName() + ". Cycle detected.");
        }
        if (map.containsKey(cls)) {
            objB = map.get(cls);
        } else {
            hashSet.add(cls);
            try {
                dk0 dk0Var = (dk0) cls.getDeclaredConstructor(null).newInstance(null);
                List<Class> listA = dk0Var.a();
                if (!listA.isEmpty()) {
                    for (Class cls2 : listA) {
                        if (!map.containsKey(cls2)) {
                            e(cls2, hashSet);
                        }
                    }
                }
                objB = dk0Var.b((Context) this.i);
                hashSet.remove(cls);
                map.put(cls, objB);
            } catch (Throwable th2) {
                throw new aq(th2);
            }
        }
        Trace.endSection();
        return objB;
    }

    public Object f() {
        long jE = ec1.e();
        if (jE == a82.a) {
            return this.i;
        }
        x72 x72Var = (x72) ((AtomicReference) this.g).get();
        int iA = x72Var.a(jE);
        if (iA >= 0) {
            return x72Var.c[iA];
        }
        return null;
    }

    @Override // defpackage.jv
    public Object g(Object obj) {
        char[] cArr;
        gh1 gh1Var = (gh1) this.i;
        iz0 iz0VarB = (iz0) this.g;
        KSerializer kSerializer = (KSerializer) this.h;
        mo0 mo0Var = (mo0) gh1Var.g;
        m3 m3Var = new m3((byte) 2);
        dn dnVar = dn.c;
        synchronized (dnVar) {
            ze zeVar = dnVar.a;
            cArr = (char[]) (zeVar.isEmpty() ? null : zeVar.removeLast());
            if (cArr != null) {
                dnVar.b -= cArr.length;
            } else {
                cArr = null;
            }
        }
        if (cArr == null) {
            cArr = new char[128];
        }
        m3Var.c = cArr;
        try {
            new k02(new gs(m3Var), mo0Var, vi2.OBJ, new k02[vi2.m.a()]).s(kSerializer, obj);
            String string = m3Var.toString();
            m3Var.l();
            Charset charset = in.a;
            Pattern pattern = iz0.d;
            Charset charsetA = iz0VarB.a(null);
            if (charsetA == null) {
                try {
                    iz0VarB = qk.B(iz0VarB + "; charset=utf-8");
                } catch (IllegalArgumentException unused) {
                    iz0VarB = null;
                }
            } else {
                charset = charsetA;
            }
            byte[] bytes = string.getBytes(charset);
            bytes.getClass();
            int length = bytes.length;
            cd2.b(bytes.length, 0L, length);
            return new wm1(iz0VarB, length, bytes);
        } catch (Throwable th) {
            m3Var.l();
            throw th;
        }
    }

    public fm h() {
        return ((hm) this.i).f.c;
    }

    public ColorStateList i(int i) {
        int resourceId;
        TypedArray typedArray = (TypedArray) this.g;
        if (typedArray.hasValue(i) && (resourceId = typedArray.getResourceId(i, 0)) != 0) {
            Context context = (Context) this.i;
            int i2 = nd.a;
            ColorStateList colorStateList = context.getColorStateList(resourceId);
            if (colorStateList != null) {
                return colorStateList;
            }
        }
        return typedArray.getColorStateList(i);
    }

    public ow0 j() {
        LocaleList localeList = LocaleList.getDefault();
        synchronized (((v22) this.i)) {
            try {
                ow0 ow0Var = (ow0) this.h;
                if (ow0Var != null && localeList == ((LocaleList) this.g)) {
                    return ow0Var;
                }
                int size = localeList.size();
                ArrayList arrayList = new ArrayList(size);
                for (int i = 0; i < size; i++) {
                    arrayList.add(new nw0(localeList.get(i)));
                }
                ow0 ow0Var2 = new ow0(arrayList);
                this.g = localeList;
                this.h = ow0Var2;
                return ow0Var2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public Drawable k(int i) {
        int resourceId;
        TypedArray typedArray = (TypedArray) this.g;
        return (!typedArray.hasValue(i) || (resourceId = typedArray.getResourceId(i, 0)) == 0) ? typedArray.getDrawable(i) : nd.a((Context) this.i, resourceId);
    }

    public Drawable l(int i) {
        int resourceId;
        Drawable drawableE;
        if (!((TypedArray) this.g).hasValue(i) || (resourceId = ((TypedArray) this.g).getResourceId(i, 0)) == 0) {
            return null;
        }
        fd fdVarA = fd.a();
        Context context = (Context) this.i;
        synchronized (fdVarA) {
            drawableE = fdVarA.a.e(context, resourceId, true);
        }
        return drawableE;
    }

    public Typeface m(int i, int i2, ae aeVar) throws Throwable {
        XmlPullParserException xmlPullParserException;
        IOException iOException;
        int resourceId = ((TypedArray) this.g).getResourceId(i, 0);
        if (resourceId != 0) {
            TypedValue typedValue = (TypedValue) this.h;
            if (typedValue == null) {
                typedValue = new TypedValue();
                this.h = typedValue;
            }
            Context context = (Context) this.i;
            int i3 = kn1.a;
            if (!context.isRestricted()) {
                Resources resources = context.getResources();
                resources.getValue(resourceId, typedValue, true);
                CharSequence charSequence = typedValue.string;
                if (charSequence == null) {
                    throw new Resources.NotFoundException("Resource \"" + resources.getResourceName(resourceId) + "\" (" + Integer.toHexString(resourceId) + ") is not a Font: " + typedValue);
                }
                String string = charSequence.toString();
                if (!string.startsWith("res/")) {
                    aeVar.a(-3);
                    return null;
                }
                int i4 = typedValue.assetCookie;
                vx0 vx0Var = za2.b;
                Typeface typeface = (Typeface) vx0Var.c(za2.b(resources, resourceId, string, i4, i2));
                byte b = 2;
                if (typeface != null) {
                    new Handler(Looper.getMainLooper()).post(new t5(aeVar, typeface, b));
                    return typeface;
                }
                try {
                    try {
                        if (!string.toLowerCase().endsWith(".xml")) {
                            int i5 = typedValue.assetCookie;
                            Typeface typefaceH = za2.a.h(context, resources, resourceId, string);
                            if (typefaceH != null) {
                                vx0Var.d(za2.b(resources, resourceId, string, i5, i2), typefaceH);
                            }
                            if (typefaceH != null) {
                                new Handler(Looper.getMainLooper()).post(new t5(aeVar, typefaceH, b));
                            } else {
                                aeVar.a(-3);
                            }
                            return typefaceH;
                        }
                        pa0 pa0VarD = sm.D(resources.getXml(resourceId), resources);
                        if (pa0VarD != null) {
                            return za2.a(context, pa0VarD, resources, resourceId, string, typedValue.assetCookie, i2, aeVar, true);
                        }
                        try {
                            Log.e("ResourcesCompat", "Failed to find font-family tag");
                            aeVar.a(-3);
                            return null;
                        } catch (IOException e) {
                            iOException = e;
                        } catch (XmlPullParserException e2) {
                            xmlPullParserException = e2;
                            Log.e("ResourcesCompat", "Failed to parse xml resource ".concat(string), xmlPullParserException);
                            aeVar.a(-3);
                            return null;
                        }
                    } catch (IOException e3) {
                        e = e3;
                        iOException = e;
                    } catch (XmlPullParserException e4) {
                        e = e4;
                        xmlPullParserException = e;
                        Log.e("ResourcesCompat", "Failed to parse xml resource ".concat(string), xmlPullParserException);
                        aeVar.a(-3);
                        return null;
                    }
                } catch (IOException e5) {
                    e = e5;
                } catch (XmlPullParserException e6) {
                    e = e6;
                }
                iOException = e;
                Log.e("ResourcesCompat", "Failed to read xml resource ".concat(string), iOException);
                aeVar.a(-3);
                return null;
            }
        }
        return null;
    }

    public up0 o() {
        up0 up0Var = (up0) this.h;
        if (up0Var != null) {
            return up0Var;
        }
        sm.L("keyboardActions");
        throw null;
    }

    public am0 p() {
        Matcher matcher = (Matcher) this.g;
        return za1.L(matcher.start(), matcher.end());
    }

    public long q() {
        return ((hm) this.i).f.d;
    }

    public boolean r(CharSequence charSequence, int i, int i2, eb2 eb2Var) {
        if ((eb2Var.c & 3) == 0) {
            ly lyVar = (ly) this.i;
            e01 e01VarB = eb2Var.b();
            int iA = e01VarB.a(8);
            if (iA != 0) {
                ((ByteBuffer) e01VarB.i).getShort(iA + e01VarB.f);
            }
            lyVar.getClass();
            ThreadLocal threadLocal = ly.b;
            if (threadLocal.get() == null) {
                threadLocal.set(new StringBuilder());
            }
            StringBuilder sb = (StringBuilder) threadLocal.get();
            sb.setLength(0);
            while (i < i2) {
                sb.append(charSequence.charAt(i));
                i++;
            }
            boolean zHasGlyph = lyVar.a.hasGlyph(sb.toString());
            int i3 = eb2Var.c & 4;
            eb2Var.c = zHasGlyph ? i3 | 2 : i3 | 1;
        }
        return (eb2Var.c & 3) == 2;
    }

    public boolean s() {
        return !(((yy1) ((p1) this.g).g).isEmpty() && ((yy1) ((p1) this.i).g).isEmpty() && ((yy1) ((p1) this.h).g).isEmpty());
    }

    public boolean t() {
        if (((wz1) this.g).getValue() != this.i) {
            return true;
        }
        ke keVar = (ke) this.h;
        return keVar != null && keVar.t();
    }

    public String toString() {
        switch (this.f) {
            case 13:
                String str = (String) this.i;
                String str2 = (String) this.h;
                StringBuilder sb = new StringBuilder("NavDeepLinkRequest{");
                Uri uri = (Uri) this.g;
                if (uri != null) {
                    sb.append(" uri=");
                    sb.append(String.valueOf(uri));
                }
                if (str2 != null) {
                    sb.append(" action=");
                    sb.append(str2);
                }
                if (str != null) {
                    sb.append(" mimetype=");
                    sb.append(str);
                }
                sb.append(" }");
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public ke u() {
        CharSequence charSequence = (CharSequence) this.h;
        Matcher matcher = (Matcher) this.g;
        int iEnd = matcher.end() + (matcher.end() == matcher.start() ? 1 : 0);
        if (iEnd > charSequence.length()) {
            return null;
        }
        Matcher matcher2 = matcher.pattern().matcher(charSequence);
        matcher2.getClass();
        return dw1.k(matcher2, iEnd, charSequence);
    }

    public Object w(CharSequence charSequence, int i, int i2, int i3, boolean z, j50 j50Var) {
        int i4;
        char c;
        m50 m50Var = new m50((g01) ((a4) this.h).h);
        int iCodePointAt = Character.codePointAt(charSequence, i);
        int i5 = 0;
        boolean zJ = true;
        int iCharCount = i;
        loop0: while (true) {
            i4 = iCharCount;
            while (true) {
                if (iCharCount < i2 && i5 < i3 && zJ) {
                    g01 g01Var = (g01) m50Var.c.a.get(iCodePointAt);
                    if (m50Var.a == 2) {
                        if (g01Var != null) {
                            m50Var.c = g01Var;
                            m50Var.f++;
                        } else {
                            if (iCodePointAt == 65038) {
                                m50Var.a();
                            } else if (iCodePointAt != 65039) {
                                g01 g01Var2 = m50Var.c;
                                if (g01Var2.b != null) {
                                    if (m50Var.f != 1) {
                                        m50Var.d = g01Var2;
                                        m50Var.a();
                                    } else if (m50Var.b()) {
                                        m50Var.d = m50Var.c;
                                        m50Var.a();
                                    } else {
                                        m50Var.a();
                                    }
                                    c = 3;
                                } else {
                                    m50Var.a();
                                }
                            }
                            c = 1;
                        }
                        c = 2;
                    } else if (g01Var == null) {
                        m50Var.a();
                        c = 1;
                    } else {
                        m50Var.a = (byte) 2;
                        m50Var.c = g01Var;
                        m50Var.f = 1;
                        c = 2;
                    }
                    m50Var.e = iCodePointAt;
                    if (c == 1) {
                        iCharCount = Character.charCount(Character.codePointAt(charSequence, i4)) + i4;
                        if (iCharCount >= i2) {
                            break;
                        }
                        iCodePointAt = Character.codePointAt(charSequence, iCharCount);
                        break;
                    }
                    if (c == 2) {
                        int iCharCount2 = Character.charCount(iCodePointAt) + iCharCount;
                        if (iCharCount2 < i2) {
                            iCodePointAt = Character.codePointAt(charSequence, iCharCount2);
                        }
                        iCharCount = iCharCount2;
                    } else if (c == 3) {
                        if (!z && r(charSequence, i4, iCharCount, m50Var.d.b)) {
                            break;
                        }
                        zJ = j50Var.j(charSequence, i4, iCharCount, m50Var.d.b);
                        i5++;
                        break;
                    }
                } else {
                    break loop0;
                }
            }
        }
        if (m50Var.a == 2 && m50Var.c.b != null && ((m50Var.f > 1 || m50Var.b()) && i5 < i3 && zJ && (z || !r(charSequence, i4, iCharCount, m50Var.c.b)))) {
            j50Var.j(charSequence, i4, iCharCount, m50Var.c.b);
        }
        return j50Var.a();
    }

    public void x() {
        ((TypedArray) this.g).recycle();
    }

    public boolean y(int i) {
        uy1 uy1Var;
        if (i == 7 || i == 2 || i == 6 || i == 5 || i == 3 || i == 4) {
            o();
        } else if (i != 1 && i != 0) {
            dk.t("invalid ImeAction");
            return false;
        }
        if (i == 6) {
            j90 j90Var = (j90) this.i;
            if (j90Var != null) {
                ((m90) j90Var).g(1, true);
                return true;
            }
            sm.L("focusManager");
            throw null;
        }
        if (i != 5) {
            if (i != 7 || (uy1Var = (uy1) this.g) == null) {
                return false;
            }
            ((qz) uy1Var).a();
            return true;
        }
        j90 j90Var2 = (j90) this.i;
        if (j90Var2 != null) {
            ((m90) j90Var2).g(2, true);
            return true;
        }
        sm.L("focusManager");
        throw null;
    }

    public void z(Object obj) {
        long jE = ec1.e();
        if (jE == a82.a) {
            this.i = obj;
            return;
        }
        synchronized (this.h) {
            x72 x72Var = (x72) ((AtomicReference) this.g).get();
            int iA = x72Var.a(jE);
            if (iA < 0) {
                ((AtomicReference) this.g).set(x72Var.b(jE, obj));
            } else {
                x72Var.c[iA] = obj;
            }
        }
    }

    public ke(hc hcVar, mg mgVar, w40 w40Var) {
        this.f = (byte) 16;
        w40Var.getClass();
        this.g = hcVar;
        this.h = mgVar;
        this.i = w40Var;
    }

    public ke(fl1 fl1Var) {
        this.f = (byte) 14;
        this.g = new rf(0);
        this.h = new mg((byte) 0);
        this.i = new k9((Object) this, (Object) fl1Var, (byte) 15);
    }

    public /* synthetic */ ke(Object obj, Object obj2, Object obj3, byte b) {
        this.f = b;
        this.g = obj;
        this.h = obj2;
        this.i = obj3;
    }

    public ke(uy1 uy1Var) {
        this.f = (byte) 9;
        this.g = uy1Var;
    }

    public ke(q4 q4Var) {
        this.f = (byte) 4;
        this.g = new AtomicInteger(0);
        this.h = new AtomicBoolean(false);
        this.i = new AtomicBoolean(false);
    }

    public ke(View view) {
        this.f = (byte) 8;
        this.g = view;
        this.h = to1.F(rt0.g, new g8(this, (byte) 7));
        this.i = new gh1(view);
    }

    public ke(hm hmVar) {
        this.f = (byte) 3;
        this.i = hmVar;
        this.g = new p1((Object) this, (byte) 5);
    }

    public ke(bq bqVar) {
        this.f = (byte) 11;
        this.i = new CopyOnWriteArrayList();
        this.g = new HashMap();
        this.h = bqVar;
    }

    public ke(Context context, TypedArray typedArray) {
        this.f = (byte) 20;
        this.i = context;
        this.g = typedArray;
    }

    public ke(Context context, LocationManager locationManager) {
        this.f = (byte) 21;
        this.h = new t8();
        this.i = context;
        this.g = locationManager;
    }

    public ke(Context context) {
        this.f = (byte) 0;
        this.i = context.getApplicationContext();
        this.h = new HashSet();
        this.g = new HashMap();
    }

    public ke(a4 a4Var, wg wgVar, ly lyVar, Set set) {
        this.f = (byte) 6;
        this.g = wgVar;
        this.h = a4Var;
        this.i = lyVar;
        if (set.isEmpty()) {
            return;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            int[] iArr = (int[]) it.next();
            String str = new String(iArr, 0, iArr.length);
            w(str, 0, str.length(), 1, true, new l50(str, (byte) 0));
        }
    }

    public ke(hb2 hb2Var, ke keVar) {
        this.f = (byte) 22;
        this.g = hb2Var;
        this.h = keVar;
        this.i = hb2Var.f;
    }

    public ke(kf2 kf2Var) {
        this.f = (byte) 24;
        p5.m((ic1[]) Arrays.copyOf(new ic1[0], 0));
        ww.b.getClass();
        this.g = kf2Var;
        this.h = "androidx.navigation.NavControllerViewModel";
        this.i = new u22(new ht1(this, (byte) 8));
    }

    public ke(Matcher matcher, CharSequence charSequence) {
        this.f = (byte) 10;
        this.g = matcher;
        this.h = charSequence;
        this.i = new sy0(this, (byte) 0);
    }
}
