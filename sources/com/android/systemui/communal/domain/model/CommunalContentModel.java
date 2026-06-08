package com.android.systemui.communal.domain.model;

import android.appwidget.AppWidgetProviderInfo;
import android.content.ComponentName;
import android.graphics.Bitmap;
import android.widget.RemoteViews;
import androidx.appcompat.view.menu.SubMenuBuilder$$ExternalSyntheticOutline0;
import androidx.collection.MutableObjectList$$ExternalSyntheticOutline0;
import androidx.compose.animation.TransitionData$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;
import com.android.systemui.communal.shared.model.CommunalContentSize;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public interface CommunalContentModel {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class CtaTileInViewMode implements CommunalContentModel {
        @Override // com.android.systemui.communal.domain.model.CommunalContentModel
        public final String getKey() {
            return "cta_tile_in_view_mode";
        }

        @Override // com.android.systemui.communal.domain.model.CommunalContentModel
        public final CommunalContentSize getSize() {
            return CommunalContentSize.Responsive.m949boximpl(1);
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface Ongoing extends CommunalContentModel {
        long getCreatedTimestampMillis();

        void setSize(CommunalContentSize.Responsive responsive);
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Smartspace implements Ongoing {
        public long createdTimestampMillis;
        public String key;
        public RemoteViews remoteViews;
        public CommunalContentSize.Responsive size;

        @Override // com.android.systemui.communal.domain.model.CommunalContentModel.Ongoing
        public final long getCreatedTimestampMillis() {
            return this.createdTimestampMillis;
        }

        @Override // com.android.systemui.communal.domain.model.CommunalContentModel
        public final String getKey() {
            return this.key;
        }

        @Override // com.android.systemui.communal.domain.model.CommunalContentModel
        public final CommunalContentSize getSize() {
            return this.size;
        }

        @Override // com.android.systemui.communal.domain.model.CommunalContentModel.Ongoing
        public final void setSize(CommunalContentSize.Responsive responsive) {
            this.size = responsive;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Spacer implements CommunalContentModel {
        public final String key = "spacer_" + UUID.randomUUID();
        public final CommunalContentSize.Responsive size;

        public Spacer(CommunalContentSize.Responsive responsive) {
            this.size = responsive;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Spacer) && this.size.equals(((Spacer) obj).size);
        }

        @Override // com.android.systemui.communal.domain.model.CommunalContentModel
        public final String getKey() {
            return this.key;
        }

        @Override // com.android.systemui.communal.domain.model.CommunalContentModel
        public final CommunalContentSize getSize() {
            return this.size;
        }

        public final int hashCode() {
            return Integer.hashCode(this.size.span);
        }

        public final String toString() {
            return "Spacer(size=" + this.size + ")";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Tutorial implements CommunalContentModel {
        public final String key;
        public final CommunalContentSize.FixedSize size;

        public Tutorial(int i, CommunalContentSize.FixedSize fixedSize) {
            this.size = fixedSize;
            this.key = SubMenuBuilder$$ExternalSyntheticOutline0.m(i, "tutorial_");
        }

        @Override // com.android.systemui.communal.domain.model.CommunalContentModel
        public final String getKey() {
            return this.key;
        }

        @Override // com.android.systemui.communal.domain.model.CommunalContentModel
        public final CommunalContentSize getSize() {
            return this.size;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Umo implements Ongoing {
        public long createdTimestampMillis;
        public CommunalContentSize.Responsive minSize;
        public CommunalContentSize.Responsive size;

        @Override // com.android.systemui.communal.domain.model.CommunalContentModel.Ongoing
        public final long getCreatedTimestampMillis() {
            return this.createdTimestampMillis;
        }

        @Override // com.android.systemui.communal.domain.model.CommunalContentModel
        public final String getKey() {
            return "umo";
        }

        @Override // com.android.systemui.communal.domain.model.CommunalContentModel
        public final CommunalContentSize getSize() {
            return this.size;
        }

        @Override // com.android.systemui.communal.domain.model.CommunalContentModel.Ongoing
        public final void setSize(CommunalContentSize.Responsive responsive) {
            this.size = responsive;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface WidgetContent extends CommunalContentModel {

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class PendingWidget implements WidgetContent {
            public int appWidgetId;
            public ComponentName componentName;
            public Bitmap icon;
            public String key;
            public int rank;
            public CommunalContentSize.Responsive size;

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof PendingWidget)) {
                    return false;
                }
                PendingWidget pendingWidget = (PendingWidget) obj;
                return this.appWidgetId == pendingWidget.appWidgetId && this.rank == pendingWidget.rank && Intrinsics.areEqual(this.componentName, pendingWidget.componentName) && this.size.equals(pendingWidget.size) && Intrinsics.areEqual(this.icon, pendingWidget.icon);
            }

            @Override // com.android.systemui.communal.domain.model.CommunalContentModel.WidgetContent
            public final int getAppWidgetId() {
                return this.appWidgetId;
            }

            @Override // com.android.systemui.communal.domain.model.CommunalContentModel.WidgetContent
            public final ComponentName getComponentName() {
                return this.componentName;
            }

            @Override // com.android.systemui.communal.domain.model.CommunalContentModel
            public final String getKey() {
                return this.key;
            }

            @Override // com.android.systemui.communal.domain.model.CommunalContentModel.WidgetContent
            public final int getRank() {
                return this.rank;
            }

            @Override // com.android.systemui.communal.domain.model.CommunalContentModel
            public final CommunalContentSize getSize() {
                return this.size;
            }

            public final int hashCode() {
                int iM = KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.size.span, (this.componentName.hashCode() + KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.rank, Integer.hashCode(this.appWidgetId) * 31, 31)) * 31, 31);
                Bitmap bitmap = this.icon;
                return iM + (bitmap == null ? 0 : bitmap.hashCode());
            }

            public final String toString() {
                int i = this.appWidgetId;
                int i2 = this.rank;
                ComponentName componentName = this.componentName;
                CommunalContentSize.Responsive responsive = this.size;
                Bitmap bitmap = this.icon;
                StringBuilder sbM = MutableObjectList$$ExternalSyntheticOutline0.m(i, i2, "PendingWidget(appWidgetId=", ", rank=", ", componentName=");
                sbM.append(componentName);
                sbM.append(", size=");
                sbM.append(responsive);
                sbM.append(", icon=");
                sbM.append(bitmap);
                sbM.append(")");
                return sbM.toString();
            }
        }

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class Widget implements WidgetContent {
            public final int appWidgetId;
            public final ComponentName componentName;
            public final boolean inQuietMode;
            public final String key;
            public final AppWidgetProviderInfo providerInfo;
            public final int rank;
            public final CommunalContentSize size;

            public Widget(int i, int i2, AppWidgetProviderInfo appWidgetProviderInfo, boolean z, CommunalContentSize communalContentSize) {
                this.appWidgetId = i;
                this.rank = i2;
                this.providerInfo = appWidgetProviderInfo;
                this.inQuietMode = z;
                this.size = communalContentSize;
                this.key = SubMenuBuilder$$ExternalSyntheticOutline0.m(i, "widget_");
                this.componentName = appWidgetProviderInfo.provider;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Widget)) {
                    return false;
                }
                Widget widget = (Widget) obj;
                return this.appWidgetId == widget.appWidgetId && this.rank == widget.rank && Intrinsics.areEqual(this.providerInfo, widget.providerInfo) && this.inQuietMode == widget.inQuietMode && Intrinsics.areEqual(this.size, widget.size);
            }

            @Override // com.android.systemui.communal.domain.model.CommunalContentModel.WidgetContent
            public final int getAppWidgetId() {
                return this.appWidgetId;
            }

            @Override // com.android.systemui.communal.domain.model.CommunalContentModel.WidgetContent
            public final ComponentName getComponentName() {
                return this.componentName;
            }

            @Override // com.android.systemui.communal.domain.model.CommunalContentModel
            public final String getKey() {
                return this.key;
            }

            @Override // com.android.systemui.communal.domain.model.CommunalContentModel.WidgetContent
            public final int getRank() {
                return this.rank;
            }

            @Override // com.android.systemui.communal.domain.model.CommunalContentModel
            public final CommunalContentSize getSize() {
                return this.size;
            }

            public final int hashCode() {
                return this.size.hashCode() + TransitionData$$ExternalSyntheticOutline0.m((this.providerInfo.hashCode() + KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.rank, Integer.hashCode(this.appWidgetId) * 31, 31)) * 31, 31, this.inQuietMode);
            }

            public final String toString() {
                AppWidgetProviderInfo appWidgetProviderInfo = this.providerInfo;
                StringBuilder sbM = MutableObjectList$$ExternalSyntheticOutline0.m(this.appWidgetId, this.rank, "Widget(appWidgetId=", ", rank=", ", providerInfo=");
                sbM.append(appWidgetProviderInfo);
                sbM.append(", inQuietMode=");
                sbM.append(this.inQuietMode);
                sbM.append(", size=");
                sbM.append(this.size);
                sbM.append(")");
                return sbM.toString();
            }
        }

        int getAppWidgetId();

        ComponentName getComponentName();

        int getRank();
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class WidgetPlaceholder implements CommunalContentModel {
        public String key;

        @Override // com.android.systemui.communal.domain.model.CommunalContentModel
        public final String getKey() {
            return this.key;
        }

        @Override // com.android.systemui.communal.domain.model.CommunalContentModel
        public final CommunalContentSize getSize() {
            return CommunalContentSize.Responsive.m949boximpl(1);
        }
    }

    String getKey();

    CommunalContentSize getSize();
}
