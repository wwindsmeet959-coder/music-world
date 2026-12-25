package u3;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public class v extends o {
    @Override // u3.o
    public final void b(z zVar) throws IOException {
        if (zVar.f().mkdir()) {
            return;
        }
        n nVarH = h(zVar);
        if (nVarH == null || !nVarH.f11501b) {
            throw new IOException("failed to create directory: " + zVar);
        }
    }

    @Override // u3.o
    public final void c(z zVar) throws IOException {
        E2.l.e("path", zVar);
        if (Thread.interrupted()) {
            throw new InterruptedIOException("interrupted");
        }
        File fileF = zVar.f();
        if (fileF.delete() || !fileF.exists()) {
            return;
        }
        throw new IOException("failed to delete " + zVar);
    }

    @Override // u3.o
    public final List f(z zVar) throws IOException {
        E2.l.e("dir", zVar);
        File fileF = zVar.f();
        String[] list = fileF.list();
        if (list == null) {
            if (fileF.exists()) {
                throw new IOException("failed to list " + zVar);
            }
            throw new FileNotFoundException("no such file: " + zVar);
        }
        ArrayList arrayList = new ArrayList();
        for (String str : list) {
            E2.l.b(str);
            arrayList.add(zVar.e(str));
        }
        p067r2.q.z(arrayList);
        return arrayList;
    }

    @Override // u3.o
    public n h(z zVar) {
        E2.l.e("path", zVar);
        File fileF = zVar.f();
        boolean zIsFile = fileF.isFile();
        boolean zIsDirectory = fileF.isDirectory();
        long jLastModified = fileF.lastModified();
        long length = fileF.length();
        if (!zIsFile && !zIsDirectory && jLastModified == 0 && length == 0 && !fileF.exists()) {
            return null;
        }
        return new n(zIsFile, zIsDirectory, null, Long.valueOf(length), null, Long.valueOf(jLastModified), null);
    }

    @Override // u3.o
    public final u i(z zVar) {
        return new u(false, new RandomAccessFile(zVar.f(), "r"));
    }

    @Override // u3.o
    public final H j(z zVar) {
        E2.l.e("file", zVar);
        File fileF = zVar.f();
        Logger logger = x.f11526a;
        return new C0829c(new FileOutputStream(fileF, false), new L(), 1);
    }

    @Override // u3.o
    public final J k(z zVar) {
        E2.l.e("file", zVar);
        File fileF = zVar.f();
        Logger logger = x.f11526a;
        return new C0830d(new FileInputStream(fileF), L.f11463d);
    }

    public void l(z zVar, z zVar2) throws IOException {
        E2.l.e("source", zVar);
        E2.l.e("target", zVar2);
        if (zVar.f().renameTo(zVar2.f())) {
            return;
        }
        throw new IOException("failed to move " + zVar + " to " + zVar2);
    }

    public String toString() {
        return "JvmSystemFileSystem";
    }
}
