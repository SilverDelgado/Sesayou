package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class ea2 {
    public static final ea2 e = new ea2(0, 0, new Object[0], null);
    public int a;
    public int b;
    public final sw0 c;
    public Object[] d;

    public ea2(int i, int i2, Object[] objArr, sw0 sw0Var) {
        this.a = i;
        this.b = i2;
        this.c = sw0Var;
        this.d = objArr;
    }

    public static ea2 j(int i, Object obj, Object obj2, int i2, Object obj3, Object obj4, int i3, sw0 sw0Var) {
        if (i3 > 30) {
            return new ea2(0, 0, new Object[]{obj, obj2, obj3, obj4}, sw0Var);
        }
        int iJ = ra1.j(i, i3);
        int iJ2 = ra1.j(i2, i3);
        if (iJ != iJ2) {
            return new ea2((1 << iJ) | (1 << iJ2), 0, iJ < iJ2 ? new Object[]{obj, obj2, obj3, obj4} : new Object[]{obj3, obj4, obj, obj2}, sw0Var);
        }
        return new ea2(0, 1 << iJ, new Object[]{j(i, obj, obj2, i2, obj3, obj4, i3 + 5, sw0Var)}, sw0Var);
    }

    public final Object[] a(int i, int i2, int i3, Object obj, Object obj2, int i4, sw0 sw0Var) {
        Object obj3 = this.d[i];
        ea2 ea2VarJ = j(obj3 != null ? obj3.hashCode() : 0, obj3, x(i), i3, obj, obj2, i4 + 5, sw0Var);
        int iT = t(i2);
        int i5 = iT + 1;
        Object[] objArr = this.d;
        Object[] objArr2 = new Object[objArr.length - 1];
        kf.e0(objArr, objArr2, 0, i, 6);
        kf.c0(objArr, objArr2, i, i + 2, i5);
        objArr2[iT - 1] = ea2VarJ;
        kf.c0(objArr, objArr2, iT, i5, objArr.length);
        return objArr2;
    }

    public final int b() {
        if (this.b == 0) {
            return this.d.length / 2;
        }
        int iBitCount = Integer.bitCount(this.a);
        int length = this.d.length;
        for (int i = iBitCount * 2; i < length; i++) {
            iBitCount += s(i).b();
        }
        return iBitCount;
    }

    public final boolean c(Object obj) {
        yl0 yl0VarJ = za1.J(za1.L(0, this.d.length), 2);
        int i = yl0VarJ.f;
        int i2 = yl0VarJ.g;
        int i3 = yl0VarJ.h;
        if ((i3 > 0 && i <= i2) || (i3 < 0 && i2 <= i)) {
            while (!sm.d(obj, this.d[i])) {
                if (i != i2) {
                    i += i3;
                }
            }
            return true;
        }
        return false;
    }

    public final boolean d(int i, int i2, Object obj) {
        int iJ = 1 << ra1.j(i, i2);
        if (h(iJ)) {
            return sm.d(obj, this.d[f(iJ)]);
        }
        if (!i(iJ)) {
            return false;
        }
        ea2 ea2VarS = s(t(iJ));
        return i2 == 30 ? ea2VarS.c(obj) : ea2VarS.d(i, i2 + 5, obj);
    }

    public final boolean e(ea2 ea2Var) {
        if (this == ea2Var) {
            return true;
        }
        if (this.b == ea2Var.b && this.a == ea2Var.a) {
            int length = this.d.length;
            for (int i = 0; i < length; i++) {
                if (this.d[i] == ea2Var.d[i]) {
                }
            }
            return true;
        }
        return false;
    }

    public final int f(int i) {
        return Integer.bitCount(this.a & (i - 1)) * 2;
    }

    public final Object g(int i, int i2, Object obj) {
        int iJ = 1 << ra1.j(i, i2);
        if (h(iJ)) {
            int iF = f(iJ);
            if (sm.d(obj, this.d[iF])) {
                return x(iF);
            }
            return null;
        }
        if (!i(iJ)) {
            return null;
        }
        ea2 ea2VarS = s(t(iJ));
        if (i2 != 30) {
            return ea2VarS.g(i, i2 + 5, obj);
        }
        yl0 yl0VarJ = za1.J(za1.L(0, ea2VarS.d.length), 2);
        int i3 = yl0VarJ.f;
        int i4 = yl0VarJ.g;
        int i5 = yl0VarJ.h;
        if ((i5 <= 0 || i3 > i4) && (i5 >= 0 || i4 > i3)) {
            return null;
        }
        while (!sm.d(obj, ea2VarS.d[i3])) {
            if (i3 == i4) {
                return null;
            }
            i3 += i5;
        }
        return ea2VarS.x(i3);
    }

    public final boolean h(int i) {
        return (this.a & i) != 0;
    }

    public final boolean i(int i) {
        return (this.b & i) != 0;
    }

    public final ea2 k(int i, we1 we1Var) {
        we1Var.e(we1Var.j - 1);
        we1Var.h = x(i);
        Object[] objArr = this.d;
        if (objArr.length == 2) {
            return null;
        }
        if (this.c != we1Var.f) {
            return new ea2(0, 0, ra1.n(i, objArr), we1Var.f);
        }
        this.d = ra1.n(i, objArr);
        return this;
    }

    public final ea2 l(int i, Object obj, Object obj2, int i2, we1 we1Var) {
        we1 we1Var2;
        ea2 ea2VarL;
        int iJ = 1 << ra1.j(i, i2);
        boolean zH = h(iJ);
        sw0 sw0Var = this.c;
        if (zH) {
            int iF = f(iJ);
            if (!sm.d(obj, this.d[iF])) {
                we1Var.e(we1Var.j + 1);
                sw0 sw0Var2 = we1Var.f;
                if (sw0Var != sw0Var2) {
                    return new ea2(this.a ^ iJ, this.b | iJ, a(iF, iJ, i, obj, obj2, i2, sw0Var2), sw0Var2);
                }
                this.d = a(iF, iJ, i, obj, obj2, i2, sw0Var2);
                this.a ^= iJ;
                this.b |= iJ;
                return this;
            }
            we1Var.h = x(iF);
            if (x(iF) == obj2) {
                return this;
            }
            if (sw0Var == we1Var.f) {
                this.d[iF + 1] = obj2;
                return this;
            }
            we1Var.i++;
            Object[] objArr = this.d;
            Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
            objArrCopyOf[iF + 1] = obj2;
            return new ea2(this.a, this.b, objArrCopyOf, we1Var.f);
        }
        if (!i(iJ)) {
            we1Var.e(we1Var.j + 1);
            sw0 sw0Var3 = we1Var.f;
            int iF2 = f(iJ);
            Object[] objArr2 = this.d;
            if (sw0Var != sw0Var3) {
                return new ea2(this.a | iJ, this.b, ra1.k(objArr2, iF2, obj, obj2), sw0Var3);
            }
            this.d = ra1.k(objArr2, iF2, obj, obj2);
            this.a |= iJ;
            return this;
        }
        int iT = t(iJ);
        ea2 ea2VarS = s(iT);
        if (i2 == 30) {
            yl0 yl0VarJ = za1.J(za1.L(0, ea2VarS.d.length), 2);
            int i3 = yl0VarJ.f;
            int i4 = yl0VarJ.g;
            int i5 = yl0VarJ.h;
            if ((i5 > 0 && i3 <= i4) || (i5 < 0 && i4 <= i3)) {
                while (true) {
                    if (!sm.d(obj, ea2VarS.d[i3])) {
                        if (i3 == i4) {
                            we1Var.e(we1Var.j + 1);
                            ea2VarL = new ea2(0, 0, ra1.k(ea2VarS.d, 0, obj, obj2), we1Var.f);
                            break;
                        }
                        i3 += i5;
                    } else {
                        we1Var.h = ea2VarS.x(i3);
                        if (ea2VarS.c != we1Var.f) {
                            we1Var.i++;
                            Object[] objArr3 = ea2VarS.d;
                            Object[] objArrCopyOf2 = Arrays.copyOf(objArr3, objArr3.length);
                            objArrCopyOf2[i3 + 1] = obj2;
                            ea2VarL = new ea2(0, 0, objArrCopyOf2, we1Var.f);
                            break;
                        }
                        ea2VarS.d[i3 + 1] = obj2;
                        ea2VarL = ea2VarS;
                        break;
                    }
                }
            } else {
                we1Var.e(we1Var.j + 1);
                ea2VarL = new ea2(0, 0, ra1.k(ea2VarS.d, 0, obj, obj2), we1Var.f);
                break;
            }
            we1Var2 = we1Var;
        } else {
            we1Var2 = we1Var;
            ea2VarL = ea2VarS.l(i, obj, obj2, i2 + 5, we1Var2);
        }
        return ea2VarS == ea2VarL ? this : r(iT, ea2VarL, we1Var2.f);
    }

    public final ea2 m(ea2 ea2Var, int i, xz xzVar, we1 we1Var) {
        ea2 ea2Var2;
        Object[] objArr;
        ea2 ea2VarJ;
        if (this == ea2Var) {
            xzVar.a += b();
            return this;
        }
        int i2 = 0;
        if (i > 30) {
            sw0 sw0Var = we1Var.f;
            int i3 = ea2Var.b;
            Object[] objArr2 = this.d;
            Object[] objArrCopyOf = Arrays.copyOf(objArr2, objArr2.length + ea2Var.d.length);
            int length = this.d.length;
            yl0 yl0VarJ = za1.J(za1.L(0, ea2Var.d.length), 2);
            int i4 = yl0VarJ.f;
            int i5 = yl0VarJ.g;
            int i6 = yl0VarJ.h;
            if ((i6 > 0 && i4 <= i5) || (i6 < 0 && i5 <= i4)) {
                while (true) {
                    if (c(ea2Var.d[i4])) {
                        xzVar.a++;
                    } else {
                        Object[] objArr3 = ea2Var.d;
                        objArrCopyOf[length] = objArr3[i4];
                        objArrCopyOf[length + 1] = objArr3[i4 + 1];
                        length += 2;
                    }
                    if (i4 == i5) {
                        break;
                    }
                    i4 += i6;
                }
            }
            if (length != this.d.length) {
                if (length == ea2Var.d.length) {
                    return ea2Var;
                }
                return length == objArrCopyOf.length ? new ea2(0, 0, objArrCopyOf, sw0Var) : new ea2(0, 0, Arrays.copyOf(objArrCopyOf, length), sw0Var);
            }
        } else {
            int i7 = this.b | ea2Var.b;
            int i8 = this.a;
            int i9 = ea2Var.a;
            int i10 = (i8 ^ i9) & (~i7);
            int i11 = i8 & i9;
            int i12 = i10;
            while (i11 != 0) {
                int iLowestOneBit = Integer.lowestOneBit(i11);
                if (sm.d(this.d[f(iLowestOneBit)], ea2Var.d[ea2Var.f(iLowestOneBit)])) {
                    i12 |= iLowestOneBit;
                } else {
                    i7 |= iLowestOneBit;
                }
                i11 ^= iLowestOneBit;
            }
            if ((i7 & i12) != 0) {
                li1.b("Check failed.");
            }
            if (sm.d(this.c, we1Var.f) && this.a == i12 && this.b == i7) {
                ea2Var2 = this;
            } else {
                ea2Var2 = new ea2(i12, i7, new Object[Integer.bitCount(i7) + (Integer.bitCount(i12) * 2)], null);
            }
            int i13 = i7;
            int i14 = 0;
            while (i13 != 0) {
                int iLowestOneBit2 = Integer.lowestOneBit(i13);
                Object[] objArr4 = ea2Var2.d;
                int length2 = (objArr4.length - 1) - i14;
                if (i(iLowestOneBit2)) {
                    ea2VarJ = s(t(iLowestOneBit2));
                    if (ea2Var.i(iLowestOneBit2)) {
                        ea2VarJ = ea2VarJ.m(ea2Var.s(ea2Var.t(iLowestOneBit2)), i + 5, xzVar, we1Var);
                        objArr = objArr4;
                    } else if (ea2Var.h(iLowestOneBit2)) {
                        int iF = ea2Var.f(iLowestOneBit2);
                        Object obj = ea2Var.d[iF];
                        Object objX = ea2Var.x(iF);
                        int i15 = we1Var.j;
                        objArr = objArr4;
                        ea2VarJ = ea2VarJ.l(obj != null ? obj.hashCode() : i2, obj, objX, i + 5, we1Var);
                        if (we1Var.j == i15) {
                            xzVar.a++;
                        }
                    } else {
                        objArr = objArr4;
                    }
                } else {
                    objArr = objArr4;
                    if (ea2Var.i(iLowestOneBit2)) {
                        ea2 ea2VarS = ea2Var.s(ea2Var.t(iLowestOneBit2));
                        if (h(iLowestOneBit2)) {
                            int iF2 = f(iLowestOneBit2);
                            Object obj2 = this.d[iF2];
                            int i16 = i + 5;
                            if (ea2VarS.d(obj2 != null ? obj2.hashCode() : 0, i16, obj2)) {
                                xzVar.a++;
                                ea2VarJ = ea2VarS;
                            } else {
                                ea2VarJ = ea2VarS.l(obj2 != null ? obj2.hashCode() : 0, obj2, x(iF2), i16, we1Var);
                            }
                        } else {
                            ea2VarJ = ea2VarS;
                        }
                    } else {
                        int iF3 = f(iLowestOneBit2);
                        Object obj3 = this.d[iF3];
                        Object objX2 = x(iF3);
                        int iF4 = ea2Var.f(iLowestOneBit2);
                        Object obj4 = ea2Var.d[iF4];
                        ea2VarJ = j(obj3 != null ? obj3.hashCode() : 0, obj3, objX2, obj4 != null ? obj4.hashCode() : 0, obj4, ea2Var.x(iF4), i + 5, we1Var.f);
                    }
                }
                objArr[length2] = ea2VarJ;
                i14++;
                i13 ^= iLowestOneBit2;
                i2 = 0;
            }
            int i17 = 0;
            while (i12 != 0) {
                int iLowestOneBit3 = Integer.lowestOneBit(i12);
                int i18 = i17 * 2;
                if (ea2Var.h(iLowestOneBit3)) {
                    int iF5 = ea2Var.f(iLowestOneBit3);
                    Object[] objArr5 = ea2Var2.d;
                    objArr5[i18] = ea2Var.d[iF5];
                    objArr5[i18 + 1] = ea2Var.x(iF5);
                    if (h(iLowestOneBit3)) {
                        xzVar.a++;
                    }
                } else {
                    int iF6 = f(iLowestOneBit3);
                    Object[] objArr6 = ea2Var2.d;
                    objArr6[i18] = this.d[iF6];
                    objArr6[i18 + 1] = x(iF6);
                }
                i17++;
                i12 ^= iLowestOneBit3;
            }
            if (!e(ea2Var2)) {
                return ea2Var.e(ea2Var2) ? ea2Var : ea2Var2;
            }
        }
        return this;
    }

    public final ea2 n(int i, Object obj, int i2, we1 we1Var) {
        ea2 ea2VarN;
        int iJ = 1 << ra1.j(i, i2);
        if (h(iJ)) {
            int iF = f(iJ);
            if (sm.d(obj, this.d[iF])) {
                return p(iF, iJ, we1Var);
            }
        } else if (i(iJ)) {
            int iT = t(iJ);
            ea2 ea2VarS = s(iT);
            if (i2 == 30) {
                yl0 yl0VarJ = za1.J(za1.L(0, ea2VarS.d.length), 2);
                int i3 = yl0VarJ.f;
                int i4 = yl0VarJ.g;
                int i5 = yl0VarJ.h;
                if ((i5 > 0 && i3 <= i4) || (i5 < 0 && i4 <= i3)) {
                    while (true) {
                        if (!sm.d(obj, ea2VarS.d[i3])) {
                            if (i3 == i4) {
                                ea2VarN = ea2VarS;
                                break;
                            }
                            i3 += i5;
                        } else {
                            ea2VarN = ea2VarS.k(i3, we1Var);
                            break;
                        }
                    }
                } else {
                    ea2VarN = ea2VarS;
                    break;
                }
            } else {
                ea2VarN = ea2VarS.n(i, obj, i2 + 5, we1Var);
            }
            return q(ea2VarS, ea2VarN, iT, iJ, we1Var.f);
        }
        return this;
    }

    public final ea2 o(int i, Object obj, Object obj2, int i2, we1 we1Var) {
        we1 we1Var2;
        ea2 ea2VarO;
        int iJ = 1 << ra1.j(i, i2);
        if (h(iJ)) {
            int iF = f(iJ);
            return (sm.d(obj, this.d[iF]) && sm.d(obj2, x(iF))) ? p(iF, iJ, we1Var) : this;
        }
        if (!i(iJ)) {
            return this;
        }
        int iT = t(iJ);
        ea2 ea2VarS = s(iT);
        if (i2 == 30) {
            yl0 yl0VarJ = za1.J(za1.L(0, ea2VarS.d.length), 2);
            int i3 = yl0VarJ.f;
            int i4 = yl0VarJ.g;
            int i5 = yl0VarJ.h;
            if ((i5 > 0 && i3 <= i4) || (i5 < 0 && i4 <= i3)) {
                while (true) {
                    if (!sm.d(obj, ea2VarS.d[i3]) || !sm.d(obj2, ea2VarS.x(i3))) {
                        if (i3 == i4) {
                            ea2VarO = ea2VarS;
                            break;
                        }
                        i3 += i5;
                    } else {
                        ea2VarO = ea2VarS.k(i3, we1Var);
                        break;
                    }
                }
            } else {
                ea2VarO = ea2VarS;
                break;
            }
            we1Var2 = we1Var;
        } else {
            we1Var2 = we1Var;
            ea2VarO = ea2VarS.o(i, obj, obj2, i2 + 5, we1Var2);
        }
        return q(ea2VarS, ea2VarO, iT, iJ, we1Var2.f);
    }

    public final ea2 p(int i, int i2, we1 we1Var) {
        we1Var.e(we1Var.j - 1);
        we1Var.h = x(i);
        Object[] objArr = this.d;
        if (objArr.length == 2) {
            return null;
        }
        if (this.c != we1Var.f) {
            return new ea2(i2 ^ this.a, this.b, ra1.n(i, objArr), we1Var.f);
        }
        this.d = ra1.n(i, objArr);
        this.a ^= i2;
        return this;
    }

    public final ea2 q(ea2 ea2Var, ea2 ea2Var2, int i, int i2, sw0 sw0Var) {
        sw0 sw0Var2 = this.c;
        if (ea2Var2 != null) {
            return (sw0Var2 == sw0Var || ea2Var != ea2Var2) ? r(i, ea2Var2, sw0Var) : this;
        }
        Object[] objArr = this.d;
        if (objArr.length == 1) {
            return null;
        }
        if (sw0Var2 != sw0Var) {
            return new ea2(this.a, this.b ^ i2, ra1.o(i, objArr), sw0Var);
        }
        this.d = ra1.o(i, objArr);
        this.b ^= i2;
        return this;
    }

    public final ea2 r(int i, ea2 ea2Var, sw0 sw0Var) {
        Object[] objArr = this.d;
        if (objArr.length == 1 && ea2Var.d.length == 2 && ea2Var.b == 0) {
            ea2Var.a = this.b;
            return ea2Var;
        }
        if (this.c == sw0Var) {
            objArr[i] = ea2Var;
            return this;
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        objArrCopyOf[i] = ea2Var;
        return new ea2(this.a, this.b, objArrCopyOf, sw0Var);
    }

    public final ea2 s(int i) {
        Object obj = this.d[i];
        obj.getClass();
        return (ea2) obj;
    }

    public final int t(int i) {
        return (this.d.length - 1) - Integer.bitCount(this.b & (i - 1));
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00c6, code lost:
    
        if (r13 == null) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00cf, code lost:
    
        if (r13 == null) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00d2, code lost:
    
        r13.b = w(r11, r4, (defpackage.ea2) r13.b);
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00dc, code lost:
    
        return r13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final defpackage.gs u(int r12, int r13, java.lang.Object r14, java.lang.Object r15) {
        /*
            Method dump skipped, instruction units count: 247
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ea2.u(int, int, java.lang.Object, java.lang.Object):gs");
    }

    public final ea2 v(int i, int i2, Object obj) {
        ea2 ea2VarV;
        int iJ = 1 << ra1.j(i, i2);
        if (h(iJ)) {
            int iF = f(iJ);
            if (!sm.d(obj, this.d[iF])) {
                return this;
            }
            Object[] objArr = this.d;
            if (objArr.length != 2) {
                return new ea2(this.a ^ iJ, this.b, ra1.n(iF, objArr), null);
            }
        } else {
            if (!i(iJ)) {
                return this;
            }
            int iT = t(iJ);
            ea2 ea2VarS = s(iT);
            if (i2 == 30) {
                yl0 yl0VarJ = za1.J(za1.L(0, ea2VarS.d.length), 2);
                int i3 = yl0VarJ.f;
                int i4 = yl0VarJ.g;
                int i5 = yl0VarJ.h;
                if ((i5 > 0 && i3 <= i4) || (i5 < 0 && i4 <= i3)) {
                    while (true) {
                        if (!sm.d(obj, ea2VarS.d[i3])) {
                            if (i3 == i4) {
                                ea2VarV = ea2VarS;
                                break;
                            }
                            i3 += i5;
                        } else {
                            Object[] objArr2 = ea2VarS.d;
                            if (objArr2.length != 2) {
                                ea2VarV = new ea2(0, 0, ra1.n(i3, objArr2), null);
                                break;
                            }
                            ea2VarV = null;
                            break;
                        }
                    }
                } else {
                    ea2VarV = ea2VarS;
                    break;
                }
            } else {
                ea2VarV = ea2VarS.v(i, i2 + 5, obj);
            }
            if (ea2VarV != null) {
                return ea2VarS != ea2VarV ? w(iT, iJ, ea2VarV) : this;
            }
            Object[] objArr3 = this.d;
            if (objArr3.length != 1) {
                return new ea2(this.a, this.b ^ iJ, ra1.o(iT, objArr3), null);
            }
        }
        return null;
    }

    public final ea2 w(int i, int i2, ea2 ea2Var) {
        Object[] objArr = ea2Var.d;
        if (objArr.length != 2 || ea2Var.b != 0) {
            Object[] objArr2 = this.d;
            Object[] objArrCopyOf = Arrays.copyOf(objArr2, objArr2.length);
            objArrCopyOf[i] = ea2Var;
            return new ea2(this.a, this.b, objArrCopyOf, null);
        }
        if (this.d.length == 1) {
            ea2Var.a = this.b;
            return ea2Var;
        }
        int iF = f(i2);
        Object[] objArr3 = this.d;
        Object obj = objArr[0];
        Object obj2 = objArr[1];
        Object[] objArrCopyOf2 = Arrays.copyOf(objArr3, objArr3.length + 1);
        kf.c0(objArrCopyOf2, objArrCopyOf2, i + 2, i + 1, objArr3.length);
        kf.c0(objArrCopyOf2, objArrCopyOf2, iF + 2, iF, i);
        objArrCopyOf2[iF] = obj;
        objArrCopyOf2[iF + 1] = obj2;
        return new ea2(this.a ^ i2, this.b ^ i2, objArrCopyOf2, null);
    }

    public final Object x(int i) {
        return this.d[i + 1];
    }
}
