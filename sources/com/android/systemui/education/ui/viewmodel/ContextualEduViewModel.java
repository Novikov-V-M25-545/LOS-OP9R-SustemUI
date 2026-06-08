package com.android.systemui.education.ui.viewmodel;

import android.content.res.Resources;
import com.android.systemui.contextualeducation.GestureType;
import com.android.systemui.education.domain.interactor.KeyboardTouchpadEduInteractor;
import com.android.systemui.education.shared.model.EducationInfo;
import com.android.systemui.education.shared.model.EducationUiType;
import com.android.systemui.statusbar.policy.AccessibilityManagerWrapper;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import kotlin.NoWhenBranchMatchedException;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__TransformKt$withIndex$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ContextualEduViewModel {
    public final ChannelFlowTransformLatest eduContent;
    public final Resources resources;

    public ContextualEduViewModel(Resources resources, KeyboardTouchpadEduInteractor keyboardTouchpadEduInteractor, AccessibilityManagerWrapper accessibilityManagerWrapper) {
        this.resources = resources;
        FlowKt__TransformKt$withIndex$$inlined$unsafeFlow$1 flowKt__TransformKt$withIndex$$inlined$unsafeFlow$1FilterNotNull = FlowKt.filterNotNull(keyboardTouchpadEduInteractor.educationTriggered);
        ContextualEduViewModel$special$$inlined$map$1 contextualEduViewModel$special$$inlined$map$1 = new ContextualEduViewModel$special$$inlined$map$1();
        contextualEduViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = flowKt__TransformKt$withIndex$$inlined$unsafeFlow$1FilterNotNull;
        contextualEduViewModel$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.eduContent = FlowKt.transformLatest(contextualEduViewModel$special$$inlined$map$1, new ContextualEduViewModel$timeout$$inlined$flatMapLatest$1(null, accessibilityManagerWrapper.mAccessibilityManager.getRecommendedTimeoutMillis(5000, 2), null));
    }

    public static final String access$getEduContent(ContextualEduViewModel contextualEduViewModel, EducationInfo educationInfo) {
        int i;
        EducationUiType educationUiType = educationInfo.educationUiType;
        GestureType gestureType = educationInfo.gestureType;
        if (educationUiType == EducationUiType.Notification) {
            int iOrdinal = gestureType.ordinal();
            if (iOrdinal == 0) {
                i = R.string.back_edu_notification_content;
            } else if (iOrdinal == 1) {
                i = R.string.home_edu_notification_content;
            } else if (iOrdinal == 2) {
                i = R.string.overview_edu_notification_content;
            } else {
                if (iOrdinal != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                i = R.string.all_apps_edu_notification_content;
            }
        } else {
            int iOrdinal2 = gestureType.ordinal();
            if (iOrdinal2 == 0) {
                i = R.string.back_edu_toast_content;
            } else if (iOrdinal2 == 1) {
                i = R.string.home_edu_toast_content;
            } else if (iOrdinal2 == 2) {
                i = R.string.overview_edu_toast_content;
            } else {
                if (iOrdinal2 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                i = R.string.all_apps_edu_toast_content;
            }
        }
        return contextualEduViewModel.resources.getString(i);
    }
}
