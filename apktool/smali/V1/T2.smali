.class public final enum LV1/T2;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field public static final enum e:LV1/T2;

.field public static final enum f:LV1/T2;

.field public static final enum g:LV1/T2;

.field public static final enum h:LV1/T2;

.field public static final synthetic i:[LV1/T2;

.field public static final synthetic j:Lx2/a;


# instance fields
.field public final d:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 7

    new-instance v0, LV1/T2;

    const-string v1, "Home"

    const-string v2, "HOME"

    const/4 v3, 0x0

    invoke-direct {v0, v2, v1, v3}, LV1/T2;-><init>(Ljava/lang/String;Ljava/lang/String;I)V

    sput-object v0, LV1/T2;->e:LV1/T2;

    new-instance v1, LV1/T2;

    const-string v2, "Search"

    const-string v3, "SEARCH"

    const/4 v4, 0x1

    invoke-direct {v1, v3, v2, v4}, LV1/T2;-><init>(Ljava/lang/String;Ljava/lang/String;I)V

    sput-object v1, LV1/T2;->f:LV1/T2;

    new-instance v2, LV1/T2;

    const-string v3, "Your Library"

    const-string v4, "LIBRARY"

    const/4 v5, 0x2

    invoke-direct {v2, v4, v3, v5}, LV1/T2;-><init>(Ljava/lang/String;Ljava/lang/String;I)V

    sput-object v2, LV1/T2;->g:LV1/T2;

    new-instance v3, LV1/T2;

    const-string v4, "Profile"

    const-string v5, "PROFILE"

    const/4 v6, 0x3

    invoke-direct {v3, v5, v4, v6}, LV1/T2;-><init>(Ljava/lang/String;Ljava/lang/String;I)V

    sput-object v3, LV1/T2;->h:LV1/T2;

    filled-new-array {v0, v1, v2, v3}, [LV1/T2;

    move-result-object v0

    sput-object v0, LV1/T2;->i:[LV1/T2;

    new-instance v1, Lx2/a;

    invoke-direct {v1, v0}, Lx2/a;-><init>([Ljava/lang/Enum;)V

    sput-object v1, LV1/T2;->j:Lx2/a;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;I)V
    .locals 0

    invoke-direct {p0, p1, p3}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    iput-object p2, p0, LV1/T2;->d:Ljava/lang/String;

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)LV1/T2;
    .locals 1

    const-class v0, LV1/T2;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, LV1/T2;

    return-object p0
.end method

.method public static values()[LV1/T2;
    .locals 1

    sget-object v0, LV1/T2;->i:[LV1/T2;

    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [LV1/T2;

    return-object v0
.end method
