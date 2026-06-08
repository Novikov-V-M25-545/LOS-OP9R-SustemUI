package com.android.systemui.log.echo;

import android.provider.Settings;
import android.util.Log;
import com.android.systemui.assist.ui.InvocationLightsView$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.util.settings.GlobalSettingsImpl;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class LogcatEchoTrackerDebug$loadEchoOverrides$1 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ LogcatEchoTrackerDebug this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LogcatEchoTrackerDebug$loadEchoOverrides$1(LogcatEchoTrackerDebug logcatEchoTrackerDebug, Continuation continuation) {
        super(2, continuation);
        this.this$0 = logcatEchoTrackerDebug;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new LogcatEchoTrackerDebug$loadEchoOverrides$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        LogcatEchoTrackerDebug$loadEchoOverrides$1 logcatEchoTrackerDebug$loadEchoOverrides$1 = (LogcatEchoTrackerDebug$loadEchoOverrides$1) create((CoroutineScope) obj, (Continuation) obj2);
        Unit unit = Unit.INSTANCE;
        logcatEchoTrackerDebug$loadEchoOverrides$1.invokeSuspend(unit);
        return unit;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        List<LogcatEchoOverride> list;
        EchoOverrideType echoOverrideType;
        LogLevel logLevel;
        LinkedHashMap linkedHashMap;
        Unit unit = Unit.INSTANCE;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        String string = Settings.Global.getString(((GlobalSettingsImpl) this.this$0.globalSettings).mContentResolver, "systemui/logbuffer_echo_overrides");
        if (string == null) {
            return unit;
        }
        this.this$0.settingFormat.getClass();
        List listSplit$default = StringsKt.split$default(string, new String[]{";"}, 2);
        if (listSplit$default.size() != 2) {
            Log.e("EchoFormat", "Unrecognized echo override format: \"" + string + "\"");
            list = EmptyList.INSTANCE;
        } else {
            int i = 0;
            try {
                int i2 = Integer.parseInt((String) listSplit$default.get(0));
                if (i2 == 0) {
                    String str = (String) listSplit$default.get(1);
                    ArrayList arrayList = new ArrayList();
                    List listSplit = new Regex("(?<!\\\\);").split(str);
                    while (i < listSplit.size() && listSplit.size() - i >= 3) {
                        String str2 = (String) listSplit.get(i);
                        if (!Intrinsics.areEqual(str2, "b")) {
                            if (!Intrinsics.areEqual(str2, "t")) {
                                break;
                            }
                            echoOverrideType = EchoOverrideType.TAG;
                        } else {
                            echoOverrideType = EchoOverrideType.BUFFER;
                        }
                        String strReplace$default = StringsKt__StringsJVMKt.replace$default((String) listSplit.get(i + 1), "\\;", ";");
                        String str3 = (String) listSplit.get(i + 2);
                        int iHashCode = str3.hashCode();
                        if (iHashCode == 33) {
                            if (!str3.equals("!")) {
                                break;
                            }
                            logLevel = LogLevel.WTF;
                            i += 3;
                            arrayList.add(new LogcatEchoOverride(echoOverrideType, strReplace$default, logLevel));
                        } else if (iHashCode == 105) {
                            if (!str3.equals("i")) {
                                break;
                            }
                            logLevel = LogLevel.INFO;
                            i += 3;
                            arrayList.add(new LogcatEchoOverride(echoOverrideType, strReplace$default, logLevel));
                        } else if (iHashCode == 100) {
                            if (!str3.equals("d")) {
                                break;
                            }
                            logLevel = LogLevel.DEBUG;
                            i += 3;
                            arrayList.add(new LogcatEchoOverride(echoOverrideType, strReplace$default, logLevel));
                        } else if (iHashCode == 101) {
                            if (!str3.equals("e")) {
                                break;
                            }
                            logLevel = LogLevel.ERROR;
                            i += 3;
                            arrayList.add(new LogcatEchoOverride(echoOverrideType, strReplace$default, logLevel));
                        } else if (iHashCode != 118) {
                            if (iHashCode != 119 || !str3.equals("w")) {
                                break;
                            }
                            logLevel = LogLevel.WARNING;
                            i += 3;
                            arrayList.add(new LogcatEchoOverride(echoOverrideType, strReplace$default, logLevel));
                        } else {
                            if (!str3.equals("v")) {
                                break;
                            }
                            logLevel = LogLevel.VERBOSE;
                            i += 3;
                            arrayList.add(new LogcatEchoOverride(echoOverrideType, strReplace$default, logLevel));
                        }
                    }
                    list = arrayList;
                } else {
                    InvocationLightsView$$ExternalSyntheticOutline0.m(i2, "Unrecognized echo override formation version: ", "EchoFormat");
                    list = EmptyList.INSTANCE;
                }
            } catch (NumberFormatException unused) {
                Log.e("EchoFormat", "Unrecognized echo override formation version: " + listSplit$default.get(0));
                list = EmptyList.INSTANCE;
            }
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        for (LogcatEchoOverride logcatEchoOverride : list) {
            int iOrdinal = logcatEchoOverride.type.ordinal();
            if (iOrdinal == 0) {
                linkedHashMap = linkedHashMap2;
            } else {
                if (iOrdinal != 1) {
                    throw new NoWhenBranchMatchedException();
                }
                linkedHashMap = linkedHashMap3;
            }
            linkedHashMap.put(logcatEchoOverride.name, logcatEchoOverride.level);
        }
        this.this$0.bufferOverrides = linkedHashMap2;
        this.this$0.tagOverrides = linkedHashMap3;
        return unit;
    }
}
