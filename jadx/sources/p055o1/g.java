package p055o1;

import B.j;
import android.content.res.AssetManager;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import android.system.OsConstants;
import android.util.Log;
import androidx.media3.exoplayer.DefaultLoadControl;
import androidx.media3.extractor.ts.TsExtractor;
import java.io.BufferedInputStream;
import java.io.EOFException;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.regex.Pattern;
import java.util.zip.CRC32;
import p013d1.r;
import p046m0.a;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static final byte[] f9544A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static final String[] f9545B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public static final int[] f9546C;
    public static final byte[] D;
    public static final d E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public static final d[][] f9547F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public static final d[] f9548G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public static final HashMap[] f9549H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public static final HashMap[] f9550I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public static final HashSet f9551J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public static final HashMap f9552K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public static final Charset f9553L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public static final byte[] f9554M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public static final byte[] f9555N;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final boolean f9556l = Log.isLoggable("ExifInterface", 3);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int[] f9557m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int[] f9558n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final byte[] f9559o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final byte[] f9560p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final byte[] f9561q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final byte[] f9562r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final byte[] f9563s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final byte[] f9564t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final byte[] f9565u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final byte[] f9566v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final byte[] f9567w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final byte[] f9568x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final byte[] f9569y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final byte[] f9570z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FileDescriptor f9571a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AssetManager.AssetInputStream f9572b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f9573c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashMap[] f9574d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HashSet f9575e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ByteOrder f9576f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f9577g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f9578h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f9579i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f9580j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f9581k;

    static {
        Arrays.asList(1, 6, 3, 8);
        Arrays.asList(2, 7, 4, 5);
        f9557m = new int[]{8, 8, 8};
        f9558n = new int[]{8};
        f9559o = new byte[]{-1, -40, -1};
        f9560p = new byte[]{102, 116, 121, 112};
        f9561q = new byte[]{109, 105, 102, 49};
        f9562r = new byte[]{104, 101, 105, 99};
        f9563s = new byte[]{79, 76, 89, 77, 80, 0};
        f9564t = new byte[]{79, 76, 89, 77, 80, 85, 83, 0, 73, 73};
        f9565u = new byte[]{-119, 80, 78, 71, 13, 10, 26, 10};
        f9566v = new byte[]{101, 88, 73, 102};
        f9567w = new byte[]{73, 72, 68, 82};
        f9568x = new byte[]{73, 69, 78, 68};
        f9569y = new byte[]{82, 73, 70, 70};
        f9570z = new byte[]{87, 69, 66, 80};
        f9544A = new byte[]{69, 88, 73, 70};
        "VP8X".getBytes(Charset.defaultCharset());
        "VP8L".getBytes(Charset.defaultCharset());
        "VP8 ".getBytes(Charset.defaultCharset());
        "ANIM".getBytes(Charset.defaultCharset());
        "ANMF".getBytes(Charset.defaultCharset());
        f9545B = new String[]{"", "BYTE", "STRING", "USHORT", "ULONG", "URATIONAL", "SBYTE", "UNDEFINED", "SSHORT", "SLONG", "SRATIONAL", "SINGLE", "DOUBLE", "IFD"};
        f9546C = new int[]{0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8, 1};
        D = new byte[]{65, 83, 67, 73, 73, 0, 0, 0};
        d[] dVarArr = {new d("NewSubfileType", 254, 4), new d("SubfileType", 255, 4), new d(256, 3, 4, "ImageWidth"), new d(TsExtractor.TS_STREAM_TYPE_AIT, 3, 4, "ImageLength"), new d("BitsPerSample", 258, 3), new d("Compression", 259, 3), new d("PhotometricInterpretation", 262, 3), new d("ImageDescription", 270, 2), new d("Make", 271, 2), new d("Model", 272, 2), new d(273, 3, 4, "StripOffsets"), new d("Orientation", 274, 3), new d("SamplesPerPixel", 277, 3), new d(278, 3, 4, "RowsPerStrip"), new d(279, 3, 4, "StripByteCounts"), new d("XResolution", 282, 5), new d("YResolution", 283, 5), new d("PlanarConfiguration", 284, 3), new d("ResolutionUnit", 296, 3), new d("TransferFunction", 301, 3), new d("Software", 305, 2), new d("DateTime", 306, 2), new d("Artist", 315, 2), new d("WhitePoint", 318, 5), new d("PrimaryChromaticities", 319, 5), new d("SubIFDPointer", 330, 4), new d("JPEGInterchangeFormat", 513, 4), new d("JPEGInterchangeFormatLength", 514, 4), new d("YCbCrCoefficients", 529, 5), new d("YCbCrSubSampling", 530, 3), new d("YCbCrPositioning", 531, 3), new d("ReferenceBlackWhite", 532, 5), new d("Copyright", 33432, 2), new d("ExifIFDPointer", 34665, 4), new d("GPSInfoIFDPointer", 34853, 4), new d("SensorTopBorder", 4, 4), new d("SensorLeftBorder", 5, 4), new d("SensorBottomBorder", 6, 4), new d("SensorRightBorder", 7, 4), new d("ISO", 23, 3), new d("JpgFromRaw", 46, 7), new d("Xmp", 700, 1)};
        d[] dVarArr2 = {new d("ExposureTime", 33434, 5), new d("FNumber", 33437, 5), new d("ExposureProgram", 34850, 3), new d("SpectralSensitivity", 34852, 2), new d("PhotographicSensitivity", 34855, 3), new d("OECF", 34856, 7), new d("SensitivityType", 34864, 3), new d("StandardOutputSensitivity", 34865, 4), new d("RecommendedExposureIndex", 34866, 4), new d("ISOSpeed", 34867, 4), new d("ISOSpeedLatitudeyyy", 34868, 4), new d("ISOSpeedLatitudezzz", 34869, 4), new d("ExifVersion", 36864, 2), new d("DateTimeOriginal", 36867, 2), new d("DateTimeDigitized", 36868, 2), new d("OffsetTime", 36880, 2), new d("OffsetTimeOriginal", 36881, 2), new d("OffsetTimeDigitized", 36882, 2), new d("ComponentsConfiguration", 37121, 7), new d("CompressedBitsPerPixel", 37122, 5), new d("ShutterSpeedValue", 37377, 10), new d("ApertureValue", 37378, 5), new d("BrightnessValue", 37379, 10), new d("ExposureBiasValue", 37380, 10), new d("MaxApertureValue", 37381, 5), new d("SubjectDistance", 37382, 5), new d("MeteringMode", 37383, 3), new d("LightSource", 37384, 3), new d("Flash", 37385, 3), new d("FocalLength", 37386, 5), new d("SubjectArea", 37396, 3), new d("MakerNote", 37500, 7), new d("UserComment", 37510, 7), new d("SubSecTime", 37520, 2), new d("SubSecTimeOriginal", 37521, 2), new d("SubSecTimeDigitized", 37522, 2), new d("FlashpixVersion", 40960, 7), new d("ColorSpace", 40961, 3), new d(40962, 3, 4, "PixelXDimension"), new d(40963, 3, 4, "PixelYDimension"), new d("RelatedSoundFile", 40964, 2), new d("InteroperabilityIFDPointer", 40965, 4), new d("FlashEnergy", 41483, 5), new d("SpatialFrequencyResponse", 41484, 7), new d("FocalPlaneXResolution", 41486, 5), new d("FocalPlaneYResolution", 41487, 5), new d("FocalPlaneResolutionUnit", 41488, 3), new d("SubjectLocation", 41492, 3), new d("ExposureIndex", 41493, 5), new d("SensingMethod", 41495, 3), new d("FileSource", 41728, 7), new d("SceneType", 41729, 7), new d("CFAPattern", 41730, 7), new d("CustomRendered", 41985, 3), new d("ExposureMode", 41986, 3), new d("WhiteBalance", 41987, 3), new d("DigitalZoomRatio", 41988, 5), new d("FocalLengthIn35mmFilm", 41989, 3), new d("SceneCaptureType", 41990, 3), new d("GainControl", 41991, 3), new d("Contrast", 41992, 3), new d("Saturation", 41993, 3), new d("Sharpness", 41994, 3), new d("DeviceSettingDescription", 41995, 7), new d("SubjectDistanceRange", 41996, 3), new d("ImageUniqueID", 42016, 2), new d("CameraOwnerName", 42032, 2), new d("BodySerialNumber", 42033, 2), new d("LensSpecification", 42034, 5), new d("LensMake", 42035, 2), new d("LensModel", 42036, 2), new d("Gamma", 42240, 5), new d("DNGVersion", 50706, 1), new d(50720, 3, 4, "DefaultCropSize")};
        d[] dVarArr3 = {new d("GPSVersionID", 0, 1), new d("GPSLatitudeRef", 1, 2), new d(2, 5, 10, "GPSLatitude"), new d("GPSLongitudeRef", 3, 2), new d(4, 5, 10, "GPSLongitude"), new d("GPSAltitudeRef", 5, 1), new d("GPSAltitude", 6, 5), new d("GPSTimeStamp", 7, 5), new d("GPSSatellites", 8, 2), new d("GPSStatus", 9, 2), new d("GPSMeasureMode", 10, 2), new d("GPSDOP", 11, 5), new d("GPSSpeedRef", 12, 2), new d("GPSSpeed", 13, 5), new d("GPSTrackRef", 14, 2), new d("GPSTrack", 15, 5), new d("GPSImgDirectionRef", 16, 2), new d("GPSImgDirection", 17, 5), new d("GPSMapDatum", 18, 2), new d("GPSDestLatitudeRef", 19, 2), new d("GPSDestLatitude", 20, 5), new d("GPSDestLongitudeRef", 21, 2), new d("GPSDestLongitude", 22, 5), new d("GPSDestBearingRef", 23, 2), new d("GPSDestBearing", 24, 5), new d("GPSDestDistanceRef", 25, 2), new d("GPSDestDistance", 26, 5), new d("GPSProcessingMethod", 27, 7), new d("GPSAreaInformation", 28, 7), new d("GPSDateStamp", 29, 2), new d("GPSDifferential", 30, 3), new d("GPSHPositioningError", 31, 5)};
        d[] dVarArr4 = {new d("InteroperabilityIndex", 1, 2)};
        d[] dVarArr5 = {new d("NewSubfileType", 254, 4), new d("SubfileType", 255, 4), new d(256, 3, 4, "ThumbnailImageWidth"), new d(TsExtractor.TS_STREAM_TYPE_AIT, 3, 4, "ThumbnailImageLength"), new d("BitsPerSample", 258, 3), new d("Compression", 259, 3), new d("PhotometricInterpretation", 262, 3), new d("ImageDescription", 270, 2), new d("Make", 271, 2), new d("Model", 272, 2), new d(273, 3, 4, "StripOffsets"), new d("ThumbnailOrientation", 274, 3), new d("SamplesPerPixel", 277, 3), new d(278, 3, 4, "RowsPerStrip"), new d(279, 3, 4, "StripByteCounts"), new d("XResolution", 282, 5), new d("YResolution", 283, 5), new d("PlanarConfiguration", 284, 3), new d("ResolutionUnit", 296, 3), new d("TransferFunction", 301, 3), new d("Software", 305, 2), new d("DateTime", 306, 2), new d("Artist", 315, 2), new d("WhitePoint", 318, 5), new d("PrimaryChromaticities", 319, 5), new d("SubIFDPointer", 330, 4), new d("JPEGInterchangeFormat", 513, 4), new d("JPEGInterchangeFormatLength", 514, 4), new d("YCbCrCoefficients", 529, 5), new d("YCbCrSubSampling", 530, 3), new d("YCbCrPositioning", 531, 3), new d("ReferenceBlackWhite", 532, 5), new d("Copyright", 33432, 2), new d("ExifIFDPointer", 34665, 4), new d("GPSInfoIFDPointer", 34853, 4), new d("DNGVersion", 50706, 1), new d(50720, 3, 4, "DefaultCropSize")};
        E = new d("StripOffsets", 273, 3);
        f9547F = new d[][]{dVarArr, dVarArr2, dVarArr3, dVarArr4, dVarArr5, dVarArr, new d[]{new d("ThumbnailImage", 256, 7), new d("CameraSettingsIFDPointer", 8224, 4), new d("ImageProcessingIFDPointer", 8256, 4)}, new d[]{new d("PreviewImageStart", TsExtractor.TS_STREAM_TYPE_AIT, 4), new d("PreviewImageLength", 258, 4)}, new d[]{new d("AspectFrame", 4371, 3)}, new d[]{new d("ColorSpace", 55, 3)}};
        f9548G = new d[]{new d("SubIFDPointer", 330, 4), new d("ExifIFDPointer", 34665, 4), new d("GPSInfoIFDPointer", 34853, 4), new d("InteroperabilityIFDPointer", 40965, 4), new d("CameraSettingsIFDPointer", 8224, 1), new d("ImageProcessingIFDPointer", 8256, 1)};
        f9549H = new HashMap[10];
        f9550I = new HashMap[10];
        f9551J = new HashSet(Arrays.asList("FNumber", "DigitalZoomRatio", "ExposureTime", "SubjectDistance", "GPSTimeStamp"));
        f9552K = new HashMap();
        Charset charsetForName = Charset.forName("US-ASCII");
        f9553L = charsetForName;
        f9554M = "Exif\u0000\u0000".getBytes(charsetForName);
        f9555N = "http://ns.adobe.com/xap/1.0/\u0000".getBytes(charsetForName);
        Locale locale = Locale.US;
        new SimpleDateFormat("yyyy:MM:dd HH:mm:ss", locale).setTimeZone(TimeZone.getTimeZone("UTC"));
        new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", locale).setTimeZone(TimeZone.getTimeZone("UTC"));
        int i4 = 0;
        while (true) {
            d[][] dVarArr6 = f9547F;
            if (i4 >= dVarArr6.length) {
                HashMap map = f9552K;
                d[] dVarArr7 = f9548G;
                map.put(Integer.valueOf(dVarArr7[0].f9538a), 5);
                map.put(Integer.valueOf(dVarArr7[1].f9538a), 1);
                map.put(Integer.valueOf(dVarArr7[2].f9538a), 2);
                map.put(Integer.valueOf(dVarArr7[3].f9538a), 3);
                map.put(Integer.valueOf(dVarArr7[4].f9538a), 7);
                map.put(Integer.valueOf(dVarArr7[5].f9538a), 8);
                Pattern.compile(".*[1-9].*");
                Pattern.compile("^(\\d{2}):(\\d{2}):(\\d{2})$");
                Pattern.compile("^(\\d{4}):(\\d{2}):(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                Pattern.compile("^(\\d{4})-(\\d{2})-(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                return;
            }
            f9549H[i4] = new HashMap();
            f9550I[i4] = new HashMap();
            for (d dVar : dVarArr6[i4]) {
                f9549H[i4].put(Integer.valueOf(dVar.f9538a), dVar);
                f9550I[i4].put(dVar.f9539b, dVar);
            }
            i4++;
        }
    }

    /* JADX WARN: Code duplicated, block: B:53:0x00d8 A[Catch: all -> 0x005e, TRY_ENTER, TRY_LEAVE, TryCatch #3 {all -> 0x005e, blocks: (B:14:0x004f, B:16:0x0052, B:23:0x0067, B:29:0x0084, B:31:0x008f, B:39:0x00a5, B:34:0x0096, B:37:0x009e, B:38:0x00a2, B:40:0x00af, B:42:0x00b8, B:44:0x00be, B:46:0x00c4, B:48:0x00ca, B:53:0x00d8), top: B:65:0x004f }] */
    /* JADX WARN: Code duplicated, block: B:68:? A[RETURN, SYNTHETIC] */
    public g(InputStream inputStream) throws IOException {
        d[][] dVarArr = f9547F;
        this.f9574d = new HashMap[dVarArr.length];
        this.f9575e = new HashSet(dVarArr.length);
        this.f9576f = ByteOrder.BIG_ENDIAN;
        boolean z3 = inputStream instanceof AssetManager.AssetInputStream;
        boolean z4 = f9556l;
        if (z3) {
            this.f9572b = (AssetManager.AssetInputStream) inputStream;
            this.f9571a = null;
        } else if (inputStream instanceof FileInputStream) {
            FileInputStream fileInputStream = (FileInputStream) inputStream;
            try {
                h.c(fileInputStream.getFD(), 0L, OsConstants.SEEK_CUR);
                this.f9572b = null;
                this.f9571a = fileInputStream.getFD();
            } catch (Exception unused) {
                if (z4) {
                    Log.d("ExifInterface", "The file descriptor for the given input is not seekable");
                }
                this.f9572b = null;
                this.f9571a = null;
            }
        } else {
            this.f9572b = null;
            this.f9571a = null;
        }
        for (int i4 = 0; i4 < dVarArr.length; i4++) {
            try {
                try {
                    this.f9574d[i4] = new HashMap();
                } catch (Throwable th) {
                    a();
                    if (z4) {
                        p();
                    }
                    throw th;
                }
            } catch (IOException e4) {
                e = e4;
                if (z4) {
                    Log.w("ExifInterface", "Invalid image: ExifInterface got an unsupported image format file(ExifInterface supports JPEG and some RAW image formats only) or a corrupted JPEG file to ExifInterface.", e);
                }
                a();
                if (!z4) {
                    return;
                }
            } catch (UnsupportedOperationException e5) {
                e = e5;
                if (z4) {
                    Log.w("ExifInterface", "Invalid image: ExifInterface got an unsupported image format file(ExifInterface supports JPEG and some RAW image formats only) or a corrupted JPEG file to ExifInterface.", e);
                }
                a();
                if (!z4) {
                    return;
                }
            }
        }
        BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream, DefaultLoadControl.DEFAULT_BUFFER_FOR_PLAYBACK_AFTER_REBUFFER_MS);
        int iF = f(bufferedInputStream);
        this.f9573c = iF;
        if (iF == 4 || iF == 9 || iF == 13 || iF == 14) {
            b bVar = new b(bufferedInputStream);
            int i5 = this.f9573c;
            if (i5 == 4) {
                e(bVar, 0, 0);
            } else if (i5 == 13) {
                h(bVar);
            } else if (i5 == 9) {
                i(bVar);
            } else if (i5 == 14) {
                l(bVar);
            }
        } else {
            f fVar = new f(bufferedInputStream);
            int i6 = this.f9573c;
            if (i6 == 12) {
                d(fVar);
            } else if (i6 == 7) {
                g(fVar);
            } else if (i6 == 10) {
                k(fVar);
            } else {
                j(fVar);
            }
            fVar.c(this.f9578h);
            u(fVar);
        }
        a();
        if (!z4) {
            return;
        }
        p();
    }

    public static ByteOrder q(b bVar) throws IOException {
        short s3 = bVar.readShort();
        boolean z3 = f9556l;
        if (s3 == 18761) {
            if (z3) {
                Log.d("ExifInterface", "readExifSegment: Byte Align II");
            }
            return ByteOrder.LITTLE_ENDIAN;
        }
        if (s3 == 19789) {
            if (z3) {
                Log.d("ExifInterface", "readExifSegment: Byte Align MM");
            }
            return ByteOrder.BIG_ENDIAN;
        }
        throw new IOException("Invalid byte order: " + Integer.toHexString(s3));
    }

    public final void a() {
        String strB = b("DateTimeOriginal");
        HashMap[] mapArr = this.f9574d;
        if (strB != null && b("DateTime") == null) {
            HashMap map = mapArr[0];
            byte[] bytes = strB.concat("\u0000").getBytes(f9553L);
            map.put("DateTime", new c(bytes, 2, bytes.length));
        }
        if (b("ImageWidth") == null) {
            mapArr[0].put("ImageWidth", c.a(0L, this.f9576f));
        }
        if (b("ImageLength") == null) {
            mapArr[0].put("ImageLength", c.a(0L, this.f9576f));
        }
        if (b("Orientation") == null) {
            mapArr[0].put("Orientation", c.a(0L, this.f9576f));
        }
        if (b("LightSource") == null) {
            mapArr[1].put("LightSource", c.a(0L, this.f9576f));
        }
    }

    public final String b(String str) {
        c cVarC = c(str);
        if (cVarC != null) {
            if (!f9551J.contains(str)) {
                return cVarC.f(this.f9576f);
            }
            if (str.equals("GPSTimeStamp")) {
                int i4 = cVarC.f9534a;
                if (i4 != 5 && i4 != 10) {
                    Log.w("ExifInterface", "GPS Timestamp format is not rational. format=" + i4);
                    return null;
                }
                e[] eVarArr = (e[]) cVarC.g(this.f9576f);
                if (eVarArr == null || eVarArr.length != 3) {
                    Log.w("ExifInterface", "Invalid GPS Timestamp array. array=" + Arrays.toString(eVarArr));
                    return null;
                }
                e eVar = eVarArr[0];
                Integer numValueOf = Integer.valueOf((int) (eVar.f9542a / eVar.f9543b));
                e eVar2 = eVarArr[1];
                Integer numValueOf2 = Integer.valueOf((int) (eVar2.f9542a / eVar2.f9543b));
                e eVar3 = eVarArr[2];
                return String.format("%02d:%02d:%02d", numValueOf, numValueOf2, Integer.valueOf((int) (eVar3.f9542a / eVar3.f9543b)));
            }
            try {
                return Double.toString(cVarC.d(this.f9576f));
            } catch (NumberFormatException unused) {
            }
        }
        return null;
    }

    public final c c(String str) {
        if ("ISOSpeedRatings".equals(str)) {
            if (f9556l) {
                Log.d("ExifInterface", "getExifAttribute: Replacing TAG_ISO_SPEED_RATINGS with TAG_PHOTOGRAPHIC_SENSITIVITY.");
            }
            str = "PhotographicSensitivity";
        }
        for (int i4 = 0; i4 < f9547F.length; i4++) {
            c cVar = (c) this.f9574d[i4].get(str);
            if (cVar != null) {
                return cVar;
            }
        }
        return null;
    }

    public final void d(f fVar) throws IOException {
        String strExtractMetadata;
        String strExtractMetadata2;
        String strExtractMetadata3;
        int i4;
        if (Build.VERSION.SDK_INT < 28) {
            throw new UnsupportedOperationException("Reading EXIF from HEIF files is supported from SDK 28 and above");
        }
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            try {
                i.a(mediaMetadataRetriever, new a(fVar));
                String strExtractMetadata4 = mediaMetadataRetriever.extractMetadata(33);
                String strExtractMetadata5 = mediaMetadataRetriever.extractMetadata(34);
                String strExtractMetadata6 = mediaMetadataRetriever.extractMetadata(26);
                String strExtractMetadata7 = mediaMetadataRetriever.extractMetadata(17);
                if ("yes".equals(strExtractMetadata6)) {
                    strExtractMetadata = mediaMetadataRetriever.extractMetadata(29);
                    strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(30);
                    strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(31);
                } else if ("yes".equals(strExtractMetadata7)) {
                    strExtractMetadata = mediaMetadataRetriever.extractMetadata(18);
                    strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(19);
                    strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(24);
                } else {
                    strExtractMetadata = null;
                    strExtractMetadata2 = null;
                    strExtractMetadata3 = null;
                }
                HashMap[] mapArr = this.f9574d;
                if (strExtractMetadata != null) {
                    mapArr[0].put("ImageWidth", c.c(Integer.parseInt(strExtractMetadata), this.f9576f));
                }
                if (strExtractMetadata2 != null) {
                    mapArr[0].put("ImageLength", c.c(Integer.parseInt(strExtractMetadata2), this.f9576f));
                }
                if (strExtractMetadata3 != null) {
                    int i5 = Integer.parseInt(strExtractMetadata3);
                    if (i5 == 90) {
                        i4 = 6;
                    } else if (i5 != 180) {
                        i4 = i5 != 270 ? 1 : 8;
                    } else {
                        i4 = 3;
                    }
                    mapArr[0].put("Orientation", c.c(i4, this.f9576f));
                }
                if (strExtractMetadata4 != null && strExtractMetadata5 != null) {
                    int i6 = Integer.parseInt(strExtractMetadata4);
                    int i7 = Integer.parseInt(strExtractMetadata5);
                    if (i7 <= 6) {
                        throw new IOException("Invalid exif length");
                    }
                    fVar.c(i6);
                    byte[] bArr = new byte[6];
                    fVar.readFully(bArr);
                    int i8 = i6 + 6;
                    int i9 = i7 - 6;
                    if (!Arrays.equals(bArr, f9554M)) {
                        throw new IOException("Invalid identifier");
                    }
                    byte[] bArr2 = new byte[i9];
                    fVar.readFully(bArr2);
                    this.f9578h = i8;
                    r(0, bArr2);
                }
                if (f9556l) {
                    Log.d("ExifInterface", "Heif meta: " + strExtractMetadata + "x" + strExtractMetadata2 + ", rotation " + strExtractMetadata3);
                }
                mediaMetadataRetriever.release();
            } catch (RuntimeException unused) {
                throw new UnsupportedOperationException("Failed to read EXIF from HEIF file. Given stream is either malformed or unsupported.");
            }
        } catch (Throwable th) {
            mediaMetadataRetriever.release();
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:67:0x0134  */
    /* JADX WARN: Code duplicated, block: B:70:0x013b A[LOOP:2: B:65:0x0131->B:70:0x013b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:73:0x014d  */
    /* JADX WARN: Code duplicated, block: B:98:0x013e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:99:0x017f A[SYNTHETIC] */
    /*  JADX ERROR: UnsupportedOperationException in pass: RegionMakerVisitor
        java.lang.UnsupportedOperationException
        	at java.base/java.util.Collections$UnmodifiableCollection.add(Collections.java:1092)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker$1.leaveRegion(SwitchRegionMaker.java:419)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:31)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaksForCase(SwitchRegionMaker.java:399)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaks(SwitchRegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.leaveRegion(PostProcessRegions.java:31)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.process(PostProcessRegions.java:21)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:31)
        */
    public final void e(p055o1.b r23, int r24, int r25) throws java.lang.Throwable {
        /*
            r22 = this;
            r0 = r22
            r1 = r23
            r2 = r25
            java.lang.String r3 = "ExifInterface"
            boolean r4 = p055o1.g.f9556l
            if (r4 == 0) goto L1d
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "getJpegAttributes starting with: "
            r5.<init>(r6)
            r5.append(r1)
            java.lang.String r5 = r5.toString()
            android.util.Log.d(r3, r5)
        L1d:
            java.nio.ByteOrder r5 = java.nio.ByteOrder.BIG_ENDIAN
            r1.f9531f = r5
            byte r5 = r23.readByte()
            java.lang.String r6 = "Invalid marker: "
            r7 = -1
            if (r5 != r7) goto L1ce
            byte r8 = r23.readByte()
            r9 = -40
            if (r8 != r9) goto L1b6
            r5 = 2
            r6 = r5
        L34:
            byte r8 = r23.readByte()
            if (r8 != r7) goto L19c
            byte r8 = r23.readByte()
            if (r4 == 0) goto L57
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r10 = "Found JPEG segment indicator: "
            r9.<init>(r10)
            r10 = r8 & 255(0xff, float:3.57E-43)
            java.lang.String r10 = java.lang.Integer.toHexString(r10)
            r9.append(r10)
            java.lang.String r9 = r9.toString()
            android.util.Log.d(r3, r9)
        L57:
            r9 = -39
            if (r8 == r9) goto L197
            r9 = -38
            if (r8 != r9) goto L61
            goto L197
        L61:
            int r9 = r23.readUnsignedShort()
            int r10 = r9 + (-2)
            r11 = 4
            int r6 = r6 + r11
            if (r4 == 0) goto L8f
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            java.lang.String r13 = "JPEG segment: "
            r12.<init>(r13)
            r13 = r8 & 255(0xff, float:3.57E-43)
            java.lang.String r13 = java.lang.Integer.toHexString(r13)
            r12.append(r13)
            java.lang.String r13 = " (length: "
            r12.append(r13)
            r12.append(r9)
            java.lang.String r13 = ")"
            r12.append(r13)
            java.lang.String r12 = r12.toString()
            android.util.Log.d(r3, r12)
        L8f:
            java.lang.String r12 = "Invalid length"
            if (r10 < 0) goto L191
            java.util.HashMap[] r13 = r0.f9574d
            r14 = 0
            r15 = -31
            if (r8 == r15) goto L10d
            r15 = -2
            r7 = 1
            if (r8 == r15) goto Le1
            switch(r8) {
                case -64: goto Lac;
                case -63: goto Lac;
                case -62: goto Lac;
                case -61: goto Lac;
                default: goto La1;
            }
        La1:
            switch(r8) {
                case -59: goto Lac;
                case -58: goto Lac;
                case -57: goto Lac;
                default: goto La4;
            }
        La4:
            switch(r8) {
                case -55: goto Lac;
                case -54: goto Lac;
                case -53: goto Lac;
                default: goto La7;
            }
        La7:
            switch(r8) {
                case -51: goto Lac;
                case -50: goto Lac;
                case -49: goto Lac;
                default: goto Laa;
            }
        Laa:
            goto L181
        Lac:
            r1.b(r7)
            r7 = r13[r2]
            if (r2 == r11) goto Lb6
            java.lang.String r8 = "ImageLength"
            goto Lb8
        Lb6:
            java.lang.String r8 = "ThumbnailImageLength"
        Lb8:
            int r10 = r23.readUnsignedShort()
            long r14 = (long) r10
            java.nio.ByteOrder r10 = r0.f9576f
            o1.c r10 = p055o1.c.a(r14, r10)
            r7.put(r8, r10)
            r7 = r13[r2]
            if (r2 == r11) goto Lcd
            java.lang.String r8 = "ImageWidth"
            goto Lcf
        Lcd:
            java.lang.String r8 = "ThumbnailImageWidth"
        Lcf:
            int r10 = r23.readUnsignedShort()
            long r10 = (long) r10
            java.nio.ByteOrder r13 = r0.f9576f
            o1.c r10 = p055o1.c.a(r10, r13)
            r7.put(r8, r10)
            int r10 = r9 + (-7)
            goto L181
        Le1:
            byte[] r8 = new byte[r10]
            r1.readFully(r8)
            java.lang.String r9 = "UserComment"
            java.lang.String r10 = r0.b(r9)
            if (r10 != 0) goto L10a
            r7 = r13[r7]
            java.lang.String r10 = new java.lang.String
            java.nio.charset.Charset r11 = p055o1.g.f9553L
            r10.<init>(r8, r11)
            java.lang.String r8 = "\u0000"
            java.lang.String r8 = r10.concat(r8)
            byte[] r8 = r8.getBytes(r11)
            o1.c r10 = new o1.c
            int r11 = r8.length
            r10.<init>(r8, r5, r11)
            r7.put(r9, r10)
        L10a:
            r10 = r14
            goto L181
        L10d:
            byte[] r7 = new byte[r10]
            r1.readFully(r7)
            int r8 = r6 + r10
            byte[] r9 = p055o1.g.f9554M
            if (r9 != 0) goto L119
            goto L127
        L119:
            int r11 = r9.length
            if (r10 >= r11) goto L11d
            goto L127
        L11d:
            r11 = r14
        L11e:
            int r15 = r9.length
            if (r11 >= r15) goto L169
            r15 = r7[r11]
            r5 = r9[r11]
            if (r15 == r5) goto L164
        L127:
            byte[] r5 = p055o1.g.f9555N
            if (r5 != 0) goto L12c
            goto L17f
        L12c:
            int r9 = r5.length
            if (r10 >= r9) goto L130
            goto L17f
        L130:
            r9 = r14
        L131:
            int r11 = r5.length
            if (r9 >= r11) goto L13e
            r11 = r7[r9]
            r15 = r5[r9]
            if (r11 == r15) goto L13b
            goto L17f
        L13b:
            int r9 = r9 + 1
            goto L131
        L13e:
            int r9 = r5.length
            int r6 = r6 + r9
            int r5 = r5.length
            byte[] r5 = java.util.Arrays.copyOfRange(r7, r5, r10)
            java.lang.String r7 = "Xmp"
            java.lang.String r9 = r0.b(r7)
            if (r9 != 0) goto L17f
            r9 = r13[r14]
            o1.c r10 = new o1.c
            int r11 = r5.length
            long r14 = (long) r6
            r20 = 1
            r16 = r10
            r17 = r14
            r19 = r5
            r21 = r11
            r16.<init>(r17, r19, r20, r21)
            r9.put(r7, r10)
            goto L17f
        L164:
            int r11 = r11 + 1
            r5 = 2
            r14 = 0
            goto L11e
        L169:
            int r5 = r9.length
            byte[] r5 = java.util.Arrays.copyOfRange(r7, r5, r10)
            int r6 = r24 + r6
            int r7 = r9.length
            int r6 = r6 + r7
            r0.f9578h = r6
            r0.r(r2, r5)
            o1.b r6 = new o1.b
            r6.<init>(r5)
            r0.u(r6)
        L17f:
            r6 = r8
            r10 = 0
        L181:
            if (r10 < 0) goto L18b
            r1.b(r10)
            int r6 = r6 + r10
            r5 = 2
            r7 = -1
            goto L34
        L18b:
            java.io.IOException r1 = new java.io.IOException
            r1.<init>(r12)
            throw r1
        L191:
            java.io.IOException r1 = new java.io.IOException
            r1.<init>(r12)
            throw r1
        L197:
            java.nio.ByteOrder r2 = r0.f9576f
            r1.f9531f = r2
            return
        L19c:
            java.io.IOException r1 = new java.io.IOException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Invalid marker:"
            r2.<init>(r3)
            r3 = r8 & 255(0xff, float:3.57E-43)
            java.lang.String r3 = java.lang.Integer.toHexString(r3)
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            throw r1
        L1b6:
            java.io.IOException r1 = new java.io.IOException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>(r6)
            r3 = r5 & 255(0xff, float:3.57E-43)
            java.lang.String r3 = java.lang.Integer.toHexString(r3)
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            throw r1
        L1ce:
            java.io.IOException r1 = new java.io.IOException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>(r6)
            r3 = r5 & 255(0xff, float:3.57E-43)
            java.lang.String r3 = java.lang.Integer.toHexString(r3)
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: p055o1.g.e(o1.b, int, int):void");
    }

    /* JADX WARN: Code duplicated, block: B:104:0x012b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:106:0x012e  */
    /* JADX WARN: Code duplicated, block: B:109:0x0134  */
    /* JADX WARN: Code duplicated, block: B:112:0x013c A[LOOP:2: B:107:0x012f->B:112:0x013c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:115:0x0142 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:117:0x0145  */
    /* JADX WARN: Code duplicated, block: B:120:0x014b  */
    /* JADX WARN: Code duplicated, block: B:123:0x0153 A[LOOP:3: B:118:0x0146->B:123:0x0153, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:127:0x015c  */
    /* JADX WARN: Code duplicated, block: B:130:0x0166 A[LOOP:4: B:125:0x0157->B:130:0x0166, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:133:0x016c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:135:0x016f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:159:0x00f7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:164:0x013f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:165:0x013a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:166:0x0156 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:167:0x0151 A[EDGE_INSN: B:167:0x0151->B:122:0x0151 BREAK  A[LOOP:3: B:118:0x0146->B:123:0x0153], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:168:0x0151 A[EDGE_INSN: B:168:0x0151->B:122:0x0151 BREAK  A[LOOP:3: B:118:0x0146->B:123:0x0153], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:169:0x0169 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:68:0x00da  */
    /* JADX WARN: Code duplicated, block: B:82:0x00f5 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:88:0x010c  */
    /* JADX WARN: Code duplicated, block: B:89:0x010e  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r8v0 */
    public final int f(BufferedInputStream bufferedInputStream) throws Throwable {
        ?? r6;
        b bVar;
        b bVar2;
        b bVar3;
        boolean z3;
        b bVar4;
        b bVar5;
        boolean z4;
        int i4;
        byte[] bArr;
        boolean z5;
        int i5;
        byte[] bArr2;
        int i6;
        byte[] bArr3;
        boolean z6;
        b bVar6;
        short s3;
        long j4;
        bufferedInputStream.mark(DefaultLoadControl.DEFAULT_BUFFER_FOR_PLAYBACK_AFTER_REBUFFER_MS);
        byte[] bArr4 = new byte[DefaultLoadControl.DEFAULT_BUFFER_FOR_PLAYBACK_AFTER_REBUFFER_MS];
        bufferedInputStream.read(bArr4);
        bufferedInputStream.reset();
        int i7 = 0;
        while (true) {
            byte[] bArr5 = f9559o;
            if (i7 >= bArr5.length) {
                return 4;
            }
            if (bArr4[i7] != bArr5[i7]) {
                byte[] bytes = "FUJIFILMCCD-RAW".getBytes(Charset.defaultCharset());
                for (int i8 = 0; i8 < bytes.length; i8++) {
                    byte b4 = bArr4[i8];
                    ?? r8 = bytes[i8];
                    try {
                        if (b4 != r8) {
                            try {
                                bVar = new b(bArr4);
                                try {
                                    long j5 = bVar.readInt();
                                    byte[] bArr6 = new byte[4];
                                    bVar.readFully(bArr6);
                                    if (Arrays.equals(bArr6, f9560p)) {
                                        if (j5 == 1) {
                                            j5 = bVar.readLong();
                                            j4 = 16;
                                            if (j5 < 16) {
                                            }
                                        } else {
                                            j4 = 8;
                                        }
                                        long j6 = DefaultLoadControl.DEFAULT_BUFFER_FOR_PLAYBACK_AFTER_REBUFFER_MS;
                                        if (j5 > j6) {
                                            j5 = j6;
                                        }
                                        long j7 = j5 - j4;
                                        if (j7 >= 8) {
                                            byte[] bArr7 = new byte[4];
                                            boolean z7 = false;
                                            boolean z8 = false;
                                            for (long j8 = 0; j8 < j7 / 4; j8++) {
                                                try {
                                                    bVar.readFully(bArr7);
                                                    if (j8 != 1) {
                                                        if (Arrays.equals(bArr7, f9561q)) {
                                                            z7 = true;
                                                        } else if (Arrays.equals(bArr7, f9562r)) {
                                                            z8 = true;
                                                        }
                                                        if (z7 && z8) {
                                                            bVar.close();
                                                            return 12;
                                                        }
                                                    }
                                                } catch (EOFException unused) {
                                                }
                                            }
                                        }
                                    }
                                } catch (Exception e4) {
                                    e = e4;
                                    if (f9556l) {
                                        Log.d("ExifInterface", "Exception parsing HEIF file type box.", e);
                                    }
                                    if (bVar != null) {
                                    }
                                    bVar3 = new b(bArr4);
                                    ByteOrder byteOrderQ = q(bVar3);
                                    this.f9576f = byteOrderQ;
                                    bVar3.f9531f = byteOrderQ;
                                    s3 = bVar3.readShort();
                                    if (s3 != 20306) {
                                        z3 = true;
                                    } else {
                                        z3 = true;
                                    }
                                    bVar3.close();
                                    if (z3) {
                                        return 7;
                                    }
                                    try {
                                        bVar6 = new b(bArr4);
                                        try {
                                            ByteOrder byteOrderQ2 = q(bVar6);
                                            this.f9576f = byteOrderQ2;
                                            bVar6.f9531f = byteOrderQ2;
                                            if (bVar6.readShort() == 85) {
                                                z4 = true;
                                            } else {
                                                z4 = false;
                                            }
                                            bVar6.close();
                                        } catch (Exception unused2) {
                                            bVar5 = bVar6;
                                            if (bVar5 != null) {
                                                bVar5.close();
                                            }
                                            z4 = false;
                                        } catch (Throwable th) {
                                            th = th;
                                            bVar4 = bVar6;
                                            if (bVar4 != null) {
                                                bVar4.close();
                                            }
                                            throw th;
                                        }
                                    } catch (Exception unused3) {
                                        bVar5 = null;
                                    } catch (Throwable th2) {
                                        th = th2;
                                        bVar4 = null;
                                    }
                                    if (z4) {
                                        return 10;
                                    }
                                    i4 = 0;
                                    while (true) {
                                        bArr = f9565u;
                                        if (i4 < bArr.length) {
                                            z5 = true;
                                            break;
                                        }
                                        if (bArr4[i4] != bArr[i4]) {
                                            z5 = false;
                                            break;
                                        }
                                        i4++;
                                    }
                                    if (z5) {
                                        return 13;
                                    }
                                    i5 = 0;
                                    while (true) {
                                        bArr2 = f9569y;
                                        if (i5 < bArr2.length) {
                                            i6 = 0;
                                            while (true) {
                                                bArr3 = f9570z;
                                                if (i6 < bArr3.length) {
                                                    z6 = true;
                                                } else {
                                                    if (bArr4[bArr2.length + i6 + 4] != bArr3[i6]) {
                                                        break;
                                                    }
                                                    i6++;
                                                }
                                                if (z6) {
                                                    return 14;
                                                }
                                                return 0;
                                            }
                                        }
                                        if (bArr4[i5] != bArr2[i5]) {
                                            break;
                                        }
                                        i5++;
                                    }
                                    z6 = false;
                                    if (z6) {
                                        return 14;
                                    }
                                    return 0;
                                }
                            } catch (Exception e5) {
                                e = e5;
                                bVar = null;
                            } catch (Throwable th3) {
                                th = th3;
                                r6 = 0;
                                if (r6 != 0) {
                                    r6.close();
                                }
                                throw th;
                            }
                            bVar.close();
                            try {
                                bVar3 = new b(bArr4);
                                try {
                                    ByteOrder byteOrderQ3 = q(bVar3);
                                    this.f9576f = byteOrderQ3;
                                    bVar3.f9531f = byteOrderQ3;
                                    s3 = bVar3.readShort();
                                    if (s3 != 20306 || s3 == 21330) {
                                        z3 = true;
                                    } else {
                                        z3 = false;
                                    }
                                    bVar3.close();
                                } catch (Exception unused4) {
                                    if (bVar3 != null) {
                                        bVar3.close();
                                    }
                                    z3 = false;
                                } catch (Throwable th4) {
                                    th = th4;
                                    bVar2 = bVar3;
                                    if (bVar2 != null) {
                                        bVar2.close();
                                    }
                                    throw th;
                                }
                            } catch (Exception unused5) {
                                bVar3 = null;
                            } catch (Throwable th5) {
                                th = th5;
                                bVar2 = null;
                            }
                            if (z3) {
                                return 7;
                            }
                            bVar6 = new b(bArr4);
                            ByteOrder byteOrderQ4 = q(bVar6);
                            this.f9576f = byteOrderQ4;
                            bVar6.f9531f = byteOrderQ4;
                            if (bVar6.readShort() == 85) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            bVar6.close();
                            if (z4) {
                                return 10;
                            }
                            i4 = 0;
                            while (true) {
                                bArr = f9565u;
                                if (i4 < bArr.length) {
                                    z5 = true;
                                    break;
                                }
                                if (bArr4[i4] != bArr[i4]) {
                                    z5 = false;
                                    break;
                                }
                                i4++;
                            }
                            if (z5) {
                                return 13;
                            }
                            i5 = 0;
                            while (true) {
                                bArr2 = f9569y;
                                if (i5 < bArr2.length) {
                                    i6 = 0;
                                    while (true) {
                                        bArr3 = f9570z;
                                        if (i6 < bArr3.length) {
                                            z6 = true;
                                        } else {
                                            if (bArr4[bArr2.length + i6 + 4] != bArr3[i6]) {
                                                break;
                                                break;
                                            }
                                            i6++;
                                        }
                                        if (z6) {
                                            return 14;
                                        }
                                        return 0;
                                    }
                                }
                                if (bArr4[i5] != bArr2[i5]) {
                                    break;
                                    break;
                                }
                                i5++;
                            }
                            z6 = false;
                            if (z6) {
                                return 14;
                            }
                            return 0;
                        }
                    } catch (Throwable th6) {
                        th = th6;
                        r6 = r8;
                    }
                }
                return 9;
            }
            i7++;
        }
    }

    public final void g(f fVar) throws Throwable {
        int i4;
        int i5;
        j(fVar);
        HashMap[] mapArr = this.f9574d;
        c cVar = (c) mapArr[1].get("MakerNote");
        if (cVar != null) {
            f fVar2 = new f(cVar.f9537d);
            fVar2.f9531f = this.f9576f;
            byte[] bArr = f9563s;
            byte[] bArr2 = new byte[bArr.length];
            fVar2.readFully(bArr2);
            fVar2.c(0L);
            byte[] bArr3 = f9564t;
            byte[] bArr4 = new byte[bArr3.length];
            fVar2.readFully(bArr4);
            if (Arrays.equals(bArr2, bArr)) {
                fVar2.c(8L);
            } else if (Arrays.equals(bArr4, bArr3)) {
                fVar2.c(12L);
            }
            s(fVar2, 6);
            c cVar2 = (c) mapArr[7].get("PreviewImageStart");
            c cVar3 = (c) mapArr[7].get("PreviewImageLength");
            if (cVar2 != null && cVar3 != null) {
                mapArr[5].put("JPEGInterchangeFormat", cVar2);
                mapArr[5].put("JPEGInterchangeFormatLength", cVar3);
            }
            c cVar4 = (c) mapArr[8].get("AspectFrame");
            if (cVar4 != null) {
                int[] iArr = (int[]) cVar4.g(this.f9576f);
                if (iArr == null || iArr.length != 4) {
                    Log.w("ExifInterface", "Invalid aspect frame values. frame=" + Arrays.toString(iArr));
                    return;
                }
                int i6 = iArr[2];
                int i7 = iArr[0];
                if (i6 <= i7 || (i4 = iArr[3]) <= (i5 = iArr[1])) {
                    return;
                }
                int i8 = (i6 - i7) + 1;
                int i9 = (i4 - i5) + 1;
                if (i8 < i9) {
                    int i10 = i8 + i9;
                    i9 = i10 - i9;
                    i8 = i10 - i9;
                }
                c cVarC = c.c(i8, this.f9576f);
                c cVarC2 = c.c(i9, this.f9576f);
                mapArr[0].put("ImageWidth", cVarC);
                mapArr[0].put("ImageLength", cVarC2);
            }
        }
    }

    public final void h(b bVar) throws Throwable {
        if (f9556l) {
            Log.d("ExifInterface", "getPngAttributes starting with: " + bVar);
        }
        bVar.f9531f = ByteOrder.BIG_ENDIAN;
        byte[] bArr = f9565u;
        bVar.b(bArr.length);
        int length = bArr.length;
        while (true) {
            try {
                int i4 = bVar.readInt();
                byte[] bArr2 = new byte[4];
                bVar.readFully(bArr2);
                int i5 = length + 8;
                if (i5 == 16 && !Arrays.equals(bArr2, f9567w)) {
                    throw new IOException("Encountered invalid PNG file--IHDR chunk should appearas the first chunk");
                }
                if (Arrays.equals(bArr2, f9568x)) {
                    return;
                }
                if (Arrays.equals(bArr2, f9566v)) {
                    byte[] bArr3 = new byte[i4];
                    bVar.readFully(bArr3);
                    int i6 = bVar.readInt();
                    CRC32 crc32 = new CRC32();
                    crc32.update(bArr2);
                    crc32.update(bArr3);
                    if (((int) crc32.getValue()) == i6) {
                        this.f9578h = i5;
                        r(0, bArr3);
                        x();
                        u(new b(bArr3));
                        return;
                    }
                    throw new IOException("Encountered invalid CRC value for PNG-EXIF chunk.\n recorded CRC value: " + i6 + ", calculated CRC value: " + crc32.getValue());
                }
                int i7 = i4 + 4;
                bVar.b(i7);
                length = i5 + i7;
            } catch (EOFException unused) {
                throw new IOException("Encountered corrupt PNG file.");
            }
        }
    }

    public final void i(b bVar) throws Throwable {
        boolean z3 = f9556l;
        if (z3) {
            Log.d("ExifInterface", "getRafAttributes starting with: " + bVar);
        }
        bVar.b(84);
        byte[] bArr = new byte[4];
        byte[] bArr2 = new byte[4];
        byte[] bArr3 = new byte[4];
        bVar.readFully(bArr);
        bVar.readFully(bArr2);
        bVar.readFully(bArr3);
        int i4 = ByteBuffer.wrap(bArr).getInt();
        int i5 = ByteBuffer.wrap(bArr2).getInt();
        int i6 = ByteBuffer.wrap(bArr3).getInt();
        byte[] bArr4 = new byte[i5];
        bVar.b(i4 - bVar.f9530e);
        bVar.readFully(bArr4);
        e(new b(bArr4), i4, 5);
        bVar.b(i6 - bVar.f9530e);
        bVar.f9531f = ByteOrder.BIG_ENDIAN;
        int i7 = bVar.readInt();
        if (z3) {
            Log.d("ExifInterface", "numberOfDirectoryEntry: " + i7);
        }
        for (int i8 = 0; i8 < i7; i8++) {
            int unsignedShort = bVar.readUnsignedShort();
            int unsignedShort2 = bVar.readUnsignedShort();
            if (unsignedShort == E.f9538a) {
                short s3 = bVar.readShort();
                short s4 = bVar.readShort();
                c cVarC = c.c(s3, this.f9576f);
                c cVarC2 = c.c(s4, this.f9576f);
                HashMap[] mapArr = this.f9574d;
                mapArr[0].put("ImageLength", cVarC);
                mapArr[0].put("ImageWidth", cVarC2);
                if (z3) {
                    Log.d("ExifInterface", "Updated to length: " + ((int) s3) + ", width: " + ((int) s4));
                    return;
                }
                return;
            }
            bVar.b(unsignedShort2);
        }
    }

    public final void j(f fVar) throws Throwable {
        o(fVar);
        s(fVar, 0);
        w(fVar, 0);
        w(fVar, 5);
        w(fVar, 4);
        x();
        if (this.f9573c == 8) {
            HashMap[] mapArr = this.f9574d;
            c cVar = (c) mapArr[1].get("MakerNote");
            if (cVar != null) {
                f fVar2 = new f(cVar.f9537d);
                fVar2.f9531f = this.f9576f;
                fVar2.b(6);
                s(fVar2, 9);
                c cVar2 = (c) mapArr[9].get("ColorSpace");
                if (cVar2 != null) {
                    mapArr[1].put("ColorSpace", cVar2);
                }
            }
        }
    }

    public final void k(f fVar) throws Throwable {
        if (f9556l) {
            Log.d("ExifInterface", "getRw2Attributes starting with: " + fVar);
        }
        j(fVar);
        HashMap[] mapArr = this.f9574d;
        c cVar = (c) mapArr[0].get("JpgFromRaw");
        if (cVar != null) {
            e(new b(cVar.f9537d), (int) cVar.f9536c, 5);
        }
        c cVar2 = (c) mapArr[0].get("ISO");
        c cVar3 = (c) mapArr[1].get("PhotographicSensitivity");
        if (cVar2 == null || cVar3 != null) {
            return;
        }
        mapArr[1].put("PhotographicSensitivity", cVar2);
    }

    public final void l(b bVar) throws Throwable {
        if (f9556l) {
            Log.d("ExifInterface", "getWebpAttributes starting with: " + bVar);
        }
        bVar.f9531f = ByteOrder.LITTLE_ENDIAN;
        bVar.b(f9569y.length);
        int i4 = bVar.readInt() + 8;
        byte[] bArr = f9570z;
        bVar.b(bArr.length);
        int length = bArr.length + 8;
        while (true) {
            try {
                byte[] bArr2 = new byte[4];
                bVar.readFully(bArr2);
                int i5 = bVar.readInt();
                int i6 = length + 8;
                if (Arrays.equals(f9544A, bArr2)) {
                    byte[] bArr3 = new byte[i5];
                    bVar.readFully(bArr3);
                    this.f9578h = i6;
                    r(0, bArr3);
                    u(new b(bArr3));
                    return;
                }
                if (i5 % 2 == 1) {
                    i5++;
                }
                length = i6 + i5;
                if (length == i4) {
                    return;
                }
                if (length > i4) {
                    throw new IOException("Encountered WebP file with invalid chunk size");
                }
                bVar.b(i5);
            } catch (EOFException unused) {
                throw new IOException("Encountered corrupt WebP file.");
            }
        }
    }

    public final void m(b bVar, HashMap map) throws Throwable {
        c cVar = (c) map.get("JPEGInterchangeFormat");
        c cVar2 = (c) map.get("JPEGInterchangeFormatLength");
        if (cVar == null || cVar2 == null) {
            return;
        }
        int iE = cVar.e(this.f9576f);
        int iE2 = cVar2.e(this.f9576f);
        if (this.f9573c == 7) {
            iE += this.f9579i;
        }
        if (iE > 0 && iE2 > 0 && this.f9572b == null && this.f9571a == null) {
            bVar.b(iE);
            bVar.readFully(new byte[iE2]);
        }
        if (f9556l) {
            Log.d("ExifInterface", "Setting thumbnail attributes with offset: " + iE + ", length: " + iE2);
        }
    }

    public final boolean n(HashMap map) {
        c cVar = (c) map.get("ImageLength");
        c cVar2 = (c) map.get("ImageWidth");
        if (cVar == null || cVar2 == null) {
            return false;
        }
        return cVar.e(this.f9576f) <= 512 && cVar2.e(this.f9576f) <= 512;
    }

    public final void o(f fVar) throws IOException {
        ByteOrder byteOrderQ = q(fVar);
        this.f9576f = byteOrderQ;
        fVar.f9531f = byteOrderQ;
        int unsignedShort = fVar.readUnsignedShort();
        int i4 = this.f9573c;
        if (i4 != 7 && i4 != 10 && unsignedShort != 42) {
            throw new IOException("Invalid start code: " + Integer.toHexString(unsignedShort));
        }
        int i5 = fVar.readInt();
        if (i5 < 8) {
            throw new IOException(j.g(i5, "Invalid first Ifd offset: "));
        }
        int i6 = i5 - 8;
        if (i6 > 0) {
            fVar.b(i6);
        }
    }

    public final void p() {
        int i4 = 0;
        while (true) {
            HashMap[] mapArr = this.f9574d;
            if (i4 >= mapArr.length) {
                return;
            }
            StringBuilder sbP = j.p("The size of tag group[", "]: ", i4);
            sbP.append(mapArr[i4].size());
            Log.d("ExifInterface", sbP.toString());
            for (Map.Entry entry : mapArr[i4].entrySet()) {
                c cVar = (c) entry.getValue();
                Log.d("ExifInterface", "tagName: " + ((String) entry.getKey()) + ", tagType: " + cVar.toString() + ", tagValue: '" + cVar.f(this.f9576f) + "'");
            }
            i4++;
        }
    }

    public final void r(int i4, byte[] bArr) throws IOException {
        f fVar = new f(bArr);
        o(fVar);
        s(fVar, i4);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0204  */
    /* JADX WARN: Code duplicated, block: B:107:0x0215  */
    /* JADX WARN: Code duplicated, block: B:108:0x021a  */
    /* JADX WARN: Code duplicated, block: B:109:0x0226  */
    /* JADX WARN: Code duplicated, block: B:111:0x022d  */
    /* JADX WARN: Code duplicated, block: B:114:0x024b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:118:0x0253  */
    /* JADX WARN: Code duplicated, block: B:126:0x0291  */
    /* JADX WARN: Code duplicated, block: B:128:0x0299  */
    /* JADX WARN: Code duplicated, block: B:131:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:133:0x02ee  */
    /* JADX WARN: Code duplicated, block: B:150:0x0330  */
    /* JADX WARN: Code duplicated, block: B:174:0x0333 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:0x012c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:67:0x012e  */
    /* JADX WARN: Code duplicated, block: B:70:0x0144  */
    /* JADX WARN: Code duplicated, block: B:71:0x014b  */
    /* JADX WARN: Code duplicated, block: B:73:0x0151  */
    /* JADX WARN: Code duplicated, block: B:75:0x0157  */
    /* JADX WARN: Code duplicated, block: B:76:0x016b  */
    /* JADX WARN: Code duplicated, block: B:79:0x0172  */
    /* JADX WARN: Code duplicated, block: B:81:0x017c  */
    /* JADX WARN: Code duplicated, block: B:82:0x017e  */
    /* JADX WARN: Code duplicated, block: B:83:0x0183  */
    /* JADX WARN: Code duplicated, block: B:89:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:92:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:94:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:96:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:98:0x0200  */
    /* JADX WARN: Instruction removed from duplicated block: B:128:0x0299, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:67:0x012e, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:75:0x0157, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:92:0x01dd, please report this as an issue */
    public final void s(f fVar, int i4) throws IOException {
        HashMap[] mapArr;
        long j4;
        boolean z3;
        int i5;
        Integer num;
        HashSet hashSet;
        long j5;
        String str;
        int i6;
        int unsignedShort;
        long j6;
        int i7;
        String strE;
        int i8;
        Integer numValueOf = Integer.valueOf(fVar.f9530e);
        HashSet hashSet2 = this.f9575e;
        hashSet2.add(numValueOf);
        short s3 = fVar.readShort();
        boolean z4 = f9556l;
        if (z4) {
            Log.d("ExifInterface", "numberOfDirectoryEntry: " + ((int) s3));
        }
        if (s3 <= 0) {
            return;
        }
        short s4 = 0;
        while (true) {
            mapArr = this.f9574d;
            if (s4 >= s3) {
                break;
            }
            int unsignedShort2 = fVar.readUnsignedShort();
            int unsignedShort3 = fVar.readUnsignedShort();
            int i9 = fVar.readInt();
            long j7 = ((long) fVar.f9530e) + 4;
            d dVar = (d) f9549H[i4].get(Integer.valueOf(unsignedShort2));
            if (z4) {
                Log.d("ExifInterface", String.format("ifdType: %d, tagNumber: %d, tagName: %s, dataFormat: %d, numberOfComponents: %d", Integer.valueOf(i4), Integer.valueOf(unsignedShort2), dVar != null ? dVar.f9539b : null, Integer.valueOf(unsignedShort3), Integer.valueOf(i9)));
            }
            if (dVar != null) {
                if (unsignedShort3 > 0) {
                    int[] iArr = f9546C;
                    if (unsignedShort3 < iArr.length) {
                        int i10 = dVar.f9540c;
                        if (i10 == 7 || unsignedShort3 == 7 || i10 == unsignedShort3 || (i5 = dVar.f9541d) == unsignedShort3 || (((i10 == 4 || i5 == 4) && unsignedShort3 == 3) || (((i10 == 9 || i5 == 9) && unsignedShort3 == 8) || ((i10 == 12 || i5 == 12) && unsignedShort3 == 11)))) {
                            if (unsignedShort3 == 7) {
                                unsignedShort3 = i10;
                            }
                            j4 = ((long) iArr[unsignedShort3]) * ((long) i9);
                            if (j4 < 0 || j4 > 2147483647L) {
                                if (z4) {
                                    Log.d("ExifInterface", "Skip the tag entry since the number of components is invalid: " + i9);
                                }
                                z3 = false;
                            } else {
                                z3 = true;
                            }
                        } else if (z4) {
                            Log.d("ExifInterface", "Skip the tag entry since data format (" + f9545B[unsignedShort3] + ") is unexpected for tag: " + dVar.f9539b);
                        }
                    } else if (z4) {
                        Log.d("ExifInterface", "Skip the tag entry since data format is invalid: " + unsignedShort3);
                    }
                } else if (z4) {
                    Log.d("ExifInterface", "Skip the tag entry since data format is invalid: " + unsignedShort3);
                }
                if (z3) {
                    if (j4 > 4) {
                        i8 = fVar.readInt();
                        if (z4) {
                            Log.d("ExifInterface", "seek to data offset: " + i8);
                        }
                        if (this.f9573c != 7) {
                            if ("MakerNote".equals(dVar.f9539b)) {
                                this.f9579i = i8;
                            } else if (i4 != 6 && "ThumbnailImage".equals(dVar.f9539b)) {
                                this.f9580j = i8;
                                this.f9581k = i9;
                                c cVarC = c.c(6, this.f9576f);
                                c cVarA = c.a(this.f9580j, this.f9576f);
                                c cVarA2 = c.a(this.f9581k, this.f9576f);
                                mapArr[4].put("Compression", cVarC);
                                mapArr[4].put("JPEGInterchangeFormat", cVarA);
                                mapArr[4].put("JPEGInterchangeFormatLength", cVarA2);
                            }
                        }
                        fVar.c(i8);
                    } else {
                        j7 = j7;
                        unsignedShort3 = unsignedShort3;
                        i9 = i9;
                    }
                    num = (Integer) f9552K.get(Integer.valueOf(unsignedShort2));
                    if (z4) {
                        Log.d("ExifInterface", "nextIfdType: " + num + " byteCount: " + j4);
                    }
                    if (num != null) {
                        i6 = unsignedShort3;
                        if (i6 != 3) {
                            if (i6 != 4) {
                                j6 = ((long) fVar.readInt()) & 4294967295L;
                            } else if (i6 == 8) {
                                unsignedShort = fVar.readShort();
                            } else if (i6 != 9 || i6 == 13) {
                                unsignedShort = fVar.readInt();
                            } else {
                                j6 = -1;
                            }
                            if (z4) {
                                Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(j6), dVar.f9539b));
                            }
                            i7 = fVar.f9533h;
                            if (j6 > 0 || (i7 != -1 && j6 >= i7)) {
                                hashSet = hashSet2;
                                if (z4) {
                                    strE = a.e("Skip jump into the IFD since its offset is invalid: ", j6);
                                    if (i7 != -1) {
                                        strE = strE + " (total length: " + i7 + ")";
                                    }
                                    Log.d("ExifInterface", strE);
                                }
                            } else {
                                hashSet = hashSet2;
                                if (!hashSet.contains(Integer.valueOf((int) j6))) {
                                    fVar.c(j6);
                                    s(fVar, num.intValue());
                                } else if (z4) {
                                    Log.d("ExifInterface", "Skip jump into the IFD since it has already been read: IfdType " + num + " (at " + j6 + ")");
                                }
                            }
                            fVar.c(j7);
                        } else {
                            unsignedShort = fVar.readUnsignedShort();
                        }
                        j6 = unsignedShort;
                        if (z4) {
                            Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(j6), dVar.f9539b));
                        }
                        i7 = fVar.f9533h;
                        if (j6 > 0) {
                            hashSet = hashSet2;
                            if (z4) {
                                strE = a.e("Skip jump into the IFD since its offset is invalid: ", j6);
                                if (i7 != -1) {
                                    strE = strE + " (total length: " + i7 + ")";
                                }
                                Log.d("ExifInterface", strE);
                            }
                        } else {
                            hashSet = hashSet2;
                            if (z4) {
                                strE = a.e("Skip jump into the IFD since its offset is invalid: ", j6);
                                if (i7 != -1) {
                                    strE = strE + " (total length: " + i7 + ")";
                                }
                                Log.d("ExifInterface", strE);
                            }
                        }
                        fVar.c(j7);
                    } else {
                        hashSet = hashSet2;
                        j5 = j7;
                        int i11 = fVar.f9530e + this.f9578h;
                        byte[] bArr = new byte[(int) j4];
                        fVar.readFully(bArr);
                        c cVar = new c(i11, bArr, unsignedShort3, i9);
                        mapArr[i4].put(dVar.f9539b, cVar);
                        str = dVar.f9539b;
                        if ("DNGVersion".equals(str)) {
                            this.f9573c = 3;
                        }
                        if (((!"Make".equals(str) || "Model".equals(str)) && cVar.f(this.f9576f).contains("PENTAX")) || ("Compression".equals(str) && cVar.e(this.f9576f) == 65535)) {
                            this.f9573c = 8;
                        }
                        if (fVar.f9530e != j5) {
                            fVar.c(j5);
                        }
                    }
                } else {
                    fVar.c(j7);
                    hashSet = hashSet2;
                }
                s4 = (short) (s4 + 1);
                hashSet2 = hashSet;
                s3 = s3;
            } else if (z4) {
                Log.d("ExifInterface", "Skip the tag entry since tag number is not defined: " + unsignedShort2);
            }
            j4 = 0;
            z3 = false;
            if (z3) {
                fVar.c(j7);
                hashSet = hashSet2;
            } else {
                if (j4 > 4) {
                    i8 = fVar.readInt();
                    if (z4) {
                        Log.d("ExifInterface", "seek to data offset: " + i8);
                    }
                    if (this.f9573c != 7) {
                        if ("MakerNote".equals(dVar.f9539b)) {
                            this.f9579i = i8;
                        } else if (i4 != 6) {
                        }
                    }
                    fVar.c(i8);
                } else {
                    j7 = j7;
                    unsignedShort3 = unsignedShort3;
                    i9 = i9;
                }
                num = (Integer) f9552K.get(Integer.valueOf(unsignedShort2));
                if (z4) {
                    Log.d("ExifInterface", "nextIfdType: " + num + " byteCount: " + j4);
                }
                if (num != null) {
                    i6 = unsignedShort3;
                    if (i6 != 3) {
                        if (i6 != 4) {
                            j6 = ((long) fVar.readInt()) & 4294967295L;
                        } else if (i6 == 8) {
                            if (i6 != 9) {
                            }
                            unsignedShort = fVar.readInt();
                        } else {
                            unsignedShort = fVar.readShort();
                        }
                        if (z4) {
                            Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(j6), dVar.f9539b));
                        }
                        i7 = fVar.f9533h;
                        if (j6 > 0) {
                            hashSet = hashSet2;
                            if (z4) {
                                strE = a.e("Skip jump into the IFD since its offset is invalid: ", j6);
                                if (i7 != -1) {
                                    strE = strE + " (total length: " + i7 + ")";
                                }
                                Log.d("ExifInterface", strE);
                            }
                        } else {
                            hashSet = hashSet2;
                            if (z4) {
                                strE = a.e("Skip jump into the IFD since its offset is invalid: ", j6);
                                if (i7 != -1) {
                                    strE = strE + " (total length: " + i7 + ")";
                                }
                                Log.d("ExifInterface", strE);
                            }
                        }
                        fVar.c(j7);
                    } else {
                        unsignedShort = fVar.readUnsignedShort();
                    }
                    j6 = unsignedShort;
                    if (z4) {
                        Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(j6), dVar.f9539b));
                    }
                    i7 = fVar.f9533h;
                    if (j6 > 0) {
                        hashSet = hashSet2;
                        if (z4) {
                            strE = a.e("Skip jump into the IFD since its offset is invalid: ", j6);
                            if (i7 != -1) {
                                strE = strE + " (total length: " + i7 + ")";
                            }
                            Log.d("ExifInterface", strE);
                        }
                    } else {
                        hashSet = hashSet2;
                        if (z4) {
                            strE = a.e("Skip jump into the IFD since its offset is invalid: ", j6);
                            if (i7 != -1) {
                                strE = strE + " (total length: " + i7 + ")";
                            }
                            Log.d("ExifInterface", strE);
                        }
                    }
                    fVar.c(j7);
                } else {
                    hashSet = hashSet2;
                    j5 = j7;
                    int i12 = fVar.f9530e + this.f9578h;
                    byte[] bArr2 = new byte[(int) j4];
                    fVar.readFully(bArr2);
                    c cVar2 = new c(i12, bArr2, unsignedShort3, i9);
                    mapArr[i4].put(dVar.f9539b, cVar2);
                    str = dVar.f9539b;
                    if ("DNGVersion".equals(str)) {
                        this.f9573c = 3;
                    }
                    if (!"Make".equals(str)) {
                    }
                    this.f9573c = 8;
                    if (fVar.f9530e != j5) {
                        fVar.c(j5);
                    }
                }
            }
            s4 = (short) (s4 + 1);
            hashSet2 = hashSet;
            s3 = s3;
        }
        HashSet hashSet3 = hashSet2;
        int i13 = fVar.readInt();
        if (z4) {
            Log.d("ExifInterface", String.format("nextIfdOffset: %d", Integer.valueOf(i13)));
        }
        long j8 = i13;
        if (j8 <= 0) {
            if (z4) {
                Log.d("ExifInterface", "Stop reading file since a wrong offset may cause an infinite loop: " + i13);
                return;
            }
            return;
        }
        if (hashSet3.contains(Integer.valueOf(i13))) {
            if (z4) {
                Log.d("ExifInterface", "Stop reading file since re-reading an IFD may cause an infinite loop: " + i13);
                return;
            }
            return;
        }
        fVar.c(j8);
        if (mapArr[4].isEmpty()) {
            s(fVar, 4);
        } else if (mapArr[5].isEmpty()) {
            s(fVar, 5);
        }
    }

    public final void t(String str, String str2, int i4) {
        HashMap[] mapArr = this.f9574d;
        if (mapArr[i4].isEmpty() || mapArr[i4].get(str) == null) {
            return;
        }
        HashMap map = mapArr[i4];
        map.put(str2, map.get(str));
        mapArr[i4].remove(str);
    }

    public final void u(b bVar) throws Throwable {
        c cVar;
        int iE;
        HashMap map = this.f9574d[4];
        c cVar2 = (c) map.get("Compression");
        if (cVar2 == null) {
            m(bVar, map);
            return;
        }
        int iE2 = cVar2.e(this.f9576f);
        if (iE2 != 1) {
            if (iE2 == 6) {
                m(bVar, map);
                return;
            } else if (iE2 != 7) {
                return;
            }
        }
        c cVar3 = (c) map.get("BitsPerSample");
        if (cVar3 != null) {
            int[] iArr = (int[]) cVar3.g(this.f9576f);
            int[] iArr2 = f9557m;
            if (Arrays.equals(iArr2, iArr) || (this.f9573c == 3 && (cVar = (c) map.get("PhotometricInterpretation")) != null && (((iE = cVar.e(this.f9576f)) == 1 && Arrays.equals(iArr, f9558n)) || (iE == 6 && Arrays.equals(iArr, iArr2))))) {
                c cVar4 = (c) map.get("StripOffsets");
                c cVar5 = (c) map.get("StripByteCounts");
                if (cVar4 == null || cVar5 == null) {
                    return;
                }
                long[] jArrF = r.f(cVar4.g(this.f9576f));
                long[] jArrF2 = r.f(cVar5.g(this.f9576f));
                if (jArrF == null || jArrF.length == 0) {
                    Log.w("ExifInterface", "stripOffsets should not be null or have zero length.");
                    return;
                }
                if (jArrF2 == null || jArrF2.length == 0) {
                    Log.w("ExifInterface", "stripByteCounts should not be null or have zero length.");
                    return;
                }
                if (jArrF.length != jArrF2.length) {
                    Log.w("ExifInterface", "stripOffsets and stripByteCounts should have same length.");
                    return;
                }
                long j4 = 0;
                for (long j5 : jArrF2) {
                    j4 += j5;
                }
                byte[] bArr = new byte[(int) j4];
                this.f9577g = true;
                int i4 = 0;
                int i5 = 0;
                for (int i6 = 0; i6 < jArrF.length; i6++) {
                    int i7 = (int) jArrF[i6];
                    int i8 = (int) jArrF2[i6];
                    if (i6 < jArrF.length - 1 && i7 + i8 != jArrF[i6 + 1]) {
                        this.f9577g = false;
                    }
                    int i9 = i7 - i4;
                    if (i9 < 0) {
                        Log.d("ExifInterface", "Invalid strip offset value");
                        return;
                    }
                    try {
                        bVar.b(i9);
                        int i10 = i4 + i9;
                        byte[] bArr2 = new byte[i8];
                        try {
                            bVar.readFully(bArr2);
                            i4 = i10 + i8;
                            System.arraycopy(bArr2, 0, bArr, i5, i8);
                            i5 += i8;
                        } catch (EOFException unused) {
                            Log.d("ExifInterface", "Failed to read " + i8 + " bytes.");
                            return;
                        }
                    } catch (EOFException unused2) {
                        Log.d("ExifInterface", "Failed to skip " + i9 + " bytes.");
                        return;
                    }
                }
                if (this.f9577g) {
                    long j6 = jArrF[0];
                    return;
                }
                return;
            }
        }
        if (f9556l) {
            Log.d("ExifInterface", "Unsupported data type value");
        }
    }

    public final void v(int i4, int i5) throws Throwable {
        HashMap[] mapArr = this.f9574d;
        boolean zIsEmpty = mapArr[i4].isEmpty();
        boolean z3 = f9556l;
        if (zIsEmpty || mapArr[i5].isEmpty()) {
            if (z3) {
                Log.d("ExifInterface", "Cannot perform swap since only one image data exists");
                return;
            }
            return;
        }
        c cVar = (c) mapArr[i4].get("ImageLength");
        c cVar2 = (c) mapArr[i4].get("ImageWidth");
        c cVar3 = (c) mapArr[i5].get("ImageLength");
        c cVar4 = (c) mapArr[i5].get("ImageWidth");
        if (cVar == null || cVar2 == null) {
            if (z3) {
                Log.d("ExifInterface", "First image does not contain valid size information");
                return;
            }
            return;
        }
        if (cVar3 == null || cVar4 == null) {
            if (z3) {
                Log.d("ExifInterface", "Second image does not contain valid size information");
                return;
            }
            return;
        }
        int iE = cVar.e(this.f9576f);
        int iE2 = cVar2.e(this.f9576f);
        int iE3 = cVar3.e(this.f9576f);
        int iE4 = cVar4.e(this.f9576f);
        if (iE >= iE3 || iE2 >= iE4) {
            return;
        }
        HashMap map = mapArr[i4];
        mapArr[i4] = mapArr[i5];
        mapArr[i5] = map;
    }

    public final void w(f fVar, int i4) throws Throwable {
        c cVarC;
        c cVarC2;
        HashMap[] mapArr = this.f9574d;
        c cVar = (c) mapArr[i4].get("DefaultCropSize");
        c cVar2 = (c) mapArr[i4].get("SensorTopBorder");
        c cVar3 = (c) mapArr[i4].get("SensorLeftBorder");
        c cVar4 = (c) mapArr[i4].get("SensorBottomBorder");
        c cVar5 = (c) mapArr[i4].get("SensorRightBorder");
        if (cVar != null) {
            if (cVar.f9534a == 5) {
                e[] eVarArr = (e[]) cVar.g(this.f9576f);
                if (eVarArr == null || eVarArr.length != 2) {
                    Log.w("ExifInterface", "Invalid crop size values. cropSize=" + Arrays.toString(eVarArr));
                    return;
                }
                cVarC = c.b(eVarArr[0], this.f9576f);
                cVarC2 = c.b(eVarArr[1], this.f9576f);
            } else {
                int[] iArr = (int[]) cVar.g(this.f9576f);
                if (iArr == null || iArr.length != 2) {
                    Log.w("ExifInterface", "Invalid crop size values. cropSize=" + Arrays.toString(iArr));
                    return;
                }
                cVarC = c.c(iArr[0], this.f9576f);
                cVarC2 = c.c(iArr[1], this.f9576f);
            }
            mapArr[i4].put("ImageWidth", cVarC);
            mapArr[i4].put("ImageLength", cVarC2);
            return;
        }
        if (cVar2 != null && cVar3 != null && cVar4 != null && cVar5 != null) {
            int iE = cVar2.e(this.f9576f);
            int iE2 = cVar4.e(this.f9576f);
            int iE3 = cVar5.e(this.f9576f);
            int iE4 = cVar3.e(this.f9576f);
            if (iE2 <= iE || iE3 <= iE4) {
                return;
            }
            c cVarC3 = c.c(iE2 - iE, this.f9576f);
            c cVarC4 = c.c(iE3 - iE4, this.f9576f);
            mapArr[i4].put("ImageLength", cVarC3);
            mapArr[i4].put("ImageWidth", cVarC4);
            return;
        }
        c cVar6 = (c) mapArr[i4].get("ImageLength");
        c cVar7 = (c) mapArr[i4].get("ImageWidth");
        if (cVar6 == null || cVar7 == null) {
            c cVar8 = (c) mapArr[i4].get("JPEGInterchangeFormat");
            c cVar9 = (c) mapArr[i4].get("JPEGInterchangeFormatLength");
            if (cVar8 == null || cVar9 == null) {
                return;
            }
            int iE5 = cVar8.e(this.f9576f);
            int iE6 = cVar8.e(this.f9576f);
            fVar.c(iE5);
            byte[] bArr = new byte[iE6];
            fVar.readFully(bArr);
            e(new b(bArr), iE5, i4);
        }
    }

    public final void x() throws Throwable {
        v(0, 5);
        v(0, 4);
        v(5, 4);
        HashMap[] mapArr = this.f9574d;
        c cVar = (c) mapArr[1].get("PixelXDimension");
        c cVar2 = (c) mapArr[1].get("PixelYDimension");
        if (cVar != null && cVar2 != null) {
            mapArr[0].put("ImageWidth", cVar);
            mapArr[0].put("ImageLength", cVar2);
        }
        if (mapArr[4].isEmpty() && n(mapArr[5])) {
            mapArr[4] = mapArr[5];
            mapArr[5] = new HashMap();
        }
        if (!n(mapArr[4])) {
            Log.d("ExifInterface", "No image meets the size requirements of a thumbnail image.");
        }
        t("ThumbnailOrientation", "Orientation", 0);
        t("ThumbnailImageLength", "ImageLength", 0);
        t("ThumbnailImageWidth", "ImageWidth", 0);
        t("ThumbnailOrientation", "Orientation", 5);
        t("ThumbnailImageLength", "ImageLength", 5);
        t("ThumbnailImageWidth", "ImageWidth", 5);
        t("Orientation", "ThumbnailOrientation", 4);
        t("ImageLength", "ThumbnailImageLength", 4);
        t("ImageWidth", "ThumbnailImageWidth", 4);
    }
}
