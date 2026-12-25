package androidx.media3.datasource;

import androidx.media3.common.util.UnstableApi;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class DataSourceException extends IOException {

    @UnstableApi
    @Deprecated
    public static final int POSITION_OUT_OF_RANGE = 2008;
    public final int reason;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @UnstableApi
    public DataSourceException(int i4) {
        this.reason = i4;
    }

    @UnstableApi
    public static boolean isCausedByPositionOutOfRange(IOException iOException) {
        for (Throwable cause = iOException; cause != null; cause = cause.getCause()) {
            if ((cause instanceof DataSourceException) && ((DataSourceException) cause).reason == 2008) {
                return true;
            }
        }
        return false;
    }

    @UnstableApi
    public DataSourceException(Throwable th, int i4) {
        super(th);
        this.reason = i4;
    }

    @UnstableApi
    public DataSourceException(String str, int i4) {
        super(str);
        this.reason = i4;
    }

    @UnstableApi
    public DataSourceException(String str, Throwable th, int i4) {
        super(str, th);
        this.reason = i4;
    }
}
