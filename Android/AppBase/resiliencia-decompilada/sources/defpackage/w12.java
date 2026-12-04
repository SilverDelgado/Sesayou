package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.SubMenu;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class w12 extends MenuInflater {
    public static final Class[] e;
    public static final Class[] f;
    public final Object[] a;
    public final Object[] b;
    public final Context c;
    public Object d;

    static {
        Class[] clsArr = {Context.class};
        e = clsArr;
        f = clsArr;
    }

    public w12(Context context) {
        super(context);
        this.c = context;
        Object[] objArr = {context};
        this.a = objArr;
        this.b = objArr;
    }

    public static Object a(Object obj) {
        return (!(obj instanceof Activity) && (obj instanceof ContextWrapper)) ? a(((ContextWrapper) obj).getBaseContext()) : obj;
    }

    /* JADX WARN: Code duplicated, block: B:86:0x022d  */
    public final void b(XmlPullParser xmlPullParser, AttributeSet attributeSet, Menu menu) throws XmlPullParserException, IOException {
        int i;
        ColorStateList colorStateList;
        int resourceId;
        v12 v12Var = new v12(this, menu);
        int eventType = xmlPullParser.getEventType();
        do {
            i = 2;
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                if (!name.equals("menu")) {
                    throw new RuntimeException("Expecting menu, got ".concat(name));
                }
                eventType = xmlPullParser.next();
                break;
            }
            eventType = xmlPullParser.next();
        } while (eventType != 1);
        boolean z = false;
        boolean z2 = false;
        String str = null;
        while (!z) {
            if (eventType == 1) {
                throw new RuntimeException("Unexpected end of document");
            }
            Menu menu2 = v12Var.a;
            if (eventType == i) {
                if (!z2) {
                    String name2 = xmlPullParser.getName();
                    boolean zEquals = name2.equals("group");
                    Context context = this.c;
                    if (zEquals) {
                        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, kk1.p);
                        v12Var.b = typedArrayObtainStyledAttributes.getResourceId(1, 0);
                        v12Var.c = typedArrayObtainStyledAttributes.getInt(3, 0);
                        v12Var.d = typedArrayObtainStyledAttributes.getInt(4, 0);
                        v12Var.e = typedArrayObtainStyledAttributes.getInt(5, 0);
                        v12Var.f = typedArrayObtainStyledAttributes.getBoolean(2, true);
                        v12Var.g = typedArrayObtainStyledAttributes.getBoolean(0, true);
                        typedArrayObtainStyledAttributes.recycle();
                    } else if (name2.equals("item")) {
                        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, kk1.q);
                        v12Var.i = typedArrayObtainStyledAttributes2.getResourceId(2, 0);
                        v12Var.j = (typedArrayObtainStyledAttributes2.getInt(5, v12Var.c) & (-65536)) | (typedArrayObtainStyledAttributes2.getInt(6, v12Var.d) & 65535);
                        v12Var.k = typedArrayObtainStyledAttributes2.getText(7);
                        v12Var.l = typedArrayObtainStyledAttributes2.getText(8);
                        v12Var.m = typedArrayObtainStyledAttributes2.getResourceId(0, 0);
                        String string = typedArrayObtainStyledAttributes2.getString(9);
                        v12Var.n = string == null ? (char) 0 : string.charAt(0);
                        v12Var.o = typedArrayObtainStyledAttributes2.getInt(16, 4096);
                        String string2 = typedArrayObtainStyledAttributes2.getString(10);
                        v12Var.p = string2 == null ? (char) 0 : string2.charAt(0);
                        v12Var.q = typedArrayObtainStyledAttributes2.getInt(20, 4096);
                        if (typedArrayObtainStyledAttributes2.hasValue(11)) {
                            v12Var.r = typedArrayObtainStyledAttributes2.getBoolean(11, false) ? 1 : 0;
                        } else {
                            v12Var.r = v12Var.e;
                        }
                        v12Var.s = typedArrayObtainStyledAttributes2.getBoolean(3, false);
                        v12Var.t = typedArrayObtainStyledAttributes2.getBoolean(4, v12Var.f);
                        v12Var.u = typedArrayObtainStyledAttributes2.getBoolean(1, v12Var.g);
                        v12Var.v = typedArrayObtainStyledAttributes2.getInt(21, -1);
                        v12Var.y = typedArrayObtainStyledAttributes2.getString(12);
                        v12Var.w = typedArrayObtainStyledAttributes2.getResourceId(13, 0);
                        v12Var.x = typedArrayObtainStyledAttributes2.getString(15);
                        String string3 = typedArrayObtainStyledAttributes2.getString(14);
                        boolean z3 = string3 != null;
                        if (z3 && v12Var.w == 0 && v12Var.x == null) {
                            v12Var.z = (qz0) v12Var.a(string3, f, this.b);
                        } else {
                            if (z3) {
                                Log.w("SupportMenuInflater", "Ignoring attribute 'actionProviderClass'. Action view already specified.");
                            }
                            v12Var.z = null;
                        }
                        v12Var.A = typedArrayObtainStyledAttributes2.getText(17);
                        v12Var.B = typedArrayObtainStyledAttributes2.getText(22);
                        if (typedArrayObtainStyledAttributes2.hasValue(19)) {
                            v12Var.D = c40.b(typedArrayObtainStyledAttributes2.getInt(19, -1), v12Var.D);
                        } else {
                            v12Var.D = null;
                        }
                        if (typedArrayObtainStyledAttributes2.hasValue(18)) {
                            if (!typedArrayObtainStyledAttributes2.hasValue(18) || (resourceId = typedArrayObtainStyledAttributes2.getResourceId(18, 0)) == 0) {
                                colorStateList = typedArrayObtainStyledAttributes2.getColorStateList(18);
                            } else {
                                int i2 = nd.a;
                                colorStateList = context.getColorStateList(resourceId);
                                if (colorStateList == null) {
                                    colorStateList = typedArrayObtainStyledAttributes2.getColorStateList(18);
                                }
                            }
                            v12Var.C = colorStateList;
                        } else {
                            v12Var.C = null;
                        }
                        typedArrayObtainStyledAttributes2.recycle();
                        v12Var.h = false;
                        xmlPullParser = xmlPullParser;
                    } else if (name2.equals("menu")) {
                        v12Var.h = true;
                        SubMenu subMenuAddSubMenu = menu2.addSubMenu(v12Var.b, v12Var.i, v12Var.j, v12Var.k);
                        v12Var.b(subMenuAddSubMenu.getItem());
                        xmlPullParser = xmlPullParser;
                        b(xmlPullParser, attributeSet, subMenuAddSubMenu);
                    } else {
                        xmlPullParser = xmlPullParser;
                        str = name2;
                        z2 = true;
                    }
                }
                z = z;
            } else if (eventType != 3) {
                z = z;
            } else {
                String name3 = xmlPullParser.getName();
                if (z2 && name3.equals(str)) {
                    xmlPullParser = xmlPullParser;
                    z2 = false;
                    str = null;
                } else {
                    if (name3.equals("group")) {
                        v12Var.b = 0;
                        v12Var.c = 0;
                        v12Var.d = 0;
                        v12Var.e = 0;
                        v12Var.f = true;
                        v12Var.g = true;
                    } else if (name3.equals("item")) {
                        if (!v12Var.h) {
                            qz0 qz0Var = v12Var.z;
                            if (qz0Var == null || !qz0Var.a.hasSubMenu()) {
                                v12Var.h = true;
                                v12Var.b(menu2.add(v12Var.b, v12Var.i, v12Var.j, v12Var.k));
                            } else {
                                v12Var.h = true;
                                v12Var.b(menu2.addSubMenu(v12Var.b, v12Var.i, v12Var.j, v12Var.k).getItem());
                            }
                        }
                    } else if (name3.equals("menu")) {
                        z = true;
                    }
                    z = z;
                }
            }
            eventType = xmlPullParser.next();
            i = 2;
            z = z;
            z2 = z2;
        }
    }

    @Override // android.view.MenuInflater
    public final void inflate(int i, Menu menu) {
        if (!(menu instanceof mz0)) {
            super.inflate(i, menu);
            return;
        }
        XmlResourceParser layout = null;
        try {
            try {
                try {
                    layout = this.c.getResources().getLayout(i);
                    b(layout, Xml.asAttributeSet(layout), menu);
                    layout.close();
                } catch (IOException e2) {
                    throw new InflateException("Error inflating menu XML", e2);
                }
            } catch (XmlPullParserException e3) {
                throw new InflateException("Error inflating menu XML", e3);
            }
        } catch (Throwable th) {
            if (layout != null) {
                layout.close();
            }
            throw th;
        }
    }
}
