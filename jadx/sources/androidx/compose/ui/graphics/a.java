package androidx.compose.ui.graphics;

import D2.c;
import V.q;
import p009c0.A;
import p009c0.AbstractC0514p;
import p009c0.P;
import p009c0.U;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static final q a(q qVar, c cVar) {
        return qVar.c(new BlockGraphicsLayerElement(cVar));
    }

    public static q b(q qVar, float f4, float f5, P p4, boolean z3, int i4) {
        float f6 = (i4 & 4) != 0 ? 1.0f : f4;
        float f7 = (i4 & 32) != 0 ? 0.0f : f5;
        long j4 = U.f7257b;
        P p5 = (i4 & 2048) != 0 ? AbstractC0514p.f7286a : p4;
        boolean z4 = (i4 & 4096) != 0 ? false : z3;
        long j5 = A.f7193a;
        return qVar.c(new GraphicsLayerElement(1.0f, 1.0f, f6, 0.0f, 0.0f, f7, 0.0f, 0.0f, 0.0f, 8.0f, j4, p5, z4, null, j5, j5, 0));
    }
}
