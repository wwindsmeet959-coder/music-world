package androidx.lifecycle;

import android.os.Bundle;
import com.ar.music.app.MainActivity;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class J implements p088x1.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6197a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f6198b;

    public /* synthetic */ J(int i4, Object obj) {
        this.f6197a = i4;
        this.f6198b = obj;
    }

    @Override // p088x1.d
    public final Bundle a() {
        switch (this.f6197a) {
            case 0:
                return K.a((K) this.f6198b);
            case 1:
                MainActivity mainActivity = (MainActivity) this.f6198b;
                Bundle bundle = new Bundle();
                p008c.k kVar = mainActivity.f7153k;
                kVar.getClass();
                LinkedHashMap linkedHashMap = kVar.f7138b;
                bundle.putIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS", new ArrayList<>(linkedHashMap.values()));
                bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS", new ArrayList<>(linkedHashMap.keySet()));
                bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS", new ArrayList<>(kVar.f7140d));
                bundle.putBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT", new Bundle(kVar.f7143g));
                return bundle;
            default:
                Map mapC = ((S.l) this.f6198b).c();
                Bundle bundle2 = new Bundle();
                for (Map.Entry entry : ((LinkedHashMap) mapC).entrySet()) {
                    String str = (String) entry.getKey();
                    List list = (List) entry.getValue();
                    bundle2.putParcelableArrayList(str, list instanceof ArrayList ? (ArrayList) list : new ArrayList<>(list));
                }
                return bundle2;
        }
    }
}
