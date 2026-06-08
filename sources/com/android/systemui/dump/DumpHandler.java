package com.android.systemui.dump;

import android.os.Trace;
import android.util.Log;
import com.android.systemui.dump.DumpsysEntry;
import com.android.systemui.util.io.Files;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.UncheckedIOException;
import java.lang.invoke.VarHandle;
import java.nio.file.Path;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
import java.util.stream.Stream;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt$asSequence$$inlined$Sequence$1;
import kotlin.sequences.FilteringSequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DumpHandler {
    public static final Companion Companion = null;
    public SystemUIConfigDumpable config;
    public DumpManager dumpManager;
    public LogBufferEulogizer logBufferEulogizer;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Companion {
        public static final DumpsysEntry access$findBestTargetMatch(Collection collection, String str) {
            Object obj;
            CollectionsKt___CollectionsKt$asSequence$$inlined$Sequence$1 collectionsKt___CollectionsKt$asSequence$$inlined$Sequence$1AsSequence = CollectionsKt.asSequence(collection);
            DumpHandler$Companion$$ExternalSyntheticLambda0 dumpHandler$Companion$$ExternalSyntheticLambda0 = new DumpHandler$Companion$$ExternalSyntheticLambda0(1);
            dumpHandler$Companion$$ExternalSyntheticLambda0.f$0 = str;
            VarHandle.storeStoreFence();
            FilteringSequence.AnonymousClass1 anonymousClass1 = (FilteringSequence.AnonymousClass1) SequencesKt.filter(collectionsKt___CollectionsKt$asSequence$$inlined$Sequence$1AsSequence, dumpHandler$Companion$$ExternalSyntheticLambda0).iterator();
            if (anonymousClass1.hasNext()) {
                Object next = anonymousClass1.next();
                if (anonymousClass1.hasNext()) {
                    int length = ((DumpsysEntry) next).getName().length();
                    do {
                        Object next2 = anonymousClass1.next();
                        int length2 = ((DumpsysEntry) next2).getName().length();
                        if (length > length2) {
                            next = next2;
                            length = length2;
                        }
                    } while (anonymousClass1.hasNext());
                }
                obj = next;
            } else {
                obj = null;
            }
            return (DumpsysEntry) obj;
        }

        public static final boolean access$matchesAny(DumpsysEntry dumpsysEntry, Collection collection) {
            Collection collection2 = collection;
            if ((collection2 instanceof Collection) && collection2.isEmpty()) {
                return false;
            }
            Iterator it = collection2.iterator();
            while (it.hasNext()) {
                if (dumpsysEntry.getName().endsWith((String) it.next())) {
                    return true;
                }
            }
            return false;
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x002c A[Catch: all -> 0x003a, TRY_LEAVE, TryCatch #0 {, blocks: (B:7:0x0019, B:8:0x0024, B:10:0x002c), top: B:19:0x0019 }] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public static void dumpBuffer(com.android.systemui.dump.DumpsysEntry.LogBufferEntry r5, java.io.PrintWriter r6, int r7) {
            /*
                java.lang.String r0 = r5.name
                r1 = 127(0x7f, float:1.78E-43)
                java.lang.String r0 = kotlin.text.StringsKt.take(r1, r0)
                android.os.Trace.beginSection(r0)
                preamble(r6, r5)
                long r0 = java.lang.System.currentTimeMillis()
                com.android.systemui.log.LogBuffer r2 = r5.buffer
                monitor-enter(r2)
                r3 = 0
                if (r7 > 0) goto L19
                goto L24
            L19:
                com.android.systemui.common.buffer.RingBuffer r4 = r2.buffer     // Catch: java.lang.Throwable -> L3a
                int r4 = r4.getSize()     // Catch: java.lang.Throwable -> L3a
                int r4 = r4 - r7
                int r3 = java.lang.Math.max(r3, r4)     // Catch: java.lang.Throwable -> L3a
            L24:
                com.android.systemui.common.buffer.RingBuffer r7 = r2.buffer     // Catch: java.lang.Throwable -> L3a
                int r7 = r7.getSize()     // Catch: java.lang.Throwable -> L3a
            L2a:
                if (r3 >= r7) goto L3c
                com.android.systemui.common.buffer.RingBuffer r4 = r2.buffer     // Catch: java.lang.Throwable -> L3a
                java.lang.Object r4 = r4.get(r3)     // Catch: java.lang.Throwable -> L3a
                com.android.systemui.log.LogMessageImpl r4 = (com.android.systemui.log.LogMessageImpl) r4     // Catch: java.lang.Throwable -> L3a
                r4.dump(r6)     // Catch: java.lang.Throwable -> L3a
                int r3 = r3 + 1
                goto L2a
            L3a:
                r5 = move-exception
                goto L49
            L3c:
                monitor-exit(r2)
                long r2 = java.lang.System.currentTimeMillis()
                long r2 = r2 - r0
                footer(r6, r5, r2)
                android.os.Trace.endSection()
                return
            L49:
                monitor-exit(r2)     // Catch: java.lang.Throwable -> L3a
                throw r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.dump.DumpHandler.Companion.dumpBuffer(com.android.systemui.dump.DumpsysEntry$LogBufferEntry, java.io.PrintWriter, int):void");
        }

        public static void dumpDumpable(DumpsysEntry.DumpableEntry dumpableEntry, PrintWriter printWriter, String[] strArr) {
            Trace.beginSection(StringsKt.take(127, dumpableEntry.name));
            preamble(printWriter, dumpableEntry);
            long jCurrentTimeMillis = System.currentTimeMillis();
            dumpableEntry.dumpable.dump(printWriter, strArr);
            footer(printWriter, dumpableEntry, System.currentTimeMillis() - jCurrentTimeMillis);
            Trace.endSection();
        }

        public static void dumpTableBuffer(DumpsysEntry.TableLogBufferEntry tableLogBufferEntry, PrintWriter printWriter, String[] strArr) {
            Trace.beginSection(StringsKt.take(127, tableLogBufferEntry.name));
            preamble(printWriter, tableLogBufferEntry);
            long jCurrentTimeMillis = System.currentTimeMillis();
            tableLogBufferEntry.table.dump(printWriter, strArr);
            footer(printWriter, tableLogBufferEntry, System.currentTimeMillis() - jCurrentTimeMillis);
            Trace.endSection();
        }

        public static void footer(PrintWriter printWriter, DumpsysEntry dumpsysEntry, long j) {
            if (dumpsysEntry instanceof DumpsysEntry.DumpableEntry) {
                printWriter.println();
                DumpsysEntry.DumpableEntry dumpableEntry = (DumpsysEntry.DumpableEntry) dumpsysEntry;
                DumpPriority dumpPriority = dumpableEntry.priority;
                printWriter.print(dumpPriority);
                printWriter.print(" dump took ");
                printWriter.print(j);
                printWriter.print("ms -- ");
                printWriter.print(dumpableEntry.name);
                if (dumpPriority == DumpPriority.CRITICAL && j > 25) {
                    printWriter.print(" -- warning: individual dump time exceeds 5% of total CRITICAL dump time!");
                }
                printWriter.println();
            }
        }

        public static void preamble(PrintWriter printWriter, DumpsysEntry dumpsysEntry) {
            if ((dumpsysEntry instanceof DumpsysEntry.DumpableEntry) || (dumpsysEntry instanceof DumpsysEntry.TableLogBufferEntry)) {
                printWriter.println();
                printWriter.println(dumpsysEntry.getName() + ":");
                printWriter.println("----------------------------------------------------------------------------");
                return;
            }
            if (!(dumpsysEntry instanceof DumpsysEntry.LogBufferEntry)) {
                throw new NoWhenBranchMatchedException();
            }
            printWriter.println();
            printWriter.println();
            printWriter.println("BUFFER " + ((DumpsysEntry.LogBufferEntry) dumpsysEntry).name + ":");
            printWriter.println("----------------------------------------------------------------------------");
        }
    }

    public static void listOrDumpEntries(Collection collection, PrintWriter printWriter, ParsedArgs parsedArgs) {
        if (parsedArgs.listOnly) {
            listTargetNames(collection, printWriter);
            return;
        }
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            dump((DumpsysEntry) it.next(), printWriter, parsedArgs);
        }
    }

    public static void listTargetNames(Collection collection, PrintWriter printWriter) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            printWriter.println(((DumpsysEntry) it.next()).getName());
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00c4 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.android.systemui.dump.ParsedArgs parseArgs(java.lang.String[] r9) throws com.android.systemui.dump.ArgParseException {
        /*
            Method dump skipped, instruction units count: 344
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.dump.DumpHandler.parseArgs(java.lang.String[]):com.android.systemui.dump.ParsedArgs");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:49:0x016a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void dump(java.io.FileDescriptor r19, java.io.PrintWriter r20, java.lang.String[] r21) {
        /*
            Method dump skipped, instruction units count: 892
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.dump.DumpHandler.dump(java.io.FileDescriptor, java.io.PrintWriter, java.lang.String[]):void");
    }

    public final void dumpCritical(PrintWriter printWriter, ParsedArgs parsedArgs) {
        for (DumpsysEntry.DumpableEntry dumpableEntry : this.dumpManager.getDumpables()) {
            if (dumpableEntry.priority == DumpPriority.CRITICAL) {
                Companion.dumpDumpable(dumpableEntry, printWriter, parsedArgs.rawArgs);
            }
        }
    }

    public final void dumpNormal(PrintWriter printWriter, ParsedArgs parsedArgs) throws Exception {
        String[] strArr = parsedArgs.rawArgs;
        DumpManager dumpManager = this.dumpManager;
        for (DumpsysEntry.DumpableEntry dumpableEntry : dumpManager.getDumpables()) {
            if (dumpableEntry.priority == DumpPriority.NORMAL) {
                Companion.dumpDumpable(dumpableEntry, printWriter, strArr);
            }
        }
        Iterator it = dumpManager.getLogBuffers().iterator();
        while (it.hasNext()) {
            Companion.dumpBuffer((DumpsysEntry.LogBufferEntry) it.next(), printWriter, parsedArgs.tailLength);
        }
        Iterator it2 = dumpManager.getTableLogBuffers().iterator();
        while (it2.hasNext()) {
            Companion.dumpTableBuffer((DumpsysEntry.TableLogBufferEntry) it2.next(), printWriter, strArr);
        }
        LogBufferEulogizer logBufferEulogizer = this.logBufferEulogizer;
        logBufferEulogizer.getClass();
        try {
            long millisSinceLastWrite = logBufferEulogizer.getMillisSinceLastWrite(logBufferEulogizer.logPath);
            if (millisSinceLastWrite > logBufferEulogizer.maxLogAgeToDump) {
                Log.i("BufferEulogizer", "Not eulogizing buffers; they are " + TimeUnit.HOURS.convert(millisSinceLastWrite, TimeUnit.MILLISECONDS) + " hours old");
                return;
            }
            Files files = logBufferEulogizer.files;
            Path path = logBufferEulogizer.logPath;
            files.getClass();
            Stream<String> streamLines = java.nio.file.Files.lines(path);
            try {
                printWriter.println();
                printWriter.println();
                printWriter.println("=============== BUFFERS FROM MOST RECENT CRASH ===============");
                LogBufferEulogizer$readEulogyIfPresent$1$1 logBufferEulogizer$readEulogyIfPresent$1$1 = new LogBufferEulogizer$readEulogyIfPresent$1$1();
                logBufferEulogizer$readEulogyIfPresent$1$1.$pw = printWriter;
                VarHandle.storeStoreFence();
                streamLines.forEach(logBufferEulogizer$readEulogyIfPresent$1$1);
                streamLines.close();
            } finally {
            }
        } catch (IOException unused) {
        } catch (UncheckedIOException e) {
            Log.e("BufferEulogizer", "UncheckedIOException while dumping the core", e);
        }
    }

    public static void dump(DumpsysEntry dumpsysEntry, PrintWriter printWriter, ParsedArgs parsedArgs) {
        String[] strArr = parsedArgs.rawArgs;
        if (dumpsysEntry instanceof DumpsysEntry.DumpableEntry) {
            Companion.dumpDumpable((DumpsysEntry.DumpableEntry) dumpsysEntry, printWriter, strArr);
        } else if (dumpsysEntry instanceof DumpsysEntry.LogBufferEntry) {
            Companion.dumpBuffer((DumpsysEntry.LogBufferEntry) dumpsysEntry, printWriter, parsedArgs.tailLength);
        } else {
            if (dumpsysEntry instanceof DumpsysEntry.TableLogBufferEntry) {
                Companion.dumpTableBuffer((DumpsysEntry.TableLogBufferEntry) dumpsysEntry, printWriter, strArr);
                return;
            }
            throw new NoWhenBranchMatchedException();
        }
    }
}
