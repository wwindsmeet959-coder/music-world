package p002a1;

import android.util.Base64;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5605a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f5606b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f5607c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f5608d;

    public c(String str, String str2, String str3, List list) {
        str.getClass();
        this.f5605a = str;
        str2.getClass();
        this.f5606b = str2;
        this.f5607c = str3;
        list.getClass();
        this.f5608d = list;
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append("-");
        sb.append(str2);
        sb.append("-");
        sb.append(str3);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("FontRequest {mProviderAuthority: " + this.f5605a + ", mProviderPackage: " + this.f5606b + ", mQuery: " + this.f5607c + ", mCertificates:");
        int i4 = 0;
        while (true) {
            List list = this.f5608d;
            if (i4 >= list.size()) {
                sb.append("}mCertificatesArray: 0");
                return sb.toString();
            }
            sb.append(" [");
            List list2 = (List) list.get(i4);
            for (int i5 = 0; i5 < list2.size(); i5++) {
                sb.append(" \"");
                sb.append(Base64.encodeToString((byte[]) list2.get(i5), 0));
                sb.append("\"");
            }
            sb.append(" ]");
            i4++;
        }
    }
}
