package p009c0;

import android.graphics.BlendModeColorFilter;

/* JADX INFO: renamed from: c0.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0511m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0511m f7281a = new C0511m();

    public final BlendModeColorFilter a(long j4, int i4) {
        AbstractC0499a.j();
        return AbstractC0499a.e(AbstractC0514p.F(j4), AbstractC0514p.A(i4));
    }

    public final C0510l b(BlendModeColorFilter blendModeColorFilter) {
        int i4;
        long jC = AbstractC0514p.c(blendModeColorFilter.getColor());
        switch (AbstractC0500b.f7261a[blendModeColorFilter.getMode().ordinal()]) {
            case 1:
                i4 = 0;
                break;
            case 2:
                i4 = 1;
                break;
            case 3:
                i4 = 2;
                break;
            case 4:
            default:
                i4 = 3;
                break;
            case 5:
                i4 = 4;
                break;
            case 6:
                i4 = 5;
                break;
            case 7:
                i4 = 6;
                break;
            case 8:
                i4 = 7;
                break;
            case 9:
                i4 = 8;
                break;
            case 10:
                i4 = 9;
                break;
            case 11:
                i4 = 10;
                break;
            case 12:
                i4 = 11;
                break;
            case 13:
                i4 = 12;
                break;
            case 14:
                i4 = 13;
                break;
            case 15:
                i4 = 14;
                break;
            case 16:
                i4 = 15;
                break;
            case 17:
                i4 = 16;
                break;
            case 18:
                i4 = 17;
                break;
            case 19:
                i4 = 18;
                break;
            case 20:
                i4 = 19;
                break;
            case 21:
                i4 = 20;
                break;
            case 22:
                i4 = 21;
                break;
            case 23:
                i4 = 22;
                break;
            case 24:
                i4 = 23;
                break;
            case 25:
                i4 = 24;
                break;
            case 26:
                i4 = 25;
                break;
            case 27:
                i4 = 26;
                break;
            case 28:
                i4 = 27;
                break;
            case 29:
                i4 = 28;
                break;
        }
        return new C0510l(jC, i4, blendModeColorFilter);
    }
}
