package W;

import android.view.autofill.AutofillManager;
import p081v0.C0897t;

/* JADX INFO: loaded from: classes.dex */
public final class a implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0897t f5140a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f f5141b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AutofillManager f5142c;

    public a(C0897t c0897t, f fVar) {
        this.f5140a = c0897t;
        this.f5141b = fVar;
        AutofillManager autofillManager = (AutofillManager) c0897t.getContext().getSystemService(AutofillManager.class);
        if (autofillManager == null) {
            throw new IllegalStateException("Autofill service could not be located.");
        }
        this.f5142c = autofillManager;
        c0897t.setImportantForAutofill(1);
    }
}
