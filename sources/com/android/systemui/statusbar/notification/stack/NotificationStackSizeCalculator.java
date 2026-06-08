package com.android.systemui.statusbar.notification.stack;

import android.content.res.Resources;
import android.util.Log;
import androidx.appcompat.widget.AppCompatTextHelper$$ExternalSyntheticOutline0;
import androidx.collection.MutableObjectList$$ExternalSyntheticOutline0;
import androidx.compose.animation.FlingCalculator$FlingInfo$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.CubicBezierEasing$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.FixedIntInsets$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.media.controls.domain.pipeline.MediaDataManager;
import com.android.systemui.statusbar.LockscreenShadeTransitionController;
import com.android.systemui.statusbar.NotificationShelf;
import com.android.systemui.statusbar.StatusBarStateControllerImpl;
import com.android.systemui.statusbar.notification.collection.EntryAdapter;
import com.android.systemui.statusbar.notification.domain.interactor.SeenNotificationsInteractor;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.ExpandableView;
import com.android.systemui.statusbar.policy.SplitShadeStateControllerImpl;
import com.android.systemui.util.ConvenienceExtensionsKt;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.NotNullVar;
import kotlin.reflect.KProperty;
import kotlin.sequences.SequenceBuilderIterator;
import kotlin.sequences.SequencesKt;
import kotlin.sequences.SequencesKt__SequenceBuilderKt;
import kotlin.sequences.SequencesKt__SequenceBuilderKt$sequence$$inlined$Sequence$1;
import kotlin.sequences.TakeWhileSequence;
import kotlin.sequences.TransformingSequence;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NotificationStackSizeCalculator {
    public static final /* synthetic */ KProperty[] $$delegatedProperties;
    public final LockscreenShadeTransitionController lockscreenShadeTransitionController;
    public boolean maxNotificationsExcludesMedia;
    public final MediaDataManager mediaDataManager;
    public boolean minimalismSettingEnabled;
    public final Resources resources;
    public boolean saveSpaceOnLockscreen;
    public final SeenNotificationsInteractor seenNotificationsInteractor;
    public final SplitShadeStateControllerImpl splitShadeStateController;
    public final StatusBarStateControllerImpl statusBarStateController;
    public final NotNullVar maxKeyguardNotifications$delegate = new NotNullVar();
    public final NotNullVar dividerHeight$delegate = new NotNullVar();

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.stack.NotificationStackSizeCalculator$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return NotificationStackSizeCalculator.this.new AnonymousClass1(continuation);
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
                NotificationStackSizeCalculator notificationStackSizeCalculator = NotificationStackSizeCalculator.this;
                this.label = 1;
                Object objCollectLatest = FlowKt.collectLatest(notificationStackSizeCalculator.seenNotificationsInteractor.isLockScreenNotificationMinimalismEnabled(), new NotificationStackSizeCalculator$trackLockScreenNotificationMinimalismSettingChanges$2(notificationStackSizeCalculator, null), this);
                if (objCollectLatest != coroutineSingletons) {
                    objCollectLatest = unit;
                }
                if (objCollectLatest == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return unit;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class BucketTypeCounter {
        public int important;
        public int ongoing;
        public int other;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof BucketTypeCounter)) {
                return false;
            }
            BucketTypeCounter bucketTypeCounter = (BucketTypeCounter) obj;
            return this.ongoing == bucketTypeCounter.ongoing && this.important == bucketTypeCounter.important && this.other == bucketTypeCounter.other;
        }

        public final int hashCode() {
            return Integer.hashCode(this.other) + KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.important, Integer.hashCode(this.ongoing) * 31, 31);
        }

        public final String toString() {
            int i = this.ongoing;
            int i2 = this.important;
            return FixedIntInsets$$ExternalSyntheticOutline0.m(MutableObjectList$$ExternalSyntheticOutline0.m(i, i2, "BucketTypeCounter(ongoing=", ", important=", ", other="), this.other, ")");
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class FitResult {
        public static final /* synthetic */ FitResult[] $VALUES;
        public static final FitResult FIT;
        public static final FitResult FIT_IF_SAVE_SPACE;
        public static final FitResult NO_FIT;

        static {
            FitResult fitResult = new FitResult("FIT", 0);
            FIT = fitResult;
            FitResult fitResult2 = new FitResult("FIT_IF_SAVE_SPACE", 1);
            FIT_IF_SAVE_SPACE = fitResult2;
            FitResult fitResult3 = new FitResult("NO_FIT", 2);
            NO_FIT = fitResult3;
            FitResult[] fitResultArr = {fitResult, fitResult2, fitResult3};
            $VALUES = fitResultArr;
            EnumEntriesKt.enumEntries(fitResultArr);
        }

        public static FitResult valueOf(String str) {
            return (FitResult) Enum.valueOf(FitResult.class, str);
        }

        public static FitResult[] values() {
            return (FitResult[]) $VALUES.clone();
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class SpaceNeeded {
        public float whenEnoughSpace;
        public float whenSavingSpace;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof SpaceNeeded)) {
                return false;
            }
            SpaceNeeded spaceNeeded = (SpaceNeeded) obj;
            return Float.compare(this.whenEnoughSpace, spaceNeeded.whenEnoughSpace) == 0 && Float.compare(this.whenSavingSpace, spaceNeeded.whenSavingSpace) == 0;
        }

        public final int hashCode() {
            return Float.hashCode(this.whenSavingSpace) + (Float.hashCode(this.whenEnoughSpace) * 31);
        }

        public final String toString() {
            return AppCompatTextHelper$$ExternalSyntheticOutline0.m("SpaceNeeded(whenEnoughSpace=", this.whenEnoughSpace, ", whenSavingSpace=", this.whenSavingSpace, ")");
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class StackHeight {
        public final float notifsHeight;
        public final float notifsHeightSavingSpace;
        public final float shelfHeightWithSpaceBefore;
        public final boolean shouldForceIntoShelf;

        public StackHeight(boolean z, float f, float f2, float f3) {
            this.notifsHeight = f;
            this.notifsHeightSavingSpace = f2;
            this.shelfHeightWithSpaceBefore = f3;
            this.shouldForceIntoShelf = z;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof StackHeight)) {
                return false;
            }
            StackHeight stackHeight = (StackHeight) obj;
            return Float.compare(this.notifsHeight, stackHeight.notifsHeight) == 0 && Float.compare(this.notifsHeightSavingSpace, stackHeight.notifsHeightSavingSpace) == 0 && Float.compare(this.shelfHeightWithSpaceBefore, stackHeight.shelfHeightWithSpaceBefore) == 0 && this.shouldForceIntoShelf == stackHeight.shouldForceIntoShelf;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.shouldForceIntoShelf) + FlingCalculator$FlingInfo$$ExternalSyntheticOutline0.m(FlingCalculator$FlingInfo$$ExternalSyntheticOutline0.m(Float.hashCode(this.notifsHeight) * 31, this.notifsHeightSavingSpace, 31), this.shelfHeightWithSpaceBefore, 31);
        }

        public final String toString() {
            StringBuilder sbM = CubicBezierEasing$$ExternalSyntheticOutline0.m("StackHeight(notifsHeight=", this.notifsHeight, ", notifsHeightSavingSpace=", this.notifsHeightSavingSpace, ", shelfHeightWithSpaceBefore=");
            sbM.append(this.shelfHeightWithSpaceBefore);
            sbM.append(", shouldForceIntoShelf=");
            sbM.append(this.shouldForceIntoShelf);
            sbM.append(")");
            return sbM.toString();
        }
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(NotificationStackSizeCalculator.class, "maxKeyguardNotifications", "getMaxKeyguardNotifications()I", 0);
        Reflection.factory.getClass();
        $$delegatedProperties = new KProperty[]{mutablePropertyReference1Impl, new MutablePropertyReference1Impl(NotificationStackSizeCalculator.class, "dividerHeight", "getDividerHeight()F", 0)};
    }

    public NotificationStackSizeCalculator(StatusBarStateControllerImpl statusBarStateControllerImpl, LockscreenShadeTransitionController lockscreenShadeTransitionController, MediaDataManager mediaDataManager, Resources resources, SplitShadeStateControllerImpl splitShadeStateControllerImpl, SeenNotificationsInteractor seenNotificationsInteractor, CoroutineScope coroutineScope) {
        this.statusBarStateController = statusBarStateControllerImpl;
        this.lockscreenShadeTransitionController = lockscreenShadeTransitionController;
        this.mediaDataManager = mediaDataManager;
        this.resources = resources;
        this.splitShadeStateController = splitShadeStateControllerImpl;
        this.seenNotificationsInteractor = seenNotificationsInteractor;
        updateResources();
        BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass1(null), 3);
    }

    public static boolean allowedByPolicy(StackHeight stackHeight) {
        if (stackHeight.shouldForceIntoShelf) {
            if (!NotificationStackSizeCalculatorKt.DEBUG) {
                return false;
            }
            Log.d("NotifStackSizeCalc", "\tallowedByPolicy = false");
            return false;
        }
        if (!NotificationStackSizeCalculatorKt.DEBUG) {
            return true;
        }
        Log.d("NotifStackSizeCalc", "\tallowedByPolicy = true");
        return true;
    }

    public static FitResult canStackFitInSpace(StackHeight stackHeight, float f, float f2) {
        float f3 = stackHeight.notifsHeight;
        float f4 = stackHeight.notifsHeightSavingSpace;
        float f5 = stackHeight.shelfHeightWithSpaceBefore;
        if (f5 == 0.0f) {
            if (f3 <= f) {
                if (NotificationStackSizeCalculatorKt.DEBUG) {
                    Log.d("NotifStackSizeCalc", AppCompatTextHelper$$ExternalSyntheticOutline0.m("\tcanStackFitInSpace[FIT] = notifHeight[", f3, "] <= notifSpace[", f, "]"));
                }
                return FitResult.FIT;
            }
            if (f4 <= f) {
                if (NotificationStackSizeCalculatorKt.DEBUG) {
                    Log.d("NotifStackSizeCalc", AppCompatTextHelper$$ExternalSyntheticOutline0.m("\tcanStackFitInSpace[FIT_IF_SAVE_SPACE] = notifHeightSaveSpace[", f4, "] <= notifSpace[", f, "]"));
                }
                return FitResult.FIT_IF_SAVE_SPACE;
            }
            if (NotificationStackSizeCalculatorKt.DEBUG) {
                Log.d("NotifStackSizeCalc", AppCompatTextHelper$$ExternalSyntheticOutline0.m("\tcanStackFitInSpace[NO_FIT] = notifHeightSaveSpace[", f4, "] > notifSpace[", f, "]"));
            }
            return FitResult.NO_FIT;
        }
        float f6 = f + f2;
        if (f3 + f5 <= f6) {
            if (NotificationStackSizeCalculatorKt.DEBUG) {
                StringBuilder sbM = CubicBezierEasing$$ExternalSyntheticOutline0.m("\tcanStackFitInSpace[FIT] = (notifHeight[", f3, "] + shelfHeightWithSpaceBefore[", f5, "]) <= (notifSpace[");
                sbM.append(f);
                sbM.append("]  + spaceForShelf[");
                sbM.append(f2);
                sbM.append("])");
                Log.d("NotifStackSizeCalc", sbM.toString());
            }
            return FitResult.FIT;
        }
        if (f4 + f5 <= f6) {
            if (NotificationStackSizeCalculatorKt.DEBUG) {
                StringBuilder sbM2 = CubicBezierEasing$$ExternalSyntheticOutline0.m("\tcanStackFitInSpace[FIT_IF_SAVE_SPACE] = (notifHeightSaveSpace[", f4, "] + shelfHeightWithSpaceBefore[", f5, "]) <= (notifSpace[");
                sbM2.append(f);
                sbM2.append("] + shelfSpace[");
                sbM2.append(f2);
                sbM2.append("])");
                Log.d("NotifStackSizeCalc", sbM2.toString());
            }
            return FitResult.FIT_IF_SAVE_SPACE;
        }
        if (NotificationStackSizeCalculatorKt.DEBUG) {
            StringBuilder sbM3 = CubicBezierEasing$$ExternalSyntheticOutline0.m("\tcanStackFitInSpace[NO_FIT] = (notifHeightSaveSpace[", f4, "] + shelfHeightWithSpaceBefore[", f5, "]) > (notifSpace[");
            sbM3.append(f);
            sbM3.append("] + shelfSpace[");
            sbM3.append(f2);
            sbM3.append("])");
            Log.d("NotifStackSizeCalc", sbM3.toString());
        }
        return FitResult.NO_FIT;
    }

    public static boolean isShowable(ExpandableView expandableView, boolean z) {
        boolean z2;
        if (expandableView.getVisibility() == 8 || ((z2 = expandableView instanceof NotificationShelf))) {
            return false;
        }
        if (!z) {
            return true;
        }
        if (expandableView instanceof ExpandableNotificationRow) {
            if (!z2 && expandableView.getVisibility() != 8 && !((ExpandableNotificationRow) expandableView).mRemoved) {
                return true;
            }
        } else if ((expandableView instanceof MediaContainerView) && ((MediaContainerView) expandableView).getHeight() != 0) {
            return true;
        }
        return false;
    }

    public static int lastIndexWhile(SequencesKt__SequenceBuilderKt$sequence$$inlined$Sequence$1 sequencesKt__SequenceBuilderKt$sequence$$inlined$Sequence$1, Function1 function1) {
        TakeWhileSequence takeWhileSequence = new TakeWhileSequence();
        takeWhileSequence.sequence = sequencesKt__SequenceBuilderKt$sequence$$inlined$Sequence$1;
        takeWhileSequence.predicate = function1;
        VarHandle.storeStoreFence();
        Iterator it = takeWhileSequence.iterator();
        int i = 0;
        do {
            TakeWhileSequence.AnonymousClass1 anonymousClass1 = (TakeWhileSequence.AnonymousClass1) it;
            if (!anonymousClass1.hasNext()) {
                return i - 1;
            }
            anonymousClass1.next();
            i++;
        } while (i >= 0);
        CollectionsKt__CollectionsKt.throwCountOverflow();
        throw null;
    }

    /* JADX WARN: Type inference failed for: r9v2, types: [kotlin.coroutines.jvm.internal.RestrictedSuspendLambda, kotlin.jvm.functions.Function2] */
    public final float computeHeight(NotificationStackScrollLayout notificationStackScrollLayout, int i, float f, String str) {
        Object objInvoke;
        boolean z = NotificationStackSizeCalculatorKt.DEBUG;
        if (z) {
            Log.d("NotifStackSizeCalc", "\n");
        }
        if (z) {
            Log.d("NotifStackSizeCalc", "computeHeight --- reason: ".concat(str));
        }
        SequencesKt__SequenceBuilderKt$sequence$$inlined$Sequence$1 sequencesKt__SequenceBuilderKt$sequence$$inlined$Sequence$1Sequence = SequencesKt__SequenceBuilderKt.sequence(new NotificationStackSizeCalculator$computeHeightPerNotificationLimit$1(this, notificationStackScrollLayout, f, null));
        int i2 = 0;
        NotificationStackSizeCalculator$$ExternalSyntheticLambda0 notificationStackSizeCalculator$$ExternalSyntheticLambda0 = new NotificationStackSizeCalculator$$ExternalSyntheticLambda0(i2);
        notificationStackSizeCalculator$$ExternalSyntheticLambda0.f$0 = sequencesKt__SequenceBuilderKt$sequence$$inlined$Sequence$1Sequence;
        VarHandle.storeStoreFence();
        if (i >= 0) {
            SequenceBuilderIterator it = SequencesKt__SequenceBuilderKt.iterator(sequencesKt__SequenceBuilderKt$sequence$$inlined$Sequence$1Sequence.$block$inlined);
            while (true) {
                if (!it.hasNext()) {
                    objInvoke = notificationStackSizeCalculator$$ExternalSyntheticLambda0.invoke(Integer.valueOf(i));
                    break;
                }
                Object next = it.next();
                int i3 = i2 + 1;
                if (i == i2) {
                    objInvoke = next;
                    break;
                }
                i2 = i3;
            }
        } else {
            objInvoke = notificationStackSizeCalculator$$ExternalSyntheticLambda0.invoke(Integer.valueOf(i));
        }
        StackHeight stackHeight = (StackHeight) objInvoke;
        float f2 = stackHeight.notifsHeight;
        float f3 = stackHeight.notifsHeightSavingSpace;
        float f4 = stackHeight.shelfHeightWithSpaceBefore;
        boolean z2 = this.saveSpaceOnLockscreen;
        if (z2) {
            float f5 = f3 + f4;
            if (NotificationStackSizeCalculatorKt.DEBUG) {
                StringBuilder sb = new StringBuilder("--- computeHeight(maxNotifs=");
                sb.append(i);
                sb.append(", shelfHeight=");
                sb.append(f);
                sb.append(") -> ");
                CubicBezierEasing$$ExternalSyntheticOutline0.m(sb, f5, "=(", f3, "+");
                sb.append(f4);
                sb.append("), | saveSpaceOnLockscreen=");
                sb.append(z2);
                Log.d("NotifStackSizeCalc", sb.toString());
            }
            return f5;
        }
        float f6 = f2 + f4;
        if (NotificationStackSizeCalculatorKt.DEBUG) {
            StringBuilder sb2 = new StringBuilder("--- computeHeight(maxNotifs=");
            sb2.append(i);
            sb2.append(", shelfHeight=");
            sb2.append(f);
            sb2.append(") -> ");
            CubicBezierEasing$$ExternalSyntheticOutline0.m(sb2, f6, "=(", f2, "+");
            sb2.append(f4);
            sb2.append(") | saveSpaceOnLockscreen=");
            sb2.append(z2);
            Log.d("NotifStackSizeCalc", sb2.toString());
        }
        return f6;
    }

    public final int computeMaxKeyguardNotifications(NotificationStackScrollLayout notificationStackScrollLayout, float f, float f2, float f3) {
        boolean z = NotificationStackSizeCalculatorKt.DEBUG;
        if (z) {
            Log.d("NotifStackSizeCalc", "\n ");
        }
        if (z) {
            StringBuilder sbM = CubicBezierEasing$$ExternalSyntheticOutline0.m("computeMaxKeyguardNotifications ---\n\tnotifSpace ", f, "\n\tspaceForShelf ", f2, "\n\tshelfIntrinsicHeight ");
            sbM.append(f3);
            Log.d("NotifStackSizeCalc", sbM.toString());
        }
        if (f + f2 <= 0.0f) {
            if (z) {
                Log.d("NotifStackSizeCalc", "--- No space to show anything. maxNotifs=0");
            }
            return 0;
        }
        if (z) {
            Log.d("NotifStackSizeCalc", "\n");
        }
        SequencesKt__SequenceBuilderKt$sequence$$inlined$Sequence$1 sequencesKt__SequenceBuilderKt$sequence$$inlined$Sequence$1Sequence = SequencesKt__SequenceBuilderKt.sequence(new NotificationStackSizeCalculator$computeHeightPerNotificationLimit$1(this, notificationStackScrollLayout, f3, null));
        boolean zHasActiveMedia = this.mediaDataManager.hasActiveMedia();
        boolean z2 = zHasActiveMedia && !this.splitShadeStateController.shouldUseSplitNotificationShade(this.resources);
        if (z) {
            Log.d("NotifStackSizeCalc", "\tGet maxNotifWithoutSavingSpace ---");
        }
        NotificationStackSizeCalculator$$ExternalSyntheticLambda1 notificationStackSizeCalculator$$ExternalSyntheticLambda1 = new NotificationStackSizeCalculator$$ExternalSyntheticLambda1(0);
        notificationStackSizeCalculator$$ExternalSyntheticLambda1.f$0 = this;
        notificationStackSizeCalculator$$ExternalSyntheticLambda1.f$1 = f;
        notificationStackSizeCalculator$$ExternalSyntheticLambda1.f$2 = f2;
        VarHandle.storeStoreFence();
        int iLastIndexWhile = lastIndexWhile(sequencesKt__SequenceBuilderKt$sequence$$inlined$Sequence$1Sequence, notificationStackSizeCalculator$$ExternalSyntheticLambda1);
        int i = z2 ? 2 : 1;
        if (z) {
            StringBuilder sbM2 = KeyguardLogger$$ExternalSyntheticOutline0.m("\t---maxNotifWithoutSavingSpace=", iLastIndexWhile, " isMediaShowing=", zHasActiveMedia, "isMediaShowingInStack=");
            sbM2.append(z2);
            sbM2.append("minCountAtHeightWithoutConstraints=");
            sbM2.append(i);
            Log.d("NotifStackSizeCalc", sbM2.toString());
        }
        if (z) {
            Log.d("NotifStackSizeCalc", "\n");
        }
        if (iLastIndexWhile >= i) {
            this.saveSpaceOnLockscreen = false;
            if (z) {
                ExifInterface$$ExternalSyntheticOutline0.m(iLastIndexWhile, "\tDo NOT save space. maxNotifications=maxNotifWithoutSavingSpace=", "NotifStackSizeCalc");
            }
        } else {
            if (z) {
                Log.d("NotifStackSizeCalc", "\tSAVE space ---");
            }
            this.saveSpaceOnLockscreen = true;
            NotificationStackSizeCalculator$$ExternalSyntheticLambda1 notificationStackSizeCalculator$$ExternalSyntheticLambda12 = new NotificationStackSizeCalculator$$ExternalSyntheticLambda1(1);
            notificationStackSizeCalculator$$ExternalSyntheticLambda12.f$0 = this;
            notificationStackSizeCalculator$$ExternalSyntheticLambda12.f$1 = f;
            notificationStackSizeCalculator$$ExternalSyntheticLambda12.f$2 = f2;
            VarHandle.storeStoreFence();
            iLastIndexWhile = lastIndexWhile(sequencesKt__SequenceBuilderKt$sequence$$inlined$Sequence$1Sequence, notificationStackSizeCalculator$$ExternalSyntheticLambda12);
            if (z) {
                ExifInterface$$ExternalSyntheticOutline0.m(iLastIndexWhile, "\t--- maxNotifications=", "NotifStackSizeCalc");
            }
        }
        TransformingSequence transformingSequence = new TransformingSequence(ConvenienceExtensionsKt.getChildren(notificationStackScrollLayout), new NotificationStackSizeCalculator$$ExternalSyntheticLambda4());
        NotificationStackSizeCalculator$$ExternalSyntheticLambda0 notificationStackSizeCalculator$$ExternalSyntheticLambda0 = new NotificationStackSizeCalculator$$ExternalSyntheticLambda0(1);
        notificationStackSizeCalculator$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        for (ExpandableView expandableView : SequencesKt.toList(SequencesKt.filter(transformingSequence, notificationStackSizeCalculator$$ExternalSyntheticLambda0))) {
            if (expandableView instanceof ExpandableNotificationRow) {
                ((ExpandableNotificationRow) expandableView).mSaveSpaceOnLockscreen = this.saveSpaceOnLockscreen;
            }
        }
        if (onLockscreen()) {
            boolean z3 = this.maxNotificationsExcludesMedia && z2;
            int iIntValue = ((Number) this.maxKeyguardNotifications$delegate.getValue(this, $$delegatedProperties[0])).intValue();
            if (z3 && iIntValue != Integer.MAX_VALUE) {
                iIntValue++;
            }
            iLastIndexWhile = Math.min(iIntValue, iLastIndexWhile);
        }
        int iMax = Math.max(0, iLastIndexWhile);
        boolean z4 = NotificationStackSizeCalculatorKt.DEBUG;
        if (z4) {
            StringBuilder sbM3 = CubicBezierEasing$$ExternalSyntheticOutline0.m("--- computeMaxKeyguardNotifications( notifSpace=", f, " shelfSpace=", f2, " shelfHeight=");
            sbM3.append(f3);
            sbM3.append(") -> ");
            sbM3.append(iMax);
            sbM3.append("");
            Log.d("NotifStackSizeCalc", sbM3.toString());
        }
        if (z4) {
            Log.d("NotifStackSizeCalc", "\n");
        }
        return iMax;
    }

    public final SpaceNeeded getSpaceNeeded(ExpandableView expandableView, int i, ExpandableView expandableView2, NotificationStackScrollLayout notificationStackScrollLayout, boolean z) {
        ExpandableView expandableView3;
        float fFloatValue;
        float minHeight;
        EntryAdapter entryAdapter;
        isShowable(expandableView, z);
        float heightWithoutLockscreenConstraints = expandableView.getHeightWithoutLockscreenConstraints();
        if (i == 0) {
            fFloatValue = 0.0f;
            expandableView3 = expandableView;
        } else {
            StackScrollAlgorithm stackScrollAlgorithm = notificationStackScrollLayout.mStackScrollAlgorithm;
            NotificationSectionsManager notificationSectionsManager = notificationStackScrollLayout.mSectionsManager;
            AmbientState ambientState = notificationStackScrollLayout.mAmbientState;
            expandableView3 = expandableView;
            fFloatValue = ((Number) this.dividerHeight$delegate.getValue(this, $$delegatedProperties[1])).floatValue() + stackScrollAlgorithm.getGapHeightForChild(notificationSectionsManager, i, expandableView3, expandableView2, ambientState.mFractionToShade, ambientState.isOnKeyguard());
        }
        boolean z2 = expandableView3 instanceof ExpandableNotificationRow;
        boolean z3 = z2 && (entryAdapter = ((ExpandableNotificationRow) expandableView3).mEntryAdapter) != null && entryAdapter.canPeek();
        if (z) {
            if (z2) {
                if (!z3) {
                    ExpandableNotificationRow expandableNotificationRow = (ExpandableNotificationRow) expandableView3;
                    if (expandableNotificationRow.isPromotedOngoing() || (expandableNotificationRow.mIsBundle && expandableNotificationRow.isGroupExpanded$1())) {
                    }
                }
                minHeight = heightWithoutLockscreenConstraints;
            }
            minHeight = expandableView3.getMinHeight(true);
        } else {
            minHeight = heightWithoutLockscreenConstraints;
        }
        float f = minHeight + fFloatValue;
        if (z) {
            heightWithoutLockscreenConstraints = expandableView3.getMinHeight(true);
        }
        float f2 = heightWithoutLockscreenConstraints + fFloatValue;
        SpaceNeeded spaceNeeded = new SpaceNeeded();
        spaceNeeded.whenEnoughSpace = f;
        spaceNeeded.whenSavingSpace = f2;
        VarHandle.storeStoreFence();
        return spaceNeeded;
    }

    public final boolean onLockscreen() {
        return this.statusBarStateController.mState == 1 && this.lockscreenShadeTransitionController.getFractionToShade() == 0.0f;
    }

    public final void updateResources() {
        int integer = this.resources.getInteger(R.integer.keyguard_max_notification_count);
        if (integer < 0) {
            integer = Integer.MAX_VALUE;
        }
        KProperty[] kPropertyArr = $$delegatedProperties;
        KProperty kProperty = kPropertyArr[0];
        this.maxKeyguardNotifications$delegate.value = Integer.valueOf(integer);
        this.maxNotificationsExcludesMedia = true;
        float fMax = Math.max(1.0f, this.resources.getDimensionPixelSize(R.dimen.notification_divider_height));
        KProperty kProperty2 = kPropertyArr[1];
        this.dividerHeight$delegate.value = Float.valueOf(fMax);
    }
}
