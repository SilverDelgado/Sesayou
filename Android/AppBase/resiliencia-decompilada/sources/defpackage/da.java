package defpackage;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Shader;
import android.util.Log;
import android.util.TypedValue;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class da {
    public final XmlPullParser a;
    public int b = 0;
    public final b3 c;

    public da(XmlResourceParser xmlResourceParser) {
        this.a = xmlResourceParser;
        b3 b3Var = new b3();
        b3Var.b = new float[64];
        this.c = b3Var;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x003e  */
    public final m3 a(TypedArray typedArray, Resources.Theme theme, String str, int i) {
        m3 m3Var;
        if (ab1.l(this.a, str)) {
            TypedValue typedValue = new TypedValue();
            typedArray.getValue(i, typedValue);
            int i2 = typedValue.type;
            if (i2 < 28 || i2 > 31) {
                try {
                    m3Var = m3.d(typedArray.getResources(), typedArray.getResourceId(i, 0), theme);
                } catch (Exception e) {
                    Log.e("ComplexColorCompat", "Failed to inflate ComplexColor.", e);
                    m3Var = null;
                }
                if (m3Var == null) {
                    m3Var = new m3((Shader) null, 0);
                }
            } else {
                m3Var = new m3((Shader) null, typedValue.data);
            }
        } else {
            m3Var = new m3((Shader) null, 0);
        }
        c(typedArray.getChangingConfigurations());
        return m3Var;
    }

    public final float b(TypedArray typedArray, String str, int i, float f) {
        if (ab1.l(this.a, str)) {
            f = typedArray.getFloat(i, f);
        }
        c(typedArray.getChangingConfigurations());
        return f;
    }

    public final void c(int i) {
        this.b = i | this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof da)) {
            return false;
        }
        da daVar = (da) obj;
        return sm.d(this.a, daVar.a) && this.b == daVar.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AndroidVectorParser(xmlParser=");
        sb.append(this.a);
        sb.append(", config=");
        return hz1.o(sb, this.b, ')');
    }
}
