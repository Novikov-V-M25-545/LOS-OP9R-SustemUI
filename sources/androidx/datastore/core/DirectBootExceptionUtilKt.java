package androidx.datastore.core;

import android.os.Parcel;
import android.os.Process;
import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import kotlin.ExceptionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class DirectBootExceptionUtilKt {
    public static final Exception wrapExceptionIfDueToDirectBoot(Exception exc, String str) throws IllegalAccessException, InvocationTargetException {
        int i;
        boolean zAreEqual = false;
        try {
            Method method = Class.forName("android.os.SystemProperties").getMethod("get", String.class, String.class);
            try {
                Parcel parcelObtain = Parcel.obtain();
                Process.myUserHandle().writeToParcel(parcelObtain, 0);
                parcelObtain.setDataPosition(0);
                i = parcelObtain.readInt();
            } catch (Throwable unused) {
                Log.d("DirectBootExceptionUtil", "Error when reading current user id. Selected default user id `0`.");
                i = 0;
            }
            zAreEqual = Intrinsics.areEqual((String) method.invoke(null, "sys.user." + i + ".ce_available", "false"), "true");
        } catch (Throwable th) {
            ExceptionsKt.addSuppressed(exc, th);
        }
        if (zAreEqual || str == null) {
            return exc;
        }
        File file = new File(str, "siblingTestFile.txt");
        if (file.exists()) {
            file.delete();
        }
        try {
            file.createNewFile();
            return exc;
        } catch (IOException unused2) {
            return new DirectBootUsageException(exc);
        } finally {
            file.delete();
        }
    }
}
