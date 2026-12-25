package androidx.profileinstaller;

import B1.b;
import V1.RunnableC0235f2;
import android.content.Context;
import java.util.Collections;
import java.util.List;
import p078u1.c;
import p078u1.g;

/* JADX INFO: loaded from: classes.dex */
public class ProfileInstallerInitializer implements b {
    @Override // B1.b
    public final List a() {
        return Collections.emptyList();
    }

    @Override // B1.b
    public final Object b(Context context) {
        g.a(new RunnableC0235f2(this, context.getApplicationContext(), 10));
        return new c(2);
    }
}
