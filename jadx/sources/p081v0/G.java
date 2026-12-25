package p081v0;

import B0.h;
import B0.i;
import B0.q;
import B0.t;
import D2.a;
import E2.l;
import X.c;
import android.view.View;
import android.view.translation.ViewTranslationCallback;
import java.util.LinkedHashMap;
import p041l.s;

/* JADX INFO: loaded from: classes.dex */
public final class G implements ViewTranslationCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final G f11747a = new G();

    /* JADX WARN: Code duplicated, block: B:26:0x007b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:27:0x007d A[LOOP:0: B:5:0x001d->B:27:0x007d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:30:0x0080 A[EDGE_INSN: B:30:0x0080->B:28:0x0080 BREAK  A[LOOP:0: B:5:0x001d->B:27:0x007d], SYNTHETIC] */
    public final boolean onClearTranslation(View view) {
        a aVar;
        l.c("null cannot be cast to non-null type androidx.compose.ui.platform.AndroidComposeView", view);
        c contentCaptureManager$ui_release = ((C0897t) view).getContentCaptureManager$ui_release();
        contentCaptureManager$ui_release.f5223j = 1;
        s sVarD = contentCaptureManager$ui_release.d();
        Object[] objArr = sVarD.f8780c;
        long[] jArr = sVarD.f8778a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i4 = 0;
            while (true) {
                long j4 = jArr[i4];
                if ((((~j4) << 7) & j4 & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i4 != length) {
                        break;
                        break;
                    }
                    i4++;
                } else {
                    int i5 = 8 - ((~(i4 - length)) >>> 31);
                    for (int i6 = 0; i6 < i5; i6++) {
                        if ((255 & j4) < 128) {
                            i iVar = ((H0) objArr[(i4 << 3) + i6]).f11751a.f295d;
                            t tVar = q.f338v;
                            LinkedHashMap linkedHashMap = iVar.f284d;
                            Object obj = linkedHashMap.get(tVar);
                            if (obj == null) {
                                obj = null;
                            }
                            if (obj != null) {
                                Object obj2 = linkedHashMap.get(h.f269l);
                                B0.a aVar2 = (B0.a) (obj2 != null ? obj2 : null);
                                if (aVar2 != null && (aVar = (a) aVar2.f245b) != null) {
                                }
                            }
                        }
                        j4 >>= 8;
                    }
                    if (i5 != 8) {
                        break;
                    }
                    if (i4 != length) {
                        break;
                    }
                    i4++;
                }
            }
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0083 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x0085 A[LOOP:0: B:5:0x001d->B:28:0x0085, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:31:0x0088 A[EDGE_INSN: B:31:0x0088->B:29:0x0088 BREAK  A[LOOP:0: B:5:0x001d->B:28:0x0085], SYNTHETIC] */
    public final boolean onHideTranslation(View view) {
        D2.c cVar;
        l.c("null cannot be cast to non-null type androidx.compose.ui.platform.AndroidComposeView", view);
        c contentCaptureManager$ui_release = ((C0897t) view).getContentCaptureManager$ui_release();
        contentCaptureManager$ui_release.f5223j = 1;
        s sVarD = contentCaptureManager$ui_release.d();
        Object[] objArr = sVarD.f8780c;
        long[] jArr = sVarD.f8778a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i4 = 0;
            while (true) {
                long j4 = jArr[i4];
                if ((((~j4) << 7) & j4 & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i4 != length) {
                        break;
                        break;
                    }
                    i4++;
                } else {
                    int i5 = 8 - ((~(i4 - length)) >>> 31);
                    for (int i6 = 0; i6 < i5; i6++) {
                        if ((255 & j4) < 128) {
                            i iVar = ((H0) objArr[(i4 << 3) + i6]).f11751a.f295d;
                            t tVar = q.f338v;
                            LinkedHashMap linkedHashMap = iVar.f284d;
                            Object obj = linkedHashMap.get(tVar);
                            if (obj == null) {
                                obj = null;
                            }
                            if (l.a(obj, Boolean.TRUE)) {
                                Object obj2 = linkedHashMap.get(h.f268k);
                                B0.a aVar = (B0.a) (obj2 != null ? obj2 : null);
                                if (aVar != null && (cVar = (D2.c) aVar.f245b) != null) {
                                }
                            }
                        }
                        j4 >>= 8;
                    }
                    if (i5 != 8) {
                        break;
                    }
                    if (i4 != length) {
                        break;
                    }
                    i4++;
                }
            }
        }
        return true;
    }

    public final boolean onShowTranslation(View view) {
        D2.c cVar;
        l.c("null cannot be cast to non-null type androidx.compose.ui.platform.AndroidComposeView", view);
        c contentCaptureManager$ui_release = ((C0897t) view).getContentCaptureManager$ui_release();
        contentCaptureManager$ui_release.f5223j = 2;
        s sVarD = contentCaptureManager$ui_release.d();
        Object[] objArr = sVarD.f8780c;
        long[] jArr = sVarD.f8778a;
        int length = jArr.length - 2;
        if (length < 0) {
            return true;
        }
        int i4 = 0;
        while (true) {
            long j4 = jArr[i4];
            if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i5 = 8 - ((~(i4 - length)) >>> 31);
                for (int i6 = 0; i6 < i5; i6++) {
                    if ((255 & j4) < 128) {
                        i iVar = ((H0) objArr[(i4 << 3) + i6]).f11751a.f295d;
                        t tVar = q.f338v;
                        LinkedHashMap linkedHashMap = iVar.f284d;
                        Object obj = linkedHashMap.get(tVar);
                        if (obj == null) {
                            obj = null;
                        }
                        if (l.a(obj, Boolean.FALSE)) {
                            Object obj2 = linkedHashMap.get(h.f268k);
                            B0.a aVar = (B0.a) (obj2 != null ? obj2 : null);
                            if (aVar != null && (cVar = (D2.c) aVar.f245b) != null) {
                            }
                        }
                    }
                    j4 >>= 8;
                }
                if (i5 != 8) {
                    return true;
                }
            }
            if (i4 == length) {
                return true;
            }
            i4++;
        }
    }
}
