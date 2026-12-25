package androidx.compose.ui.focus;

import D2.c;
import V.q;
import p001a0.p;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static final q a(q qVar, p pVar) {
        return qVar.c(new FocusRequesterElement(pVar));
    }

    public static final q b(q qVar, c cVar) {
        return qVar.c(new FocusChangedElement(cVar));
    }
}
