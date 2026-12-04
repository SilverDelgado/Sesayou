package defpackage;

import java.io.Closeable;
import java.io.InterruptedIOException;
import java.net.Socket;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class cd2 {
    public static final byte[] a;
    public static final gg0 b = np0.C(new String[0]);
    public static final cl1 c;
    public static final sa1 d;
    public static final dm1 e;
    public static final String f;

    static {
        byte[] bArr = new byte[0];
        a = bArr;
        ek ekVar = new ek();
        ekVar.T(0, bArr);
        c = new cl1(null, 0L, ekVar, (byte) 1);
        b(0L, 0L, 0L);
        el elVar = el.i;
        el[] elVarArr = {wg.e("efbbbf"), wg.e("feff"), wg.e("fffe"), wg.e("0000ffff"), wg.e("ffff0000")};
        ArrayList arrayList = new ArrayList(new xe(elVarArr, false));
        if (arrayList.size() > 1) {
            Collections.sort(arrayList);
        }
        ArrayList arrayList2 = new ArrayList(5);
        for (int i = 0; i < 5; i++) {
            el elVar2 = elVarArr[i];
            arrayList2.add(-1);
        }
        Integer[] numArr = (Integer[]) arrayList2.toArray(new Integer[0]);
        ArrayList arrayListF = d91.F(Arrays.copyOf(numArr, numArr.length));
        int i2 = 0;
        int i3 = 0;
        while (i2 < 5) {
            arrayListF.set(d91.l(arrayList, elVarArr[i2]), Integer.valueOf(i3));
            i2++;
            i3++;
        }
        if (((el) arrayList.get(0)).a() <= 0) {
            dk.i("the empty byte string is not a supported option");
            return;
        }
        int i4 = 0;
        while (i4 < arrayList.size()) {
            el elVar3 = (el) arrayList.get(i4);
            int i5 = i4 + 1;
            int i6 = i5;
            while (i6 < arrayList.size()) {
                el elVar4 = (el) arrayList.get(i6);
                elVar4.getClass();
                elVar3.getClass();
                if (!elVar4.f(elVar3, elVar3.a())) {
                    break;
                }
                if (elVar4.a() == elVar3.a()) {
                    h81.p(elVar4, "duplicate option: ");
                    return;
                } else if (((Number) arrayListF.get(i6)).intValue() > ((Number) arrayListF.get(i4)).intValue()) {
                    arrayList.remove(i6);
                    arrayListF.remove(i6);
                } else {
                    i6++;
                }
            }
            i4 = i5;
        }
        ek ekVar2 = new ek();
        ra1.c(0L, ekVar2, 0, arrayList, 0, arrayList.size(), arrayListF);
        int[] iArr = new int[(int) (ekVar2.g / 4)];
        int i7 = 0;
        while (!ekVar2.v()) {
            iArr[i7] = ekVar2.readInt();
            i7++;
        }
        d = new sa1((el[]) Arrays.copyOf(elVarArr, 5), iArr);
        TimeZone.getTimeZone("GMT").getClass();
        e = new dm1("([0-9a-fA-F]*:[0-9a-fA-F:.]*)|([\\d.]+)");
        String name = i81.class.getName();
        if (name.startsWith("okhttp3.")) {
            name = name.substring("okhttp3.".length());
        }
        if (p02.K(name, "Client")) {
            name = name.substring(0, name.length() - "Client".length());
        }
        f = name;
    }

    public static final boolean a(ii0 ii0Var, ii0 ii0Var2) {
        ii0Var.getClass();
        return sm.d(ii0Var.d, ii0Var2.d) && ii0Var.e == ii0Var2.e && sm.d(ii0Var.a, ii0Var2.a);
    }

    public static final void b(long j, long j2, long j3) {
        if ((j2 | j3) < 0 || j2 > j || j - j2 < j3) {
            throw new ArrayIndexOutOfBoundsException();
        }
    }

    public static final void c(Closeable closeable) {
        closeable.getClass();
        try {
            closeable.close();
        } catch (RuntimeException e2) {
            throw e2;
        } catch (Exception unused) {
        }
    }

    public static final void d(Socket socket) {
        socket.getClass();
        try {
            socket.close();
        } catch (AssertionError e2) {
            throw e2;
        } catch (RuntimeException e3) {
            if (!sm.d(e3.getMessage(), "bio == null")) {
                throw e3;
            }
        } catch (Exception unused) {
        }
    }

    public static final int e(int i, int i2, String str, String str2) {
        str.getClass();
        while (i < i2) {
            if (p02.I(str2, str.charAt(i))) {
                return i;
            }
            i++;
        }
        return i2;
    }

    public static final int f(String str, char c2, int i, int i2) {
        str.getClass();
        while (i < i2) {
            if (str.charAt(i) == c2) {
                return i;
            }
            i++;
        }
        return i2;
    }

    public static final String g(String str, Object... objArr) {
        Locale locale = Locale.US;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        return String.format(locale, str, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
    }

    public static final boolean h(String[] strArr, String[] strArr2, Comparator comparator) {
        strArr.getClass();
        if (strArr.length != 0 && strArr2 != null && strArr2.length != 0) {
            for (String str : strArr) {
                int i = 0;
                while (true) {
                    if (i < strArr2.length) {
                        int i2 = i + 1;
                        try {
                            if (comparator.compare(str, strArr2[i]) == 0) {
                                return true;
                            }
                            i = i2;
                        } catch (ArrayIndexOutOfBoundsException e2) {
                            h81.h(e2.getMessage());
                            return false;
                        }
                    }
                }
            }
        }
        return false;
    }

    public static final long i(nn1 nn1Var) {
        String strA = nn1Var.k.a("Content-Length");
        if (strA == null) {
            return -1L;
        }
        try {
            return Long.parseLong(strA);
        } catch (NumberFormatException unused) {
            return -1L;
        }
    }

    public static final List j(Object... objArr) {
        Object[] objArr2 = (Object[]) objArr.clone();
        List listUnmodifiableList = Collections.unmodifiableList(d91.D(Arrays.copyOf(objArr2, objArr2.length)));
        listUnmodifiableList.getClass();
        return listUnmodifiableList;
    }

    public static final String[] k(String[] strArr, String[] strArr2, Comparator comparator) {
        strArr2.getClass();
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            for (String str2 : strArr2) {
                if (comparator.compare(str, str2) == 0) {
                    arrayList.add(str);
                    break;
                }
            }
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    public static final boolean l(String str) {
        str.getClass();
        return str.equalsIgnoreCase("Authorization") || str.equalsIgnoreCase("Cookie") || str.equalsIgnoreCase("Proxy-Authorization") || str.equalsIgnoreCase("Set-Cookie");
    }

    public static final int m(char c2) {
        if ('0' <= c2 && c2 < ':') {
            return c2 - '0';
        }
        if ('a' <= c2 && c2 < 'g') {
            return c2 - 'W';
        }
        if ('A' > c2 || c2 >= 'G') {
            return -1;
        }
        return c2 - '7';
    }

    public static final Charset n(mk mkVar, Charset charset) {
        mkVar.getClass();
        charset.getClass();
        int iE = mkVar.E(d);
        if (iE == -1) {
            return charset;
        }
        if (iE == 0) {
            Charset charset2 = StandardCharsets.UTF_8;
            charset2.getClass();
            return charset2;
        }
        if (iE == 1) {
            Charset charset3 = StandardCharsets.UTF_16BE;
            charset3.getClass();
            return charset3;
        }
        if (iE == 2) {
            Charset charset4 = StandardCharsets.UTF_16LE;
            charset4.getClass();
            return charset4;
        }
        if (iE == 3) {
            Charset charset5 = in.a;
            Charset charset6 = in.c;
            if (charset6 != null) {
                return charset6;
            }
            Charset charsetForName = Charset.forName("UTF-32BE");
            charsetForName.getClass();
            in.c = charsetForName;
            return charsetForName;
        }
        if (iE != 4) {
            throw new AssertionError();
        }
        Charset charset7 = in.a;
        Charset charset8 = in.b;
        if (charset8 != null) {
            return charset8;
        }
        Charset charsetForName2 = Charset.forName("UTF-32LE");
        charsetForName2.getClass();
        in.b = charsetForName2;
        return charsetForName2;
    }

    public static final int o(mk mkVar) {
        return (mkVar.readByte() & 255) | ((mkVar.readByte() & 255) << 16) | ((mkVar.readByte() & 255) << 8);
    }

    public static final boolean p(zy1 zy1Var, int i) {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        timeUnit.getClass();
        long jNanoTime = System.nanoTime();
        long jC = zy1Var.a().e() ? zy1Var.a().c() - jNanoTime : Long.MAX_VALUE;
        zy1Var.a().d(Math.min(jC, timeUnit.toNanos(i)) + jNanoTime);
        try {
            ek ekVar = new ek();
            while (zy1Var.x(ekVar, 8192L) != -1) {
                ekVar.p();
            }
            if (jC == Long.MAX_VALUE) {
                zy1Var.a().a();
                return true;
            }
            zy1Var.a().d(jNanoTime + jC);
            return true;
        } catch (InterruptedIOException unused) {
            if (jC == Long.MAX_VALUE) {
                zy1Var.a().a();
                return false;
            }
            zy1Var.a().d(jNanoTime + jC);
            return false;
        } catch (Throwable th) {
            if (jC == Long.MAX_VALUE) {
                zy1Var.a().a();
            } else {
                zy1Var.a().d(jNanoTime + jC);
            }
            throw th;
        }
    }

    public static final gg0 q(List list) {
        ArrayList arrayList = new ArrayList(20);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            dg0 dg0Var = (dg0) it.next();
            el elVar = dg0Var.a;
            el elVar2 = dg0Var.b;
            String strH = elVar.h();
            String strH2 = elVar2.h();
            arrayList.add(strH);
            arrayList.add(p02.W(strH2).toString());
        }
        return new gg0((String[]) arrayList.toArray(new String[0]));
    }

    public static final String r(ii0 ii0Var, boolean z) {
        int i;
        ii0Var.getClass();
        int i2 = ii0Var.e;
        String strL = ii0Var.d;
        if (p02.J(strL, ":")) {
            strL = hz1.l("[", strL, ']');
        }
        if (!z) {
            String str = ii0Var.a;
            str.getClass();
            if (str.equals("http")) {
                i = 80;
            } else {
                i = str.equals("https") ? 443 : -1;
            }
            if (i2 == i) {
                return strL;
            }
        }
        return strL + ':' + i2;
    }

    public static final List s(List list) {
        List listUnmodifiableList = Collections.unmodifiableList(new ArrayList(list));
        listUnmodifiableList.getClass();
        return listUnmodifiableList;
    }

    public static final int t(String str, int i) {
        if (str != null) {
            try {
                long j = Long.parseLong(str);
                if (j > 2147483647L) {
                    return Integer.MAX_VALUE;
                }
                if (j < 0) {
                    return 0;
                }
                return (int) j;
            } catch (NumberFormatException unused) {
            }
        }
        return i;
    }
}
