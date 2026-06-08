package com.android.systemui.statusbar;

import android.R;
import android.app.Notification;
import android.graphics.drawable.Drawable;
import android.service.notification.StatusBarNotification;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.NotificationHeaderView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.android.internal.widget.ImageFloatingTextView;
import com.android.systemui.statusbar.notification.collection.EntryAdapter;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.NotificationContentView;
import com.android.systemui.statusbar.notification.row.wrapper.NotificationViewWrapper;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NotificationGroupingUtil {
    public static final AppNameApplicator APP_NAME_APPLICATOR;
    public static final AppNameComparator APP_NAME_COMPARATOR;
    public static final AnonymousClass1 TEXT_VIEW_COMPARATOR;
    public static final AnonymousClass1 VISIBILITY_APPLICATOR;
    public final HashSet mDividers;
    public final ArrayList mProcessors;
    public final ExpandableNotificationRow mRow;
    public static final AnonymousClass1 BADGE_COMPARATOR = new AnonymousClass1(2);
    public static final AnonymousClass1 LEFT_ICON_APPLICATOR = new AnonymousClass1(1);
    static final DataExtractor ICON_EXTRACTOR = new AnonymousClass1(0);

    /* JADX INFO: renamed from: com.android.systemui.statusbar.NotificationGroupingUtil$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public class AnonymousClass1 implements DataExtractor, ViewComparator {
        public static final int[] MARGIN_ADJUSTED_VIEWS = {R.id.textCapCharacters, R.id.bevel, R.id.title, R.id.notification_progress_end_icon, R.id.notification_material_reply_text_3, R.id.old_app_action};
        public final /* synthetic */ int $r8$classId;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // com.android.systemui.statusbar.NotificationGroupingUtil.ViewComparator
        public boolean compare(View view, View view2, Object obj, Object obj2) {
            switch (this.$r8$classId) {
                case 2:
                    return view.getVisibility() != 8;
                default:
                    TextView textView = (TextView) view;
                    return Objects.equals(textView == null ? "" : textView.getText(), ((TextView) view2).getText());
            }
        }

        @Override // com.android.systemui.statusbar.NotificationGroupingUtil.DataExtractor
        public Object extractData(ExpandableNotificationRow expandableNotificationRow) {
            if (expandableNotificationRow.mEntryAdapter.getSbn() != null) {
                return expandableNotificationRow.mEntryAdapter.getSbn().getNotification();
            }
            return null;
        }

        @Override // com.android.systemui.statusbar.NotificationGroupingUtil.ViewComparator
        public boolean isEmpty(View view) {
            switch (this.$r8$classId) {
                case 2:
                    if (view == null) {
                        return true;
                    }
                    return (view instanceof ImageView) && ((ImageView) view).getDrawable() == null;
                default:
                    return view == null || TextUtils.isEmpty(((TextView) view).getText());
            }
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AppNameApplicator extends AnonymousClass1 {
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AppNameComparator extends AnonymousClass1 {
        @Override // com.android.systemui.statusbar.NotificationGroupingUtil.AnonymousClass1, com.android.systemui.statusbar.NotificationGroupingUtil.ViewComparator
        public final boolean compare(View view, View view2, Object obj, Object obj2) {
            if (isEmpty(view2)) {
                return true;
            }
            return super.compare(view, view2, obj, obj2);
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    interface DataExtractor {
        Object extractData(ExpandableNotificationRow expandableNotificationRow);
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    class IconComparator implements ViewComparator {
        @Override // com.android.systemui.statusbar.NotificationGroupingUtil.ViewComparator
        public boolean compare(View view, View view2, Object obj, Object obj2) {
            return false;
        }

        @Override // com.android.systemui.statusbar.NotificationGroupingUtil.ViewComparator
        public final boolean isEmpty(View view) {
            return false;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Processor {
        public final AnonymousClass1 mApplicator;
        public boolean mApply;
        public final ViewComparator mComparator;
        public final DataExtractor mExtractor;
        public final int mId;
        public Object mParentData;
        public final ExpandableNotificationRow mParentRow;
        public View mParentView;

        public Processor(ExpandableNotificationRow expandableNotificationRow, int i, DataExtractor dataExtractor, ViewComparator viewComparator, AnonymousClass1 anonymousClass1) {
            this.mId = i;
            this.mExtractor = dataExtractor;
            this.mApplicator = anonymousClass1;
            this.mComparator = viewComparator;
            this.mParentRow = expandableNotificationRow;
        }

        public final void apply(ExpandableNotificationRow expandableNotificationRow, boolean z) {
            boolean z2 = this.mApply && !z;
            if (expandableNotificationRow.mIsSummaryWithChildren) {
                applyToView(expandableNotificationRow.getNotificationViewWrapper().getNotificationHeader(), z2, z);
                return;
            }
            applyToView(expandableNotificationRow.mPrivateLayout.mContractedChild, z2, z);
            applyToView(expandableNotificationRow.mPrivateLayout.mHeadsUpChild, z2, z);
            applyToView(expandableNotificationRow.mPrivateLayout.mExpandedChild, z2, z);
        }

        public final void applyToView(View view, boolean z, boolean z2) {
            View viewFindViewById;
            if (view == null || (viewFindViewById = view.findViewById(this.mId)) == null || this.mComparator.isEmpty(viewFindViewById)) {
                return;
            }
            switch (this.mApplicator.$r8$classId) {
                case 1:
                    Integer num = 1;
                    ImageView imageView = (ImageView) viewFindViewById.findViewById(R.id.layoutDirection);
                    if (imageView != null) {
                        ImageView imageView2 = (ImageView) viewFindViewById.findViewById(R.id.rtl);
                        boolean z3 = imageView2 != null && num.equals(imageView2.getTag(R.id.tag_margin_end_when_icon_visible));
                        if (num.equals(imageView.getTag(R.id.textAutoCorrect))) {
                            Drawable drawable = null;
                            Drawable drawable2 = imageView2 == null ? null : imageView2.getDrawable();
                            if (z && !z3) {
                                drawable = drawable2;
                            }
                            imageView.setImageDrawable(drawable);
                        }
                        imageView.setVisibility((!z || imageView.getDrawable() == null) ? 8 : 0);
                        if (imageView2 != null) {
                            boolean z4 = (z3 || !z) && imageView2.getDrawable() != null;
                            imageView2.setVisibility(z4 ? 0 : 8);
                            for (int i = 0; i < 6; i++) {
                                ImageFloatingTextView imageFloatingTextViewFindViewById = viewFindViewById.findViewById(AnonymousClass1.MARGIN_ADJUSTED_VIEWS[i]);
                                if (imageFloatingTextViewFindViewById != null) {
                                    if (imageFloatingTextViewFindViewById instanceof ImageFloatingTextView) {
                                        imageFloatingTextViewFindViewById.setHasImage(z4);
                                    } else {
                                        Integer num2 = (Integer) imageFloatingTextViewFindViewById.getTag(z4 ? R.id.tag_uses_right_icon_drawable : R.id.tag_top_override);
                                        if (num2 != null) {
                                            int iComplexToDimensionPixelOffset = TypedValue.complexToDimensionPixelOffset(num2.intValue(), imageFloatingTextViewFindViewById.getResources().getDisplayMetrics());
                                            if (imageFloatingTextViewFindViewById instanceof NotificationHeaderView) {
                                                ((NotificationHeaderView) imageFloatingTextViewFindViewById).setTopLineExtraMarginEnd(iComplexToDimensionPixelOffset);
                                            } else {
                                                ViewGroup.LayoutParams layoutParams = imageFloatingTextViewFindViewById.getLayoutParams();
                                                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                                                    ((ViewGroup.MarginLayoutParams) layoutParams).setMarginEnd(iComplexToDimensionPixelOffset);
                                                    imageFloatingTextViewFindViewById.setLayoutParams(layoutParams);
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        break;
                    }
                    break;
                default:
                    viewFindViewById.setVisibility(z ? 8 : 0);
                    break;
            }
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface ViewComparator {
        boolean compare(View view, View view2, Object obj, Object obj2);

        boolean isEmpty(View view);
    }

    static {
        int i = 3;
        TEXT_VIEW_COMPARATOR = new AnonymousClass1(i);
        APP_NAME_COMPARATOR = new AppNameComparator(i);
        int i2 = 4;
        VISIBILITY_APPLICATOR = new AnonymousClass1(i2);
        APP_NAME_APPLICATOR = new AppNameApplicator(i2);
    }

    public NotificationGroupingUtil(ExpandableNotificationRow expandableNotificationRow) {
        ArrayList arrayList = new ArrayList();
        this.mProcessors = arrayList;
        HashSet hashSet = new HashSet();
        this.mDividers = hashSet;
        this.mRow = expandableNotificationRow;
        final int i = 0;
        IconComparator iconComparator = new IconComparator(this) { // from class: com.android.systemui.statusbar.NotificationGroupingUtil.2
            public final /* synthetic */ NotificationGroupingUtil this$0;

            {
                this.this$0 = this;
            }

            @Override // com.android.systemui.statusbar.NotificationGroupingUtil.IconComparator, com.android.systemui.statusbar.NotificationGroupingUtil.ViewComparator
            public final boolean compare(View view, View view2, Object obj, Object obj2) {
                switch (i) {
                    case 0:
                        if (this.this$0.mRow.mIsShowingAppIcon) {
                            return true;
                        }
                        if ((obj == null || obj2 == null) ? false : ((Notification) obj).getSmallIcon().sameAs(((Notification) obj2).getSmallIcon())) {
                            if ((obj != null || obj2 == null) && (obj == null || obj2 != null) && ((Notification) obj).color == ((Notification) obj2).color) {
                                return true;
                            }
                        }
                        return false;
                    default:
                        if (this.this$0.mRow.mIsShowingAppIcon) {
                            return false;
                        }
                        if ((obj == null || obj2 == null) ? false : ((Notification) obj).getSmallIcon().sameAs(((Notification) obj2).getSmallIcon())) {
                            if (!((obj != null || obj2 == null) && (obj == null || obj2 != null) && ((Notification) obj).color == ((Notification) obj2).color)) {
                                return false;
                            }
                        }
                        return true;
                }
            }
        };
        final int i2 = 1;
        new IconComparator(this) { // from class: com.android.systemui.statusbar.NotificationGroupingUtil.2
            public final /* synthetic */ NotificationGroupingUtil this$0;

            {
                this.this$0 = this;
            }

            @Override // com.android.systemui.statusbar.NotificationGroupingUtil.IconComparator, com.android.systemui.statusbar.NotificationGroupingUtil.ViewComparator
            public final boolean compare(View view, View view2, Object obj, Object obj2) {
                switch (i2) {
                    case 0:
                        if (this.this$0.mRow.mIsShowingAppIcon) {
                            return true;
                        }
                        if ((obj == null || obj2 == null) ? false : ((Notification) obj).getSmallIcon().sameAs(((Notification) obj2).getSmallIcon())) {
                            if ((obj != null || obj2 == null) && (obj == null || obj2 != null) && ((Notification) obj).color == ((Notification) obj2).color) {
                                return true;
                            }
                        }
                        return false;
                    default:
                        if (this.this$0.mRow.mIsShowingAppIcon) {
                            return false;
                        }
                        if ((obj == null || obj2 == null) ? false : ((Notification) obj).getSmallIcon().sameAs(((Notification) obj2).getSmallIcon())) {
                            if (!((obj != null || obj2 == null) && (obj == null || obj2 != null) && ((Notification) obj).color == ((Notification) obj2).color)) {
                                return false;
                            }
                        }
                        return true;
                }
            }
        };
        DataExtractor dataExtractor = ICON_EXTRACTOR;
        AnonymousClass1 anonymousClass1 = VISIBILITY_APPLICATOR;
        arrayList.add(new Processor(expandableNotificationRow, R.id.icon, dataExtractor, iconComparator, anonymousClass1));
        arrayList.add(new Processor(expandableNotificationRow, R.id.stub, dataExtractor, iconComparator, LEFT_ICON_APPLICATOR));
        arrayList.add(new Processor(expandableNotificationRow, R.id.progress_percent, null, BADGE_COMPARATOR, anonymousClass1));
        arrayList.add(new Processor(expandableNotificationRow, R.id.anyRtl, null, APP_NAME_COMPARATOR, APP_NAME_APPLICATOR));
        arrayList.add(new Processor(expandableNotificationRow, R.id.hard_keyboard_section, null, TEXT_VIEW_COMPARATOR, anonymousClass1));
        hashSet.add(Integer.valueOf(R.id.hard_keyboard_switch));
        hashSet.add(Integer.valueOf(R.id.hdpi));
        hashSet.add(Integer.valueOf(R.id.time_layout));
    }

    public final void sanitizeTopLine(ViewGroup viewGroup, ExpandableNotificationRow expandableNotificationRow) {
        int i;
        View childAt;
        boolean z;
        if (viewGroup == null) {
            return;
        }
        int childCount = viewGroup.getChildCount();
        View viewFindViewById = viewGroup.findViewById(R.id.timePickerLayout);
        int i2 = 0;
        while (true) {
            if (i2 >= childCount) {
                break;
            }
            View childAt2 = viewGroup.getChildAt(i2);
            if (!(childAt2 instanceof TextView) || childAt2.getVisibility() == 8 || this.mDividers.contains(Integer.valueOf(childAt2.getId())) || childAt2 == viewFindViewById) {
                i2++;
            } else if (showsTime(expandableNotificationRow)) {
                break;
            } else {
                i = 8;
            }
        }
        i = 0;
        viewFindViewById.setVisibility(i);
        View view = null;
        int i3 = 0;
        while (i3 < childCount) {
            View childAt3 = viewGroup.getChildAt(i3);
            if (this.mDividers.contains(Integer.valueOf(childAt3.getId()))) {
                while (true) {
                    i3++;
                    if (i3 >= childCount) {
                        break;
                    }
                    childAt = viewGroup.getChildAt(i3);
                    if (this.mDividers.contains(Integer.valueOf(childAt.getId()))) {
                        i3--;
                        break;
                    } else if (childAt.getVisibility() != 8 && (childAt instanceof TextView)) {
                        if (view != null) {
                            z = true;
                        }
                    }
                }
                childAt = view;
                z = false;
                childAt3.setVisibility(z ? 0 : 8);
                view = childAt;
            } else if (childAt3.getVisibility() != 8 && (childAt3 instanceof TextView)) {
                view = childAt3;
            }
            i3++;
        }
    }

    public final void sanitizeTopLineViews(ExpandableNotificationRow expandableNotificationRow) {
        if (expandableNotificationRow.mIsSummaryWithChildren) {
            sanitizeTopLine(expandableNotificationRow.getNotificationViewWrapper().getNotificationHeader(), expandableNotificationRow);
            return;
        }
        NotificationContentView notificationContentView = expandableNotificationRow.mPrivateLayout;
        View view = notificationContentView.mContractedChild;
        if (view != null) {
            sanitizeTopLine((ViewGroup) view.findViewById(R.id.old_app_action), expandableNotificationRow);
        }
        View view2 = notificationContentView.mHeadsUpChild;
        if (view2 != null) {
            sanitizeTopLine((ViewGroup) view2.findViewById(R.id.old_app_action), expandableNotificationRow);
        }
        View view3 = notificationContentView.mExpandedChild;
        if (view3 != null) {
            sanitizeTopLine((ViewGroup) view3.findViewById(R.id.old_app_action), expandableNotificationRow);
        }
    }

    public boolean showsTime(ExpandableNotificationRow expandableNotificationRow) {
        EntryAdapter entryAdapter = expandableNotificationRow.mEntryAdapter;
        StatusBarNotification sbn = entryAdapter != null ? entryAdapter.getSbn() : null;
        return sbn != null && sbn.getNotification().showsTime();
    }

    public final void updateChildrenAppearance() {
        ArrayList arrayList;
        View view;
        View viewFindViewById;
        ExpandableNotificationRow expandableNotificationRow = this.mRow;
        List attachedChildren = expandableNotificationRow.getAttachedChildren();
        if (attachedChildren == null || !expandableNotificationRow.mIsSummaryWithChildren) {
            return;
        }
        int i = 0;
        while (true) {
            Object objExtractData = null;
            if (i >= this.mProcessors.size()) {
                break;
            }
            Processor processor = (Processor) this.mProcessors.get(i);
            ExpandableNotificationRow expandableNotificationRow2 = processor.mParentRow;
            NotificationViewWrapper notificationViewWrapper = expandableNotificationRow2.getNotificationViewWrapper();
            View notificationHeader = notificationViewWrapper == null ? null : notificationViewWrapper.getNotificationHeader();
            processor.mParentView = notificationHeader == null ? null : notificationHeader.findViewById(processor.mId);
            DataExtractor dataExtractor = processor.mExtractor;
            if (dataExtractor != null) {
                objExtractData = dataExtractor.extractData(expandableNotificationRow2);
            }
            processor.mParentData = objExtractData;
            processor.mApply = !processor.mComparator.isEmpty(processor.mParentView);
            i++;
        }
        int i2 = 0;
        while (true) {
            arrayList = (ArrayList) attachedChildren;
            if (i2 >= arrayList.size()) {
                break;
            }
            ExpandableNotificationRow expandableNotificationRow3 = (ExpandableNotificationRow) arrayList.get(i2);
            for (int i3 = 0; i3 < this.mProcessors.size(); i3++) {
                Processor processor2 = (Processor) this.mProcessors.get(i3);
                if (processor2.mApply && (view = expandableNotificationRow3.mPrivateLayout.mContractedChild) != null && (viewFindViewById = view.findViewById(processor2.mId)) != null) {
                    DataExtractor dataExtractor2 = processor2.mExtractor;
                    processor2.mApply = processor2.mComparator.compare(processor2.mParentView, viewFindViewById, processor2.mParentData, dataExtractor2 == null ? null : dataExtractor2.extractData(expandableNotificationRow3));
                }
            }
            i2++;
        }
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            ExpandableNotificationRow expandableNotificationRow4 = (ExpandableNotificationRow) arrayList.get(i4);
            for (int i5 = 0; i5 < this.mProcessors.size(); i5++) {
                ((Processor) this.mProcessors.get(i5)).apply(expandableNotificationRow4, false);
            }
            sanitizeTopLineViews(expandableNotificationRow4);
        }
    }
}
