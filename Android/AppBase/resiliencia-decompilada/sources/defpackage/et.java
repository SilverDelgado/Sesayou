package defpackage;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.SocketTimeoutException;
import java.security.cert.CertificateException;
import java.util.regex.Pattern;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class et {
    public static final et b = new et((byte) 0);
    public final /* synthetic */ byte a;

    public et(i81 i81Var) {
        this.a = (byte) 4;
    }

    public static int c(nn1 nn1Var, int i) {
        String strB = nn1.b(nn1Var, "Retry-After");
        if (strB == null) {
            return i;
        }
        Pattern patternCompile = Pattern.compile("\\d+");
        patternCompile.getClass();
        if (!patternCompile.matcher(strB).matches()) {
            return Integer.MAX_VALUE;
        }
        Integer numValueOf = Integer.valueOf(strB);
        numValueOf.getClass();
        return numValueOf.intValue();
    }

    /* JADX WARN: Code duplicated, block: B:61:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:70:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:75:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:79:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:85:0x0102 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:86:0x0104  */
    /* JADX WARN: Code duplicated, block: B:89:0x010d  */
    /* JADX WARN: Code duplicated, block: B:92:0x0132  */
    public ed a(nn1 nn1Var, nn nnVar) throws ProtocolException {
        String strB;
        ed edVar;
        hi0 hi0Var;
        ii0 ii0VarA;
        mg mgVarD;
        boolean z;
        zk1 zk1Var;
        cp1 cp1Var = (nnVar == null || (zk1Var = (zk1) nnVar.e) == null) ? null : zk1Var.b;
        int i = nn1Var.i;
        String str = (String) nn1Var.f.c;
        if (i == 307 || i == 308) {
            strB = nn1.b(nn1Var, "Location");
            edVar = nn1Var.f;
            if (strB != null) {
                ii0 ii0Var = (ii0) edVar.b;
                ii0Var.getClass();
                try {
                    hi0Var = new hi0();
                    hi0Var.c(ii0Var, strB);
                } catch (IllegalArgumentException unused) {
                    hi0Var = null;
                }
                if (hi0Var != null) {
                    ii0VarA = hi0Var.a();
                } else {
                    ii0VarA = null;
                }
                if (ii0VarA != null) {
                    sm.d(ii0VarA.a, ((ii0) edVar.b).a);
                    mgVarD = edVar.d();
                    if (wi2.z(str)) {
                        int i2 = nn1Var.i;
                        z = !str.equals("PROPFIND") || i2 == 308 || i2 == 307;
                        if (!str.equals("PROPFIND") || i2 == 308 || i2 == 307) {
                            mgVarD.s(str, z ? (xm1) edVar.e : null);
                        } else {
                            mgVarD.s("GET", null);
                        }
                        if (!z) {
                            ((p1) mgVarD.c).x("Transfer-Encoding");
                            ((p1) mgVarD.c).x("Content-Length");
                            ((p1) mgVarD.c).x("Content-Type");
                        }
                    }
                    if (!cd2.a((ii0) edVar.b, ii0VarA)) {
                        ((p1) mgVarD.c).x("Authorization");
                    }
                    mgVarD.a = ii0VarA;
                    return mgVarD.f();
                }
            }
        } else {
            if (i == 401) {
                return null;
            }
            if (i != 421) {
                if (i == 503) {
                    nn1 nn1Var2 = nn1Var.o;
                    if ((nn1Var2 == null || nn1Var2.i != 503) && c(nn1Var, Integer.MAX_VALUE) == 0) {
                        return nn1Var.f;
                    }
                } else {
                    if (i == 407) {
                        cp1Var.getClass();
                        if (cp1Var.b.type() == Proxy.Type.HTTP) {
                            return null;
                        }
                        throw new ProtocolException("Received HTTP_PROXY_AUTH (407) code while not using proxy");
                    }
                    if (i != 408) {
                        switch (i) {
                            case 300:
                            case 301:
                            case 302:
                            case 303:
                                strB = nn1.b(nn1Var, "Location");
                                edVar = nn1Var.f;
                                if (strB != null) {
                                    ii0 ii0Var2 = (ii0) edVar.b;
                                    ii0Var2.getClass();
                                    hi0Var = new hi0();
                                    hi0Var.c(ii0Var2, strB);
                                    if (hi0Var != null) {
                                        ii0VarA = hi0Var.a();
                                    } else {
                                        ii0VarA = null;
                                    }
                                    if (ii0VarA != null) {
                                        sm.d(ii0VarA.a, ((ii0) edVar.b).a);
                                        mgVarD = edVar.d();
                                        if (wi2.z(str)) {
                                            int i3 = nn1Var.i;
                                            if (str.equals("PROPFIND")) {
                                            }
                                            if (str.equals("PROPFIND")) {
                                                mgVarD.s(str, z ? (xm1) edVar.e : null);
                                            } else {
                                                mgVarD.s(str, z ? (xm1) edVar.e : null);
                                            }
                                            if (!z) {
                                                ((p1) mgVarD.c).x("Transfer-Encoding");
                                                ((p1) mgVarD.c).x("Content-Length");
                                                ((p1) mgVarD.c).x("Content-Type");
                                            }
                                        }
                                        if (!cd2.a((ii0) edVar.b, ii0VarA)) {
                                            ((p1) mgVarD.c).x("Authorization");
                                        }
                                        mgVarD.a = ii0VarA;
                                        return mgVarD.f();
                                    }
                                }
                            default:
                                return null;
                        }
                    } else {
                        nn1 nn1Var3 = nn1Var.o;
                        if ((nn1Var3 == null || nn1Var3.i != 408) && c(nn1Var, 0) <= 0) {
                            return nn1Var.f;
                        }
                    }
                }
            } else if (nnVar != null && !sm.d(((y60) nnVar.c).b.f.d, ((zk1) nnVar.e).b.a.f.d)) {
                zk1 zk1Var2 = (zk1) nnVar.e;
                synchronized (zk1Var2) {
                    zk1Var2.k = true;
                }
                return nn1Var.f;
            }
        }
        return null;
    }

    public boolean b(IOException iOException, wk1 wk1Var, ed edVar, boolean z) {
        boolean zQ;
        oc ocVar;
        zk1 zk1Var;
        if ((!z || !(iOException instanceof FileNotFoundException)) && !(iOException instanceof ProtocolException) && (!(iOException instanceof InterruptedIOException) ? (!(iOException instanceof SSLHandshakeException) || !(iOException.getCause() instanceof CertificateException)) && !(iOException instanceof SSLPeerUnverifiedException) : (iOException instanceof SocketTimeoutException) && !z)) {
            y60 y60Var = wk1Var.l;
            y60Var.getClass();
            int i = y60Var.f;
            if (i == 0 && y60Var.g == 0 && y60Var.h == 0) {
                zQ = false;
            } else if (y60Var.i != null) {
                zQ = true;
            } else {
                cp1 cp1Var = null;
                if (i <= 1 && y60Var.g <= 1 && y60Var.h <= 0 && (zk1Var = y60Var.c.m) != null) {
                    synchronized (zk1Var) {
                        if (zk1Var.l == 0 && cd2.a(zk1Var.b.a.f, y60Var.b.f)) {
                            cp1Var = zk1Var.b;
                        }
                    }
                }
                if (cp1Var != null) {
                    y60Var.i = cp1Var;
                } else {
                    tj0 tj0Var = y60Var.d;
                    if ((tj0Var == null || !tj0Var.a()) && (ocVar = y60Var.e) != null) {
                        zQ = ocVar.q();
                    }
                }
                zQ = true;
            }
            if (zQ) {
                return true;
            }
        }
        return false;
    }

    public /* synthetic */ et(byte b2) {
        this.a = b2;
    }
}
