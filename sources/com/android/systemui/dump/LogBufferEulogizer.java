package com.android.systemui.dump;

import android.content.Context;
import android.icu.text.SimpleDateFormat;
import android.util.Log;
import com.android.systemui.dump.DumpHandler;
import com.android.systemui.dump.DumpsysEntry;
import com.android.systemui.util.io.Files;
import com.android.systemui.util.time.SystemClock;
import com.android.systemui.util.time.impl.SystemClockImpl;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.LinkOption;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.nio.file.attribute.BasicFileAttributes;
import java.nio.file.attribute.FileTime;
import kotlin.NoWhenBranchMatchedException;
import kotlin.io.CloseableKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class LogBufferEulogizer {
    public final DumpManager dumpManager;
    public final Files files;
    public final Path logPath;
    public final long maxLogAgeToDump;
    public final long minWriteGap;
    public final SystemClock systemClock;

    public LogBufferEulogizer(Context context, DumpManager dumpManager, SystemClock systemClock, Files files) {
        Path path = Paths.get(context.getFilesDir().toPath().toString(), "log_buffers.txt");
        long j = LogBufferEulogizerKt.MIN_WRITE_GAP;
        long j2 = LogBufferEulogizerKt.MAX_AGE_TO_DUMP;
        this.dumpManager = dumpManager;
        this.systemClock = systemClock;
        this.files = files;
        this.logPath = path;
        this.minWriteGap = j;
        this.maxLogAgeToDump = j2;
    }

    public final long getMillisSinceLastWrite(Path path) {
        BasicFileAttributes attributes;
        FileTime fileTimeLastModifiedTime;
        try {
            this.files.getClass();
            attributes = java.nio.file.Files.readAttributes(path, (Class<BasicFileAttributes>) BasicFileAttributes.class, new LinkOption[0]);
        } catch (IOException unused) {
            attributes = null;
        }
        ((SystemClockImpl) this.systemClock).getClass();
        return System.currentTimeMillis() - ((attributes == null || (fileTimeLastModifiedTime = attributes.lastModifiedTime()) == null) ? 0L : fileTimeLastModifiedTime.toMillis());
    }

    public final void record(Throwable th) {
        SystemClock systemClock = this.systemClock;
        ((SystemClockImpl) systemClock).getClass();
        long jUptimeMillis = android.os.SystemClock.uptimeMillis();
        Log.i("BufferEulogizer", "Performing emergency dump of log buffers");
        long millisSinceLastWrite = getMillisSinceLastWrite(this.logPath);
        if (millisSinceLastWrite < this.minWriteGap) {
            Log.w("BufferEulogizer", "Cannot dump logs, last write was only " + millisSinceLastWrite + " ms ago");
            return;
        }
        long jUptimeMillis2 = 0;
        try {
            Files files = this.files;
            Path path = this.logPath;
            OpenOption[] openOptionArr = {StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING};
            files.getClass();
            BufferedWriter bufferedWriterNewBufferedWriter = java.nio.file.Files.newBufferedWriter(path, StandardCharsets.UTF_8, openOptionArr);
            try {
                PrintWriter printWriter = new PrintWriter(bufferedWriterNewBufferedWriter);
                SimpleDateFormat simpleDateFormat = LogBufferEulogizerKt.DATE_FORMAT;
                ((SystemClockImpl) systemClock).getClass();
                printWriter.println(simpleDateFormat.format(Long.valueOf(System.currentTimeMillis())));
                printWriter.println();
                printWriter.println("Dump triggered by exception:");
                th.printStackTrace(printWriter);
                for (DumpsysEntry dumpsysEntry : this.dumpManager.getLogBuffers()) {
                    if (dumpsysEntry instanceof DumpsysEntry.DumpableEntry) {
                        DumpHandler.Companion.dumpDumpable((DumpsysEntry.DumpableEntry) dumpsysEntry, printWriter, new String[0]);
                    } else if (dumpsysEntry instanceof DumpsysEntry.LogBufferEntry) {
                        DumpHandler.Companion.dumpBuffer((DumpsysEntry.LogBufferEntry) dumpsysEntry, printWriter, 0);
                    } else {
                        if (!(dumpsysEntry instanceof DumpsysEntry.TableLogBufferEntry)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        DumpHandler.Companion.dumpTableBuffer((DumpsysEntry.TableLogBufferEntry) dumpsysEntry, printWriter, new String[0]);
                    }
                }
                ((SystemClockImpl) systemClock).getClass();
                jUptimeMillis2 = android.os.SystemClock.uptimeMillis() - jUptimeMillis;
                printWriter.println();
                printWriter.println("Buffer eulogy took " + jUptimeMillis2 + "ms");
                CloseableKt.closeFinally(bufferedWriterNewBufferedWriter, null);
            } finally {
            }
        } catch (Exception e) {
            Log.e("BufferEulogizer", "Exception while attempting to dump buffers, bailing", e);
        }
        Log.i("BufferEulogizer", "Buffer eulogy took " + jUptimeMillis2 + "ms");
    }
}
