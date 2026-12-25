package p013d1;

import android.view.DisplayCutout;
import android.view.WindowInsets;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class H extends G {
    public H(N n4, WindowInsets windowInsets) {
        super(n4, windowInsets);
    }

    @Override // p013d1.K
    public N a() {
        return N.b(null, this.f7503c.consumeDisplayCutout());
    }

    @Override // p013d1.K
    public C0550c e() {
        DisplayCutout displayCutout = this.f7503c.getDisplayCutout();
        if (displayCutout == null) {
            return null;
        }
        return new C0550c(displayCutout);
    }

    @Override // p013d1.F, p013d1.K
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof H)) {
            return false;
        }
        H h4 = (H) obj;
        return Objects.equals(this.f7503c, h4.f7503c) && Objects.equals(this.f7507g, h4.f7507g);
    }

    @Override // p013d1.K
    public int hashCode() {
        return this.f7503c.hashCode();
    }
}
