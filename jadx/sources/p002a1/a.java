package p002a1;

import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f5600a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f5601b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public List f5602c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Objects.equals(this.f5600a, aVar.f5600a) && Objects.equals(this.f5601b, aVar.f5601b) && Objects.equals(this.f5602c, aVar.f5602c);
    }

    public final int hashCode() {
        return Objects.hash(this.f5600a, this.f5601b, this.f5602c);
    }
}
