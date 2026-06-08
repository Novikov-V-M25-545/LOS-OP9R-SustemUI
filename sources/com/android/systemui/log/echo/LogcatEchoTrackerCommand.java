package com.android.systemui.log.echo;

import android.util.IndentingPrintWriter;
import androidx.compose.foundation.gestures.ContentInViewNode$Request$$ExternalSyntheticOutline0;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.echo.Outcome;
import com.android.systemui.statusbar.commandline.Flag;
import com.android.systemui.statusbar.commandline.ParseableCommand;
import com.android.systemui.statusbar.commandline.SingleArgParamOptional;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.Locale;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.MatcherMatchResult;
import kotlin.text.MatcherMatchResult$groupValues$1;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class LogcatEchoTrackerCommand extends ParseableCommand {
    public static final /* synthetic */ KProperty[] $$delegatedProperties;
    public SingleArgParamOptional buffer$delegate;
    public Flag clearAll$delegate;
    public LogcatEchoTrackerDebug echoTracker;
    public Flag list$delegate;
    public SingleArgParamOptional tag$delegate;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(LogcatEchoTrackerCommand.class, "buffer", "getBuffer()Ljava/lang/String;", 0);
        Reflection.factory.getClass();
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, new PropertyReference1Impl(LogcatEchoTrackerCommand.class, "tag", "getTag()Ljava/lang/String;", 0), new PropertyReference1Impl(LogcatEchoTrackerCommand.class, "clearAll", "getClearAll()Z", 0), new PropertyReference1Impl(LogcatEchoTrackerCommand.class, "list", "getList()Z", 0)};
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static Outcome parseTagStructure(String str, EchoOverrideType echoOverrideType) {
        MatcherMatchResult matcherMatchResultMatchEntire = LogcatEchoTrackerCommandKt.OVERRIDE_PATTERN.matchEntire(str);
        if (matcherMatchResultMatchEntire == null) {
            return new Outcome.Failure("Cannot parse override format, must be `<name>:<level>`");
        }
        if (matcherMatchResultMatchEntire.groupValues_ == null) {
            MatcherMatchResult$groupValues$1 matcherMatchResult$groupValues$1 = new MatcherMatchResult$groupValues$1();
            matcherMatchResult$groupValues$1.this$0 = matcherMatchResultMatchEntire;
            VarHandle.storeStoreFence();
            matcherMatchResultMatchEntire.groupValues_ = matcherMatchResult$groupValues$1;
        }
        MatcherMatchResult$groupValues$1 matcherMatchResult$groupValues$12 = matcherMatchResultMatchEntire.groupValues_;
        matcherMatchResult$groupValues$12.getClass();
        String str2 = (String) matcherMatchResult$groupValues$12.get(1);
        if (matcherMatchResultMatchEntire.groupValues_ == null) {
            MatcherMatchResult$groupValues$1 matcherMatchResult$groupValues$13 = new MatcherMatchResult$groupValues$1();
            matcherMatchResult$groupValues$13.this$0 = matcherMatchResultMatchEntire;
            VarHandle.storeStoreFence();
            matcherMatchResultMatchEntire.groupValues_ = matcherMatchResult$groupValues$13;
        }
        MatcherMatchResult$groupValues$1 matcherMatchResult$groupValues$14 = matcherMatchResultMatchEntire.groupValues_;
        matcherMatchResult$groupValues$14.getClass();
        String str3 = (String) matcherMatchResult$groupValues$14.get(2);
        LogLevel logLevel = null;
        if (Intrinsics.areEqual(str3, "-")) {
            return new Outcome.Success(new ParsedOverride(echoOverrideType, str2, null));
        }
        String lowerCase = str3.toLowerCase(Locale.ROOT);
        switch (lowerCase.hashCode()) {
            case -1408208058:
                if (lowerCase.equals("assert")) {
                    logLevel = LogLevel.WTF;
                }
                break;
            case 100:
                if (lowerCase.equals("d")) {
                    logLevel = LogLevel.DEBUG;
                }
                break;
            case 101:
                if (lowerCase.equals("e")) {
                    logLevel = LogLevel.ERROR;
                }
                break;
            case 105:
                if (lowerCase.equals("i")) {
                    logLevel = LogLevel.INFO;
                }
                break;
            case 118:
                if (lowerCase.equals("v")) {
                    logLevel = LogLevel.VERBOSE;
                }
                break;
            case 119:
                if (lowerCase.equals("w")) {
                    logLevel = LogLevel.WARNING;
                }
                break;
            case 118057:
                if (lowerCase.equals("wtf")) {
                    logLevel = LogLevel.WTF;
                }
                break;
            case 3237038:
                if (lowerCase.equals("info")) {
                    logLevel = LogLevel.INFO;
                }
                break;
            case 3641990:
                if (lowerCase.equals("warn")) {
                    logLevel = LogLevel.WARNING;
                }
                break;
            case 95458899:
                if (lowerCase.equals("debug")) {
                    logLevel = LogLevel.DEBUG;
                }
                break;
            case 96784904:
                if (lowerCase.equals("error")) {
                    logLevel = LogLevel.ERROR;
                }
                break;
            case 351107458:
                if (lowerCase.equals("verbose")) {
                    logLevel = LogLevel.VERBOSE;
                }
                break;
            case 1124446108:
                if (lowerCase.equals("warning")) {
                    logLevel = LogLevel.WARNING;
                }
                break;
        }
        return logLevel == null ? new Outcome.Failure(ContentInViewNode$Request$$ExternalSyntheticOutline0.m("Unrecognized level ", str3, ". Must be one of 'v,d,i,w,e,-'")) : new Outcome.Success(new ParsedOverride(echoOverrideType, str2, logLevel));
    }

    @Override // com.android.systemui.statusbar.commandline.ParseableCommand
    public final void execute(PrintWriter printWriter) {
        LogcatEchoTrackerDebug logcatEchoTrackerDebug = this.echoTracker;
        SingleArgParamOptional singleArgParamOptional = this.buffer$delegate;
        KProperty[] kPropertyArr = $$delegatedProperties;
        String str = (String) singleArgParamOptional.getValue(this, kPropertyArr[0]);
        String str2 = (String) this.tag$delegate.getValue(this, kPropertyArr[1]);
        if (str != null) {
            Outcome tagStructure = parseTagStructure(str, EchoOverrideType.BUFFER);
            if (!(tagStructure instanceof Outcome.Success)) {
                if (!(tagStructure instanceof Outcome.Failure)) {
                    throw new NoWhenBranchMatchedException();
                }
                printWriter.println(((Outcome.Failure) tagStructure).message);
                return;
            } else {
                ParsedOverride parsedOverride = ((Outcome.Success) tagStructure).value;
                EchoOverrideType echoOverrideType = parsedOverride.type;
                String str3 = parsedOverride.name;
                CoroutineTracingKt.launchTraced$default(logcatEchoTrackerDebug.applicationScope, null, logcatEchoTrackerDebug.sequentialBgDispatcher, null, new LogcatEchoTrackerDebug$setEchoLevel$1(logcatEchoTrackerDebug, echoOverrideType, parsedOverride.level, str3, null), 5);
                return;
            }
        }
        if (str2 != null) {
            Outcome tagStructure2 = parseTagStructure(str2, EchoOverrideType.TAG);
            if (!(tagStructure2 instanceof Outcome.Success)) {
                if (!(tagStructure2 instanceof Outcome.Failure)) {
                    throw new NoWhenBranchMatchedException();
                }
                printWriter.println(((Outcome.Failure) tagStructure2).message);
                return;
            } else {
                ParsedOverride parsedOverride2 = ((Outcome.Success) tagStructure2).value;
                EchoOverrideType echoOverrideType2 = parsedOverride2.type;
                String str4 = parsedOverride2.name;
                CoroutineTracingKt.launchTraced$default(logcatEchoTrackerDebug.applicationScope, null, logcatEchoTrackerDebug.sequentialBgDispatcher, null, new LogcatEchoTrackerDebug$setEchoLevel$1(logcatEchoTrackerDebug, echoOverrideType2, parsedOverride2.level, str4, null), 5);
                return;
            }
        }
        Flag flag = this.clearAll$delegate;
        KProperty kProperty = kPropertyArr[2];
        if (flag.inner) {
            CoroutineTracingKt.launchTraced$default(logcatEchoTrackerDebug.applicationScope, null, logcatEchoTrackerDebug.sequentialBgDispatcher, null, new LogcatEchoTrackerDebug$clearAllOverrides$1(logcatEchoTrackerDebug, null), 5);
            return;
        }
        Flag flag2 = this.list$delegate;
        KProperty kProperty2 = kPropertyArr[3];
        if (!flag2.inner) {
            printWriter.println("You must specify one of --buffer, --tag, --list, or --clear-all");
            return;
        }
        for (LogcatEchoOverride logcatEchoOverride : logcatEchoTrackerDebug.listEchoOverrides()) {
            printWriter.print(StringsKt.padEnd$default(8, logcatEchoOverride.type.toString()));
            printWriter.print(StringsKt.padEnd$default(10, logcatEchoOverride.level.toString()));
            printWriter.print(logcatEchoOverride.name);
            printWriter.println();
        }
    }

    @Override // com.android.systemui.statusbar.commandline.ParseableCommand
    public final void usage(IndentingPrintWriter indentingPrintWriter) {
        indentingPrintWriter.println("Usage:");
        indentingPrintWriter.println();
        indentingPrintWriter.println("echo -b MyBufferName:V    // Set echo level of a buffer to verbose");
        indentingPrintWriter.println("echo -t MyTagName:V       // Set echo level of a tag to verbose");
        indentingPrintWriter.println();
        indentingPrintWriter.println("echo -b MyBufferName:-    // Clear any echo overrides for a buffer");
        indentingPrintWriter.println("echo -t MyTagName:-       // Clear any echo overrides for a tag");
        indentingPrintWriter.println();
        indentingPrintWriter.println("echo --list               // List all current echo overrides");
        indentingPrintWriter.println("echo --clear-all          // Clear all echo overrides");
        indentingPrintWriter.println();
    }
}
