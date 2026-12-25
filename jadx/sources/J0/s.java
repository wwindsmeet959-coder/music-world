package J0;

import A.G;
import D0.I;
import android.R;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Log;
import android.view.KeyEvent;
import android.view.inputmethod.BaseInputConnection;
import android.view.inputmethod.CompletionInfo;
import android.view.inputmethod.CorrectionInfo;
import android.view.inputmethod.ExtractedText;
import android.view.inputmethod.ExtractedTextRequest;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputContentInfo;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class s implements InputConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final G f2257a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f2258b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f2259c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public w f2260d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2261e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f2262f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f2263g = new ArrayList();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f2264h = true;

    public s(w wVar, G g4, boolean z3) {
        this.f2257a = g4;
        this.f2258b = z3;
        this.f2260d = wVar;
    }

    public final void a(i iVar) {
        this.f2259c++;
        try {
            this.f2263g.add(iVar);
        } finally {
            b();
        }
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [D2.c, E2.m] */
    public final boolean b() {
        int i4 = this.f2259c - 1;
        this.f2259c = i4;
        if (i4 == 0) {
            ArrayList arrayList = this.f2263g;
            if (!arrayList.isEmpty()) {
                ((z) this.f2257a.f30e).f2285e.invoke(p067r2.l.Z(arrayList));
                arrayList.clear();
            }
        }
        return this.f2259c > 0;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean beginBatchEdit() {
        boolean z3 = this.f2264h;
        if (!z3) {
            return z3;
        }
        this.f2259c++;
        return true;
    }

    public final void c(int i4) {
        sendKeyEvent(new KeyEvent(0, i4));
        sendKeyEvent(new KeyEvent(1, i4));
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean clearMetaKeyStates(int i4) {
        boolean z3 = this.f2264h;
        if (z3) {
            return false;
        }
        return z3;
    }

    @Override // android.view.inputmethod.InputConnection
    public final void closeConnection() {
        this.f2263g.clear();
        this.f2259c = 0;
        this.f2264h = false;
        z zVar = (z) this.f2257a.f30e;
        int size = zVar.f2289i.size();
        for (int i4 = 0; i4 < size; i4++) {
            ArrayList arrayList = zVar.f2289i;
            if (E2.l.a(((WeakReference) arrayList.get(i4)).get(), this)) {
                arrayList.remove(i4);
                return;
            }
        }
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitCompletion(CompletionInfo completionInfo) {
        boolean z3 = this.f2264h;
        if (z3) {
            return false;
        }
        return z3;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitContent(InputContentInfo inputContentInfo, int i4, Bundle bundle) {
        boolean z3 = this.f2264h;
        if (z3) {
            return false;
        }
        return z3;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitCorrection(CorrectionInfo correctionInfo) {
        boolean z3 = this.f2264h;
        return z3 ? this.f2258b : z3;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitText(CharSequence charSequence, int i4) {
        boolean z3 = this.f2264h;
        if (z3) {
            a(new C0148a(String.valueOf(charSequence), i4));
        }
        return z3;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingText(int i4, int i5) {
        boolean z3 = this.f2264h;
        if (!z3) {
            return z3;
        }
        a(new g(i4, i5));
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingTextInCodePoints(int i4, int i5) {
        boolean z3 = this.f2264h;
        if (!z3) {
            return z3;
        }
        a(new h(i4, i5));
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean endBatchEdit() {
        return b();
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean finishComposingText() {
        boolean z3 = this.f2264h;
        if (!z3) {
            return z3;
        }
        a(new k());
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final int getCursorCapsMode(int i4) {
        w wVar = this.f2260d;
        return TextUtils.getCapsMode(wVar.f2271a.f655a, I.e(wVar.f2272b), i4);
    }

    @Override // android.view.inputmethod.InputConnection
    public final ExtractedText getExtractedText(ExtractedTextRequest extractedTextRequest, int i4) {
        boolean z3 = (i4 & 1) != 0;
        this.f2262f = z3;
        if (z3) {
            this.f2261e = extractedTextRequest != null ? extractedTextRequest.token : 0;
        }
        return E1.b.c0(this.f2260d);
    }

    @Override // android.view.inputmethod.InputConnection
    public final Handler getHandler() {
        return null;
    }

    @Override // android.view.inputmethod.InputConnection
    public final CharSequence getSelectedText(int i4) {
        if (I.b(this.f2260d.f2272b)) {
            return null;
        }
        return G2.a.B(this.f2260d).f655a;
    }

    @Override // android.view.inputmethod.InputConnection
    public final CharSequence getTextAfterCursor(int i4, int i5) {
        return G2.a.C(this.f2260d, i4).f655a;
    }

    @Override // android.view.inputmethod.InputConnection
    public final CharSequence getTextBeforeCursor(int i4, int i5) {
        return G2.a.D(this.f2260d, i4).f655a;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // android.view.inputmethod.InputConnection
    public final boolean performContextMenuAction(int i4) {
        boolean z3 = this.f2264h;
        if (z3) {
            z3 = false;
            switch (i4) {
                case R.id.selectAll:
                    a(new v(0, this.f2260d.f2271a.f655a.length()));
                    break;
                case R.id.cut:
                    c(277);
                    break;
                case R.id.copy:
                    c(278);
                    break;
                case R.id.paste:
                    c(279);
                    break;
            }
        }
        return z3;
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [D2.c, E2.m] */
    @Override // android.view.inputmethod.InputConnection
    public final boolean performEditorAction(int i4) {
        int i5;
        boolean z3 = this.f2264h;
        if (z3) {
            z3 = true;
            if (i4 != 0) {
                switch (i4) {
                    case 2:
                        i5 = 2;
                        break;
                    case 3:
                        i5 = 3;
                        break;
                    case 4:
                        i5 = 4;
                        break;
                    case 5:
                        i5 = 6;
                        break;
                    case 6:
                        i5 = 7;
                        break;
                    case 7:
                        i5 = 5;
                        break;
                    default:
                        Log.w("RecordingIC", "IME sends unsupported Editor Action: " + i4);
                        i5 = 1;
                        break;
                }
            } else {
                i5 = 1;
            }
            ((z) this.f2257a.f30e).f2286f.invoke(new l(i5));
        }
        return z3;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean performPrivateCommand(String str, Bundle bundle) {
        boolean z3 = this.f2264h;
        if (z3) {
            return true;
        }
        return z3;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean reportFullscreenMode(boolean z3) {
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean requestCursorUpdates(int i4) {
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6 = this.f2264h;
        if (!z6) {
            return z6;
        }
        boolean z7 = false;
        boolean z8 = (i4 & 1) != 0;
        boolean z9 = (i4 & 2) != 0;
        int i5 = Build.VERSION.SDK_INT;
        if (i5 >= 33) {
            z3 = (i4 & 16) != 0;
            z4 = (i4 & 8) != 0;
            boolean z10 = (i4 & 4) != 0;
            if (i5 >= 34 && (i4 & 32) != 0) {
                z7 = true;
            }
            if (z3 || z4 || z10 || z7) {
                z5 = z7;
                z7 = z10;
            } else if (i5 >= 34) {
                z5 = true;
                z7 = true;
                z3 = true;
                z4 = true;
            } else {
                z3 = true;
                z4 = true;
                z5 = z7;
                z7 = true;
            }
        } else {
            z3 = true;
            z4 = true;
            z5 = false;
        }
        C0152e c0152e = ((z) this.f2257a.f30e).f2292l;
        synchronized (c0152e.f2220c) {
            try {
                c0152e.f2223f = z3;
                c0152e.f2224g = z4;
                c0152e.f2225h = z7;
                c0152e.f2226i = z5;
                if (z8) {
                    c0152e.f2222e = true;
                    if (c0152e.f2227j != null) {
                        c0152e.a();
                    }
                }
                c0152e.f2221d = z9;
            } catch (Throwable th) {
                throw th;
            }
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.Object, q2.f] */
    @Override // android.view.inputmethod.InputConnection
    public final boolean sendKeyEvent(KeyEvent keyEvent) {
        boolean z3 = this.f2264h;
        if (!z3) {
            return z3;
        }
        ((BaseInputConnection) ((z) this.f2257a.f30e).f2290j.getValue()).sendKeyEvent(keyEvent);
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setComposingRegion(int i4, int i5) {
        boolean z3 = this.f2264h;
        if (z3) {
            a(new t(i4, i5));
        }
        return z3;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setComposingText(CharSequence charSequence, int i4) {
        boolean z3 = this.f2264h;
        if (z3) {
            a(new u(String.valueOf(charSequence), i4));
        }
        return z3;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setSelection(int i4, int i5) {
        boolean z3 = this.f2264h;
        if (!z3) {
            return z3;
        }
        a(new v(i4, i5));
        return true;
    }
}
