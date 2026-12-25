package androidx.compose.ui.draw;

import D2.c;
import V.d;
import V.q;
import p009c0.C0510l;
import p027h0.b;
import p069s0.InterfaceC0761j;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static final q a(q qVar, c cVar) {
        return qVar.c(new DrawBehindElement(cVar));
    }

    public static final q b(q qVar, c cVar) {
        return qVar.c(new DrawWithCacheElement(cVar));
    }

    public static final q c(q qVar, c cVar) {
        return qVar.c(new DrawWithContentElement(cVar));
    }

    public static q d(q qVar, b bVar, d dVar, InterfaceC0761j interfaceC0761j, float f4, C0510l c0510l, int i4) {
        if ((i4 & 4) != 0) {
            dVar = V.b.f3665h;
        }
        d dVar2 = dVar;
        if ((i4 & 16) != 0) {
            f4 = 1.0f;
        }
        return qVar.c(new PainterElement(bVar, true, dVar2, interfaceC0761j, f4, c0510l));
    }
}
