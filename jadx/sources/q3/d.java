package q3;

import android.util.Log;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.logging.Handler;
import java.util.logging.Level;
import java.util.logging.LogRecord;

/* JADX INFO: loaded from: classes.dex */
public final class d extends Handler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f10157a = new d();

    @Override // java.util.logging.Handler
    public final void close() {
    }

    @Override // java.util.logging.Handler
    public final void flush() {
    }

    @Override // java.util.logging.Handler
    public final void publish(LogRecord logRecord) {
        int i4;
        int iMin;
        E2.l.e("record", logRecord);
        CopyOnWriteArraySet copyOnWriteArraySet = c.f10155a;
        String loggerName = logRecord.getLoggerName();
        E2.l.d("record.loggerName", loggerName);
        int iIntValue = logRecord.getLevel().intValue();
        Level level = Level.INFO;
        if (iIntValue > level.intValue()) {
            i4 = 5;
        } else {
            i4 = logRecord.getLevel().intValue() == level.intValue() ? 4 : 3;
        }
        String message = logRecord.getMessage();
        E2.l.d("record.message", message);
        Throwable thrown = logRecord.getThrown();
        String strA1 = (String) c.f10156b.get(loggerName);
        if (strA1 == null) {
            strA1 = N2.o.a1(23, loggerName);
        }
        if (Log.isLoggable(strA1, i4)) {
            if (thrown != null) {
                message = message + '\n' + Log.getStackTraceString(thrown);
            }
            int length = message.length();
            int i5 = 0;
            while (i5 < length) {
                int iD0 = N2.o.D0(message, '\n', i5, false, 4);
                if (iD0 == -1) {
                    iD0 = length;
                }
                while (true) {
                    iMin = Math.min(iD0, i5 + 4000);
                    String strSubstring = message.substring(i5, iMin);
                    E2.l.d("this as java.lang.String…ing(startIndex, endIndex)", strSubstring);
                    Log.println(i4, strA1, strSubstring);
                    if (iMin >= iD0) {
                        break;
                    } else {
                        i5 = iMin;
                    }
                }
                i5 = iMin + 1;
            }
        }
    }
}
