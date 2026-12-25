package B2;

import E2.l;
import N2.o;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import p046m0.d;

/* JADX INFO: loaded from: classes.dex */
public abstract class c extends d {
    public static void f0(File file, File file2) {
        l.e("<this>", file);
        l.e("target", file2);
        if (!file.exists()) {
            throw new a(file, null, "The source file doesn't exist.");
        }
        if (file2.exists() && !file2.delete()) {
            throw new a(file, file2, "Tried to overwrite the destination, but failed to delete it.");
        }
        if (file.isDirectory()) {
            if (!file2.mkdirs()) {
                throw new b(file, file2, "Failed to create target directory.");
            }
            return;
        }
        File parentFile = file2.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file2);
            try {
                p000a.a.c0(fileInputStream, fileOutputStream, 8192);
                android.support.v4.media.session.b.C(fileOutputStream, null);
                android.support.v4.media.session.b.C(fileInputStream, null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    android.support.v4.media.session.b.C(fileOutputStream, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                android.support.v4.media.session.b.C(fileInputStream, th3);
                throw th4;
            }
        }
    }

    public static File g0(File file) {
        int length;
        File file2;
        int iD0;
        File file3 = new File("image_cache");
        String path = file3.getPath();
        l.d("getPath(...)", path);
        char c4 = File.separatorChar;
        int iD1 = o.D0(path, c4, 0, false, 4);
        if (iD1 == 0) {
            if (path.length() <= 1 || path.charAt(1) != c4 || (iD0 = o.D0(path, c4, 2, false, 4)) < 0) {
                length = 1;
            } else {
                int iD2 = o.D0(path, c4, iD0 + 1, false, 4);
                length = iD2 >= 0 ? iD2 + 1 : path.length();
            }
        } else if (iD1 <= 0 || path.charAt(iD1 - 1) != ':') {
            length = (iD1 == -1 && o.y0(path, ':')) ? path.length() : 0;
        } else {
            length = iD1 + 1;
        }
        if (length > 0) {
            return file3;
        }
        String string = file.toString();
        l.d("toString(...)", string);
        if ((string.length() == 0) || o.y0(string, c4)) {
            file2 = new File(string + file3);
        } else {
            file2 = new File(string + c4 + file3);
        }
        return file2;
    }
}
