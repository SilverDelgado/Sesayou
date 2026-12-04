package defpackage;

import android.graphics.Typeface;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.widget.TextView;
import java.lang.ref.WeakReference;
import java.text.BreakIterator;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class ae {
    public final /* synthetic */ byte a = 1;
    public int b;
    public int c;
    public Object d;
    public Object e;

    public ae(CharSequence charSequence, int i, Locale locale) {
        this.d = charSequence;
        if (charSequence.length() < 0) {
            lk0.a("input start index is outside the CharSequence");
        }
        if (i < 0 || i > charSequence.length()) {
            lk0.a("input end index is outside the CharSequence");
        }
        BreakIterator wordInstance = BreakIterator.getWordInstance(locale);
        this.e = wordInstance;
        this.b = Math.max(0, -50);
        this.c = Math.min(charSequence.length(), i + 50);
        wordInstance.setText(new gn(i, charSequence));
    }

    public void a(int i) {
        new Handler(Looper.getMainLooper()).post(new m4(this, i));
    }

    public void b(int i) {
        int i2 = this.b;
        int i3 = this.c;
        boolean z = false;
        if (i <= i3 && i2 <= i) {
            z = true;
        }
        if (z) {
            return;
        }
        lk0.a("Invalid offset: " + i + ". Valid range is [" + i2 + " , " + i3 + ']');
    }

    public int c() {
        ce0 ce0Var = (ce0) this.e;
        String str = (String) this.d;
        if (ce0Var == null) {
            return str.length();
        }
        return (ce0Var.b - ce0Var.b()) + (str.length() - (this.c - this.b));
    }

    public boolean d(int i) {
        CharSequence charSequence = (CharSequence) this.d;
        int i2 = this.b + 1;
        if (i > this.c || i2 > i) {
            return false;
        }
        if (!Character.isLetterOrDigit(Character.codePointBefore(charSequence, i))) {
            int i3 = i - 1;
            if (!Character.isSurrogate(charSequence.charAt(i3))) {
                if (!d50.d()) {
                    return false;
                }
                d50 d50VarA = d50.a();
                if (d50VarA.c() != 1 || d50VarA.b(i3, charSequence) == -1) {
                    return false;
                }
            }
        }
        return true;
    }

    public boolean e(int i) {
        int i2 = this.b + 1;
        if (i > this.c || i2 > i) {
            return false;
        }
        return ec1.l(Character.codePointBefore((CharSequence) this.d, i));
    }

    public boolean f(int i) {
        b(i);
        if (!((BreakIterator) this.e).isBoundary(i)) {
            return false;
        }
        if (h(i) && h(i - 1) && h(i + 1)) {
            return false;
        }
        return i <= 0 || i >= ((CharSequence) this.d).length() - 1 || !(g(i) || g(i + 1));
    }

    public boolean g(int i) {
        CharSequence charSequence = (CharSequence) this.d;
        int i2 = i - 1;
        Character.UnicodeBlock unicodeBlockOf = Character.UnicodeBlock.of(charSequence.charAt(i2));
        Character.UnicodeBlock unicodeBlock = Character.UnicodeBlock.HIRAGANA;
        if (sm.d(unicodeBlockOf, unicodeBlock) && sm.d(Character.UnicodeBlock.of(charSequence.charAt(i)), Character.UnicodeBlock.KATAKANA)) {
            return true;
        }
        return sm.d(Character.UnicodeBlock.of(charSequence.charAt(i)), unicodeBlock) && sm.d(Character.UnicodeBlock.of(charSequence.charAt(i2)), Character.UnicodeBlock.KATAKANA);
    }

    public boolean h(int i) {
        CharSequence charSequence = (CharSequence) this.d;
        int i2 = this.b;
        if (i >= this.c || i2 > i) {
            return false;
        }
        if (!Character.isLetterOrDigit(Character.codePointAt(charSequence, i)) && !Character.isSurrogate(charSequence.charAt(i))) {
            if (!d50.d()) {
                return false;
            }
            d50 d50VarA = d50.a();
            if (d50VarA.c() != 1 || d50VarA.b(i, charSequence) == -1) {
                return false;
            }
        }
        return true;
    }

    public boolean i(int i) {
        int i2 = this.b;
        if (i >= this.c || i2 > i) {
            return false;
        }
        return ec1.l(Character.codePointAt((CharSequence) this.d, i));
    }

    public int j(int i) {
        b(i);
        int iFollowing = ((BreakIterator) this.e).following(i);
        return (h(iFollowing + (-1)) && h(iFollowing) && !g(iFollowing)) ? j(iFollowing) : iFollowing;
    }

    public void k(Typeface typeface) {
        int i;
        if (Build.VERSION.SDK_INT >= 28 && (i = this.b) != -1) {
            typeface = Typeface.create(typeface, i, (this.c & 2) != 0);
        }
        be beVar = (be) this.e;
        WeakReference weakReference = (WeakReference) this.d;
        if (beVar.m) {
            beVar.l = typeface;
            TextView textView = (TextView) weakReference.get();
            if (textView != null) {
                textView.setTypeface(typeface, beVar.j);
            }
        }
    }

    public int l(int i) {
        b(i);
        int iPreceding = ((BreakIterator) this.e).preceding(i);
        return (h(iPreceding) && d(iPreceding) && !g(iPreceding)) ? l(iPreceding) : iPreceding;
    }

    public void m(int i, int i2, String str) {
        if (i > i2) {
            lk0.a("start index must be less than or equal to end index: " + i + " > " + i2);
        }
        if (i < 0) {
            lk0.a("start must be non-negative, but was " + i);
        }
        ce0 ce0Var = (ce0) this.e;
        if (ce0Var == null) {
            int iMax = Math.max(255, str.length() + 128);
            char[] cArr = new char[iMax];
            int iMin = Math.min(i, 64);
            int iMin2 = Math.min(((String) this.d).length() - i2, 64);
            String str2 = (String) this.d;
            int i3 = i - iMin;
            str2.getClass();
            str2.getChars(i3, i, cArr, 0);
            String str3 = (String) this.d;
            int i4 = iMax - iMin2;
            int i5 = iMin2 + i2;
            str3.getClass();
            str3.getChars(i2, i5, cArr, i4);
            str.getChars(0, str.length(), cArr, iMin);
            int length = str.length() + iMin;
            ce0 ce0Var2 = new ce0();
            ce0Var2.b = iMax;
            ce0Var2.e = cArr;
            ce0Var2.c = length;
            ce0Var2.d = i4;
            this.e = ce0Var2;
            this.b = i3;
            this.c = i5;
            return;
        }
        int i6 = this.b;
        int i7 = i - i6;
        int i8 = i2 - i6;
        if (i7 < 0 || i8 > ce0Var.b - ce0Var.b()) {
            this.d = toString();
            this.e = null;
            this.b = -1;
            this.c = -1;
            m(i, i2, str);
            return;
        }
        int length2 = str.length() - (i8 - i7);
        if (length2 > ce0Var.b()) {
            int iB = length2 - ce0Var.b();
            int i9 = ce0Var.b;
            do {
                i9 *= 2;
            } while (i9 - ce0Var.b < iB);
            char[] cArr2 = new char[i9];
            System.arraycopy((char[]) ce0Var.e, 0, cArr2, 0, ce0Var.c);
            int i10 = ce0Var.b;
            int i11 = ce0Var.d;
            int i12 = i10 - i11;
            int i13 = i9 - i12;
            System.arraycopy((char[]) ce0Var.e, i11, cArr2, i13, (i12 + i11) - i11);
            ce0Var.e = cArr2;
            ce0Var.b = i9;
            ce0Var.d = i13;
        }
        int i14 = ce0Var.c;
        if (i7 < i14 && i8 <= i14) {
            int i15 = i14 - i8;
            char[] cArr3 = (char[]) ce0Var.e;
            System.arraycopy(cArr3, i8, cArr3, ce0Var.d - i15, i15);
            ce0Var.c = i7;
            ce0Var.d -= i15;
        } else if (i7 >= i14 || i8 < i14) {
            int iB2 = ce0Var.b() + i7;
            int iB3 = ce0Var.b() + i8;
            int i16 = ce0Var.d;
            int i17 = iB2 - i16;
            char[] cArr4 = (char[]) ce0Var.e;
            System.arraycopy(cArr4, i16, cArr4, ce0Var.c, i17);
            i7 = ce0Var.c + i17;
            ce0Var.c = i7;
            ce0Var.d = iB3;
        } else {
            ce0Var.d = ce0Var.b() + i8;
            ce0Var.c = i7;
        }
        str.getChars(0, str.length(), (char[]) ce0Var.e, i7);
        ce0Var.c = str.length() + ce0Var.c;
    }

    public String toString() {
        switch (this.a) {
            case 1:
                ce0 ce0Var = (ce0) this.e;
                String str = (String) this.d;
                if (ce0Var == null) {
                    return str;
                }
                StringBuilder sb = new StringBuilder();
                sb.append((CharSequence) str, 0, this.b);
                sb.append((char[]) ce0Var.e, 0, ce0Var.c);
                char[] cArr = (char[]) ce0Var.e;
                int i = ce0Var.d;
                sb.append(cArr, i, ce0Var.b - i);
                String str2 = (String) this.d;
                sb.append((CharSequence) str2, this.c, str2.length());
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public /* synthetic */ ae() {
    }

    public ae(be beVar, int i, int i2, WeakReference weakReference) {
        this.e = beVar;
        this.b = i;
        this.c = i2;
        this.d = weakReference;
    }
}
