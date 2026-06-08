package com.android.systemui.statusbar.notification.stack;

import android.util.SparseArray;
import android.view.View;
import com.android.systemui.media.controls.ui.controller.KeyguardMediaController;
import com.android.systemui.statusbar.notification.SourceType$Companion$from$1;
import com.android.systemui.statusbar.notification.collection.EntryAdapter;
import com.android.systemui.statusbar.notification.collection.render.MediaContainerController;
import com.android.systemui.statusbar.notification.collection.render.SectionHeaderController;
import com.android.systemui.statusbar.notification.collection.render.SectionHeaderNodeControllerImpl;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.ExpandableView;
import com.android.systemui.statusbar.policy.ConfigurationController;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt$asSequence$$inlined$Sequence$1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NotificationSectionsManager {
    public static final SourceType$Companion$from$1 SECTION;
    public final SectionHeaderController alertingHeaderController;
    public final ConfigurationController configurationController;
    public final NotificationSectionsManager$configurationListener$1 configurationListener;
    public final SectionHeaderController incomingHeaderController;
    public boolean initialized;
    public final KeyguardMediaController keyguardMediaController;
    public final MediaContainerController mediaContainerController;
    public final SectionHeaderController newsHeaderController;
    public final NotificationRoundnessManager notificationRoundnessManager;
    public NotificationStackScrollLayout parent;
    public final SectionHeaderController peopleHeaderController;
    public final SectionHeaderController promoHeaderController;
    public final SectionHeaderController recsHeaderController;
    public final SectionHeaderController silentHeaderController;
    public final SectionHeaderController socialHeaderController;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract class SectionBounds {

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class Many extends SectionBounds {
            public final ExpandableView first;
            public final ExpandableView last;

            public Many(ExpandableView expandableView, ExpandableView expandableView2) {
                this.first = expandableView;
                this.last = expandableView2;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Many)) {
                    return false;
                }
                Many many = (Many) obj;
                return Intrinsics.areEqual(this.first, many.first) && Intrinsics.areEqual(this.last, many.last);
            }

            public final int hashCode() {
                return this.last.hashCode() + (this.first.hashCode() * 31);
            }

            public final String toString() {
                return "Many(first=" + this.first + ", last=" + this.last + ")";
            }
        }

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class None extends SectionBounds {
            public static final None INSTANCE = new None();
        }

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class One extends SectionBounds {
            public ExpandableView lone;

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof One) && Intrinsics.areEqual(this.lone, ((One) obj).lone);
            }

            public final int hashCode() {
                return this.lone.hashCode();
            }

            public final String toString() {
                return "One(lone=" + this.lone + ")";
            }
        }

        public static boolean setFirstAndLastVisibleChildren(NotificationSection notificationSection, ExpandableView expandableView, ExpandableView expandableView2) {
            boolean z = notificationSection.mFirstVisibleChild != expandableView;
            notificationSection.mFirstVisibleChild = expandableView;
            boolean z2 = notificationSection.mLastVisibleChild != expandableView2;
            notificationSection.mLastVisibleChild = expandableView2;
            return z || z2;
        }
    }

    static {
        SourceType$Companion$from$1 sourceType$Companion$from$1 = new SourceType$Companion$from$1();
        sourceType$Companion$from$1.$name = "Section";
        VarHandle.storeStoreFence();
        SECTION = sourceType$Companion$from$1;
    }

    public NotificationSectionsManager(ConfigurationController configurationController, KeyguardMediaController keyguardMediaController, MediaContainerController mediaContainerController, NotificationRoundnessManager notificationRoundnessManager, SectionHeaderController sectionHeaderController, SectionHeaderController sectionHeaderController2, SectionHeaderController sectionHeaderController3, SectionHeaderController sectionHeaderController4, SectionHeaderController sectionHeaderController5, SectionHeaderController sectionHeaderController6, SectionHeaderController sectionHeaderController7, SectionHeaderController sectionHeaderController8) {
        this.configurationController = configurationController;
        this.keyguardMediaController = keyguardMediaController;
        this.mediaContainerController = mediaContainerController;
        this.notificationRoundnessManager = notificationRoundnessManager;
        this.incomingHeaderController = sectionHeaderController;
        this.peopleHeaderController = sectionHeaderController2;
        this.alertingHeaderController = sectionHeaderController3;
        this.silentHeaderController = sectionHeaderController4;
        this.newsHeaderController = sectionHeaderController5;
        this.socialHeaderController = sectionHeaderController6;
        this.recsHeaderController = sectionHeaderController7;
        this.promoHeaderController = sectionHeaderController8;
        NotificationSectionsManager$configurationListener$1 notificationSectionsManager$configurationListener$1 = new NotificationSectionsManager$configurationListener$1();
        notificationSectionsManager$configurationListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.configurationListener = notificationSectionsManager$configurationListener$1;
    }

    public final boolean beginsSection(View view, View view2) {
        return (view == ((SectionHeaderNodeControllerImpl) this.silentHeaderController)._view || view == this.mediaContainerController.mediaContainerView || view == ((SectionHeaderNodeControllerImpl) this.peopleHeaderController)._view || view == ((SectionHeaderNodeControllerImpl) this.alertingHeaderController)._view || view == ((SectionHeaderNodeControllerImpl) this.incomingHeaderController)._view || view == ((SectionHeaderNodeControllerImpl) this.newsHeaderController)._view || view == ((SectionHeaderNodeControllerImpl) this.socialHeaderController)._view || view == ((SectionHeaderNodeControllerImpl) this.recsHeaderController)._view || view == ((SectionHeaderNodeControllerImpl) this.promoHeaderController)._view || !Intrinsics.areEqual(getBucket(view), getBucket(view2))) && !(view2 instanceof OnboardingAffordanceView);
    }

    public final Integer getBucket(View view) {
        EntryAdapter entryAdapter;
        if (view == ((SectionHeaderNodeControllerImpl) this.silentHeaderController)._view) {
            return 6;
        }
        if (view == ((SectionHeaderNodeControllerImpl) this.incomingHeaderController)._view) {
            return 2;
        }
        if (view == this.mediaContainerController.mediaContainerView) {
            return 1;
        }
        if (view == ((SectionHeaderNodeControllerImpl) this.peopleHeaderController)._view) {
            return 4;
        }
        if (view == ((SectionHeaderNodeControllerImpl) this.alertingHeaderController)._view) {
            return 5;
        }
        if (view == ((SectionHeaderNodeControllerImpl) this.newsHeaderController)._view) {
            return 10;
        }
        if (view == ((SectionHeaderNodeControllerImpl) this.socialHeaderController)._view) {
            return 11;
        }
        if (view == ((SectionHeaderNodeControllerImpl) this.recsHeaderController)._view) {
            return 12;
        }
        if (view == ((SectionHeaderNodeControllerImpl) this.promoHeaderController)._view) {
            return 13;
        }
        if (!(view instanceof ExpandableNotificationRow) || (entryAdapter = ((ExpandableNotificationRow) view).mEntryAdapter) == null) {
            return null;
        }
        return Integer.valueOf(entryAdapter.getSectionBucket());
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void reinflateViews() {
        /*
            r8 = this;
            com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout r0 = r8.parent
            r1 = 0
            if (r0 != 0) goto L6
            r0 = r1
        L6:
            com.android.systemui.statusbar.notification.collection.render.SectionHeaderController r2 = r8.silentHeaderController
            com.android.systemui.statusbar.notification.collection.render.SectionHeaderNodeControllerImpl r2 = (com.android.systemui.statusbar.notification.collection.render.SectionHeaderNodeControllerImpl) r2
            r2.reinflateView(r0)
            com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout r0 = r8.parent
            if (r0 != 0) goto L12
            r0 = r1
        L12:
            com.android.systemui.statusbar.notification.collection.render.SectionHeaderController r2 = r8.alertingHeaderController
            com.android.systemui.statusbar.notification.collection.render.SectionHeaderNodeControllerImpl r2 = (com.android.systemui.statusbar.notification.collection.render.SectionHeaderNodeControllerImpl) r2
            r2.reinflateView(r0)
            com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout r0 = r8.parent
            if (r0 != 0) goto L1e
            r0 = r1
        L1e:
            com.android.systemui.statusbar.notification.collection.render.SectionHeaderController r2 = r8.peopleHeaderController
            com.android.systemui.statusbar.notification.collection.render.SectionHeaderNodeControllerImpl r2 = (com.android.systemui.statusbar.notification.collection.render.SectionHeaderNodeControllerImpl) r2
            r2.reinflateView(r0)
            com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout r0 = r8.parent
            if (r0 != 0) goto L2a
            r0 = r1
        L2a:
            com.android.systemui.statusbar.notification.collection.render.SectionHeaderController r2 = r8.incomingHeaderController
            com.android.systemui.statusbar.notification.collection.render.SectionHeaderNodeControllerImpl r2 = (com.android.systemui.statusbar.notification.collection.render.SectionHeaderNodeControllerImpl) r2
            r2.reinflateView(r0)
            com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout r0 = r8.parent
            if (r0 != 0) goto L36
            r0 = r1
        L36:
            com.android.systemui.statusbar.notification.collection.render.MediaContainerController r2 = r8.mediaContainerController
            com.android.systemui.statusbar.notification.stack.MediaContainerView r3 = r2.mediaContainerView
            r4 = -1
            if (r3 == 0) goto L4e
            r3.removeFromTransientContainer()
            android.view.ViewParent r5 = r3.getParent()
            if (r5 != r0) goto L4e
            int r5 = r0.indexOfChild(r3)
            r0.removeView(r3)
            goto L4f
        L4e:
            r5 = r4
        L4f:
            android.view.LayoutInflater r3 = r2.layoutInflater
            r6 = 2131558661(0x7f0d0105, float:1.8742644E38)
            r7 = 0
            android.view.View r3 = r3.inflate(r6, r0, r7)
            com.android.systemui.statusbar.notification.stack.MediaContainerView r3 = (com.android.systemui.statusbar.notification.stack.MediaContainerView) r3
            if (r5 == r4) goto L60
            r0.addView(r3, r5)
        L60:
            r2.mediaContainerView = r3
            com.android.systemui.media.controls.ui.controller.KeyguardMediaController r0 = r8.keyguardMediaController
            r0.attachSinglePaneContainer(r3)
            com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout r0 = r8.parent
            if (r0 != 0) goto L6c
            r0 = r1
        L6c:
            com.android.systemui.statusbar.notification.collection.render.SectionHeaderController r2 = r8.newsHeaderController
            com.android.systemui.statusbar.notification.collection.render.SectionHeaderNodeControllerImpl r2 = (com.android.systemui.statusbar.notification.collection.render.SectionHeaderNodeControllerImpl) r2
            r2.reinflateView(r0)
            com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout r0 = r8.parent
            if (r0 != 0) goto L78
            r0 = r1
        L78:
            com.android.systemui.statusbar.notification.collection.render.SectionHeaderController r2 = r8.socialHeaderController
            com.android.systemui.statusbar.notification.collection.render.SectionHeaderNodeControllerImpl r2 = (com.android.systemui.statusbar.notification.collection.render.SectionHeaderNodeControllerImpl) r2
            r2.reinflateView(r0)
            com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout r0 = r8.parent
            if (r0 != 0) goto L84
            r0 = r1
        L84:
            com.android.systemui.statusbar.notification.collection.render.SectionHeaderController r2 = r8.recsHeaderController
            com.android.systemui.statusbar.notification.collection.render.SectionHeaderNodeControllerImpl r2 = (com.android.systemui.statusbar.notification.collection.render.SectionHeaderNodeControllerImpl) r2
            r2.reinflateView(r0)
            com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout r0 = r8.parent
            if (r0 != 0) goto L90
            goto L91
        L90:
            r1 = r0
        L91:
            com.android.systemui.statusbar.notification.collection.render.SectionHeaderController r8 = r8.promoHeaderController
            com.android.systemui.statusbar.notification.collection.render.SectionHeaderNodeControllerImpl r8 = (com.android.systemui.statusbar.notification.collection.render.SectionHeaderNodeControllerImpl) r8
            r8.reinflateView(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.notification.stack.NotificationSectionsManager.reinflateViews():void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [com.android.systemui.statusbar.notification.stack.NotificationSectionsManager] */
    /* JADX WARN: Type inference failed for: r2v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v11, types: [com.android.systemui.statusbar.notification.stack.NotificationSectionsManager$SectionBounds$One, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v7 */
    public final void updateFirstAndLastViewsForAllSections(NotificationSection[] notificationSectionArr, List list) {
        NotificationRoundnessManager notificationRoundnessManager;
        SourceType$Companion$from$1 sourceType$Companion$from$1;
        boolean firstAndLastVisibleChildren;
        SectionBounds.Many many;
        ?? one;
        CollectionsKt___CollectionsKt$asSequence$$inlined$Sequence$1 collectionsKt___CollectionsKt$asSequence$$inlined$Sequence$1AsSequence = CollectionsKt.asSequence(list);
        int length = notificationSectionArr.length;
        SparseArray sparseArray = length < 0 ? new SparseArray() : new SparseArray(length);
        Iterator it = collectionsKt___CollectionsKt$asSequence$$inlined$Sequence$1AsSequence.$this_asSequence$inlined.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            Object obj = SectionBounds.None.INSTANCE;
            if (!zHasNext) {
                ArrayList arrayList = new ArrayList();
                for (NotificationSection notificationSection : notificationSectionArr) {
                    ExpandableView expandableView = notificationSection.mFirstVisibleChild;
                    if (expandableView != null) {
                        arrayList.add(expandableView);
                    }
                }
                Set<ExpandableView> mutableSet = CollectionsKt.toMutableSet(CollectionsKt.toSet(arrayList));
                ArrayList arrayList2 = new ArrayList();
                for (NotificationSection notificationSection2 : notificationSectionArr) {
                    ExpandableView expandableView2 = notificationSection2.mLastVisibleChild;
                    if (expandableView2 != null) {
                        arrayList2.add(expandableView2);
                    }
                }
                Set<ExpandableView> mutableSet2 = CollectionsKt.toMutableSet(CollectionsKt.toSet(arrayList2));
                boolean z = false;
                for (NotificationSection notificationSection3 : notificationSectionArr) {
                    Object obj2 = (SectionBounds) sparseArray.get(notificationSection3.mBucket);
                    if (obj2 == null) {
                        obj2 = obj;
                    }
                    if (obj2 instanceof SectionBounds.None) {
                        firstAndLastVisibleChildren = SectionBounds.setFirstAndLastVisibleChildren(notificationSection3, null, null);
                    } else if (obj2 instanceof SectionBounds.One) {
                        ExpandableView expandableView3 = ((SectionBounds.One) obj2).lone;
                        firstAndLastVisibleChildren = SectionBounds.setFirstAndLastVisibleChildren(notificationSection3, expandableView3, expandableView3);
                    } else {
                        if (!(obj2 instanceof SectionBounds.Many)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        SectionBounds.Many many2 = (SectionBounds.Many) obj2;
                        firstAndLastVisibleChildren = SectionBounds.setFirstAndLastVisibleChildren(notificationSection3, many2.first, many2.last);
                    }
                    z = firstAndLastVisibleChildren || z;
                }
                ArrayList arrayList3 = new ArrayList();
                for (NotificationSection notificationSection4 : notificationSectionArr) {
                    ExpandableView expandableView4 = notificationSection4.mFirstVisibleChild;
                    if (expandableView4 != null) {
                        arrayList3.add(expandableView4);
                    }
                }
                ArrayList arrayList4 = new ArrayList();
                for (NotificationSection notificationSection5 : notificationSectionArr) {
                    ExpandableView expandableView5 = notificationSection5.mLastVisibleChild;
                    if (expandableView5 != null) {
                        arrayList4.add(expandableView5);
                    }
                }
                int size = arrayList3.size();
                int i = 0;
                while (true) {
                    notificationRoundnessManager = this.notificationRoundnessManager;
                    sourceType$Companion$from$1 = SECTION;
                    if (i >= size) {
                        break;
                    }
                    Object obj3 = arrayList3.get(i);
                    i++;
                    ExpandableView expandableView6 = (ExpandableView) obj3;
                    if (!mutableSet.remove(expandableView6)) {
                        expandableView6.requestTopRoundness(1.0f, sourceType$Companion$from$1, expandableView6.isShown() && !notificationRoundnessManager.mAnimatedChildren.contains(expandableView6));
                    }
                }
                int size2 = arrayList4.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj4 = arrayList4.get(i2);
                    i2++;
                    ExpandableView expandableView7 = (ExpandableView) obj4;
                    if (!mutableSet2.remove(expandableView7)) {
                        expandableView7.requestBottomRoundness(1.0f, sourceType$Companion$from$1, expandableView7.isShown() && !notificationRoundnessManager.mAnimatedChildren.contains(expandableView7));
                    }
                }
                for (ExpandableView expandableView8 : mutableSet) {
                    expandableView8.requestTopRoundness(0.0f, sourceType$Companion$from$1, expandableView8.getRoundableState().targetView.isShown());
                }
                for (ExpandableView expandableView9 : mutableSet2) {
                    expandableView9.requestBottomRoundness(0.0f, sourceType$Companion$from$1, expandableView9.getRoundableState().targetView.isShown());
                }
                return;
            }
            ExpandableView expandableView10 = (ExpandableView) it.next();
            Integer bucket = getBucket(expandableView10);
            if (bucket == null) {
                throw new IllegalArgumentException("Cannot find section bucket for view");
            }
            int iIntValue = bucket.intValue();
            Object obj5 = sparseArray.get(iIntValue);
            if (obj5 != null) {
                obj = obj5;
            }
            SectionBounds sectionBounds = (SectionBounds) obj;
            if (sectionBounds instanceof SectionBounds.None) {
                one = new SectionBounds.One();
                one.lone = expandableView10;
                VarHandle.storeStoreFence();
            } else {
                if (sectionBounds instanceof SectionBounds.One) {
                    many = new SectionBounds.Many(((SectionBounds.One) sectionBounds).lone, expandableView10);
                } else {
                    if (!(sectionBounds instanceof SectionBounds.Many)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    many = new SectionBounds.Many(((SectionBounds.Many) sectionBounds).first, expandableView10);
                }
                one = many;
            }
            sparseArray.put(iIntValue, one);
        }
    }

    public static /* synthetic */ void getAlertingHeaderView$annotations() {
    }

    public static /* synthetic */ void getIncomingHeaderView$annotations() {
    }

    public static /* synthetic */ void getMediaControlsView$annotations() {
    }

    public static /* synthetic */ void getNewsHeaderView$annotations() {
    }

    public static /* synthetic */ void getPeopleHeaderView$annotations() {
    }

    public static /* synthetic */ void getPromoHeaderView$annotations() {
    }

    public static /* synthetic */ void getRecsHeaderView$annotations() {
    }

    public static /* synthetic */ void getSilentHeaderView$annotations() {
    }

    public static /* synthetic */ void getSocialHeaderView$annotations() {
    }
}
