package defpackage;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class pl0 implements KSerializer {
    public static final pl0 a = new pl0();
    public static final fj1 b = new fj1("kotlin.time.Instant", ej1.j);

    /* JADX WARN: Code duplicated, block: B:195:0x0471  */
    /* JADX WARN: Code duplicated, block: B:196:0x0494  */
    /* JADX WARN: Instruction removed from duplicated block: B:195:0x0471, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:196:0x0494, please report this as an issue */
    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        int i;
        ol0 ol0VarL;
        int i2;
        int i3;
        int i4;
        char cCharAt;
        char cCharAt2;
        ll0 ll0Var = ll0.h;
        String strA = decoder.A();
        strA.getClass();
        if (strA.length() == 0) {
            ol0VarL = new ci("An empty string is not a valid Instant", strA);
        } else {
            char cCharAt3 = strA.charAt(0);
            if (cCharAt3 == '+' || cCharAt3 == '-') {
                i = 1;
            } else {
                i = 0;
                cCharAt3 = ' ';
            }
            int iCharAt = 0;
            int i5 = i;
            while (i5 < strA.length() && '0' <= (cCharAt2 = strA.charAt(i5)) && cCharAt2 < ':') {
                iCharAt = (iCharAt * 10) + (strA.charAt(i5) - '0');
                i5++;
            }
            int i6 = i5 - i;
            if (i6 > 10) {
                ol0VarL = tm0.M(strA, "Expected at most 10 digits for the year number, got " + i6 + " digits");
            } else if (i6 == 10 && sm.j(strA.charAt(i), 50) >= 0) {
                ol0VarL = tm0.M(strA, "Expected at most 9 digits for the year number or year 1000000000, got " + i6 + " digits");
            } else if (i6 < 4) {
                ol0VarL = tm0.M(strA, "The year number must be padded to 4 digits, got " + i6 + " digits");
            } else if (cCharAt3 == '+' && i6 == 4) {
                ol0VarL = tm0.M(strA, "The '+' sign at the start is only valid for year numbers longer than 4 digits");
            } else if (cCharAt3 != ' ' || i6 == 4) {
                if (cCharAt3 == '-') {
                    iCharAt = -iCharAt;
                }
                int i7 = i5 + 16;
                if (strA.length() < i7) {
                    ol0VarL = tm0.M(strA, "The input string is too short");
                } else {
                    ci ciVarL = tm0.L(strA, "'-'", i5, new q2((byte) 19));
                    if (ciVarL != null) {
                        ol0VarL = ciVarL;
                    } else {
                        ol0VarL = tm0.L(strA, "'-'", i5 + 3, new q2((byte) 20));
                        if (ol0VarL == null && (ol0VarL = tm0.L(strA, "'T' or 't'", i5 + 6, new q2((byte) 21))) == null && (ol0VarL = tm0.L(strA, "':'", i5 + 9, new q2((byte) 22))) == null && (ol0VarL = tm0.L(strA, "':'", i5 + 12, new q2((byte) 23))) == null) {
                            int[] iArr = tm0.r;
                            for (int i8 = 0; i8 < 10; i8++) {
                                ci ciVarL2 = tm0.L(strA, "an ASCII digit", iArr[i8] + i5, new q2((byte) 24));
                                if (ciVarL2 != null) {
                                    ol0VarL = ciVarL2;
                                }
                            }
                            int iN = tm0.N(strA, i5 + 1);
                            int iN2 = tm0.N(strA, i5 + 4);
                            int iN3 = tm0.N(strA, i5 + 7);
                            int iN4 = tm0.N(strA, i5 + 10);
                            int iN5 = tm0.N(strA, i5 + 13);
                            int i9 = i5 + 15;
                            if (strA.charAt(i9) == '.') {
                                i9 = i7;
                                int iCharAt2 = 0;
                                while (i9 < strA.length() && '0' <= (cCharAt = strA.charAt(i9)) && cCharAt < ':') {
                                    iCharAt2 = (iCharAt2 * 10) + (strA.charAt(i9) - '0');
                                    i9++;
                                }
                                int i10 = i9 - i7;
                                if (1 > i10 || i10 >= 10) {
                                    ol0VarL = tm0.M(strA, "1..9 digits are supported for the fraction of the second, got " + i10 + " digits");
                                } else {
                                    i2 = iCharAt2 * tm0.q[9 - i10];
                                }
                            } else {
                                i2 = 0;
                            }
                            if (i9 >= strA.length()) {
                                ol0VarL = tm0.M(strA, "The UTC offset at the end of the string is missing");
                            } else {
                                char cCharAt4 = strA.charAt(i9);
                                if (cCharAt4 == '+' || cCharAt4 == '-') {
                                    int length = strA.length() - i9;
                                    if (length > 9) {
                                        ol0VarL = tm0.M(strA, "The UTC offset string \"" + tm0.U(strA.subSequence(i9, strA.length()).toString(), 16) + "\" is too long");
                                    } else if (length % 3 != 0) {
                                        ol0VarL = tm0.M(strA, "Invalid UTC offset string \"" + strA.subSequence(i9, strA.length()).toString() + '\"');
                                    } else {
                                        int[] iArr2 = tm0.s;
                                        int i11 = 0;
                                        for (int i12 = 2; i11 < i12; i12 = 2) {
                                            int i13 = i9 + iArr2[i11];
                                            if (i13 >= strA.length()) {
                                                break;
                                            }
                                            if (strA.charAt(i13) != ':') {
                                                StringBuilder sbQ = hz1.q(i13, "Expected ':' at index ", ", got '");
                                                sbQ.append(strA.charAt(i13));
                                                sbQ.append('\'');
                                                ol0VarL = tm0.M(strA, sbQ.toString());
                                            } else {
                                                i11++;
                                            }
                                        }
                                        int[] iArr3 = tm0.t;
                                        int i14 = 0;
                                        while (i14 < 6 && (i4 = iArr3[i14] + i9) < strA.length()) {
                                            char cCharAt5 = strA.charAt(i4);
                                            int[] iArr4 = iArr3;
                                            if ('0' > cCharAt5 || cCharAt5 >= ':') {
                                                StringBuilder sbQ2 = hz1.q(i4, "Expected an ASCII digit at index ", ", got '");
                                                sbQ2.append(strA.charAt(i4));
                                                sbQ2.append('\'');
                                                ol0VarL = tm0.M(strA, sbQ2.toString());
                                            } else {
                                                i14++;
                                                iArr3 = iArr4;
                                            }
                                        }
                                        int iN6 = tm0.N(strA, i9 + 1);
                                        int iN7 = length > 3 ? tm0.N(strA, i9 + 4) : 0;
                                        int iN8 = length > 6 ? tm0.N(strA, i9 + 7) : 0;
                                        if (iN7 > 59) {
                                            ol0VarL = tm0.M(strA, "Expected offset-minute-of-hour in 0..59, got " + iN7);
                                        } else if (iN8 > 59) {
                                            ol0VarL = tm0.M(strA, "Expected offset-second-of-minute in 0..59, got " + iN8);
                                        } else if (iN6 <= 17 || (iN6 == 18 && iN7 == 0 && iN8 == 0)) {
                                            i3 = ((iN7 * 60) + (iN6 * 3600) + iN8) * (cCharAt4 == '-' ? -1 : 1);
                                            if (1 <= iN || iN >= 13) {
                                                ol0VarL = tm0.M(strA, "Expected a month number in 1..12, got " + iN);
                                            } else if (1 > iN2) {
                                                ol0VarL = tm0.M(strA, "Expected a valid day-of-month for month " + iN + " of year " + iCharAt + ", got " + iN2);
                                            } else {
                                                int i15 = iCharAt & 3;
                                                if (iN2 > (iN != 2 ? (iN == 4 || iN == 6 || iN == 9 || iN == 11) ? 30 : 31 : i15 == 0 && (iCharAt % 100 != 0 || iCharAt % 400 == 0) ? 29 : 28)) {
                                                    ol0VarL = tm0.M(strA, "Expected a valid day-of-month for month " + iN + " of year " + iCharAt + ", got " + iN2);
                                                } else if (iN3 > 23) {
                                                    ol0VarL = tm0.M(strA, "Expected hour in 0..23, got " + iN3);
                                                } else if (iN4 > 59) {
                                                    ol0VarL = tm0.M(strA, "Expected minute-of-hour in 0..59, got " + iN4);
                                                } else if (iN5 > 59) {
                                                    ol0VarL = tm0.M(strA, "Expected second-of-minute in 0..59, got " + iN5);
                                                } else {
                                                    long j = iCharAt;
                                                    long j2 = 365 * j;
                                                    long j3 = (j >= 0 ? ((j + 399) / 400) + (((j + 3) / 4) - ((j + 99) / 100)) + j2 : j2 - ((j / (-400)) + ((j / (-4)) - (j / (-100))))) + ((long) (((iN * 367) - 362) / 12)) + ((long) (iN2 - 1));
                                                    if (iN > 2) {
                                                        j3 = (i15 != 0 || (iCharAt % 100 == 0 && iCharAt % 400 != 0)) ? j3 - 2 : (-1) + j3;
                                                    }
                                                    ol0VarL = new nl0(i2, (((j3 - 719528) * 86400) + ((long) (((iN4 * 60) + (iN3 * 3600)) + iN5))) - ((long) i3));
                                                }
                                            }
                                        } else {
                                            ol0VarL = tm0.M(strA, "Expected an offset in -18:00..+18:00, got " + strA.subSequence(i9, strA.length()).toString());
                                        }
                                    }
                                } else if (cCharAt4 == 'Z' || cCharAt4 == 'z') {
                                    int i16 = i9 + 1;
                                    if (strA.length() == i16) {
                                        i3 = 0;
                                        if (1 <= iN) {
                                            ol0VarL = tm0.M(strA, "Expected a month number in 1..12, got " + iN);
                                        } else {
                                            ol0VarL = tm0.M(strA, "Expected a month number in 1..12, got " + iN);
                                        }
                                    } else {
                                        ol0VarL = tm0.M(strA, "Extra text after the instant at position " + i16);
                                    }
                                } else {
                                    ol0VarL = tm0.M(strA, "Expected the UTC offset at position " + i9 + ", got '" + cCharAt4 + '\'');
                                }
                            }
                        }
                    }
                }
            } else {
                ol0VarL = tm0.M(strA, "A '+' or '-' sign is required for year numbers longer than 4 digits");
            }
        }
        return ol0VarL.toInstant();
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return b;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        ll0 ll0Var = (ll0) obj;
        ll0Var.getClass();
        encoder.B(ll0Var.toString());
    }
}
