package L0;

import D0.AbstractC0053l;
import android.text.style.ClickableSpan;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class g extends ClickableSpan {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC0053l f2516a;

    public g(AbstractC0053l abstractC0053l) {
        this.f2516a = abstractC0053l;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        this.f2516a.getClass();
    }
}
