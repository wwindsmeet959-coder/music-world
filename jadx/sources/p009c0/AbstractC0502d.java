package p009c0;

import E2.l;
import android.graphics.Canvas;

/* JADX INFO: renamed from: c0.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0502d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Canvas f7265a = new Canvas();

    public static final Canvas a(r rVar) {
        l.c("null cannot be cast to non-null type androidx.compose.ui.graphics.AndroidCanvas", rVar);
        return ((C0501c) rVar).f7262a;
    }
}
