package defpackage;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class bl1 {
    public final wk1 a;
    public final ArrayList b;
    public final int c;
    public final nn d;
    public final ed e;
    public int f;

    public bl1(wk1 wk1Var, ArrayList arrayList, int i, nn nnVar, ed edVar) {
        this.a = wk1Var;
        this.b = arrayList;
        this.c = i;
        this.d = nnVar;
        this.e = edVar;
    }

    public static bl1 a(bl1 bl1Var, int i, nn nnVar, ed edVar, int i2) {
        if ((i2 & 1) != 0) {
            i = bl1Var.c;
        }
        int i3 = i;
        if ((i2 & 2) != 0) {
            nnVar = bl1Var.d;
        }
        nn nnVar2 = nnVar;
        if ((i2 & 4) != 0) {
            edVar = bl1Var.e;
        }
        ed edVar2 = edVar;
        edVar2.getClass();
        return new bl1(bl1Var.a, bl1Var.b, i3, nnVar2, edVar2);
    }

    /* JADX WARN: Code duplicated, block: B:155:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:159:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:165:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:179:0x0352 A[Catch: IOException -> 0x02c4, TryCatch #13 {IOException -> 0x02c4, blocks: (B:160:0x02bc, B:163:0x02c7, B:171:0x02eb, B:172:0x0306, B:175:0x032f, B:177:0x0348, B:184:0x0361, B:186:0x0365, B:190:0x0372, B:192:0x0385, B:194:0x038f, B:195:0x0399, B:179:0x0352, B:197:0x039b, B:198:0x039e, B:173:0x030a), top: B:368:0x02bc, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:184:0x0361 A[Catch: IOException -> 0x02c4, TryCatch #13 {IOException -> 0x02c4, blocks: (B:160:0x02bc, B:163:0x02c7, B:171:0x02eb, B:172:0x0306, B:175:0x032f, B:177:0x0348, B:184:0x0361, B:186:0x0365, B:190:0x0372, B:192:0x0385, B:194:0x038f, B:195:0x0399, B:179:0x0352, B:197:0x039b, B:198:0x039e, B:173:0x030a), top: B:368:0x02bc, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:186:0x0365 A[Catch: IOException -> 0x02c4, TryCatch #13 {IOException -> 0x02c4, blocks: (B:160:0x02bc, B:163:0x02c7, B:171:0x02eb, B:172:0x0306, B:175:0x032f, B:177:0x0348, B:184:0x0361, B:186:0x0365, B:190:0x0372, B:192:0x0385, B:194:0x038f, B:195:0x0399, B:179:0x0352, B:197:0x039b, B:198:0x039e, B:173:0x030a), top: B:368:0x02bc, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:187:0x036a  */
    /* JADX WARN: Code duplicated, block: B:190:0x0372 A[Catch: IOException -> 0x02c4, TryCatch #13 {IOException -> 0x02c4, blocks: (B:160:0x02bc, B:163:0x02c7, B:171:0x02eb, B:172:0x0306, B:175:0x032f, B:177:0x0348, B:184:0x0361, B:186:0x0365, B:190:0x0372, B:192:0x0385, B:194:0x038f, B:195:0x0399, B:179:0x0352, B:197:0x039b, B:198:0x039e, B:173:0x030a), top: B:368:0x02bc, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:192:0x0385 A[Catch: IOException -> 0x02c4, TryCatch #13 {IOException -> 0x02c4, blocks: (B:160:0x02bc, B:163:0x02c7, B:171:0x02eb, B:172:0x0306, B:175:0x032f, B:177:0x0348, B:184:0x0361, B:186:0x0365, B:190:0x0372, B:192:0x0385, B:194:0x038f, B:195:0x0399, B:179:0x0352, B:197:0x039b, B:198:0x039e, B:173:0x030a), top: B:368:0x02bc, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:193:0x038e  */
    /* JADX WARN: Code duplicated, block: B:204:0x03a7 A[ADDED_TO_REGION, REMOVE] */
    /* JADX WARN: Code duplicated, block: B:315:0x06db  */
    /* JADX WARN: Code duplicated, block: B:325:0x06fd A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:326:0x06fe  */
    /* JADX WARN: Code duplicated, block: B:328:0x0706  */
    /* JADX WARN: Instruction removed from duplicated block: B:328:0x0706, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r40v0, types: [bl1] */
    /* JADX WARN: Type inference failed for: r40v2 */
    /* JADX WARN: Type inference failed for: r40v3 */
    /* JADX WARN: Type inference failed for: r40v4 */
    /* JADX WARN: Type inference failed for: r40v5 */
    /* JADX WARN: Type inference failed for: r40v6 */
    /* JADX WARN: Type inference failed for: r40v7 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v16, types: [ln1] */
    /* JADX WARN: Type inference failed for: r5v22, types: [java.lang.Object, ln1] */
    /* JADX WARN: Type inference failed for: r5v24 */
    /* JADX WARN: Type inference failed for: r5v25 */
    /* JADX WARN: Type inference failed for: r5v30 */
    /* JADX WARN: Type inference failed for: r5v32 */
    /* JADX WARN: Type inference failed for: r5v33 */
    /* JADX WARN: Type inference failed for: r5v34 */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final nn1 b(ed edVar) throws IllegalAccessException, IOException, InvocationTargetException {
        String str;
        Object obj;
        et etVar;
        ArrayList arrayList;
        int i;
        nn1 nn1VarB;
        boolean z;
        on1 on1Var;
        ?? r5;
        IOException iOException;
        ?? E;
        nn1 nn1VarA;
        int i2;
        ed edVar2;
        on1 on1Var2;
        long jB;
        on1 on1Var3;
        Long lValueOf;
        ln1 ln1VarE;
        et etVar2;
        boolean z2;
        SSLSocketFactory sSLSocketFactory;
        b81 b81Var;
        rm rmVar;
        nn nnVar = this.d;
        String str2 = "network interceptor ";
        edVar.getClass();
        int i3 = this.c;
        ArrayList arrayList2 = this.b;
        if (i3 >= arrayList2.size()) {
            dk.t("Check failed.");
            return null;
        }
        this.f++;
        if (nnVar != null) {
            y60 y60Var = (y60) nnVar.c;
            ii0 ii0Var = (ii0) edVar.b;
            y60Var.getClass();
            ii0Var.getClass();
            ii0 ii0Var2 = y60Var.b.f;
            if (ii0Var.e != ii0Var2.e || !sm.d(ii0Var.d, ii0Var2.d)) {
                dk.o(arrayList2.get(i3 - 1), " must retain the same host and port", "network interceptor ");
                return null;
            }
            if (this.f != 1) {
                dk.o(arrayList2.get(i3 - 1), " must call proceed() exactly once", "network interceptor ");
                return null;
            }
        }
        int i4 = i3 + 1;
        bl1 bl1VarA = a(this, i4, null, edVar, 58);
        et etVar3 = (et) arrayList2.get(i3);
        switch (etVar3.a) {
            case 0:
                str = "interceptor ";
                obj = " must call proceed() exactly once";
                nnVar = nnVar;
                str2 = "network interceptor ";
                etVar = etVar3;
                arrayList = arrayList2;
                i = i4;
                wk1 wk1Var = bl1VarA.a;
                synchronized (wk1Var) {
                    try {
                        if (!wk1Var.q) {
                            throw new IllegalStateException("released");
                        }
                        if (wk1Var.p) {
                            throw new IllegalStateException("Check failed.");
                        }
                        if (wk1Var.o) {
                            throw new IllegalStateException("Check failed.");
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                y60 y60Var2 = wk1Var.l;
                y60Var2.getClass();
                try {
                    x60 x60VarJ = y60Var2.a(!sm.d((String) bl1VarA.e.c, "GET")).j(wk1Var.f, bl1VarA);
                    y60Var2.getClass();
                    nn nnVar2 = new nn();
                    nnVar2.b = wk1Var;
                    nnVar2.c = y60Var2;
                    nnVar2.d = x60VarJ;
                    nnVar2.e = x60VarJ.h();
                    wk1Var.n = nnVar2;
                    wk1Var.s = nnVar2;
                    synchronized (wk1Var) {
                        wk1Var.o = true;
                        wk1Var.p = true;
                    }
                    if (wk1Var.r) {
                        dk.v("Canceled");
                        nn1VarB = null;
                    } else {
                        nn1VarB = a(bl1VarA, 0, nnVar2, null, 61).b(bl1VarA.e);
                    }
                } catch (dp1 e) {
                    y60Var2.b(e.g);
                    throw e;
                } catch (IOException e2) {
                    y60Var2.b(e2);
                    throw new dp1(e2);
                }
                break;
            case 1:
                str = "interceptor ";
                obj = " must call proceed() exactly once";
                nnVar = nnVar;
                str2 = "network interceptor ";
                etVar = etVar3;
                arrayList = arrayList2;
                i = i4;
                ed edVar3 = bl1VarA.e;
                mg mgVarD = edVar3.d();
                ii0 ii0Var3 = (ii0) edVar3.b;
                gg0 gg0Var = (gg0) edVar3.d;
                xm1 xm1Var = (xm1) edVar3.e;
                long j = -1;
                if (xm1Var != null) {
                    iz0 iz0VarB = xm1Var.b();
                    if (iz0VarB != null) {
                        mgVarD.q("Content-Type", iz0VarB.a);
                    }
                    long jA = xm1Var.a();
                    if (jA != -1) {
                        mgVarD.q("Content-Length", String.valueOf(jA));
                        ((p1) mgVarD.c).x("Transfer-Encoding");
                    } else {
                        mgVarD.q("Transfer-Encoding", "chunked");
                        ((p1) mgVarD.c).x("Content-Length");
                    }
                }
                if (gg0Var.a("Host") == null) {
                    mgVarD.q("Host", cd2.r(ii0Var3, false));
                }
                if (gg0Var.a("Connection") == null) {
                    mgVarD.q("Connection", "Keep-Alive");
                }
                if (gg0Var.a("Accept-Encoding") == null && gg0Var.a("Range") == null) {
                    mgVarD.q("Accept-Encoding", "gzip");
                    z = true;
                } else {
                    z = false;
                }
                ii0Var3.getClass();
                if (gg0Var.a("User-Agent") == null) {
                    mgVarD.q("User-Agent", "okhttp/4.12.0");
                }
                nn1 nn1VarB2 = bl1VarA.b(mgVarD.f());
                int i5 = di0.a;
                ln1 ln1VarK = nn1VarB2.k();
                ln1VarK.a = edVar3;
                if (z && "gzip".equalsIgnoreCase(nn1.b(nn1VarB2, "Content-Encoding")) && di0.a(nn1VarB2) && (on1Var = nn1VarB2.l) != null) {
                    of0 of0Var = new of0(on1Var.k());
                    p1 p1VarC = nn1VarB2.k.c();
                    p1VarC.x("Content-Encoding");
                    p1VarC.x("Content-Length");
                    ln1VarK.f = p1VarC.m().c();
                    ln1VarK.g = new cl1(nn1.b(nn1VarB2, "Content-Type"), j, new sk1(of0Var), (byte) 0);
                }
                nn1VarB = ln1VarK.a();
                break;
            case 2:
                str = "interceptor ";
                obj = " must call proceed() exactly once";
                nnVar = nnVar;
                str2 = "network interceptor ";
                etVar = etVar3;
                arrayList = arrayList2;
                i = i4;
                System.currentTimeMillis();
                ed edVar4 = bl1VarA.e;
                byte b = 9;
                sk0 sk0Var = new sk0(edVar4, null, b);
                fl flVarN = (fl) edVar4.g;
                if (flVarN == null) {
                    int i6 = fl.n;
                    flVarN = qk.N((gg0) edVar4.d);
                    edVar4.g = flVarN;
                }
                if (flVarN.j) {
                    Object obj2 = null;
                    sk0Var = new sk0(obj2, obj2, b);
                }
                ed edVar5 = (ed) sk0Var.g;
                nn1 nn1Var = (nn1) sk0Var.h;
                if (edVar5 == null && nn1Var == null) {
                    nn1VarB = new nn1(edVar4, zj1.h, "Unsatisfiable Request (only-if-cached)", 504, null, new gg0((String[]) new ArrayList(20).toArray(new String[0])), cd2.c, null, null, null, -1L, System.currentTimeMillis(), null);
                } else if (edVar5 == null) {
                    nn1Var.getClass();
                    ln1 ln1VarK2 = nn1Var.k();
                    nn1 nn1VarQ0 = tx.q0(nn1Var);
                    ln1.b(nn1VarQ0, "cacheResponse");
                    ln1VarK2.i = nn1VarQ0;
                    nn1VarB = ln1VarK2.a();
                } else {
                    nn1 nn1VarB3 = bl1VarA.b(edVar5);
                    if (nn1Var != null) {
                        if (nn1VarB3.i == 304) {
                            ln1 ln1VarK3 = nn1Var.k();
                            gg0 gg0Var2 = nn1Var.k;
                            gg0 gg0Var3 = nn1VarB3.k;
                            ArrayList arrayList3 = new ArrayList(20);
                            int size = gg0Var2.size();
                            for (int i7 = 0; i7 < size; i7++) {
                                String strB = gg0Var2.b(i7);
                                String strD = gg0Var2.d(i7);
                                if ((!"Warning".equalsIgnoreCase(strB) || !w02.F(strD, "1")) && ("Content-Length".equalsIgnoreCase(strB) || "Content-Encoding".equalsIgnoreCase(strB) || "Content-Type".equalsIgnoreCase(strB) || !tx.d0(strB) || gg0Var3.a(strB) == null)) {
                                    strB.getClass();
                                    strD.getClass();
                                    arrayList3.add(strB);
                                    arrayList3.add(p02.W(strD).toString());
                                }
                            }
                            int size2 = gg0Var3.size();
                            for (int i8 = 0; i8 < size2; i8++) {
                                String strB2 = gg0Var3.b(i8);
                                if (!"Content-Length".equalsIgnoreCase(strB2) && !"Content-Encoding".equalsIgnoreCase(strB2) && !"Content-Type".equalsIgnoreCase(strB2) && tx.d0(strB2)) {
                                    String strD2 = gg0Var3.d(i8);
                                    strB2.getClass();
                                    strD2.getClass();
                                    arrayList3.add(strB2);
                                    arrayList3.add(p02.W(strD2).toString());
                                }
                            }
                            String[] strArr = (String[]) arrayList3.toArray(new String[0]);
                            p1 p1Var = new p1((byte) 18);
                            ArrayList arrayList4 = (ArrayList) p1Var.g;
                            strArr.getClass();
                            List listAsList = Arrays.asList(strArr);
                            listAsList.getClass();
                            arrayList4.addAll(listAsList);
                            ln1VarK3.f = p1Var;
                            ln1VarK3.k = nn1VarB3.p;
                            ln1VarK3.l = nn1VarB3.q;
                            nn1 nn1VarQ1 = tx.q0(nn1Var);
                            ln1.b(nn1VarQ1, "cacheResponse");
                            ln1VarK3.i = nn1VarQ1;
                            nn1 nn1VarQ2 = tx.q0(nn1VarB3);
                            ln1.b(nn1VarQ2, "networkResponse");
                            ln1VarK3.h = nn1VarQ2;
                            ln1VarK3.a();
                            on1 on1Var4 = nn1VarB3.l;
                            on1Var4.getClass();
                            on1Var4.close();
                            throw null;
                        }
                        on1 on1Var5 = nn1Var.l;
                        if (on1Var5 != null) {
                            cd2.c(on1Var5);
                        }
                    }
                    ln1 ln1VarK4 = nn1VarB3.k();
                    nn1 nn1VarQ3 = tx.q0(nn1Var);
                    ln1.b(nn1VarQ3, "cacheResponse");
                    ln1VarK4.i = nn1VarQ3;
                    nn1 nn1VarQ4 = tx.q0(nn1VarB3);
                    ln1.b(nn1VarQ4, "networkResponse");
                    ln1VarK4.h = nn1VarQ4;
                    nn1VarB = ln1VarK4.a();
                }
                break;
            case 3:
                nnVar = nnVar;
                nn nnVar3 = bl1VarA.d;
                nnVar3.getClass();
                wk1 wk1Var2 = (wk1) nnVar3.b;
                x60 x60Var = (x60) nnVar3.d;
                zk1 zk1Var = (zk1) nnVar3.e;
                ed edVar6 = bl1VarA.e;
                xm1 xm1Var2 = (xm1) edVar6.e;
                str = "interceptor ";
                obj = " must call proceed() exactly once";
                long jCurrentTimeMillis = System.currentTimeMillis();
                try {
                    try {
                        try {
                            x60Var.a(edVar6);
                            arrayList = arrayList2;
                            try {
                                try {
                                    if (!wi2.z((String) edVar6.c) || xm1Var2 == null) {
                                        str2 = "network interceptor ";
                                        etVar = etVar3;
                                        wk1Var2.g(nnVar3, true, false, null);
                                        r5 = 0;
                                    } else {
                                        str2 = "network interceptor ";
                                        etVar = etVar3;
                                        if ("100-continue".equalsIgnoreCase(((gg0) edVar6.d).a("Expect"))) {
                                            try {
                                                x60Var.d();
                                                ln1VarE = nnVar3.e(true);
                                            } catch (IOException e3) {
                                                nnVar3.f(e3);
                                                throw e3;
                                            }
                                        } else {
                                            ln1VarE = null;
                                        }
                                        try {
                                            if (ln1VarE == null) {
                                                try {
                                                    xm1Var2.getClass();
                                                    this = ln1VarE;
                                                    long jA2 = xm1Var2.a();
                                                    rk1 rk1Var = new rk1(new v60(nnVar3, x60Var.f(edVar6, jA2), jA2));
                                                    xm1Var2.c(rk1Var);
                                                    rk1Var.close();
                                                } catch (IOException e4) {
                                                    e = e4;
                                                    this = ln1VarE;
                                                    r5 = this;
                                                    if (e instanceof mt) {
                                                        throw e;
                                                    }
                                                    throw e;
                                                }
                                            } else {
                                                this = ln1VarE;
                                                wk1Var2.g(nnVar3, true, false, null);
                                                if (!(zk1Var.g != null)) {
                                                    x60Var.h().k();
                                                }
                                            }
                                            r5 = this;
                                        } catch (IOException e5) {
                                            e = e5;
                                        }
                                    }
                                    try {
                                        x60Var.c();
                                        iOException = null;
                                        E = r5;
                                    } catch (IOException e6) {
                                        try {
                                            nnVar3.f(e6);
                                            throw e6;
                                        } catch (IOException e7) {
                                            e = e7;
                                            if (e instanceof mt) {
                                                throw e;
                                            }
                                            throw e;
                                        }
                                    }
                                } catch (IOException e8) {
                                    e = e8;
                                    etVar = etVar3;
                                    r5 = 0;
                                    if (e instanceof mt) {
                                        throw e;
                                    }
                                    throw e;
                                }
                            } catch (IOException e9) {
                                e = e9;
                            }
                        } catch (IOException e10) {
                            e = e10;
                            r5 = 0;
                            if ((e instanceof mt) || !nnVar3.a) {
                                throw e;
                            }
                            iOException = e;
                            if (E == 0) {
                                E = r5;
                                try {
                                    E = nnVar3.e(false);
                                    E.getClass();
                                } catch (IOException e11) {
                                    if (iOException == null) {
                                        throw e11;
                                    }
                                    d91.i(iOException, e11);
                                    throw iOException;
                                }
                            }
                            E = r5;
                            E.a = edVar6;
                            E.e = zk1Var.e;
                            E.k = jCurrentTimeMillis;
                            i = i4;
                            E.l = System.currentTimeMillis();
                            nn1VarA = E.a();
                            i2 = nn1VarA.i;
                            if (i2 != 100) {
                                ln1 ln1VarE2 = nnVar3.e(false);
                                ln1VarE2.getClass();
                                ln1VarE2.a = edVar6;
                                ln1VarE2.e = zk1Var.e;
                                ln1VarE2.k = jCurrentTimeMillis;
                                ln1VarE2.l = System.currentTimeMillis();
                                nn1VarA = ln1VarE2.a();
                                i2 = nn1VarA.i;
                            } else {
                                ln1 ln1VarE3 = nnVar3.e(false);
                                ln1VarE3.getClass();
                                ln1VarE3.a = edVar6;
                                ln1VarE3.e = zk1Var.e;
                                ln1VarE3.k = jCurrentTimeMillis;
                                ln1VarE3.l = System.currentTimeMillis();
                                nn1VarA = ln1VarE3.a();
                                i2 = nn1VarA.i;
                            }
                            ln1 ln1VarK5 = nn1VarA.k();
                            String strB3 = nn1.b(nn1VarA, "Content-Type");
                            long jE = x60Var.e(nn1VarA);
                            ln1VarK5.g = new cl1(strB3, jE, new sk1(new w60(nnVar3, x60Var.b(nn1VarA), jE)), (byte) 0);
                            nn1VarB = ln1VarK5.a();
                            edVar2 = nn1VarB.f;
                            edVar2.getClass();
                            if ("close".equalsIgnoreCase(((gg0) edVar2.d).a("Connection"))) {
                                x60Var.h().k();
                            } else {
                                x60Var.h().k();
                            }
                            if (i2 != 204) {
                                on1Var2 = nn1VarB.l;
                                if (on1Var2 != null) {
                                    jB = on1Var2.b();
                                } else {
                                    jB = -1;
                                }
                                if (jB > 0) {
                                    StringBuilder sb = new StringBuilder("HTTP ");
                                    sb.append(i2);
                                    sb.append(" had non-zero Content-Length: ");
                                    on1Var3 = nn1VarB.l;
                                    if (on1Var3 != null) {
                                        lValueOf = Long.valueOf(on1Var3.b());
                                    } else {
                                        lValueOf = null;
                                    }
                                    sb.append(lValueOf);
                                    throw new ProtocolException(sb.toString());
                                }
                            } else {
                                on1Var2 = nn1VarB.l;
                                if (on1Var2 != null) {
                                    jB = on1Var2.b();
                                } else {
                                    jB = -1;
                                }
                                if (jB > 0) {
                                    StringBuilder sb2 = new StringBuilder("HTTP ");
                                    sb2.append(i2);
                                    sb2.append(" had non-zero Content-Length: ");
                                    on1Var3 = nn1VarB.l;
                                    if (on1Var3 != null) {
                                        lValueOf = Long.valueOf(on1Var3.b());
                                    } else {
                                        lValueOf = null;
                                    }
                                    sb2.append(lValueOf);
                                    throw new ProtocolException(sb2.toString());
                                }
                            }
                            if (nn1VarB != null) {
                                throw new NullPointerException(str + etVar + " returned null");
                            }
                            if (nnVar == null) {
                                break;
                            }
                            etVar2 = etVar;
                            if (nn1VarB.l != null) {
                                return nn1VarB;
                            }
                            dk.o(etVar2, " returned a response with no body", str);
                            return null;
                        }
                        String strB4 = nn1.b(nn1VarA, "Content-Type");
                        long jE2 = x60Var.e(nn1VarA);
                        ln1VarK5.g = new cl1(strB4, jE2, new sk1(new w60(nnVar3, x60Var.b(nn1VarA), jE2)), (byte) 0);
                        nn1VarB = ln1VarK5.a();
                        edVar2 = nn1VarB.f;
                        edVar2.getClass();
                        if ("close".equalsIgnoreCase(((gg0) edVar2.d).a("Connection")) || "close".equalsIgnoreCase(nn1.b(nn1VarB, "Connection"))) {
                            x60Var.h().k();
                        }
                        if (i2 != 204 || i2 == 205) {
                            on1Var2 = nn1VarB.l;
                            if (on1Var2 != null) {
                                jB = on1Var2.b();
                            } else {
                                jB = -1;
                            }
                            if (jB > 0) {
                                StringBuilder sb3 = new StringBuilder("HTTP ");
                                sb3.append(i2);
                                sb3.append(" had non-zero Content-Length: ");
                                on1Var3 = nn1VarB.l;
                                if (on1Var3 != null) {
                                    lValueOf = Long.valueOf(on1Var3.b());
                                } else {
                                    lValueOf = null;
                                }
                                sb3.append(lValueOf);
                                throw new ProtocolException(sb3.toString());
                            }
                        }
                    } catch (IOException e12) {
                        nnVar3.f(e12);
                        throw e12;
                    }
                    if (E == 0) {
                        E = r5;
                        E = nnVar3.e(false);
                        E.getClass();
                    }
                    E = r5;
                    E.a = edVar6;
                    E.e = zk1Var.e;
                    E.k = jCurrentTimeMillis;
                    i = i4;
                    E.l = System.currentTimeMillis();
                    nn1VarA = E.a();
                    i2 = nn1VarA.i;
                    if (i2 != 100 || (102 <= i2 && i2 < 200)) {
                        ln1 ln1VarE4 = nnVar3.e(false);
                        ln1VarE4.getClass();
                        ln1VarE4.a = edVar6;
                        ln1VarE4.e = zk1Var.e;
                        ln1VarE4.k = jCurrentTimeMillis;
                        ln1VarE4.l = System.currentTimeMillis();
                        nn1VarA = ln1VarE4.a();
                        i2 = nn1VarA.i;
                    }
                    ln1 ln1VarK6 = nn1VarA.k();
                } catch (IOException e13) {
                    nnVar3.f(e13);
                    throw e13;
                }
                break;
            default:
                ed edVar7 = bl1VarA.e;
                wk1 wk1Var3 = bl1VarA.a;
                nn1 nn1Var2 = null;
                List listP0 = t50.f;
                int i9 = 0;
                ed edVarA = edVar7;
                boolean z3 = true;
                while (true) {
                    if (wk1Var3.n == null) {
                        synchronized (wk1Var3) {
                            try {
                                if (wk1Var3.p) {
                                    throw new IllegalStateException("cannot make a new request because the previous response is still open: please call response.close()");
                                }
                                if (wk1Var3.o) {
                                    throw new IllegalStateException("Check failed.");
                                }
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                        if (z3) {
                            al1 al1Var = wk1Var3.h;
                            ii0 ii0Var4 = (ii0) edVarA.b;
                            i81 i81Var = wk1Var3.f;
                            if (ii0Var4.j) {
                                SSLSocketFactory sSLSocketFactory2 = i81Var.l;
                                if (sSLSocketFactory2 != null) {
                                    b81 b81Var2 = b81.a;
                                    rmVar = i81Var.o;
                                    sSLSocketFactory = sSLSocketFactory2;
                                    b81Var = b81Var2;
                                } else {
                                    dk.t("CLEARTEXT-only client");
                                }
                            } else {
                                sSLSocketFactory = null;
                                b81Var = null;
                                rmVar = null;
                            }
                            wk1Var3.l = new y60(al1Var, new g3(ii0Var4.d, ii0Var4.e, i81Var.k, sSLSocketFactory, b81Var, rmVar, i81Var.n, i81Var.m, i81Var.j), wk1Var3);
                        } else {
                            nnVar = nnVar;
                        }
                        try {
                            if (wk1Var3.r) {
                                throw new IOException("Canceled");
                            }
                            try {
                                nn1VarB = bl1VarA.b(edVarA);
                                if (nn1Var2 != null) {
                                    ln1 ln1VarK7 = nn1VarB.k();
                                    ln1 ln1VarK8 = nn1Var2.k();
                                    ln1VarK8.g = null;
                                    nn1 nn1VarA2 = ln1VarK8.a();
                                    if (nn1VarA2.l != null) {
                                        throw new IllegalArgumentException("priorResponse.body != null");
                                    }
                                    ln1VarK7.j = nn1VarA2;
                                    nn1VarB = ln1VarK7.a();
                                }
                                edVarA = etVar3.a(nn1VarB, wk1Var3.n);
                                if (edVarA == null) {
                                    wk1Var3.e(false);
                                } else {
                                    on1 on1Var6 = nn1VarB.l;
                                    if (on1Var6 != null) {
                                        cd2.c(on1Var6);
                                    }
                                    int i10 = i9 + 1;
                                    if (i10 > 20) {
                                        throw new ProtocolException("Too many follow-up requests: " + i10);
                                    }
                                    wk1Var3.e(true);
                                    nn1Var2 = nn1VarB;
                                    i9 = i10;
                                    z3 = true;
                                }
                            } catch (dp1 e14) {
                                boolean zB = etVar3.b(e14.g, wk1Var3, edVarA, false);
                                IOException iOException2 = e14.f;
                                if (!zB) {
                                    Iterator it = listP0.iterator();
                                    while (it.hasNext()) {
                                        d91.i(iOException2, (Exception) it.next());
                                    }
                                    throw iOException2;
                                }
                                listP0 = oo.p0(listP0, iOException2);
                                z2 = true;
                                wk1Var3.e(z2);
                                z3 = false;
                            } catch (IOException e15) {
                                z2 = true;
                                if (!etVar3.b(e15, wk1Var3, edVarA, !(e15 instanceof mt))) {
                                    Iterator it2 = listP0.iterator();
                                    while (it2.hasNext()) {
                                        d91.i(e15, (Exception) it2.next());
                                    }
                                    throw e15;
                                }
                                listP0 = oo.p0(listP0, e15);
                                wk1Var3.e(z2);
                                z3 = false;
                            }
                        } catch (Throwable th3) {
                            wk1Var3.e(true);
                            throw th3;
                        }
                    } else {
                        dk.t("Check failed.");
                    }
                    nn1VarB = null;
                }
                str = "interceptor ";
                obj = " must call proceed() exactly once";
                str2 = "network interceptor ";
                etVar = etVar3;
                arrayList = arrayList2;
                i = i4;
                break;
        }
        if (nn1VarB != null) {
            throw new NullPointerException(str + etVar + " returned null");
        }
        if (nnVar == null && i < arrayList.size() && bl1VarA.f != 1) {
            dk.o(etVar, obj, str2);
            return null;
        }
        etVar2 = etVar;
        if (nn1VarB.l != null) {
            return nn1VarB;
        }
        dk.o(etVar2, " returned a response with no body", str);
        return null;
    }
}
