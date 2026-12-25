package b3;

import E2.l;
import java.util.ArrayList;
import java.util.HashSet;
import kotlinx.serialization.descriptors.SerialDescriptor;
import p067r2.t;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f7082a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f7083b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashSet f7084c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f7085d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f7086e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f7087f;

    public a(String str) {
        l.e("serialName", str);
        this.f7082a = str;
        this.f7083b = new ArrayList();
        this.f7084c = new HashSet();
        this.f7085d = new ArrayList();
        this.f7086e = new ArrayList();
        this.f7087f = new ArrayList();
    }

    public static void a(a aVar, String str, SerialDescriptor serialDescriptor) {
        t tVar = t.f10570d;
        aVar.getClass();
        l.e("descriptor", serialDescriptor);
        if (aVar.f7084c.add(str)) {
            aVar.f7083b.add(str);
            aVar.f7085d.add(serialDescriptor);
            aVar.f7086e.add(tVar);
            aVar.f7087f.add(false);
            return;
        }
        throw new IllegalArgumentException(("Element with name '" + str + "' is already registered in " + aVar.f7082a).toString());
    }
}
