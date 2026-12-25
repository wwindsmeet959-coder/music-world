package androidx.emoji2.text;

import B1.a;
import B1.b;
import I0.C0085b;
import android.content.Context;
import androidx.lifecycle.InterfaceC0425t;
import androidx.lifecycle.N;
import androidx.lifecycle.ProcessLifecycleInitializer;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import p047m1.h;
import p047m1.i;
import p047m1.o;

/* JADX INFO: loaded from: classes.dex */
public class EmojiCompatInitializer implements b {
    @Override // B1.b
    public final List a() {
        return Collections.singletonList(ProcessLifecycleInitializer.class);
    }

    @Override // B1.b
    public final Object b(Context context) {
        Object objB;
        o oVar = new o(new C0085b(context, 1));
        oVar.f8990b = 1;
        if (h.f8963k == null) {
            synchronized (h.f8962j) {
                try {
                    if (h.f8963k == null) {
                        h.f8963k = new h(oVar);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        a aVarC = a.c(context);
        aVarC.getClass();
        synchronized (a.f349e) {
            try {
                objB = aVarC.f350a.get(ProcessLifecycleInitializer.class);
                if (objB == null) {
                    objB = aVarC.b(ProcessLifecycleInitializer.class, new HashSet());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        N nA = ((InterfaceC0425t) objB).a();
        nA.a(new i(this, nA));
        return Boolean.TRUE;
    }
}
