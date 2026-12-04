package defpackage;

import java.io.IOException;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class bh0 {
    public static final dg0[] a;
    public static final Map b;

    static {
        dg0 dg0Var = new dg0(dg0.i, "");
        el elVar = dg0.f;
        dg0 dg0Var2 = new dg0(elVar, "GET");
        dg0 dg0Var3 = new dg0(elVar, "POST");
        el elVar2 = dg0.g;
        dg0 dg0Var4 = new dg0(elVar2, "/");
        dg0 dg0Var5 = new dg0(elVar2, "/index.html");
        el elVar3 = dg0.h;
        dg0 dg0Var6 = new dg0(elVar3, "http");
        dg0 dg0Var7 = new dg0(elVar3, "https");
        el elVar4 = dg0.e;
        dg0[] dg0VarArr = {dg0Var, dg0Var2, dg0Var3, dg0Var4, dg0Var5, dg0Var6, dg0Var7, new dg0(elVar4, "200"), new dg0(elVar4, "204"), new dg0(elVar4, "206"), new dg0(elVar4, "304"), new dg0(elVar4, "400"), new dg0(elVar4, "404"), new dg0(elVar4, "500"), new dg0("accept-charset", ""), new dg0("accept-encoding", "gzip, deflate"), new dg0("accept-language", ""), new dg0("accept-ranges", ""), new dg0("accept", ""), new dg0("access-control-allow-origin", ""), new dg0("age", ""), new dg0("allow", ""), new dg0("authorization", ""), new dg0("cache-control", ""), new dg0("content-disposition", ""), new dg0("content-encoding", ""), new dg0("content-language", ""), new dg0("content-length", ""), new dg0("content-location", ""), new dg0("content-range", ""), new dg0("content-type", ""), new dg0("cookie", ""), new dg0("date", ""), new dg0("etag", ""), new dg0("expect", ""), new dg0("expires", ""), new dg0("from", ""), new dg0("host", ""), new dg0("if-match", ""), new dg0("if-modified-since", ""), new dg0("if-none-match", ""), new dg0("if-range", ""), new dg0("if-unmodified-since", ""), new dg0("last-modified", ""), new dg0("link", ""), new dg0("location", ""), new dg0("max-forwards", ""), new dg0("proxy-authenticate", ""), new dg0("proxy-authorization", ""), new dg0("range", ""), new dg0("referer", ""), new dg0("refresh", ""), new dg0("retry-after", ""), new dg0("server", ""), new dg0("set-cookie", ""), new dg0("strict-transport-security", ""), new dg0("transfer-encoding", ""), new dg0("user-agent", ""), new dg0("vary", ""), new dg0("via", ""), new dg0("www-authenticate", "")};
        a = dg0VarArr;
        LinkedHashMap linkedHashMap = new LinkedHashMap(61);
        for (int i = 0; i < 61; i++) {
            if (!linkedHashMap.containsKey(dg0VarArr[i].a)) {
                linkedHashMap.put(dg0VarArr[i].a, Integer.valueOf(i));
            }
        }
        Map mapUnmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
        mapUnmodifiableMap.getClass();
        b = mapUnmodifiableMap;
    }

    public static void a(el elVar) throws IOException {
        elVar.getClass();
        int iA = elVar.a();
        for (int i = 0; i < iA; i++) {
            byte bD = elVar.d(i);
            if (65 <= bD && bD < 91) {
                dk.v("PROTOCOL_ERROR response malformed: mixed case name: ".concat(elVar.h()));
                return;
            }
        }
    }
}
