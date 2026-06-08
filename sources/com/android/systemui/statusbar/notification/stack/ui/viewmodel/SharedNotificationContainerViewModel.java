package com.android.systemui.statusbar.notification.stack.ui.viewmodel;

import android.content.Context;
import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.FixedIntInsets$$ExternalSyntheticOutline0;
import androidx.compose.material3.DefaultSingleRowTopAppBarOverride$$ExternalSyntheticLambda3;
import androidx.compose.runtime.ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0;
import androidx.viewpager.widget.ViewPager$$ExternalSyntheticOutline0;
import com.android.app.tracing.coroutines.flow.FlowExtKt;
import com.android.compose.animation.scene.ContentKey;
import com.android.compose.animation.scene.OverlayKey;
import com.android.compose.animation.scene.SceneKey;
import com.android.systemui.bouncer.domain.interactor.BouncerInteractor;
import com.android.systemui.communal.domain.interactor.CommunalInteractor;
import com.android.systemui.communal.domain.interactor.CommunalSceneInteractor;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor;
import com.android.systemui.keyguard.shared.model.Edge;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.keyguard.ui.KeyguardTransitionAnimationFlow;
import com.android.systemui.keyguard.ui.KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1;
import com.android.systemui.keyguard.ui.transitions.PrimaryBouncerTransition;
import com.android.systemui.keyguard.ui.viewmodel.AlternateBouncerToGoneTransitionViewModel;
import com.android.systemui.keyguard.ui.viewmodel.AlternateBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda4;
import com.android.systemui.keyguard.ui.viewmodel.AlternateBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda5;
import com.android.systemui.keyguard.ui.viewmodel.AlternateBouncerToPrimaryBouncerTransitionViewModel;
import com.android.systemui.keyguard.ui.viewmodel.AodBurnInViewModel;
import com.android.systemui.keyguard.ui.viewmodel.AodToGlanceableHubTransitionViewModel;
import com.android.systemui.keyguard.ui.viewmodel.AodToGoneTransitionViewModel;
import com.android.systemui.keyguard.ui.viewmodel.AodToGoneTransitionViewModel$$ExternalSyntheticLambda0;
import com.android.systemui.keyguard.ui.viewmodel.AodToGoneTransitionViewModel$$ExternalSyntheticLambda1;
import com.android.systemui.keyguard.ui.viewmodel.AodToLockscreenTransitionViewModel;
import com.android.systemui.keyguard.ui.viewmodel.AodToOccludedTransitionViewModel;
import com.android.systemui.keyguard.ui.viewmodel.AodToPrimaryBouncerTransitionViewModel;
import com.android.systemui.keyguard.ui.viewmodel.DozingToGlanceableHubTransitionViewModel;
import com.android.systemui.keyguard.ui.viewmodel.DozingToLockscreenTransitionViewModel;
import com.android.systemui.keyguard.ui.viewmodel.DozingToOccludedTransitionViewModel;
import com.android.systemui.keyguard.ui.viewmodel.DozingToPrimaryBouncerTransitionViewModel;
import com.android.systemui.keyguard.ui.viewmodel.DreamingToLockscreenTransitionViewModel;
import com.android.systemui.keyguard.ui.viewmodel.GlanceableHubToAodTransitionViewModel;
import com.android.systemui.keyguard.ui.viewmodel.GlanceableHubToLockscreenTransitionViewModel;
import com.android.systemui.keyguard.ui.viewmodel.GoneToAodTransitionViewModel;
import com.android.systemui.keyguard.ui.viewmodel.GoneToDozingTransitionViewModel;
import com.android.systemui.keyguard.ui.viewmodel.GoneToDreamingTransitionViewModel;
import com.android.systemui.keyguard.ui.viewmodel.GoneToLockscreenTransitionViewModel;
import com.android.systemui.keyguard.ui.viewmodel.LockscreenToDreamingTransitionViewModel;
import com.android.systemui.keyguard.ui.viewmodel.LockscreenToGlanceableHubTransitionViewModel;
import com.android.systemui.keyguard.ui.viewmodel.LockscreenToGoneTransitionViewModel;
import com.android.systemui.keyguard.ui.viewmodel.LockscreenToGoneTransitionViewModel$$ExternalSyntheticLambda2;
import com.android.systemui.keyguard.ui.viewmodel.LockscreenToGoneTransitionViewModel$$ExternalSyntheticLambda3;
import com.android.systemui.keyguard.ui.viewmodel.LockscreenToOccludedTransitionViewModel;
import com.android.systemui.keyguard.ui.viewmodel.LockscreenToPrimaryBouncerTransitionViewModel;
import com.android.systemui.keyguard.ui.viewmodel.OccludedToAodTransitionViewModel;
import com.android.systemui.keyguard.ui.viewmodel.OccludedToGoneTransitionViewModel;
import com.android.systemui.keyguard.ui.viewmodel.OccludedToGoneTransitionViewModel$$ExternalSyntheticLambda0;
import com.android.systemui.keyguard.ui.viewmodel.OccludedToGoneTransitionViewModel$$ExternalSyntheticLambda1;
import com.android.systemui.keyguard.ui.viewmodel.OccludedToGoneTransitionViewModel$$ExternalSyntheticLambda2;
import com.android.systemui.keyguard.ui.viewmodel.OccludedToLockscreenTransitionViewModel;
import com.android.systemui.keyguard.ui.viewmodel.OffToLockscreenTransitionViewModel;
import com.android.systemui.keyguard.ui.viewmodel.PrimaryBouncerToGoneTransitionViewModel;
import com.android.systemui.keyguard.ui.viewmodel.PrimaryBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda6;
import com.android.systemui.keyguard.ui.viewmodel.PrimaryBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda7;
import com.android.systemui.keyguard.ui.viewmodel.PrimaryBouncerToLockscreenTransitionViewModel;
import com.android.systemui.keyguard.ui.viewmodel.ViewStateAccessor;
import com.android.systemui.media.controls.domain.pipeline.MediaDataManager;
import com.android.systemui.scene.domain.interactor.SceneInteractor;
import com.android.systemui.scene.shared.model.Overlays;
import com.android.systemui.scene.shared.model.Scenes;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.shade.domain.interactor.ShadeInteractorImpl;
import com.android.systemui.statusbar.notification.domain.interactor.ActiveNotificationsInteractor;
import com.android.systemui.statusbar.notification.stack.domain.interactor.SharedNotificationContainerInteractor;
import com.android.systemui.statusbar.notification.stack.ui.viewbinder.SharedNotificationContainerBinder$$ExternalSyntheticLambda0;
import com.android.systemui.statusbar.notification.stack.ui.viewbinder.SharedNotificationContainerBinder$$ExternalSyntheticLambda2;
import com.android.systemui.util.kotlin.BooleanFlowOperators;
import com.android.systemui.util.kotlin.FlowDumperImpl;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import com.android.systemui.utils.coroutines.flow.LatestConflatedKt;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Triple;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$FloatRef;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.EmptyFlow;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SafeFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StartedEagerly;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SharedNotificationContainerViewModel extends FlowDumperImpl {
    public final ActiveNotificationsInteractor activeNotificationsInteractor;
    public final SafeFlow alphaForShadeAndQsExpansion;
    public final AlternateBouncerToGoneTransitionViewModel alternateBouncerToGoneTransitionViewModel;
    public final AlternateBouncerToPrimaryBouncerTransitionViewModel alternateBouncerToPrimaryBouncerTransitionViewModel;
    public final AodToGlanceableHubTransitionViewModel aodToGlanceableHubTransitionViewModel;
    public final AodToGoneTransitionViewModel aodToGoneTransitionViewModel;
    public final AodToLockscreenTransitionViewModel aodToLockscreenTransitionViewModel;
    public final AodToOccludedTransitionViewModel aodToOccludedTransitionViewModel;
    public final AodToPrimaryBouncerTransitionViewModel aodToPrimaryBouncerTransitionViewModel;
    public final SafeFlow availableHeight;
    public final SafeFlow blurRadius;
    public final BouncerInteractor bouncerInteractor;
    public final Lazy bounds$delegate;
    public final CommunalSceneInteractor communalSceneInteractor;
    public final SafeFlow configurationBasedDimensions;
    public final Context context;
    public final DozingToLockscreenTransitionViewModel dozingToLockscreenTransitionViewModel;
    public final DozingToOccludedTransitionViewModel dozingToOccludedTransitionViewModel;
    public final DozingToPrimaryBouncerTransitionViewModel dozingToPrimaryBouncerTransitionViewModel;
    public final DreamingToLockscreenTransitionViewModel dreamingToLockscreenTransitionViewModel;
    public final SafeFlow glanceableHubAlpha;
    public final GlanceableHubToAodTransitionViewModel glanceableHubToAodTransitionViewModel;
    public final GlanceableHubToLockscreenTransitionViewModel glanceableHubToLockscreenTransitionViewModel;
    public final GoneToAodTransitionViewModel goneToAodTransitionViewModel;
    public final GoneToDozingTransitionViewModel goneToDozingTransitionViewModel;
    public final GoneToDreamingTransitionViewModel goneToDreamingTransitionViewModel;
    public final GoneToLockscreenTransitionViewModel goneToLockscreenTransitionViewModel;
    public final SharedNotificationContainerInteractor interactor;
    public final ReadonlyStateFlow isAnyExpanded;
    public final ReadonlyStateFlow isDreamingWithoutShade;
    public final SafeFlow isOnGlanceableHub;
    public final ReadonlyStateFlow isOnGlanceableHubWithoutShade;
    public final ReadonlyStateFlow isOnLockscreen;
    public final ReadonlyStateFlow isOnLockscreenWithoutShade;
    public final SafeFlow isShadeLocked;
    public final KeyguardInteractor keyguardInteractor;
    public final KeyguardTransitionInteractor keyguardTransitionInteractor;
    public final LockscreenToDreamingTransitionViewModel lockscreenToDreamingTransitionViewModel;
    public final LockscreenToGlanceableHubTransitionViewModel lockscreenToGlanceableHubTransitionViewModel;
    public final LockscreenToGoneTransitionViewModel lockscreenToGoneTransitionViewModel;
    public final LockscreenToOccludedTransitionViewModel lockscreenToOccludedTransitionViewModel;
    public final LockscreenToPrimaryBouncerTransitionViewModel lockscreenToPrimaryBouncerTransitionViewModel;
    public final MediaDataManager mediaDataManager;
    public final OccludedToAodTransitionViewModel occludedToAodTransitionViewModel;
    public final OccludedToGoneTransitionViewModel occludedToGoneTransitionViewModel;
    public final OccludedToLockscreenTransitionViewModel occludedToLockscreenTransitionViewModel;
    public final OffToLockscreenTransitionViewModel offToLockscreenTransitionViewModel;
    public final SafeFlow paddingTopDimen;
    public final ReadonlyStateFlow panelAlpha;
    public final PrimaryBouncerToGoneTransitionViewModel primaryBouncerToGoneTransitionViewModel;
    public final PrimaryBouncerToLockscreenTransitionViewModel primaryBouncerToLockscreenTransitionViewModel;
    public final ReadonlyStateFlow shadeCollapseFadeIn;
    public final ShadeInteractor shadeInteractor;
    public final SafeFlow translationX;
    public final SafeFlow translationY;
    public final SafeFlow viewScale;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ConfigurationBasedDimensions {
        public final HorizontalPosition horizontalPosition;
        public final int marginBottom;
        public final int marginEnd;
        public final int marginStart;
        public final int marginTop;

        public ConfigurationBasedDimensions(HorizontalPosition horizontalPosition, int i, int i2, int i3, int i4) {
            this.horizontalPosition = horizontalPosition;
            this.marginStart = i;
            this.marginTop = i2;
            this.marginEnd = i3;
            this.marginBottom = i4;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ConfigurationBasedDimensions)) {
                return false;
            }
            ConfigurationBasedDimensions configurationBasedDimensions = (ConfigurationBasedDimensions) obj;
            return Intrinsics.areEqual(this.horizontalPosition, configurationBasedDimensions.horizontalPosition) && this.marginStart == configurationBasedDimensions.marginStart && this.marginTop == configurationBasedDimensions.marginTop && this.marginEnd == configurationBasedDimensions.marginEnd && this.marginBottom == configurationBasedDimensions.marginBottom;
        }

        public final int hashCode() {
            return Integer.hashCode(this.marginBottom) + KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.marginEnd, KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.marginTop, KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.marginStart, this.horizontalPosition.hashCode() * 31, 31), 31), 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("ConfigurationBasedDimensions(horizontalPosition=");
            sb.append(this.horizontalPosition);
            sb.append(", marginStart=");
            sb.append(this.marginStart);
            sb.append(", marginTop=");
            ViewPager$$ExternalSyntheticOutline0.m(sb, this.marginTop, ", marginEnd=", this.marginEnd, ", marginBottom=");
            return FixedIntInsets$$ExternalSyntheticOutline0.m(sb, this.marginBottom, ")");
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface HorizontalPosition {

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class EdgeToEdge implements HorizontalPosition {
            public static final EdgeToEdge INSTANCE = new EdgeToEdge();

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof EdgeToEdge);
            }

            public final int hashCode() {
                return 174599778;
            }

            public final String toString() {
                return "EdgeToEdge";
            }
        }

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class MiddleToEdge implements HorizontalPosition {
            public final int maxWidth;

            public MiddleToEdge(int i) {
                this.maxWidth = i;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof MiddleToEdge) && this.maxWidth == ((MiddleToEdge) obj).maxWidth;
            }

            public final int hashCode() {
                return Integer.hashCode(this.maxWidth);
            }

            public final String toString() {
                return ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0.m(this.maxWidth, "MiddleToEdge(maxWidth=", ")");
            }
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.stack.ui.viewmodel.SharedNotificationContainerViewModel$getNotificationStackAbsoluteBottomOnLockscreen$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final /* synthetic */ class AnonymousClass3 extends AdaptedFunctionReference implements Function4 {
        public static final AnonymousClass3 INSTANCE = new AnonymousClass3();

        public AnonymousClass3() {
            super(4, Triple.class, "<init>", "<init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V", 4);
        }

        @Override // kotlin.jvm.functions.Function4
        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            Boolean bool = (Boolean) obj;
            bool.booleanValue();
            Boolean bool2 = (Boolean) obj2;
            bool2.booleanValue();
            Boolean bool3 = (Boolean) obj3;
            bool3.booleanValue();
            return new Triple(bool, bool2, bool3);
        }
    }

    public SharedNotificationContainerViewModel(SharedNotificationContainerInteractor sharedNotificationContainerInteractor, DumpManager dumpManager, CoroutineScope coroutineScope, Context context, CommunalInteractor communalInteractor, KeyguardInteractor keyguardInteractor, KeyguardTransitionInteractor keyguardTransitionInteractor, ShadeInteractor shadeInteractor, SceneInteractor sceneInteractor, BouncerInteractor bouncerInteractor, AlternateBouncerToGoneTransitionViewModel alternateBouncerToGoneTransitionViewModel, AlternateBouncerToPrimaryBouncerTransitionViewModel alternateBouncerToPrimaryBouncerTransitionViewModel, AodToGoneTransitionViewModel aodToGoneTransitionViewModel, AodToLockscreenTransitionViewModel aodToLockscreenTransitionViewModel, AodToOccludedTransitionViewModel aodToOccludedTransitionViewModel, AodToGlanceableHubTransitionViewModel aodToGlanceableHubTransitionViewModel, AodToPrimaryBouncerTransitionViewModel aodToPrimaryBouncerTransitionViewModel, DozingToGlanceableHubTransitionViewModel dozingToGlanceableHubTransitionViewModel, DozingToLockscreenTransitionViewModel dozingToLockscreenTransitionViewModel, DozingToOccludedTransitionViewModel dozingToOccludedTransitionViewModel, DozingToPrimaryBouncerTransitionViewModel dozingToPrimaryBouncerTransitionViewModel, DreamingToLockscreenTransitionViewModel dreamingToLockscreenTransitionViewModel, GlanceableHubToLockscreenTransitionViewModel glanceableHubToLockscreenTransitionViewModel, GlanceableHubToAodTransitionViewModel glanceableHubToAodTransitionViewModel, GoneToAodTransitionViewModel goneToAodTransitionViewModel, GoneToDozingTransitionViewModel goneToDozingTransitionViewModel, GoneToDreamingTransitionViewModel goneToDreamingTransitionViewModel, GoneToLockscreenTransitionViewModel goneToLockscreenTransitionViewModel, LockscreenToDreamingTransitionViewModel lockscreenToDreamingTransitionViewModel, LockscreenToGlanceableHubTransitionViewModel lockscreenToGlanceableHubTransitionViewModel, LockscreenToGoneTransitionViewModel lockscreenToGoneTransitionViewModel, LockscreenToPrimaryBouncerTransitionViewModel lockscreenToPrimaryBouncerTransitionViewModel, LockscreenToOccludedTransitionViewModel lockscreenToOccludedTransitionViewModel, OccludedToAodTransitionViewModel occludedToAodTransitionViewModel, OccludedToGoneTransitionViewModel occludedToGoneTransitionViewModel, OccludedToLockscreenTransitionViewModel occludedToLockscreenTransitionViewModel, OffToLockscreenTransitionViewModel offToLockscreenTransitionViewModel, PrimaryBouncerToGoneTransitionViewModel primaryBouncerToGoneTransitionViewModel, PrimaryBouncerToLockscreenTransitionViewModel primaryBouncerToLockscreenTransitionViewModel, Set set, AodBurnInViewModel aodBurnInViewModel, CommunalSceneInteractor communalSceneInteractor, dagger.Lazy lazy, ActiveNotificationsInteractor activeNotificationsInteractor, MediaDataManager mediaDataManager) {
        super(dumpManager);
        this.interactor = sharedNotificationContainerInteractor;
        this.context = context;
        this.keyguardInteractor = keyguardInteractor;
        this.keyguardTransitionInteractor = keyguardTransitionInteractor;
        this.shadeInteractor = shadeInteractor;
        this.bouncerInteractor = bouncerInteractor;
        this.alternateBouncerToGoneTransitionViewModel = alternateBouncerToGoneTransitionViewModel;
        this.alternateBouncerToPrimaryBouncerTransitionViewModel = alternateBouncerToPrimaryBouncerTransitionViewModel;
        this.aodToGoneTransitionViewModel = aodToGoneTransitionViewModel;
        this.aodToLockscreenTransitionViewModel = aodToLockscreenTransitionViewModel;
        this.aodToOccludedTransitionViewModel = aodToOccludedTransitionViewModel;
        this.aodToGlanceableHubTransitionViewModel = aodToGlanceableHubTransitionViewModel;
        this.aodToPrimaryBouncerTransitionViewModel = aodToPrimaryBouncerTransitionViewModel;
        this.dozingToLockscreenTransitionViewModel = dozingToLockscreenTransitionViewModel;
        this.dozingToOccludedTransitionViewModel = dozingToOccludedTransitionViewModel;
        this.dozingToPrimaryBouncerTransitionViewModel = dozingToPrimaryBouncerTransitionViewModel;
        this.dreamingToLockscreenTransitionViewModel = dreamingToLockscreenTransitionViewModel;
        this.glanceableHubToLockscreenTransitionViewModel = glanceableHubToLockscreenTransitionViewModel;
        this.glanceableHubToAodTransitionViewModel = glanceableHubToAodTransitionViewModel;
        this.goneToAodTransitionViewModel = goneToAodTransitionViewModel;
        this.goneToDozingTransitionViewModel = goneToDozingTransitionViewModel;
        this.goneToDreamingTransitionViewModel = goneToDreamingTransitionViewModel;
        this.goneToLockscreenTransitionViewModel = goneToLockscreenTransitionViewModel;
        this.lockscreenToDreamingTransitionViewModel = lockscreenToDreamingTransitionViewModel;
        this.lockscreenToGlanceableHubTransitionViewModel = lockscreenToGlanceableHubTransitionViewModel;
        this.lockscreenToGoneTransitionViewModel = lockscreenToGoneTransitionViewModel;
        this.lockscreenToPrimaryBouncerTransitionViewModel = lockscreenToPrimaryBouncerTransitionViewModel;
        this.lockscreenToOccludedTransitionViewModel = lockscreenToOccludedTransitionViewModel;
        this.occludedToAodTransitionViewModel = occludedToAodTransitionViewModel;
        this.occludedToGoneTransitionViewModel = occludedToGoneTransitionViewModel;
        this.occludedToLockscreenTransitionViewModel = occludedToLockscreenTransitionViewModel;
        this.offToLockscreenTransitionViewModel = offToLockscreenTransitionViewModel;
        this.primaryBouncerToGoneTransitionViewModel = primaryBouncerToGoneTransitionViewModel;
        this.primaryBouncerToLockscreenTransitionViewModel = primaryBouncerToLockscreenTransitionViewModel;
        this.communalSceneInteractor = communalSceneInteractor;
        this.activeNotificationsInteractor = activeNotificationsInteractor;
        this.mediaDataManager = mediaDataManager;
        ShadeInteractorImpl shadeInteractorImpl = (ShadeInteractorImpl) shadeInteractor;
        StateFlow shadeExpansion = shadeInteractorImpl.baseShadeInteractor.getShadeExpansion();
        int i = 0;
        SharedNotificationContainerViewModel$special$$inlined$map$1 sharedNotificationContainerViewModel$special$$inlined$map$1 = new SharedNotificationContainerViewModel$special$$inlined$map$1(i);
        sharedNotificationContainerViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = shadeExpansion;
        VarHandle.storeStoreFence();
        StateFlow qsExpansion = shadeInteractorImpl.baseShadeInteractor.getQsExpansion();
        int i2 = 3;
        SharedNotificationContainerViewModel$special$$inlined$map$1 sharedNotificationContainerViewModel$special$$inlined$map$12 = new SharedNotificationContainerViewModel$special$$inlined$map$1(i2);
        sharedNotificationContainerViewModel$special$$inlined$map$12.$this_unsafeTransform$inlined = qsExpansion;
        VarHandle.storeStoreFence();
        Flow flowTraceAs = FlowExtKt.traceAs(FlowKt.flowCombine(sharedNotificationContainerViewModel$special$$inlined$map$1, sharedNotificationContainerViewModel$special$$inlined$map$12, new SharedNotificationContainerViewModel$isAnyExpanded$3(3, null)), "isAnyExpanded");
        Boolean bool = Boolean.FALSE;
        StartedEagerly startedEagerly = SharingStarted.Companion.Eagerly;
        ReadonlyStateFlow readonlyStateFlowStateIn = FlowKt.stateIn(flowTraceAs, coroutineScope, startedEagerly, bool);
        this.isAnyExpanded = readonlyStateFlowStateIn;
        ReadonlyStateFlow readonlyStateFlow = keyguardInteractor.statusBarState;
        SharedNotificationContainerViewModel$special$$inlined$map$3 sharedNotificationContainerViewModel$special$$inlined$map$3 = new SharedNotificationContainerViewModel$special$$inlined$map$3(i);
        sharedNotificationContainerViewModel$special$$inlined$map$3.$this_unsafeTransform$inlined = readonlyStateFlow;
        VarHandle.storeStoreFence();
        this.isShadeLocked = (SafeFlow) dumpWhileCollecting(FlowKt.stateIn(FlowExtKt.traceAs(FlowKt.flowCombine(sharedNotificationContainerViewModel$special$$inlined$map$3, readonlyStateFlowStateIn, new SharedNotificationContainerViewModel$isShadeLocked$2(3, null)), "isShadeLocked"), coroutineScope, startedEagerly, bool), "isShadeLocked");
        Flow flow = sharedNotificationContainerInteractor.configurationBasedDimensions;
        SharedNotificationContainerViewModel$special$$inlined$map$5 sharedNotificationContainerViewModel$special$$inlined$map$5 = new SharedNotificationContainerViewModel$special$$inlined$map$5(i);
        sharedNotificationContainerViewModel$special$$inlined$map$5.$this_unsafeTransform$inlined = flow;
        VarHandle.storeStoreFence();
        this.paddingTopDimen = (SafeFlow) dumpWhileCollecting(FlowKt.distinctUntilChanged(sharedNotificationContainerViewModel$special$$inlined$map$5), "paddingTopDimen");
        Flow flow2 = sharedNotificationContainerInteractor.configurationBasedDimensions;
        SharedNotificationContainerViewModel$special$$inlined$map$5 sharedNotificationContainerViewModel$special$$inlined$map$52 = new SharedNotificationContainerViewModel$special$$inlined$map$5(1);
        sharedNotificationContainerViewModel$special$$inlined$map$52.$this_unsafeTransform$inlined = flow2;
        VarHandle.storeStoreFence();
        this.configurationBasedDimensions = (SafeFlow) dumpWhileCollecting(FlowKt.distinctUntilChanged(sharedNotificationContainerViewModel$special$$inlined$map$52), "configurationBasedDimensions");
        MutableSharedFlow transitionValueFlow = keyguardTransitionInteractor.getTransitionValueFlow(KeyguardState.ALTERNATE_BOUNCER);
        SharedNotificationContainerViewModel$special$$inlined$map$7 sharedNotificationContainerViewModel$special$$inlined$map$7 = new SharedNotificationContainerViewModel$special$$inlined$map$7(i);
        sharedNotificationContainerViewModel$special$$inlined$map$7.$this_unsafeTransform$inlined = transitionValueFlow;
        VarHandle.storeStoreFence();
        OverlayKey overlayKey = Overlays.Bouncer;
        MutableSharedFlow transitionValueFlow2 = keyguardTransitionInteractor.getTransitionValueFlow(KeyguardState.PRIMARY_BOUNCER);
        SharedNotificationContainerViewModel$special$$inlined$map$7 sharedNotificationContainerViewModel$special$$inlined$map$72 = new SharedNotificationContainerViewModel$special$$inlined$map$7(5);
        sharedNotificationContainerViewModel$special$$inlined$map$72.$this_unsafeTransform$inlined = transitionValueFlow2;
        VarHandle.storeStoreFence();
        Flow flowAny = BooleanFlowOperators.any(ArraysKt.asIterable(new Flow[]{sharedNotificationContainerViewModel$special$$inlined$map$7, sharedNotificationContainerViewModel$special$$inlined$map$72}));
        MutableSharedFlow transitionValueFlow3 = keyguardTransitionInteractor.getTransitionValueFlow(KeyguardState.AOD);
        SharedNotificationContainerViewModel$special$$inlined$map$7 sharedNotificationContainerViewModel$special$$inlined$map$73 = new SharedNotificationContainerViewModel$special$$inlined$map$7(6);
        sharedNotificationContainerViewModel$special$$inlined$map$73.$this_unsafeTransform$inlined = transitionValueFlow3;
        VarHandle.storeStoreFence();
        MutableSharedFlow transitionValueFlow4 = keyguardTransitionInteractor.getTransitionValueFlow(KeyguardState.DOZING);
        SharedNotificationContainerViewModel$special$$inlined$map$7 sharedNotificationContainerViewModel$special$$inlined$map$74 = new SharedNotificationContainerViewModel$special$$inlined$map$7(i2);
        sharedNotificationContainerViewModel$special$$inlined$map$74.$this_unsafeTransform$inlined = transitionValueFlow4;
        VarHandle.storeStoreFence();
        MutableSharedFlow transitionValueFlow5 = keyguardTransitionInteractor.getTransitionValueFlow(KeyguardState.LOCKSCREEN);
        SharedNotificationContainerViewModel$special$$inlined$map$7 sharedNotificationContainerViewModel$special$$inlined$map$75 = new SharedNotificationContainerViewModel$special$$inlined$map$7(4);
        sharedNotificationContainerViewModel$special$$inlined$map$75.$this_unsafeTransform$inlined = transitionValueFlow5;
        VarHandle.storeStoreFence();
        ReadonlyStateFlow readonlyStateFlowStateIn2 = FlowKt.stateIn(FlowExtKt.traceAs(BooleanFlowOperators.any(ArraysKt.asIterable(new Flow[]{sharedNotificationContainerViewModel$special$$inlined$map$73, sharedNotificationContainerViewModel$special$$inlined$map$74, sharedNotificationContainerViewModel$special$$inlined$map$75, BooleanFlowOperators.allOf(BooleanFlowOperators.not(communalSceneInteractor.isCommunalVisible), flowAny)})), "isOnLockscreen"), coroutineScope, startedEagerly, bool);
        dumpValue("isOnLockscreen", readonlyStateFlowStateIn2);
        this.isOnLockscreen = readonlyStateFlowStateIn2;
        ReadonlyStateFlow readonlyStateFlowStateIn3 = FlowKt.stateIn(FlowExtKt.traceAs(FlowKt.flowCombine(readonlyStateFlowStateIn2, readonlyStateFlowStateIn, new SharedNotificationContainerViewModel$isOnLockscreenWithoutShade$1(3, null)), "isOnLockscreenWithoutShade"), coroutineScope, startedEagerly, bool);
        dumpValue("isOnLockscreenWithoutShade", readonlyStateFlowStateIn3);
        this.isOnLockscreenWithoutShade = readonlyStateFlowStateIn3;
        SceneKey sceneKey = Scenes.Communal;
        KeyguardState keyguardState = KeyguardState.GLANCEABLE_HUB;
        Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(keyguardTransitionInteractor.isFinishedIn(keyguardState));
        Edge.Companion companion = Edge.Companion;
        int i3 = 2;
        Flow flowDumpWhileCollecting = dumpWhileCollecting(FlowKt.distinctUntilChanged(FlowKt.flowCombine(flowDistinctUntilChanged, BooleanFlowOperators.any(ArraysKt.asIterable(new Flow[]{keyguardTransitionInteractor.isInTransition(Edge.Companion.m2319create((ContentKey) sceneKey, (KeyguardState) null), Edge.Companion.create$default(null, keyguardState, 1)), keyguardTransitionInteractor.isInTransition(Edge.Companion.create((ContentKey) sceneKey, (KeyguardState) null), Edge.Companion.create$default(keyguardState, null, 2))})), new SharedNotificationContainerViewModel$isOnGlanceableHub$1(3, null))), "isOnGlanceableHub");
        this.isOnGlanceableHub = (SafeFlow) flowDumpWhileCollecting;
        ReadonlyStateFlow readonlyStateFlowStateIn4 = FlowKt.stateIn(FlowExtKt.traceAs(FlowKt.flowCombine(flowDumpWhileCollecting, readonlyStateFlowStateIn, new SharedNotificationContainerViewModel$isOnGlanceableHubWithoutShade$1(3, null)), "isOnGlanceableHubWithoutShade"), coroutineScope, startedEagerly, bool);
        dumpValue("isOnGlanceableHubWithoutShade", readonlyStateFlowStateIn4);
        this.isOnGlanceableHubWithoutShade = readonlyStateFlowStateIn4;
        ReadonlyStateFlow readonlyStateFlowStateIn5 = FlowKt.stateIn(FlowExtKt.traceAs(FlowKt.flowCombine(keyguardTransitionInteractor.isFinishedIn(KeyguardState.DREAMING), readonlyStateFlowStateIn, new SharedNotificationContainerViewModel$isDreamingWithoutShade$1(3, null)), "isDreamingWithoutShade"), coroutineScope, startedEagerly, bool);
        dumpValue("isDreamingWithoutShade", readonlyStateFlowStateIn5);
        this.isDreamingWithoutShade = readonlyStateFlowStateIn5;
        ReadonlyStateFlow readonlyStateFlowStateIn6 = FlowKt.stateIn(FlowExtKt.traceAs(FlowKt.flow(new SharedNotificationContainerViewModel$shadeCollapseFadeIn$1(this, null)), "shadeCollapseFadeIn"), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), bool);
        dumpValue("shadeCollapseFadeIn", readonlyStateFlowStateIn6);
        this.shadeCollapseFadeIn = readonlyStateFlowStateIn6;
        SharedNotificationContainerViewModel$$ExternalSyntheticLambda0 sharedNotificationContainerViewModel$$ExternalSyntheticLambda0 = new SharedNotificationContainerViewModel$$ExternalSyntheticLambda0(0);
        sharedNotificationContainerViewModel$$ExternalSyntheticLambda0.f$0 = this;
        sharedNotificationContainerViewModel$$ExternalSyntheticLambda0.f$1 = coroutineScope;
        VarHandle.storeStoreFence();
        this.bounds$delegate = LazyKt__LazyJVMKt.lazy(sharedNotificationContainerViewModel$$ExternalSyntheticLambda0);
        this.alphaForShadeAndQsExpansion = (SafeFlow) dumpWhileCollecting(FlowKt.onStart(FlowKt.transformLatest(flow2, new SharedNotificationContainerViewModel$special$$inlined$flatMapLatest$2(this, null)), new SharedNotificationContainerViewModel$alphaForShadeAndQsExpansion$3(2, null)), "alphaForShadeAndQsExpansion");
        this.panelAlpha = keyguardInteractor.panelAlpha;
        Set set2 = set;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(set2, 10));
        Iterator it = set2.iterator();
        while (it.hasNext()) {
            arrayList.add(((PrimaryBouncerTransition) it.next()).getNotificationBlurRadius());
        }
        this.blurRadius = (SafeFlow) dumpWhileCollecting(FlowKt.merge(arrayList), "blurRadius");
        this.viewScale = (SafeFlow) dumpWhileCollecting(FlowKt.distinctUntilChanged(LatestConflatedKt.flatMapLatestConflated(communalInteractor.isCommunalVisible, new SharedNotificationContainerViewModel$viewScale$1(this, null))), "viewScale");
        this.glanceableHubAlpha = (SafeFlow) dumpWhileCollecting(FlowKt.distinctUntilChanged(FlowKt.combineTransform(this.isOnGlanceableHubWithoutShade, this.isOnLockscreen, this.isDreamingWithoutShade, FlowKt.onStart(FlowKt.merge(this.lockscreenToGlanceableHubTransitionViewModel.notificationAlpha, this.glanceableHubToLockscreenTransitionViewModel.notificationAlpha, dozingToGlanceableHubTransitionViewModel.notificationAlpha), new SharedNotificationContainerViewModel$glanceableHubAlpha$1(2, null)), new SharedNotificationContainerViewModel$glanceableHubAlpha$2(null))), "glanceableHubAlpha");
        ReadonlyStateFlow readonlyStateFlow2 = aodBurnInViewModel.movement;
        SharedNotificationContainerViewModel$special$$inlined$map$3 sharedNotificationContainerViewModel$special$$inlined$map$32 = new SharedNotificationContainerViewModel$special$$inlined$map$3(1);
        sharedNotificationContainerViewModel$special$$inlined$map$32.$this_unsafeTransform$inlined = readonlyStateFlow2;
        VarHandle.storeStoreFence();
        this.translationY = (SafeFlow) dumpWhileCollecting(FlowKt.combine(FlowKt.onStart(sharedNotificationContainerViewModel$special$$inlined$map$32, new SharedNotificationContainerViewModel$translationY$2(2, null)), this.isOnLockscreenWithoutShade, FlowKt.merge(this.keyguardInteractor.keyguardTranslationY, this.occludedToLockscreenTransitionViewModel.lockscreenTranslationY), new SharedNotificationContainerViewModel$translationY$3(4, null)), "translationY");
        this.translationX = (SafeFlow) dumpWhileCollecting(FlowKt.merge(this.lockscreenToGlanceableHubTransitionViewModel.notificationTranslationX, this.glanceableHubToLockscreenTransitionViewModel.notificationTranslationX, EmptyFlow.INSTANCE), "translationX");
        StateFlow stateFlow = (StateFlow) this.bounds$delegate.getValue();
        SharedNotificationContainerViewModel$special$$inlined$map$1 sharedNotificationContainerViewModel$special$$inlined$map$13 = new SharedNotificationContainerViewModel$special$$inlined$map$1(i3);
        sharedNotificationContainerViewModel$special$$inlined$map$13.$this_unsafeTransform$inlined = stateFlow;
        VarHandle.storeStoreFence();
        this.availableHeight = (SafeFlow) dumpWhileCollecting(FlowKt.distinctUntilChanged(sharedNotificationContainerViewModel$special$$inlined$map$13), "availableHeight");
    }

    public final SafeFlow getMaxNotifications(Function2 function2) {
        Flow flowDumpWhileCollecting = dumpWhileCollecting(FlowKt.combine(this.isOnLockscreen, this.keyguardInteractor.statusBarState, FlowKt.onStart(FlowKt.merge(this.primaryBouncerToGoneTransitionViewModel.showAllNotifications, this.alternateBouncerToGoneTransitionViewModel.showAllNotifications), new SharedNotificationContainerViewModel$getMaxNotifications$showUnlimitedNotifications$1(2, null)), new SharedNotificationContainerViewModel$getMaxNotifications$showUnlimitedNotifications$2(4, null)), "showUnlimitedNotifications");
        Flow flowDumpWhileCollecting2 = dumpWhileCollecting(((ShadeInteractorImpl) this.shadeInteractor).isUserInteracting, "isUserInteracting");
        SharedNotificationContainerInteractor sharedNotificationContainerInteractor = this.interactor;
        return (SafeFlow) dumpWhileCollecting(FlowKt.distinctUntilChanged(FlowKt.flow(new SharedNotificationContainerViewModel$getMaxNotifications$$inlined$combineTransform$1(new Flow[]{this.isOnLockscreenWithoutShade, flowDumpWhileCollecting, flowDumpWhileCollecting2, this.availableHeight, sharedNotificationContainerInteractor.useExtraShelfSpace, sharedNotificationContainerInteractor.notificationStackChanged}, null, function2))), "getLockscreenDisplayConfig");
    }

    public final ChannelFlowTransformLatest getNotificationStackAbsoluteBottomOnLockscreen(SharedNotificationContainerBinder$$ExternalSyntheticLambda0 sharedNotificationContainerBinder$$ExternalSyntheticLambda0, SharedNotificationContainerBinder$$ExternalSyntheticLambda2 sharedNotificationContainerBinder$$ExternalSyntheticLambda2) {
        return FlowKt.transformLatest(FlowKt.combine(this.activeNotificationsInteractor.areAnyNotificationsPresent, this.isOnLockscreen, FlowConflatedKt.conflatedCallbackFlow(new SharedNotificationContainerViewModel$hasActiveMedia$1(this, null)), AnonymousClass3.INSTANCE), new SharedNotificationContainerViewModel$getNotificationStackAbsoluteBottomOnLockscreen$$inlined$flatMapLatest$1(null, this, sharedNotificationContainerBinder$$ExternalSyntheticLambda0, sharedNotificationContainerBinder$$ExternalSyntheticLambda2));
    }

    public final SafeFlow keyguardAlpha(ViewStateAccessor viewStateAccessor, CoroutineScope coroutineScope) {
        KeyguardState keyguardState = KeyguardState.OCCLUDED;
        KeyguardTransitionInteractor keyguardTransitionInteractor = this.keyguardTransitionInteractor;
        MutableSharedFlow transitionValueFlow = keyguardTransitionInteractor.getTransitionValueFlow(keyguardState);
        SharedNotificationContainerViewModel$special$$inlined$map$7 sharedNotificationContainerViewModel$special$$inlined$map$7 = new SharedNotificationContainerViewModel$special$$inlined$map$7(1);
        sharedNotificationContainerViewModel$special$$inlined$map$7.$this_unsafeTransform$inlined = transitionValueFlow;
        VarHandle.storeStoreFence();
        SceneKey sceneKey = Scenes.Communal;
        MutableSharedFlow transitionValueFlow2 = keyguardTransitionInteractor.getTransitionValueFlow(KeyguardState.GONE);
        SharedNotificationContainerViewModel$special$$inlined$map$7 sharedNotificationContainerViewModel$special$$inlined$map$72 = new SharedNotificationContainerViewModel$special$$inlined$map$7(2);
        sharedNotificationContainerViewModel$special$$inlined$map$72.$this_unsafeTransform$inlined = transitionValueFlow2;
        VarHandle.storeStoreFence();
        Flow flowAny = BooleanFlowOperators.any(ArraysKt.asIterable(new Flow[]{sharedNotificationContainerViewModel$special$$inlined$map$7, sharedNotificationContainerViewModel$special$$inlined$map$72}));
        KeyguardInteractor keyguardInteractor = this.keyguardInteractor;
        FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine = FlowKt.flowCombine(flowAny, keyguardInteractor.statusBarState, new SharedNotificationContainerViewModel$keyguardAlpha$isKeyguardNotVisible$1(3, null));
        Flow flowDumpWhileCollecting = dumpWhileCollecting(keyguardInteractor.dismissAlpha, "keyguardInteractor.dismissAlpha");
        PrimaryBouncerToGoneTransitionViewModel primaryBouncerToGoneTransitionViewModel = this.primaryBouncerToGoneTransitionViewModel;
        primaryBouncerToGoneTransitionViewModel.getClass();
        Ref$FloatRef ref$FloatRef = new Ref$FloatRef();
        ref$FloatRef.element = 1.0f;
        KeyguardTransitionAnimationFlow.FlowBuilder flowBuilder = primaryBouncerToGoneTransitionViewModel.transitionAnimation;
        int i = Duration.$r8$clinit;
        DurationUnit durationUnit = DurationUnit.MILLISECONDS;
        long duration = DurationKt.toDuration(200, durationUnit);
        PrimaryBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda6 primaryBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda6 = new PrimaryBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda6();
        primaryBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda6.f$0 = primaryBouncerToGoneTransitionViewModel;
        primaryBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda6.f$1 = ref$FloatRef;
        VarHandle.storeStoreFence();
        PrimaryBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda7 primaryBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda7 = new PrimaryBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda7();
        primaryBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda7.f$0 = ref$FloatRef;
        primaryBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda7.f$1 = viewStateAccessor;
        primaryBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda7.f$2 = primaryBouncerToGoneTransitionViewModel;
        VarHandle.storeStoreFence();
        KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1 keyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1M2321sharedFlow74qcysc$default = KeyguardTransitionAnimationFlow.FlowBuilder.m2321sharedFlow74qcysc$default(flowBuilder, duration, primaryBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda6, 0L, primaryBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda7, null, new DefaultSingleRowTopAppBarOverride$$ExternalSyntheticLambda3(), null, null, 212);
        AlternateBouncerToGoneTransitionViewModel alternateBouncerToGoneTransitionViewModel = this.alternateBouncerToGoneTransitionViewModel;
        alternateBouncerToGoneTransitionViewModel.getClass();
        Ref$FloatRef ref$FloatRef2 = new Ref$FloatRef();
        ref$FloatRef2.element = 1.0f;
        Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
        KeyguardTransitionAnimationFlow.FlowBuilder flowBuilder2 = alternateBouncerToGoneTransitionViewModel.transitionAnimation;
        long duration2 = DurationKt.toDuration(200, durationUnit);
        AlternateBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda4 alternateBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda4 = new AlternateBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda4();
        alternateBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda4.f$0 = ref$BooleanRef;
        alternateBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda4.f$1 = ref$FloatRef2;
        VarHandle.storeStoreFence();
        AlternateBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda5 alternateBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda5 = new AlternateBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda5();
        alternateBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda5.f$0 = ref$BooleanRef;
        alternateBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda5.f$1 = alternateBouncerToGoneTransitionViewModel;
        alternateBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda5.f$2 = ref$FloatRef2;
        alternateBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda5.f$3 = viewStateAccessor;
        VarHandle.storeStoreFence();
        Flow flowDumpWhileCollecting2 = dumpWhileCollecting(com.android.systemui.util.kotlin.FlowKt.sample(FlowKt.merge(keyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1M2321sharedFlow74qcysc$default, KeyguardTransitionAnimationFlow.FlowBuilder.m2321sharedFlow74qcysc$default(flowBuilder2, duration2, alternateBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda4, 0L, alternateBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda5, null, new DefaultSingleRowTopAppBarOverride$$ExternalSyntheticLambda3(), null, null, 212)), this.communalSceneInteractor.isCommunalVisible, new SharedNotificationContainerViewModel$bouncerToGoneNotificationAlpha$1(3, null)), "bouncerToGoneNotificationAlpha");
        AodToGoneTransitionViewModel aodToGoneTransitionViewModel = this.aodToGoneTransitionViewModel;
        aodToGoneTransitionViewModel.getClass();
        Ref$FloatRef ref$FloatRef3 = new Ref$FloatRef();
        ref$FloatRef3.element = 1.0f;
        KeyguardTransitionAnimationFlow.FlowBuilder flowBuilder3 = aodToGoneTransitionViewModel.transitionAnimation;
        long duration3 = DurationKt.toDuration(200, durationUnit);
        AodToGoneTransitionViewModel$$ExternalSyntheticLambda0 aodToGoneTransitionViewModel$$ExternalSyntheticLambda0 = new AodToGoneTransitionViewModel$$ExternalSyntheticLambda0(0);
        aodToGoneTransitionViewModel$$ExternalSyntheticLambda0.f$0 = ref$FloatRef3;
        VarHandle.storeStoreFence();
        AodToGoneTransitionViewModel$$ExternalSyntheticLambda1 aodToGoneTransitionViewModel$$ExternalSyntheticLambda1 = new AodToGoneTransitionViewModel$$ExternalSyntheticLambda1(0);
        aodToGoneTransitionViewModel$$ExternalSyntheticLambda1.f$0 = ref$FloatRef3;
        aodToGoneTransitionViewModel$$ExternalSyntheticLambda1.f$1 = viewStateAccessor;
        VarHandle.storeStoreFence();
        KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1 keyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1M2321sharedFlow74qcysc$default2 = KeyguardTransitionAnimationFlow.FlowBuilder.m2321sharedFlow74qcysc$default(flowBuilder3, duration3, aodToGoneTransitionViewModel$$ExternalSyntheticLambda0, 0L, aodToGoneTransitionViewModel$$ExternalSyntheticLambda1, null, new DefaultSingleRowTopAppBarOverride$$ExternalSyntheticLambda3(), null, null, 212);
        KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1 keyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1 = this.aodToLockscreenTransitionViewModel.notificationAlpha;
        Flow flowLockscreenAlpha = this.aodToOccludedTransitionViewModel.lockscreenAlpha(viewStateAccessor);
        Flow flowLockscreenAlpha2 = this.aodToGlanceableHubTransitionViewModel.lockscreenAlpha(viewStateAccessor);
        KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1 keyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$12 = this.aodToPrimaryBouncerTransitionViewModel.notificationAlpha;
        KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1 keyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$13 = this.dozingToLockscreenTransitionViewModel.lockscreenAlpha;
        Flow flowLockscreenAlpha3 = this.dozingToOccludedTransitionViewModel.lockscreenAlpha(viewStateAccessor);
        KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1 keyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$14 = this.dozingToPrimaryBouncerTransitionViewModel.notificationAlpha;
        KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1 keyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$15 = this.dreamingToLockscreenTransitionViewModel.lockscreenAlpha;
        KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1 keyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$16 = this.goneToAodTransitionViewModel.notificationAlpha;
        KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1 keyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1LockscreenAlpha = this.goneToDreamingTransitionViewModel.lockscreenAlpha();
        KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1 keyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$17 = this.goneToDozingTransitionViewModel.notificationAlpha;
        KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1 keyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$18 = this.goneToLockscreenTransitionViewModel.lockscreenAlpha;
        KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1 keyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$19 = this.lockscreenToDreamingTransitionViewModel.lockscreenAlpha;
        LockscreenToGoneTransitionViewModel lockscreenToGoneTransitionViewModel = this.lockscreenToGoneTransitionViewModel;
        lockscreenToGoneTransitionViewModel.getClass();
        Ref$FloatRef ref$FloatRef4 = new Ref$FloatRef();
        ref$FloatRef4.element = 1.0f;
        Ref$BooleanRef ref$BooleanRef2 = new Ref$BooleanRef();
        KeyguardTransitionAnimationFlow.FlowBuilder flowBuilder4 = lockscreenToGoneTransitionViewModel.transitionAnimation;
        long duration4 = DurationKt.toDuration(80, durationUnit);
        LockscreenToGoneTransitionViewModel$$ExternalSyntheticLambda2 lockscreenToGoneTransitionViewModel$$ExternalSyntheticLambda2 = new LockscreenToGoneTransitionViewModel$$ExternalSyntheticLambda2();
        lockscreenToGoneTransitionViewModel$$ExternalSyntheticLambda2.f$0 = ref$BooleanRef2;
        lockscreenToGoneTransitionViewModel$$ExternalSyntheticLambda2.f$1 = ref$FloatRef4;
        VarHandle.storeStoreFence();
        LockscreenToGoneTransitionViewModel$$ExternalSyntheticLambda3 lockscreenToGoneTransitionViewModel$$ExternalSyntheticLambda3 = new LockscreenToGoneTransitionViewModel$$ExternalSyntheticLambda3();
        lockscreenToGoneTransitionViewModel$$ExternalSyntheticLambda3.f$0 = ref$BooleanRef2;
        lockscreenToGoneTransitionViewModel$$ExternalSyntheticLambda3.f$1 = lockscreenToGoneTransitionViewModel;
        lockscreenToGoneTransitionViewModel$$ExternalSyntheticLambda3.f$2 = ref$FloatRef4;
        lockscreenToGoneTransitionViewModel$$ExternalSyntheticLambda3.f$3 = viewStateAccessor;
        VarHandle.storeStoreFence();
        KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1 keyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1M2321sharedFlow74qcysc$default3 = KeyguardTransitionAnimationFlow.FlowBuilder.m2321sharedFlow74qcysc$default(flowBuilder4, duration4, lockscreenToGoneTransitionViewModel$$ExternalSyntheticLambda2, 0L, lockscreenToGoneTransitionViewModel$$ExternalSyntheticLambda3, null, null, null, null, 244);
        KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1 keyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$110 = this.lockscreenToOccludedTransitionViewModel.lockscreenAlpha;
        KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1 keyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$111 = this.lockscreenToPrimaryBouncerTransitionViewModel.notificationAlpha;
        KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1 keyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$112 = this.alternateBouncerToPrimaryBouncerTransitionViewModel.notificationAlpha;
        KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1 keyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$113 = this.occludedToAodTransitionViewModel.lockscreenAlpha;
        OccludedToGoneTransitionViewModel occludedToGoneTransitionViewModel = this.occludedToGoneTransitionViewModel;
        occludedToGoneTransitionViewModel.getClass();
        Ref$FloatRef ref$FloatRef5 = new Ref$FloatRef();
        KeyguardTransitionAnimationFlow.FlowBuilder flowBuilder5 = occludedToGoneTransitionViewModel.transitionAnimation;
        long j = OccludedToGoneTransitionViewModel.DEFAULT_DURATION;
        OccludedToGoneTransitionViewModel$$ExternalSyntheticLambda0 occludedToGoneTransitionViewModel$$ExternalSyntheticLambda0 = new OccludedToGoneTransitionViewModel$$ExternalSyntheticLambda0();
        occludedToGoneTransitionViewModel$$ExternalSyntheticLambda0.f$0 = ref$FloatRef5;
        VarHandle.storeStoreFence();
        OccludedToGoneTransitionViewModel$$ExternalSyntheticLambda1 occludedToGoneTransitionViewModel$$ExternalSyntheticLambda1 = new OccludedToGoneTransitionViewModel$$ExternalSyntheticLambda1();
        occludedToGoneTransitionViewModel$$ExternalSyntheticLambda1.f$0 = ref$FloatRef5;
        occludedToGoneTransitionViewModel$$ExternalSyntheticLambda1.f$1 = viewStateAccessor;
        VarHandle.storeStoreFence();
        ReadonlyStateFlow readonlyStateFlowStateIn = FlowKt.stateIn(FlowExtKt.traceAs(FlowKt.merge(FlowKt.merge(flowDumpWhileCollecting, flowDumpWhileCollecting2, keyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1M2321sharedFlow74qcysc$default2, keyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1, flowLockscreenAlpha, flowLockscreenAlpha2, keyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$12, keyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$13, flowLockscreenAlpha3, keyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$14, keyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$15, keyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$16, keyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1LockscreenAlpha, keyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$17, keyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$18, keyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$19, keyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1M2321sharedFlow74qcysc$default3, keyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$110, keyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$111, keyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$112, keyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$113, KeyguardTransitionAnimationFlow.FlowBuilder.m2321sharedFlow74qcysc$default(flowBuilder5, j, occludedToGoneTransitionViewModel$$ExternalSyntheticLambda0, 0L, occludedToGoneTransitionViewModel$$ExternalSyntheticLambda1, null, new OccludedToGoneTransitionViewModel$$ExternalSyntheticLambda2(), null, null, 212), this.occludedToLockscreenTransitionViewModel.lockscreenAlpha, this.offToLockscreenTransitionViewModel.lockscreenAlpha, this.primaryBouncerToLockscreenTransitionViewModel.lockscreenAlpha(viewStateAccessor), this.glanceableHubToLockscreenTransitionViewModel.keyguardAlpha, this.glanceableHubToAodTransitionViewModel.lockscreenAlpha, this.lockscreenToGlanceableHubTransitionViewModel.keyguardAlpha), this.alphaForShadeAndQsExpansion), "alphaForTransitionsAndShade"), coroutineScope, SharingStarted.Companion.Eagerly, Float.valueOf(1.0f));
        dumpValue("alphaForTransitionsAndShade", readonlyStateFlowStateIn);
        return (SafeFlow) dumpWhileCollecting(FlowKt.distinctUntilChanged(FlowKt.transformLatest(flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine, new SharedNotificationContainerViewModel$keyguardAlpha$$inlined$flatMapLatest$1(null, this, readonlyStateFlowStateIn))), "keyguardAlpha");
    }

    public final void notificationStackChanged() {
        StateFlowImpl stateFlowImpl = this.interactor.notificationStackChangedDebounced;
        stateFlowImpl.updateState(null, Long.valueOf(((Number) stateFlowImpl.getValue()).longValue() + 1));
    }

    public static /* synthetic */ void getPaddingTopDimen$annotations() {
    }
}
