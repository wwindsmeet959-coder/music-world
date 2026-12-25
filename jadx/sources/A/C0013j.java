package A;

import C.X;
import android.os.CancellationSignal;
import android.view.inputmethod.HandwritingGesture;
import android.view.inputmethod.PreviewableHandwritingGesture;
import java.util.concurrent.Executor;
import java.util.function.IntConsumer;
import p081v0.N0;
import p090y.C0914b0;

/* JADX INFO: renamed from: A.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0013j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0013j f92a = new C0013j();

    public final void a(C0914b0 c0914b0, X x3, HandwritingGesture handwritingGesture, N0 n4, Executor executor, IntConsumer intConsumer, D2.c cVar) {
        int iJ = c0914b0 != null ? x.f107a.j(c0914b0, handwritingGesture, x3, n4, cVar) : 3;
        if (intConsumer == null) {
            return;
        }
        if (executor != null) {
            executor.execute(new RunnableC0012i(intConsumer, iJ));
        } else {
            intConsumer.accept(iJ);
        }
    }

    public final boolean b(C0914b0 c0914b0, X x3, PreviewableHandwritingGesture previewableHandwritingGesture, CancellationSignal cancellationSignal) {
        if (c0914b0 != null) {
            return x.f107a.B(c0914b0, previewableHandwritingGesture, x3, cancellationSignal);
        }
        return false;
    }
}
