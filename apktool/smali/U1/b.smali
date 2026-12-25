.class public final enum LU1/b;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field public static final enum e:LU1/b;

.field public static final enum f:LU1/b;

.field public static final synthetic g:[LU1/b;


# instance fields
.field public final d:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    new-instance v0, LU1/b;

    const-string v1, "FrameMetrics"

    const-string v2, "METRICS"

    const/4 v3, 0x0

    invoke-direct {v0, v2, v1, v3}, LU1/b;-><init>(Ljava/lang/String;Ljava/lang/String;I)V

    sput-object v0, LU1/b;->e:LU1/b;

    new-instance v1, LU1/b;

    const-string v2, "UI draw cadence \u2014 GPU FrameMetrics unavailable on this renderer"

    const-string v3, "DRAW_CADENCE"

    const/4 v4, 0x1

    invoke-direct {v1, v3, v2, v4}, LU1/b;-><init>(Ljava/lang/String;Ljava/lang/String;I)V

    sput-object v1, LU1/b;->f:LU1/b;

    filled-new-array {v0, v1}, [LU1/b;

    move-result-object v0

    sput-object v0, LU1/b;->g:[LU1/b;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;I)V
    .locals 0

    invoke-direct {p0, p1, p3}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    iput-object p2, p0, LU1/b;->d:Ljava/lang/String;

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)LU1/b;
    .locals 1

    const-class v0, LU1/b;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, LU1/b;

    return-object p0
.end method

.method public static values()[LU1/b;
    .locals 1

    sget-object v0, LU1/b;->g:[LU1/b;

    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [LU1/b;

    return-object v0
.end method
