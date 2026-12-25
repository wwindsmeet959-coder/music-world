package p057p;

import P0.j;
import android.content.Context;
import android.os.Build;
import android.widget.EdgeEffect;

/* JADX INFO: loaded from: classes.dex */
public final class G {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f9763a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f9764b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f9765c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public EdgeEffect f9766d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public EdgeEffect f9767e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public EdgeEffect f9768f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public EdgeEffect f9769g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public EdgeEffect f9770h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public EdgeEffect f9771i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public EdgeEffect f9772j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public EdgeEffect f9773k;

    public G(Context context, int i4) {
        this.f9763a = context;
        this.f9764b = i4;
    }

    public static boolean f(EdgeEffect edgeEffect) {
        if (edgeEffect == null) {
            return false;
        }
        return !edgeEffect.isFinished();
    }

    public static boolean g(EdgeEffect edgeEffect) {
        if (edgeEffect == null) {
            return false;
        }
        return !((Build.VERSION.SDK_INT >= 31 ? C0689o.f9931a.b(edgeEffect) : 0.0f) == 0.0f);
    }

    public final EdgeEffect a() {
        int i4 = Build.VERSION.SDK_INT;
        Context context = this.f9763a;
        EdgeEffect edgeEffectA = i4 >= 31 ? C0689o.f9931a.a(context, null) : new Q(context);
        edgeEffectA.setColor(this.f9764b);
        if (!j.a(this.f9765c, 0L)) {
            long j4 = this.f9765c;
            edgeEffectA.setSize((int) (j4 >> 32), (int) (j4 & 4294967295L));
        }
        return edgeEffectA;
    }

    public final EdgeEffect b() {
        EdgeEffect edgeEffect = this.f9767e;
        if (edgeEffect != null) {
            return edgeEffect;
        }
        EdgeEffect edgeEffectA = a();
        this.f9767e = edgeEffectA;
        return edgeEffectA;
    }

    public final EdgeEffect c() {
        EdgeEffect edgeEffect = this.f9768f;
        if (edgeEffect != null) {
            return edgeEffect;
        }
        EdgeEffect edgeEffectA = a();
        this.f9768f = edgeEffectA;
        return edgeEffectA;
    }

    public final EdgeEffect d() {
        EdgeEffect edgeEffect = this.f9769g;
        if (edgeEffect != null) {
            return edgeEffect;
        }
        EdgeEffect edgeEffectA = a();
        this.f9769g = edgeEffectA;
        return edgeEffectA;
    }

    public final EdgeEffect e() {
        EdgeEffect edgeEffect = this.f9766d;
        if (edgeEffect != null) {
            return edgeEffect;
        }
        EdgeEffect edgeEffectA = a();
        this.f9766d = edgeEffectA;
        return edgeEffectA;
    }
}
