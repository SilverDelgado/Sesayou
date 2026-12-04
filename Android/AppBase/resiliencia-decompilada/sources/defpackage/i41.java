package defpackage;

import android.net.Uri;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class i41 {
    public static final dm1 m = new dm1("^[a-zA-Z]+[+\\w\\-.]*:");
    public static final dm1 n = new dm1("\\{(.+?)\\}");
    public static final dm1 o = new dm1("http[s]?://");
    public static final dm1 p = new dm1(".*");
    public static final dm1 q = new dm1("([^/]*?|)");
    public static final dm1 r = new dm1("^[^?#]+\\?([^#]*).*");
    public final String a;
    public final ArrayList b;
    public final String c;
    public final u22 d;
    public final u22 e;
    public final Lazy f;
    public boolean g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;
    public final u22 k;
    public final boolean l;

    public i41(String str) {
        this.a = str;
        ArrayList arrayList = new ArrayList();
        this.b = arrayList;
        boolean z = false;
        z = false;
        final byte b = z ? (byte) 1 : (byte) 0;
        this.d = new u22(new zc0(this) { // from class: f41
            public final /* synthetic */ i41 g;

            {
                this.g = this;
            }

            @Override // defpackage.zc0
            public final Object a() {
                List list;
                byte b2 = b;
                i41 i41Var = this.g;
                switch (b2) {
                    case 0:
                        String str2 = i41Var.c;
                        if (str2 != null) {
                            return new dm1(str2, 0);
                        }
                        return null;
                    case 1:
                        return Boolean.valueOf(i41.r.b(i41Var.a));
                    case 2:
                        String str3 = i41Var.a;
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        if (((Boolean) i41Var.e.getValue()).booleanValue()) {
                            Uri uri = Uri.parse(str3);
                            uri.getClass();
                            for (String str4 : uri.getQueryParameterNames()) {
                                StringBuilder sb = new StringBuilder();
                                List<String> queryParameters = uri.getQueryParameters(str4);
                                if (queryParameters.size() > 1) {
                                    dk.u("Query parameter ", str4, " must only be present once in ", str3, ". To support repeated query parameters, use an array type for your argument and the pattern provided in your URI will be used to parse each query parameter instance.");
                                    return null;
                                }
                                String str5 = (String) oo.h0(queryParameters);
                                if (str5 == null) {
                                    i41Var.g = true;
                                    str5 = str4;
                                }
                                dm1 dm1Var = i41.n;
                                dm1Var.getClass();
                                str5.getClass();
                                Matcher matcher = dm1Var.f.matcher(str5);
                                matcher.getClass();
                                h41 h41Var = new h41();
                                int i = 0;
                                for (ke keVarK = dw1.k(matcher, 0, str5); keVarK != null; keVarK = keVarK.u()) {
                                    ry0 ry0VarB = ((sy0) keVarK.i).b(1);
                                    ry0VarB.getClass();
                                    h41Var.b.add(ry0VarB.a);
                                    if (keVarK.p().f > i) {
                                        String strQuote = Pattern.quote(str5.substring(i, keVarK.p().f));
                                        strQuote.getClass();
                                        sb.append(strQuote);
                                    }
                                    sb.append("([\\s\\S]+?)?");
                                    i = keVarK.p().g + 1;
                                }
                                if (i < str5.length()) {
                                    String strQuote2 = Pattern.quote(str5.substring(i));
                                    strQuote2.getClass();
                                    sb.append(strQuote2);
                                }
                                sb.append("$");
                                h41Var.a = i41.g(sb.toString());
                                linkedHashMap.put(str4, h41Var);
                            }
                        }
                        return linkedHashMap;
                    case 3:
                        String str6 = i41Var.a;
                        Uri uri2 = Uri.parse(str6);
                        uri2.getClass();
                        if (uri2.getFragment() == null) {
                            return null;
                        }
                        ArrayList arrayList2 = new ArrayList();
                        Uri uri3 = Uri.parse(str6);
                        uri3.getClass();
                        String fragment = uri3.getFragment();
                        StringBuilder sb2 = new StringBuilder();
                        fragment.getClass();
                        i41.a(fragment, arrayList2, sb2);
                        return new ic1(arrayList2, sb2.toString());
                    case 4:
                        ic1 ic1Var = (ic1) i41Var.h.getValue();
                        return (ic1Var == null || (list = (List) ic1Var.f) == null) ? new ArrayList() : list;
                    case 5:
                        ic1 ic1Var2 = (ic1) i41Var.h.getValue();
                        if (ic1Var2 != null) {
                            return (String) ic1Var2.g;
                        }
                        return null;
                    case 6:
                        String str7 = (String) i41Var.j.getValue();
                        if (str7 != null) {
                            return new dm1(str7, 0);
                        }
                        return null;
                    default:
                        return null;
                }
            }
        });
        final byte b2 = 1;
        this.e = new u22(new zc0(this) { // from class: f41
            public final /* synthetic */ i41 g;

            {
                this.g = this;
            }

            @Override // defpackage.zc0
            public final Object a() {
                List list;
                byte b3 = b2;
                i41 i41Var = this.g;
                switch (b3) {
                    case 0:
                        String str2 = i41Var.c;
                        if (str2 != null) {
                            return new dm1(str2, 0);
                        }
                        return null;
                    case 1:
                        return Boolean.valueOf(i41.r.b(i41Var.a));
                    case 2:
                        String str3 = i41Var.a;
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        if (((Boolean) i41Var.e.getValue()).booleanValue()) {
                            Uri uri = Uri.parse(str3);
                            uri.getClass();
                            for (String str4 : uri.getQueryParameterNames()) {
                                StringBuilder sb = new StringBuilder();
                                List<String> queryParameters = uri.getQueryParameters(str4);
                                if (queryParameters.size() > 1) {
                                    dk.u("Query parameter ", str4, " must only be present once in ", str3, ". To support repeated query parameters, use an array type for your argument and the pattern provided in your URI will be used to parse each query parameter instance.");
                                    return null;
                                }
                                String str5 = (String) oo.h0(queryParameters);
                                if (str5 == null) {
                                    i41Var.g = true;
                                    str5 = str4;
                                }
                                dm1 dm1Var = i41.n;
                                dm1Var.getClass();
                                str5.getClass();
                                Matcher matcher = dm1Var.f.matcher(str5);
                                matcher.getClass();
                                h41 h41Var = new h41();
                                int i = 0;
                                for (ke keVarK = dw1.k(matcher, 0, str5); keVarK != null; keVarK = keVarK.u()) {
                                    ry0 ry0VarB = ((sy0) keVarK.i).b(1);
                                    ry0VarB.getClass();
                                    h41Var.b.add(ry0VarB.a);
                                    if (keVarK.p().f > i) {
                                        String strQuote = Pattern.quote(str5.substring(i, keVarK.p().f));
                                        strQuote.getClass();
                                        sb.append(strQuote);
                                    }
                                    sb.append("([\\s\\S]+?)?");
                                    i = keVarK.p().g + 1;
                                }
                                if (i < str5.length()) {
                                    String strQuote2 = Pattern.quote(str5.substring(i));
                                    strQuote2.getClass();
                                    sb.append(strQuote2);
                                }
                                sb.append("$");
                                h41Var.a = i41.g(sb.toString());
                                linkedHashMap.put(str4, h41Var);
                            }
                        }
                        return linkedHashMap;
                    case 3:
                        String str6 = i41Var.a;
                        Uri uri2 = Uri.parse(str6);
                        uri2.getClass();
                        if (uri2.getFragment() == null) {
                            return null;
                        }
                        ArrayList arrayList2 = new ArrayList();
                        Uri uri3 = Uri.parse(str6);
                        uri3.getClass();
                        String fragment = uri3.getFragment();
                        StringBuilder sb2 = new StringBuilder();
                        fragment.getClass();
                        i41.a(fragment, arrayList2, sb2);
                        return new ic1(arrayList2, sb2.toString());
                    case 4:
                        ic1 ic1Var = (ic1) i41Var.h.getValue();
                        return (ic1Var == null || (list = (List) ic1Var.f) == null) ? new ArrayList() : list;
                    case 5:
                        ic1 ic1Var2 = (ic1) i41Var.h.getValue();
                        if (ic1Var2 != null) {
                            return (String) ic1Var2.g;
                        }
                        return null;
                    case 6:
                        String str7 = (String) i41Var.j.getValue();
                        if (str7 != null) {
                            return new dm1(str7, 0);
                        }
                        return null;
                    default:
                        return null;
                }
            }
        });
        final byte b3 = 2;
        zc0 zc0Var = new zc0(this) { // from class: f41
            public final /* synthetic */ i41 g;

            {
                this.g = this;
            }

            @Override // defpackage.zc0
            public final Object a() {
                List list;
                byte b4 = b3;
                i41 i41Var = this.g;
                switch (b4) {
                    case 0:
                        String str2 = i41Var.c;
                        if (str2 != null) {
                            return new dm1(str2, 0);
                        }
                        return null;
                    case 1:
                        return Boolean.valueOf(i41.r.b(i41Var.a));
                    case 2:
                        String str3 = i41Var.a;
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        if (((Boolean) i41Var.e.getValue()).booleanValue()) {
                            Uri uri = Uri.parse(str3);
                            uri.getClass();
                            for (String str4 : uri.getQueryParameterNames()) {
                                StringBuilder sb = new StringBuilder();
                                List<String> queryParameters = uri.getQueryParameters(str4);
                                if (queryParameters.size() > 1) {
                                    dk.u("Query parameter ", str4, " must only be present once in ", str3, ". To support repeated query parameters, use an array type for your argument and the pattern provided in your URI will be used to parse each query parameter instance.");
                                    return null;
                                }
                                String str5 = (String) oo.h0(queryParameters);
                                if (str5 == null) {
                                    i41Var.g = true;
                                    str5 = str4;
                                }
                                dm1 dm1Var = i41.n;
                                dm1Var.getClass();
                                str5.getClass();
                                Matcher matcher = dm1Var.f.matcher(str5);
                                matcher.getClass();
                                h41 h41Var = new h41();
                                int i = 0;
                                for (ke keVarK = dw1.k(matcher, 0, str5); keVarK != null; keVarK = keVarK.u()) {
                                    ry0 ry0VarB = ((sy0) keVarK.i).b(1);
                                    ry0VarB.getClass();
                                    h41Var.b.add(ry0VarB.a);
                                    if (keVarK.p().f > i) {
                                        String strQuote = Pattern.quote(str5.substring(i, keVarK.p().f));
                                        strQuote.getClass();
                                        sb.append(strQuote);
                                    }
                                    sb.append("([\\s\\S]+?)?");
                                    i = keVarK.p().g + 1;
                                }
                                if (i < str5.length()) {
                                    String strQuote2 = Pattern.quote(str5.substring(i));
                                    strQuote2.getClass();
                                    sb.append(strQuote2);
                                }
                                sb.append("$");
                                h41Var.a = i41.g(sb.toString());
                                linkedHashMap.put(str4, h41Var);
                            }
                        }
                        return linkedHashMap;
                    case 3:
                        String str6 = i41Var.a;
                        Uri uri2 = Uri.parse(str6);
                        uri2.getClass();
                        if (uri2.getFragment() == null) {
                            return null;
                        }
                        ArrayList arrayList2 = new ArrayList();
                        Uri uri3 = Uri.parse(str6);
                        uri3.getClass();
                        String fragment = uri3.getFragment();
                        StringBuilder sb2 = new StringBuilder();
                        fragment.getClass();
                        i41.a(fragment, arrayList2, sb2);
                        return new ic1(arrayList2, sb2.toString());
                    case 4:
                        ic1 ic1Var = (ic1) i41Var.h.getValue();
                        return (ic1Var == null || (list = (List) ic1Var.f) == null) ? new ArrayList() : list;
                    case 5:
                        ic1 ic1Var2 = (ic1) i41Var.h.getValue();
                        if (ic1Var2 != null) {
                            return (String) ic1Var2.g;
                        }
                        return null;
                    case 6:
                        String str7 = (String) i41Var.j.getValue();
                        if (str7 != null) {
                            return new dm1(str7, 0);
                        }
                        return null;
                    default:
                        return null;
                }
            }
        };
        rt0 rt0Var = rt0.g;
        this.f = to1.F(rt0Var, zc0Var);
        final byte b4 = 3;
        this.h = to1.F(rt0Var, new zc0(this) { // from class: f41
            public final /* synthetic */ i41 g;

            {
                this.g = this;
            }

            @Override // defpackage.zc0
            public final Object a() {
                List list;
                byte b5 = b4;
                i41 i41Var = this.g;
                switch (b5) {
                    case 0:
                        String str2 = i41Var.c;
                        if (str2 != null) {
                            return new dm1(str2, 0);
                        }
                        return null;
                    case 1:
                        return Boolean.valueOf(i41.r.b(i41Var.a));
                    case 2:
                        String str3 = i41Var.a;
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        if (((Boolean) i41Var.e.getValue()).booleanValue()) {
                            Uri uri = Uri.parse(str3);
                            uri.getClass();
                            for (String str4 : uri.getQueryParameterNames()) {
                                StringBuilder sb = new StringBuilder();
                                List<String> queryParameters = uri.getQueryParameters(str4);
                                if (queryParameters.size() > 1) {
                                    dk.u("Query parameter ", str4, " must only be present once in ", str3, ". To support repeated query parameters, use an array type for your argument and the pattern provided in your URI will be used to parse each query parameter instance.");
                                    return null;
                                }
                                String str5 = (String) oo.h0(queryParameters);
                                if (str5 == null) {
                                    i41Var.g = true;
                                    str5 = str4;
                                }
                                dm1 dm1Var = i41.n;
                                dm1Var.getClass();
                                str5.getClass();
                                Matcher matcher = dm1Var.f.matcher(str5);
                                matcher.getClass();
                                h41 h41Var = new h41();
                                int i = 0;
                                for (ke keVarK = dw1.k(matcher, 0, str5); keVarK != null; keVarK = keVarK.u()) {
                                    ry0 ry0VarB = ((sy0) keVarK.i).b(1);
                                    ry0VarB.getClass();
                                    h41Var.b.add(ry0VarB.a);
                                    if (keVarK.p().f > i) {
                                        String strQuote = Pattern.quote(str5.substring(i, keVarK.p().f));
                                        strQuote.getClass();
                                        sb.append(strQuote);
                                    }
                                    sb.append("([\\s\\S]+?)?");
                                    i = keVarK.p().g + 1;
                                }
                                if (i < str5.length()) {
                                    String strQuote2 = Pattern.quote(str5.substring(i));
                                    strQuote2.getClass();
                                    sb.append(strQuote2);
                                }
                                sb.append("$");
                                h41Var.a = i41.g(sb.toString());
                                linkedHashMap.put(str4, h41Var);
                            }
                        }
                        return linkedHashMap;
                    case 3:
                        String str6 = i41Var.a;
                        Uri uri2 = Uri.parse(str6);
                        uri2.getClass();
                        if (uri2.getFragment() == null) {
                            return null;
                        }
                        ArrayList arrayList2 = new ArrayList();
                        Uri uri3 = Uri.parse(str6);
                        uri3.getClass();
                        String fragment = uri3.getFragment();
                        StringBuilder sb2 = new StringBuilder();
                        fragment.getClass();
                        i41.a(fragment, arrayList2, sb2);
                        return new ic1(arrayList2, sb2.toString());
                    case 4:
                        ic1 ic1Var = (ic1) i41Var.h.getValue();
                        return (ic1Var == null || (list = (List) ic1Var.f) == null) ? new ArrayList() : list;
                    case 5:
                        ic1 ic1Var2 = (ic1) i41Var.h.getValue();
                        if (ic1Var2 != null) {
                            return (String) ic1Var2.g;
                        }
                        return null;
                    case 6:
                        String str7 = (String) i41Var.j.getValue();
                        if (str7 != null) {
                            return new dm1(str7, 0);
                        }
                        return null;
                    default:
                        return null;
                }
            }
        });
        final byte b5 = 4;
        this.i = to1.F(rt0Var, new zc0(this) { // from class: f41
            public final /* synthetic */ i41 g;

            {
                this.g = this;
            }

            @Override // defpackage.zc0
            public final Object a() {
                List list;
                byte b6 = b5;
                i41 i41Var = this.g;
                switch (b6) {
                    case 0:
                        String str2 = i41Var.c;
                        if (str2 != null) {
                            return new dm1(str2, 0);
                        }
                        return null;
                    case 1:
                        return Boolean.valueOf(i41.r.b(i41Var.a));
                    case 2:
                        String str3 = i41Var.a;
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        if (((Boolean) i41Var.e.getValue()).booleanValue()) {
                            Uri uri = Uri.parse(str3);
                            uri.getClass();
                            for (String str4 : uri.getQueryParameterNames()) {
                                StringBuilder sb = new StringBuilder();
                                List<String> queryParameters = uri.getQueryParameters(str4);
                                if (queryParameters.size() > 1) {
                                    dk.u("Query parameter ", str4, " must only be present once in ", str3, ". To support repeated query parameters, use an array type for your argument and the pattern provided in your URI will be used to parse each query parameter instance.");
                                    return null;
                                }
                                String str5 = (String) oo.h0(queryParameters);
                                if (str5 == null) {
                                    i41Var.g = true;
                                    str5 = str4;
                                }
                                dm1 dm1Var = i41.n;
                                dm1Var.getClass();
                                str5.getClass();
                                Matcher matcher = dm1Var.f.matcher(str5);
                                matcher.getClass();
                                h41 h41Var = new h41();
                                int i = 0;
                                for (ke keVarK = dw1.k(matcher, 0, str5); keVarK != null; keVarK = keVarK.u()) {
                                    ry0 ry0VarB = ((sy0) keVarK.i).b(1);
                                    ry0VarB.getClass();
                                    h41Var.b.add(ry0VarB.a);
                                    if (keVarK.p().f > i) {
                                        String strQuote = Pattern.quote(str5.substring(i, keVarK.p().f));
                                        strQuote.getClass();
                                        sb.append(strQuote);
                                    }
                                    sb.append("([\\s\\S]+?)?");
                                    i = keVarK.p().g + 1;
                                }
                                if (i < str5.length()) {
                                    String strQuote2 = Pattern.quote(str5.substring(i));
                                    strQuote2.getClass();
                                    sb.append(strQuote2);
                                }
                                sb.append("$");
                                h41Var.a = i41.g(sb.toString());
                                linkedHashMap.put(str4, h41Var);
                            }
                        }
                        return linkedHashMap;
                    case 3:
                        String str6 = i41Var.a;
                        Uri uri2 = Uri.parse(str6);
                        uri2.getClass();
                        if (uri2.getFragment() == null) {
                            return null;
                        }
                        ArrayList arrayList2 = new ArrayList();
                        Uri uri3 = Uri.parse(str6);
                        uri3.getClass();
                        String fragment = uri3.getFragment();
                        StringBuilder sb2 = new StringBuilder();
                        fragment.getClass();
                        i41.a(fragment, arrayList2, sb2);
                        return new ic1(arrayList2, sb2.toString());
                    case 4:
                        ic1 ic1Var = (ic1) i41Var.h.getValue();
                        return (ic1Var == null || (list = (List) ic1Var.f) == null) ? new ArrayList() : list;
                    case 5:
                        ic1 ic1Var2 = (ic1) i41Var.h.getValue();
                        if (ic1Var2 != null) {
                            return (String) ic1Var2.g;
                        }
                        return null;
                    case 6:
                        String str7 = (String) i41Var.j.getValue();
                        if (str7 != null) {
                            return new dm1(str7, 0);
                        }
                        return null;
                    default:
                        return null;
                }
            }
        });
        final byte b6 = 5;
        this.j = to1.F(rt0Var, new zc0(this) { // from class: f41
            public final /* synthetic */ i41 g;

            {
                this.g = this;
            }

            @Override // defpackage.zc0
            public final Object a() {
                List list;
                byte b7 = b6;
                i41 i41Var = this.g;
                switch (b7) {
                    case 0:
                        String str2 = i41Var.c;
                        if (str2 != null) {
                            return new dm1(str2, 0);
                        }
                        return null;
                    case 1:
                        return Boolean.valueOf(i41.r.b(i41Var.a));
                    case 2:
                        String str3 = i41Var.a;
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        if (((Boolean) i41Var.e.getValue()).booleanValue()) {
                            Uri uri = Uri.parse(str3);
                            uri.getClass();
                            for (String str4 : uri.getQueryParameterNames()) {
                                StringBuilder sb = new StringBuilder();
                                List<String> queryParameters = uri.getQueryParameters(str4);
                                if (queryParameters.size() > 1) {
                                    dk.u("Query parameter ", str4, " must only be present once in ", str3, ". To support repeated query parameters, use an array type for your argument and the pattern provided in your URI will be used to parse each query parameter instance.");
                                    return null;
                                }
                                String str5 = (String) oo.h0(queryParameters);
                                if (str5 == null) {
                                    i41Var.g = true;
                                    str5 = str4;
                                }
                                dm1 dm1Var = i41.n;
                                dm1Var.getClass();
                                str5.getClass();
                                Matcher matcher = dm1Var.f.matcher(str5);
                                matcher.getClass();
                                h41 h41Var = new h41();
                                int i = 0;
                                for (ke keVarK = dw1.k(matcher, 0, str5); keVarK != null; keVarK = keVarK.u()) {
                                    ry0 ry0VarB = ((sy0) keVarK.i).b(1);
                                    ry0VarB.getClass();
                                    h41Var.b.add(ry0VarB.a);
                                    if (keVarK.p().f > i) {
                                        String strQuote = Pattern.quote(str5.substring(i, keVarK.p().f));
                                        strQuote.getClass();
                                        sb.append(strQuote);
                                    }
                                    sb.append("([\\s\\S]+?)?");
                                    i = keVarK.p().g + 1;
                                }
                                if (i < str5.length()) {
                                    String strQuote2 = Pattern.quote(str5.substring(i));
                                    strQuote2.getClass();
                                    sb.append(strQuote2);
                                }
                                sb.append("$");
                                h41Var.a = i41.g(sb.toString());
                                linkedHashMap.put(str4, h41Var);
                            }
                        }
                        return linkedHashMap;
                    case 3:
                        String str6 = i41Var.a;
                        Uri uri2 = Uri.parse(str6);
                        uri2.getClass();
                        if (uri2.getFragment() == null) {
                            return null;
                        }
                        ArrayList arrayList2 = new ArrayList();
                        Uri uri3 = Uri.parse(str6);
                        uri3.getClass();
                        String fragment = uri3.getFragment();
                        StringBuilder sb2 = new StringBuilder();
                        fragment.getClass();
                        i41.a(fragment, arrayList2, sb2);
                        return new ic1(arrayList2, sb2.toString());
                    case 4:
                        ic1 ic1Var = (ic1) i41Var.h.getValue();
                        return (ic1Var == null || (list = (List) ic1Var.f) == null) ? new ArrayList() : list;
                    case 5:
                        ic1 ic1Var2 = (ic1) i41Var.h.getValue();
                        if (ic1Var2 != null) {
                            return (String) ic1Var2.g;
                        }
                        return null;
                    case 6:
                        String str7 = (String) i41Var.j.getValue();
                        if (str7 != null) {
                            return new dm1(str7, 0);
                        }
                        return null;
                    default:
                        return null;
                }
            }
        });
        final byte b7 = 6;
        this.k = new u22(new zc0(this) { // from class: f41
            public final /* synthetic */ i41 g;

            {
                this.g = this;
            }

            @Override // defpackage.zc0
            public final Object a() {
                List list;
                byte b8 = b7;
                i41 i41Var = this.g;
                switch (b8) {
                    case 0:
                        String str2 = i41Var.c;
                        if (str2 != null) {
                            return new dm1(str2, 0);
                        }
                        return null;
                    case 1:
                        return Boolean.valueOf(i41.r.b(i41Var.a));
                    case 2:
                        String str3 = i41Var.a;
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        if (((Boolean) i41Var.e.getValue()).booleanValue()) {
                            Uri uri = Uri.parse(str3);
                            uri.getClass();
                            for (String str4 : uri.getQueryParameterNames()) {
                                StringBuilder sb = new StringBuilder();
                                List<String> queryParameters = uri.getQueryParameters(str4);
                                if (queryParameters.size() > 1) {
                                    dk.u("Query parameter ", str4, " must only be present once in ", str3, ". To support repeated query parameters, use an array type for your argument and the pattern provided in your URI will be used to parse each query parameter instance.");
                                    return null;
                                }
                                String str5 = (String) oo.h0(queryParameters);
                                if (str5 == null) {
                                    i41Var.g = true;
                                    str5 = str4;
                                }
                                dm1 dm1Var = i41.n;
                                dm1Var.getClass();
                                str5.getClass();
                                Matcher matcher = dm1Var.f.matcher(str5);
                                matcher.getClass();
                                h41 h41Var = new h41();
                                int i = 0;
                                for (ke keVarK = dw1.k(matcher, 0, str5); keVarK != null; keVarK = keVarK.u()) {
                                    ry0 ry0VarB = ((sy0) keVarK.i).b(1);
                                    ry0VarB.getClass();
                                    h41Var.b.add(ry0VarB.a);
                                    if (keVarK.p().f > i) {
                                        String strQuote = Pattern.quote(str5.substring(i, keVarK.p().f));
                                        strQuote.getClass();
                                        sb.append(strQuote);
                                    }
                                    sb.append("([\\s\\S]+?)?");
                                    i = keVarK.p().g + 1;
                                }
                                if (i < str5.length()) {
                                    String strQuote2 = Pattern.quote(str5.substring(i));
                                    strQuote2.getClass();
                                    sb.append(strQuote2);
                                }
                                sb.append("$");
                                h41Var.a = i41.g(sb.toString());
                                linkedHashMap.put(str4, h41Var);
                            }
                        }
                        return linkedHashMap;
                    case 3:
                        String str6 = i41Var.a;
                        Uri uri2 = Uri.parse(str6);
                        uri2.getClass();
                        if (uri2.getFragment() == null) {
                            return null;
                        }
                        ArrayList arrayList2 = new ArrayList();
                        Uri uri3 = Uri.parse(str6);
                        uri3.getClass();
                        String fragment = uri3.getFragment();
                        StringBuilder sb2 = new StringBuilder();
                        fragment.getClass();
                        i41.a(fragment, arrayList2, sb2);
                        return new ic1(arrayList2, sb2.toString());
                    case 4:
                        ic1 ic1Var = (ic1) i41Var.h.getValue();
                        return (ic1Var == null || (list = (List) ic1Var.f) == null) ? new ArrayList() : list;
                    case 5:
                        ic1 ic1Var2 = (ic1) i41Var.h.getValue();
                        if (ic1Var2 != null) {
                            return (String) ic1Var2.g;
                        }
                        return null;
                    case 6:
                        String str7 = (String) i41Var.j.getValue();
                        if (str7 != null) {
                            return new dm1(str7, 0);
                        }
                        return null;
                    default:
                        return null;
                }
            }
        });
        final byte b8 = 7;
        new u22(new zc0(this) { // from class: f41
            public final /* synthetic */ i41 g;

            {
                this.g = this;
            }

            @Override // defpackage.zc0
            public final Object a() {
                List list;
                byte b9 = b8;
                i41 i41Var = this.g;
                switch (b9) {
                    case 0:
                        String str2 = i41Var.c;
                        if (str2 != null) {
                            return new dm1(str2, 0);
                        }
                        return null;
                    case 1:
                        return Boolean.valueOf(i41.r.b(i41Var.a));
                    case 2:
                        String str3 = i41Var.a;
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        if (((Boolean) i41Var.e.getValue()).booleanValue()) {
                            Uri uri = Uri.parse(str3);
                            uri.getClass();
                            for (String str4 : uri.getQueryParameterNames()) {
                                StringBuilder sb = new StringBuilder();
                                List<String> queryParameters = uri.getQueryParameters(str4);
                                if (queryParameters.size() > 1) {
                                    dk.u("Query parameter ", str4, " must only be present once in ", str3, ". To support repeated query parameters, use an array type for your argument and the pattern provided in your URI will be used to parse each query parameter instance.");
                                    return null;
                                }
                                String str5 = (String) oo.h0(queryParameters);
                                if (str5 == null) {
                                    i41Var.g = true;
                                    str5 = str4;
                                }
                                dm1 dm1Var = i41.n;
                                dm1Var.getClass();
                                str5.getClass();
                                Matcher matcher = dm1Var.f.matcher(str5);
                                matcher.getClass();
                                h41 h41Var = new h41();
                                int i = 0;
                                for (ke keVarK = dw1.k(matcher, 0, str5); keVarK != null; keVarK = keVarK.u()) {
                                    ry0 ry0VarB = ((sy0) keVarK.i).b(1);
                                    ry0VarB.getClass();
                                    h41Var.b.add(ry0VarB.a);
                                    if (keVarK.p().f > i) {
                                        String strQuote = Pattern.quote(str5.substring(i, keVarK.p().f));
                                        strQuote.getClass();
                                        sb.append(strQuote);
                                    }
                                    sb.append("([\\s\\S]+?)?");
                                    i = keVarK.p().g + 1;
                                }
                                if (i < str5.length()) {
                                    String strQuote2 = Pattern.quote(str5.substring(i));
                                    strQuote2.getClass();
                                    sb.append(strQuote2);
                                }
                                sb.append("$");
                                h41Var.a = i41.g(sb.toString());
                                linkedHashMap.put(str4, h41Var);
                            }
                        }
                        return linkedHashMap;
                    case 3:
                        String str6 = i41Var.a;
                        Uri uri2 = Uri.parse(str6);
                        uri2.getClass();
                        if (uri2.getFragment() == null) {
                            return null;
                        }
                        ArrayList arrayList2 = new ArrayList();
                        Uri uri3 = Uri.parse(str6);
                        uri3.getClass();
                        String fragment = uri3.getFragment();
                        StringBuilder sb2 = new StringBuilder();
                        fragment.getClass();
                        i41.a(fragment, arrayList2, sb2);
                        return new ic1(arrayList2, sb2.toString());
                    case 4:
                        ic1 ic1Var = (ic1) i41Var.h.getValue();
                        return (ic1Var == null || (list = (List) ic1Var.f) == null) ? new ArrayList() : list;
                    case 5:
                        ic1 ic1Var2 = (ic1) i41Var.h.getValue();
                        if (ic1Var2 != null) {
                            return (String) ic1Var2.g;
                        }
                        return null;
                    case 6:
                        String str7 = (String) i41Var.j.getValue();
                        if (str7 != null) {
                            return new dm1(str7, 0);
                        }
                        return null;
                    default:
                        return null;
                }
            }
        });
        StringBuilder sb = new StringBuilder("^");
        if (!m.f.matcher(str).find()) {
            String strPattern = o.f.pattern();
            strPattern.getClass();
            sb.append(strPattern);
        }
        Pattern patternCompile = Pattern.compile("(\\?|#|$)");
        patternCompile.getClass();
        Matcher matcher = patternCompile.matcher(str);
        matcher.getClass();
        ke keVarK = dw1.k(matcher, 0, str);
        if (keVarK != null) {
            a(str.substring(0, keVarK.p().f), arrayList, sb);
            if (!p.f.matcher(sb).find() && !q.f.matcher(sb).find()) {
                z = true;
            }
            this.l = z;
            sb.append("($|(\\?(.)*)|(#(.)*))");
        }
        this.c = g(sb.toString());
    }

    public static void a(String str, ArrayList arrayList, StringBuilder sb) {
        dm1 dm1Var = n;
        dm1Var.getClass();
        Matcher matcher = dm1Var.f.matcher(str);
        matcher.getClass();
        int i = 0;
        for (ke keVarK = dw1.k(matcher, 0, str); keVarK != null; keVarK = keVarK.u()) {
            ry0 ry0VarB = ((sy0) keVarK.i).b(1);
            ry0VarB.getClass();
            arrayList.add(ry0VarB.a);
            if (keVarK.p().f > i) {
                String strQuote = Pattern.quote(str.substring(i, keVarK.p().f));
                strQuote.getClass();
                sb.append(strQuote);
            }
            String strPattern = q.f.pattern();
            strPattern.getClass();
            sb.append(strPattern);
            i = keVarK.p().g + 1;
        }
        if (i < str.length()) {
            String strQuote2 = Pattern.quote(str.substring(i));
            strQuote2.getClass();
            sb.append(strQuote2);
        }
    }

    public static String g(String str) {
        if (p02.J(str, "\\Q") && p02.J(str, "\\E")) {
            return w02.D(str, ".*", "\\E.*\\Q");
        }
        return p02.J(str, "\\.\\*") ? w02.D(str, "\\.\\*", ".*") : str;
    }

    public final int b(Uri uri) {
        if (uri == null) {
            return 0;
        }
        List<String> pathSegments = uri.getPathSegments();
        Uri uri2 = Uri.parse(this.a);
        uri2.getClass();
        List<String> pathSegments2 = uri2.getPathSegments();
        pathSegments.getClass();
        pathSegments2.getClass();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Object obj : pathSegments) {
            if (pathSegments2.contains(obj)) {
                linkedHashSet.add(obj);
            }
        }
        return linkedHashSet.size();
    }

    public final ArrayList c() {
        Collection collectionValues = ((Map) this.f.getValue()).values();
        ArrayList arrayList = new ArrayList();
        Iterator it = collectionValues.iterator();
        while (it.hasNext()) {
            to.Z(((h41) it.next()).b, arrayList);
        }
        return oo.q0(oo.q0(this.b, arrayList), (List) this.i.getValue());
    }

    public final Bundle d(Uri uri, LinkedHashMap linkedHashMap) {
        ke keVarA;
        ke keVarA2;
        String strDecode;
        uri.getClass();
        dm1 dm1Var = (dm1) this.d.getValue();
        if (dm1Var != null && (keVarA = dm1Var.a(uri.toString())) != null) {
            Bundle bundleM = p5.m((ic1[]) Arrays.copyOf(new ic1[0], 0));
            if (e(keVarA, bundleM, linkedHashMap) && (!((Boolean) this.e.getValue()).booleanValue() || f(uri, bundleM, linkedHashMap))) {
                String fragment = uri.getFragment();
                dm1 dm1Var2 = (dm1) this.k.getValue();
                if (dm1Var2 != null && (keVarA2 = dm1Var2.a(String.valueOf(fragment))) != null) {
                    List list = (List) this.i.getValue();
                    ArrayList arrayList = new ArrayList(po.X(list, 10));
                    int i = 0;
                    for (Object obj : list) {
                        int i2 = i + 1;
                        if (i < 0) {
                            d91.T();
                            throw null;
                        }
                        String str = (String) obj;
                        ry0 ry0VarB = ((sy0) keVarA2.i).b(i2);
                        if (ry0VarB != null) {
                            strDecode = Uri.decode(ry0VarB.a);
                            strDecode.getClass();
                        } else {
                            strDecode = null;
                        }
                        if (strDecode == null) {
                            strDecode = "";
                        }
                        if (linkedHashMap.get(str) != null) {
                            h81.m();
                            return null;
                        }
                        try {
                            str.getClass();
                            bundleM.putString(str, strDecode);
                            arrayList.add(nc2.a);
                            i = i2;
                        } catch (IllegalArgumentException unused) {
                        }
                    }
                }
                if (wi2.w(linkedHashMap, new g41(bundleM, (byte) 0)).isEmpty()) {
                    return bundleM;
                }
            }
        }
        return null;
    }

    public final boolean e(ke keVar, Bundle bundle, LinkedHashMap linkedHashMap) {
        ArrayList arrayList = this.b;
        ArrayList arrayList2 = new ArrayList(po.X(arrayList, 10));
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            int i3 = i + 1;
            String strDecode = null;
            if (i < 0) {
                d91.T();
                throw null;
            }
            String str = (String) obj;
            ry0 ry0VarB = ((sy0) keVar.i).b(i3);
            if (ry0VarB != null) {
                strDecode = Uri.decode(ry0VarB.a);
                strDecode.getClass();
            }
            if (strDecode == null) {
                strDecode = "";
            }
            if (linkedHashMap.get(str) != null) {
                h81.m();
                return false;
            }
            try {
                str.getClass();
                bundle.putString(str, strDecode);
                arrayList2.add(nc2.a);
                i = i3;
            } catch (IllegalArgumentException unused) {
                return false;
            }
        }
        return true;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof i41)) {
            return false;
        }
        return this.a.equals(((i41) obj).a);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00a7  */
    /* JADX WARN: Multi-variable type inference failed */
    public final boolean f(Uri uri, Bundle bundle, LinkedHashMap linkedHashMap) {
        ke keVar;
        Object objValueOf;
        String query;
        for (Map.Entry entry : ((Map) this.f.getValue()).entrySet()) {
            String str = (String) entry.getKey();
            h41 h41Var = (h41) entry.getValue();
            List<String> queryParameters = uri.getQueryParameters(str);
            if (this.g && (query = uri.getQuery()) != null && !query.equals(uri.toString())) {
                queryParameters = d91.C(query);
            }
            nc2 nc2Var = nc2.a;
            boolean z = false;
            Bundle bundleM = p5.m((ic1[]) Arrays.copyOf(new ic1[0], 0));
            ArrayList arrayList = h41Var.b;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                if (linkedHashMap.get((String) obj) != null) {
                    h81.m();
                    return false;
                }
            }
            for (String str2 : queryParameters) {
                String str3 = h41Var.a;
                if (str3 != null) {
                    Pattern patternCompile = Pattern.compile(str3);
                    patternCompile.getClass();
                    str2.getClass();
                    Matcher matcher = patternCompile.matcher(str2);
                    matcher.getClass();
                    if (matcher.matches()) {
                        keVar = new ke(matcher, str2);
                    } else {
                        keVar = null;
                    }
                } else {
                    keVar = null;
                }
                if (keVar == null) {
                    return z;
                }
                ArrayList arrayList2 = h41Var.b;
                ArrayList arrayList3 = new ArrayList(po.X(arrayList2, 10));
                int size2 = arrayList2.size();
                int i2 = z;
                int i3 = i2;
                while (i2 < size2) {
                    Object obj2 = arrayList2.get(i2);
                    i2++;
                    boolean z2 = z;
                    int i4 = i3 + 1;
                    if (i3 < 0) {
                        d91.T();
                        throw null;
                    }
                    String str4 = (String) obj2;
                    ry0 ry0VarB = ((sy0) keVar.i).b(i4);
                    String str5 = ry0VarB != null ? ry0VarB.a : null;
                    if (str5 == null) {
                        str5 = "";
                    }
                    if (linkedHashMap.get(str4) != null) {
                        h81.m();
                        return z2;
                    }
                    try {
                        str4.getClass();
                        if (bundleM.containsKey(str4)) {
                            objValueOf = Boolean.valueOf(!bundleM.containsKey(str4));
                        } else {
                            bundleM.putString(str4, str5);
                            objValueOf = nc2Var;
                        }
                    } catch (IllegalArgumentException unused) {
                    }
                    arrayList3.add(objValueOf);
                    i3 = i4;
                    z = z2;
                }
            }
            bundle.putAll(bundleM);
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode() * 961;
    }
}
