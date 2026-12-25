package androidx.media;

import B.j;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class AudioAttributesImplBase implements AudioAttributesImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f6271a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f6272b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f6273c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f6274d = -1;

    public final boolean equals(Object obj) {
        int i4;
        if (!(obj instanceof AudioAttributesImplBase)) {
            return false;
        }
        AudioAttributesImplBase audioAttributesImplBase = (AudioAttributesImplBase) obj;
        if (this.f6272b == audioAttributesImplBase.f6272b) {
            int i5 = this.f6273c;
            int i6 = audioAttributesImplBase.f6273c;
            int i7 = audioAttributesImplBase.f6274d;
            if (i7 == -1) {
                int i8 = audioAttributesImplBase.f6271a;
                int i9 = AudioAttributesCompat.f6267b;
                if ((i6 & 1) != 1) {
                    if ((i6 & 4) != 4) {
                        switch (i8) {
                            case 2:
                                i4 = 0;
                                break;
                            case 3:
                                i4 = 8;
                                break;
                            case 4:
                                i4 = 4;
                                break;
                            case 5:
                            case 7:
                            case 8:
                            case 9:
                            case 10:
                                i4 = 5;
                                break;
                            case 6:
                                i4 = 2;
                                break;
                            case 11:
                                i4 = 10;
                                break;
                            case 12:
                            default:
                                i4 = 3;
                                break;
                            case 13:
                                i4 = 1;
                                break;
                        }
                    } else {
                        i4 = 6;
                    }
                } else {
                    i4 = 7;
                }
            } else {
                i4 = i7;
            }
            if (i4 == 6) {
                i6 |= 4;
            } else if (i4 == 7) {
                i6 |= 1;
            }
            if (i5 == (i6 & 273) && this.f6271a == audioAttributesImplBase.f6271a && this.f6274d == i7) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f6272b), Integer.valueOf(this.f6273c), Integer.valueOf(this.f6271a), Integer.valueOf(this.f6274d)});
    }

    public final String toString() {
        String strG;
        StringBuilder sb = new StringBuilder("AudioAttributesCompat:");
        if (this.f6274d != -1) {
            sb.append(" stream=");
            sb.append(this.f6274d);
            sb.append(" derived");
        }
        sb.append(" usage=");
        int i4 = this.f6271a;
        int i5 = AudioAttributesCompat.f6267b;
        switch (i4) {
            case 0:
                strG = "USAGE_UNKNOWN";
                break;
            case 1:
                strG = "USAGE_MEDIA";
                break;
            case 2:
                strG = "USAGE_VOICE_COMMUNICATION";
                break;
            case 3:
                strG = "USAGE_VOICE_COMMUNICATION_SIGNALLING";
                break;
            case 4:
                strG = "USAGE_ALARM";
                break;
            case 5:
                strG = "USAGE_NOTIFICATION";
                break;
            case 6:
                strG = "USAGE_NOTIFICATION_RINGTONE";
                break;
            case 7:
                strG = "USAGE_NOTIFICATION_COMMUNICATION_REQUEST";
                break;
            case 8:
                strG = "USAGE_NOTIFICATION_COMMUNICATION_INSTANT";
                break;
            case 9:
                strG = "USAGE_NOTIFICATION_COMMUNICATION_DELAYED";
                break;
            case 10:
                strG = "USAGE_NOTIFICATION_EVENT";
                break;
            case 11:
                strG = "USAGE_ASSISTANCE_ACCESSIBILITY";
                break;
            case 12:
                strG = "USAGE_ASSISTANCE_NAVIGATION_GUIDANCE";
                break;
            case 13:
                strG = "USAGE_ASSISTANCE_SONIFICATION";
                break;
            case 14:
                strG = "USAGE_GAME";
                break;
            case 15:
            default:
                strG = j.g(i4, "unknown usage ");
                break;
            case 16:
                strG = "USAGE_ASSISTANT";
                break;
        }
        sb.append(strG);
        sb.append(" content=");
        sb.append(this.f6272b);
        sb.append(" flags=0x");
        sb.append(Integer.toHexString(this.f6273c).toUpperCase());
        return sb.toString();
    }
}
