package androidx.compose.ui.layout;

import D2.c;
import D2.f;
import V.q;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static final q a(q qVar, f fVar) {
        return qVar.c(new LayoutElement(fVar));
    }

    public static final q b(q qVar, c cVar) {
        return qVar.c(new OnGloballyPositionedElement(cVar));
    }

    public static final q c(q qVar, c cVar) {
        return qVar.c(new OnSizeChangedModifier(cVar));
    }
}
