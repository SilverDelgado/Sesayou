package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public class gs {
    public boolean a;
    public Object b;

    public gs(m3 m3Var) {
        this.b = m3Var;
        this.a = true;
    }

    public void a() {
        this.a = false;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object b(long j, long j2, hv hvVar) {
        hs1 hs1Var;
        long jD;
        if (hvVar instanceof hs1) {
            hs1Var = (hs1) hvVar;
            int i = hs1Var.l;
            if ((i & Integer.MIN_VALUE) != 0) {
                hs1Var.l = i - Integer.MIN_VALUE;
            } else {
                hs1Var = new hs1(this, hvVar);
            }
        } else {
            hs1Var = new hs1(this, hvVar);
        }
        Object objA = hs1Var.j;
        int i2 = hs1Var.l;
        if (i2 == 0) {
            oa1.s(objA);
            jD = 0;
            if (this.a) {
                us1 us1Var = (us1) this.b;
                if (!us1Var.i) {
                    hs1Var.i = j2;
                    hs1Var.l = 1;
                    objA = us1Var.a(j2, hs1Var);
                    sw swVar = sw.f;
                    if (objA == swVar) {
                        return swVar;
                    }
                }
                jD = ce2.d(j2, jD);
            }
            return new ce2(jD);
        }
        if (i2 != 1) {
            dk.t("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        j2 = hs1Var.i;
        oa1.s(objA);
        jD = ((ce2) objA).a;
        jD = ce2.d(j2, jD);
        return new ce2(jD);
    }

    public void c(byte b) {
        ((m3) this.b).n(String.valueOf(b));
    }

    public void d(char c) {
        m3 m3Var = (m3) this.b;
        m3Var.f(m3Var.b, 1);
        char[] cArr = (char[]) m3Var.c;
        int i = m3Var.b;
        m3Var.b = i + 1;
        cArr[i] = c;
    }

    public void e(int i) {
        ((m3) this.b).n(String.valueOf(i));
    }

    public void f(long j) {
        ((m3) this.b).n(String.valueOf(j));
    }

    public void g(short s) {
        ((m3) this.b).n(String.valueOf(s));
    }

    public void h(String str) {
        byte b;
        str.getClass();
        m3 m3Var = (m3) this.b;
        m3Var.f(m3Var.b, str.length() + 2);
        char[] cArr = (char[]) m3Var.c;
        int i = m3Var.b;
        int i2 = i + 1;
        cArr[i] = '\"';
        int length = str.length();
        str.getChars(0, length, cArr, i2);
        int i3 = length + i2;
        int i4 = i2;
        while (i4 < i3) {
            char c = cArr[i4];
            byte[] bArr = n02.b;
            if (c < bArr.length && bArr[c] != 0) {
                int length2 = str.length();
                for (int i5 = i4 - i2; i5 < length2; i5++) {
                    m3Var.f(i4, 2);
                    char cCharAt = str.charAt(i5);
                    byte[] bArr2 = n02.b;
                    if (cCharAt >= bArr2.length || (b = bArr2[cCharAt]) == 0) {
                        int i6 = i4 + 1;
                        ((char[]) m3Var.c)[i4] = cCharAt;
                        i4 = i6;
                    } else if (b == 1) {
                        String str2 = n02.a[cCharAt];
                        str2.getClass();
                        m3Var.f(i4, str2.length());
                        str2.getChars(0, str2.length(), (char[]) m3Var.c, i4);
                        int length3 = str2.length() + i4;
                        m3Var.b = length3;
                        i4 = length3;
                    } else {
                        char[] cArr2 = (char[]) m3Var.c;
                        cArr2[i4] = '\\';
                        cArr2[i4 + 1] = (char) b;
                        i4 += 2;
                        m3Var.b = i4;
                    }
                }
                m3Var.f(i4, 1);
                ((char[]) m3Var.c)[i4] = '\"';
                m3Var.b = i4 + 1;
                return;
            }
            i4++;
        }
        cArr[i3] = '\"';
        m3Var.b = i3 + 1;
    }

    public gs(String str, boolean z) {
        this.a = z;
        this.b = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public gs(ea2 ea2Var, int i) {
        this.b = ea2Var;
        this.a = i;
    }

    public void i() {
    }

    public void j() {
    }
}
