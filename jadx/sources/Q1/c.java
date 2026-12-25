package Q1;

import E2.l;
import android.content.Context;
import android.util.DisplayMetrics;

/* JADX INFO: loaded from: classes.dex */
public final class c implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f2898a;

    public c(Context context) {
        this.f2898a = context;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof c) {
            if (l.a(this.f2898a, ((c) obj).f2898a)) {
                return true;
            }
        }
        return false;
    }

    @Override // Q1.h
    public final Object f(F1.i iVar) {
        DisplayMetrics displayMetrics = this.f2898a.getResources().getDisplayMetrics();
        a aVar = new a(Math.max(displayMetrics.widthPixels, displayMetrics.heightPixels));
        return new g(aVar, aVar);
    }

    public final int hashCode() {
        return this.f2898a.hashCode();
    }
}
