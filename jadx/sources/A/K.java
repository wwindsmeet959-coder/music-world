package A;

import C.X;
import J0.C0148a;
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
import android.view.inputmethod.ExtractedText;
import android.view.inputmethod.ExtractedTextRequest;
import android.view.inputmethod.HandwritingGesture;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputContentInfo;
import android.view.inputmethod.PreviewableHandwritingGesture;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.function.IntConsumer;
import p081v0.N0;
import p090y.C0914b0;

/* JADX INFO: loaded from: classes.dex */
public final class K implements InputConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final G f47a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f48b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C0914b0 f49c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final X f50d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final N0 f51e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f52f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public J0.w f53g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f54h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f55i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ArrayList f56j = new ArrayList();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f57k = true;

    public K(J0.w wVar, G g4, boolean z3, C0914b0 c0914b0, X x3, N0 n4) {
        this.f47a = g4;
        this.f48b = z3;
        this.f49c = c0914b0;
        this.f50d = x3;
        this.f51e = n4;
        this.f53g = wVar;
    }

    public final void a(J0.i iVar) {
        this.f52f++;
        try {
            this.f56j.add(iVar);
        } finally {
            b();
        }
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [D2.c, E2.m] */
    public final boolean b() {
        int i4 = this.f52f - 1;
        this.f52f = i4;
        if (i4 == 0) {
            ArrayList arrayList = this.f56j;
            if (!arrayList.isEmpty()) {
                ((H) this.f47a.f30e).f33c.invoke(p067r2.l.Z(arrayList));
                arrayList.clear();
            }
        }
        return this.f52f > 0;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean beginBatchEdit() {
        boolean z3 = this.f57k;
        if (!z3) {
            return z3;
        }
        this.f52f++;
        return true;
    }

    public final void c(int i4) {
        sendKeyEvent(new KeyEvent(0, i4));
        sendKeyEvent(new KeyEvent(1, i4));
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean clearMetaKeyStates(int i4) {
        boolean z3 = this.f57k;
        if (z3) {
            return false;
        }
        return z3;
    }

    @Override // android.view.inputmethod.InputConnection
    public final void closeConnection() {
        this.f56j.clear();
        this.f52f = 0;
        this.f57k = false;
        H h4 = (H) this.f47a.f30e;
        int size = h4.f40j.size();
        for (int i4 = 0; i4 < size; i4++) {
            ArrayList arrayList = h4.f40j;
            if (E2.l.a(((WeakReference) arrayList.get(i4)).get(), this)) {
                arrayList.remove(i4);
                return;
            }
        }
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitCompletion(CompletionInfo completionInfo) {
        boolean z3 = this.f57k;
        if (z3) {
            return false;
        }
        return z3;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitContent(InputContentInfo inputContentInfo, int i4, Bundle bundle) {
        boolean z3 = this.f57k;
        if (z3) {
            return false;
        }
        return z3;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitCorrection(CorrectionInfo correctionInfo) {
        boolean z3 = this.f57k;
        return z3 ? this.f48b : z3;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitText(CharSequence charSequence, int i4) {
        boolean z3 = this.f57k;
        if (z3) {
            a(new C0148a(String.valueOf(charSequence), i4));
        }
        return z3;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingText(int i4, int i5) {
        boolean z3 = this.f57k;
        if (!z3) {
            return z3;
        }
        a(new J0.g(i4, i5));
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingTextInCodePoints(int i4, int i5) {
        boolean z3 = this.f57k;
        if (!z3) {
            return z3;
        }
        a(new J0.h(i4, i5));
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean endBatchEdit() {
        return b();
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean finishComposingText() {
        boolean z3 = this.f57k;
        if (!z3) {
            return z3;
        }
        a(new J0.k());
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final int getCursorCapsMode(int i4) {
        J0.w wVar = this.f53g;
        return TextUtils.getCapsMode(wVar.f2271a.f655a, D0.I.e(wVar.f2272b), i4);
    }

    @Override // android.view.inputmethod.InputConnection
    public final ExtractedText getExtractedText(ExtractedTextRequest extractedTextRequest, int i4) {
        boolean z3 = (i4 & 1) != 0;
        this.f55i = z3;
        if (z3) {
            this.f54h = extractedTextRequest != null ? extractedTextRequest.token : 0;
        }
        return p000a.a.V(this.f53g);
    }

    @Override // android.view.inputmethod.InputConnection
    public final Handler getHandler() {
        return null;
    }

    @Override // android.view.inputmethod.InputConnection
    public final CharSequence getSelectedText(int i4) {
        if (D0.I.b(this.f53g.f2272b)) {
            return null;
        }
        return G2.a.B(this.f53g).f655a;
    }

    @Override // android.view.inputmethod.InputConnection
    public final CharSequence getTextAfterCursor(int i4, int i5) {
        return G2.a.C(this.f53g, i4).f655a;
    }

    @Override // android.view.inputmethod.InputConnection
    public final CharSequence getTextBeforeCursor(int i4, int i5) {
        return G2.a.D(this.f53g, i4).f655a;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // android.view.inputmethod.InputConnection
    public final boolean performContextMenuAction(int i4) {
        boolean z3 = this.f57k;
        if (z3) {
            z3 = false;
            switch (i4) {
                case R.id.selectAll:
                    a(new J0.v(0, this.f53g.f2271a.f655a.length()));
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
        boolean z3 = this.f57k;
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
            ((H) this.f47a.f30e).f34d.invoke(new J0.l(i5));
        }
        return z3;
    }

    @Override // android.view.inputmethod.InputConnection
    public final void performHandwritingGesture(HandwritingGesture handwritingGesture, Executor executor, IntConsumer intConsumer) {
        if (Build.VERSION.SDK_INT >= 34) {
            C0013j c0013j = C0013j.f92a;
            J j4 = new J(0, this);
            c0013j.a(this.f49c, this.f50d, handwritingGesture, this.f51e, executor, intConsumer, j4);
        }
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean performPrivateCommand(String str, Bundle bundle) {
        boolean z3 = this.f57k;
        if (z3) {
            return true;
        }
        return z3;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean previewHandwritingGesture(PreviewableHandwritingGesture previewableHandwritingGesture, CancellationSignal cancellationSignal) {
        if (Build.VERSION.SDK_INT >= 34) {
            return C0013j.f92a.b(this.f49c, this.f50d, previewableHandwritingGesture, cancellationSignal);
        }
        return false;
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
        boolean z6 = this.f57k;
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
        D d4 = ((H) this.f47a.f30e).f43m;
        synchronized (d4.f12c) {
            try {
                d4.f15f = z3;
                d4.f16g = z4;
                d4.f17h = z7;
                d4.f18i = z5;
                if (z8) {
                    d4.f14e = true;
                    if (d4.f19j != null) {
                        d4.a();
                    }
                }
                d4.f13d = z9;
            } catch (Throwable th) {
                throw th;
            }
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.Object, q2.f] */
    @Override // android.view.inputmethod.InputConnection
    public final boolean sendKeyEvent(KeyEvent keyEvent) {
        boolean z3 = this.f57k;
        if (!z3) {
            return z3;
        }
        ((BaseInputConnection) ((H) this.f47a.f30e).f41k.getValue()).sendKeyEvent(keyEvent);
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setComposingRegion(int i4, int i5) {
        boolean z3 = this.f57k;
        if (z3) {
            a(new J0.t(i4, i5));
        }
        return z3;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setComposingText(CharSequence charSequence, int i4) {
        boolean z3 = this.f57k;
        if (z3) {
            a(new J0.u(String.valueOf(charSequence), i4));
        }
        return z3;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setSelection(int i4, int i5) {
        boolean z3 = this.f57k;
        if (!z3) {
            return z3;
        }
        a(new J0.v(i4, i5));
        return true;
    }
}
