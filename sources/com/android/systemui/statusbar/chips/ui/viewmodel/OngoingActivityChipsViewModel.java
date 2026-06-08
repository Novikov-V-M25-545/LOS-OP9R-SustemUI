package com.android.systemui.statusbar.chips.ui.viewmodel;

import android.graphics.RectF;
import com.android.systemui.display.domain.interactor.DisplayStateInteractor;
import com.android.systemui.display.domain.interactor.DisplayStateInteractorImpl;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.statusbar.chips.call.ui.viewmodel.CallChipViewModel;
import com.android.systemui.statusbar.chips.casttootherdevice.ui.viewmodel.CastToOtherDeviceChipViewModel;
import com.android.systemui.statusbar.chips.notification.ui.viewmodel.NotifChipsViewModel;
import com.android.systemui.statusbar.chips.screenrecord.ui.viewmodel.ScreenRecordChipViewModel;
import com.android.systemui.statusbar.chips.sharetoapp.ui.viewmodel.ShareToAppChipViewModel;
import com.android.systemui.statusbar.chips.ui.model.MultipleOngoingActivityChipsModel;
import com.android.systemui.statusbar.chips.ui.model.MultipleOngoingActivityChipsModelLegacy;
import com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel;
import java.lang.invoke.VarHandle;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.MapsKt;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SafeFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StartedLazily;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class OngoingActivityChipsViewModel {
    public final OngoingActivityChipsViewModel$special$$inlined$map$7 activeChips;
    public final StateFlowImpl chipBounds;
    public final ReadonlyStateFlow chips;
    public final ReadonlyStateFlow chipsLegacy;
    public final ReadonlyStateFlow incomingChipBundle;
    public final OngoingActivityChipsViewModel$special$$inlined$map$1 internalChip;
    public final FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 internalChips;
    public final LogBuffer logger;
    public final RectF placeholderChipBounds;
    public final ReadonlyStateFlow primaryChip;
    public final FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 unrefinedChips;
    public final OngoingActivityChipsViewModel$special$$inlined$map$7 visibleChipKeys;
    public final Flow visibleChipsWithBounds;
    public static final String TAG = StringsKt.padEnd$default(20, "ChipsViewModel");
    public static final InternalChipModel.Inactive DEFAULT_INTERNAL_INACTIVE_MODEL = new InternalChipModel.Inactive(new OngoingActivityChipModel.Inactive(3), new OngoingActivityChipModel.Inactive(3), new OngoingActivityChipModel.Inactive(3), new OngoingActivityChipModel.Inactive(3), new OngoingActivityChipModel.Inactive(3));

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ChipBundle {
        public final OngoingActivityChipModel call;
        public final OngoingActivityChipModel castToOtherDevice;
        public final List notifs;
        public final OngoingActivityChipModel screenRecord;
        public final OngoingActivityChipModel shareToApp;

        public ChipBundle(OngoingActivityChipModel ongoingActivityChipModel, OngoingActivityChipModel ongoingActivityChipModel2, OngoingActivityChipModel ongoingActivityChipModel3, OngoingActivityChipModel ongoingActivityChipModel4, List list) {
            this.screenRecord = ongoingActivityChipModel;
            this.shareToApp = ongoingActivityChipModel2;
            this.castToOtherDevice = ongoingActivityChipModel3;
            this.call = ongoingActivityChipModel4;
            this.notifs = list;
        }

        public static ChipBundle copy$default(ChipBundle chipBundle, OngoingActivityChipModel.Inactive inactive, OngoingActivityChipModel.Inactive inactive2, OngoingActivityChipModel.Inactive inactive3, OngoingActivityChipModel.Inactive inactive4, List list, int i) {
            OngoingActivityChipModel ongoingActivityChipModel = inactive;
            if ((i & 1) != 0) {
                ongoingActivityChipModel = chipBundle.screenRecord;
            }
            OngoingActivityChipModel ongoingActivityChipModel2 = ongoingActivityChipModel;
            OngoingActivityChipModel ongoingActivityChipModel3 = inactive2;
            if ((i & 2) != 0) {
                ongoingActivityChipModel3 = chipBundle.shareToApp;
            }
            OngoingActivityChipModel ongoingActivityChipModel4 = ongoingActivityChipModel3;
            OngoingActivityChipModel ongoingActivityChipModel5 = inactive3;
            if ((i & 4) != 0) {
                ongoingActivityChipModel5 = chipBundle.castToOtherDevice;
            }
            OngoingActivityChipModel ongoingActivityChipModel6 = ongoingActivityChipModel5;
            OngoingActivityChipModel ongoingActivityChipModel7 = inactive4;
            if ((i & 8) != 0) {
                ongoingActivityChipModel7 = chipBundle.call;
            }
            OngoingActivityChipModel ongoingActivityChipModel8 = ongoingActivityChipModel7;
            if ((i & 16) != 0) {
                list = chipBundle.notifs;
            }
            chipBundle.getClass();
            return new ChipBundle(ongoingActivityChipModel2, ongoingActivityChipModel4, ongoingActivityChipModel6, ongoingActivityChipModel8, list);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ChipBundle)) {
                return false;
            }
            ChipBundle chipBundle = (ChipBundle) obj;
            return Intrinsics.areEqual(this.screenRecord, chipBundle.screenRecord) && Intrinsics.areEqual(this.shareToApp, chipBundle.shareToApp) && Intrinsics.areEqual(this.castToOtherDevice, chipBundle.castToOtherDevice) && Intrinsics.areEqual(this.call, chipBundle.call) && Intrinsics.areEqual(this.notifs, chipBundle.notifs);
        }

        public final int hashCode() {
            return this.notifs.hashCode() + ((this.call.hashCode() + ((this.castToOtherDevice.hashCode() + ((this.shareToApp.hashCode() + (this.screenRecord.hashCode() * 31)) * 31)) * 31)) * 31);
        }

        public final String toString() {
            return "ChipBundle(screenRecord=" + this.screenRecord + ", shareToApp=" + this.shareToApp + ", castToOtherDevice=" + this.castToOtherDevice + ", call=" + this.call + ", notifs=" + this.notifs + ")";
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class ChipType {
        public static final /* synthetic */ ChipType[] $VALUES;
        public static final ChipType Call;
        public static final ChipType CastToOtherDevice;
        public static final ChipType Notification;
        public static final ChipType ScreenRecord;
        public static final ChipType ShareToApp;

        static {
            ChipType chipType = new ChipType("ScreenRecord", 0);
            ScreenRecord = chipType;
            ChipType chipType2 = new ChipType("ShareToApp", 1);
            ShareToApp = chipType2;
            ChipType chipType3 = new ChipType("CastToOtherDevice", 2);
            CastToOtherDevice = chipType3;
            ChipType chipType4 = new ChipType("Call", 3);
            Call = chipType4;
            ChipType chipType5 = new ChipType("Notification", 4);
            Notification = chipType5;
            ChipType[] chipTypeArr = {chipType, chipType2, chipType3, chipType4, chipType5};
            $VALUES = chipTypeArr;
            EnumEntriesKt.enumEntries(chipTypeArr);
        }

        public static ChipType valueOf(String str) {
            return (ChipType) Enum.valueOf(ChipType.class, str);
        }

        public static ChipType[] values() {
            return (ChipType[]) $VALUES.clone();
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface InternalChipModel {

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class Active implements InternalChipModel {
            public final OngoingActivityChipModel.Active model;
            public final ChipType type;

            public Active(ChipType chipType, OngoingActivityChipModel.Active active) {
                this.type = chipType;
                this.model = active;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Active)) {
                    return false;
                }
                Active active = (Active) obj;
                return this.type == active.type && Intrinsics.areEqual(this.model, active.model);
            }

            public final int hashCode() {
                return this.model.hashCode() + (this.type.hashCode() * 31);
            }

            public final String toString() {
                return "Active(type=" + this.type + ", model=" + this.model + ")";
            }
        }

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class Inactive implements InternalChipModel {
            public final OngoingActivityChipModel.Inactive call;
            public final OngoingActivityChipModel.Inactive castToOtherDevice;
            public final OngoingActivityChipModel.Inactive notifs;
            public final OngoingActivityChipModel.Inactive screenRecord;
            public final OngoingActivityChipModel.Inactive shareToApp;

            public Inactive(OngoingActivityChipModel.Inactive inactive, OngoingActivityChipModel.Inactive inactive2, OngoingActivityChipModel.Inactive inactive3, OngoingActivityChipModel.Inactive inactive4, OngoingActivityChipModel.Inactive inactive5) {
                this.screenRecord = inactive;
                this.shareToApp = inactive2;
                this.castToOtherDevice = inactive3;
                this.call = inactive4;
                this.notifs = inactive5;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Inactive)) {
                    return false;
                }
                Inactive inactive = (Inactive) obj;
                return Intrinsics.areEqual(this.screenRecord, inactive.screenRecord) && Intrinsics.areEqual(this.shareToApp, inactive.shareToApp) && Intrinsics.areEqual(this.castToOtherDevice, inactive.castToOtherDevice) && Intrinsics.areEqual(this.call, inactive.call) && Intrinsics.areEqual(this.notifs, inactive.notifs);
            }

            public final int hashCode() {
                return this.notifs.hashCode() + ((this.call.hashCode() + ((this.castToOtherDevice.hashCode() + ((this.shareToApp.hashCode() + (this.screenRecord.hashCode() * 31)) * 31)) * 31)) * 31);
            }

            public final String toString() {
                return "Inactive(screenRecord=" + this.screenRecord + ", shareToApp=" + this.shareToApp + ", castToOtherDevice=" + this.castToOtherDevice + ", call=" + this.call + ", notifs=" + this.notifs + ")";
            }
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class InternalMultipleOngoingActivityChipsModel {
        public final InternalChipModel primary;
        public final InternalChipModel secondary;

        public InternalMultipleOngoingActivityChipsModel(InternalChipModel internalChipModel, InternalChipModel internalChipModel2) {
            this.primary = internalChipModel;
            this.secondary = internalChipModel2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof InternalMultipleOngoingActivityChipsModel)) {
                return false;
            }
            InternalMultipleOngoingActivityChipsModel internalMultipleOngoingActivityChipsModel = (InternalMultipleOngoingActivityChipsModel) obj;
            return Intrinsics.areEqual(this.primary, internalMultipleOngoingActivityChipsModel.primary) && Intrinsics.areEqual(this.secondary, internalMultipleOngoingActivityChipsModel.secondary);
        }

        public final int hashCode() {
            return this.secondary.hashCode() + (this.primary.hashCode() * 31);
        }

        public final String toString() {
            return "InternalMultipleOngoingActivityChipsModel(primary=" + this.primary + ", secondary=" + this.secondary + ")";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class MostImportantChipResult {
        public final InternalChipModel mostImportantChip;
        public final ChipBundle remainingChips;

        public MostImportantChipResult(InternalChipModel internalChipModel, ChipBundle chipBundle) {
            this.mostImportantChip = internalChipModel;
            this.remainingChips = chipBundle;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MostImportantChipResult)) {
                return false;
            }
            MostImportantChipResult mostImportantChipResult = (MostImportantChipResult) obj;
            return Intrinsics.areEqual(this.mostImportantChip, mostImportantChipResult.mostImportantChip) && Intrinsics.areEqual(this.remainingChips, mostImportantChipResult.remainingChips);
        }

        public final int hashCode() {
            return this.remainingChips.hashCode() + (this.mostImportantChip.hashCode() * 31);
        }

        public final String toString() {
            return "MostImportantChipResult(mostImportantChip=" + this.mostImportantChip + ", remainingChips=" + this.remainingChips + ")";
        }
    }

    public OngoingActivityChipsViewModel(CoroutineScope coroutineScope, ScreenRecordChipViewModel screenRecordChipViewModel, ShareToAppChipViewModel shareToAppChipViewModel, CastToOtherDeviceChipViewModel castToOtherDeviceChipViewModel, CallChipViewModel callChipViewModel, NotifChipsViewModel notifChipsViewModel, DisplayStateInteractor displayStateInteractor, LogBuffer logBuffer) {
        Set set = Collections.EMPTY_SET;
        this.logger = logBuffer;
        FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1 flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1Combine = FlowKt.combine(screenRecordChipViewModel.chip, shareToAppChipViewModel.chip, castToOtherDeviceChipViewModel.chip, callChipViewModel.chip, notifChipsViewModel.chips, new OngoingActivityChipsViewModel$incomingChipBundle$1(this, null));
        ChipBundle chipBundle = new ChipBundle(new OngoingActivityChipModel.Inactive(3), new OngoingActivityChipModel.Inactive(3), new OngoingActivityChipModel.Inactive(3), new OngoingActivityChipModel.Inactive(3), EmptyList.INSTANCE);
        StartedLazily startedLazily = SharingStarted.Companion.Lazily;
        ReadonlyStateFlow readonlyStateFlowStateIn = FlowKt.stateIn(flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1Combine, coroutineScope, startedLazily, chipBundle);
        this.incomingChipBundle = readonlyStateFlowStateIn;
        int i = 0;
        OngoingActivityChipsViewModel$special$$inlined$map$1 ongoingActivityChipsViewModel$special$$inlined$map$1 = new OngoingActivityChipsViewModel$special$$inlined$map$1(i);
        ongoingActivityChipsViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = readonlyStateFlowStateIn;
        ongoingActivityChipsViewModel$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.internalChip = ongoingActivityChipsViewModel$special$$inlined$map$1;
        SafeFlow safeFlowPairwise = com.android.systemui.util.kotlin.FlowKt.pairwise(ongoingActivityChipsViewModel$special$$inlined$map$1, DEFAULT_INTERNAL_INACTIVE_MODEL);
        OngoingActivityChipsViewModel$special$$inlined$map$2 ongoingActivityChipsViewModel$special$$inlined$map$2 = new OngoingActivityChipsViewModel$special$$inlined$map$2(i);
        ongoingActivityChipsViewModel$special$$inlined$map$2.$this_unsafeTransform$inlined = safeFlowPairwise;
        ongoingActivityChipsViewModel$special$$inlined$map$2.this$0 = this;
        VarHandle.storeStoreFence();
        this.primaryChip = FlowKt.stateIn(ongoingActivityChipsViewModel$special$$inlined$map$2, coroutineScope, startedLazily, new OngoingActivityChipModel.Inactive(3));
        DisplayStateInteractorImpl displayStateInteractorImpl = (DisplayStateInteractorImpl) displayStateInteractor;
        this.internalChips = FlowKt.flowCombine(readonlyStateFlowStateIn, displayStateInteractorImpl.isWideScreen, new OngoingActivityChipsViewModel$internalChips$1(this, null));
        int i2 = 1;
        OngoingActivityChipsViewModel$special$$inlined$map$1 ongoingActivityChipsViewModel$special$$inlined$map$12 = new OngoingActivityChipsViewModel$special$$inlined$map$1(i2);
        ongoingActivityChipsViewModel$special$$inlined$map$12.$this_unsafeTransform$inlined = readonlyStateFlowStateIn;
        ongoingActivityChipsViewModel$special$$inlined$map$12.this$0 = this;
        VarHandle.storeStoreFence();
        FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine = FlowKt.flowCombine(ongoingActivityChipsViewModel$special$$inlined$map$12, displayStateInteractorImpl.isWideScreen, new OngoingActivityChipsViewModel$unrefinedChips$2(this, null));
        this.unrefinedChips = flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine;
        OngoingActivityChipsViewModel$special$$inlined$map$2 ongoingActivityChipsViewModel$special$$inlined$map$22 = new OngoingActivityChipsViewModel$special$$inlined$map$2(2);
        ongoingActivityChipsViewModel$special$$inlined$map$22.$this_unsafeTransform$inlined = flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine;
        ongoingActivityChipsViewModel$special$$inlined$map$22.this$0 = this;
        VarHandle.storeStoreFence();
        ReadonlyStateFlow readonlyStateFlowStateIn2 = FlowKt.stateIn(ongoingActivityChipsViewModel$special$$inlined$map$22, coroutineScope, startedLazily, new MultipleOngoingActivityChipsModel());
        this.chips = readonlyStateFlowStateIn2;
        this.chipsLegacy = new ReadonlyStateFlow(StateFlowKt.MutableStateFlow(new MultipleOngoingActivityChipsModelLegacy(new OngoingActivityChipModel.Inactive(3), new OngoingActivityChipModel.Inactive(3))));
        OngoingActivityChipsViewModel$special$$inlined$map$7 ongoingActivityChipsViewModel$special$$inlined$map$7 = new OngoingActivityChipsViewModel$special$$inlined$map$7(i);
        ongoingActivityChipsViewModel$special$$inlined$map$7.$this_unsafeTransform$inlined = readonlyStateFlowStateIn2;
        VarHandle.storeStoreFence();
        this.activeChips = ongoingActivityChipsViewModel$special$$inlined$map$7;
        this.chipBounds = StateFlowKt.MutableStateFlow(MapsKt.emptyMap());
        OngoingActivityChipsViewModel$special$$inlined$map$7 ongoingActivityChipsViewModel$special$$inlined$map$72 = new OngoingActivityChipsViewModel$special$$inlined$map$7(i2);
        ongoingActivityChipsViewModel$special$$inlined$map$72.$this_unsafeTransform$inlined = ongoingActivityChipsViewModel$special$$inlined$map$7;
        VarHandle.storeStoreFence();
        this.visibleChipKeys = ongoingActivityChipsViewModel$special$$inlined$map$72;
        this.placeholderChipBounds = new RectF();
        OngoingActivityChipsViewModel$special$$inlined$map$2 ongoingActivityChipsViewModel$special$$inlined$map$23 = new OngoingActivityChipsViewModel$special$$inlined$map$2(i2);
        ongoingActivityChipsViewModel$special$$inlined$map$23.$this_unsafeTransform$inlined = ongoingActivityChipsViewModel$special$$inlined$map$72;
        ongoingActivityChipsViewModel$special$$inlined$map$23.this$0 = this;
        VarHandle.storeStoreFence();
        this.visibleChipsWithBounds = FlowKt.distinctUntilChanged(ongoingActivityChipsViewModel$special$$inlined$map$23);
    }

    public static final MostImportantChipResult access$pickMostImportantChip(OngoingActivityChipsViewModel ongoingActivityChipsViewModel, ChipBundle chipBundle) {
        ongoingActivityChipsViewModel.getClass();
        OngoingActivityChipModel ongoingActivityChipModel = chipBundle.screenRecord;
        OngoingActivityChipModel ongoingActivityChipModel2 = chipBundle.call;
        OngoingActivityChipModel ongoingActivityChipModel3 = chipBundle.castToOtherDevice;
        OngoingActivityChipModel ongoingActivityChipModel4 = chipBundle.shareToApp;
        if (ongoingActivityChipModel instanceof OngoingActivityChipModel.Active) {
            return new MostImportantChipResult(new InternalChipModel.Active(ChipType.ScreenRecord, (OngoingActivityChipModel.Active) ongoingActivityChipModel), ChipBundle.copy$default(chipBundle, new OngoingActivityChipModel.Inactive(3), new OngoingActivityChipModel.Inactive(3), null, null, null, 28));
        }
        if (ongoingActivityChipModel4 instanceof OngoingActivityChipModel.Active) {
            return new MostImportantChipResult(new InternalChipModel.Active(ChipType.ShareToApp, (OngoingActivityChipModel.Active) ongoingActivityChipModel4), ChipBundle.copy$default(chipBundle, null, new OngoingActivityChipModel.Inactive(3), null, null, null, 29));
        }
        if (ongoingActivityChipModel3 instanceof OngoingActivityChipModel.Active) {
            return new MostImportantChipResult(new InternalChipModel.Active(ChipType.CastToOtherDevice, (OngoingActivityChipModel.Active) ongoingActivityChipModel3), ChipBundle.copy$default(chipBundle, null, null, new OngoingActivityChipModel.Inactive(3), null, null, 27));
        }
        if (ongoingActivityChipModel2 instanceof OngoingActivityChipModel.Active) {
            return new MostImportantChipResult(new InternalChipModel.Active(ChipType.Call, (OngoingActivityChipModel.Active) ongoingActivityChipModel2), ChipBundle.copy$default(chipBundle, null, null, null, new OngoingActivityChipModel.Inactive(3), null, 23));
        }
        if (!chipBundle.notifs.isEmpty()) {
            InternalChipModel.Active active = new InternalChipModel.Active(ChipType.Notification, (OngoingActivityChipModel.Active) CollectionsKt.first(chipBundle.notifs));
            List list = chipBundle.notifs;
            return new MostImportantChipResult(active, ChipBundle.copy$default(chipBundle, null, null, null, null, list.subList(1, list.size()), 15));
        }
        if (!(ongoingActivityChipModel instanceof OngoingActivityChipModel.Inactive)) {
            throw new IllegalStateException("Check failed.");
        }
        if (!(ongoingActivityChipModel4 instanceof OngoingActivityChipModel.Inactive)) {
            throw new IllegalStateException("Check failed.");
        }
        if (!(ongoingActivityChipModel3 instanceof OngoingActivityChipModel.Inactive)) {
            throw new IllegalStateException("Check failed.");
        }
        if (!(ongoingActivityChipModel2 instanceof OngoingActivityChipModel.Inactive)) {
            throw new IllegalStateException("Check failed.");
        }
        if (chipBundle.notifs.isEmpty()) {
            return new MostImportantChipResult(new InternalChipModel.Inactive((OngoingActivityChipModel.Inactive) ongoingActivityChipModel, (OngoingActivityChipModel.Inactive) ongoingActivityChipModel4, (OngoingActivityChipModel.Inactive) ongoingActivityChipModel3, (OngoingActivityChipModel.Inactive) ongoingActivityChipModel2, new OngoingActivityChipModel.Inactive(3)), chipBundle);
        }
        throw new IllegalStateException("Check failed.");
    }

    public static boolean shouldSquish(OngoingActivityChipModel.Active active) {
        if (active.icon == null) {
            return false;
        }
        OngoingActivityChipModel.Content content = active.content;
        if ((content instanceof OngoingActivityChipModel.Content.IconOnly) || (content instanceof OngoingActivityChipModel.Content.Countdown)) {
            return false;
        }
        if ((content instanceof OngoingActivityChipModel.Content.Timer) || (content instanceof OngoingActivityChipModel.Content.ShortTimeDelta) || (content instanceof OngoingActivityChipModel.Content.Text)) {
            return true;
        }
        throw new NoWhenBranchMatchedException();
    }
}
