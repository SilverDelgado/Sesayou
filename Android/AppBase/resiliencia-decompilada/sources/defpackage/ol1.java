package defpackage;

import android.R;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Log;
import android.view.KeyEvent;
import android.view.inputmethod.BaseInputConnection;
import android.view.inputmethod.CompletionInfo;
import android.view.inputmethod.CorrectionInfo;
import android.view.inputmethod.DeleteGesture;
import android.view.inputmethod.DeleteRangeGesture;
import android.view.inputmethod.ExtractedText;
import android.view.inputmethod.ExtractedTextRequest;
import android.view.inputmethod.HandwritingGesture;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputContentInfo;
import android.view.inputmethod.InsertGesture;
import android.view.inputmethod.JoinOrSplitGesture;
import android.view.inputmethod.PreviewableHandwritingGesture;
import android.view.inputmethod.RemoveSpaceGesture;
import android.view.inputmethod.SelectGesture;
import android.view.inputmethod.SelectRangeGesture;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.function.IntConsumer;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class ol1 implements InputConnection {
    public final p1 a;
    public final boolean b;
    public final bu0 c;
    public final a62 d;
    public final ye2 e;
    public int f;
    public i62 g;
    public int h;
    public boolean i;
    public final ArrayList j = new ArrayList();
    public boolean k = true;

    public ol1(i62 i62Var, p1 p1Var, boolean z, bu0 bu0Var, a62 a62Var, ye2 ye2Var) {
        this.a = p1Var;
        this.b = z;
        this.c = bu0Var;
        this.d = a62Var;
        this.e = ye2Var;
        this.g = i62Var;
    }

    public final void a(r40 r40Var) {
        this.f++;
        try {
            this.j.add(r40Var);
        } finally {
            b();
        }
    }

    public final boolean b() {
        int i = this.f - 1;
        this.f = i;
        if (i == 0) {
            ArrayList arrayList = this.j;
            if (!arrayList.isEmpty()) {
                ((cu0) this.a.g).c.k(new ArrayList(arrayList));
                arrayList.clear();
            }
        }
        return this.f > 0;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean beginBatchEdit() {
        boolean z = this.k;
        if (!z) {
            return z;
        }
        this.f++;
        return true;
    }

    public final void c(int i) {
        sendKeyEvent(new KeyEvent(0, i));
        sendKeyEvent(new KeyEvent(1, i));
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean clearMetaKeyStates(int i) {
        boolean z = this.k;
        if (z) {
            return false;
        }
        return z;
    }

    @Override // android.view.inputmethod.InputConnection
    public final void closeConnection() {
        this.j.clear();
        this.f = 0;
        this.k = false;
        ArrayList arrayList = ((cu0) this.a.g).j;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (sm.d(((WeakReference) arrayList.get(i)).get(), this)) {
                arrayList.remove(i);
                return;
            }
        }
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitCompletion(CompletionInfo completionInfo) {
        boolean z = this.k;
        if (z) {
            return false;
        }
        return z;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitContent(InputContentInfo inputContentInfo, int i, Bundle bundle) {
        boolean z = this.k;
        if (z) {
            return false;
        }
        return z;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitCorrection(CorrectionInfo correctionInfo) {
        boolean z = this.k;
        return z ? this.b : z;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitText(CharSequence charSequence, int i) {
        boolean z = this.k;
        if (z) {
            a(new pp(String.valueOf(charSequence), i));
        }
        return z;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingText(int i, int i2) {
        boolean z = this.k;
        if (!z) {
            return z;
        }
        a(new vz(i, i2));
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingTextInCodePoints(int i, int i2) {
        boolean z = this.k;
        if (!z) {
            return z;
        }
        a(new wz(i, i2));
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean endBatchEdit() {
        return b();
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean finishComposingText() {
        boolean z = this.k;
        if (!z) {
            return z;
        }
        a(new x70());
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final int getCursorCapsMode(int i) {
        i62 i62Var = this.g;
        return TextUtils.getCapsMode(i62Var.a.g, d72.f(i62Var.b), i);
    }

    @Override // android.view.inputmethod.InputConnection
    public final ExtractedText getExtractedText(ExtractedTextRequest extractedTextRequest, int i) {
        boolean z = (i & 1) != 0;
        this.i = z;
        if (z) {
            this.h = extractedTextRequest != null ? extractedTextRequest.token : 0;
        }
        return rc1.p(this.g);
    }

    @Override // android.view.inputmethod.InputConnection
    public final Handler getHandler() {
        return null;
    }

    @Override // android.view.inputmethod.InputConnection
    public final CharSequence getSelectedText(int i) {
        if (d72.c(this.g.b)) {
            return null;
        }
        return na1.h(this.g).g;
    }

    @Override // android.view.inputmethod.InputConnection
    public final CharSequence getTextAfterCursor(int i, int i2) {
        return na1.i(this.g, i).g;
    }

    @Override // android.view.inputmethod.InputConnection
    public final CharSequence getTextBeforeCursor(int i, int i2) {
        return na1.j(this.g, i).g;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean performContextMenuAction(int i) {
        boolean z = this.k;
        if (z) {
            z = false;
            switch (i) {
                case R.id.selectAll:
                    a(new cw1(0, this.g.a.g.length()));
                    break;
                case R.id.cut:
                    c(277);
                    return false;
                case R.id.copy:
                    c(278);
                    return false;
                case R.id.paste:
                    c(279);
                    return false;
                default:
                    return false;
            }
        }
        return z;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean performEditorAction(int i) {
        int i2;
        boolean z = this.k;
        if (z) {
            z = true;
            if (i != 0) {
                switch (i) {
                    case 2:
                        i2 = 2;
                        break;
                    case 3:
                        i2 = 3;
                        break;
                    case 4:
                        i2 = 4;
                        break;
                    case 5:
                        i2 = 6;
                        break;
                    case 6:
                        i2 = 7;
                        break;
                    case 7:
                        i2 = 5;
                        break;
                    default:
                        Log.w("RecordingIC", "IME sends unsupported Editor Action: " + i);
                        i2 = 1;
                        break;
                }
            } else {
                i2 = 1;
            }
            ((cu0) this.a.g).d.k(new vi0(i2));
        }
        return z;
    }

    /* JADX WARN: Code duplicated, block: B:129:0x02c6  */
    @Override // android.view.inputmethod.InputConnection
    public final void performHandwritingGesture(HandwritingGesture handwritingGesture, Executor executor, final IntConsumer intConsumer) {
        xb xbVar;
        long jH;
        int i;
        int i2;
        int i3;
        String string;
        x62 x62VarD;
        x62 x62VarD2;
        v62 v62Var;
        if (Build.VERSION.SDK_INT >= 34) {
            q qVar = new q(this, (byte) 24);
            bu0 bu0Var = this.c;
            final int iR = 3;
            if (bu0Var != null && (xbVar = bu0Var.j) != null) {
                x62 x62VarD3 = bu0Var.d();
                if (xbVar.equals((x62VarD3 == null || (v62Var = x62VarD3.a.a) == null) ? null : v62Var.a)) {
                    boolean zQ = f7.q(handwritingGesture);
                    a62 a62Var = this.d;
                    if (zQ) {
                        SelectGesture selectGestureL = f7.l(handwritingGesture);
                        long jT = sm.t(bu0Var, t61.q(selectGestureL.getSelectionArea()), selectGestureL.getGranularity() == 1 ? 1 : 0);
                        if (d72.c(jT)) {
                            iR = tm0.r(yf0.o(selectGestureL), qVar);
                        } else {
                            qVar.k(new cw1((int) (jT >> 32), (int) (jT & 4294967295L)));
                            if (a62Var != null) {
                                a62Var.e(true);
                            }
                            iR = 1;
                        }
                    } else if (yf0.z(handwritingGesture)) {
                        DeleteGesture deleteGestureM = yf0.m(handwritingGesture);
                        int i4 = deleteGestureM.getGranularity() != 1 ? 0 : 1;
                        long jT2 = sm.t(bu0Var, t61.q(deleteGestureM.getDeletionArea()), i4);
                        if (d72.c(jT2)) {
                            iR = tm0.r(yf0.o(deleteGestureM), qVar);
                        } else {
                            tm0.P(jT2, xbVar, i4 == 1, qVar);
                            iR = 1;
                        }
                    } else if (yf0.B(handwritingGesture)) {
                        SelectRangeGesture selectRangeGestureQ = yf0.q(handwritingGesture);
                        long jU = sm.u(bu0Var, t61.q(selectRangeGestureQ.getSelectionStartArea()), t61.q(selectRangeGestureQ.getSelectionEndArea()), selectRangeGestureQ.getGranularity() == 1 ? 1 : 0);
                        if (d72.c(jU)) {
                            iR = tm0.r(yf0.o(selectRangeGestureQ), qVar);
                        } else {
                            qVar.k(new cw1((int) (jU >> 32), (int) (jU & 4294967295L)));
                            if (a62Var != null) {
                                a62Var.e(true);
                            }
                            iR = 1;
                        }
                    } else if (yf0.C(handwritingGesture)) {
                        DeleteRangeGesture deleteRangeGestureN = yf0.n(handwritingGesture);
                        int i5 = deleteRangeGestureN.getGranularity() != 1 ? 0 : 1;
                        long jU2 = sm.u(bu0Var, t61.q(deleteRangeGestureN.getDeletionStartArea()), t61.q(deleteRangeGestureN.getDeletionEndArea()), i5);
                        if (d72.c(jU2)) {
                            iR = tm0.r(yf0.o(deleteRangeGestureN), qVar);
                        } else {
                            tm0.P(jU2, xbVar, i5 == 1, qVar);
                            iR = 1;
                        }
                    } else {
                        boolean zU = yf0.u(handwritingGesture);
                        ye2 ye2Var = this.e;
                        if (zU) {
                            JoinOrSplitGesture joinOrSplitGestureP = yf0.p(handwritingGesture);
                            if (ye2Var == null) {
                                iR = tm0.r(yf0.y(joinOrSplitGestureP), qVar);
                            } else {
                                int iR2 = sm.r(bu0Var, sm.O(joinOrSplitGestureP.getJoinOrSplitPoint()), ye2Var);
                                if (iR2 == -1 || ((x62VarD2 = bu0Var.d()) != null && sm.v(x62VarD2.a, iR2))) {
                                    iR = tm0.r(yf0.o(joinOrSplitGestureP), qVar);
                                } else {
                                    int iCharCount = iR2;
                                    while (iCharCount > 0) {
                                        int iCodePointBefore = Character.codePointBefore(xbVar, iCharCount);
                                        if (!sm.y(iCodePointBefore)) {
                                            break;
                                        } else {
                                            iCharCount -= Character.charCount(iCodePointBefore);
                                        }
                                    }
                                    while (iR2 < xbVar.g.length()) {
                                        int iCodePointAt = Character.codePointAt(xbVar, iR2);
                                        if (!sm.y(iCodePointAt)) {
                                            break;
                                        } else {
                                            iR2 += Character.charCount(iCodePointAt);
                                        }
                                    }
                                    long jC = qa1.c(iCharCount, iR2);
                                    if (d72.c(jC)) {
                                        int i6 = (int) (jC >> 32);
                                        qVar.k(new zf0(new r40[]{new cw1(i6, i6), new pp(" ", 1)}));
                                    } else {
                                        tm0.P(jC, xbVar, false, qVar);
                                    }
                                    iR = 1;
                                }
                            }
                        } else if (f7.v(handwritingGesture)) {
                            InsertGesture insertGestureJ = f7.j(handwritingGesture);
                            if (ye2Var == null) {
                                iR = tm0.r(yf0.y(insertGestureJ), qVar);
                            } else {
                                int iR3 = sm.r(bu0Var, sm.O(insertGestureJ.getInsertionPoint()), ye2Var);
                                if (iR3 == -1 || ((x62VarD = bu0Var.d()) != null && sm.v(x62VarD.a, iR3))) {
                                    iR = tm0.r(yf0.o(insertGestureJ), qVar);
                                } else {
                                    qVar.k(new zf0(new r40[]{new cw1(iR3, iR3), new pp(insertGestureJ.getTextToInsert(), 1)}));
                                    iR = 1;
                                }
                            }
                        } else if (f7.x(handwritingGesture)) {
                            RemoveSpaceGesture removeSpaceGestureK = f7.k(handwritingGesture);
                            x62 x62VarD4 = bu0Var.d();
                            w62 w62Var = x62VarD4 != null ? x62VarD4.a : null;
                            long jO = sm.O(removeSpaceGestureK.getStartPoint());
                            long jO2 = sm.O(removeSpaceGestureK.getEndPoint());
                            lq0 lq0VarC = bu0Var.c();
                            if (w62Var != null) {
                                p11 p11Var = w62Var.b;
                                if (lq0VarC == null) {
                                    jH = d72.b;
                                } else {
                                    long jA = lq0VarC.A(jO);
                                    long jA2 = lq0VarC.A(jO2);
                                    int iQ = sm.q(p11Var, jA, ye2Var);
                                    int iQ2 = sm.q(p11Var, jA2, ye2Var);
                                    if (iQ != -1) {
                                        if (iQ2 != -1) {
                                            iQ = Math.min(iQ, iQ2);
                                        }
                                        iQ2 = iQ;
                                    } else if (iQ2 == -1) {
                                        jH = d72.b;
                                    }
                                    float fB = (p11Var.b(iQ2) + p11Var.f(iQ2)) / 2.0f;
                                    int i7 = (int) (jA >> 32);
                                    int i8 = (int) (jA2 >> 32);
                                    jH = p11Var.h(new rl1(Math.min(Float.intBitsToFloat(i7), Float.intBitsToFloat(i8)), fB - 0.1f, Math.max(Float.intBitsToFloat(i7), Float.intBitsToFloat(i8)), fB + 0.1f), 0, v01.z);
                                }
                            } else {
                                jH = d72.b;
                            }
                            if (d72.c(jH)) {
                                iR = tm0.r(yf0.o(removeSpaceGestureK), qVar);
                            } else {
                                String str = xbVar.subSequence(d72.f(jH), d72.e(jH)).g;
                                Pattern patternCompile = Pattern.compile("\\s+");
                                patternCompile.getClass();
                                str.getClass();
                                Matcher matcher = patternCompile.matcher(str);
                                matcher.getClass();
                                ke keVarK = dw1.k(matcher, 0, str);
                                if (keVarK == null) {
                                    string = str.toString();
                                    i2 = -1;
                                    i = -1;
                                } else {
                                    int length = str.length();
                                    StringBuilder sb = new StringBuilder(length);
                                    int i9 = 0;
                                    i = -1;
                                    while (true) {
                                        sb.append((CharSequence) str, i9, keVarK.p().f);
                                        if (i == -1) {
                                            i = keVarK.p().f;
                                        }
                                        i2 = keVarK.p().g + 1;
                                        sb.append((CharSequence) "");
                                        i3 = keVarK.p().g + 1;
                                        keVarK = keVarK.u();
                                        if (i3 >= length || keVarK == null) {
                                            break;
                                        } else {
                                            i9 = i3;
                                        }
                                    }
                                    if (i3 < length) {
                                        sb.append((CharSequence) str, i3, length);
                                    }
                                    string = sb.toString();
                                }
                                if (i == -1 || i2 == -1) {
                                    iR = tm0.r(yf0.o(removeSpaceGestureK), qVar);
                                } else {
                                    int i10 = (int) (jH >> 32);
                                    iR = 1;
                                    qVar.k(new zf0(new r40[]{new cw1(i10 + i, i10 + i2), new pp(string.substring(i, string.length() - (d72.d(jH) - i2)), 1)}));
                                }
                            }
                        } else {
                            iR = 2;
                        }
                    }
                }
            }
            if (intConsumer == null) {
                return;
            }
            if (executor != null) {
                executor.execute(new Runnable() { // from class: ec
                    @Override // java.lang.Runnable
                    public final void run() {
                        intConsumer.accept(iR);
                    }
                });
            } else {
                intConsumer.accept(iR);
            }
        }
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean performPrivateCommand(String str, Bundle bundle) {
        boolean z = this.k;
        if (z) {
            return true;
        }
        return z;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean previewHandwritingGesture(PreviewableHandwritingGesture previewableHandwritingGesture, CancellationSignal cancellationSignal) {
        bu0 bu0Var;
        xb xbVar;
        v62 v62Var;
        if (Build.VERSION.SDK_INT >= 34 && (bu0Var = this.c) != null && (xbVar = bu0Var.j) != null) {
            x62 x62VarD = bu0Var.d();
            if (xbVar.equals((x62VarD == null || (v62Var = x62VarD.a.a) == null) ? null : v62Var.a)) {
                boolean zQ = f7.q(previewableHandwritingGesture);
                byte b = 1;
                tf0 tf0Var = tf0.f;
                a62 a62Var = this.d;
                if (zQ) {
                    SelectGesture selectGestureL = f7.l(previewableHandwritingGesture);
                    if (a62Var != null) {
                        long jT = sm.t(bu0Var, t61.q(selectGestureL.getSelectionArea()), selectGestureL.getGranularity() != 1 ? 0 : 1);
                        bu0 bu0Var2 = a62Var.d;
                        if (bu0Var2 != null) {
                            bu0Var2.f(jT);
                        }
                        bu0 bu0Var3 = a62Var.d;
                        if (bu0Var3 != null) {
                            bu0Var3.e(d72.b);
                        }
                        if (!d72.c(jT)) {
                            a62Var.u(false);
                            a62Var.r(tf0Var);
                        }
                    }
                } else if (yf0.z(previewableHandwritingGesture)) {
                    DeleteGesture deleteGestureM = yf0.m(previewableHandwritingGesture);
                    if (a62Var != null) {
                        long jT2 = sm.t(bu0Var, t61.q(deleteGestureM.getDeletionArea()), deleteGestureM.getGranularity() != 1 ? 0 : 1);
                        bu0 bu0Var4 = a62Var.d;
                        if (bu0Var4 != null) {
                            bu0Var4.e(jT2);
                        }
                        bu0 bu0Var5 = a62Var.d;
                        if (bu0Var5 != null) {
                            bu0Var5.f(d72.b);
                        }
                        if (!d72.c(jT2)) {
                            a62Var.u(false);
                            a62Var.r(tf0Var);
                        }
                    }
                } else if (yf0.B(previewableHandwritingGesture)) {
                    SelectRangeGesture selectRangeGestureQ = yf0.q(previewableHandwritingGesture);
                    if (a62Var != null) {
                        long jU = sm.u(bu0Var, t61.q(selectRangeGestureQ.getSelectionStartArea()), t61.q(selectRangeGestureQ.getSelectionEndArea()), selectRangeGestureQ.getGranularity() != 1 ? 0 : 1);
                        bu0 bu0Var6 = a62Var.d;
                        if (bu0Var6 != null) {
                            bu0Var6.f(jU);
                        }
                        bu0 bu0Var7 = a62Var.d;
                        if (bu0Var7 != null) {
                            bu0Var7.e(d72.b);
                        }
                        if (!d72.c(jU)) {
                            a62Var.u(false);
                            a62Var.r(tf0Var);
                        }
                    }
                } else if (yf0.C(previewableHandwritingGesture)) {
                    DeleteRangeGesture deleteRangeGestureN = yf0.n(previewableHandwritingGesture);
                    if (a62Var != null) {
                        long jU2 = sm.u(bu0Var, t61.q(deleteRangeGestureN.getDeletionStartArea()), t61.q(deleteRangeGestureN.getDeletionEndArea()), deleteRangeGestureN.getGranularity() != 1 ? 0 : 1);
                        bu0 bu0Var8 = a62Var.d;
                        if (bu0Var8 != null) {
                            bu0Var8.e(jU2);
                        }
                        bu0 bu0Var9 = a62Var.d;
                        if (bu0Var9 != null) {
                            bu0Var9.f(d72.b);
                        }
                        if (!d72.c(jU2)) {
                            a62Var.u(false);
                            a62Var.r(tf0Var);
                        }
                    }
                }
                if (cancellationSignal != null) {
                    cancellationSignal.setOnCancelListener(new ur(a62Var, b));
                }
                return true;
            }
        }
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean reportFullscreenMode(boolean z) {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x0065 A[Catch: all -> 0x006f, TryCatch #0 {all -> 0x006f, blocks: (B:44:0x005b, B:46:0x0065, B:48:0x006b, B:51:0x0071), top: B:57:0x005b }] */
    /* JADX WARN: Code duplicated, block: B:48:0x006b A[Catch: all -> 0x006f, TryCatch #0 {all -> 0x006f, blocks: (B:44:0x005b, B:46:0x0065, B:48:0x006b, B:51:0x0071), top: B:57:0x005b }] */
    /* JADX WARN: Code duplicated, block: B:57:0x005b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // android.view.inputmethod.InputConnection
    public final boolean requestCursorUpdates(int i) {
        boolean z;
        boolean z2;
        boolean z3;
        wt0 wt0Var;
        boolean z4 = this.k;
        if (!z4) {
            return z4;
        }
        boolean z5 = false;
        boolean z6 = (i & 1) != 0;
        boolean z7 = (i & 2) != 0;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 33) {
            z2 = (i & 16) != 0;
            z3 = (i & 8) != 0;
            boolean z8 = (i & 4) != 0;
            if (i2 >= 34 && (i & 32) != 0) {
                z5 = true;
            }
            if (z2 || z3 || z8 || z5) {
                z = z5;
                z5 = z8;
            } else {
                if (i2 >= 34) {
                    z = true;
                    z5 = true;
                } else {
                    z = z5;
                    z5 = true;
                }
                z2 = z5;
            }
            wt0Var = ((cu0) this.a.g).m;
            synchronized (wt0Var.c) {
                try {
                    wt0Var.f = z2;
                    wt0Var.g = z3;
                    wt0Var.h = z5;
                    wt0Var.i = z;
                    if (z6) {
                        wt0Var.e = true;
                        if (wt0Var.j != null) {
                            wt0Var.a();
                        }
                    }
                    wt0Var.d = z7;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return true;
        }
        z = false;
        z2 = true;
        z3 = z2;
        wt0Var = ((cu0) this.a.g).m;
        synchronized (wt0Var.c) {
            wt0Var.f = z2;
            wt0Var.g = z3;
            wt0Var.h = z5;
            wt0Var.i = z;
            if (z6) {
                wt0Var.e = true;
                if (wt0Var.j != null) {
                    wt0Var.a();
                }
            }
            wt0Var.d = z7;
            return true;
        }
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean sendKeyEvent(KeyEvent keyEvent) {
        boolean z = this.k;
        if (!z) {
            return z;
        }
        ((BaseInputConnection) ((cu0) this.a.g).k.getValue()).sendKeyEvent(keyEvent);
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setComposingRegion(int i, int i2) {
        boolean z = this.k;
        if (z) {
            a(new aw1(i, i2));
        }
        return z;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setComposingText(CharSequence charSequence, int i) {
        boolean z = this.k;
        if (z) {
            a(new bw1(String.valueOf(charSequence), i));
        }
        return z;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setSelection(int i, int i2) {
        boolean z = this.k;
        if (!z) {
            return z;
        }
        a(new cw1(i, i2));
        return true;
    }
}
