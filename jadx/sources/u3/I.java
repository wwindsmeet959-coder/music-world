package u3;

import java.io.IOException;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes.dex */
public final class I extends C0831e {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Socket f11462m;

    public I(Socket socket) {
        this.f11462m = socket;
    }

    @Override // u3.C0831e
    public final void j() {
        Socket socket = this.f11462m;
        try {
            socket.close();
        } catch (AssertionError e4) {
            if (!p013d1.r.j(e4)) {
                throw e4;
            }
            x.f11526a.log(Level.WARNING, "Failed to close timed out socket " + socket, (Throwable) e4);
        } catch (Exception e5) {
            x.f11526a.log(Level.WARNING, "Failed to close timed out socket " + socket, (Throwable) e5);
        }
    }

    public final IOException k(IOException iOException) {
        SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
        if (iOException != null) {
            socketTimeoutException.initCause(iOException);
        }
        return socketTimeoutException;
    }
}
