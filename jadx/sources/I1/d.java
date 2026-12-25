package I1;

import java.io.IOException;
import java.util.ArrayList;
import u3.z;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f1791a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long[] f1792b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f1793c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f1794d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f1795e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f1796f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public c f1797g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f1798h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ h f1799i;

    public d(h hVar, String str) {
        this.f1799i = hVar;
        this.f1791a = str;
        hVar.getClass();
        this.f1792b = new long[2];
        hVar.getClass();
        this.f1793c = new ArrayList(2);
        hVar.getClass();
        this.f1794d = new ArrayList(2);
        StringBuilder sb = new StringBuilder(str);
        sb.append('.');
        int length = sb.length();
        hVar.getClass();
        for (int i4 = 0; i4 < 2; i4++) {
            sb.append(i4);
            this.f1793c.add(this.f1799i.f1806d.e(sb.toString()));
            sb.append(".tmp");
            this.f1794d.add(this.f1799i.f1806d.e(sb.toString()));
            sb.setLength(length);
        }
    }

    public final e a() {
        if (!this.f1795e || this.f1797g != null || this.f1796f) {
            return null;
        }
        ArrayList arrayList = this.f1793c;
        int size = arrayList.size();
        int i4 = 0;
        while (true) {
            h hVar = this.f1799i;
            if (i4 >= size) {
                this.f1798h++;
                return new e(hVar, this);
            }
            if (!hVar.f1821s.e((z) arrayList.get(i4))) {
                try {
                    hVar.A(this);
                } catch (IOException unused) {
                }
                return null;
            }
            i4++;
        }
    }
}
