package G;

import J.Y0;
import androidx.media3.container.NalUnitUtil;
import androidx.media3.extractor.AacUtil;
import androidx.media3.extractor.flac.FlacConstants;
import androidx.media3.extractor.ts.TsExtractor;
import p009c0.C0518u;
import p053o.AbstractC0649j;

/* JADX INFO: renamed from: G.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0072h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Y0 f1214a = new Y0(C0071g.f1203f);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Y0 f1215b = new Y0(C0071g.f1204g);

    public static final long a(C0070f c0070f, int i4) {
        switch (AbstractC0649j.b(i4)) {
            case 0:
                return c0070f.f1190n;
            case 1:
                return c0070f.f1199w;
            case 2:
                return c0070f.f1201y;
            case 3:
                return c0070f.f1198v;
            case 4:
                return c0070f.f1181e;
            case 5:
                return c0070f.f1197u;
            case 6:
                return c0070f.f1191o;
            case 7:
                return c0070f.f1200x;
            case 8:
                return c0070f.f1202z;
            case 9:
                return c0070f.f1178b;
            case 10:
                return c0070f.f1180d;
            case 11:
            case 12:
            case 15:
            case 16:
            case 21:
            case 22:
            case 27:
            case 28:
            case 32:
            case 33:
            default:
                return C0518u.f7299h;
            case 13:
                return c0070f.f1183g;
            case 14:
                return c0070f.f1185i;
            case 17:
                return c0070f.f1193q;
            case 18:
                return c0070f.f1195s;
            case 19:
                return c0070f.f1187k;
            case 20:
                return c0070f.f1189m;
            case 23:
                return c0070f.f1168A;
            case 24:
                return c0070f.f1169B;
            case 25:
                return c0070f.f1177a;
            case 26:
                return c0070f.f1179c;
            case 29:
                return c0070f.f1170C;
            case 30:
                return c0070f.f1182f;
            case 31:
                return c0070f.f1184h;
            case 34:
                return c0070f.f1192p;
            case 35:
                return c0070f.D;
            case TsExtractor.TS_STREAM_TYPE_H265 /* 36 */:
                return c0070f.f1171F;
            case 37:
                return c0070f.f1172G;
            case FlacConstants.STREAM_INFO_BLOCK_SIZE /* 38 */:
                return c0070f.f1173H;
            case NalUnitUtil.H265_NAL_UNIT_TYPE_PREFIX_SEI /* 39 */:
                return c0070f.f1174I;
            case 40:
                return c0070f.f1175J;
            case 41:
                return c0070f.E;
            case AacUtil.AUDIO_OBJECT_TYPE_AAC_XHE /* 42 */:
                return c0070f.f1196t;
            case 43:
                return c0070f.f1194r;
            case 44:
                return c0070f.f1186j;
            case TsExtractor.TS_STREAM_TYPE_MHAS /* 45 */:
                return c0070f.f1188l;
        }
    }

    public static C0070f b(long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, int i4) {
        long j13 = (i4 & 1) != 0 ? I.b.f1542t : j4;
        return new C0070f(j13, (i4 & 2) != 0 ? I.b.f1532j : j5, I.b.f1543u, I.b.f1533k, I.b.f1527e, I.b.f1545w, I.b.f1534l, I.b.f1546x, I.b.f1535m, I.b.f1521H, I.b.f1538p, I.b.f1522I, I.b.f1539q, (i4 & 8192) != 0 ? I.b.f1523a : j6, (i4 & 16384) != 0 ? I.b.f1529g : j7, (32768 & i4) != 0 ? I.b.f1547y : j8, (65536 & i4) != 0 ? I.b.f1536n : j9, (131072 & i4) != 0 ? I.b.f1520G : j10, (262144 & i4) != 0 ? I.b.f1537o : j11, j13, I.b.f1528f, I.b.f1526d, I.b.f1524b, I.b.f1530h, I.b.f1525c, I.b.f1531i, (i4 & androidx.media3.common.C.BUFFER_FLAG_NOT_DEPENDED_ON) != 0 ? I.b.f1540r : j12, I.b.f1541s, I.b.f1544v, I.b.f1548z, I.b.f1519F, I.b.f1516A, I.b.f1517B, I.b.f1518C, I.b.D, I.b.E);
    }
}
