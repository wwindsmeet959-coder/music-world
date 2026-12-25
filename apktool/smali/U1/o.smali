.class public final enum LU1/o;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field public static final enum e:LU1/o;

.field public static final enum f:LU1/o;

.field public static final enum g:LU1/o;

.field public static final synthetic h:[LU1/o;


# instance fields
.field public final d:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 6

    new-instance v0, LU1/o;

    const-string v1, "High performance"

    const-string v2, "HIGH"

    const/4 v3, 0x0

    invoke-direct {v0, v2, v1, v3}, LU1/o;-><init>(Ljava/lang/String;Ljava/lang/String;I)V

    sput-object v0, LU1/o;->e:LU1/o;

    new-instance v1, LU1/o;

    const-string v2, "Balanced"

    const-string v3, "BALANCED"

    const/4 v4, 0x1

    invoke-direct {v1, v3, v2, v4}, LU1/o;-><init>(Ljava/lang/String;Ljava/lang/String;I)V

    sput-object v1, LU1/o;->f:LU1/o;

    new-instance v2, LU1/o;

    const-string v3, "Battery saver"

    const-string v4, "BATTERY"

    const/4 v5, 0x2

    invoke-direct {v2, v4, v3, v5}, LU1/o;-><init>(Ljava/lang/String;Ljava/lang/String;I)V

    sput-object v2, LU1/o;->g:LU1/o;

    filled-new-array {v0, v1, v2}, [LU1/o;

    move-result-object v0

    sput-object v0, LU1/o;->h:[LU1/o;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;I)V
    .locals 0

    invoke-direct {p0, p1, p3}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    iput-object p2, p0, LU1/o;->d:Ljava/lang/String;

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)LU1/o;
    .locals 1

    const-class v0, LU1/o;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, LU1/o;

    return-object p0
.end method

.method public static values()[LU1/o;
    .locals 1

    sget-object v0, LU1/o;->h:[LU1/o;

    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [LU1/o;

    return-object v0
.end method
