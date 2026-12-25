package Y1;

import A.G;
import androidx.media3.common.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final G f5317b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f5316a = c.f5306d;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f5318c = Log.LOG_LEVEL_OFF;

    public i(G g4) {
        this.f5317b = g4;
    }

    public final List a(CharSequence charSequence) {
        charSequence.getClass();
        G g4 = this.f5317b;
        g4.getClass();
        h hVar = new h(g4, this, charSequence);
        ArrayList arrayList = new ArrayList();
        while (hVar.hasNext()) {
            arrayList.add((String) hVar.next());
        }
        return Collections.unmodifiableList(arrayList);
    }
}
