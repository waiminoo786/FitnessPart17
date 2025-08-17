package androidx.health.connect.client.impl;

import android.os.DeadObjectException;
import android.os.RemoteException;
import android.os.TransactionTooLargeException;
import androidx.exifinterface.media.ExifInterface;
import androidx.health.connect.client.HealthConnectClient;
import androidx.health.connect.client.PermissionController;
import androidx.health.connect.client.permission.HealthPermission;
import androidx.health.connect.client.records.Record;
import androidx.health.platform.client.HealthDataAsyncClient;
import androidx.mediarouter.media.MediaRouter;
import com.huawei.location.lite.common.http.exception.ErrorCode;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* compiled from: HealthConnectClientImpl.kt */
@Metadata(m5727d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u001f\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0002\u0010\bJ\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0096@¢\u0006\u0002\u0010\u0010J\u001c\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u00062\u0006\u0010\u000e\u001a\u00020\u0013H\u0096@¢\u0006\u0002\u0010\u0014J\u001c\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u00062\u0006\u0010\u000e\u001a\u00020\u0017H\u0096@¢\u0006\u0002\u0010\u0018J&\u0010\u0019\u001a\u00020\u001a2\u000e\u0010\u001b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u001d0\u001c2\u0006\u0010\u001e\u001a\u00020\u001fH\u0096@¢\u0006\u0002\u0010 J:\u0010\u0019\u001a\u00020\u001a2\u000e\u0010\u001b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u001d0\u001c2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0096@¢\u0006\u0002\u0010#J\u0016\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u0007H\u0096@¢\u0006\u0002\u0010'J\u0016\u0010(\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020)H\u0096@¢\u0006\u0002\u0010*J\u0014\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00070,H\u0096@¢\u0006\u0002\u0010-J\u001c\u0010.\u001a\u00020/2\f\u00100\u001a\b\u0012\u0004\u0012\u00020\u001d0\u0006H\u0096@¢\u0006\u0002\u00101J4\u00102\u001a\b\u0012\u0004\u0012\u0002H403\"\b\b\u0000\u00104*\u00020\u001d2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u0002H40\u001c2\u0006\u00105\u001a\u00020\u0007H\u0096@¢\u0006\u0002\u00106J,\u00107\u001a\b\u0012\u0004\u0012\u0002H408\"\b\b\u0000\u00104*\u00020\u001d2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u0002H409H\u0096@¢\u0006\u0002\u0010:J\u000e\u0010;\u001a\u00020\u001aH\u0096@¢\u0006\u0002\u0010-J\u001c\u0010<\u001a\u00020\u001a2\f\u00100\u001a\b\u0012\u0004\u0012\u00020\u001d0\u0006H\u0096@¢\u0006\u0002\u00101J\"\u0010=\u001a\u0002H4\"\u0004\b\u0000\u001042\f\u0010>\u001a\b\u0012\u0004\u0012\u0002H40?H\u0082\b¢\u0006\u0002\u0010@R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006A"}, m5728d2 = {"Landroidx/health/connect/client/impl/HealthConnectClientImpl;", "Landroidx/health/connect/client/HealthConnectClient;", "Landroidx/health/connect/client/PermissionController;", "delegate", "Landroidx/health/platform/client/HealthDataAsyncClient;", "allPermissions", "", "", "(Landroidx/health/platform/client/HealthDataAsyncClient;Ljava/util/List;)V", "permissionController", "getPermissionController", "()Landroidx/health/connect/client/PermissionController;", "aggregate", "Landroidx/health/connect/client/aggregate/AggregationResult;", "request", "Landroidx/health/connect/client/request/AggregateRequest;", "(Landroidx/health/connect/client/request/AggregateRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "aggregateGroupByDuration", "Landroidx/health/connect/client/aggregate/AggregationResultGroupedByDuration;", "Landroidx/health/connect/client/request/AggregateGroupByDurationRequest;", "(Landroidx/health/connect/client/request/AggregateGroupByDurationRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "aggregateGroupByPeriod", "Landroidx/health/connect/client/aggregate/AggregationResultGroupedByPeriod;", "Landroidx/health/connect/client/request/AggregateGroupByPeriodRequest;", "(Landroidx/health/connect/client/request/AggregateGroupByPeriodRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteRecords", "", "recordType", "Lkotlin/reflect/KClass;", "Landroidx/health/connect/client/records/Record;", "timeRangeFilter", "Landroidx/health/connect/client/time/TimeRangeFilter;", "(Lkotlin/reflect/KClass;Landroidx/health/connect/client/time/TimeRangeFilter;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "recordIdsList", "clientRecordIdsList", "(Lkotlin/reflect/KClass;Ljava/util/List;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getChanges", "Landroidx/health/connect/client/response/ChangesResponse;", "changesToken", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getChangesToken", "Landroidx/health/connect/client/request/ChangesTokenRequest;", "(Landroidx/health/connect/client/request/ChangesTokenRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getGrantedPermissions", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertRecords", "Landroidx/health/connect/client/response/InsertRecordsResponse;", "records", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "readRecord", "Landroidx/health/connect/client/response/ReadRecordResponse;", ExifInterface.GPS_DIRECTION_TRUE, "recordId", "(Lkotlin/reflect/KClass;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "readRecords", "Landroidx/health/connect/client/response/ReadRecordsResponse;", "Landroidx/health/connect/client/request/ReadRecordsRequest;", "(Landroidx/health/connect/client/request/ReadRecordsRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "revokeAllPermissions", "updateRecords", "wrapRemoteException", "function", "Lkotlin/Function0;", "(Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "connect-client_release"}, m5729k = 1, m5730mv = {1, 8, 0}, m5732xi = 48)
/* loaded from: classes.dex */
public final class HealthConnectClientImpl implements HealthConnectClient, PermissionController {
    private final List<String> allPermissions;
    private final HealthDataAsyncClient delegate;

    /* compiled from: HealthConnectClientImpl.kt */
    @Metadata(m5729k = 3, m5730mv = {1, 8, 0}, m5732xi = 48)
    @DebugMetadata(m5737c = "androidx.health.connect.client.impl.HealthConnectClientImpl", m5738f = "HealthConnectClientImpl.kt", m5739i = {}, m5740l = {231}, m5741m = "aggregate", m5742n = {}, m5743s = {})
    /* renamed from: androidx.health.connect.client.impl.HealthConnectClientImpl$aggregate$1 */
    static final class C05591 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C05591(Continuation<? super C05591> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HealthConnectClientImpl.this.aggregate(null, this);
        }
    }

    /* compiled from: HealthConnectClientImpl.kt */
    @Metadata(m5729k = 3, m5730mv = {1, 8, 0}, m5732xi = 48)
    @DebugMetadata(m5737c = "androidx.health.connect.client.impl.HealthConnectClientImpl", m5738f = "HealthConnectClientImpl.kt", m5739i = {}, m5740l = {244}, m5741m = "aggregateGroupByDuration", m5742n = {}, m5743s = {})
    /* renamed from: androidx.health.connect.client.impl.HealthConnectClientImpl$aggregateGroupByDuration$1 */
    static final class C05601 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C05601(Continuation<? super C05601> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HealthConnectClientImpl.this.aggregateGroupByDuration(null, this);
        }
    }

    /* compiled from: HealthConnectClientImpl.kt */
    @Metadata(m5729k = 3, m5730mv = {1, 8, 0}, m5732xi = 48)
    @DebugMetadata(m5737c = "androidx.health.connect.client.impl.HealthConnectClientImpl", m5738f = "HealthConnectClientImpl.kt", m5739i = {}, m5740l = {MediaRouter.GlobalMediaRouter.CallbackHandler.MSG_ROUTE_CHANGED}, m5741m = "aggregateGroupByPeriod", m5742n = {}, m5743s = {})
    /* renamed from: androidx.health.connect.client.impl.HealthConnectClientImpl$aggregateGroupByPeriod$1 */
    static final class C05611 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C05611(Continuation<? super C05611> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HealthConnectClientImpl.this.aggregateGroupByPeriod(null, this);
        }
    }

    /* compiled from: HealthConnectClientImpl.kt */
    @Metadata(m5729k = 3, m5730mv = {1, 8, 0}, m5732xi = 48)
    @DebugMetadata(m5737c = "androidx.health.connect.client.impl.HealthConnectClientImpl", m5738f = "HealthConnectClientImpl.kt", m5739i = {0, 0}, m5740l = {142}, m5741m = "deleteRecords", m5742n = {"recordIdsList", "clientRecordIdsList"}, m5743s = {"L$0", "L$1"})
    /* renamed from: androidx.health.connect.client.impl.HealthConnectClientImpl$deleteRecords$1 */
    static final class C05621 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C05621(Continuation<? super C05621> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HealthConnectClientImpl.this.deleteRecords(null, null, null, this);
        }
    }

    /* compiled from: HealthConnectClientImpl.kt */
    @Metadata(m5729k = 3, m5730mv = {1, 8, 0}, m5732xi = 48)
    @DebugMetadata(m5737c = "androidx.health.connect.client.impl.HealthConnectClientImpl", m5738f = "HealthConnectClientImpl.kt", m5739i = {}, m5740l = {156}, m5741m = "deleteRecords", m5742n = {}, m5743s = {})
    /* renamed from: androidx.health.connect.client.impl.HealthConnectClientImpl$deleteRecords$3 */
    static final class C05633 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C05633(Continuation<? super C05633> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HealthConnectClientImpl.this.deleteRecords(null, null, this);
        }
    }

    /* compiled from: HealthConnectClientImpl.kt */
    @Metadata(m5729k = 3, m5730mv = {1, 8, 0}, m5732xi = 48)
    @DebugMetadata(m5737c = "androidx.health.connect.client.impl.HealthConnectClientImpl", m5738f = "HealthConnectClientImpl.kt", m5739i = {0}, m5740l = {ErrorCode.HTTP_PARTIAL}, m5741m = "getChanges", m5742n = {"changesToken"}, m5743s = {"L$0"})
    /* renamed from: androidx.health.connect.client.impl.HealthConnectClientImpl$getChanges$1 */
    static final class C05641 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C05641(Continuation<? super C05641> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HealthConnectClientImpl.this.getChanges(null, this);
        }
    }

    /* compiled from: HealthConnectClientImpl.kt */
    @Metadata(m5729k = 3, m5730mv = {1, 8, 0}, m5732xi = 48)
    @DebugMetadata(m5737c = "androidx.health.connect.client.impl.HealthConnectClientImpl", m5738f = "HealthConnectClientImpl.kt", m5739i = {}, m5740l = {190}, m5741m = "getChangesToken", m5742n = {}, m5743s = {})
    /* renamed from: androidx.health.connect.client.impl.HealthConnectClientImpl$getChangesToken$1 */
    static final class C05651 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C05651(Continuation<? super C05651> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HealthConnectClientImpl.this.getChangesToken(null, this);
        }
    }

    /* compiled from: HealthConnectClientImpl.kt */
    @Metadata(m5729k = 3, m5730mv = {1, 8, 0}, m5732xi = 48)
    @DebugMetadata(m5737c = "androidx.health.connect.client.impl.HealthConnectClientImpl", m5738f = "HealthConnectClientImpl.kt", m5739i = {0}, m5740l = {94}, m5741m = "getGrantedPermissions", m5742n = {"this"}, m5743s = {"L$0"})
    /* renamed from: androidx.health.connect.client.impl.HealthConnectClientImpl$getGrantedPermissions$1 */
    static final class C05661 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C05661(Continuation<? super C05661> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HealthConnectClientImpl.this.getGrantedPermissions(this);
        }
    }

    /* compiled from: HealthConnectClientImpl.kt */
    @Metadata(m5729k = 3, m5730mv = {1, 8, 0}, m5732xi = 48)
    @DebugMetadata(m5737c = "androidx.health.connect.client.impl.HealthConnectClientImpl", m5738f = "HealthConnectClientImpl.kt", m5739i = {0}, m5740l = {118}, m5741m = "insertRecords", m5742n = {"records"}, m5743s = {"L$0"})
    /* renamed from: androidx.health.connect.client.impl.HealthConnectClientImpl$insertRecords$1 */
    static final class C05671 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C05671(Continuation<? super C05671> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HealthConnectClientImpl.this.insertRecords(null, this);
        }
    }

    /* compiled from: HealthConnectClientImpl.kt */
    @Metadata(m5729k = 3, m5730mv = {1, 8, 0}, m5732xi = 48)
    @DebugMetadata(m5737c = "androidx.health.connect.client.impl.HealthConnectClientImpl", m5738f = "HealthConnectClientImpl.kt", m5739i = {0}, m5740l = {167}, m5741m = "readRecord", m5742n = {"recordId"}, m5743s = {"L$0"})
    /* renamed from: androidx.health.connect.client.impl.HealthConnectClientImpl$readRecord$1 */
    static final class C05681<T extends Record> extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C05681(Continuation<? super C05681> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HealthConnectClientImpl.this.readRecord(null, null, this);
        }
    }

    /* compiled from: HealthConnectClientImpl.kt */
    @Metadata(m5729k = 3, m5730mv = {1, 8, 0}, m5732xi = 48)
    @DebugMetadata(m5737c = "androidx.health.connect.client.impl.HealthConnectClientImpl", m5738f = "HealthConnectClientImpl.kt", m5739i = {}, m5740l = {221}, m5741m = "readRecords", m5742n = {}, m5743s = {})
    /* renamed from: androidx.health.connect.client.impl.HealthConnectClientImpl$readRecords$1 */
    static final class C05691<T extends Record> extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C05691(Continuation<? super C05691> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HealthConnectClientImpl.this.readRecords(null, this);
        }
    }

    /* compiled from: HealthConnectClientImpl.kt */
    @Metadata(m5729k = 3, m5730mv = {1, 8, 0}, m5732xi = 48)
    @DebugMetadata(m5737c = "androidx.health.connect.client.impl.HealthConnectClientImpl", m5738f = "HealthConnectClientImpl.kt", m5739i = {}, m5740l = {107}, m5741m = "revokeAllPermissions", m5742n = {}, m5743s = {})
    /* renamed from: androidx.health.connect.client.impl.HealthConnectClientImpl$revokeAllPermissions$1 */
    static final class C05701 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C05701(Continuation<? super C05701> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HealthConnectClientImpl.this.revokeAllPermissions(this);
        }
    }

    /* compiled from: HealthConnectClientImpl.kt */
    @Metadata(m5729k = 3, m5730mv = {1, 8, 0}, m5732xi = 48)
    @DebugMetadata(m5737c = "androidx.health.connect.client.impl.HealthConnectClientImpl", m5738f = "HealthConnectClientImpl.kt", m5739i = {0}, m5740l = {126}, m5741m = "updateRecords", m5742n = {"records"}, m5743s = {"L$0"})
    /* renamed from: androidx.health.connect.client.impl.HealthConnectClientImpl$updateRecords$1 */
    static final class C05711 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C05711(Continuation<? super C05711> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HealthConnectClientImpl.this.updateRecords(null, this);
        }
    }

    public HealthConnectClientImpl(HealthDataAsyncClient delegate, List<String> allPermissions) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        Intrinsics.checkNotNullParameter(allPermissions, "allPermissions");
        this.delegate = delegate;
        this.allPermissions = allPermissions;
    }

    public /* synthetic */ HealthConnectClientImpl(HealthDataAsyncClient healthDataAsyncClient, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 2) != 0) {
            List listCreateListBuilder = CollectionsKt.createListBuilder();
            Map<KClass<? extends Record>, String> rECORD_TYPE_TO_PERMISSION$connect_client_release = HealthPermission.INSTANCE.getRECORD_TYPE_TO_PERMISSION$connect_client_release();
            ArrayList arrayList = new ArrayList();
            for (Map.Entry<KClass<? extends Record>, String> entry : rECORD_TYPE_TO_PERMISSION$connect_client_release.entrySet()) {
                CollectionsKt.addAll(arrayList, CollectionsKt.listOf((Object[]) new String[]{HealthPermission.WRITE_PERMISSION_PREFIX + entry.getValue(), HealthPermission.READ_PERMISSION_PREFIX + entry.getValue()}));
            }
            listCreateListBuilder.addAll(arrayList);
            listCreateListBuilder.add(HealthPermission.PERMISSION_WRITE_EXERCISE_ROUTE);
            listCreateListBuilder.add(HealthPermission.PERMISSION_READ_HEALTH_DATA_IN_BACKGROUND);
            list = CollectionsKt.build(listCreateListBuilder);
        }
        this(healthDataAsyncClient, list);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    @Override // androidx.health.connect.client.PermissionController
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object getGrantedPermissions(kotlin.coroutines.Continuation<? super java.util.Set<java.lang.String>> r9) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 273
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.health.connect.client.impl.HealthConnectClientImpl.getGrantedPermissions(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    @Override // androidx.health.connect.client.PermissionController
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object revokeAllPermissions(kotlin.coroutines.Continuation<? super kotlin.Unit> r5) throws android.os.RemoteException {
        /*
            r4 = this;
            boolean r0 = r5 instanceof androidx.health.connect.client.impl.HealthConnectClientImpl.C05701
            if (r0 == 0) goto L14
            r0 = r5
            androidx.health.connect.client.impl.HealthConnectClientImpl$revokeAllPermissions$1 r0 = (androidx.health.connect.client.impl.HealthConnectClientImpl.C05701) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r5 = r0.label
            int r5 = r5 - r2
            r0.label = r5
            goto L19
        L14:
            androidx.health.connect.client.impl.HealthConnectClientImpl$revokeAllPermissions$1 r0 = new androidx.health.connect.client.impl.HealthConnectClientImpl$revokeAllPermissions$1
            r0.<init>(r5)
        L19:
            java.lang.Object r5 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L32
            if (r2 != r3) goto L2a
            kotlin.ResultKt.throwOnFailure(r5)     // Catch: android.os.RemoteException -> L4e
            goto L44
        L2a:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L32:
            kotlin.ResultKt.throwOnFailure(r5)
            androidx.health.platform.client.HealthDataAsyncClient r4 = r4.delegate     // Catch: android.os.RemoteException -> L4e
            com.google.common.util.concurrent.ListenableFuture r4 = r4.revokeAllPermissions()     // Catch: android.os.RemoteException -> L4e
            r0.label = r3     // Catch: android.os.RemoteException -> L4e
            java.lang.Object r4 = kotlinx.coroutines.guava.ListenableFutureKt.await(r4, r0)     // Catch: android.os.RemoteException -> L4e
            if (r4 != r1) goto L44
            return r1
        L44:
            java.lang.String r4 = "HealthConnectClient"
            java.lang.String r5 = "Revoked all permissions."
            androidx.health.platform.client.impl.logger.Logger.debug(r4, r5)
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        L4e:
            r4 = move-exception
            boolean r5 = r4 instanceof android.os.DeadObjectException
            if (r5 != 0) goto L6d
            boolean r5 = r4 instanceof android.os.TransactionTooLargeException
            if (r5 == 0) goto L63
            android.os.TransactionTooLargeException r5 = new android.os.TransactionTooLargeException
            java.lang.String r0 = r4.getMessage()
            r5.<init>(r0)
            android.os.RemoteException r5 = (android.os.RemoteException) r5
            goto L78
        L63:
            android.os.RemoteException r5 = new android.os.RemoteException
            java.lang.String r0 = r4.getMessage()
            r5.<init>(r0)
            goto L78
        L6d:
            android.os.DeadObjectException r5 = new android.os.DeadObjectException
            java.lang.String r0 = r4.getMessage()
            r5.<init>(r0)
            android.os.RemoteException r5 = (android.os.RemoteException) r5
        L78:
            java.lang.Throwable r4 = (java.lang.Throwable) r4
            r5.initCause(r4)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.health.connect.client.impl.HealthConnectClientImpl.revokeAllPermissions(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // androidx.health.connect.client.HealthConnectClient
    public PermissionController getPermissionController() {
        return this;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    @Override // androidx.health.connect.client.HealthConnectClient
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object insertRecords(java.util.List<? extends androidx.health.connect.client.records.Record> r6, kotlin.coroutines.Continuation<? super androidx.health.connect.client.response.InsertRecordsResponse> r7) throws java.lang.Throwable {
        /*
            r5 = this;
            boolean r0 = r7 instanceof androidx.health.connect.client.impl.HealthConnectClientImpl.C05671
            if (r0 == 0) goto L14
            r0 = r7
            androidx.health.connect.client.impl.HealthConnectClientImpl$insertRecords$1 r0 = (androidx.health.connect.client.impl.HealthConnectClientImpl.C05671) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r7 = r0.label
            int r7 = r7 - r2
            r0.label = r7
            goto L19
        L14:
            androidx.health.connect.client.impl.HealthConnectClientImpl$insertRecords$1 r0 = new androidx.health.connect.client.impl.HealthConnectClientImpl$insertRecords$1
            r0.<init>(r7)
        L19:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            java.lang.Object r5 = r0.L$0
            r6 = r5
            java.util.List r6 = (java.util.List) r6
            kotlin.ResultKt.throwOnFailure(r7)     // Catch: android.os.RemoteException -> L99
            goto L75
        L2f:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L37:
            kotlin.ResultKt.throwOnFailure(r7)
            androidx.health.platform.client.HealthDataAsyncClient r5 = r5.delegate     // Catch: android.os.RemoteException -> L99
            r7 = r6
            java.lang.Iterable r7 = (java.lang.Iterable) r7     // Catch: android.os.RemoteException -> L99
            java.util.ArrayList r2 = new java.util.ArrayList     // Catch: android.os.RemoteException -> L99
            r4 = 10
            int r4 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r7, r4)     // Catch: android.os.RemoteException -> L99
            r2.<init>(r4)     // Catch: android.os.RemoteException -> L99
            java.util.Collection r2 = (java.util.Collection) r2     // Catch: android.os.RemoteException -> L99
            java.util.Iterator r7 = r7.iterator()     // Catch: android.os.RemoteException -> L99
        L50:
            boolean r4 = r7.hasNext()     // Catch: android.os.RemoteException -> L99
            if (r4 == 0) goto L64
            java.lang.Object r4 = r7.next()     // Catch: android.os.RemoteException -> L99
            androidx.health.connect.client.records.Record r4 = (androidx.health.connect.client.records.Record) r4     // Catch: android.os.RemoteException -> L99
            androidx.health.platform.client.proto.DataProto$DataPoint r4 = androidx.health.connect.client.impl.converters.records.RecordToProtoConvertersKt.toProto(r4)     // Catch: android.os.RemoteException -> L99
            r2.add(r4)     // Catch: android.os.RemoteException -> L99
            goto L50
        L64:
            java.util.List r2 = (java.util.List) r2     // Catch: android.os.RemoteException -> L99
            com.google.common.util.concurrent.ListenableFuture r5 = r5.insertData(r2)     // Catch: android.os.RemoteException -> L99
            r0.L$0 = r6     // Catch: android.os.RemoteException -> L99
            r0.label = r3     // Catch: android.os.RemoteException -> L99
            java.lang.Object r7 = kotlinx.coroutines.guava.ListenableFutureKt.await(r5, r0)     // Catch: android.os.RemoteException -> L99
            if (r7 != r1) goto L75
            return r1
        L75:
            java.util.List r7 = (java.util.List) r7     // Catch: android.os.RemoteException -> L99
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            int r6 = r6.size()
            java.lang.StringBuilder r5 = r5.append(r6)
            java.lang.String r6 = " records inserted."
            java.lang.StringBuilder r5 = r5.append(r6)
            java.lang.String r5 = r5.toString()
            java.lang.String r6 = "HealthConnectClient"
            androidx.health.platform.client.impl.logger.Logger.debug(r6, r5)
            androidx.health.connect.client.response.InsertRecordsResponse r5 = new androidx.health.connect.client.response.InsertRecordsResponse
            r5.<init>(r7)
            return r5
        L99:
            r5 = move-exception
            boolean r6 = r5 instanceof android.os.DeadObjectException
            if (r6 != 0) goto Lb8
            boolean r6 = r5 instanceof android.os.TransactionTooLargeException
            if (r6 == 0) goto Lae
            android.os.TransactionTooLargeException r6 = new android.os.TransactionTooLargeException
            java.lang.String r7 = r5.getMessage()
            r6.<init>(r7)
            android.os.RemoteException r6 = (android.os.RemoteException) r6
            goto Lc3
        Lae:
            android.os.RemoteException r6 = new android.os.RemoteException
            java.lang.String r7 = r5.getMessage()
            r6.<init>(r7)
            goto Lc3
        Lb8:
            android.os.DeadObjectException r6 = new android.os.DeadObjectException
            java.lang.String r7 = r5.getMessage()
            r6.<init>(r7)
            android.os.RemoteException r6 = (android.os.RemoteException) r6
        Lc3:
            java.lang.Throwable r5 = (java.lang.Throwable) r5
            r6.initCause(r5)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.health.connect.client.impl.HealthConnectClientImpl.insertRecords(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    @Override // androidx.health.connect.client.HealthConnectClient
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object updateRecords(java.util.List<? extends androidx.health.connect.client.records.Record> r6, kotlin.coroutines.Continuation<? super kotlin.Unit> r7) throws android.os.RemoteException {
        /*
            r5 = this;
            boolean r0 = r7 instanceof androidx.health.connect.client.impl.HealthConnectClientImpl.C05711
            if (r0 == 0) goto L14
            r0 = r7
            androidx.health.connect.client.impl.HealthConnectClientImpl$updateRecords$1 r0 = (androidx.health.connect.client.impl.HealthConnectClientImpl.C05711) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r7 = r0.label
            int r7 = r7 - r2
            r0.label = r7
            goto L19
        L14:
            androidx.health.connect.client.impl.HealthConnectClientImpl$updateRecords$1 r0 = new androidx.health.connect.client.impl.HealthConnectClientImpl$updateRecords$1
            r0.<init>(r7)
        L19:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            java.lang.Object r5 = r0.L$0
            r6 = r5
            java.util.List r6 = (java.util.List) r6
            kotlin.ResultKt.throwOnFailure(r7)     // Catch: android.os.RemoteException -> L94
            goto L75
        L2f:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L37:
            kotlin.ResultKt.throwOnFailure(r7)
            androidx.health.platform.client.HealthDataAsyncClient r5 = r5.delegate     // Catch: android.os.RemoteException -> L94
            r7 = r6
            java.lang.Iterable r7 = (java.lang.Iterable) r7     // Catch: android.os.RemoteException -> L94
            java.util.ArrayList r2 = new java.util.ArrayList     // Catch: android.os.RemoteException -> L94
            r4 = 10
            int r4 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r7, r4)     // Catch: android.os.RemoteException -> L94
            r2.<init>(r4)     // Catch: android.os.RemoteException -> L94
            java.util.Collection r2 = (java.util.Collection) r2     // Catch: android.os.RemoteException -> L94
            java.util.Iterator r7 = r7.iterator()     // Catch: android.os.RemoteException -> L94
        L50:
            boolean r4 = r7.hasNext()     // Catch: android.os.RemoteException -> L94
            if (r4 == 0) goto L64
            java.lang.Object r4 = r7.next()     // Catch: android.os.RemoteException -> L94
            androidx.health.connect.client.records.Record r4 = (androidx.health.connect.client.records.Record) r4     // Catch: android.os.RemoteException -> L94
            androidx.health.platform.client.proto.DataProto$DataPoint r4 = androidx.health.connect.client.impl.converters.records.RecordToProtoConvertersKt.toProto(r4)     // Catch: android.os.RemoteException -> L94
            r2.add(r4)     // Catch: android.os.RemoteException -> L94
            goto L50
        L64:
            java.util.List r2 = (java.util.List) r2     // Catch: android.os.RemoteException -> L94
            com.google.common.util.concurrent.ListenableFuture r5 = r5.updateData(r2)     // Catch: android.os.RemoteException -> L94
            r0.L$0 = r6     // Catch: android.os.RemoteException -> L94
            r0.label = r3     // Catch: android.os.RemoteException -> L94
            java.lang.Object r5 = kotlinx.coroutines.guava.ListenableFutureKt.await(r5, r0)     // Catch: android.os.RemoteException -> L94
            if (r5 != r1) goto L75
            return r1
        L75:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            int r6 = r6.size()
            java.lang.StringBuilder r5 = r5.append(r6)
            java.lang.String r6 = " records updated."
            java.lang.StringBuilder r5 = r5.append(r6)
            java.lang.String r5 = r5.toString()
            java.lang.String r6 = "HealthConnectClient"
            androidx.health.platform.client.impl.logger.Logger.debug(r6, r5)
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        L94:
            r5 = move-exception
            boolean r6 = r5 instanceof android.os.DeadObjectException
            if (r6 != 0) goto Lb3
            boolean r6 = r5 instanceof android.os.TransactionTooLargeException
            if (r6 == 0) goto La9
            android.os.TransactionTooLargeException r6 = new android.os.TransactionTooLargeException
            java.lang.String r7 = r5.getMessage()
            r6.<init>(r7)
            android.os.RemoteException r6 = (android.os.RemoteException) r6
            goto Lbe
        La9:
            android.os.RemoteException r6 = new android.os.RemoteException
            java.lang.String r7 = r5.getMessage()
            r6.<init>(r7)
            goto Lbe
        Lb3:
            android.os.DeadObjectException r6 = new android.os.DeadObjectException
            java.lang.String r7 = r5.getMessage()
            r6.<init>(r7)
            android.os.RemoteException r6 = (android.os.RemoteException) r6
        Lbe:
            java.lang.Throwable r5 = (java.lang.Throwable) r5
            r6.initCause(r5)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.health.connect.client.impl.HealthConnectClientImpl.updateRecords(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    @Override // androidx.health.connect.client.HealthConnectClient
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object deleteRecords(kotlin.reflect.KClass<? extends androidx.health.connect.client.records.Record> r5, java.util.List<java.lang.String> r6, java.util.List<java.lang.String> r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) throws android.os.RemoteException {
        /*
            r4 = this;
            boolean r0 = r8 instanceof androidx.health.connect.client.impl.HealthConnectClientImpl.C05621
            if (r0 == 0) goto L14
            r0 = r8
            androidx.health.connect.client.impl.HealthConnectClientImpl$deleteRecords$1 r0 = (androidx.health.connect.client.impl.HealthConnectClientImpl.C05621) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r8 = r0.label
            int r8 = r8 - r2
            r0.label = r8
            goto L19
        L14:
            androidx.health.connect.client.impl.HealthConnectClientImpl$deleteRecords$1 r0 = new androidx.health.connect.client.impl.HealthConnectClientImpl$deleteRecords$1
            r0.<init>(r8)
        L19:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3c
            if (r2 != r3) goto L34
            java.lang.Object r4 = r0.L$1
            r7 = r4
            java.util.List r7 = (java.util.List) r7
            java.lang.Object r4 = r0.L$0
            r6 = r4
            java.util.List r6 = (java.util.List) r6
            kotlin.ResultKt.throwOnFailure(r8)     // Catch: android.os.RemoteException -> L7e
            goto L5a
        L34:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L3c:
            kotlin.ResultKt.throwOnFailure(r8)
            androidx.health.platform.client.HealthDataAsyncClient r4 = r4.delegate     // Catch: android.os.RemoteException -> L7e
            java.util.List r8 = androidx.health.connect.client.impl.converters.datatype.DataTypeIdPairConverterKt.toDataTypeIdPairProtoList(r5, r6)     // Catch: android.os.RemoteException -> L7e
            java.util.List r5 = androidx.health.connect.client.impl.converters.datatype.DataTypeIdPairConverterKt.toDataTypeIdPairProtoList(r5, r7)     // Catch: android.os.RemoteException -> L7e
            com.google.common.util.concurrent.ListenableFuture r4 = r4.deleteData(r8, r5)     // Catch: android.os.RemoteException -> L7e
            r0.L$0 = r6     // Catch: android.os.RemoteException -> L7e
            r0.L$1 = r7     // Catch: android.os.RemoteException -> L7e
            r0.label = r3     // Catch: android.os.RemoteException -> L7e
            java.lang.Object r4 = kotlinx.coroutines.guava.ListenableFutureKt.await(r4, r0)     // Catch: android.os.RemoteException -> L7e
            if (r4 != r1) goto L5a
            return r1
        L5a:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            int r5 = r6.size()
            int r6 = r7.size()
            int r5 = r5 + r6
            java.lang.StringBuilder r4 = r4.append(r5)
            java.lang.String r5 = " records deleted."
            java.lang.StringBuilder r4 = r4.append(r5)
            java.lang.String r4 = r4.toString()
            java.lang.String r5 = "HealthConnectClient"
            androidx.health.platform.client.impl.logger.Logger.debug(r5, r4)
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        L7e:
            r4 = move-exception
            boolean r5 = r4 instanceof android.os.DeadObjectException
            if (r5 != 0) goto L9d
            boolean r5 = r4 instanceof android.os.TransactionTooLargeException
            if (r5 == 0) goto L93
            android.os.TransactionTooLargeException r5 = new android.os.TransactionTooLargeException
            java.lang.String r6 = r4.getMessage()
            r5.<init>(r6)
            android.os.RemoteException r5 = (android.os.RemoteException) r5
            goto La8
        L93:
            android.os.RemoteException r5 = new android.os.RemoteException
            java.lang.String r6 = r4.getMessage()
            r5.<init>(r6)
            goto La8
        L9d:
            android.os.DeadObjectException r5 = new android.os.DeadObjectException
            java.lang.String r6 = r4.getMessage()
            r5.<init>(r6)
            android.os.RemoteException r5 = (android.os.RemoteException) r5
        La8:
            java.lang.Throwable r4 = (java.lang.Throwable) r4
            r5.initCause(r4)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.health.connect.client.impl.HealthConnectClientImpl.deleteRecords(kotlin.reflect.KClass, java.util.List, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    @Override // androidx.health.connect.client.HealthConnectClient
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object deleteRecords(kotlin.reflect.KClass<? extends androidx.health.connect.client.records.Record> r5, androidx.health.connect.client.time.TimeRangeFilter r6, kotlin.coroutines.Continuation<? super kotlin.Unit> r7) throws android.os.RemoteException {
        /*
            r4 = this;
            boolean r0 = r7 instanceof androidx.health.connect.client.impl.HealthConnectClientImpl.C05633
            if (r0 == 0) goto L14
            r0 = r7
            androidx.health.connect.client.impl.HealthConnectClientImpl$deleteRecords$3 r0 = (androidx.health.connect.client.impl.HealthConnectClientImpl.C05633) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r7 = r0.label
            int r7 = r7 - r2
            r0.label = r7
            goto L19
        L14:
            androidx.health.connect.client.impl.HealthConnectClientImpl$deleteRecords$3 r0 = new androidx.health.connect.client.impl.HealthConnectClientImpl$deleteRecords$3
            r0.<init>(r7)
        L19:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L32
            if (r2 != r3) goto L2a
            kotlin.ResultKt.throwOnFailure(r7)     // Catch: android.os.RemoteException -> L52
            goto L48
        L2a:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L32:
            kotlin.ResultKt.throwOnFailure(r7)
            androidx.health.platform.client.HealthDataAsyncClient r4 = r4.delegate     // Catch: android.os.RemoteException -> L52
            androidx.health.platform.client.proto.RequestProto$DeleteDataRangeRequest r5 = androidx.health.connect.client.impl.converters.request.DeleteDataRangeRequestToProtoKt.toDeleteDataRangeRequestProto(r5, r6)     // Catch: android.os.RemoteException -> L52
            com.google.common.util.concurrent.ListenableFuture r4 = r4.deleteDataRange(r5)     // Catch: android.os.RemoteException -> L52
            r0.label = r3     // Catch: android.os.RemoteException -> L52
            java.lang.Object r4 = kotlinx.coroutines.guava.ListenableFutureKt.await(r4, r0)     // Catch: android.os.RemoteException -> L52
            if (r4 != r1) goto L48
            return r1
        L48:
            java.lang.String r4 = "HealthConnectClient"
            java.lang.String r5 = "Records deletion successful."
            androidx.health.platform.client.impl.logger.Logger.debug(r4, r5)
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        L52:
            r4 = move-exception
            boolean r5 = r4 instanceof android.os.DeadObjectException
            if (r5 != 0) goto L71
            boolean r5 = r4 instanceof android.os.TransactionTooLargeException
            if (r5 == 0) goto L67
            android.os.TransactionTooLargeException r5 = new android.os.TransactionTooLargeException
            java.lang.String r6 = r4.getMessage()
            r5.<init>(r6)
            android.os.RemoteException r5 = (android.os.RemoteException) r5
            goto L7c
        L67:
            android.os.RemoteException r5 = new android.os.RemoteException
            java.lang.String r6 = r4.getMessage()
            r5.<init>(r6)
            goto L7c
        L71:
            android.os.DeadObjectException r5 = new android.os.DeadObjectException
            java.lang.String r6 = r4.getMessage()
            r5.<init>(r6)
            android.os.RemoteException r5 = (android.os.RemoteException) r5
        L7c:
            java.lang.Throwable r4 = (java.lang.Throwable) r4
            r5.initCause(r4)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.health.connect.client.impl.HealthConnectClientImpl.deleteRecords(kotlin.reflect.KClass, androidx.health.connect.client.time.TimeRangeFilter, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    @Override // androidx.health.connect.client.HealthConnectClient
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public <T extends androidx.health.connect.client.records.Record> java.lang.Object readRecord(kotlin.reflect.KClass<T> r5, java.lang.String r6, kotlin.coroutines.Continuation<? super androidx.health.connect.client.response.ReadRecordResponse<T>> r7) throws java.lang.Throwable {
        /*
            r4 = this;
            boolean r0 = r7 instanceof androidx.health.connect.client.impl.HealthConnectClientImpl.C05681
            if (r0 == 0) goto L14
            r0 = r7
            androidx.health.connect.client.impl.HealthConnectClientImpl$readRecord$1 r0 = (androidx.health.connect.client.impl.HealthConnectClientImpl.C05681) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r7 = r0.label
            int r7 = r7 - r2
            r0.label = r7
            goto L19
        L14:
            androidx.health.connect.client.impl.HealthConnectClientImpl$readRecord$1 r0 = new androidx.health.connect.client.impl.HealthConnectClientImpl$readRecord$1
            r0.<init>(r7)
        L19:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            java.lang.Object r4 = r0.L$0
            r6 = r4
            java.lang.String r6 = (java.lang.String) r6
            kotlin.ResultKt.throwOnFailure(r7)     // Catch: android.os.RemoteException -> L7a
            goto L4f
        L2f:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L37:
            kotlin.ResultKt.throwOnFailure(r7)
            androidx.health.platform.client.HealthDataAsyncClient r4 = r4.delegate     // Catch: android.os.RemoteException -> L7a
            androidx.health.platform.client.proto.RequestProto$ReadDataRequest r5 = androidx.health.connect.client.impl.converters.request.ReadDataRequestToProtoKt.toReadDataRequestProto(r5, r6)     // Catch: android.os.RemoteException -> L7a
            com.google.common.util.concurrent.ListenableFuture r4 = r4.readData(r5)     // Catch: android.os.RemoteException -> L7a
            r0.L$0 = r6     // Catch: android.os.RemoteException -> L7a
            r0.label = r3     // Catch: android.os.RemoteException -> L7a
            java.lang.Object r7 = kotlinx.coroutines.guava.ListenableFutureKt.await(r4, r0)     // Catch: android.os.RemoteException -> L7a
            if (r7 != r1) goto L4f
            return r1
        L4f:
            androidx.health.platform.client.proto.DataProto$DataPoint r7 = (androidx.health.platform.client.proto.DataProto.DataPoint) r7     // Catch: android.os.RemoteException -> L7a
            androidx.health.connect.client.response.ReadRecordResponse r4 = new androidx.health.connect.client.response.ReadRecordResponse
            androidx.health.connect.client.records.Record r5 = androidx.health.connect.client.impl.converters.records.ProtoToRecordConvertersKt.toRecord(r7)
            java.lang.String r7 = "null cannot be cast to non-null type T of androidx.health.connect.client.impl.HealthConnectClientImpl.readRecord"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5, r7)
            r4.<init>(r5)
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r7 = "Reading record of "
            r5.<init>(r7)
            java.lang.StringBuilder r5 = r5.append(r6)
            java.lang.String r6 = " successful."
            java.lang.StringBuilder r5 = r5.append(r6)
            java.lang.String r5 = r5.toString()
            java.lang.String r6 = "HealthConnectClient"
            androidx.health.platform.client.impl.logger.Logger.debug(r6, r5)
            return r4
        L7a:
            r4 = move-exception
            boolean r5 = r4 instanceof android.os.DeadObjectException
            if (r5 != 0) goto L99
            boolean r5 = r4 instanceof android.os.TransactionTooLargeException
            if (r5 == 0) goto L8f
            android.os.TransactionTooLargeException r5 = new android.os.TransactionTooLargeException
            java.lang.String r6 = r4.getMessage()
            r5.<init>(r6)
            android.os.RemoteException r5 = (android.os.RemoteException) r5
            goto La4
        L8f:
            android.os.RemoteException r5 = new android.os.RemoteException
            java.lang.String r6 = r4.getMessage()
            r5.<init>(r6)
            goto La4
        L99:
            android.os.DeadObjectException r5 = new android.os.DeadObjectException
            java.lang.String r6 = r4.getMessage()
            r5.<init>(r6)
            android.os.RemoteException r5 = (android.os.RemoteException) r5
        La4:
            java.lang.Throwable r4 = (java.lang.Throwable) r4
            r5.initCause(r4)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.health.connect.client.impl.HealthConnectClientImpl.readRecord(kotlin.reflect.KClass, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    @Override // androidx.health.connect.client.HealthConnectClient
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object getChangesToken(androidx.health.connect.client.request.ChangesTokenRequest r8, kotlin.coroutines.Continuation<? super java.lang.String> r9) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 284
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.health.connect.client.impl.HealthConnectClientImpl.getChangesToken(androidx.health.connect.client.request.ChangesTokenRequest, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    @Override // androidx.health.connect.client.HealthConnectClient
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object getChanges(java.lang.String r5, kotlin.coroutines.Continuation<? super androidx.health.connect.client.response.ChangesResponse> r6) throws java.lang.Throwable {
        /*
            r4 = this;
            boolean r0 = r6 instanceof androidx.health.connect.client.impl.HealthConnectClientImpl.C05641
            if (r0 == 0) goto L14
            r0 = r6
            androidx.health.connect.client.impl.HealthConnectClientImpl$getChanges$1 r0 = (androidx.health.connect.client.impl.HealthConnectClientImpl.C05641) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r6 = r0.label
            int r6 = r6 - r2
            r0.label = r6
            goto L19
        L14:
            androidx.health.connect.client.impl.HealthConnectClientImpl$getChanges$1 r0 = new androidx.health.connect.client.impl.HealthConnectClientImpl$getChanges$1
            r0.<init>(r6)
        L19:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            java.lang.Object r4 = r0.L$0
            r5 = r4
            java.lang.String r5 = (java.lang.String) r5
            kotlin.ResultKt.throwOnFailure(r6)     // Catch: android.os.RemoteException -> L8d
            goto L5e
        L2f:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L37:
            kotlin.ResultKt.throwOnFailure(r6)
            androidx.health.platform.client.HealthDataAsyncClient r4 = r4.delegate     // Catch: android.os.RemoteException -> L8d
            androidx.health.platform.client.proto.RequestProto$GetChangesRequest$Builder r6 = androidx.health.platform.client.proto.RequestProto.GetChangesRequest.newBuilder()     // Catch: android.os.RemoteException -> L8d
            androidx.health.platform.client.proto.RequestProto$GetChangesRequest$Builder r6 = r6.setChangesToken(r5)     // Catch: android.os.RemoteException -> L8d
            androidx.health.platform.client.proto.GeneratedMessageLite r6 = r6.build()     // Catch: android.os.RemoteException -> L8d
            java.lang.String r2 = "newBuilder()\n           …                 .build()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r2)     // Catch: android.os.RemoteException -> L8d
            androidx.health.platform.client.proto.RequestProto$GetChangesRequest r6 = (androidx.health.platform.client.proto.RequestProto.GetChangesRequest) r6     // Catch: android.os.RemoteException -> L8d
            com.google.common.util.concurrent.ListenableFuture r4 = r4.getChanges(r6)     // Catch: android.os.RemoteException -> L8d
            r0.L$0 = r5     // Catch: android.os.RemoteException -> L8d
            r0.label = r3     // Catch: android.os.RemoteException -> L8d
            java.lang.Object r6 = kotlinx.coroutines.guava.ListenableFutureKt.await(r4, r0)     // Catch: android.os.RemoteException -> L8d
            if (r6 != r1) goto L5e
            return r1
        L5e:
            androidx.health.platform.client.proto.ResponseProto$GetChangesResponse r6 = (androidx.health.platform.client.proto.ResponseProto.GetChangesResponse) r6     // Catch: android.os.RemoteException -> L8d
            java.lang.String r4 = r6.getNextChangesToken()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Retrieved changes successful with "
            r0.<init>(r1)
            java.lang.StringBuilder r5 = r0.append(r5)
            java.lang.String r0 = ", next token "
            java.lang.StringBuilder r5 = r5.append(r0)
            java.lang.StringBuilder r4 = r5.append(r4)
            r5 = 46
            java.lang.StringBuilder r4 = r4.append(r5)
            java.lang.String r4 = r4.toString()
            java.lang.String r5 = "HealthConnectClient"
            androidx.health.platform.client.impl.logger.Logger.debug(r5, r4)
            androidx.health.connect.client.response.ChangesResponse r4 = androidx.health.connect.client.impl.converters.response.ProtoToChangesResponseKt.toChangesResponse(r6)
            return r4
        L8d:
            r4 = move-exception
            boolean r5 = r4 instanceof android.os.DeadObjectException
            if (r5 != 0) goto Lac
            boolean r5 = r4 instanceof android.os.TransactionTooLargeException
            if (r5 == 0) goto La2
            android.os.TransactionTooLargeException r5 = new android.os.TransactionTooLargeException
            java.lang.String r6 = r4.getMessage()
            r5.<init>(r6)
            android.os.RemoteException r5 = (android.os.RemoteException) r5
            goto Lb7
        La2:
            android.os.RemoteException r5 = new android.os.RemoteException
            java.lang.String r6 = r4.getMessage()
            r5.<init>(r6)
            goto Lb7
        Lac:
            android.os.DeadObjectException r5 = new android.os.DeadObjectException
            java.lang.String r6 = r4.getMessage()
            r5.<init>(r6)
            android.os.RemoteException r5 = (android.os.RemoteException) r5
        Lb7:
            java.lang.Throwable r4 = (java.lang.Throwable) r4
            r5.initCause(r4)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.health.connect.client.impl.HealthConnectClientImpl.getChanges(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    @Override // androidx.health.connect.client.HealthConnectClient
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public <T extends androidx.health.connect.client.records.Record> java.lang.Object readRecords(androidx.health.connect.client.request.ReadRecordsRequest<T> r5, kotlin.coroutines.Continuation<? super androidx.health.connect.client.response.ReadRecordsResponse<T>> r6) throws java.lang.Throwable {
        /*
            r4 = this;
            boolean r0 = r6 instanceof androidx.health.connect.client.impl.HealthConnectClientImpl.C05691
            if (r0 == 0) goto L14
            r0 = r6
            androidx.health.connect.client.impl.HealthConnectClientImpl$readRecords$1 r0 = (androidx.health.connect.client.impl.HealthConnectClientImpl.C05691) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r6 = r0.label
            int r6 = r6 - r2
            r0.label = r6
            goto L19
        L14:
            androidx.health.connect.client.impl.HealthConnectClientImpl$readRecords$1 r0 = new androidx.health.connect.client.impl.HealthConnectClientImpl$readRecords$1
            r0.<init>(r6)
        L19:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L32
            if (r2 != r3) goto L2a
            kotlin.ResultKt.throwOnFailure(r6)     // Catch: android.os.RemoteException -> L56
            goto L48
        L2a:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L32:
            kotlin.ResultKt.throwOnFailure(r6)
            androidx.health.platform.client.HealthDataAsyncClient r4 = r4.delegate     // Catch: android.os.RemoteException -> L56
            androidx.health.platform.client.proto.RequestProto$ReadDataRangeRequest r5 = androidx.health.connect.client.impl.converters.request.ReadDataRangeRequestToProtoKt.toReadDataRangeRequestProto(r5)     // Catch: android.os.RemoteException -> L56
            com.google.common.util.concurrent.ListenableFuture r4 = r4.readDataRange(r5)     // Catch: android.os.RemoteException -> L56
            r0.label = r3     // Catch: android.os.RemoteException -> L56
            java.lang.Object r6 = kotlinx.coroutines.guava.ListenableFutureKt.await(r4, r0)     // Catch: android.os.RemoteException -> L56
            if (r6 != r1) goto L48
            return r1
        L48:
            androidx.health.platform.client.proto.ResponseProto$ReadDataRangeResponse r6 = (androidx.health.platform.client.proto.ResponseProto.ReadDataRangeResponse) r6     // Catch: android.os.RemoteException -> L56
            androidx.health.connect.client.response.ReadRecordsResponse r4 = androidx.health.connect.client.impl.converters.response.ProtoToReadRecordsResponseKt.toReadRecordsResponse(r6)
            java.lang.String r5 = "HealthConnectClient"
            java.lang.String r6 = "Retrieve records successful."
            androidx.health.platform.client.impl.logger.Logger.debug(r5, r6)
            return r4
        L56:
            r4 = move-exception
            boolean r5 = r4 instanceof android.os.DeadObjectException
            if (r5 != 0) goto L75
            boolean r5 = r4 instanceof android.os.TransactionTooLargeException
            if (r5 == 0) goto L6b
            android.os.TransactionTooLargeException r5 = new android.os.TransactionTooLargeException
            java.lang.String r6 = r4.getMessage()
            r5.<init>(r6)
            android.os.RemoteException r5 = (android.os.RemoteException) r5
            goto L80
        L6b:
            android.os.RemoteException r5 = new android.os.RemoteException
            java.lang.String r6 = r4.getMessage()
            r5.<init>(r6)
            goto L80
        L75:
            android.os.DeadObjectException r5 = new android.os.DeadObjectException
            java.lang.String r6 = r4.getMessage()
            r5.<init>(r6)
            android.os.RemoteException r5 = (android.os.RemoteException) r5
        L80:
            java.lang.Throwable r4 = (java.lang.Throwable) r4
            r5.initCause(r4)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.health.connect.client.impl.HealthConnectClientImpl.readRecords(androidx.health.connect.client.request.ReadRecordsRequest, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    @Override // androidx.health.connect.client.HealthConnectClient
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object aggregate(androidx.health.connect.client.request.AggregateRequest r5, kotlin.coroutines.Continuation<? super androidx.health.connect.client.aggregate.AggregationResult> r6) throws java.lang.Throwable {
        /*
            r4 = this;
            boolean r0 = r6 instanceof androidx.health.connect.client.impl.HealthConnectClientImpl.C05591
            if (r0 == 0) goto L14
            r0 = r6
            androidx.health.connect.client.impl.HealthConnectClientImpl$aggregate$1 r0 = (androidx.health.connect.client.impl.HealthConnectClientImpl.C05591) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r6 = r0.label
            int r6 = r6 - r2
            r0.label = r6
            goto L19
        L14:
            androidx.health.connect.client.impl.HealthConnectClientImpl$aggregate$1 r0 = new androidx.health.connect.client.impl.HealthConnectClientImpl$aggregate$1
            r0.<init>(r6)
        L19:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L32
            if (r2 != r3) goto L2a
            kotlin.ResultKt.throwOnFailure(r6)     // Catch: android.os.RemoteException -> L8e
            goto L48
        L2a:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L32:
            kotlin.ResultKt.throwOnFailure(r6)
            androidx.health.platform.client.HealthDataAsyncClient r4 = r4.delegate     // Catch: android.os.RemoteException -> L8e
            androidx.health.platform.client.proto.RequestProto$AggregateDataRequest r5 = androidx.health.connect.client.impl.converters.request.AggregateRequestToProtoKt.toProto(r5)     // Catch: android.os.RemoteException -> L8e
            com.google.common.util.concurrent.ListenableFuture r4 = r4.aggregate(r5)     // Catch: android.os.RemoteException -> L8e
            r0.label = r3     // Catch: android.os.RemoteException -> L8e
            java.lang.Object r6 = kotlinx.coroutines.guava.ListenableFutureKt.await(r4, r0)     // Catch: android.os.RemoteException -> L8e
            if (r6 != r1) goto L48
            return r1
        L48:
            androidx.health.platform.client.proto.ResponseProto$AggregateDataResponse r6 = (androidx.health.platform.client.proto.ResponseProto.AggregateDataResponse) r6     // Catch: android.os.RemoteException -> L8e
            java.util.List r4 = r6.getRowsList()
            java.lang.String r5 = "responseProto.rowsList"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r5)
            java.lang.Object r4 = kotlin.collections.CollectionsKt.first(r4)
            java.lang.String r5 = "responseProto.rowsList.first()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r5)
            androidx.health.platform.client.proto.DataProto$AggregateDataRow r4 = (androidx.health.platform.client.proto.DataProto.AggregateDataRow) r4
            androidx.health.connect.client.aggregate.AggregationResult r4 = androidx.health.connect.client.impl.converters.aggregate.ProtoToAggregateDataRowKt.retrieveAggregateDataRow(r4)
            java.util.Map r5 = r4.getLongValues$connect_client_release()
            int r5 = r5.size()
            java.util.Map r6 = r4.getDoubleValues$connect_client_release()
            int r6 = r6.size()
            int r5 = r5 + r6
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r0 = "Retrieved "
            r6.<init>(r0)
            java.lang.StringBuilder r5 = r6.append(r5)
            java.lang.String r6 = " metrics."
            java.lang.StringBuilder r5 = r5.append(r6)
            java.lang.String r5 = r5.toString()
            java.lang.String r6 = "HealthConnectClient"
            androidx.health.platform.client.impl.logger.Logger.debug(r6, r5)
            return r4
        L8e:
            r4 = move-exception
            boolean r5 = r4 instanceof android.os.DeadObjectException
            if (r5 != 0) goto Lad
            boolean r5 = r4 instanceof android.os.TransactionTooLargeException
            if (r5 == 0) goto La3
            android.os.TransactionTooLargeException r5 = new android.os.TransactionTooLargeException
            java.lang.String r6 = r4.getMessage()
            r5.<init>(r6)
            android.os.RemoteException r5 = (android.os.RemoteException) r5
            goto Lb8
        La3:
            android.os.RemoteException r5 = new android.os.RemoteException
            java.lang.String r6 = r4.getMessage()
            r5.<init>(r6)
            goto Lb8
        Lad:
            android.os.DeadObjectException r5 = new android.os.DeadObjectException
            java.lang.String r6 = r4.getMessage()
            r5.<init>(r6)
            android.os.RemoteException r5 = (android.os.RemoteException) r5
        Lb8:
            java.lang.Throwable r4 = (java.lang.Throwable) r4
            r5.initCause(r4)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.health.connect.client.impl.HealthConnectClientImpl.aggregate(androidx.health.connect.client.request.AggregateRequest, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    @Override // androidx.health.connect.client.HealthConnectClient
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object aggregateGroupByDuration(androidx.health.connect.client.request.AggregateGroupByDurationRequest r5, kotlin.coroutines.Continuation<? super java.util.List<androidx.health.connect.client.aggregate.AggregationResultGroupedByDuration>> r6) throws java.lang.Throwable {
        /*
            r4 = this;
            boolean r0 = r6 instanceof androidx.health.connect.client.impl.HealthConnectClientImpl.C05601
            if (r0 == 0) goto L14
            r0 = r6
            androidx.health.connect.client.impl.HealthConnectClientImpl$aggregateGroupByDuration$1 r0 = (androidx.health.connect.client.impl.HealthConnectClientImpl.C05601) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r6 = r0.label
            int r6 = r6 - r2
            r0.label = r6
            goto L19
        L14:
            androidx.health.connect.client.impl.HealthConnectClientImpl$aggregateGroupByDuration$1 r0 = new androidx.health.connect.client.impl.HealthConnectClientImpl$aggregateGroupByDuration$1
            r0.<init>(r6)
        L19:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L32
            if (r2 != r3) goto L2a
            kotlin.ResultKt.throwOnFailure(r6)     // Catch: android.os.RemoteException -> La6
            goto L48
        L2a:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L32:
            kotlin.ResultKt.throwOnFailure(r6)
            androidx.health.platform.client.HealthDataAsyncClient r4 = r4.delegate     // Catch: android.os.RemoteException -> La6
            androidx.health.platform.client.proto.RequestProto$AggregateDataRequest r5 = androidx.health.connect.client.impl.converters.request.AggregateRequestToProtoKt.toProto(r5)     // Catch: android.os.RemoteException -> La6
            com.google.common.util.concurrent.ListenableFuture r4 = r4.aggregate(r5)     // Catch: android.os.RemoteException -> La6
            r0.label = r3     // Catch: android.os.RemoteException -> La6
            java.lang.Object r6 = kotlinx.coroutines.guava.ListenableFutureKt.await(r4, r0)     // Catch: android.os.RemoteException -> La6
            if (r6 != r1) goto L48
            return r1
        L48:
            androidx.health.platform.client.proto.ResponseProto$AggregateDataResponse r6 = (androidx.health.platform.client.proto.ResponseProto.AggregateDataResponse) r6     // Catch: android.os.RemoteException -> La6
            java.util.List r4 = r6.getRowsList()
            java.lang.String r5 = "responseProto.rowsList"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r5)
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.ArrayList r5 = new java.util.ArrayList
            r6 = 10
            int r6 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r4, r6)
            r5.<init>(r6)
            java.util.Collection r5 = (java.util.Collection) r5
            java.util.Iterator r4 = r4.iterator()
        L66:
            boolean r6 = r4.hasNext()
            if (r6 == 0) goto L7f
            java.lang.Object r6 = r4.next()
            androidx.health.platform.client.proto.DataProto$AggregateDataRow r6 = (androidx.health.platform.client.proto.DataProto.AggregateDataRow) r6
            java.lang.String r0 = "it"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r0)
            androidx.health.connect.client.aggregate.AggregationResultGroupedByDuration r6 = androidx.health.connect.client.impl.converters.aggregate.ProtoToAggregateDataRowKt.toAggregateDataRowGroupByDuration(r6)
            r5.add(r6)
            goto L66
        L7f:
            java.util.List r5 = (java.util.List) r5
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            java.util.List r4 = kotlin.collections.CollectionsKt.toList(r5)
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "Retrieved "
            r5.<init>(r6)
            int r6 = r4.size()
            java.lang.StringBuilder r5 = r5.append(r6)
            java.lang.String r6 = " duration aggregation buckets."
            java.lang.StringBuilder r5 = r5.append(r6)
            java.lang.String r5 = r5.toString()
            java.lang.String r6 = "HealthConnectClient"
            androidx.health.platform.client.impl.logger.Logger.debug(r6, r5)
            return r4
        La6:
            r4 = move-exception
            boolean r5 = r4 instanceof android.os.DeadObjectException
            if (r5 != 0) goto Lc5
            boolean r5 = r4 instanceof android.os.TransactionTooLargeException
            if (r5 == 0) goto Lbb
            android.os.TransactionTooLargeException r5 = new android.os.TransactionTooLargeException
            java.lang.String r6 = r4.getMessage()
            r5.<init>(r6)
            android.os.RemoteException r5 = (android.os.RemoteException) r5
            goto Ld0
        Lbb:
            android.os.RemoteException r5 = new android.os.RemoteException
            java.lang.String r6 = r4.getMessage()
            r5.<init>(r6)
            goto Ld0
        Lc5:
            android.os.DeadObjectException r5 = new android.os.DeadObjectException
            java.lang.String r6 = r4.getMessage()
            r5.<init>(r6)
            android.os.RemoteException r5 = (android.os.RemoteException) r5
        Ld0:
            java.lang.Throwable r4 = (java.lang.Throwable) r4
            r5.initCause(r4)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.health.connect.client.impl.HealthConnectClientImpl.aggregateGroupByDuration(androidx.health.connect.client.request.AggregateGroupByDurationRequest, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    @Override // androidx.health.connect.client.HealthConnectClient
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object aggregateGroupByPeriod(androidx.health.connect.client.request.AggregateGroupByPeriodRequest r5, kotlin.coroutines.Continuation<? super java.util.List<androidx.health.connect.client.aggregate.AggregationResultGroupedByPeriod>> r6) throws java.lang.Throwable {
        /*
            r4 = this;
            boolean r0 = r6 instanceof androidx.health.connect.client.impl.HealthConnectClientImpl.C05611
            if (r0 == 0) goto L14
            r0 = r6
            androidx.health.connect.client.impl.HealthConnectClientImpl$aggregateGroupByPeriod$1 r0 = (androidx.health.connect.client.impl.HealthConnectClientImpl.C05611) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r6 = r0.label
            int r6 = r6 - r2
            r0.label = r6
            goto L19
        L14:
            androidx.health.connect.client.impl.HealthConnectClientImpl$aggregateGroupByPeriod$1 r0 = new androidx.health.connect.client.impl.HealthConnectClientImpl$aggregateGroupByPeriod$1
            r0.<init>(r6)
        L19:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L32
            if (r2 != r3) goto L2a
            kotlin.ResultKt.throwOnFailure(r6)     // Catch: android.os.RemoteException -> La6
            goto L48
        L2a:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L32:
            kotlin.ResultKt.throwOnFailure(r6)
            androidx.health.platform.client.HealthDataAsyncClient r4 = r4.delegate     // Catch: android.os.RemoteException -> La6
            androidx.health.platform.client.proto.RequestProto$AggregateDataRequest r5 = androidx.health.connect.client.impl.converters.request.AggregateRequestToProtoKt.toProto(r5)     // Catch: android.os.RemoteException -> La6
            com.google.common.util.concurrent.ListenableFuture r4 = r4.aggregate(r5)     // Catch: android.os.RemoteException -> La6
            r0.label = r3     // Catch: android.os.RemoteException -> La6
            java.lang.Object r6 = kotlinx.coroutines.guava.ListenableFutureKt.await(r4, r0)     // Catch: android.os.RemoteException -> La6
            if (r6 != r1) goto L48
            return r1
        L48:
            androidx.health.platform.client.proto.ResponseProto$AggregateDataResponse r6 = (androidx.health.platform.client.proto.ResponseProto.AggregateDataResponse) r6     // Catch: android.os.RemoteException -> La6
            java.util.List r4 = r6.getRowsList()
            java.lang.String r5 = "responseProto.rowsList"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r5)
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.ArrayList r5 = new java.util.ArrayList
            r6 = 10
            int r6 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r4, r6)
            r5.<init>(r6)
            java.util.Collection r5 = (java.util.Collection) r5
            java.util.Iterator r4 = r4.iterator()
        L66:
            boolean r6 = r4.hasNext()
            if (r6 == 0) goto L7f
            java.lang.Object r6 = r4.next()
            androidx.health.platform.client.proto.DataProto$AggregateDataRow r6 = (androidx.health.platform.client.proto.DataProto.AggregateDataRow) r6
            java.lang.String r0 = "it"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r0)
            androidx.health.connect.client.aggregate.AggregationResultGroupedByPeriod r6 = androidx.health.connect.client.impl.converters.aggregate.ProtoToAggregateDataRowKt.toAggregateDataRowGroupByPeriod(r6)
            r5.add(r6)
            goto L66
        L7f:
            java.util.List r5 = (java.util.List) r5
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            java.util.List r4 = kotlin.collections.CollectionsKt.toList(r5)
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "Retrieved "
            r5.<init>(r6)
            int r6 = r4.size()
            java.lang.StringBuilder r5 = r5.append(r6)
            java.lang.String r6 = " period aggregation buckets."
            java.lang.StringBuilder r5 = r5.append(r6)
            java.lang.String r5 = r5.toString()
            java.lang.String r6 = "HealthConnectClient"
            androidx.health.platform.client.impl.logger.Logger.debug(r6, r5)
            return r4
        La6:
            r4 = move-exception
            boolean r5 = r4 instanceof android.os.DeadObjectException
            if (r5 != 0) goto Lc5
            boolean r5 = r4 instanceof android.os.TransactionTooLargeException
            if (r5 == 0) goto Lbb
            android.os.TransactionTooLargeException r5 = new android.os.TransactionTooLargeException
            java.lang.String r6 = r4.getMessage()
            r5.<init>(r6)
            android.os.RemoteException r5 = (android.os.RemoteException) r5
            goto Ld0
        Lbb:
            android.os.RemoteException r5 = new android.os.RemoteException
            java.lang.String r6 = r4.getMessage()
            r5.<init>(r6)
            goto Ld0
        Lc5:
            android.os.DeadObjectException r5 = new android.os.DeadObjectException
            java.lang.String r6 = r4.getMessage()
            r5.<init>(r6)
            android.os.RemoteException r5 = (android.os.RemoteException) r5
        Ld0:
            java.lang.Throwable r4 = (java.lang.Throwable) r4
            r5.initCause(r4)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.health.connect.client.impl.HealthConnectClientImpl.aggregateGroupByPeriod(androidx.health.connect.client.request.AggregateGroupByPeriodRequest, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final <T> T wrapRemoteException(Function0<? extends T> function) throws RemoteException {
        DeadObjectException deadObjectException;
        try {
            return function.invoke();
        } catch (RemoteException e) {
            if (e instanceof DeadObjectException) {
                deadObjectException = new DeadObjectException(e.getMessage());
            } else {
                deadObjectException = e instanceof TransactionTooLargeException ? new TransactionTooLargeException(e.getMessage()) : new RemoteException(e.getMessage());
            }
            deadObjectException.initCause(e);
            throw deadObjectException;
        }
    }
}
