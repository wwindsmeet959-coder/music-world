package androidx.compose.ui.input.key;

import D2.c;
import V.q;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static final q a(c cVar) {
        return new KeyInputElement(cVar, null);
    }

    public static final q b(q qVar, c cVar) {
        return qVar.c(new KeyInputElement(null, cVar));
    }
}
