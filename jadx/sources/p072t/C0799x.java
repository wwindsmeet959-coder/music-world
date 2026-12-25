package p072t;

import E1.b;
import V.q;
import androidx.compose.foundation.layout.LayoutWeightElement;

/* JADX INFO: renamed from: t.x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0799x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0799x f10938a = new C0799x();

    public static q a(q qVar) {
        if (1.0f > 0.0d) {
            return qVar.c(new LayoutWeightElement(b.z(1.0f, Float.MAX_VALUE), true));
        }
        throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero");
    }
}
