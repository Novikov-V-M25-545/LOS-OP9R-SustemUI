package com.android.systemui.inputdevice.tutorial.domain.interactor;

import androidx.datastore.preferences.core.Preferences$Key;
import com.android.systemui.biometrics.AuthRippleController$AuthRippleCommand$$ExternalSyntheticOutline0;
import com.android.systemui.inputdevice.tutorial.InputDeviceTutorialLogger;
import com.android.systemui.inputdevice.tutorial.data.repository.DeviceType;
import com.android.systemui.inputdevice.tutorial.data.repository.TutorialSchedulerRepository;
import com.android.systemui.keyboard.data.repository.KeyboardRepositoryImpl;
import com.android.systemui.statusbar.commandline.Command;
import com.android.systemui.statusbar.commandline.CommandRegistry;
import com.android.systemui.touchpad.data.repository.TouchpadRepositoryImpl;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function2;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__LimitKt$drop$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.SafeFlow;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.flow.internal.ChannelLimitedFlowMerge;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class TutorialSchedulerInteractor {
    public static final Companion Companion = null;
    public static final long DEFAULT_LAUNCH_DELAY_SEC;
    public final CoroutineScope backgroundScope;
    public final StateFlowImpl commandTutorials;
    public final Map isAnyDeviceConnected;
    public final SafeFlow keyboardScheduleFlow;
    public final InputDeviceTutorialLogger logger;
    public final TutorialSchedulerRepository repo;
    public final SafeFlow touchpadScheduleFlow;
    public final FlowKt__LimitKt$drop$$inlined$unsafeFlow$1 tutorialTypeUpdates;
    public final TutorialSchedulerInteractor$special$$inlined$map$2 tutorials;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Companion {
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class TutorialCommand implements Command {
        public /* synthetic */ TutorialSchedulerInteractor this$0;

        @Override // com.android.systemui.statusbar.commandline.Command
        public final void execute(PrintWriter printWriter, List list) {
            TutorialSchedulerInteractor tutorialSchedulerInteractor = this.this$0;
            StateFlowImpl stateFlowImpl = tutorialSchedulerInteractor.commandTutorials;
            if (list.isEmpty()) {
                help(printWriter);
                return;
            }
            String str = (String) list.get(0);
            int iHashCode = str.hashCode();
            if (iHashCode != -1039689911) {
                if (iHashCode != 3237038) {
                    if (iHashCode == 94746189 && str.equals("clear")) {
                        return;
                    }
                } else if (str.equals("info")) {
                    return;
                }
            } else if (str.equals("notify")) {
                if (list.size() != 2) {
                    help(printWriter);
                }
                String str2 = (String) list.get(1);
                int iHashCode2 = str2.hashCode();
                if (iHashCode2 != -819522316) {
                    if (iHashCode2 != 3029889) {
                        if (iHashCode2 == 503739367 && str2.equals("keyboard")) {
                            TutorialType tutorialType = TutorialType.KEYBOARD;
                            stateFlowImpl.getClass();
                            stateFlowImpl.updateState(null, tutorialType);
                            return;
                        }
                    } else if (str2.equals("both")) {
                        TutorialType tutorialType2 = TutorialType.BOTH;
                        stateFlowImpl.getClass();
                        stateFlowImpl.updateState(null, tutorialType2);
                        return;
                    }
                } else if (str2.equals("touchpad")) {
                    TutorialType tutorialType3 = TutorialType.TOUCHPAD;
                    stateFlowImpl.getClass();
                    stateFlowImpl.updateState(null, tutorialType3);
                    return;
                }
                help(printWriter);
                return;
            }
            help(printWriter);
        }

        public final void help(PrintWriter printWriter) {
            AuthRippleController$AuthRippleCommand$$ExternalSyntheticOutline0.m(printWriter, "Usage: adb shell cmd statusbar peripheral_tutorial <command>", "Available commands:", "  clear", "  info");
            printWriter.println("  notify [keyboard|touchpad|both]");
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class TutorialType {
        public static final /* synthetic */ TutorialType[] $VALUES;
        public static final TutorialType BOTH;
        public static final TutorialType KEYBOARD;
        public static final TutorialType NONE;
        public static final TutorialType TOUCHPAD;

        static {
            TutorialType tutorialType = new TutorialType("KEYBOARD", 0);
            KEYBOARD = tutorialType;
            TutorialType tutorialType2 = new TutorialType("TOUCHPAD", 1);
            TOUCHPAD = tutorialType2;
            TutorialType tutorialType3 = new TutorialType("BOTH", 2);
            BOTH = tutorialType3;
            TutorialType tutorialType4 = new TutorialType("NONE", 3);
            NONE = tutorialType4;
            TutorialType[] tutorialTypeArr = {tutorialType, tutorialType2, tutorialType3, tutorialType4};
            $VALUES = tutorialTypeArr;
            EnumEntriesKt.enumEntries(tutorialTypeArr);
        }

        public static TutorialType valueOf(String str) {
            return (TutorialType) Enum.valueOf(TutorialType.class, str);
        }

        public static TutorialType[] values() {
            return (TutorialType[]) $VALUES.clone();
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.inputdevice.tutorial.domain.interactor.TutorialSchedulerInteractor$updateLaunchInfo$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ TutorialType $tutorialType;
        int label;
        final /* synthetic */ TutorialSchedulerInteractor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(TutorialType tutorialType, TutorialSchedulerInteractor tutorialSchedulerInteractor, Continuation continuation) {
            super(2, continuation);
            this.$tutorialType = tutorialType;
            this.this$0 = tutorialSchedulerInteractor;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.$tutorialType, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            Unit unit = Unit.INSTANCE;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                TutorialType tutorialType = this.$tutorialType;
                if (tutorialType == TutorialType.KEYBOARD || tutorialType == TutorialType.BOTH) {
                    TutorialSchedulerRepository tutorialSchedulerRepository = this.this$0.repo;
                    DeviceType deviceType = DeviceType.KEYBOARD;
                    Instant instantNow = Instant.now();
                    this.label = 1;
                    tutorialSchedulerRepository.getClass();
                    Object objUpdateData = tutorialSchedulerRepository.updateData(new Preferences$Key("KEYBOARD_LAUNCHED_TIME"), new Long(instantNow.getEpochSecond()), this);
                    if (objUpdateData != coroutineSingletons) {
                        objUpdateData = unit;
                    }
                    if (objUpdateData != coroutineSingletons) {
                    }
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return unit;
                }
                ResultKt.throwOnFailure(obj);
            }
            TutorialType tutorialType2 = this.$tutorialType;
            if (tutorialType2 == TutorialType.TOUCHPAD || tutorialType2 == TutorialType.BOTH) {
                TutorialSchedulerRepository tutorialSchedulerRepository2 = this.this$0.repo;
                DeviceType deviceType2 = DeviceType.KEYBOARD;
                Instant instantNow2 = Instant.now();
                this.label = 2;
                tutorialSchedulerRepository2.getClass();
                Object objUpdateData2 = tutorialSchedulerRepository2.updateData(new Preferences$Key("TOUCHPAD_LAUNCHED_TIME"), new Long(instantNow2.getEpochSecond()), this);
                if (objUpdateData2 != coroutineSingletons) {
                    objUpdateData2 = unit;
                }
                if (objUpdateData2 == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
            return unit;
        }
    }

    static {
        int i = Duration.$r8$clinit;
        DEFAULT_LAUNCH_DELAY_SEC = Duration.m2665toLongimpl(DurationKt.toDuration(72, DurationUnit.HOURS), DurationUnit.SECONDS);
    }

    public TutorialSchedulerInteractor(KeyboardRepositoryImpl keyboardRepositoryImpl, TouchpadRepositoryImpl touchpadRepositoryImpl, TutorialSchedulerRepository tutorialSchedulerRepository, InputDeviceTutorialLogger inputDeviceTutorialLogger, CommandRegistry commandRegistry, CoroutineScope coroutineScope) {
        this.repo = tutorialSchedulerRepository;
        this.logger = inputDeviceTutorialLogger;
        this.backgroundScope = coroutineScope;
        TutorialSchedulerInteractor$$ExternalSyntheticLambda0 tutorialSchedulerInteractor$$ExternalSyntheticLambda0 = new TutorialSchedulerInteractor$$ExternalSyntheticLambda0();
        tutorialSchedulerInteractor$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        commandRegistry.registerCommand("peripheral_tutorial", tutorialSchedulerInteractor$$ExternalSyntheticLambda0);
        this.isAnyDeviceConnected = MapsKt.mapOf(new Pair(DeviceType.KEYBOARD, keyboardRepositoryImpl.isAnyKeyboardConnected), new Pair(DeviceType.TOUCHPAD, touchpadRepositoryImpl.isAnyTouchpadConnected));
        SafeFlow safeFlowFlow = FlowKt.flow(new TutorialSchedulerInteractor$touchpadScheduleFlow$1(this, null));
        this.touchpadScheduleFlow = safeFlowFlow;
        SafeFlow safeFlowFlow2 = FlowKt.flow(new TutorialSchedulerInteractor$keyboardScheduleFlow$1(this, null));
        this.keyboardScheduleFlow = safeFlowFlow2;
        FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine = FlowKt.flowCombine(keyboardRepositoryImpl.isAnyKeyboardConnected, touchpadRepositoryImpl.isAnyTouchpadConnected, TutorialSchedulerInteractor$tutorialTypeUpdates$3.INSTANCE);
        TutorialSchedulerInteractor$special$$inlined$map$1 tutorialSchedulerInteractor$special$$inlined$map$1 = new TutorialSchedulerInteractor$special$$inlined$map$1(0);
        tutorialSchedulerInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine;
        VarHandle.storeStoreFence();
        this.tutorialTypeUpdates = FlowKt.drop(tutorialSchedulerInteractor$special$$inlined$map$1);
        this.commandTutorials = StateFlowKt.MutableStateFlow(TutorialType.NONE);
        ChannelLimitedFlowMerge channelLimitedFlowMergeMerge = FlowKt.merge(safeFlowFlow, safeFlowFlow2);
        TutorialSchedulerInteractor$special$$inlined$map$2 tutorialSchedulerInteractor$special$$inlined$map$2 = new TutorialSchedulerInteractor$special$$inlined$map$2();
        tutorialSchedulerInteractor$special$$inlined$map$2.$this_unsafeTransform$inlined = channelLimitedFlowMergeMerge;
        tutorialSchedulerInteractor$special$$inlined$map$2.this$0 = this;
        VarHandle.storeStoreFence();
        this.tutorials = tutorialSchedulerInteractor$special$$inlined$map$2;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object access$resolveTutorialType(com.android.systemui.inputdevice.tutorial.domain.interactor.TutorialSchedulerInteractor r8, com.android.systemui.inputdevice.tutorial.data.repository.DeviceType r9, kotlin.coroutines.jvm.internal.ContinuationImpl r10) {
        /*
            com.android.systemui.inputdevice.tutorial.data.repository.TutorialSchedulerRepository r0 = r8.repo
            boolean r1 = r10 instanceof com.android.systemui.inputdevice.tutorial.domain.interactor.TutorialSchedulerInteractor$resolveTutorialType$1
            if (r1 == 0) goto L15
            r1 = r10
            com.android.systemui.inputdevice.tutorial.domain.interactor.TutorialSchedulerInteractor$resolveTutorialType$1 r1 = (com.android.systemui.inputdevice.tutorial.domain.interactor.TutorialSchedulerInteractor$resolveTutorialType$1) r1
            int r2 = r1.label
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.label = r2
            goto L1a
        L15:
            com.android.systemui.inputdevice.tutorial.domain.interactor.TutorialSchedulerInteractor$resolveTutorialType$1 r1 = new com.android.systemui.inputdevice.tutorial.domain.interactor.TutorialSchedulerInteractor$resolveTutorialType$1
            r1.<init>(r8, r10)
        L1a:
            java.lang.Object r10 = r1.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r2 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r3 = r1.label
            r4 = 3
            r5 = 2
            r6 = 1
            if (r3 == 0) goto L56
            if (r3 == r6) goto L4e
            if (r3 == r5) goto L42
            if (r3 != r4) goto L3a
            boolean r8 = r1.Z$0
            java.lang.Object r9 = r1.L$1
            com.android.systemui.inputdevice.tutorial.data.repository.DeviceType r9 = (com.android.systemui.inputdevice.tutorial.data.repository.DeviceType) r9
            java.lang.Object r9 = r1.L$0
            com.android.systemui.inputdevice.tutorial.data.repository.DeviceType r9 = (com.android.systemui.inputdevice.tutorial.data.repository.DeviceType) r9
            kotlin.ResultKt.throwOnFailure(r10)
            goto La9
        L3a:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L42:
            java.lang.Object r8 = r1.L$1
            com.android.systemui.inputdevice.tutorial.data.repository.DeviceType r8 = (com.android.systemui.inputdevice.tutorial.data.repository.DeviceType) r8
            java.lang.Object r9 = r1.L$0
            com.android.systemui.inputdevice.tutorial.data.repository.DeviceType r9 = (com.android.systemui.inputdevice.tutorial.data.repository.DeviceType) r9
            kotlin.ResultKt.throwOnFailure(r10)
            goto L90
        L4e:
            java.lang.Object r9 = r1.L$0
            com.android.systemui.inputdevice.tutorial.data.repository.DeviceType r9 = (com.android.systemui.inputdevice.tutorial.data.repository.DeviceType) r9
            kotlin.ResultKt.throwOnFailure(r10)
            goto L64
        L56:
            kotlin.ResultKt.throwOnFailure(r10)
            r1.L$0 = r9
            r1.label = r6
            java.lang.Object r10 = r0.isNotified(r9, r1)
            if (r10 != r2) goto L64
            goto La5
        L64:
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r10 = r10.booleanValue()
            if (r10 == 0) goto L6f
            com.android.systemui.inputdevice.tutorial.domain.interactor.TutorialSchedulerInteractor$TutorialType r8 = com.android.systemui.inputdevice.tutorial.domain.interactor.TutorialSchedulerInteractor.TutorialType.NONE
            return r8
        L6f:
            com.android.systemui.inputdevice.tutorial.data.repository.DeviceType r10 = com.android.systemui.inputdevice.tutorial.data.repository.DeviceType.KEYBOARD
            if (r9 != r10) goto L75
            com.android.systemui.inputdevice.tutorial.data.repository.DeviceType r10 = com.android.systemui.inputdevice.tutorial.data.repository.DeviceType.TOUCHPAD
        L75:
            java.util.Map r8 = r8.isAnyDeviceConnected
            java.lang.Object r8 = r8.get(r10)
            r8.getClass()
            kotlinx.coroutines.flow.Flow r8 = (kotlinx.coroutines.flow.Flow) r8
            r1.L$0 = r9
            r1.L$1 = r10
            r1.label = r5
            java.lang.Object r8 = kotlinx.coroutines.flow.FlowKt.first(r1, r8)
            if (r8 != r2) goto L8d
            goto La5
        L8d:
            r7 = r10
            r10 = r8
            r8 = r7
        L90:
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r10 = r10.booleanValue()
            r1.L$0 = r9
            r3 = 0
            r1.L$1 = r3
            r1.Z$0 = r10
            r1.label = r4
            java.lang.Object r8 = r0.isNotified(r8, r1)
            if (r8 != r2) goto La6
        La5:
            return r2
        La6:
            r7 = r10
            r10 = r8
            r8 = r7
        La9:
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r10 = r10.booleanValue()
            if (r10 != 0) goto Lb6
            if (r8 == 0) goto Lb6
            com.android.systemui.inputdevice.tutorial.domain.interactor.TutorialSchedulerInteractor$TutorialType r8 = com.android.systemui.inputdevice.tutorial.domain.interactor.TutorialSchedulerInteractor.TutorialType.BOTH
            return r8
        Lb6:
            com.android.systemui.inputdevice.tutorial.data.repository.DeviceType r8 = com.android.systemui.inputdevice.tutorial.data.repository.DeviceType.KEYBOARD
            if (r9 != r8) goto Lbd
            com.android.systemui.inputdevice.tutorial.domain.interactor.TutorialSchedulerInteractor$TutorialType r8 = com.android.systemui.inputdevice.tutorial.domain.interactor.TutorialSchedulerInteractor.TutorialType.KEYBOARD
            return r8
        Lbd:
            com.android.systemui.inputdevice.tutorial.domain.interactor.TutorialSchedulerInteractor$TutorialType r8 = com.android.systemui.inputdevice.tutorial.domain.interactor.TutorialSchedulerInteractor.TutorialType.TOUCHPAD
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.inputdevice.tutorial.domain.interactor.TutorialSchedulerInteractor.access$resolveTutorialType(com.android.systemui.inputdevice.tutorial.domain.interactor.TutorialSchedulerInteractor, com.android.systemui.inputdevice.tutorial.data.repository.DeviceType, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0113 A[PHI: r1
  0x0113: PHI (r1v7 com.android.systemui.inputdevice.tutorial.data.repository.DeviceType) = 
  (r1v1 com.android.systemui.inputdevice.tutorial.data.repository.DeviceType)
  (r1v4 com.android.systemui.inputdevice.tutorial.data.repository.DeviceType)
  (r1v10 com.android.systemui.inputdevice.tutorial.data.repository.DeviceType)
 binds: [B:23:0x0088, B:31:0x010f, B:16:0x005a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x01a9 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object access$schedule(com.android.systemui.inputdevice.tutorial.domain.interactor.TutorialSchedulerInteractor r15, com.android.systemui.inputdevice.tutorial.data.repository.DeviceType r16, kotlin.coroutines.jvm.internal.ContinuationImpl r17) {
        /*
            Method dump skipped, instruction units count: 444
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.inputdevice.tutorial.domain.interactor.TutorialSchedulerInteractor.access$schedule(com.android.systemui.inputdevice.tutorial.domain.interactor.TutorialSchedulerInteractor, com.android.systemui.inputdevice.tutorial.data.repository.DeviceType, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public final void updateLaunchInfo(TutorialType tutorialType) {
        BuildersKt.launch$default(this.backgroundScope, null, null, new AnonymousClass1(tutorialType, this, null), 3);
    }
}
