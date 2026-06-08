package com.android.systemui.statusbar.data.repository;

import android.graphics.Rect;
import android.view.InsetsFlags;
import android.view.ViewDebug;
import android.view.WindowInsets;
import androidx.compose.animation.TransitionData$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import androidx.compose.foundation.gestures.ContentInViewNode$Request$$ExternalSyntheticOutline0;
import com.android.systemui.deviceentry.data.repository.DeviceEntryFaceAuthRepositoryImpl$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.CommandQueue;
import com.android.systemui.statusbar.data.model.StatusBarMode;
import com.android.systemui.statusbar.layout.BoundsPair;
import com.android.systemui.statusbar.layout.LetterboxAppearanceCalculator;
import com.android.systemui.statusbar.layout.StatusBarBoundsProvider;
import com.android.systemui.statusbar.phone.fragment.dagger.HomeStatusBarComponent;
import com.android.systemui.statusbar.phone.ongoingcall.data.repository.OngoingCallRepository;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__IndentKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StartedEagerly;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class StatusBarModePerDisplayRepositoryImpl implements StatusBarModePerDisplayRepository {
    public final StateFlowImpl _isTransientShown;
    public final StateFlowImpl _ongoingProcessRequiresStatusBarVisible;
    public final StateFlowImpl _originalStatusBarAttributes;
    public final StateFlowImpl _sampledAppearanceRegions;
    public final StateFlowImpl _statusBarBounds;
    public final CommandQueue commandQueue;
    public final StatusBarModePerDisplayRepositoryImpl$commandQueueCallback$1 commandQueueCallback;
    public final ReadonlyStateFlow isInFullscreenMode;
    public boolean isStarted;
    public final ReadonlyStateFlow isTransientShown;
    public final LetterboxAppearanceCalculator letterboxAppearanceCalculator;
    public final ReadonlyStateFlow modifiedStatusBarAttributes;
    public final ReadonlyStateFlow statusBarAppearance;
    public StatusBarBoundsProvider statusBarBoundsProvider;
    public final ReadonlyStateFlow statusBarMode;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ModifiedStatusBarAttributes {
        public int appearance;
        public List appearanceRegions;
        public boolean navbarColorManagedByIme;
        public BoundsPair statusBarBounds;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ModifiedStatusBarAttributes)) {
                return false;
            }
            ModifiedStatusBarAttributes modifiedStatusBarAttributes = (ModifiedStatusBarAttributes) obj;
            return this.appearance == modifiedStatusBarAttributes.appearance && Intrinsics.areEqual(this.appearanceRegions, modifiedStatusBarAttributes.appearanceRegions) && this.navbarColorManagedByIme == modifiedStatusBarAttributes.navbarColorManagedByIme && Intrinsics.areEqual(this.statusBarBounds, modifiedStatusBarAttributes.statusBarBounds);
        }

        public final int hashCode() {
            return this.statusBarBounds.hashCode() + TransitionData$$ExternalSyntheticOutline0.m(PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.appearanceRegions, Integer.hashCode(this.appearance) * 31, 31), 31, this.navbarColorManagedByIme);
        }

        public final String toString() {
            int i = this.appearance;
            return StringsKt__IndentKt.trimIndent("\n                ModifiedStatusBarAttributes(\n                    appearance=" + (i == 0 ? "NONE" : ViewDebug.flagsToString(InsetsFlags.class, "appearance", i)) + ",\n                    appearanceRegions=" + this.appearanceRegions + ",\n                    navbarColorManagedByIme=" + this.navbarColorManagedByIme + ",\n                    statusBarBounds=" + this.statusBarBounds + "\n                    )\n                    ");
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class StatusBarAttributes {
        public int appearance;
        public List appearanceRegions;
        public List letterboxDetails;
        public boolean navbarColorManagedByIme;
        public int requestedVisibleTypes;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof StatusBarAttributes)) {
                return false;
            }
            StatusBarAttributes statusBarAttributes = (StatusBarAttributes) obj;
            return this.appearance == statusBarAttributes.appearance && Intrinsics.areEqual(this.appearanceRegions, statusBarAttributes.appearanceRegions) && this.navbarColorManagedByIme == statusBarAttributes.navbarColorManagedByIme && this.requestedVisibleTypes == statusBarAttributes.requestedVisibleTypes && Intrinsics.areEqual(this.letterboxDetails, statusBarAttributes.letterboxDetails);
        }

        public final int hashCode() {
            return this.letterboxDetails.hashCode() + KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.requestedVisibleTypes, TransitionData$$ExternalSyntheticOutline0.m(PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.appearanceRegions, Integer.hashCode(this.appearance) * 31, 31), 31, this.navbarColorManagedByIme), 31);
        }

        public final String toString() {
            int i = this.appearance;
            return StringsKt__IndentKt.trimIndent("\n                StatusBarAttributes(\n                    appearance=" + (i == 0 ? "NONE" : ViewDebug.flagsToString(InsetsFlags.class, "appearance", i)) + ",\n                    appearanceRegions=" + this.appearanceRegions + ",\n                    navbarColorManagedByIme=" + this.navbarColorManagedByIme + ",\n                    requestedVisibleTypes=" + ContentInViewNode$Request$$ExternalSyntheticOutline0.m("[", StringsKt__StringsJVMKt.replace$default(WindowInsets.Type.toString(this.requestedVisibleTypes), " ", ", "), "]") + ",\n                    letterboxDetails=" + this.letterboxDetails + "\n                    )\n                    ");
        }
    }

    public StatusBarModePerDisplayRepositoryImpl(CoroutineScope coroutineScope, int i, CommandQueue commandQueue, LetterboxAppearanceCalculator letterboxAppearanceCalculator, OngoingCallRepository ongoingCallRepository) {
        this.commandQueue = commandQueue;
        this.letterboxAppearanceCalculator = letterboxAppearanceCalculator;
        StatusBarModePerDisplayRepositoryImpl$commandQueueCallback$1 statusBarModePerDisplayRepositoryImpl$commandQueueCallback$1 = new StatusBarModePerDisplayRepositoryImpl$commandQueueCallback$1();
        statusBarModePerDisplayRepositoryImpl$commandQueueCallback$1.this$0 = this;
        statusBarModePerDisplayRepositoryImpl$commandQueueCallback$1.$thisDisplayId = i;
        VarHandle.storeStoreFence();
        this.commandQueueCallback = statusBarModePerDisplayRepositoryImpl$commandQueueCallback$1;
        Boolean bool = Boolean.FALSE;
        StateFlowImpl stateFlowImplMutableStateFlow = StateFlowKt.MutableStateFlow(bool);
        this._isTransientShown = stateFlowImplMutableStateFlow;
        ReadonlyStateFlow readonlyStateFlow = new ReadonlyStateFlow(stateFlowImplMutableStateFlow);
        this.isTransientShown = readonlyStateFlow;
        StateFlowImpl stateFlowImplMutableStateFlow2 = StateFlowKt.MutableStateFlow(null);
        this._originalStatusBarAttributes = stateFlowImplMutableStateFlow2;
        StateFlowImpl stateFlowImplMutableStateFlow3 = StateFlowKt.MutableStateFlow(new BoundsPair(new Rect(), new Rect()));
        this._statusBarBounds = stateFlowImplMutableStateFlow3;
        StateFlowImpl stateFlowImplMutableStateFlow4 = StateFlowKt.MutableStateFlow(bool);
        this._ongoingProcessRequiresStatusBarVisible = stateFlowImplMutableStateFlow4;
        StateFlowImpl stateFlowImplMutableStateFlow5 = StateFlowKt.MutableStateFlow(EmptyList.INSTANCE);
        this._sampledAppearanceRegions = stateFlowImplMutableStateFlow5;
        StatusBarModePerDisplayRepositoryImpl$special$$inlined$map$1 statusBarModePerDisplayRepositoryImpl$special$$inlined$map$1 = new StatusBarModePerDisplayRepositoryImpl$special$$inlined$map$1(0);
        statusBarModePerDisplayRepositoryImpl$special$$inlined$map$1.$this_unsafeTransform$inlined = stateFlowImplMutableStateFlow2;
        VarHandle.storeStoreFence();
        StartedEagerly startedEagerly = SharingStarted.Companion.Eagerly;
        ReadonlyStateFlow readonlyStateFlowStateIn = FlowKt.stateIn(statusBarModePerDisplayRepositoryImpl$special$$inlined$map$1, coroutineScope, startedEagerly, bool);
        this.isInFullscreenMode = readonlyStateFlowStateIn;
        ReadonlyStateFlow readonlyStateFlowStateIn2 = FlowKt.stateIn(FlowKt.combine(stateFlowImplMutableStateFlow2, stateFlowImplMutableStateFlow3, stateFlowImplMutableStateFlow5, new StatusBarModePerDisplayRepositoryImpl$modifiedStatusBarAttributes$1(this, null)), coroutineScope, startedEagerly, null);
        this.modifiedStatusBarAttributes = readonlyStateFlowStateIn2;
        ReadonlyStateFlow readonlyStateFlowStateIn3 = FlowKt.stateIn(FlowKt.combine(readonlyStateFlowStateIn2, readonlyStateFlow, readonlyStateFlowStateIn, ongoingCallRepository.ongoingCallState, stateFlowImplMutableStateFlow4, new StatusBarModePerDisplayRepositoryImpl$statusBarAppearance$1(this, null)), coroutineScope, startedEagerly, null);
        this.statusBarAppearance = readonlyStateFlowStateIn3;
        StatusBarModePerDisplayRepositoryImpl$special$$inlined$map$1 statusBarModePerDisplayRepositoryImpl$special$$inlined$map$12 = new StatusBarModePerDisplayRepositoryImpl$special$$inlined$map$1(1);
        statusBarModePerDisplayRepositoryImpl$special$$inlined$map$12.$this_unsafeTransform$inlined = readonlyStateFlowStateIn3;
        VarHandle.storeStoreFence();
        this.statusBarMode = FlowKt.stateIn(statusBarModePerDisplayRepositoryImpl$special$$inlined$map$12, coroutineScope, startedEagerly, StatusBarMode.TRANSPARENT);
    }

    @Override // com.android.systemui.CoreStartable, com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.println(String.valueOf(this._originalStatusBarAttributes.getValue()));
        printWriter.println(String.valueOf(this.modifiedStatusBarAttributes.$$delegate_0.getValue()));
        DeviceEntryFaceAuthRepositoryImpl$$ExternalSyntheticOutline0.m("statusBarMode: ", this.statusBarMode.$$delegate_0.getValue(), printWriter);
    }

    @Override // com.android.systemui.statusbar.core.StatusBarInitializer.StatusBarViewLifecycleListener
    public final void onStatusBarViewInitialized(HomeStatusBarComponent homeStatusBarComponent) {
        StatusBarBoundsProvider statusBarBoundsProvider;
        StatusBarBoundsProvider boundsProvider = homeStatusBarComponent.getBoundsProvider();
        this.statusBarBoundsProvider = boundsProvider;
        StatusBarModePerDisplayRepositoryImpl$onStatusBarViewInitialized$listener$1 statusBarModePerDisplayRepositoryImpl$onStatusBarViewInitialized$listener$1 = new StatusBarModePerDisplayRepositoryImpl$onStatusBarViewInitialized$listener$1();
        statusBarModePerDisplayRepositoryImpl$onStatusBarViewInitialized$listener$1.this$0 = this;
        VarHandle.storeStoreFence();
        if (boundsProvider != null) {
            boundsProvider.changeListeners.addIfAbsent(statusBarModePerDisplayRepositoryImpl$onStatusBarViewInitialized$listener$1);
            this._statusBarBounds.setValue(boundsProvider.previousBounds);
        }
        if (!this.isStarted || (statusBarBoundsProvider = this.statusBarBoundsProvider) == null) {
            return;
        }
        statusBarBoundsProvider.start();
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        this.isStarted = true;
        StatusBarBoundsProvider statusBarBoundsProvider = this.statusBarBoundsProvider;
        if (statusBarBoundsProvider != null) {
            statusBarBoundsProvider.start();
        }
        this.commandQueue.addCallback((CommandQueue.Callbacks) this.commandQueueCallback);
    }
}
