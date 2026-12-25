.class public abstract LY2/j;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:I

.field public static final b:LV2/u;

.field public static final c:LV2/u;

.field public static final d:LV2/u;

.field public static final e:LV2/u;

.field public static final f:I


# direct methods
.method static constructor <clinit>()V
    .locals 5

    const-string v0, "kotlinx.coroutines.semaphore.maxSpinCycles"

    const/16 v1, 0x64

    const/4 v2, 0x0

    const/16 v3, 0xc

    invoke-static {v0, v1, v2, v2, v3}, LV2/a;->l(Ljava/lang/String;IIII)I

    move-result v0

    sput v0, LY2/j;->a:I

    new-instance v0, LV2/u;

    const-string v1, "PERMIT"

    const/4 v4, 0x0

    invoke-direct {v0, v1, v4}, LV2/u;-><init>(Ljava/lang/String;I)V

    sput-object v0, LY2/j;->b:LV2/u;

    new-instance v0, LV2/u;

    const-string v1, "TAKEN"

    invoke-direct {v0, v1, v4}, LV2/u;-><init>(Ljava/lang/String;I)V

    sput-object v0, LY2/j;->c:LV2/u;

    new-instance v0, LV2/u;

    const-string v1, "BROKEN"

    invoke-direct {v0, v1, v4}, LV2/u;-><init>(Ljava/lang/String;I)V

    sput-object v0, LY2/j;->d:LV2/u;

    new-instance v0, LV2/u;

    const-string v1, "CANCELLED"

    invoke-direct {v0, v1, v4}, LV2/u;-><init>(Ljava/lang/String;I)V

    sput-object v0, LY2/j;->e:LV2/u;

    const-string v0, "kotlinx.coroutines.semaphore.segmentSize"

    const/16 v1, 0x10

    invoke-static {v0, v1, v2, v2, v3}, LV2/a;->l(Ljava/lang/String;IIII)I

    move-result v0

    sput v0, LY2/j;->f:I

    return-void
.end method
