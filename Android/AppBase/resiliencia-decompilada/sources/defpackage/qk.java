package defpackage;

import android.content.Context;
import android.hardware.biometrics.BiometricPrompt;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Trace;
import android.security.identity.IdentityCredential;
import android.util.Log;
import android.view.Display;
import android.view.RoundedCorner;
import java.lang.reflect.InvocationTargetException;
import java.security.Signature;
import java.util.ArrayList;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.regex.Matcher;
import javax.crypto.Cipher;
import javax.crypto.Mac;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class qk implements jv {
    public static final gv[] f = new gv[0];
    public static final lw1 g = lw1.g;
    public static final uq h = new uq(-2002089957, false, new re(3));
    public static final uq i = new uq(-616204398, false, new re(4));
    public static final r10 j = new r10();
    public static final double[][] k = {new double[]{0.001200833568784504d, 0.002389694492170889d, 2.795742885861124E-4d}, new double[]{5.891086651375999E-4d, 0.0029785502573438758d, 3.270666104008398E-4d}, new double[]{1.0146692491640572E-4d, 5.364214359186694E-4d, 0.0032979401770712076d}};
    public static final double[][] l = {new double[]{1373.2198709594231d, -1100.4251190754821d, -7.278681089101213d}, new double[]{-271.815969077903d, 559.6580465940733d, -32.46047482791194d}, new double[]{1.9622899599665666d, -57.173814538844006d, 308.7233197812385d}};
    public static final double[] m = {0.2126d, 0.7152d, 0.0722d};
    public static final double[] n = {0.015176349177441876d, 0.045529047532325624d, 0.07588174588720938d, 0.10623444424209313d, 0.13658714259697685d, 0.16693984095186062d, 0.19729253930674434d, 0.2276452376616281d, 0.2579979360165119d, 0.28835063437139563d, 0.3188300904430532d, 0.350925934958123d, 0.3848314933096426d, 0.42057480301049466d, 0.458183274052838d, 0.4976837250274023d, 0.5391024159806381d, 0.5824650784040898d, 0.6277969426914107d, 0.6751227633498623d, 0.7244668422128921d, 0.775853049866786d, 0.829304845476233d, 0.8848452951698498d, 0.942497089126609d, 1.0022825574869039d, 1.0642236851973577d, 1.1283421258858297d, 1.1946592148522128d, 1.2631959812511864d, 1.3339731595349034d, 1.407011200216447d, 1.4823302800086415d, 1.5599503113873272d, 1.6398909516233677d, 1.7221716113234105d, 1.8068114625156377d, 1.8938294463134073d, 1.9832442801866852d, 2.075074464868551d, 2.1693382909216234d, 2.2660538449872063d, 2.36523901573795d, 2.4669114995532007d, 2.5710888059345764d, 2.6777882626779785d, 2.7870270208169257d, 2.898822059350997d, 3.0131901897720907d, 3.1301480604002863d, 3.2497121605402226d, 3.3718988244681087d, 3.4967242352587946d, 3.624204428461639d, 3.754355295633311d, 3.887192587735158d, 4.022731918402185d, 4.160988767090289d, 4.301978482107941d, 4.445716283538092d, 4.592217266055746d, 4.741496401646282d, 4.893568542229298d, 5.048448422192488d, 5.20615066083972d, 5.3666897647573375d, 5.5300801301023865d, 5.696336044816294d, 5.865471690767354d, 6.037501145825082d, 6.212438385869475d, 6.390297286737924d, 6.571091626112461d, 6.7548350853498045d, 6.941541251256611d, 7.131223617812143d, 7.323895587840543d, 7.5195704746346665d, 7.7182615035334345d, 7.919981813454504d, 8.124744458384042d, 8.332562408825165d, 8.543448553206703d, 8.757415699253682d, 8.974476575321063d, 9.194643831691977d, 9.417930041841839d, 9.644347703669503d, 9.873909240696694d, 10.106627003236781d, 10.342513269534024d, 10.58158024687427d, 10.8238400726681d, 11.069304815507364d, 11.317986476196008d, 11.569896988756009d, 11.825048221409341d, 12.083451977536606d, 12.345119996613247d, 12.610063955123938d, 12.878295467455942d, 13.149826086772048d, 13.42466730586372d, 13.702830557985108d, 13.984327217668513d, 14.269168601521828d, 14.55736596900856d, 14.848930523210871d, 15.143873411576273d, 15.44220572664832d, 15.743938506781891d, 16.04908273684337d, 16.35764934889634d, 16.66964922287304d, 16.985093187232053d, 17.30399201960269d, 17.62635644741625d, 17.95219714852476d, 18.281524751807332d, 18.614349837764564d, 18.95068293910138d, 19.290534541298456d, 19.633915083172692d, 19.98083495742689d, 20.331304511189067d, 20.685334046541502d, 21.042933821039977d, 21.404114048223256d, 21.76888489811322d, 22.137256497705877d, 22.50923893145328d, 22.884842241736916d, 23.264076429332462d, 23.6469514538663d, 24.033477234264016d, 24.42366364919083d, 24.817520537484558d, 25.21505769858089d, 25.61628489293138d, 26.021211842414342d, 26.429848230738664d, 26.842203703840827d, 27.258287870275353d, 27.678110301598522d, 28.10168053274597d, 28.529008062403893d, 28.96010235337422d, 29.39497283293396d, 29.83362889318845d, 30.276079891419332d, 30.722335150426627d, 31.172403958865512d, 31.62629557157785d, 32.08401920991837d, 32.54558406207592d, 33.010999283389665d, 33.4802739966603d, 33.953417292456834d, 34.430438229418264d, 34.911345834551085d, 35.39614910352207d, 35.88485700094671d, 36.37747846067349d, 36.87402238606382d, 37.37449765026789d, 37.87891309649659d, 38.38727753828926d, 38.89959975977785d, 39.41588851594697d, 39.93615253289054d, 40.460400508064545d, 40.98864111053629d, 41.520882981230194d, 42.05713473317016d, 42.597404951718396d, 43.141702194811224d, 43.6900349931913d, 44.24241185063697d, 44.798841244188324d, 45.35933162437017d, 45.92389141541209d, 46.49252901546552d, 47.065252796817916d, 47.64207110610409d, 48.22299226451468d, 48.808024568002054d, 49.3971762874833d, 49.9904556690408d, 50.587870934119984d, 51.189430279724725d, 51.79514187861014d, 52.40501387947288d, 53.0190544071392d, 53.637271562750364d, 54.259673423945976d, 54.88626804504493d, 55.517063457223934d, 56.15206766869424d, 56.79128866487574d, 57.43473440856916d, 58.08241284012621d, 58.734331877617365d, 59.39049941699807d, 60.05092333227251d, 60.715611475655585d, 61.38457167773311d, 62.057811747619894d, 62.7353394731159d, 63.417162620860914d, 64.10328893648692d, 64.79372614476921d, 65.48848194977529d, 66.18756403501224d, 66.89098006357258d, 67.59873767827808d, 68.31084450182222d, 69.02730813691093d, 69.74813616640164d, 70.47333615344107d, 71.20291564160104d, 71.93688215501312d, 72.67524319850172d, 73.41800625771542d, 74.16517879925733d, 74.9167682708136d, 75.67278210128072d, 76.43322770089146d, 77.1981124613393d, 77.96744375590167d, 78.74122893956174d, 79.51947534912904d, 80.30219030335869d, 81.08938110306934d, 81.88105503125999d, 82.67721935322541d, 83.4778813166706d, 84.28304815182372d, 85.09272707154808d, 85.90692527145302d, 86.72564993000343d, 87.54890820862819d, 88.3767072518277d, 89.2090541872801d, 90.04595612594655d, 90.88742016217518d, 91.73345337380438d, 92.58406282226491d, 93.43925555268066d, 94.29903859396902d, 95.16341895893969d, 96.03240364439274d, 96.9059996312159d, 97.78421388448044d, 98.6670533535366d, 99.55452497210776d};
    public static final s8 o = new s8(5);
    public static final byte[] p = {48, 49, 53, 0};
    public static final byte[] q = {48, 49, 48, 0};
    public static final byte[] r = {48, 48, 57, 0};
    public static final byte[] s = {48, 48, 53, 0};
    public static final byte[] t = {48, 48, 49, 0};
    public static final byte[] u = {48, 48, 49, 0};
    public static final byte[] v = {48, 48, 50, 0};
    public static final l50 w = new l50("NO_VALUE", (byte) 1);

    public static final lq0 A(lq0 lq0Var) {
        lq0 lq0Var2;
        lq0 lq0VarK = lq0Var.k();
        while (true) {
            lq0 lq0Var3 = lq0VarK;
            lq0Var2 = lq0Var;
            lq0Var = lq0Var3;
            if (lq0Var == null) {
                break;
            }
            lq0VarK = lq0Var.k();
        }
        s61 s61Var = lq0Var2 instanceof s61 ? (s61) lq0Var2 : null;
        if (s61Var == null) {
            return lq0Var2;
        }
        s61 s61Var2 = s61Var.v;
        while (true) {
            s61 s61Var3 = s61Var2;
            s61 s61Var4 = s61Var;
            s61Var = s61Var3;
            if (s61Var == null) {
                return s61Var4;
            }
            s61Var2 = s61Var.v;
        }
    }

    public static iz0 B(String str) {
        str.getClass();
        Matcher matcher = iz0.d.matcher(str);
        if (!matcher.lookingAt()) {
            dk.e(hz1.l("No subtype found for: \"", str, '\"'));
            return null;
        }
        String strGroup = matcher.group(1);
        strGroup.getClass();
        Locale locale = Locale.US;
        locale.getClass();
        String lowerCase = strGroup.toLowerCase(locale);
        lowerCase.getClass();
        String strGroup2 = matcher.group(2);
        strGroup2.getClass();
        strGroup2.toLowerCase(locale).getClass();
        ArrayList arrayList = new ArrayList();
        Matcher matcher2 = iz0.e.matcher(str);
        int iEnd = matcher.end();
        while (iEnd < str.length()) {
            matcher2.region(iEnd, str.length());
            if (!matcher2.lookingAt()) {
                throw new IllegalArgumentException(("Parameter is not formatted correctly: \"" + str.substring(iEnd) + "\" for: \"" + str + '\"').toString());
            }
            String strGroup3 = matcher2.group(1);
            if (strGroup3 == null) {
                iEnd = matcher2.end();
            } else {
                String strGroup4 = matcher2.group(2);
                if (strGroup4 == null) {
                    strGroup4 = matcher2.group(3);
                } else if (strGroup4.startsWith("'") && strGroup4.endsWith("'") && strGroup4.length() > 2) {
                    strGroup4 = strGroup4.substring(1, strGroup4.length() - 1);
                }
                arrayList.add(strGroup3);
                arrayList.add(strGroup4);
                iEnd = matcher2.end();
            }
        }
        return new iz0(str, lowerCase, (String[]) arrayList.toArray(new String[0]));
    }

    public static final mn0 C(iw iwVar) {
        mn0 mn0Var = (mn0) iwVar.u(o3.V);
        if (mn0Var != null) {
            return mn0Var;
        }
        dk.h(iwVar, "Current context doesn't contain Job in it: ");
        return null;
    }

    public static zo1 D(Display display, int i2) {
        RoundedCorner roundedCorner;
        int i3;
        if (Build.VERSION.SDK_INT < 31 || (roundedCorner = display.getRoundedCorner(i2)) == null) {
            return null;
        }
        int position = roundedCorner.getPosition();
        if (position != 0) {
            i3 = 1;
            if (position != 1) {
                i3 = 2;
                if (position != 2) {
                    i3 = 3;
                    if (position != 3) {
                        dk.i(hz1.k("Invalid position: ", position));
                        return null;
                    }
                }
            }
        } else {
            i3 = 0;
        }
        return new zo1(i3, roundedCorner.getRadius(), roundedCorner.getCenter());
    }

    public static double E(double[] dArr) {
        double d = dArr[0];
        double[][] dArr2 = k;
        double[] dArr3 = dArr2[0];
        double d2 = dArr3[0] * d;
        double d3 = dArr[1];
        double d4 = (dArr3[1] * d3) + d2;
        double d5 = dArr[2];
        double d6 = (dArr3[2] * d5) + d4;
        double[] dArr4 = dArr2[1];
        double d7 = (dArr4[2] * d5) + (dArr4[1] * d3) + (dArr4[0] * d);
        double[] dArr5 = dArr2[2];
        double d8 = (d5 * dArr5[2]) + (d3 * dArr5[1]) + (d * dArr5[0]);
        double dS = s(d6);
        double dS2 = s(d7);
        double dS3 = s(d8);
        return Math.atan2(((dS + dS2) - (dS3 * 2.0d)) / 9.0d, ((((-12.0d) * dS2) + (dS * 11.0d)) + dS3) / 11.0d);
    }

    public static double F(double d) {
        int i2;
        double dAbs = Math.abs(d);
        double dMax = Math.max(0.0d, (27.13d * dAbs) / (400.0d - dAbs));
        if (d < 0.0d) {
            i2 = -1;
        } else {
            i2 = d == 0.0d ? 0 : 1;
        }
        return Math.pow(dMax, 2.380952380952381d) * ((double) i2);
    }

    public static final t10 G(mn0 mn0Var, boolean z, pn0 pn0Var) {
        if (mn0Var instanceof tn0) {
            return ((tn0) mn0Var).P(z, pn0Var);
        }
        return mn0Var.T(pn0Var.m(), z, new j(1, pn0Var, pn0.class, "invoke", "invoke(Ljava/lang/Throwable;)V", 0, (byte) 2));
    }

    public static final boolean H(iw iwVar) {
        mn0 mn0Var = (mn0) iwVar.u(o3.V);
        if (mn0Var != null) {
            return mn0Var.b();
        }
        return true;
    }

    public static boolean I(double d) {
        return 0.0d <= d && d <= 100.0d;
    }

    public static final p01 J(p01 p01Var, ac1 ac1Var) {
        return p01Var.c(new bc1(ac1Var));
    }

    public static final p01 K(p01 p01Var, float f2) {
        return p01Var.c(new yb1(f2, f2, f2, f2));
    }

    public static p01 L(p01 p01Var, float f2, float f3, int i2) {
        if ((i2 & 1) != 0) {
            f2 = 0.0f;
        }
        if ((i2 & 2) != 0) {
            f3 = 0.0f;
        }
        return p01Var.c(new yb1(f2, f3, f2, f3));
    }

    public static p01 M(p01 p01Var, float f2, float f3, float f4, int i2) {
        if ((i2 & 1) != 0) {
            f2 = 0.0f;
        }
        if ((i2 & 2) != 0) {
            f3 = 0.0f;
        }
        if ((i2 & 4) != 0) {
            f4 = 0.0f;
        }
        return p01Var.c(new yb1(f2, f3, f4, 0.0f));
    }

    /* JADX WARN: Code duplicated, block: B:108:0x0062 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:109:0x0068 A[EDGE_INSN: B:109:0x0068->B:22:0x0068 BREAK  A[LOOP:2: B:16:0x004a->B:20:0x005b], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:15:0x0043  */
    /* JADX WARN: Code duplicated, block: B:17:0x004c  */
    /* JADX WARN: Code duplicated, block: B:20:0x005b A[LOOP:2: B:16:0x004a->B:20:0x005b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:51:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:54:0x0103  */
    /* JADX WARN: Code duplicated, block: B:56:0x010d  */
    /* JADX WARN: Code duplicated, block: B:58:0x0115  */
    /* JADX WARN: Code duplicated, block: B:59:0x011c  */
    /* JADX WARN: Code duplicated, block: B:61:0x0124  */
    /* JADX WARN: Code duplicated, block: B:63:0x012f  */
    /* JADX WARN: Code duplicated, block: B:65:0x0138  */
    /* JADX WARN: Code duplicated, block: B:66:0x013d  */
    /* JADX WARN: Code duplicated, block: B:68:0x0145  */
    /* JADX WARN: Code duplicated, block: B:69:0x014c  */
    /* JADX WARN: Code duplicated, block: B:71:0x0154  */
    /* JADX WARN: Code duplicated, block: B:72:0x015b  */
    /* JADX WARN: Code duplicated, block: B:74:0x0163  */
    /* JADX WARN: Code duplicated, block: B:75:0x016a  */
    /* JADX WARN: Code duplicated, block: B:77:0x0172  */
    /* JADX WARN: Code duplicated, block: B:78:0x017a  */
    /* JADX WARN: Code duplicated, block: B:80:0x0182  */
    /* JADX WARN: Code duplicated, block: B:81:0x0188  */
    /* JADX WARN: Code duplicated, block: B:83:0x0191  */
    /* JADX WARN: Code duplicated, block: B:84:0x019a  */
    /* JADX WARN: Code duplicated, block: B:86:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:87:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:89:0x01b3  */
    public static fl N(gg0 gg0Var) {
        int i2;
        int length;
        boolean z;
        int length2;
        int i3;
        String string;
        String string2;
        gg0 gg0Var2 = gg0Var;
        int size = gg0Var2.size();
        boolean z2 = true;
        boolean z3 = true;
        int i4 = 0;
        String str = null;
        boolean z4 = false;
        boolean z5 = false;
        int iT = -1;
        int iT2 = -1;
        boolean z6 = false;
        boolean z7 = false;
        boolean z8 = false;
        int iT3 = -1;
        int iT4 = -1;
        boolean z9 = false;
        boolean z10 = false;
        boolean z11 = false;
        while (i4 < size) {
            String strB = gg0Var2.b(i4);
            String strD = gg0Var2.d(i4);
            if (w02.A(strB, "Cache-Control", z2)) {
                if (str == null) {
                    str = strD;
                }
                i2 = 0;
                while (i2 < strD.length()) {
                    length = strD.length();
                    z = z2;
                    length2 = i2;
                    while (true) {
                        if (length2 < length) {
                            i3 = size;
                            length2 = strD.length();
                            break;
                        }
                        i3 = size;
                        if (p02.I("=,;", strD.charAt(length2))) {
                            break;
                        }
                        length2++;
                        size = i3;
                    }
                    string = p02.W(strD.substring(i2, length2)).toString();
                    if (length2 != strD.length() || strD.charAt(length2) == ',' || strD.charAt(length2) == ';') {
                        i2 = length2 + 1;
                        string2 = null;
                    } else {
                        int length3 = length2 + 1;
                        byte[] bArr = cd2.a;
                        int length4 = strD.length();
                        while (true) {
                            if (length3 < length4) {
                                char cCharAt = strD.charAt(length3);
                                if (cCharAt != ' ' && cCharAt != '\t') {
                                    break;
                                }
                                length3++;
                            } else {
                                length3 = strD.length();
                                break;
                            }
                        }
                        if (length3 >= strD.length() || strD.charAt(length3) != '\"') {
                            int length5 = strD.length();
                            int length6 = length3;
                            while (true) {
                                if (length6 >= length5) {
                                    length6 = strD.length();
                                    break;
                                }
                                int i5 = length5;
                                if (p02.I(",;", strD.charAt(length6))) {
                                    break;
                                }
                                length6++;
                                length5 = i5;
                            }
                            int i6 = length6;
                            string2 = p02.W(strD.substring(length3, length6)).toString();
                            i2 = i6;
                        } else {
                            int i7 = length3 + 1;
                            int iM = p02.M(strD, '\"', i7, 4);
                            string2 = strD.substring(i7, iM);
                            i2 = iM + 1;
                        }
                    }
                    if ("no-cache".equalsIgnoreCase(string)) {
                        z2 = z;
                        z4 = z2;
                    } else if ("no-store".equalsIgnoreCase(string)) {
                        z2 = z;
                        z5 = z2;
                    } else {
                        if ("max-age".equalsIgnoreCase(string)) {
                            iT = cd2.t(string2, -1);
                        } else if ("s-maxage".equalsIgnoreCase(string)) {
                            iT2 = cd2.t(string2, -1);
                        } else if ("private".equalsIgnoreCase(string)) {
                            z2 = z;
                            z6 = z2;
                        } else if ("public".equalsIgnoreCase(string)) {
                            z2 = z;
                            z7 = z2;
                        } else if ("must-revalidate".equalsIgnoreCase(string)) {
                            z2 = z;
                            z8 = z2;
                        } else if ("max-stale".equalsIgnoreCase(string)) {
                            iT3 = cd2.t(string2, Integer.MAX_VALUE);
                        } else if ("min-fresh".equalsIgnoreCase(string)) {
                            iT4 = cd2.t(string2, -1);
                        } else if ("only-if-cached".equalsIgnoreCase(string)) {
                            z2 = z;
                            z9 = z2;
                        } else if ("no-transform".equalsIgnoreCase(string)) {
                            z2 = z;
                            z10 = z2;
                        } else if ("immutable".equalsIgnoreCase(string)) {
                            z2 = z;
                            z11 = z2;
                        }
                        z2 = z;
                    }
                    size = i3;
                }
                i4++;
                gg0Var2 = gg0Var;
                z2 = z2;
                size = size;
            } else {
                if (w02.A(strB, "Pragma", z2)) {
                }
                i4++;
                gg0Var2 = gg0Var;
                z2 = z2;
                size = size;
            }
            z3 = false;
            i2 = 0;
            while (i2 < strD.length()) {
                length = strD.length();
                z = z2;
                length2 = i2;
                while (true) {
                    if (length2 < length) {
                        i3 = size;
                        length2 = strD.length();
                        break;
                    }
                    i3 = size;
                    if (p02.I("=,;", strD.charAt(length2))) {
                        break;
                        break;
                    }
                    length2++;
                    size = i3;
                }
                string = p02.W(strD.substring(i2, length2)).toString();
                if (length2 != strD.length()) {
                    i2 = length2 + 1;
                    string2 = null;
                } else {
                    i2 = length2 + 1;
                    string2 = null;
                }
                if ("no-cache".equalsIgnoreCase(string)) {
                    z2 = z;
                    z4 = z2;
                } else if ("no-store".equalsIgnoreCase(string)) {
                    z2 = z;
                    z5 = z2;
                } else {
                    if ("max-age".equalsIgnoreCase(string)) {
                        iT = cd2.t(string2, -1);
                    } else if ("s-maxage".equalsIgnoreCase(string)) {
                        iT2 = cd2.t(string2, -1);
                    } else if ("private".equalsIgnoreCase(string)) {
                        z2 = z;
                        z6 = z2;
                    } else if ("public".equalsIgnoreCase(string)) {
                        z2 = z;
                        z7 = z2;
                    } else if ("must-revalidate".equalsIgnoreCase(string)) {
                        z2 = z;
                        z8 = z2;
                    } else if ("max-stale".equalsIgnoreCase(string)) {
                        iT3 = cd2.t(string2, Integer.MAX_VALUE);
                    } else if ("min-fresh".equalsIgnoreCase(string)) {
                        iT4 = cd2.t(string2, -1);
                    } else if ("only-if-cached".equalsIgnoreCase(string)) {
                        z2 = z;
                        z9 = z2;
                    } else if ("no-transform".equalsIgnoreCase(string)) {
                        z2 = z;
                        z10 = z2;
                    } else if ("immutable".equalsIgnoreCase(string)) {
                        z2 = z;
                        z11 = z2;
                    }
                    z2 = z;
                }
                size = i3;
            }
            i4++;
            gg0Var2 = gg0Var;
            z2 = z2;
            size = size;
        }
        return new fl(z4, z5, iT, iT2, z6, z7, z8, iT3, iT4, z9, z10, z11, !z3 ? null : str);
    }

    public static final kx O(t90 t90Var) {
        int iOrdinal = t90Var.J0().ordinal();
        kx kxVar = kx.f;
        if (iOrdinal != 0) {
            kx kxVar2 = kx.g;
            if (iOrdinal == 1) {
                t90 t90VarX = tx.X(t90Var);
                if (t90VarX == null) {
                    dk.i("ActiveParent with no focused child");
                    return null;
                }
                kx kxVarO = O(t90VarX);
                kx kxVar3 = kxVarO != kxVar ? kxVarO : null;
                if (kxVar3 != null) {
                    return kxVar3;
                }
                if (t90Var.u) {
                    return kxVar;
                }
                t90Var.u = true;
                try {
                    n90 n90VarG0 = t90Var.G0();
                    m90 m90Var = (m90) ((b5) to1.R(t90Var)).getFocusOwner();
                    t90 t90VarF = m90Var.f();
                    n90VarG0.k.getClass();
                    t90 t90VarF2 = m90Var.f();
                    if (t90VarF == t90VarF2 || t90VarF2 == null) {
                        return kxVar;
                    }
                    return o90.d == o90.c ? kxVar2 : kx.h;
                } finally {
                    t90Var.u = false;
                }
            }
            if (iOrdinal == 2) {
                return kxVar2;
            }
            if (iOrdinal != 3) {
                dk.n();
                return null;
            }
        }
        return kxVar;
    }

    public static final kx P(t90 t90Var) {
        if (!t90Var.v) {
            t90Var.v = true;
            try {
                n90 n90VarG0 = t90Var.G0();
                m90 m90Var = (m90) ((b5) to1.R(t90Var)).getFocusOwner();
                t90 t90VarF = m90Var.f();
                n90VarG0.j.getClass();
                t90 t90VarF2 = m90Var.f();
                if (t90VarF != t90VarF2 && t90VarF2 != null) {
                    return o90.d == o90.c ? kx.g : kx.h;
                }
            } finally {
                t90Var.v = false;
            }
        }
        return kx.f;
    }

    public static final kx Q(t90 t90Var) {
        o01 o01VarM;
        o61 o61Var;
        int iOrdinal = t90Var.J0().ordinal();
        kx kxVar = kx.f;
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                t90 t90VarX = tx.X(t90Var);
                if (t90VarX != null) {
                    return O(t90VarX);
                }
                dk.i("ActiveParent with no focused child");
                return null;
            }
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    dk.n();
                    return null;
                }
                if (!t90Var.f.s) {
                    kk0.b("visitAncestors called on an unattached node");
                }
                o01 o01Var = t90Var.f.j;
                dr0 dr0VarQ = to1.Q(t90Var);
                loop0: while (true) {
                    if (dr0VarQ == null) {
                        o01VarM = null;
                        break;
                    }
                    if ((((o01) dr0VarQ.J.g).i & 1024) != 0) {
                        while (o01Var != null) {
                            if ((o01Var.h & 1024) != 0) {
                                o01VarM = o01Var;
                                f31 f31Var = null;
                                while (o01VarM != null) {
                                    if (o01VarM instanceof t90) {
                                        break loop0;
                                    }
                                    if ((o01VarM.h & 1024) != 0 && (o01VarM instanceof oz)) {
                                        int i2 = 0;
                                        for (o01 o01Var2 = ((oz) o01VarM).u; o01Var2 != null; o01Var2 = o01Var2.k) {
                                            if ((o01Var2.h & 1024) != 0) {
                                                i2++;
                                                if (i2 == 1) {
                                                    o01VarM = o01Var2;
                                                } else {
                                                    if (f31Var == null) {
                                                        f31Var = new f31(new o01[16]);
                                                    }
                                                    if (o01VarM != null) {
                                                        f31Var.b(o01VarM);
                                                        o01VarM = null;
                                                    }
                                                    f31Var.b(o01Var2);
                                                }
                                            }
                                        }
                                        if (i2 == 1) {
                                        }
                                    }
                                    o01VarM = to1.M(f31Var);
                                }
                            }
                            o01Var = o01Var.j;
                        }
                    }
                    dr0VarQ = dr0VarQ.u();
                    o01Var = (dr0VarQ == null || (o61Var = dr0VarQ.J) == null) ? null : (d32) o61Var.f;
                }
                t90 t90Var2 = (t90) o01VarM;
                if (t90Var2 == null) {
                    return kxVar;
                }
                int iOrdinal2 = t90Var2.J0().ordinal();
                if (iOrdinal2 == 0) {
                    return P(t90Var2);
                }
                if (iOrdinal2 == 1) {
                    return Q(t90Var2);
                }
                if (iOrdinal2 == 2) {
                    return kx.g;
                }
                if (iOrdinal2 != 3) {
                    dk.n();
                    return null;
                }
                kx kxVarQ = Q(t90Var2);
                kx kxVar2 = kxVarQ != kxVar ? kxVarQ : null;
                return kxVar2 == null ? P(t90Var2) : kxVar2;
            }
        }
        return kxVar;
    }

    public static final void R(Object[] objArr, long j2, Object obj) {
        objArr[((int) j2) & (objArr.length - 1)] = obj;
    }

    public static lz1 S(float f2, float f3, Object obj, int i2) {
        if ((i2 & 1) != 0) {
            f2 = 1.0f;
        }
        if ((i2 & 2) != 0) {
            f3 = 1500.0f;
        }
        if ((i2 & 4) != 0) {
            obj = null;
        }
        return new lz1(f2, f3, obj);
    }

    public static double T(double d) {
        double d2 = d / 100.0d;
        return (d2 <= 0.0031308d ? d2 * 12.92d : (Math.pow(d2, 0.4166666666666667d) * 1.055d) - 0.055d) * 255.0d;
    }

    public static sa2 U(int i2, int i3, m40 m40Var) {
        int i4 = (i3 & 2) != 0 ? 0 : 90;
        if ((i3 & 4) != 0) {
            m40Var = n40.a;
        }
        return new sa2(i2, i4, m40Var);
    }

    public static final long V(long j2, long j3) {
        int iD;
        int iF = d72.f(j2);
        int iE = d72.e(j2);
        if ((d72.f(j3) < d72.e(j2)) && (d72.f(j2) < d72.e(j3))) {
            if ((d72.f(j3) <= d72.f(j2)) && (d72.e(j2) <= d72.e(j3))) {
                iF = d72.f(j3);
                iE = iF;
            } else {
                if ((d72.f(j2) <= d72.f(j3)) && (d72.e(j3) <= d72.e(j2))) {
                    iD = d72.d(j3);
                } else {
                    int iF2 = d72.f(j3);
                    if (iF >= d72.e(j3) || iF2 > iF) {
                        iE = d72.f(j3);
                    } else {
                        iF = d72.f(j3);
                        iD = d72.d(j3);
                    }
                }
                iE -= iD;
            }
        } else if (iE > d72.f(j3)) {
            iF -= d72.d(j3);
            iD = d72.d(j3);
            iE -= iD;
        }
        return qa1.c(iF, iE);
    }

    public static BiometricPrompt.CryptoObject W(a4 a4Var) {
        IdentityCredential identityCredential;
        if (a4Var == null) {
            return null;
        }
        Cipher cipher = (Cipher) a4Var.g;
        if (cipher != null) {
            return ax.b(cipher);
        }
        Signature signature = (Signature) a4Var.f;
        if (signature != null) {
            return ax.a(signature);
        }
        Mac mac = (Mac) a4Var.h;
        if (mac != null) {
            return ax.c(mac);
        }
        if (Build.VERSION.SDK_INT < 30 || (identityCredential = (IdentityCredential) a4Var.i) == null) {
            return null;
        }
        return bx.a(identityCredential);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0116  */
    /* JADX WARN: Code duplicated, block: B:104:0x013b  */
    /* JADX WARN: Code duplicated, block: B:106:0x0145  */
    /* JADX WARN: Code duplicated, block: B:123:0x0191 A[Catch: RejectedExecutionException -> 0x01e4, TryCatch #1 {RejectedExecutionException -> 0x01e4, blocks: (B:121:0x018b, B:127:0x0198, B:129:0x01aa, B:135:0x01b7, B:137:0x01c9, B:144:0x01df, B:139:0x01cd, B:143:0x01db, B:131:0x01b0, B:123:0x0191), top: B:164:0x018b }] */
    /* JADX WARN: Code duplicated, block: B:125:0x0195  */
    /* JADX WARN: Code duplicated, block: B:126:0x0197  */
    /* JADX WARN: Code duplicated, block: B:139:0x01cd A[Catch: RejectedExecutionException -> 0x01e4, TRY_LEAVE, TryCatch #1 {RejectedExecutionException -> 0x01e4, blocks: (B:121:0x018b, B:127:0x0198, B:129:0x01aa, B:135:0x01b7, B:137:0x01c9, B:144:0x01df, B:139:0x01cd, B:143:0x01db, B:131:0x01b0, B:123:0x0191), top: B:164:0x018b }] */
    /* JADX WARN: Code duplicated, block: B:148:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:151:0x022b  */
    /* JADX WARN: Code duplicated, block: B:152:0x022f  */
    /* JADX WARN: Code duplicated, block: B:154:0x0253  */
    /* JADX WARN: Code duplicated, block: B:156:0x0257  */
    /* JADX WARN: Code duplicated, block: B:159:0x0263  */
    /* JADX WARN: Code duplicated, block: B:166:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x007d  */
    /* JADX WARN: Code duplicated, block: B:49:0x0081  */
    /* JADX WARN: Code duplicated, block: B:51:0x0084  */
    /* JADX WARN: Code duplicated, block: B:53:0x008c  */
    /* JADX WARN: Code duplicated, block: B:54:0x008f  */
    /* JADX WARN: Code duplicated, block: B:58:0x0097  */
    /* JADX WARN: Code duplicated, block: B:60:0x009d  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:65:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:66:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:68:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:70:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:71:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:75:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:76:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:78:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:80:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:81:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:83:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:84:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:88:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:89:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:92:0x0100 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:93:0x0102  */
    /* JADX WARN: Code duplicated, block: B:95:0x0105  */
    /* JADX WARN: Code duplicated, block: B:99:0x010a  */
    public static final void a(final String str, final p01 p01Var, final k72 k72Var, int i2, boolean z, final int i3, int i4, he0 he0Var, final int i5, final int i6) {
        int i7;
        int i8;
        int i9;
        boolean z2;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        boolean zH;
        int i15;
        boolean z3;
        final int i16;
        final int i17;
        final boolean z4;
        el1 el1VarR;
        Executor executor;
        boolean z5;
        zc0 zc0Var;
        boolean z6;
        boolean zD;
        Object objL;
        int i18;
        he0Var.X(-1040751001);
        if ((i5 & 6) == 0) {
            i7 = (he0Var.f(str) ? 4 : 2) | i5;
        } else {
            i7 = i5;
        }
        if ((i5 & 48) == 0) {
            i7 |= he0Var.f(p01Var) ? 32 : 16;
        }
        if ((i5 & 384) == 0) {
            i7 |= he0Var.f(k72Var) ? 256 : 128;
        }
        if ((i6 & 8) != 0) {
            i7 |= 3072;
        } else if ((i5 & 3072) == 0) {
            i7 |= he0Var.h(null) ? 2048 : 1024;
        }
        int i19 = i6 & 16;
        if (i19 == 0) {
            if ((i5 & 24576) == 0) {
                i8 = i2;
                i7 |= he0Var.d(i8) ? 16384 : 8192;
            }
            i9 = i6 & 32;
            if (i9 != 0) {
                if ((196608 & i5) == 0) {
                    z2 = z;
                    if (he0Var.g(z2)) {
                        i10 = 131072;
                    } else {
                        i10 = 65536;
                    }
                    i7 |= i10;
                }
                if ((1572864 & i5) == 0) {
                    if (he0Var.d(i3)) {
                        i18 = 1048576;
                    } else {
                        i18 = 524288;
                    }
                    i7 |= i18;
                }
                i11 = i6 & 128;
                if (i11 != 0) {
                    i7 |= 12582912;
                    i12 = i4;
                } else {
                    i12 = i4;
                    if ((i5 & 12582912) == 0) {
                        if (he0Var.d(i12)) {
                            i13 = 8388608;
                        } else {
                            i13 = 4194304;
                        }
                        i7 |= i13;
                    }
                }
                i14 = i7 | 100663296;
                if ((i6 & 512) != 0) {
                    i14 = i7 | 905969664;
                } else if ((805306368 & i5) == 0) {
                    if ((1073741824 & i5) == 0) {
                        zH = he0Var.f(null);
                    } else {
                        zH = he0Var.h(null);
                    }
                    if (zH) {
                        i15 = 536870912;
                    } else {
                        i15 = 268435456;
                    }
                    i14 |= i15;
                }
                if ((i14 & 306783379) != 306783378) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (he0Var.O(i14 & 1, z3)) {
                    if (i19 != 0) {
                        i8 = 1;
                    }
                    if (i9 != 0) {
                        z2 = true;
                    }
                    i16 = i11 == 0 ? i12 : 1;
                    vy0.Y(i16, i3);
                    if (he0Var.j(nu1.a) == null) {
                        h81.m();
                        return;
                    }
                    he0Var.W(356914239);
                    he0Var.p(false);
                    final aa0 aa0Var = (aa0) he0Var.j(xs.k);
                    int i20 = (i14 & 14) | ((i14 >> 3) & 112);
                    executor = (Executor) he0Var.j(jh.a);
                    if (executor != null) {
                        int length = str.length();
                        if (Build.VERSION.SDK_INT >= 28 || length < 8 || length >= 1000) {
                            z5 = false;
                            he0Var.W(1250991751);
                        } else {
                            Boolean boolValueOf = jh.b;
                            if (boolValueOf == null) {
                                boolValueOf = Boolean.valueOf(Runtime.getRuntime().availableProcessors() >= 4);
                                jh.b = boolValueOf;
                            }
                            if (boolValueOf.booleanValue()) {
                                he0Var.W(1254274527);
                                final mq0 mq0Var = (mq0) he0Var.j(xs.n);
                                final yz yzVar = (yz) he0Var.j(xs.h);
                                if (((i20 & 112) ^ 48) > 32) {
                                    try {
                                        if (he0Var.f(k72Var)) {
                                            z6 = true;
                                        } else if ((i20 & 48) == 32) {
                                            z6 = true;
                                        } else {
                                            z6 = false;
                                        }
                                        zD = z6 | he0Var.d(mq0Var.ordinal()) | ((((i20 & 14) ^ 6) <= 4 && he0Var.f(str)) || (i20 & 6) == 4) | he0Var.f(yzVar) | he0Var.h(aa0Var);
                                        objL = he0Var.L();
                                        if (!zD || objL == fs.a) {
                                            try {
                                                Object obj = new Runnable() { // from class: ih
                                                    @Override // java.lang.Runnable
                                                    public final void run() {
                                                        c31 c31VarC;
                                                        k72 k72Var2 = k72Var;
                                                        mq0 mq0Var2 = mq0Var;
                                                        String str2 = str;
                                                        yz yzVar2 = yzVar;
                                                        aa0 aa0Var2 = aa0Var;
                                                        Trace.beginSection("BackgroundTextMeasurement");
                                                        try {
                                                            ux1 ux1VarH = dy1.h();
                                                            c31 c31Var = ux1VarH instanceof c31 ? (c31) ux1VarH : null;
                                                            if (c31Var == null || (c31VarC = c31Var.C(null, null)) == null) {
                                                                throw new IllegalStateException("Cannot create a mutable snapshot of an read-only snapshot");
                                                            }
                                                            try {
                                                                ux1 ux1VarJ = c31VarC.j();
                                                                try {
                                                                    k72 k72VarP = ra1.p(k72Var2, mq0Var2);
                                                                    t50 t50Var = t50.f;
                                                                    new z7(str2, k72VarP, t50Var, t50Var, aa0Var2, yzVar2).c();
                                                                    ux1.q(ux1VarJ);
                                                                    c31VarC.w().b();
                                                                    c31VarC.c();
                                                                    Trace.endSection();
                                                                } catch (Throwable th) {
                                                                    ux1.q(ux1VarJ);
                                                                    throw th;
                                                                }
                                                            } catch (Throwable th2) {
                                                                try {
                                                                    throw th2;
                                                                } catch (Throwable th3) {
                                                                    c31VarC.c();
                                                                    throw th3;
                                                                }
                                                            }
                                                        } catch (Throwable th4) {
                                                            Trace.endSection();
                                                            throw th4;
                                                        }
                                                    }
                                                };
                                                aa0Var = aa0Var;
                                                he0Var.g0(obj);
                                                objL = obj;
                                                executor.execute((Runnable) objL);
                                            } catch (RejectedExecutionException unused) {
                                                aa0Var = aa0Var;
                                            }
                                        } else {
                                            executor.execute((Runnable) objL);
                                        }
                                    } catch (RejectedExecutionException unused2) {
                                    }
                                    z5 = false;
                                } else {
                                    if ((i20 & 48) == 32) {
                                        z6 = true;
                                    } else {
                                        z6 = false;
                                    }
                                    zD = z6 | he0Var.d(mq0Var.ordinal()) | ((((i20 & 14) ^ 6) <= 4 && he0Var.f(str)) || (i20 & 6) == 4) | he0Var.f(yzVar) | he0Var.h(aa0Var);
                                    objL = he0Var.L();
                                    if (zD) {
                                        Object obj2 = new Runnable() { // from class: ih
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                c31 c31VarC;
                                                k72 k72Var2 = k72Var;
                                                mq0 mq0Var2 = mq0Var;
                                                String str2 = str;
                                                yz yzVar2 = yzVar;
                                                aa0 aa0Var2 = aa0Var;
                                                Trace.beginSection("BackgroundTextMeasurement");
                                                try {
                                                    ux1 ux1VarH = dy1.h();
                                                    c31 c31Var = ux1VarH instanceof c31 ? (c31) ux1VarH : null;
                                                    if (c31Var == null || (c31VarC = c31Var.C(null, null)) == null) {
                                                        throw new IllegalStateException("Cannot create a mutable snapshot of an read-only snapshot");
                                                    }
                                                    try {
                                                        ux1 ux1VarJ = c31VarC.j();
                                                        try {
                                                            k72 k72VarP = ra1.p(k72Var2, mq0Var2);
                                                            t50 t50Var = t50.f;
                                                            new z7(str2, k72VarP, t50Var, t50Var, aa0Var2, yzVar2).c();
                                                            ux1.q(ux1VarJ);
                                                            c31VarC.w().b();
                                                            c31VarC.c();
                                                            Trace.endSection();
                                                        } catch (Throwable th) {
                                                            ux1.q(ux1VarJ);
                                                            throw th;
                                                        }
                                                    } catch (Throwable th2) {
                                                        try {
                                                            throw th2;
                                                        } catch (Throwable th3) {
                                                            c31VarC.c();
                                                            throw th3;
                                                        }
                                                    }
                                                } catch (Throwable th4) {
                                                    Trace.endSection();
                                                    throw th4;
                                                }
                                            }
                                        };
                                        aa0Var = aa0Var;
                                        he0Var.g0(obj2);
                                        objL = obj2;
                                        executor.execute((Runnable) objL);
                                    } else {
                                        Object obj3 = new Runnable() { // from class: ih
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                c31 c31VarC;
                                                k72 k72Var2 = k72Var;
                                                mq0 mq0Var2 = mq0Var;
                                                String str2 = str;
                                                yz yzVar2 = yzVar;
                                                aa0 aa0Var2 = aa0Var;
                                                Trace.beginSection("BackgroundTextMeasurement");
                                                try {
                                                    ux1 ux1VarH = dy1.h();
                                                    c31 c31Var = ux1VarH instanceof c31 ? (c31) ux1VarH : null;
                                                    if (c31Var == null || (c31VarC = c31Var.C(null, null)) == null) {
                                                        throw new IllegalStateException("Cannot create a mutable snapshot of an read-only snapshot");
                                                    }
                                                    try {
                                                        ux1 ux1VarJ = c31VarC.j();
                                                        try {
                                                            k72 k72VarP = ra1.p(k72Var2, mq0Var2);
                                                            t50 t50Var = t50.f;
                                                            new z7(str2, k72VarP, t50Var, t50Var, aa0Var2, yzVar2).c();
                                                            ux1.q(ux1VarJ);
                                                            c31VarC.w().b();
                                                            c31VarC.c();
                                                            Trace.endSection();
                                                        } catch (Throwable th) {
                                                            ux1.q(ux1VarJ);
                                                            throw th;
                                                        }
                                                    } catch (Throwable th2) {
                                                        try {
                                                            throw th2;
                                                        } catch (Throwable th3) {
                                                            c31VarC.c();
                                                            throw th3;
                                                        }
                                                    }
                                                } catch (Throwable th4) {
                                                    Trace.endSection();
                                                    throw th4;
                                                }
                                            }
                                        };
                                        aa0Var = aa0Var;
                                        he0Var.g0(obj3);
                                        objL = obj3;
                                        executor.execute((Runnable) objL);
                                    }
                                    z5 = false;
                                }
                            } else {
                                z5 = false;
                                he0Var.W(1250991751);
                            }
                        }
                    } else {
                        z5 = false;
                        he0Var.W(1250991751);
                    }
                    he0Var.p(z5);
                    he0Var.W(357875859);
                    he0Var.p(z5);
                    i17 = i8;
                    z4 = z2;
                    p01 p01VarC = p01Var.c(new g72(str, k72Var, aa0Var, i17, z4, i3, i16));
                    l6 l6Var = l6.e;
                    int iHashCode = Long.hashCode(he0Var.T);
                    p01 p01VarI = to1.I(he0Var, p01VarC);
                    xe1 xe1VarL = he0Var.l();
                    zr.d.getClass();
                    zc0Var = yr.b;
                    he0Var.Z();
                    if (he0Var.S) {
                        he0Var.k(zc0Var);
                    } else {
                        he0Var.j0();
                    }
                    dw1.z(yr.e, he0Var, l6Var);
                    dw1.z(yr.d, he0Var, xe1VarL);
                    dw1.w(he0Var, yr.g);
                    dw1.z(yr.c, he0Var, p01VarI);
                    dw1.p(he0Var, Integer.valueOf(iHashCode), yr.f);
                    he0Var.p(true);
                } else {
                    he0Var.R();
                    i16 = i12;
                    i17 = i8;
                    z4 = z2;
                }
                el1VarR = he0Var.r();
                if (el1VarR != null) {
                    el1VarR.d = new od0() { // from class: hh
                        @Override // defpackage.od0
                        public final Object g(Object obj4, Object obj5) {
                            ((Integer) obj5).getClass();
                            int iV = ib1.v(i5 | 1);
                            String str2 = str;
                            p01 p01Var2 = p01Var;
                            k72 k72Var2 = k72Var;
                            boolean z7 = i17;
                            boolean z8 = z4;
                            int i21 = i3;
                            boolean z9 = i16;
                            qk.a(str2, p01Var2, k72Var2, z7 ? 1 : 0, z8, i21, z9 ? 1 : 0, (he0) obj4, iV, i6);
                            return nc2.a;
                        }
                    };
                }
            }
            i7 |= 196608;
            z2 = z;
            if ((1572864 & i5) == 0) {
                if (he0Var.d(i3)) {
                    i18 = 1048576;
                } else {
                    i18 = 524288;
                }
                i7 |= i18;
            }
            i11 = i6 & 128;
            if (i11 != 0) {
                i7 |= 12582912;
                i12 = i4;
            } else {
                i12 = i4;
                if ((i5 & 12582912) == 0) {
                    if (he0Var.d(i12)) {
                        i13 = 8388608;
                    } else {
                        i13 = 4194304;
                    }
                    i7 |= i13;
                }
            }
            i14 = i7 | 100663296;
            if ((i6 & 512) != 0) {
                i14 = i7 | 905969664;
            } else if ((805306368 & i5) == 0) {
                if ((1073741824 & i5) == 0) {
                    zH = he0Var.f(null);
                } else {
                    zH = he0Var.h(null);
                }
                if (zH) {
                    i15 = 536870912;
                } else {
                    i15 = 268435456;
                }
                i14 |= i15;
            }
            if ((i14 & 306783379) != 306783378) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (he0Var.O(i14 & 1, z3)) {
                if (i19 != 0) {
                    i8 = 1;
                }
                if (i9 != 0) {
                    z2 = true;
                }
                if (i11 == 0) {
                }
                vy0.Y(i16, i3);
                if (he0Var.j(nu1.a) == null) {
                    h81.m();
                    return;
                }
                he0Var.W(356914239);
                he0Var.p(false);
                final aa0 aa0Var2 = (aa0) he0Var.j(xs.k);
                int i21 = (i14 & 14) | ((i14 >> 3) & 112);
                executor = (Executor) he0Var.j(jh.a);
                if (executor != null) {
                    int length2 = str.length();
                    if (Build.VERSION.SDK_INT >= 28) {
                        z5 = false;
                        he0Var.W(1250991751);
                    } else {
                        z5 = false;
                        he0Var.W(1250991751);
                    }
                } else {
                    z5 = false;
                    he0Var.W(1250991751);
                }
                he0Var.p(z5);
                he0Var.W(357875859);
                he0Var.p(z5);
                i17 = i8;
                z4 = z2;
                p01 p01VarC2 = p01Var.c(new g72(str, k72Var, aa0Var2, i17, z4, i3, i16));
                l6 l6Var2 = l6.e;
                int iHashCode2 = Long.hashCode(he0Var.T);
                p01 p01VarI2 = to1.I(he0Var, p01VarC2);
                xe1 xe1VarL2 = he0Var.l();
                zr.d.getClass();
                zc0Var = yr.b;
                he0Var.Z();
                if (he0Var.S) {
                    he0Var.k(zc0Var);
                } else {
                    he0Var.j0();
                }
                dw1.z(yr.e, he0Var, l6Var2);
                dw1.z(yr.d, he0Var, xe1VarL2);
                dw1.w(he0Var, yr.g);
                dw1.z(yr.c, he0Var, p01VarI2);
                dw1.p(he0Var, Integer.valueOf(iHashCode2), yr.f);
                he0Var.p(true);
            } else {
                he0Var.R();
                i16 = i12;
                i17 = i8;
                z4 = z2;
            }
            el1VarR = he0Var.r();
            if (el1VarR != null) {
                el1VarR.d = new od0() { // from class: hh
                    @Override // defpackage.od0
                    public final Object g(Object obj4, Object obj5) {
                        ((Integer) obj5).getClass();
                        int iV = ib1.v(i5 | 1);
                        String str2 = str;
                        p01 p01Var2 = p01Var;
                        k72 k72Var2 = k72Var;
                        boolean z7 = i17;
                        boolean z8 = z4;
                        int i22 = i3;
                        boolean z9 = i16;
                        qk.a(str2, p01Var2, k72Var2, z7 ? 1 : 0, z8, i22, z9 ? 1 : 0, (he0) obj4, iV, i6);
                        return nc2.a;
                    }
                };
            }
        }
        i7 |= 24576;
        i8 = i2;
        i9 = i6 & 32;
        if (i9 != 0) {
            if ((196608 & i5) == 0) {
                z2 = z;
                if (he0Var.g(z2)) {
                    i10 = 131072;
                } else {
                    i10 = 65536;
                }
                i7 |= i10;
            }
            if ((1572864 & i5) == 0) {
                if (he0Var.d(i3)) {
                    i18 = 1048576;
                } else {
                    i18 = 524288;
                }
                i7 |= i18;
            }
            i11 = i6 & 128;
            if (i11 != 0) {
                i7 |= 12582912;
                i12 = i4;
            } else {
                i12 = i4;
                if ((i5 & 12582912) == 0) {
                    if (he0Var.d(i12)) {
                        i13 = 8388608;
                    } else {
                        i13 = 4194304;
                    }
                    i7 |= i13;
                }
            }
            i14 = i7 | 100663296;
            if ((i6 & 512) != 0) {
                i14 = i7 | 905969664;
            } else if ((805306368 & i5) == 0) {
                if ((1073741824 & i5) == 0) {
                    zH = he0Var.f(null);
                } else {
                    zH = he0Var.h(null);
                }
                if (zH) {
                    i15 = 536870912;
                } else {
                    i15 = 268435456;
                }
                i14 |= i15;
            }
            if ((i14 & 306783379) != 306783378) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (he0Var.O(i14 & 1, z3)) {
                if (i19 != 0) {
                    i8 = 1;
                }
                if (i9 != 0) {
                    z2 = true;
                }
                if (i11 == 0) {
                }
                vy0.Y(i16, i3);
                if (he0Var.j(nu1.a) == null) {
                    h81.m();
                    return;
                }
                he0Var.W(356914239);
                he0Var.p(false);
                final aa0 aa0Var3 = (aa0) he0Var.j(xs.k);
                int i22 = (i14 & 14) | ((i14 >> 3) & 112);
                executor = (Executor) he0Var.j(jh.a);
                if (executor != null) {
                    int length3 = str.length();
                    if (Build.VERSION.SDK_INT >= 28) {
                        z5 = false;
                        he0Var.W(1250991751);
                    } else {
                        z5 = false;
                        he0Var.W(1250991751);
                    }
                } else {
                    z5 = false;
                    he0Var.W(1250991751);
                }
                he0Var.p(z5);
                he0Var.W(357875859);
                he0Var.p(z5);
                i17 = i8;
                z4 = z2;
                p01 p01VarC3 = p01Var.c(new g72(str, k72Var, aa0Var3, i17, z4, i3, i16));
                l6 l6Var3 = l6.e;
                int iHashCode3 = Long.hashCode(he0Var.T);
                p01 p01VarI3 = to1.I(he0Var, p01VarC3);
                xe1 xe1VarL3 = he0Var.l();
                zr.d.getClass();
                zc0Var = yr.b;
                he0Var.Z();
                if (he0Var.S) {
                    he0Var.k(zc0Var);
                } else {
                    he0Var.j0();
                }
                dw1.z(yr.e, he0Var, l6Var3);
                dw1.z(yr.d, he0Var, xe1VarL3);
                dw1.w(he0Var, yr.g);
                dw1.z(yr.c, he0Var, p01VarI3);
                dw1.p(he0Var, Integer.valueOf(iHashCode3), yr.f);
                he0Var.p(true);
            } else {
                he0Var.R();
                i16 = i12;
                i17 = i8;
                z4 = z2;
            }
            el1VarR = he0Var.r();
            if (el1VarR != null) {
                el1VarR.d = new od0() { // from class: hh
                    @Override // defpackage.od0
                    public final Object g(Object obj4, Object obj5) {
                        ((Integer) obj5).getClass();
                        int iV = ib1.v(i5 | 1);
                        String str2 = str;
                        p01 p01Var2 = p01Var;
                        k72 k72Var2 = k72Var;
                        boolean z7 = i17;
                        boolean z8 = z4;
                        int i23 = i3;
                        boolean z9 = i16;
                        qk.a(str2, p01Var2, k72Var2, z7 ? 1 : 0, z8, i23, z9 ? 1 : 0, (he0) obj4, iV, i6);
                        return nc2.a;
                    }
                };
            }
        }
        i7 |= 196608;
        z2 = z;
        if ((1572864 & i5) == 0) {
            if (he0Var.d(i3)) {
                i18 = 1048576;
            } else {
                i18 = 524288;
            }
            i7 |= i18;
        }
        i11 = i6 & 128;
        if (i11 != 0) {
            i7 |= 12582912;
            i12 = i4;
        } else {
            i12 = i4;
            if ((i5 & 12582912) == 0) {
                if (he0Var.d(i12)) {
                    i13 = 8388608;
                } else {
                    i13 = 4194304;
                }
                i7 |= i13;
            }
        }
        i14 = i7 | 100663296;
        if ((i6 & 512) != 0) {
            i14 = i7 | 905969664;
        } else if ((805306368 & i5) == 0) {
            if ((1073741824 & i5) == 0) {
                zH = he0Var.f(null);
            } else {
                zH = he0Var.h(null);
            }
            if (zH) {
                i15 = 536870912;
            } else {
                i15 = 268435456;
            }
            i14 |= i15;
        }
        if ((i14 & 306783379) != 306783378) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (he0Var.O(i14 & 1, z3)) {
            if (i19 != 0) {
                i8 = 1;
            }
            if (i9 != 0) {
                z2 = true;
            }
            if (i11 == 0) {
            }
            vy0.Y(i16, i3);
            if (he0Var.j(nu1.a) == null) {
                h81.m();
                return;
            }
            he0Var.W(356914239);
            he0Var.p(false);
            final aa0 aa0Var4 = (aa0) he0Var.j(xs.k);
            int i23 = (i14 & 14) | ((i14 >> 3) & 112);
            executor = (Executor) he0Var.j(jh.a);
            if (executor != null) {
                int length4 = str.length();
                if (Build.VERSION.SDK_INT >= 28) {
                    z5 = false;
                    he0Var.W(1250991751);
                } else {
                    z5 = false;
                    he0Var.W(1250991751);
                }
            } else {
                z5 = false;
                he0Var.W(1250991751);
            }
            he0Var.p(z5);
            he0Var.W(357875859);
            he0Var.p(z5);
            i17 = i8;
            z4 = z2;
            p01 p01VarC4 = p01Var.c(new g72(str, k72Var, aa0Var4, i17, z4, i3, i16));
            l6 l6Var4 = l6.e;
            int iHashCode4 = Long.hashCode(he0Var.T);
            p01 p01VarI4 = to1.I(he0Var, p01VarC4);
            xe1 xe1VarL4 = he0Var.l();
            zr.d.getClass();
            zc0Var = yr.b;
            he0Var.Z();
            if (he0Var.S) {
                he0Var.k(zc0Var);
            } else {
                he0Var.j0();
            }
            dw1.z(yr.e, he0Var, l6Var4);
            dw1.z(yr.d, he0Var, xe1VarL4);
            dw1.w(he0Var, yr.g);
            dw1.z(yr.c, he0Var, p01VarI4);
            dw1.p(he0Var, Integer.valueOf(iHashCode4), yr.f);
            he0Var.p(true);
        } else {
            he0Var.R();
            i16 = i12;
            i17 = i8;
            z4 = z2;
        }
        el1VarR = he0Var.r();
        if (el1VarR != null) {
            el1VarR.d = new od0() { // from class: hh
                @Override // defpackage.od0
                public final Object g(Object obj4, Object obj5) {
                    ((Integer) obj5).getClass();
                    int iV = ib1.v(i5 | 1);
                    String str2 = str;
                    p01 p01Var2 = p01Var;
                    k72 k72Var2 = k72Var;
                    boolean z7 = i17;
                    boolean z8 = z4;
                    int i24 = i3;
                    boolean z9 = i16;
                    qk.a(str2, p01Var2, k72Var2, z7 ? 1 : 0, z8, i24, z9 ? 1 : 0, (he0) obj4, iV, i6);
                    return nc2.a;
                }
            };
        }
    }

    public static final c00 b(Context context) {
        float f2 = context.getResources().getConfiguration().fontScale;
        float f3 = context.getResources().getDisplayMetrics().density;
        ta0 ta0VarA = ua0.a(f2);
        if (ta0VarA == null) {
            ta0VarA = new hv0(f2);
        }
        return new c00(f3, f2, ta0VarA);
    }

    public static final void c(Object obj, kd0 kd0Var, he0 he0Var) {
        boolean zF = he0Var.f(obj);
        Object objL = he0Var.L();
        if (zF || objL == fs.a) {
            objL = new p10(kd0Var);
            he0Var.g0(objL);
        }
    }

    public static final void d(Object obj, Object obj2, kd0 kd0Var, he0 he0Var) {
        boolean zF = he0Var.f(obj) | he0Var.f(obj2);
        Object objL = he0Var.L();
        if (zF || objL == fs.a) {
            objL = new p10(kd0Var);
            he0Var.g0(objL);
        }
    }

    public static final void e(od0 od0Var, he0 he0Var, Object obj) {
        iw iwVar = he0Var.R;
        boolean zF = he0Var.f(obj);
        Object objL = he0Var.L();
        if (zF || objL == fs.a) {
            objL = new hq0(iwVar, od0Var);
            he0Var.g0(objL);
        }
    }

    public static final void f(Object obj, Object obj2, od0 od0Var, he0 he0Var) {
        iw iwVar = he0Var.R;
        boolean zF = he0Var.f(obj) | he0Var.f(obj2);
        Object objL = he0Var.L();
        if (zF || objL == fs.a) {
            objL = new hq0(iwVar, od0Var);
            he0Var.g0(objL);
        }
    }

    /* JADX WARN: Code duplicated, block: B:173:0x0294  */
    /* JADX WARN: Code duplicated, block: B:197:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:211:0x0311  */
    /* JADX WARN: Code duplicated, block: B:214:0x032e  */
    /* JADX WARN: Code duplicated, block: B:225:0x0358  */
    /* JADX WARN: Code duplicated, block: B:227:0x036d  */
    public static final void h(final p01 p01Var, mt0 mt0Var, final ac1 ac1Var, final jy jyVar, final boolean z, final t6 t6Var, final nh nhVar, final we weVar, kd0 kd0Var, he0 he0Var, final int i2, final int i3) {
        int i4;
        int i5;
        kd0 kd0Var2;
        mt0 mt0Var2;
        boolean z2;
        Object obj;
        boolean z3;
        boolean z4;
        boolean zF;
        Object ft0Var;
        mt0 mt0Var3;
        boolean z5;
        fp0 fp0Var;
        ua1 ua1Var;
        p01 p01VarI;
        boolean zD;
        Object objL;
        he0Var.X(924924659);
        if ((i2 & 6) == 0) {
            i4 = (he0Var.f(p01Var) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= he0Var.f(mt0Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= he0Var.f(ac1Var) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= he0Var.g(false) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i4 |= he0Var.g(true) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i4 |= he0Var.f(jyVar) ? 131072 : 65536;
        }
        if ((i2 & 1572864) == 0) {
            i4 |= he0Var.g(z) ? 1048576 : 524288;
        }
        if ((i2 & 12582912) == 0) {
            i4 |= he0Var.f(t6Var) ? 8388608 : 4194304;
        }
        if ((i2 & 100663296) == 0) {
            i4 |= 33554432;
        }
        if ((i2 & 805306368) == 0) {
            i4 |= he0Var.f(nhVar) ? 536870912 : 268435456;
        }
        if ((i3 & 6) == 0) {
            i5 = i3 | (he0Var.f(weVar) ? 4 : 2);
        } else {
            i5 = i3;
        }
        int i6 = i5 | 432;
        if ((i3 & 3072) == 0) {
            kd0Var2 = kd0Var;
            i6 |= he0Var.h(kd0Var2) ? 2048 : 1024;
        } else {
            kd0Var2 = kd0Var;
        }
        if (he0Var.O(i4 & 1, ((i4 & 306783379) == 306783378 && (i6 & 1171) == 1170) ? false : true)) {
            he0Var.T();
            if ((i2 & 1) != 0 && !he0Var.y()) {
                he0Var.R();
            }
            int i7 = i4 & (-234881025);
            he0Var.q();
            int i8 = i7 >> 3;
            int i9 = i8 & 14;
            int i10 = i9 | ((i6 >> 6) & 112);
            d31 d31VarQ = u71.q(kd0Var, he0Var);
            boolean z6 = (((i10 & 14) ^ 6) > 4 && he0Var.f(mt0Var)) || (i10 & 6) == 4;
            Object objL2 = he0Var.L();
            Object obj2 = fs.a;
            if (z6 || objL2 == obj2) {
                vr0 vr0Var = new vr0();
                vr0Var.a = new gd1(Integer.MAX_VALUE);
                vr0Var.b = new gd1(Integer.MAX_VALUE);
                v01 v01Var = v01.o;
                byte b = 4;
                s9 s9Var = new s9(d31VarQ, b);
                ke keVar = jy1.a;
                objL2 = new ct0(new h00(new kg(new h00(s9Var, v01Var), mt0Var, vr0Var, b), v01Var), wz1.class, "value", "getValue()Ljava/lang/Object;", 0, (byte) 0);
                he0Var.g0(objL2);
            }
            fp0 fp0Var2 = (fp0) objL2;
            int i11 = i7 >> 9;
            int i12 = i9 | (i11 & 112);
            boolean z7 = ((((i12 & 112) ^ 48) > 32 && he0Var.g(true)) || (i12 & 48) == 32) | ((((i12 & 14) ^ 6) > 4 && he0Var.f(mt0Var)) || (i12 & 6) == 4);
            Object objL3 = he0Var.L();
            if (z7 || objL3 == obj2) {
                objL3 = new ss0(mt0Var);
                he0Var.g0(objL3);
            }
            ss0 ss0Var = (ss0) objL3;
            Object objL4 = he0Var.L();
            if (objL4 == obj2) {
                objL4 = y(he0Var);
                he0Var.g0(objL4);
            }
            rw rwVar = (rw) objL4;
            af0 af0Var = (af0) he0Var.j(xs.g);
            sw0 sw0Var = !((Boolean) he0Var.j(xs.w)).booleanValue() ? g02.a : null;
            int i13 = i6 << 18;
            int i14 = (i7 & 65520) | (i11 & 3670016) | (i13 & 29360128) | (i13 & 234881024) | ((i6 << 27) & 1879048192);
            boolean z8 = ((((i14 & 896) ^ 384) > 256 && he0Var.f(ac1Var)) || (i14 & 384) == 256) | ((((i14 & 112) ^ 48) > 32 && he0Var.f(mt0Var)) || (i14 & 48) == 32) | ((((i14 & 7168) ^ 3072) > 2048 && he0Var.g(false)) || (i14 & 3072) == 2048);
            if (((57344 & i14) ^ 24576) > 16384 && he0Var.g(true)) {
                z2 = true;
            } else if ((i14 & 24576) == 16384) {
                z2 = true;
            } else {
                z2 = false;
            }
            boolean zD2 = z8 | z2 | he0Var.d(0) | ((((i14 & 3670016) ^ 1572864) > 1048576 && he0Var.f(nhVar)) || (i14 & 1572864) == 1048576);
            if (((i14 & 29360128) ^ 12582912) > 8388608) {
                obj = null;
                if (he0Var.f(null)) {
                    z3 = true;
                }
                boolean z9 = zD2 | z3;
                if (((i14 & 234881024) ^ 100663296) > 67108864 || !he0Var.f(obj)) {
                    z4 = false;
                } else {
                    z4 = true;
                }
                zF = z4 | z9 | ((((i14 & 1879048192) ^ 805306368) <= 536870912 && he0Var.f(weVar)) || (i14 & 805306368) == 536870912) | he0Var.f(af0Var) | he0Var.f(sw0Var);
                Object objL5 = he0Var.L();
                if (!zF || objL5 == obj2) {
                    mt0Var3 = mt0Var;
                    z5 = true;
                    ft0Var = new ft0(mt0Var3, ac1Var, fp0Var2, weVar, rwVar, af0Var, sw0Var, nhVar);
                    fp0Var = fp0Var2;
                    he0Var.g0(ft0Var);
                } else {
                    ft0Var = objL5;
                    fp0Var = fp0Var2;
                    z5 = true;
                    mt0Var3 = mt0Var;
                }
                ft0 ft0Var2 = (ft0) ft0Var;
                ua1Var = ua1.f;
                if (z) {
                    he0Var.W(-2077147368);
                    if ((((i8 & 14) ^ 6) > 4 || !he0Var.f(mt0Var3)) && (i8 & 6) != 4) {
                    }
                    zD = z5 | he0Var.d(0);
                    objL = he0Var.L();
                    if (zD || objL == obj2) {
                        objL = new ys0(mt0Var3);
                        he0Var.g0(objL);
                    }
                    p01VarI = yi.I((ys0) objL, mt0Var3.o, ua1Var);
                    he0Var.p(false);
                } else {
                    he0Var.W(-2076718545);
                    he0Var.p(false);
                    p01VarI = m01.a;
                }
                p01 p01VarD = wi2.D(tx.g0(p01Var.c(mt0Var3.l).c(mt0Var3.m), fp0Var, ss0Var, ua1Var, z).c(p01VarI).c((p01) mt0Var3.n.i), mt0Var3, ua1Var, t6Var, z, jyVar, mt0Var3.g);
                mt0Var2 = mt0Var3;
                p5.e(fp0Var, p01VarD, mt0Var2.p, ft0Var2, he0Var, 0);
            } else {
                obj = null;
            }
            z3 = false;
            boolean z10 = zD2 | z3;
            if (((i14 & 234881024) ^ 100663296) > 67108864) {
                z4 = false;
            } else {
                z4 = false;
            }
            zF = z4 | z10 | ((((i14 & 1879048192) ^ 805306368) <= 536870912 && he0Var.f(weVar)) || (i14 & 805306368) == 536870912) | he0Var.f(af0Var) | he0Var.f(sw0Var);
            Object objL6 = he0Var.L();
            if (zF) {
                mt0Var3 = mt0Var;
                z5 = true;
                ft0Var = new ft0(mt0Var3, ac1Var, fp0Var2, weVar, rwVar, af0Var, sw0Var, nhVar);
                fp0Var = fp0Var2;
                he0Var.g0(ft0Var);
            } else {
                mt0Var3 = mt0Var;
                z5 = true;
                ft0Var = new ft0(mt0Var3, ac1Var, fp0Var2, weVar, rwVar, af0Var, sw0Var, nhVar);
                fp0Var = fp0Var2;
                he0Var.g0(ft0Var);
            }
            ft0 ft0Var3 = (ft0) ft0Var;
            ua1Var = ua1.f;
            if (z) {
                he0Var.W(-2077147368);
                z5 = ((i8 & 14) ^ 6) > 4 ? false : false;
                zD = z5 | he0Var.d(0);
                objL = he0Var.L();
                if (zD) {
                    objL = new ys0(mt0Var3);
                    he0Var.g0(objL);
                } else {
                    objL = new ys0(mt0Var3);
                    he0Var.g0(objL);
                }
                p01VarI = yi.I((ys0) objL, mt0Var3.o, ua1Var);
                he0Var.p(false);
            } else {
                he0Var.W(-2076718545);
                he0Var.p(false);
                p01VarI = m01.a;
            }
            p01 p01VarD2 = wi2.D(tx.g0(p01Var.c(mt0Var3.l).c(mt0Var3.m), fp0Var, ss0Var, ua1Var, z).c(p01VarI).c((p01) mt0Var3.n.i), mt0Var3, ua1Var, t6Var, z, jyVar, mt0Var3.g);
            mt0Var2 = mt0Var3;
            p5.e(fp0Var, p01VarD2, mt0Var2.p, ft0Var3, he0Var, 0);
        } else {
            mt0Var2 = mt0Var;
            he0Var.R();
        }
        el1 el1VarR = he0Var.r();
        if (el1VarR != null) {
            final mt0 mt0Var4 = mt0Var2;
            final kd0 kd0Var3 = kd0Var2;
            el1VarR.d = new od0() { // from class: dt0
                @Override // defpackage.od0
                public final Object g(Object obj3, Object obj4) {
                    ((Integer) obj4).getClass();
                    qk.h(p01Var, mt0Var4, ac1Var, jyVar, z, t6Var, nhVar, weVar, kd0Var3, (he0) obj3, ib1.v(i2 | 1), ib1.v(i3));
                    return nc2.a;
                }
            };
        }
    }

    public static rw1 i(int i2, gk gkVar) {
        int i3 = (i2 & 1) != 0 ? 0 : 1;
        int i4 = (i2 & 2) == 0 ? 16 : 0;
        if (i3 <= 0 && i4 <= 0 && gkVar != gk.f) {
            h81.p(gkVar, "replay or extraBufferCapacity must be positive with non-default onBufferOverflow strategy ");
            return null;
        }
        int i5 = i4 + i3;
        if (i5 < 0) {
            i5 = Integer.MAX_VALUE;
        }
        return new rw1(i3, i5, gkVar);
    }

    public static final void j(zc0 zc0Var, he0 he0Var) {
        pa1 pa1Var = he0Var.M.b.a;
        pa1Var.t(da1.c);
        oa1.q(pa1Var, 0, zc0Var);
    }

    public static boolean k(double d, double d2, double d3) {
        return ((d2 - d) + 25.132741228718345d) % 6.283185307179586d < ((d3 - d) + 25.132741228718345d) % 6.283185307179586d;
    }

    public static final rl1 l(lq0 lq0Var) {
        lq0 lq0VarK = lq0Var.k();
        return lq0VarK != null ? lq0VarK.M(lq0Var, true) : new rl1(0.0f, 0.0f, (int) (lq0Var.Q() >> 32), (int) (lq0Var.Q() & 4294967295L));
    }

    public static final rl1 m(lq0 lq0Var, boolean z) {
        lq0 lq0VarA = A(lq0Var);
        float fQ = (int) (lq0VarA.Q() >> 32);
        float fQ2 = (int) (lq0VarA.Q() & 4294967295L);
        rl1 rl1VarM = lq0VarA.M(lq0Var, z);
        float f2 = rl1VarM.a;
        if (z) {
            if (f2 < 0.0f) {
                f2 = 0.0f;
            }
            if (f2 > fQ) {
                f2 = fQ;
            }
        }
        float f3 = rl1VarM.b;
        if (z) {
            if (f3 < 0.0f) {
                f3 = 0.0f;
            }
            if (f3 > fQ2) {
                f3 = fQ2;
            }
        }
        float f4 = rl1VarM.c;
        if (z) {
            if (f4 < 0.0f) {
                f4 = 0.0f;
            }
            if (f4 <= fQ) {
                fQ = f4;
            }
            f4 = fQ;
        }
        float f5 = rl1VarM.d;
        if (z) {
            float f6 = f5 >= 0.0f ? f5 : 0.0f;
            if (f6 <= fQ2) {
                fQ2 = f6;
            }
            f5 = fQ2;
        }
        if (f2 == f4 || f3 == f5) {
            return rl1.e;
        }
        long jI = lq0VarA.i((((long) Float.floatToRawIntBits(f2)) << 32) | (((long) Float.floatToRawIntBits(f3)) & 4294967295L));
        long jI2 = lq0VarA.i((((long) Float.floatToRawIntBits(f4)) << 32) | (((long) Float.floatToRawIntBits(f3)) & 4294967295L));
        long jI3 = lq0VarA.i((((long) Float.floatToRawIntBits(f4)) << 32) | (((long) Float.floatToRawIntBits(f5)) & 4294967295L));
        long jI4 = lq0VarA.i((((long) Float.floatToRawIntBits(f5)) & 4294967295L) | (((long) Float.floatToRawIntBits(f2)) << 32));
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jI >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jI2 >> 32));
        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (jI4 >> 32));
        float fIntBitsToFloat4 = Float.intBitsToFloat((int) (jI3 >> 32));
        float fMin = Math.min(fIntBitsToFloat, Math.min(fIntBitsToFloat2, Math.min(fIntBitsToFloat3, fIntBitsToFloat4)));
        float fMax = Math.max(fIntBitsToFloat, Math.max(fIntBitsToFloat2, Math.max(fIntBitsToFloat3, fIntBitsToFloat4)));
        float fIntBitsToFloat5 = Float.intBitsToFloat((int) (jI & 4294967295L));
        float fIntBitsToFloat6 = Float.intBitsToFloat((int) (jI2 & 4294967295L));
        float fIntBitsToFloat7 = Float.intBitsToFloat((int) (jI4 & 4294967295L));
        float fIntBitsToFloat8 = Float.intBitsToFloat((int) (jI3 & 4294967295L));
        return new rl1(fMin, Math.min(fIntBitsToFloat5, Math.min(fIntBitsToFloat6, Math.min(fIntBitsToFloat7, fIntBitsToFloat8))), fMax, Math.max(fIntBitsToFloat5, Math.max(fIntBitsToFloat6, Math.max(fIntBitsToFloat7, fIntBitsToFloat8))));
    }

    public static final float n(ac1 ac1Var, mq0 mq0Var) {
        return mq0Var == mq0.f ? ac1Var.b(mq0Var) : ac1Var.a(mq0Var);
    }

    public static final float o(ac1 ac1Var, mq0 mq0Var) {
        return mq0Var == mq0.f ? ac1Var.a(mq0Var) : ac1Var.b(mq0Var);
    }

    public static final void p(iw iwVar, CancellationException cancellationException) {
        mn0 mn0Var = (mn0) iwVar.u(o3.V);
        if (mn0Var != null) {
            mn0Var.d(cancellationException);
        }
    }

    public static final void q(long j2, long j3, long j4) {
        if ((j3 | j4) < 0 || j3 > j2 || j2 - j3 < j4) {
            throw new ArrayIndexOutOfBoundsException("size=" + j2 + " offset=" + j3 + " byteCount=" + j4);
        }
    }

    public static final void r(long j2, ua1 ua1Var) {
        if (ua1Var == ua1.f) {
            if (du.g(j2) != Integer.MAX_VALUE) {
                return;
            }
            nk0.c("Vertically scrollable component was measured with an infinity maximum height constraints, which is disallowed. One of the common reasons is nesting layouts like LazyColumn and Column(Modifier.verticalScroll()). If you want to add a header before the list of items please add a header as a separate item() before the main items() inside the LazyColumn scope. There could be other reasons for this to happen: your ComposeView was added into a LinearLayout with some weight, you applied Modifier.wrapContentSize(unbounded = true) or wrote a custom layout. Please try to remove the source of infinite constraints in the hierarchy above the scrolling container.");
        } else {
            if (du.h(j2) != Integer.MAX_VALUE) {
                return;
            }
            nk0.c("Horizontally scrollable component was measured with an infinity maximum width constraints, which is disallowed. One of the common reasons is nesting layouts like LazyRow and Row(Modifier.horizontalScroll()). If you want to add a header before the list of items please add a header as a separate item() before the main items() inside the LazyRow scope. There could be other reasons for this to happen: your ComposeView was added into a LinearLayout with some weight, you applied Modifier.wrapContentSize(unbounded = true) or wrote a custom layout. Please try to remove the source of infinite constraints in the hierarchy above the scrolling container.");
        }
    }

    public static double s(double d) {
        int i2;
        double dPow = Math.pow(Math.abs(d), 0.42d);
        if (d < 0.0d) {
            i2 = -1;
        } else {
            i2 = d == 0.0d ? 0 : 1;
        }
        return ((((double) i2) * 400.0d) * dPow) / (dPow + 27.13d);
    }

    public static final boolean t(t90 t90Var, boolean z) {
        int iOrdinal = t90Var.J0().ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                t90 t90VarX = tx.X(t90Var);
                if (!(t90VarX != null ? t(t90VarX, z) : true)) {
                    return false;
                }
                t90Var.F0(s90.g, s90.h);
                return true;
            }
            if (iOrdinal == 2) {
                return z;
            }
            if (iOrdinal != 3) {
                dk.n();
                return false;
            }
        }
        return true;
    }

    public static int u(Comparable comparable, Comparable comparable2) {
        if (comparable == comparable2) {
            return 0;
        }
        if (comparable == null) {
            return -1;
        }
        if (comparable2 == null) {
            return 1;
        }
        return comparable.compareTo(comparable2);
    }

    public static void v(o41 o41Var, String str, uq uqVar) {
        w51 w51Var = o41Var.f;
        w51Var.getClass();
        o41Var.h.add(new mr((lr) w51Var.b(wi2.s(lr.class)), str, uqVar).a());
    }

    public static final float w(long j2, long j3) {
        return Math.min(Float.intBitsToFloat((int) (j3 >> 32)) / Float.intBitsToFloat((int) (j2 >> 32)), Float.intBitsToFloat((int) (j3 & 4294967295L)) / Float.intBitsToFloat((int) (j2 & 4294967295L)));
    }

    public static Handler x(Looper looper) {
        if (Build.VERSION.SDK_INT >= 28) {
            return vu.b(looper);
        }
        try {
            return (Handler) Handler.class.getDeclaredConstructor(Looper.class, Handler.Callback.class, Boolean.TYPE).newInstance(looper, null, Boolean.TRUE);
        } catch (IllegalAccessException e) {
            e = e;
            Log.w("HandlerCompat", "Unable to invoke Handler(Looper, Callback, boolean) constructor", e);
            return new Handler(looper);
        } catch (InstantiationException e2) {
            e = e2;
            Log.w("HandlerCompat", "Unable to invoke Handler(Looper, Callback, boolean) constructor", e);
            return new Handler(looper);
        } catch (NoSuchMethodException e3) {
            e = e3;
            Log.w("HandlerCompat", "Unable to invoke Handler(Looper, Callback, boolean) constructor", e);
            return new Handler(looper);
        } catch (InvocationTargetException e4) {
            Throwable cause = e4.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException(cause);
        }
    }

    public static final rw y(he0 he0Var) {
        return new mm1(he0Var.R);
    }

    public static final void z(iw iwVar) {
        mn0 mn0Var = (mn0) iwVar.u(o3.V);
        if (mn0Var != null && !mn0Var.b()) {
            throw mn0Var.w();
        }
    }
}
