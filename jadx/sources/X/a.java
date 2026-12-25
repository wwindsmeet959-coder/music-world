package X;

import B0.h;
import B0.n;
import B0.q;
import D0.C0048g;
import E2.l;
import V1.RunnableC0235f2;
import android.os.Build;
import android.os.Looper;
import android.util.LongSparseArray;
import android.view.translation.TranslationRequestValue;
import android.view.translation.TranslationResponseValue;
import android.view.translation.ViewTranslationRequest;
import android.view.translation.ViewTranslationResponse;
import java.util.List;
import java.util.function.Consumer;
import p046m0.d;
import p081v0.H0;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f5211a = new a();

    public static void a(c cVar, LongSparseArray longSparseArray) {
        TranslationResponseValue value;
        CharSequence text;
        H0 h4;
        n nVar;
        D2.c cVar2;
        int i4 = 0;
        while (i4 < longSparseArray.size()) {
            int i5 = i4 + 1;
            long jKeyAt = longSparseArray.keyAt(i4);
            ViewTranslationResponse viewTranslationResponseL = A0.a.l(longSparseArray.get(jKeyAt));
            if (viewTranslationResponseL != null && (value = viewTranslationResponseL.getValue("android:text")) != null && (text = value.getText()) != null && (h4 = (H0) cVar.d().f((int) jKeyAt)) != null && (nVar = h4.f11751a) != null) {
                Object obj = nVar.f295d.f284d.get(h.f267j);
                if (obj == null) {
                    obj = null;
                }
                B0.a aVar = (B0.a) obj;
                if (aVar != null && (cVar2 = (D2.c) aVar.f245b) != null) {
                }
            }
            i4 = i5;
        }
    }

    public final void b(c cVar, long[] jArr, int[] iArr, Consumer<ViewTranslationRequest> consumer) {
        n nVar;
        String strJ;
        for (long j4 : jArr) {
            H0 h4 = (H0) cVar.d().f((int) j4);
            if (h4 != null && (nVar = h4.f11751a) != null) {
                A0.a.n();
                ViewTranslationRequest.Builder builderJ = A0.a.j(cVar.f5217d.getAutofillId(), nVar.f298g);
                Object obj = nVar.f295d.f284d.get(q.f336t);
                if (obj == null) {
                    obj = null;
                }
                List list = (List) obj;
                if (list != null && (strJ = d.J(list, "\n", null, 62)) != null) {
                    builderJ.setValue("android:text", TranslationRequestValue.forText(new C0048g(strJ, null, 6)));
                    consumer.accept(builderJ.build());
                }
            }
        }
    }

    public final void c(c cVar, LongSparseArray<ViewTranslationResponse> longSparseArray) {
        if (Build.VERSION.SDK_INT < 31) {
            return;
        }
        if (l.a(Looper.getMainLooper().getThread(), Thread.currentThread())) {
            a(cVar, longSparseArray);
        } else {
            cVar.f5217d.post(new RunnableC0235f2(cVar, longSparseArray, 1));
        }
    }
}
