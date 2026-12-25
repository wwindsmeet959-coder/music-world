package d;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import p008c.k;
import p013d1.S;
import p064q2.y;

/* JADX INFO: loaded from: classes.dex */
public final class i extends p018f.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f7407a;

    public i(a aVar) {
        this.f7407a = aVar;
    }

    public final void o(Object obj) throws Exception {
        y yVar;
        p018f.e eVar = this.f7407a.f7388a;
        if (eVar != null) {
            k kVar = eVar.f7774a;
            LinkedHashMap linkedHashMap = kVar.f7138b;
            String str = eVar.f7775b;
            Object obj2 = linkedHashMap.get(str);
            S s3 = eVar.f7776c;
            if (obj2 == null) {
                throw new IllegalStateException(("Attempting to launch an unregistered ActivityResultLauncher with contract " + s3 + " and input " + obj + ". You must ensure the ActivityResultLauncher is registered before calling launch().").toString());
            }
            int iIntValue = ((Number) obj2).intValue();
            ArrayList arrayList = kVar.f7140d;
            arrayList.add(str);
            try {
                kVar.b(iIntValue, s3, obj);
                yVar = y.f10150a;
            } catch (Exception e4) {
                arrayList.remove(str);
                throw e4;
            }
        } else {
            yVar = null;
        }
        if (yVar == null) {
            throw new IllegalStateException("Launcher has not been initialized");
        }
    }
}
